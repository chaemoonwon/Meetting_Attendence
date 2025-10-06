package com.example.meetingattendence;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MeetingController {

    @GetMapping("/attendence")
    String GetAttendence(@RequestParam(required = false) String name, Model model) {
        model.addAttribute("name", name);
        return "attendence";
    }

    @PostMapping("/success")
    String postAttendence(@RequestBody Attendence attendence, Model model) {
        model.addAttribute("name", attendence.getName());
        return "success";
    }
}
