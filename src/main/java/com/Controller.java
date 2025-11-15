package com;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping(value="/get")
	public String getHello() {
		return "Hello get world";
	}
@GetMapping(value="/get1/{a}")
public String gethello(@PathVariable String a)
{
	return "Hello"+a;
}
@GetMapping(value="/get2")
public String gethello2(@RequestParam String a,@RequestParam String b) {
	return "Hello"+a+" "+b;
}
@GetMapping(value="/get3")
public String getemail(@RequestParam String a,@RequestParam String b) {
	if(a.equals("onesoft")&&b.equals("onesoft994030")) {   
	return "login success";
}
	else {
  return "login fail";                 //http://localhost:8080/get3?a=onesoft&b=onesoft@994030
}  
}
@GetMapping(value="/get4/{a}/{b}")
public String getemail1(@PathVariable String a,@PathVariable String b) {
	if(a.equals("onesoft")&&b.equals("onesoft994030")) {   
	return "login success";
}
	else {
  return "login fail";                 //http://localhost:8080/get4/onesoft/onrsoft@994030
}
}
@GetMapping(value="/get5")
public Employee gethello3(@RequestBody Employee a) {
   return a;
}
@GetMapping(value="/get6")
public List<Employee>gethello4(@RequestBody List<Employee> a)
{
	return a;
}
@GetMapping(value="/get7/{a}/{b}/{c}")
public int gethello5(@PathVariable int a,@PathVariable int b,@PathVariable int c)
{
	if(a>b && a>c) {
		return a;
	}
	else if(b>a && b>c) {
		return b;
	}
	else {
		return c;
	}
}
@GetMapping(value="/get8")
public Integer gethello6(@RequestParam int a,@RequestParam int b)
{
	if(a>b) {
		return a;
	}
	else {
		return b;
	}
}
}
