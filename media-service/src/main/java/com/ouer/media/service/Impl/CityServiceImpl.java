package com.ouer.media.service.Impl;

import com.ouer.media.dal.mapper.CityMapper;
import com.ouer.media.dal.model.City;
import com.ouer.media.service.Api.CityService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
public class CityServiceImpl implements CityService {

    private static final Logger logger = LoggerFactory.getLogger(CityServiceImpl.class);


    @Autowired
    CityMapper cityMapper;

    @Cacheable(value = "ouer-media:world:city", key = "#p0", cacheManager = "redisCacheManager")
    @Override
    public City getCity(Integer id) {
        logger.info("getCity:id={} ", id);
        return cityMapper.selectByPrimaryKey(id);
    }

    @CachePut(value = "ouer-media:world:city", key = "#p0.id", cacheManager = "redisCacheManager")
    @Override
    public City updateData(City city) {
        cityMapper.updateByPrimaryKeySelective(city);
        logger.info("updateData:id={},population={}", city.id, city.population);
        return city;
    }

    @Bean
    public KeyGenerator keyGenerator() {
        return (o, method, params) -> {
            /*StringBuilder sb = new StringBuilder();
            sb.append(o.getClass().getName()); // 类目
            sb.append(method.getName()); // 方法名
            for(Object param: params){
                sb.append(param.toString()); // 参数名
            }
            return sb.toString();*/

            System.out.println("key:" + params[0]);
            return params[0];
        };
    }
}
