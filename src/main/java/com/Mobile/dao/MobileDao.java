package com.Mobile.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Mobile.Entity.MobileEntity;
import com.Mobile.Repository.MobileRepository;

@Repository

public class MobileDao {
	@Autowired
	MobileRepository mr;

	public String PostAll(List<MobileEntity> a) {
		mr.saveAll(a);
		return "Saved Successfully";
	}

	public List<MobileEntity> getAll() {
		return mr.findAll();
	}

	public MobileEntity getId1(Integer a) {
		return mr.findById(a).orElse(null);
	}

	public String putvalue(MobileEntity m, Integer a) {
		MobileEntity x = mr.findById(a).get();
		x.setBrand(m.getBrand());
		x.setPrice(m.getPrice());
		x.setSize(m.getSize());
		x.setColor(m.getColor());
		mr.save(x);
		return "Updated Successfully";
	}

	public String patchvalue(MobileEntity m, Integer a) {
		MobileEntity x = mr.findById(a).get();
		x.setBrand(m.getBrand());
		mr.save(x);
		return "Updated Successfully";
	}

	public String deletevalue(MobileEntity m, Integer a) {
		MobileEntity x = mr.findById(a).get();
		x.setBrand(m.getBrand());
		mr.deleteById(1);
		return "Deleted";
	}

	public Integer getmin() {
		return mr.getMin();
	}

//	public List<MobileEntity> getpath1(Integer a) {
//		return mr.getpath1(a);
//
//	}

	public List<Integer> getque() {
		return mr.getque();
	}

	public List<MobileEntity> getExcept(String a) {
		return mr.getExcept(a);

	}

	public List<MobileEntity> getExcept1(Integer a) {
		return mr.getExcept1(a);
	}

	public List<MobileEntity> getcolor(String a) {
		return mr.getcolor(a);
	}
}
