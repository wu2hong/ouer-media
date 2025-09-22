package com.ouer.media.task.test;

import com.ouer.media.service.Api.CityService;
import com.ouer.media.task.controller.CityController;
import com.ouer.media.task.test.base.TestBase;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

/*@WebMvcTest(CityController.class)
@AutoConfigureMockMvc*/
public class ControllerTest extends TestBase {

    @Autowired
    private CityController cityController;

    /*@Autowired
    private CityService cityService;*/

    private MockMvc mockMvc;

    @Before
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(cityController).build();
    }

    @Test
    public void get() throws Exception {
        String getPath = "/city/get/" + 1905;
        MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get(getPath))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andDo(MockMvcResultHandlers.print())
                .andReturn();

        logger.info(mvcResult.getResponse().getContentAsString());
    }

    /*@Test
    public void testHello() throws Exception {
        Mockito.when(cityService.getCity(1905)).thenReturn(null);
        mockMvc.perform(MockMvcRequestBuilders.get("/city/get/1905"))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string("Mock hello"));
    }*/
}
