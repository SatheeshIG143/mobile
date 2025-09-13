package com.Mobile.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GlobalExceptionHandler.ColorNotFoundException;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.GlobalExceptionHandler.PriceNotFoundException;
import com.Mobile.Entity.MobileEntity;
import com.Mobile.dao.MobileDao;

@Service
public class MobileService {
	@Autowired
	MobileDao md;
	public String PostAll(List<MobileEntity> a)
	{
		return md.PostAll(a);
	}
public List <MobileEntity>getAll()
{
	return md.getAll();
	
}
public MobileEntity getId1(Integer a) {
	return md.getId1(a);
}
public String putvalue(MobileEntity m,Integer a) {
	return md.putvalue(m,a);
}
public String patchvalue(MobileEntity m,Integer a) {
	return md.patchvalue(m,a);
}
public String deletevalue(MobileEntity m,Integer a) {
	return md.deletevalue(m,a);
}
public MobileEntity getMax() {
	List<MobileEntity>x=md.getAll();
	return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
	
}
public List<MobileEntity> getSort() {
	List<MobileEntity>x=md.getAll();
	return x.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
}
public  Long getCount() {
	List<MobileEntity>x=md.getAll();
	return x.stream().map(s-> s.getColor()).count();
}
public Integer getmin() {
	return md.getmin();
}
//public List<MobileEntity> getpath1(Integer a) {

//	return md.getpath1(a);
//}
public List<Integer> getque() {
	return md.getque();
	
}
public List<MobileEntity>getExcept(String a) throws NameNotFoundException {
	List<MobileEntity> x=md.getExcept(a);
	if(x.isEmpty( )) {
		throw new NameNotFoundException("Not Found");
	}
	else {
		return md.getExcept(a);
		
		
	}
}
public List<MobileEntity>getExcept1(Integer a) throws PriceNotFoundException {
	List<MobileEntity> x=md.getExcept1(a);
	if(x.isEmpty( )) {
		throw new PriceNotFoundException("Not Found");
	}
	else {
		return md.getExcept1(a);
	}
}
public List<MobileEntity>getcolor(String a) throws ColorNotFoundException {
	List<MobileEntity> x=md.getcolor(a);
	if(x.isEmpty( )) {
		throw new ColorNotFoundException("Not Found");
		
	}
	else {
		return md.getcolor(a);
	}
}
}


