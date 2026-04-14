package br.com.suporte.suporteSenai.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CadastrarController {
	
	@RequestMapping("/cadastrar")
	public String cadastrar() {
		return "cadastrar";
	}

}
