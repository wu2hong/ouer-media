package com.ouer.media.task.controller;

import com.ouer.media.dal.model.City;
import com.ouer.media.service.Api.CityService;
import com.ouer.media.task.model.ResultBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/city")
public class CityController {

    private static final Logger logger = LoggerFactory.getLogger(CityController.class);

    @Autowired
    private CityService cityService;

    @RequestMapping("/get/{id}")
    public ResultBean<City> getCity(@PathVariable Integer id) {
        return ResultBean.success(cityService.getCity(id));
    }

    @RequestMapping("/update/{id}/{population}")
    public ResultBean<City> updatePopulation(@PathVariable Integer id, @PathVariable Integer population) {
        City city = cityService.getCity(id);
        if (city != null) {
            city.population = population;
            cityService.updateData(city);
        }
        return ResultBean.success(city);
    }
}
