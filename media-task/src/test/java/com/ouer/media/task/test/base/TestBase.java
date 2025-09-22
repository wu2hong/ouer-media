package com.ouer.media.task.test.base;

import com.ouer.media.task.bootstrap.App;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.context.web.WebAppConfiguration;

/**
 * 数据层单元测试基类
 *
 * @author dijun@ixiaopu.com
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {App.class})
@WebAppConfiguration
@ActiveProfiles("prod")
public abstract class TestBase {

    protected Logger logger = LoggerFactory.getLogger(getClass());

}
