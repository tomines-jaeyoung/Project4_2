package kr.ac.kopo.project4_2; // 사용자의 프로젝트 패키지명으로 변경

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    TextView text1, text2;
    CheckBox chkStart;
    RadioGroup rGroupPet;
    RadioButton rDoDog, rDoCat, rDoRabbit;
    Button btnOK;
    ImageView imgPet;


    LinearLayout layoutHidden;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("애완동물 사진 보기 앱");


        text1 = findViewById(R.id.text1);
        chkStart = findViewById(R.id.chkStart);

        text2 = findViewById(R.id.text2);
        rGroupPet = findViewById(R.id.rGroupPet);
        rDoDog = findViewById(R.id.rDoDog);
        rDoCat = findViewById(R.id.rDoCat);
        rDoRabbit = findViewById(R.id.rDoRabbit);

        btnOK = findViewById(R.id.btnOK);
        imgPet = findViewById(R.id.imgPet);


        layoutHidden = findViewById(R.id.layoutHidden);


        chkStart.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {

                if (isChecked) {

                    layoutHidden.setVisibility(View.VISIBLE);
                } else {

                    layoutHidden.setVisibility(View.INVISIBLE);


                    rGroupPet.clearCheck();
                    imgPet.setImageResource(0);
                }
            }
        });

        btnOK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int checkedId = rGroupPet.getCheckedRadioButtonId();

                if (checkedId == R.id.rDoDog) {
                    imgPet.setImageResource(R.drawable.dog);
                } else if (checkedId == R.id.rDoCat) {
                    imgPet.setImageResource(R.drawable.cat);
                } else if (checkedId == R.id.rDoRabbit) {
                    imgPet.setImageResource(R.drawable.rabbit);
                } else {

                    Toast.makeText(getApplicationContext(), "먼저 동물을 선택하세요", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}