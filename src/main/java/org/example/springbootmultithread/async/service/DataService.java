package org.example.springbootmultithread.async.service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import org.springframework.stereotype.Service;

@Service
public class DataService {

    public String getData() {
        delay();
        return  "Data from DataService";
    }

    public CompletableFuture<String> getDataAsync() {

        return CompletableFuture
                .supplyAsync(this::getData);
    }


    public CompletableFuture<String> getDataFromCacheAsync() {

        return CompletableFuture
                .supplyAsync(this::getDataFromCache);
    }

    public CompletableFuture<String> getDataFromDBAsync() {

        return CompletableFuture
                .supplyAsync(this::getDataFromDB);
    }
    public String getDataFromDB() {
        delay();
        return "Data from DB";
    }
    public String getDataFromCache() {
        delay();
        return "Data from Cache";
    }



    public String CombinedDataAsync() {
        CompletableFuture<String> getData = getDataAsync();

        CompletableFuture<String> getDataFromDB = getDataFromDBAsync();

        CompletableFuture<String> getDataFromCache = getDataFromCacheAsync();

        String getDataJoin = getData.join();
        String getDataFromDBJoin = getDataFromDB.join();
        String getDataFromCacheJoin = getDataFromCache.join();
        return getDataJoin+getDataFromDBJoin+getDataFromCacheJoin;
    }

    public String CombinedDatasync() {
        String getData = getData();

        String getDataFromDB = getDataFromDB();

        String getDataFromCache = getDataFromCache();

        String getDataJoin = getData;
        String getDataFromDBJoin = getDataFromDB;
        String getDataFromCacheJoin = getDataFromCache;
        return getDataJoin+getDataFromDBJoin+getDataFromCacheJoin;
    }

    private static void delay() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
