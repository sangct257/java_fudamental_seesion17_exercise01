package org.example.dao;

import org.example.db.DBUtility;
import org.example.entity.Movie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieManagement {

    public boolean addMovie(String title, String director, int year){
        boolean flag = false;
        Connection con;
        CallableStatement cstmt = null;

        con = DBUtility.openConection();
        try {
            cstmt = con.prepareCall("call proc_add_movie(?,?,?)");
            cstmt.setString(1,title);
            cstmt.setString(2,director);
            cstmt.setInt(3,year);
            cstmt.execute();
            flag = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossConnection(null,cstmt,con);
        }
        return flag;
    }

    public List<Movie> listMovies(){
        List<Movie> list = new ArrayList<>();
        Connection con;
        CallableStatement ctmt = null;
        ResultSet rs = null;
        con = DBUtility.openConection();
        try {
            con.setAutoCommit(false);
            ctmt = con.prepareCall("call proc_list_movies(?)");
            ctmt.registerOutParameter(1,Types.REF_CURSOR);
            ctmt.execute();

            rs = (ResultSet) ctmt.getObject(1);
            while (rs.next()){
                Movie movie = new Movie();
                movie.setId(rs.getInt("id"));
                movie.setTitle(rs.getString("title"));
                movie.setDirector(rs.getString("director"));
                movie.setYear(rs.getInt("year"));

                list.add(movie);
            }
            con.commit();
        } catch (SQLException e) {
            try {
                if (con != null) con.rollback();
            }
            catch (SQLException ex) {
                ex.printStackTrace();
            }
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossConnection(rs,ctmt,con);
        }
        return list;
    }

    public boolean updateMovie(int id, String title, String director, int year){
        boolean flag = false;
        Connection con;
        CallableStatement cstmt = null;

        con = DBUtility.openConection();
        try {
            cstmt = con.prepareCall("call proc_update_movie(?,?,?,?)");
            cstmt.setInt(1,id);
            cstmt.setString(2,title);
            cstmt.setString(3,director);
            cstmt.setInt(4,year);
            cstmt.execute();
            flag = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossConnection(null,cstmt,con);
        }

        return flag;
    }

    public boolean deleteMovie(int id){
        boolean flag = false;
        Connection con;
        CallableStatement cstmt = null;

        con = DBUtility.openConection();

        try {
            cstmt = con.prepareCall("call proc_delete_movie(?)");
            cstmt.setInt(1,id);
            cstmt.execute();
            flag = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            DBUtility.clossConnection(null,cstmt,con);
        }
        return flag;
    }

}
