package com.zeus.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.java.Log;

@Log
@Controller
@RequestMapping("/board")
public class BoardController {

	@GetMapping("/home")
	public String home() {
		return "board/home";
	}

	@GetMapping("/read/{boardNo}")
	public String read(@PathVariable("boardNo") int boardNo, Model model) {
		String strDate = "오늘의 날씨는 매우 춥습니다. /board/read";
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo", boardNo);
		return "board/read";
	}

	@PostMapping("/read/{boardNo}")
	public String postRead(@PathVariable("boardNo") int boardNo, Model model) {
		String strDate = "오늘의 날씨는 매우 춥습니다. post방식 /board/read";
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo", boardNo);
		return "board/read";
	}

	// get 게시판번호 읽기
	@GetMapping("/boardRead")
	public String boardRead(int boardNo, Model model) {
		String strDate = String.format("게시판 읽을번호 %d /boardRead", boardNo);
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo", boardNo);
		return "board/read";

	}

	// get 게시판번호 읽기
	@PostMapping("/boardRead")
	public String postboardRead(int boardNo, Model model) {
		String strDate = String.format("게시판 읽을번호 post방식 %d /boardRead", boardNo);
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo", boardNo);
		return "board/read";
		
	}

	// get 게시판번호 읽기
	@GetMapping(value = "/boardReadParam", params = "boardNo")
	public String boardReadParam(Model model) {
		String strDate = String.format("게시판 읽을번호 /boardReadParam boardNo");
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo", 10);
		return "board/read";
		
	}

	// get 게시판번호 읽기
	@GetMapping(value = "/boardReadParam", params = "boardNo1")
	public String boardReadParam1(Model model) {
		String strDate = String.format("게시판 읽을번호 /boardReadParam boardNo1");
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo", 10);
		return "board/read";
		
	}
}