package com.phantomspush2948;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

public class OverlayService extends Service {

    private WindowManager manager;
    private View panel;

    @Override
    public void onCreate() {
        super.onCreate();

        manager = (WindowManager) getSystemService(WINDOW_SERVICE);

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(18, 14, 18, 14);
        box.setBackgroundColor(Color.rgb(20, 24, 38));

        TextView title = new TextView(this);
        title.setText("PHANTOMS PUSH 2948  ✕");
        title.setTextColor(Color.WHITE);
        title.setTextSize(16);
        box.addView(title);

        title.setOnClickListener(v -> stopSelf());

        TextView elixir = new TextView(this);
        elixir.setText("Эликсир соперника: --");
        elixir.setTextColor(Color.rgb(190, 150, 255));
        elixir.setTextSize(18);
        box.addView(elixir);

        TextView cards = new TextView(this);
        cards.setText(
            "КОЛОДА СОПЕРНИКА\n\n" +
            "1. Неизвестно     5. Неизвестно\n" +
            "2. Неизвестно     6. Неизвестно\n" +
            "3. Неизвестно     7. Неизвестно\n" +
            "4. Неизвестно     8. Неизвестно"
        );
        cards.setTextColor(Color.WHITE);
        cards.setTextSize(14);
        box.addView(cards);

        panel = box;

        WindowManager.LayoutParams params =
            new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
            );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 20;
        params.y = 150;

        box.setOnTouchListener(new View.OnTouchListener() {
            private int startX, startY;
            private float touchX, touchY;

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        startX = params.x;
                        startY = params.y;
                        touchX = event.getRawX();
                        touchY = event.getRawY();
                        return true;

                    case MotionEvent.ACTION_MOVE:
                        params.x = startX + (int)(event.getRawX() - touchX);
                        params.y = startY + (int)(event.getRawY() - touchY);
                        manager.updateViewLayout(panel, params);
                        return true;
                }
                return false;
            }
        });

        manager.addView(panel, params);
    }

    @Override
    public void onDestroy() {
        if (panel != null) {
            manager.removeView(panel);
            panel = null;
        }
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
