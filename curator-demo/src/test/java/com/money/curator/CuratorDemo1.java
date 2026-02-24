package com.money.curator;

import org.apache.curator.RetryPolicy;
import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.CuratorFrameworkFactory;
import org.apache.curator.retry.ExponentialBackoffRetry;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class CuratorDemo1 {
    private static CuratorFramework client;

    @Before
    public void getConnect(){
        RetryPolicy retryPolicy=new ExponentialBackoffRetry(3000,10);
        /*Create a new client
            Params:
            connectString – list of servers to connect to
            sessionTimeoutMs – session timeout
            connectionTimeoutMs – connection timeout
            retryPolicy – retry policy to use
            Returns:
            client
        */
//        CuratorFramework client = CuratorFrameworkFactory.newClient("localhost:2181", 60 * 1000,
//                15 * 1000, retryPolicy);
//        client.start();
        client = CuratorFrameworkFactory.builder()
                .connectString("localhost:2181")
                .sessionTimeoutMs(60 * 1000)
                .connectionTimeoutMs(15 * 1000)
                .retryPolicy(retryPolicy)
                .namespace("it").build();
        client.start();
    }

    @After
    public void closeConnect(){
        if(client!=null){
            client.close();
        }
    }
}
