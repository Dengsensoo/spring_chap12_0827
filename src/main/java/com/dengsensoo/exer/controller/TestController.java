package com.dengsensoo.exer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller // 컨트롤러 클래스로 선언
@RequestMapping("/record")
public class TestController {
	
	@RequestMapping(value = "/hello") // value-> 클라이언트의 요청 문자열
	public String hello() {
		
		return "hello"; // 실제 실행되는 jsp파일의 이름
	}
	
	@RequestMapping(value = "/kbo") // value-> 클라이언트의 요청 문자열
	public String kbo(Model model) {
		// kbo.jsp 가 받을 데이터를 model 객체로 전달
		String rank1 = "LG"; // DB에서 가져온 데이터로 간주
		String rank2 = "한화";
		model.addAttribute("rank1", rank1);
		model.addAttribute("rank2", rank2);
		// ([view(jsp)에서 사용하는 데이터 이름 문자열], [Object타입 ->실제 보내주는 데이터])
		
		return "record/kbo"; // 실제 실행되는 jsp파일의 이름
	}
	
}
