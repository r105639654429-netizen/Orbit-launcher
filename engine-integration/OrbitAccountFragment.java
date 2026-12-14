package net.kdt.pojavlaunch.fragments;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import net.kdt.pojavlaunch.Tools;
import net.kdt.pojavlaunch.extra.ExtraConstants;
import net.kdt.pojavlaunch.extra.ExtraCore;

import java.io.File;
import java.util.regex.Pattern;

/** Orbit's original account hub. Authentication providers remain handled by the engine. */
public final class OrbitAccountFragment extends Fragment {
    public static final String TAG = "ORBIT_ACCOUNT_HUB";
    private static final int BG = Color.rgb(7, 12, 22);
    private static final int PANEL = Color.rgb(15, 25, 41);
    private static final int PANEL2 = Color.rgb(19, 34, 53);
    private static final int ICE = Color.rgb(189, 235, 255);
    private static final int BLUE = Color.rgb(76, 178, 235);
    private static final int WHITE = Color.rgb(239, 247, 255);
    private static final int MUTED = Color.rgb(133, 154, 179);
    private LinearLayout root;
    private EditText username;
    private LinearLayout localForm;

    public OrbitAccountFragment() { super(); }

    @Nullable
    @Override
    public View onCreateView(@NonNull android.view.LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle state) {
        Context c = requireContext();
        ScrollView scroll = new ScrollView(c);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);
        root = new LinearLayout(c);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(22), dp(20), dp(28));
        scroll.addView(root);

        TextView back = text("‹   VOLTAR AO ORBIT", 11, BLUE, true);
        back.setPadding(0, dp(4), 0, dp(16));
        back.setOnClickListener(v -> Tools.swapFragment(requireActivity(), OrbitDashboardFragment.class, "ORBIT_DASHBOARD", null));
        root.addView(back);

        TextView eyebrow = text("ORBIT  /  IDENTIDADE", 10, BLUE, true);
        eyebrow.setLetterSpacing(.16f);
        root.addView(eyebrow);

        TextView heading = text("Seu acesso.", 31, WHITE, true);
        LinearLayout.LayoutParams hp = lp(-1, -2);
        hp.topMargin = dp(9);
        root.addView(heading, hp);

        TextView intro = text("Escolha como deseja entrar no seu mundo.", 13, MUTED, false);
        LinearLayout.LayoutParams ip = lp(-1, -2);
        ip.topMargin = dp(5);
        ip.bottomMargin = dp(22);
        root.addView(intro, ip);

        addProvider("01", "MICROSOFT", "Entrar com sua conta Microsoft", "RECOMENDADO", true,
                () -> Tools.swapFragment(requireActivity(), MicrosoftLoginFragment.class, MicrosoftLoginFragment.TAG, null));
        addProvider("02", "PERFIL LOCAL", "Jogar com um nome offline", "SEM LOGIN MICROSOFT", false,
                this::showLocalForm);

        localForm = new LinearLayout(c);
        localForm.setOrientation(LinearLayout.VERTICAL);
        localForm.setPadding(dp(16), dp(16), dp(16), dp(16));
        localForm.setBackground(panel(PANEL, Color.rgb(57, 105, 145), 17));
        localForm.setVisibility(View.GONE);
        LinearLayout.LayoutParams fp = lp(-1, -2);
        fp.topMargin = dp(12);
        root.addView(localForm, fp);

        TextView localTitle = text("CRIAR PERFIL LOCAL", 11, ICE, true);
        localForm.addView(localTitle);
        TextView hint = text("Use um nome de 3 a 16 caracteres: letras, números ou _.", 11, MUTED, false);
        LinearLayout.LayoutParams hintLp = lp(-1, -2);
        hintLp.topMargin = dp(6);
        localForm.addView(hint, hintLp);

        username = new EditText(c);
        username.setSingleLine(true);
        username.setTextSize(15);
        username.setTextColor(WHITE);
        username.setHintTextColor(MUTED);
        username.setHint("Seu nome no jogo");
        username.setSelectAllOnFocus(true);
        username.setPadding(dp(13), 0, dp(13), 0);
        username.setBackground(panel(PANEL2, Color.rgb(55, 83, 111), 11));
        LinearLayout.LayoutParams userLp = lp(-1, 52);
        userLp.topMargin = dp(14);
        localForm.addView(username, userLp);

        Button create = button("USAR ESTE PERFIL", true);
        LinearLayout.LayoutParams createLp = lp(-1, 50);
        createLp.topMargin = dp(12);
        localForm.addView(create, createLp);
        create.setOnClickListener(v -> submitLocalProfile());

        TextView note = text("PERFIS LOCAIS NÃO AUTENTICAM SERVIDORES QUE EXIGEM CONTA MICROSOFT.", 9, MUTED, true);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams noteLp = lp(-1, -2);
        noteLp.topMargin = dp(22);
        root.addView(note, noteLp);
        return scroll;
    }

    private void addProvider(String number, String title, String detail, String tag,
                             boolean primary, Runnable action) {
        LinearLayout card = new LinearLayout(requireContext());
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(16), dp(15), dp(16), dp(15));
        card.setBackground(panel(primary ? PANEL : PANEL2,
                primary ? BLUE : Color.rgb(42, 65, 91), 16));
        LinearLayout.LayoutParams cp = lp(-1, -2);
        cp.bottomMargin = dp(11);
        root.addView(card, cp);

        LinearLayout top = new LinearLayout(requireContext());
        top.setGravity(Gravity.CENTER_VERTICAL);
        card.addView(top);
        TextView index = text(number, 11, BLUE, true);
        top.addView(index, new LinearLayout.LayoutParams(dp(35), -2));
        TextView name = text(title, 13, ICE, true);
        top.addView(name, new LinearLayout.LayoutParams(0, -2, 1));
        TextView badge = text(tag, 8, primary ? BLUE : MUTED, true);
        top.addView(badge);

        TextView desc = text(detail, 11, MUTED, false);
        LinearLayout.LayoutParams dp = lp(-1, -2);
        dp.topMargin = dp(8);
        card.addView(desc, dp);

        TextView choose = text(primary ? "CONECTAR CON MICROSOFT   →" : "CONTINUAR OFFLINE   →", 10, ICE, true);
        LinearLayout.LayoutParams chooseLp = lp(-1, -2);
        chooseLp.topMargin = dp(15);
        card.addView(choose, chooseLp);
        card.setOnClickListener(v -> action.run());
    }

    private void showLocalForm() {
        localForm.setVisibility(View.VISIBLE);
        username.requestFocus();
        username.post(() -> {
            android.view.inputmethod.InputMethodManager imm =
                    (android.view.inputmethod.InputMethodManager) requireContext().getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) imm.showSoftInput(username, android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT);
        });
    }

    private void submitLocalProfile() {
        String name = username.getText().toString().trim();
        if (!Pattern.matches("^[a-zA-Z0-9_]{3,16}$", name)) {
            username.setError("Use de 3 a 16 letras, números ou _.");
            return;
        }
        if (new File(Tools.DIR_ACCOUNT_NEW + "/" + name + ".json").exists()) {
            username.setError("Esse perfil já existe.");
            return;
        }
        ExtraCore.setValue(ExtraConstants.MOJANG_LOGIN_TODO, new String[]{name, ""});
        Tools.swapFragment(requireActivity(), MainMenuFragment.class, MainMenuFragment.TAG, null);
    }

    private Button button(String title, boolean primary) {
        Button b = new Button(requireContext());
        b.setText(title);
        b.setAllCaps(false);
        b.setTextSize(12);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setTextColor(primary ? Color.rgb(5, 17, 29) : ICE);
        b.setBackground(panel(primary ? ICE : PANEL2, primary ? ICE : BLUE, 12));
        return b;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(requireContext());
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        return t;
    }

    private GradientDrawable panel(int color, int stroke, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        d.setStroke(dp(1), stroke);
        return d;
    }

    private LinearLayout.LayoutParams lp(int w, int h) {
        return new LinearLayout.LayoutParams(w < 0 ? w : dp(w), h < 0 ? h : dp(h));
    }

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + .5f);
    }
}
