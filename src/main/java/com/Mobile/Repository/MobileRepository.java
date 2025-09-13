package com.Mobile.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Mobile.Entity.MobileEntity;

public interface MobileRepository extends JpaRepository<MobileEntity,Integer>{
	@Query(value="select max(price)from mobiletable",nativeQuery=true)
	public Integer getMin();
	
	@Query(value="select *from mobiledb.mobiletable where price=?1",nativeQuery=true)
	public MobileEntity getpath(Integer a);
	
	@Query(value="select e.price from MobileEntity e")
	public List<Integer>getque();
	
	@Query(value="select e from MobileEntity e where e.price Between ?1 and ?2")
	public List<MobileEntity>getpath1(Integer a,Integer b);
	
	@Query(value="select e from MobileEntity e where e.brand=?1")
	public List<MobileEntity>getExcept(String a);

	@Query(value="select e from MobileEntity e where e.price=?1 ")
	public List<MobileEntity>getExcept1(Integer a);
	
	@Query(value="select e from MobileEntity e where e.color=?1")
	public List<MobileEntity>getcolor(String a);

	
}