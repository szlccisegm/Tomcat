package com.ziliang.springmvc.controller;

import com.ziliang.springmvc.pojo.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

/**
 * @author Ziliang Song
 * @version 1.0
 * @className UserController
 * @since 1.0
 */
@Controller
public class UserController {

	@RequestMapping("/")
	public String toRegister() {
		//	返回一个逻辑图
		return "register";
	}

	//@RequestMapping(value = "/user/reg", method = RequestMethod.POST)
	/*@PostMapping("/user/reg")
	public String register(HttpServletRequest request, HttpServletResponse response, HttpSession session) {
		//	都属于Servlet原生API。
		System.out.println(request);
		System.out.println(response);
		System.out.println(session);

		//	获取请求提交的数据
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String sex = request.getParameter("sex");
		String[] interest = request.getParameterValues("interest");
		String intro = request.getParameter("intro");

		System.out.println(username);
		System.out.println(password);
		System.out.println(sex);
		System.out.println(Arrays.toString(interest));
		System.out.println(intro);

		return "ok";
	}*/

	/*@PostMapping("/user/reg")
	public String register(
			@RequestParam("username")	//	前面可以加value或者name
			String username,	//	变量名随意
			@RequestParam("password")
			String password,
			@RequestParam("sex")
			Integer sex,	//	springMVC可以自动帮我们做类型转换，从前提交的是'0'/'1'字符串，自动转换成Integer类型。
			@RequestParam("interest")
			String[] interest,
			@RequestParam("intro")
			String intro) {
		System.out.println(username);
		System.out.println(password);
		System.out.println(sex);
		System.out.println(Arrays.toString(interest));
		System.out.println(intro);
		return "ok";
	}*/

	/*@PostMapping("/user/reg")
	public String register(
			String username,
			String password,
			Integer sex,
			String[] interest,
			String intro,
			Integer age) {
		System.out.println(username);
		System.out.println(password);
		System.out.println(sex);
		System.out.println(Arrays.toString(interest));
		System.out.println(intro);
		System.out.println(age);
		return "ok";
	}*/

	@GetMapping(value = "/user/reg", produces="text/plain;charset=UTF-8")
	public String register(User user) {
		System.out.println(user.getUsername());
		System.out.println(user.getPassword());
		System.out.println(user.getSex());
		System.out.println(Arrays.toString(user.getInterest()));
		System.out.println(user.getIntro());
		System.out.println(user.getAge());
		return "ok";
	}

	/*@PostMapping("/user/reg")
	public String register(User user) {
		System.out.println(user);
		System.out.println(user.getUsername());
		return "ok";
	}*/
}
