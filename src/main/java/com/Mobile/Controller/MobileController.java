package com.Mobile.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GlobalExceptionHandler.ColorNotFoundException;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.GlobalExceptionHandler.PriceNotFoundException;
import com.Mobile.Entity.MobileEntity;
import com.Mobile.Service.MobileService;

@RestController
@RequestMapping(value="/mob/api")
public class MobileController {
	@Autowired
	MobileService ms;
	@PostMapping(value="/postvalue")
	public String PostAll(@RequestBody List<MobileEntity>a)
	{
		return ms.PostAll(a);
	}
	
@GetMapping(value="/getvalue")

	public List <MobileEntity>getAll()
	{
	return ms.getAll();
	}

@GetMapping(value="/getId/{a}")
public MobileEntity getId1(@PathVariable Integer a) {
return ms.getId1(a);
}

@PutMapping(value="/getname/{a}")
public String PutValue(@RequestBody MobileEntity m,@PathVariable Integer a) {
return ms.putvalue(m,a);
}
@PatchMapping(value="/getname1/{a}")
public String patchvalue(@RequestBody MobileEntity m,@PathVariable Integer a) {
	return ms.patchvalue(m,a);
}
@DeleteMapping(value="/getdelete2/{a}")
public String deletevalue(@RequestBody MobileEntity m,@PathVariable Integer a) {
	return ms.deletevalue(m,a);
}
@GetMapping(value="/getmax")
public MobileEntity getMax() {
	return ms.getMax();
	
}
@GetMapping(value="/getsort")
public List<MobileEntity> getSort() {
	return ms.getSort();
}
@GetMapping(value="/getcount")
public Long getCount() {
	return ms.getCount();
}
@GetMapping(value="/getmin")
public Integer getmin() {
	return ms.getmin();
}
//
//@GetMapping(value="/path/{a}")
//public List<MobileEntity> getpath1(@PathVariable Integer a) {
//return ms.getpath1(a);
//}
@GetMapping(value="/path2")
public List<Integer> getque() {
	return ms.getque();
}
@GetMapping(value="/getName2/{a}")
public List<MobileEntity> getExcept(@PathVariable String a)throws NameNotFoundException {
	return ms.getExcept(a);
	
}
@GetMapping(value="/getprice/{a}")
public List<MobileEntity>getExcept1(@PathVariable Integer a)throws PriceNotFoundException {
	return ms.getExcept1(a);
	
}
@GetMapping(value="/getcolor/{a}")
public List<MobileEntity>getcolor(@PathVariable String a)throws ColorNotFoundException {
	return ms.getcolor(a);
	
}
}
