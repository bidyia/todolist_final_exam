package cr424ag.nguyenvuonganhtuan.apptodolist;

import java.io.Serializable;

public class ToDoList implements Serializable {
    private int id,IdKhachHang;
    private String ToDoList,TrangThai;

    public ToDoList(int id, String trangThai) {
        this.id = id;
        TrangThai = trangThai;
    }

    public ToDoList(int id, int idKhachHang, String toDoList, String trangThai) {
        this.id = id;
        IdKhachHang = idKhachHang;
        ToDoList = toDoList;
        TrangThai = trangThai;
    }

    public ToDoList(int idKhachHang, String toDoList, String trangThai) {
        IdKhachHang = idKhachHang;
        ToDoList = toDoList;
        TrangThai = trangThai;
    }

    public ToDoList(String toDoList, String trangThai) {
        ToDoList = toDoList;
        TrangThai = trangThai;
    }
    public ToDoList() {

    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdKhachHang() {
        return IdKhachHang;
    }

    public void setIdKhachHang(int idKhachHang) {
        IdKhachHang = idKhachHang;
    }

    public String getToDoList() {
        return ToDoList;
    }

    public void setToDoList(String toDoList) {
        ToDoList = toDoList;
    }

    public String getTrangThai() {
        return TrangThai;
    }

    public void setTrangThai(String trangThai) {
        TrangThai = trangThai;
    }

}
