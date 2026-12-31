package com.zeus.controller;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.zeus.domain.Member;

import lombok.extern.java.Log;

@Log
@Controller
@RequestMapping("/member")
public class MemberController {

	@GetMapping("/home")
	public String home(Model model) {
		Date date = new Date();
		model.addAttribute("date", date);
		return "member/home";
	}

	@GetMapping("/insert2")
	public String insert(Member member, Model model) {
		//Member member = new Member(name, age, phone, null);
		model.addAttribute("message", "get방식");
		model.addAttribute("member", member);
		return "member/insert";
	}

	@DeleteMapping("/member")
	public ResponseEntity<String> getInsert(@RequestBody Member member) {
		//Member member = new Member(name, age, phone, null);
		//model.addAttribute("message", "put방식");
		//model.addAttribute("member", member);
		String message = String.format("ajax로 전달된 데이터 Delete : %s", member.toString());
		log.info(message);
		ResponseEntity<String> entity = new ResponseEntity<String>("SUCCESS", HttpStatus.OK);
		return entity;
	}

	@PutMapping("/insert")
	public ResponseEntity<String> putInsert(@RequestBody Member member) {
		//Member member = new Member(name, age, phone, null);
		//model.addAttribute("message", "put방식");
		//model.addAttribute("member", member);
		String message = String.format("ajax로 전달된 데이터: %s", member.toString());
		log.info(message);
		ResponseEntity<String> entity = new ResponseEntity<String>("SUCCESS", HttpStatus.OK);
		return entity;
	}

	@PostMapping("/insert3")
	public String postInsert(Member member, Model model) {
		//Member member = new Member(name, age, phone, null);
		model.addAttribute("message", "post방식");
		model.addAttribute("member", member);
		return "member/insert";
	}
}