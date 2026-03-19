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

public class SignUpActivity extends AppCompatActivity {
    EditText TenDangNhap,SDT,Password;
    Button btnQLDN,btnDK;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        KhachHangDB khachHangDB = new KhachHangDB(SignUpActivity.this,"KhachHang.db",null,1);
        TenDangNhap = findViewById(R.id.edtTenDangNhap);
        SDT = findViewById(R.id.edtSDT);
        Password = findViewById(R.id.edtPassword);
        btnQLDN = findViewById(R.id.btnQLDN);
        btnDK = findViewById(R.id.btnDK);
        btnDK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                KhachHang kh = new KhachHang();
                kh.setTenDangNhap(TenDangNhap.getText().toString());
                kh.setSDT(SDT.getText().toString());
                kh.setPassword(Password.getText().toString());
                if(!kh.getPassword().isEmpty() || !kh.getSDT().isEmpty() || !kh.getTenDangNhap().isEmpty()){
                    if(khachHangDB.CheckUser(kh.getTenDangNhap())){
                        khachHangDB.addNewKH(kh);
                        Toast.makeText(SignUpActivity.this,"Đăng ký tài khoản thành công!",Toast.LENGTH_LONG).show();
                        Intent intent = new Intent(SignUpActivity.this,MainActivity.class);
                        startActivity(intent);
                    }else{
                        Toast.makeText(SignUpActivity.this,"Tài khoản được đăng ký rồi!",Toast.LENGTH_LONG).show();
                }
                }else {
                    Toast.makeText(SignUpActivity.this,"Điền thiếu thông tin gòi bạn oi!",Toast.LENGTH_LONG).show();

                }


            }
        });
        btnQLDN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SignUpActivity.this,MainActivity.class);
                startActivity(intent);
            }
        });
    }
}