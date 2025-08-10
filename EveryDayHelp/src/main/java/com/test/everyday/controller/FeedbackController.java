package com.test.everyday.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.test.everyday.entity.Feedback;
import com.test.everyday.entity.UserDetails;
import com.test.everyday.service.FeedbackService;

import jakarta.servlet.http.HttpSession;

@Controller
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping("/giveFeedback")
    public String feedbackForm(Model model, HttpSession session) {
        UserDetails user = (UserDetails) session.getAttribute("userKey");

        Feedback fb = new Feedback();
        fb.setName(user.getName());
        fb.setEmail(user.getEmail());

        model.addAttribute("feedback", fb);
        return "user/user_feedback";
    }

    @PostMapping("/submitFeedback")
    public String submitFeedback(@ModelAttribute Feedback feedback) {
        feedbackService.saveFeedback(feedback);
        return "redirect:/userHome"; // Or wherever you want to go
    }

    @GetMapping("/allFeedback")
    public String allFeedback(Model model) {
        List<Feedback> allFeedback = feedbackService.getAllFeedbackSorted();
        model.addAttribute("feedbackList", allFeedback);
        return "user/feedback_list";
    }
}
