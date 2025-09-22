package com.ouer.media.service.test;

import com.ouer.media.service.test.base.TestBase;
import com.ouer.media.dal.model.City;
import com.ouer.media.service.Api.CityService;
import org.junit.Assert;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;

public class CityTest extends TestBase {
    @Autowired
    private CityService cityService;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Test
    public void testService() {
        Integer id = 10;
        City city = cityService.getCity(id);
        Assert.assertNotNull(city);
        System.out.println(city.name + ":" + city.countryCode + ":" + city.population);
    }

    @Test
    public void testUpdateData() {
        Integer id = 1905;
        City city = cityService.getCity(id);
        city.population++;
        cityService.updateData(city);
        System.out.println(city.name + ":" + city.countryCode + ":" + city.population);
    }

    @Test
    public void testCache() {
        int id = 1905;
        String key = "ouer-media:world:city::" + id;
        City city = (City) redisTemplate.opsForValue().get(key);
        Assert.assertNotNull(city);
        System.out.println(city.name + ":" + city.countryCode + ":" + city.population);
    }
}
