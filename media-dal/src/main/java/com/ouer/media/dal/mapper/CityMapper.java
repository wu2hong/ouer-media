package com.ouer.media.dal.mapper;

import com.ouer.media.dal.model.*;

public interface CityMapper {
    City selectByPrimaryKey(Integer id);
    void updateByPrimaryKeySelective(City city);
}
