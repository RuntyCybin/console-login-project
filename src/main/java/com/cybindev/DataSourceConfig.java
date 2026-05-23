package com.cybindev;

import javax.sql.DataSource;

import org.postgresql.ds.PGSimpleDataSource;

public class DataSourceConfig {

  public DataSource getDataSource() {
    PGSimpleDataSource ds = new PGSimpleDataSource();
    ds.setServerNames(new String[] { "localhost" });
    ds.setPortNumbers(new int[] { 5432 });
    ds.setDatabaseName("postgres");
    ds.setUser("postgres");
    ds.setPassword("postgres");
    ds.setCurrentSchema("loginproj");
    return ds;
  }

}
