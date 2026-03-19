package cr424ag.nguyenvuonganhtuan.apptodolist;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btnDN,btnDK;
    EditText edtTenDangNhap,edtPassword;
    Integer IDKHLogin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        KhachHangDB khachHangDB = new KhachHangDB(MainActivity.this,"KhachHang.db",null,1);
        btnDN = findViewById(R.id.btnDN);
        btnDK = findViewById(R.id.btnDK);
        edtPassword = findViewById(R.id.edtPassword);
        edtTenDangNhap = findViewById(R.id.edtTenDangNhap);
        btnDN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               KhachHang kh = new KhachHang();
                kh.setTenDangNhap(edtTenDangNhap.getText().toString());
                kh.setPassword(edtPassword.getText().toString());
                if(!kh.getPassword().isEmpty() || !kh.getTenDangNhap().isEmpty()) {
                    if(khachHangDB.CheckLogin(kh)){
                        Toast.makeText(MainActivity.this,"Đăng nhập thành công!",Toast.LENGTH_LONG).show();
                        Intent intent = new Intent(MainActivity.this,HomePageAcvitity.class);
                        int i = khachHangDB.IdUserLogin(kh.getTenDangNhap());
                        intent.putExtra("IdUserLogin",i);
                        startActivity(intent);
                    }else {
                        Toast.makeText(MainActivity.this,"Sai tài khoản hoặc mật khẩu!",Toast.LENGTH_LONG).show();
                    }
                }else {
                    Toast.makeText(MainActivity.this,"Điền thiếu thông tin rồi kìa!",Toast.LENGTH_LONG).show();
                }
            }
        });
        btnDK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,SignUpActivity.class);
                startActivity(intent);
            }
        });

    }
}