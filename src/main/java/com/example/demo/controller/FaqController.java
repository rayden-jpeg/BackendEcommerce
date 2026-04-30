package com.example.demo.controller;

import com.example.demo.entity.Faq;
import com.example.demo.service.FaqService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faqs")
@RequiredArgsConstructor
public class FaqController {

    private final FaqService faqService;

    // GET /api/faqs → ambil semua FAQ
    @GetMapping
    public ResponseEntity<List<Faq>> getAllFaqs() {
        return ResponseEntity.ok(faqService.getAllFaqs());
    }

    // GET /api/faqs/search?keyword=refund → cari FAQ
    @GetMapping("/search")
    public ResponseEntity<List<Faq>> searchFaqs(@RequestParam String keyword) {
        return ResponseEntity.ok(faqService.searchFaqs(keyword));
    }
}