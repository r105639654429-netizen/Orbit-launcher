package net.kdt.pojavlaunch;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Orbit-branded entry screen; hands off to Amethyst's real storage and launcher flow. */
public final class OrbitWelcomeActivity extends Activity {
    private static final int BG = Color.rgb(8, 11, 18);
    private static final int PANEL = Color.rgb(17, 24, 39);
    private static final int ICE = Color.rgb(189, 235, 255);
    private static final int MUTED = Color.rgb(139, 154, 175);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(26), dp(28), dp(26), dp(28));
        root.setBackgroundColor(BG);

        TextView brand = new TextView(this);
        brand.setText("ORBIT");
        brand.setTextColor(ICE);
        brand.setTextSize(34);
        brand.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        brand.setLetterSpacing(0.22f);
        brand.setGravity(Gravity.CENTER);
        root.addView(brand, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView subtitle = new TextView(this);
        subtitle.setText("JAVA EDITION  •  MOBILE LAUNCHER");
        subtitle.setTextColor(MUTED);
        subtitle.setTextSize(11);
        subtitle.setLetterSpacing(0.12f);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        subtitleParams.bottomMargin = dp(34);
        root.addView(subtitle, subtitleParams);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(22), dp(24), dp(22), dp(22));
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(PANEL);
        cardBg.setCornerRadius(dp(20));
        card.setBackground(cardBg);

        TextView heading = new TextView(this);
        heading.setText("SUA AVENTURA COMEÇA AQUI");
        heading.setTextColor(ICE);
        heading.setTextSize(12);
        heading.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        heading.setLetterSpacing(0.08f);
        card.addView(heading);

        TextView game = new TextView(this);
        game.setText("Minecraft Java");
        game.setTextColor(Color.WHITE);
        game.setTextSize(25);
        game.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        LinearLayout.LayoutParams gameParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        gameParams.topMargin = dp(12);
        card.addView(game, gameParams);

        TextView detail = new TextView(this);
        detail.setText("Versões, perfis e configurações no motor Orbit.");
        detail.setTextColor(MUTED);
        detail.setTextSize(13);
        LinearLayout.LayoutParams detailParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        detailParams.topMargin = dp(6);
        detailParams.bottomMargin = dp(22);
        card.addView(detail, detailParams);

        Button play = new Button(this);
        play.setText("JOGAR");
        play.setTextColor(Color.rgb(7, 17, 27));
        play.setTextSize(16);
        play.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        play.setAllCaps(false);
        GradientDrawable buttonBg = new GradientDrawable();
        buttonBg.setColor(ICE);
        buttonBg.setCornerRadius(dp(14));
        play.setBackground(buttonBg);
        card.addView(play, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(56)));
        play.setOnClickListener(v -> {
            play.setEnabled(false);
            startActivity(new Intent(this, TestStorageActivity.class));
            finish();
        });

        root.addView(card, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView footer = new TextView(this);
        footer.setText("ORBIT LAUNCHER  •  POWERED BY AMETHYST");
        footer.setTextColor(MUTED);
        footer.setTextSize(10);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        footerParams.topMargin = dp(28);
        root.addView(footer, footerParams);

        setContentView(root);
    }

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
