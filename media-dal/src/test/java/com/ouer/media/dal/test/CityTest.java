package com.ouer.media.dal.test;

import com.ouer.media.dal.mapper.CityMapper;
import com.ouer.media.dal.test.base.TestBase;
import com.ouer.media.dal.model.City;
import org.junit.Assert;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class CityTest extends TestBase {
    @Autowired
    private CityMapper cityMapper;

    @Test
    public void testGetData() {
        Integer id = 1905;
        City city = cityMapper.selectByPrimaryKey(id);
        Assert.assertNotNull(city);
        System.out.println(city.name + ":" + city.countryCode);

        city.population = 12624000;
        cityMapper.updateByPrimaryKeySelective(city);
        System.out.println(city.name + ":" + city.population);
    }

}
