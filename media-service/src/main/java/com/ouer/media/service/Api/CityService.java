package com.ouer.media.service.Api;

import com.ouer.media.dal.model.City;

public interface CityService {
    City getCity(Integer id);
    City updateData(City city);
}
