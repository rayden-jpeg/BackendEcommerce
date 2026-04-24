package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Pastikan nama entity sesuai

import com.example.demo.entity.Faq;
import com.example.demo.entity.Ticket;
import com.example.demo.entity.TicketMessage;
import com.example.demo.repository.FaqRepository;
import com.example.demo.repository.TicketMessageRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final FaqRepository faqRepository;
    private final TicketMessageRepository ticketMessageRepository;
    private final AIService aiService;

    @Transactional
    public String processChat(Long ticketId, String userMessage) {
        // 1. Cari referensi di FAQ (Case Insensitive)
        List<Faq> faqs = faqRepository.findByQuestionContainingIgnoreCase(userMessage);

        // 2. Susun Prompt Hybrid
        StringBuilder prompt = new StringBuilder();
        prompt.append("Kamu adalah asisten virtual yang membantu. Jawablah pertanyaan user.\n");
        
        if (!faqs.isEmpty()) {
            prompt.append("Gunakan data internal berikut:\n");
            for (Faq f : faqs) {
                prompt.append("- ").append(f.getAnswer()).append("\n");
            }
        } else {
            prompt.append("Gunakan pengetahuan umummu karena data internal tidak tersedia.\n");
        }
        
        prompt.append("\nPertanyaan User: ").append(userMessage);

        // 3. Panggil AI
        String aiReply = aiService.askGemini(prompt.toString());

        // 4. VALIDASI ANTI-NULL (PENTING!)
        // Mencegah error 'Column message cannot be null'
        if (aiReply == null || aiReply.trim().isEmpty()) {
            aiReply = "Maaf, saya tidak dapat memproses permintaan Anda saat ini. Silakan hubungi tim kami secara langsung.";
        }

        // 5. Simpan Pesan User & AI ke Database
        saveMessage(ticketId, userMessage, "USER");
        saveMessage(ticketId, aiReply, "BOT");

        return aiReply;
    }

// Di ChatService.java bagian saveMessage
    private void saveMessage(Long ticketId, String content, String senderType) {
        // 1. Cek Enum (Pastikan penulisan sesuai dengan isi TicketMessage.SenderType)
        TicketMessage.SenderType type;
        try {
            // valueOf akan mencari nama yang pas (misal: "USER" atau "BOT")
            type = TicketMessage.SenderType.valueOf(senderType.toUpperCase());
        } catch (IllegalArgumentException e) {
            // Fallback jika String tidak cocok dengan nama di Enum
            type = TicketMessage.SenderType.BOT; 
        }

        // 2. Gunakan Builder dengan nama field yang benar
        // Jika 'ticketId' error, kemungkinan besar nama field di entity-mu adalah 'ticket'
        TicketMessage msg = TicketMessage.builder()
                // Jika ini error, ganti .ticketId(ticketId) menjadi .ticket(Ticket.builder().id(ticketId).build())
                .ticket(Ticket.builder().id(ticketId).build()) 
                .message(content)
                .senderType(type) 
                .build();
                
        ticketMessageRepository.save(msg);
    }
}