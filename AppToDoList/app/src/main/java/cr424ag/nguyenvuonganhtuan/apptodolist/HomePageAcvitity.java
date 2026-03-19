package cr424ag.nguyenvuonganhtuan.apptodolist;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class HomePageAcvitity extends AppCompatActivity {
    ListView listView;
    Integer idUser;
    Button btnReload;
    TextView tvHello;
    ToDoListAdapter toDoListAdapter;
    KhachHangDB khachHangDB = new KhachHangDB(HomePageAcvitity.this,"KhachHang.db",null,1);
    ArrayList<ToDoList> lists;
    public void reload(){
        lists = new ArrayList<>(khachHangDB.getAllByUserID(idUser));
        listView = findViewById(R.id.listView);
        ToDoListAdapter toDoListAdapter =new ToDoListAdapter(HomePageAcvitity.this,lists);
        listView.setAdapter(toDoListAdapter);
        registerForContextMenu(listView);
        Toast.makeText(HomePageAcvitity.this,"Đã load lại danh mục !!!",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_page_acvitity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvHello = findViewById(R.id.tvHello);
        Intent intent = getIntent();
        idUser =  intent.getIntExtra("IdUserLogin",0);
        String hello = "Wellcome back! @" + khachHangDB.UserName(idUser);
        tvHello.setText(hello);
        lists = new ArrayList<>(khachHangDB.getAllByUserID(idUser));
        listView = findViewById(R.id.listView);
        ToDoListAdapter toDoListAdapter =new ToDoListAdapter(HomePageAcvitity.this,lists);
        listView.setAdapter(toDoListAdapter);
        registerForContextMenu(listView);
        btnReload = findViewById(R.id.btnReload);
        btnReload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               reload();
            }
        });
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.homepage_menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.add){
            addNew();
        } else if (item.getItemId() ==R.id.logout ) {
            logout();
        }
        return super.onOptionsItemSelected(item);
    }
    public void addNew(){
        AlertDialog alertDialog = new AlertDialog.Builder(HomePageAcvitity.this).create();
        View dialogLayout = getLayoutInflater().inflate(R.layout.addnewtodolist_layout,null);
        EditText something = dialogLayout.findViewById(R.id.edtDo);
        Button btnXN = dialogLayout.findViewById(R.id.btnXN);
        alertDialog.setView(dialogLayout);
        alertDialog.setTitle("Thêm một lịch trình");
        alertDialog.setMessage("Điền thông tin tại đây!!");
        alertDialog.setIcon(R.drawable.img);
        alertDialog.show();
        btnXN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!something.getText().toString().isEmpty()){
                    ToDoList toDoList = new ToDoList();
                    toDoList.setIdKhachHang(idUser);
                    toDoList.setTrangThai("Chưa Hoàn Thành");
                    toDoList.setToDoList(something.getText().toString());
                        khachHangDB.addNew(toDoList);
                        Toast.makeText(HomePageAcvitity.this,"Đã thêm thành công!",Toast.LENGTH_LONG).show();
                        alertDialog.dismiss();
                        reload();
                }else {
                    Toast.makeText(HomePageAcvitity.this,"Nhập đầy đủ thông tin!",Toast.LENGTH_LONG).show();
                }
            }
        });
    }
    public void logout(){
        AlertDialog alertDialog = new AlertDialog.Builder(HomePageAcvitity.this).create();
        View dialogLayout = getLayoutInflater().inflate(R.layout.layout_dangxuat,null);
        alertDialog.setView(dialogLayout);
        Button btncancel = dialogLayout.findViewById(R.id.btncancel);
        Button btndx = dialogLayout.findViewById(R.id.btndangxuat);
        alertDialog.setTitle("Đăng xuất !!! ");
        alertDialog.setIcon(R.drawable.img_1);
        alertDialog.show();
        btndx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(HomePageAcvitity.this,"Đã đăng xuất!",Toast.LENGTH_LONG).show();
                Intent intent1 = new Intent(HomePageAcvitity.this,MainActivity.class);
                startActivity(intent1);
            }
        });
        btncancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                alertDialog.dismiss();
            }
        });
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu,menu);
    }

//    @Override
//    public boolean onContextItemSelected(@NonNull MenuItem item) {
//        int selected = item.getItemId();
//        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
//        if(adapterContextMenuInfo != null){
//            int currPos = adapterContextMenuInfo.position;
//            ToDoList toDoList = (ToDoList) toDoListAdapter.getItem(1);
//            if(selected == R.id.i1){
////                Toast.makeText(HomePageAcvitity.this, "Menu context Thêm " + toDoList.getId(), Toast.LENGTH_SHORT).show();
//                Log.i("AAAA",String.valueOf(toDoList));
//            } else if (selected == R.id.i2) {
//
//            }else {
//
//            }
//        }
//        return super.onContextItemSelected(item);
//    }
}