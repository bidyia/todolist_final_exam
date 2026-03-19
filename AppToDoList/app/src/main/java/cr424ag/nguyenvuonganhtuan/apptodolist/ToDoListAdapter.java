package cr424ag.nguyenvuonganhtuan.apptodolist;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import java.util.ArrayList;
import java.util.List;

public class ToDoListAdapter extends BaseAdapter {
    Context context;
    ArrayList<ToDoList> toDoLists;
    ToDoList[] arrayToDoList;
    KhachHangDB khachHangDB;
    private int pos;
    Integer id;
    List<Integer> list;
    public ToDoListAdapter(Context context, ArrayList<ToDoList> toDoLists) {
        this.context = context;
        this.toDoLists = toDoLists;
        khachHangDB = new KhachHangDB(context, "KhachHang.db", null, 1);
    }

    public ToDoListAdapter(Context context, ToDoList[] arrayToDoList) {
        this.context = context;
        this.arrayToDoList = arrayToDoList;
    }

    public int getPos() {
        return pos;
    }

    public void setPos(int pos) {
        this.pos = pos;
    }

    @Override
    public int getCount() {
        return toDoLists.size();
    }

    @Override
    public Object getItem(int i) {
        return toDoLists.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }
    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if(view ==null){
            view = LayoutInflater.from(context).inflate(R.layout.todolist_layout,viewGroup,false);
        }
        ToDoList toDoList = (ToDoList) getItem(i);
        TextView tvDo = (TextView)view.findViewById(R.id.tvDo);
        TextView tvStatus = (TextView)view.findViewById(R.id.tvStatus);
        Button btnDone = view.findViewById(R.id.btnHT);
        Button btnXoa = view.findViewById(R.id.btnXoa);
        tvDo.setText(toDoList.getToDoList());
        tvStatus.setText(toDoList.getTrangThai());

        view.setLongClickable(true);

        btnDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                    String a = ((ToDoList) getItem(i)).getToDoList();
                    khachHangDB.editStatus(a);
                    Toast.makeText(context,"Đã Hoàn Thành, bấm Load để cập nhật danh mục " + ((ToDoList) getItem(i)).getToDoList(),Toast.LENGTH_LONG).show();
                }
        });

        btnXoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String a = ((ToDoList) getItem(i)).getToDoList();
                khachHangDB.del(a);
                Toast.makeText(context,"Đã xoá mục, bấm Load để cập nhật danh mục " + ((ToDoList) getItem(i)).getToDoList(),Toast.LENGTH_LONG).show();
            }
        });
        return view;
    }
}
