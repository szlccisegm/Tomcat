package com.ziliang.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author Ziliang Song
 * @version 1.0
 * @className FirstController
 * @since 1.0
 */
@Controller
public class FirstController {

	@RequestMapping(value = "/")
	public String toIndex() {
		return "index";
	}

	@RequestMapping(value = "/test")
	public String test(){
		return "first";
	}

	@RequestMapping(value = "/test1")
	public String test1(){
		return "other";
	}
}
