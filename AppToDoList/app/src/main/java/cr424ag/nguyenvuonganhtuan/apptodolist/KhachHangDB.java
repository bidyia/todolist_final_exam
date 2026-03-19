package cr424ag.nguyenvuonganhtuan.apptodolist;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class KhachHangDB extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "KhachHang.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_KHACHHANG = "KhachHang";
    private static final String TABLE_TODOLIST = "ToDoList";
    private static final String COLUMN_ID = "id";
    //KhachHangTable
    private static final String COL_TEN_DANG_NHAP = "TenDangNhap";
    private static final String COL_SO_DIEN_THOAI = "SDT";
    private static final String COL_PASSWORD = "Password";
    //ToDoListTable
    private static final String COL_ID_KH = "IdKhachHang";
    private static final String COL_TO_DO_LIST = "ToDoList";
    private static final String COL_STATUS = "TrangThai";
    public KhachHangDB(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        //CREATE_KHACHHANG_TABLE
        String createKhachHangtable = "CREATE TABLE " + TABLE_KHACHHANG + " ("+
                COLUMN_ID +  " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_TEN_DANG_NHAP + " TEXT NOT NULL UNIQUE, " +
                COL_SO_DIEN_THOAI + " TEXT NOT NULL, " +
                COL_PASSWORD + " TEXT NOT NULL);";
        //CREATE_TO_DO_LIST_TABLE
        String createToDoListtable = "CREATE TABLE " + TABLE_TODOLIST + " ("+
                COLUMN_ID +  " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_ID_KH + " INTEGER NOT NULL, " +
                COL_TO_DO_LIST + " TEXT NOT NULL UNIQUE, " +
                COL_STATUS + " TEXT NOT NULL);";
        sqLiteDatabase.execSQL(createKhachHangtable);
        sqLiteDatabase.execSQL(createToDoListtable);
    }
    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS "  + TABLE_KHACHHANG);
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS "  + TABLE_TODOLIST);
        onCreate(sqLiteDatabase);
    }
//Khach_Hang
    public void addNewKH(KhachHang khachHang){
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_TEN_DANG_NHAP, khachHang.getTenDangNhap());
        contentValues.put(COL_SO_DIEN_THOAI, khachHang.getSDT());
        contentValues.put(COL_PASSWORD,khachHang.getPassword());

        db.insert(TABLE_KHACHHANG,null,contentValues);
        db.close();
    }
    public void editKH(KhachHang khachHang){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_TEN_DANG_NHAP, khachHang.getTenDangNhap());
        contentValues.put(COL_SO_DIEN_THOAI, khachHang.getSDT());
        contentValues.put(COL_PASSWORD,khachHang.getPassword());
        db.update(TABLE_KHACHHANG,contentValues, COLUMN_ID + " =?", new String[]{String.valueOf(khachHang.getId())});
        db.close();
    }
    public void delKH(String KHID){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_KHACHHANG,COLUMN_ID + " =?",new String[]{KHID});
        db.close();
    }
    public boolean CheckLogin(KhachHang khachHang){
        SQLiteDatabase db = this.getReadableDatabase();
        String query = " SELECT * FROM " +  TABLE_KHACHHANG+ " WHERE "+ COL_TEN_DANG_NHAP+ " =? AND " + COL_PASSWORD + " = ?" ;
        Cursor cursor = db.rawQuery(query, new String[]{khachHang.getTenDangNhap(), khachHang.getPassword()});
        boolean isLogged = cursor.getCount()>0;
        cursor.close();
        db.close();
        return isLogged;
    }
    public boolean CheckUser(String TenDangNhap){
        SQLiteDatabase db = this.getReadableDatabase();
        String query = " SELECT * FROM " +  TABLE_KHACHHANG+ " WHERE "+ COL_TEN_DANG_NHAP+ " =? " ;
        Cursor cursor = db.rawQuery(query, new String[]{TenDangNhap});
        Boolean CheckUser = cursor.getCount() ==0;
        cursor.close();
        db.close();
        return CheckUser;

    }
    public int IdUserLogin(String TenDangNhap){
        int id = -1;
        SQLiteDatabase db = this.getReadableDatabase();
        String query = " SELECT " + COLUMN_ID + " FROM " +  TABLE_KHACHHANG+ " WHERE "+ COL_TEN_DANG_NHAP+ " =?";
        Cursor cursor = db.rawQuery(query, new String[]{TenDangNhap});
        if(cursor.moveToFirst()){
            id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
        }
        cursor.close();
        db.close();
        return id;
    }


    public String UserName(int IdUser){
        String Username ="";
        SQLiteDatabase db = this.getReadableDatabase();
        String query = " SELECT " + COL_TEN_DANG_NHAP + " FROM " +  TABLE_KHACHHANG+ " WHERE "+ COLUMN_ID+ " =?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(IdUser)});
        if(cursor.moveToFirst()){
            Username = cursor.getString(cursor.getColumnIndexOrThrow(COL_TEN_DANG_NHAP));
        }
        cursor.close();
        db.close();
        return  Username;
    }
    //TO_DO_LIST
    public boolean checkToDoList(String tdl){
        SQLiteDatabase db = this.getReadableDatabase();
        String query = " SELECT * FROM " +  TABLE_TODOLIST+ " WHERE "+ COL_TO_DO_LIST+ " =? " ;
        Cursor cursor = db.rawQuery(query, new String[]{tdl});
        if(cursor.getCount() ==0) {
            return true;
        };
        cursor.close();
        db.close();
        return false;
    }
    public List<Integer> getAllID(){
        List<Integer> integers = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_TODOLIST;
        Cursor cursor = db.rawQuery(query, null);
        if (cursor.moveToFirst()) {
            do {
                integers.add(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return integers;
    }
    public void addNew(ToDoList toDoList){
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_ID_KH, toDoList.getIdKhachHang());
        contentValues.put(COL_TO_DO_LIST, toDoList.getToDoList());
        contentValues.put(COL_STATUS,toDoList.getTrangThai());

        db.insert(TABLE_TODOLIST,null,contentValues);
        db.close();
    }
    public void edit(ToDoList toDoList){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_ID_KH, toDoList.getIdKhachHang());
        contentValues.put(COL_TO_DO_LIST, toDoList.getToDoList());
        contentValues.put(COL_STATUS,toDoList.getTrangThai());
        db.update(TABLE_TODOLIST,contentValues, COLUMN_ID + " =?", new String[]{String.valueOf(toDoList.getId())});
        db.close();
    }
    public void editStatus(String ten){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_STATUS,"Đã Hoàn Thành");
        db.update(TABLE_TODOLIST,contentValues, COL_TO_DO_LIST + " =?", new String[]{String.valueOf(ten)});
        db.close();
    }
    public void del(String TDLID){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_TODOLIST,COL_TO_DO_LIST + " =?",new String[]{TDLID});
        db.close();
    }
    public ArrayList<ToDoList> getAllByUserID(int KHID){
        ArrayList<ToDoList> toDoLists = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = " SELECT * FROM " + TABLE_TODOLIST + " WHERE "+ COL_ID_KH + " =?";
        Cursor cursor = db.rawQuery(query,new String[]{String.valueOf(KHID)});
        if (cursor.moveToFirst()) {
            do {
                ToDoList toDoList = new ToDoList();
                toDoList.setToDoList(cursor.getString(cursor.getColumnIndexOrThrow(COL_TO_DO_LIST)));
                toDoList.setTrangThai(cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUS)));
                toDoLists.add(toDoList);
            }while (cursor.moveToNext());

        }
        cursor.close();
        db.close();
        return toDoLists;
    }

}
