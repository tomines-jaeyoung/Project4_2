package kr.ac.kopo.project4_2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;

public class MainActivity2 extends AppCompatActivity {

    TextView text1, text2;
    Switch swStart;
    RadioGroup rGroupPet;
    RadioButton rDoDog, rDoCat, rDoRabbit;
    ImageView imgPet;
    Button btnExit, btnReset; // 종료, 처음으로 버튼 변수 추가
    LinearLayout layoutHidden;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        setTitle("애완동물 사진 보기 앱");

        text1 = findViewById(R.id.text1);
        swStart = findViewById(R.id.swStart);
        text2 = findViewById(R.id.text2);
        rGroupPet = findViewById(R.id.rGroupPet);
        rDoDog = findViewById(R.id.rDoDog);
        rDoCat = findViewById(R.id.rDoCat);
        rDoRabbit = findViewById(R.id.rDoRabbit);
        imgPet = findViewById(R.id.imgPet);
        layoutHidden = findViewById(R.id.layoutHidden);

        btnExit = findViewById(R.id.btnExit); // 버튼 연결
        btnReset = findViewById(R.id.btnReset);

        // 1. 스위치 상태 변경 시 가시성 조절
        swStart.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if (isChecked) {
                    layoutHidden.setVisibility(View.VISIBLE);
                } else {
                    layoutHidden.setVisibility(View.INVISIBLE);
                    resetAll(); // 스위치 끄면 초기화
                }
            }
        });

        // 2. 라디오 버튼 선택할 때마다 즉시 이미지 변경 (버튼 클릭 필요 없음)
        rGroupPet.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rDoDog) {
                    imgPet.setImageResource(R.drawable.dog);
                } else if (checkedId == R.id.rDoCat) {
                    imgPet.setImageResource(R.drawable.cat);
                } else if (checkedId == R.id.rDoRabbit) {
                    imgPet.setImageResource(R.drawable.rabbit);
                }
            }
        });

        // 3. 종료 버튼 클릭 시 앱 종료
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        // 4. 처음으로 버튼 클릭 시 다시 초기화
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resetAll();
                swStart.setChecked(false); // 스위치까지 꺼서 초기 상태로
                layoutHidden.setVisibility(View.INVISIBLE);
            }
        });
    }

    // 초기화 로직을 따로 빼서 관리 (중복 코드 방지)
    private void resetAll() {
        rGroupPet.clearCheck();
        imgPet.setImageResource(0);
    }
}