package com.lv.test.infrastructure.dao;

import com.alibaba.fastjson2.JSON;
import com.lv.infrastructure.dao.IGroupBuyDiscountDao;
import com.lv.infrastructure.dao.po.GroupBuyDiscount;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class GroupBuyDiscountDaoTest {

    @Resource
    private IGroupBuyDiscountDao groupBuyDiscountDao;
    

    @Test
    public void test(){
        List<GroupBuyDiscount> groupBuyActivities = groupBuyDiscountDao.queryGroupBuyDiscountList();
        log.info("测试结果：{}", JSON.toJSONString( groupBuyActivities ));
    }
}
