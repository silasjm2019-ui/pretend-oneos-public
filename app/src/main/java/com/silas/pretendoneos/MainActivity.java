package com.silas.pretendoneos;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class MainActivity extends Activity {

    static class Os {
        final String name, tag, letter;
        final int c1, c2;
        Os(String n, String t, String l, int a, int b) { name = n; tag = t; letter = l; c1 = a; c2 = b; }
    }

    static final Os[] OSES = {
        new Os("Android 18", "The newest pretend Android", "18", 0xFF0B8043, 0xFF34A853),
        new Os("ColorOS", "Bright and colourful", "C", 0xFF0B57D0, 0xFF4FC3F7),
        new Os("OriginOS", "Smooth widgets everywhere", "O", 0xFF5E35B1, 0xFF9575CD),
        new Os("NothingOS", "Black, white and dotty", "N", 0xFF111111, 0xFF616161),
        new Os("Pixel", "Clean Google style", "P", 0xFF1A73E8, 0xFF8AB4F8),
        new Os("Infinity X", "Endless customising", "X", 0xFFAD1457, 0xFFFF6F00),
        new Os("LineageOS", "Free and open", "L", 0xFF167C80, 0xFF4DB6AC),
        new Os("HyperOS", "Fast and glassy", "H", 0xFFFF6900, 0xFFFFB74D),
        new Os("Bliss OS 16", "Blissful Android 16", "B16", 0xFF00695C, 0xFF26A69A),
        new Os("Bliss OS 17", "Blissful Android 17", "B17", 0xFF283593, 0xFF5C6BC0),
        new Os("Bliss OS 18", "Blissful Android 18", "B18", 0xFF6A1B9A, 0xFFAB47BC),
        new Os("One UI", "Your pretend Samsung home", "1", 0xFF1428A0, 0xFF3D5AFE),
    };

    static final String[] DEVICES = {"Galaxy S25 Ultra (pretend)", "Galaxy Z Flip7 (pretend)", "Galaxy A15 (pretend)"};
    static final String[] ONEUI_APPS = {"Phone", "Messages", "Camera", "Photos", "Clock", "Browser", "Music", "Calculator", "Notes", "Weather", "Games", "Files"};

    SharedPreferences prefs;
    final Handler handler = new Handler(Looper.getMainLooper());
    String screen = "list";
    Os currentOs = OSES[11];

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = getSharedPreferences("pretend_oneos", MODE_PRIVATE);
        showList();
    }

    @Override public void onBackPressed() {
        if (screen.equals("home")) { backToOneUi(); }
        else if (screen.equals("boot")) { toast("Pretend booting, tech user support — one moment"); }
        else super.onBackPressed();
    }

    // ---------- state ----------
    Set<String> set(String key) { return new HashSet<>(prefs.getStringSet(key, new HashSet<>())); }
    void saveSet(String key, Set<String> v) { prefs.edit().putStringSet(key, v).apply(); }
    boolean rootOn() { return prefs.getBoolean("root", false); }
    int device() { return prefs.getInt("device", 0); }

    boolean supported(Os os) {
        int d = device();
        if (d == 0) return true;
        if (d == 1) return !os.name.equals("Android 18") && !os.name.equals("Bliss OS 18");
        return Arrays.asList("Pixel", "LineageOS", "Infinity X", "Bliss OS 16", "One UI").contains(os.name);
    }

    // ---------- small UI helpers ----------
    int dp(int v) { return Math.round(v * getResources().getDisplayMetrics().density); }

    GradientDrawable round(int color, int radius) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color); g.setCornerRadius(dp(radius));
        return g;
    }

    GradientDrawable gradient(int a, int b) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{a, b});
        return g;
    }

    TextView text(String s, int sp, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(sp); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    Button bigButton(String label, int bg, int fg) {
        Button b = new Button(this);
        b.setText(label); b.setTextSize(17); b.setTextColor(fg);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setBackground(round(bg, 26));
        b.setAllCaps(false);
        b.setMinHeight(dp(56));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, dp(6), 0, dp(6));
        b.setLayoutParams(lp);
        return b;
    }

    TextView badge(String s, int bg, int fg) {
        TextView t = text(s, 13, fg, true);
        t.setBackground(round(bg, 20));
        t.setPadding(dp(12), dp(6), dp(12), dp(6));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, dp(4), dp(8), dp(4));
        t.setLayoutParams(lp);
        return t;
    }

    LinearLayout column(int pad) {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp(pad), dp(pad), dp(pad), dp(pad));
        return l;
    }

    void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_LONG).show(); }

    // ---------- OneOS list screen ----------
    void showList() {
        screen = "list";
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(0xFFF2F4F7);
        LinearLayout root = column(18);

        root.addView(text("OneOS", 40, 0xFF111111, true));
        root.addView(text("Pretend edition for tech user support", 17, 0xFF444444, false));

        LinearLayout badges = new LinearLayout(this);
        badges.setOrientation(LinearLayout.HORIZONTAL);
        badges.addView(badge("Bootloader: Locked", 0xFF1428A0, Color.WHITE));
        badges.addView(badge(rootOn() ? "Pretend root: Active" : "Pretend root: Off",
            rootOn() ? 0xFF0B8043 : 0xFFDDDDDD, rootOn() ? Color.WHITE : 0xFF333333));
        root.addView(badges);

        LinearLayout safe = column(14);
        safe.setBackground(round(Color.WHITE, 24));
        safe.addView(text("Safe and pretend", 19, 0xFF111111, true));
        safe.addView(text("No real root, no bootloader unlock, no flashing. "
            + "Your real tablet never changes — every OS here is pretend, "
            + "and your One UI things stay right where you left them.", 15, 0xFF444444, false));
        Button rootBtn = bigButton(rootOn() ? "Turn pretend root off" : "Get pretend temporary root",
            rootOn() ? 0xFFE8EAED : 0xFF1428A0, rootOn() ? 0xFF111111 : Color.WHITE);
        rootBtn.setOnClickListener(v -> {
            prefs.edit().putBoolean("root", !rootOn()).apply();
            toast(rootOn() ? "Pretend root is active (still totally pretend)" : "Pretend root is off");
            showList();
        });
        safe.addView(rootBtn);
        Button deviceBtn = bigButton("Pretend device: " + DEVICES[device()], 0xFFE8EAED, 0xFF111111);
        deviceBtn.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("Choose a pretend device")
            .setItems(DEVICES, (d, which) -> {
                prefs.edit().putInt("device", which).apply();
                showList();
            }).show());
        safe.addView(deviceBtn);
        root.addView(safe);

        root.addView(text("Choose an OS to boot", 24, 0xFF111111, true));
        root.addView(text("12 pretend OSes. Download, set up, then boot — just like the real OneOS.", 15, 0xFF555555, false));

        Set<String> downloaded = set("downloaded");
        Set<String> setup = set("setup");
        for (Os os : OSES) root.addView(osCard(os, downloaded, setup));

        Button bring = bigButton("Bring apps from One UI", 0xFFE8EAED, 0xFF111111);
        bring.setOnClickListener(v -> bringAppsDialog(null));
        root.addView(bring);

        Button remove = bigButton("Remove OneOS data", 0xFFFCE8E6, 0xFFB3261E);
        remove.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("Remove OneOS data?")
            .setMessage("This deletes every pretend download, setup and brought-over app inside Pretend OneOS. Your One UI things stay safe.")
            .setPositiveButton("Remove", (d, w) -> {
                prefs.edit().clear().apply();
                toast("OneOS data removed. One UI is untouched.");
                showList();
            })
            .setNegativeButton("Keep it", null).show());
        root.addView(remove);

        root.addView(text("Pretend OneOS — made for tech user support. Ask a grown-up before installing apps.", 13, 0xFF777777, false));
        scroll.addView(root);
        setContentView(scroll);
    }

    View osCard(Os os, Set<String> downloaded, Set<String> setup) {
        LinearLayout card = column(16);
        card.setBackground(round(Color.WHITE, 28));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, dp(8), 0, dp(8));
        card.setLayoutParams(lp);

        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);
        TextView icon = text(os.letter, os.letter.length() > 1 ? 20 : 26, Color.WHITE, true);
        icon.setGravity(Gravity.CENTER);
        icon.setBackground(gradient(os.c1, os.c2));
        icon.setLayoutParams(new LinearLayout.LayoutParams(dp(64), dp(64)));
        top.addView(icon);
        LinearLayout titles = column(10);
        titles.addView(text(os.name, 23, 0xFF111111, true));
        titles.addView(text(os.tag, 15, 0xFF555555, false));
        top.addView(titles);
        card.addView(top);

        boolean sup = supported(os);
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.addView(badge(sup ? "Supported" : "Unsupported on this device",
            sup ? 0xFFE6F4EA : 0xFFFCE8E6, sup ? 0xFF137333 : 0xFFB3261E));
        if (downloaded.contains(os.name)) row.addView(badge("Downloaded", 0xFFE8F0FE, 0xFF1A56DB));
        if (setup.contains(os.name)) row.addView(badge("Set up", 0xFFE8F0FE, 0xFF1A56DB));
        card.addView(row);

        if (!sup) {
            card.addView(text("Pick a different pretend device above to try this one.", 14, 0xFF777777, false));
            return card;
        }
        if (os.name.equals("One UI")) {
            Button b = bigButton("Boot into One UI", os.c1, Color.WHITE);
            b.setOnClickListener(v -> boot(os));
            card.addView(b);
        } else if (!downloaded.contains(os.name)) {
            Button b = bigButton("Download " + os.name, os.c1, Color.WHITE);
            b.setOnClickListener(v -> download(os));
            card.addView(b);
        } else if (!setup.contains(os.name)) {
            Button b = bigButton("Set up " + os.name, os.c1, Color.WHITE);
            b.setOnClickListener(v -> setupOs(os));
            card.addView(b);
        } else {
            Button b = bigButton("Boot into " + os.name, os.c1, Color.WHITE);
            b.setOnClickListener(v -> boot(os));
            card.addView(b);
        }
        return card;
    }

    // ---------- pretend download / setup / boot ----------
    void needRoot(Runnable next) {
        if (rootOn()) { next.run(); return; }
        new AlertDialog.Builder(this)
            .setTitle("Pretend root needed")
            .setMessage("The real OneOS needs temporary root. Here it is only pretend — nothing on your tablet changes.")
            .setPositiveButton("Get pretend root", (d, w) -> {
                prefs.edit().putBoolean("root", true).apply();
                next.run();
            })
            .setNegativeButton("Not now", null).show();
    }

    void progressDialog(String title, String done, Runnable finish) {
        LinearLayout box = column(20);
        TextView label = text(title + "  0%", 18, 0xFF111111, true);
        ProgressBar bar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        bar.setMax(100);
        box.addView(label); box.addView(bar);
        AlertDialog dialog = new AlertDialog.Builder(this).setView(box).setCancelable(false).create();
        dialog.show();
        final int[] p = {0};
        Runnable tick = new Runnable() {
            @Override public void run() {
                p[0] += 4;
                if (p[0] >= 100) {
                    dialog.dismiss();
                    toast(done);
                    finish.run();
                } else {
                    bar.setProgress(p[0]);
                    label.setText(title + "  " + p[0] + "%");
                    handler.postDelayed(this, 60);
                }
            }
        };
        handler.postDelayed(tick, 60);
    }

    void download(Os os) {
        needRoot(() -> progressDialog("Downloading " + os.name + " (pretend)", os.name + " downloaded", () -> {
            Set<String> s = set("downloaded"); s.add(os.name); saveSet("downloaded", s);
            showList();
        }));
    }

    void setupOs(Os os) {
        needRoot(() -> progressDialog("Setting up " + os.name + " (pretend)", os.name + " is ready to boot", () -> {
            Set<String> s = set("setup"); s.add(os.name); saveSet("setup", s);
            showList();
        }));
    }

    void boot(Os os) {
        screen = "boot";
        currentOs = os;
        LinearLayout splash = column(24);
        splash.setGravity(Gravity.CENTER);
        splash.setBackground(gradient(os.c1, os.c2));
        TextView logo = text(os.letter, 54, Color.WHITE, true);
        logo.setGravity(Gravity.CENTER);
        splash.addView(logo);
        TextView name = text(os.name, 38, Color.WHITE, true);
        name.setGravity(Gravity.CENTER);
        splash.addView(name);
        TextView sub = text("Pretend booting… bootloader still locked", 16, Color.WHITE, false);
        sub.setGravity(Gravity.CENTER);
        splash.addView(sub);
        ProgressBar bar = new ProgressBar(this);
        splash.addView(bar);
        setContentView(splash);
        handler.postDelayed(() -> showHome(os), 1900);
    }

    void backToOneUi() {
        toast("Back to One UI — all your One UI things are still here");
        showList();
    }

    // ---------- pretend home screen ----------
    void showHome(Os os) {
        screen = "home";
        currentOs = os;
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = column(18);
        root.setBackground(gradient(os.c1, os.c2));

        String time = new SimpleDateFormat("HH:mm", Locale.UK).format(new Date());
        String date = new SimpleDateFormat("EEEE d MMMM", Locale.UK).format(new Date());
        root.addView(text(time, 52, Color.WHITE, true));
        root.addView(text(date + "  •  " + os.name + " (pretend)", 16, Color.WHITE, false));
        root.addView(badge("Bootloader: Locked  •  Pretend root: " + (rootOn() ? "Active" : "Off"), 0x66000000, Color.WHITE));

        // quick settings
        LinearLayout qs = new LinearLayout(this);
        qs.setOrientation(LinearLayout.HORIZONTAL);
        for (String q : new String[]{"Wi-Fi", "Bluetooth", "Torch", "Airplane"}) {
            Button b = new Button(this);
            b.setText(q); b.setAllCaps(false); b.setTextSize(13);
            b.setTextColor(Color.WHITE); b.setBackground(round(0x55000000, 20));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(dp(3), dp(8), dp(3), dp(8));
            b.setLayoutParams(lp);
            final boolean[] on = {q.equals("Wi-Fi")};
            b.setAlpha(on[0] ? 1f : 0.55f);
            b.setOnClickListener(v -> {
                on[0] = !on[0];
                b.setAlpha(on[0] ? 1f : 0.55f);
                toast(q + (on[0] ? " on (pretend)" : " off (pretend)"));
            });
            qs.addView(b);
        }
        root.addView(qs);

        List<String> apps = new ArrayList<>(Arrays.asList(
            "OneOS", "Phone", "Messages", "Camera", "Photos", "Clock",
            "Browser", "Music", "Calculator", "Notes", "Weather", "Settings"));
        for (String a : set("brought")) if (!apps.contains(a)) apps.add(a);

        for (int i = 0; i < apps.size(); i += 4) {
            LinearLayout rowLayout = new LinearLayout(this);
            rowLayout.setOrientation(LinearLayout.HORIZONTAL);
            for (int j = i; j < Math.min(i + 4, apps.size()); j++) {
                rowLayout.addView(appIcon(os, apps.get(j)));
            }
            root.addView(rowLayout);
        }

        Button bring = bigButton("Bring apps from One UI", Color.WHITE, 0xFF111111);
        bring.setOnClickListener(v -> bringAppsDialog(os));
        root.addView(bring);

        if (!os.name.equals("One UI")) {
            Button back = bigButton("Back to One UI", Color.WHITE, os.c1);
            back.setOnClickListener(v -> backToOneUi());
            root.addView(back);
        } else {
            Button back = bigButton("Open OneOS", Color.WHITE, os.c1);
            back.setOnClickListener(v -> showList());
            root.addView(back);
        }
        root.addView(text("Everything on this screen is pretend. Your real tablet is safe.", 13, Color.WHITE, false));
        scroll.addView(root);
        setContentView(scroll);
    }

    View appIcon(Os os, String app) {
        LinearLayout cell = column(6);
        cell.setGravity(Gravity.CENTER_HORIZONTAL);
        cell.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        TextView icon = text(app.substring(0, 1), 26, os.c1, true);
        icon.setGravity(Gravity.CENTER);
        icon.setBackground(round(Color.WHITE, 20));
        icon.setLayoutParams(new LinearLayout.LayoutParams(dp(62), dp(62)));
        cell.addView(icon);
        TextView label = text(app, 13, Color.WHITE, true);
        label.setGravity(Gravity.CENTER);
        cell.addView(label);
        cell.setOnClickListener(v -> {
            if (app.equals("OneOS")) showList();
            else pretendApp(os, app);
        });
        return cell;
    }

    void pretendApp(Os os, String app) {
        String body;
        switch (app) {
            case "Phone": body = "Pretend dialler. Ring 17775 to pretend-call Muse inside this app only — it is not a real phone number."; break;
            case "Messages": body = "Muse: Hello tech user support!\nYou: I booted " + os.name + "!\nMuse: Amazing — and the bootloader stayed locked."; break;
            case "Camera": body = "Pretend camera. Cheese! (No real photo was taken.)"; break;
            case "Photos": body = "Pretend gallery: rainbow, rocket, robot parade and a very good dog."; break;
            case "Clock": body = "The pretend time in " + os.name + " is " + new SimpleDateFormat("HH:mm", Locale.UK).format(new Date()) + "."; break;
            case "Browser": body = "Pretend browser. Search: \"how does OneOS work\" — answer: pretend magic, locked bootloader."; break;
            case "Music": body = "Now pretend-playing: Blissful Beats. Tap along!"; break;
            case "Calculator": body = "12 OSes + 1 tech user support = the best tablet ever."; break;
            case "Weather": body = "Pretend weather in " + os.name + ": sunny with a chance of rainbows."; break;
            case "Settings": body = os.name + " (pretend)\nBootloader: Locked\nRoot: Pretend only\nReal tablet: Safe and unchanged"; break;
            default: body = "This is the pretend " + app + " app inside pretend " + os.name + ".";
        }
        new AlertDialog.Builder(this)
            .setTitle(app + " — " + os.name)
            .setMessage(body)
            .setPositiveButton("Close", null).show();
    }

    void bringAppsDialog(Os os) {
        Set<String> brought = set("brought");
        boolean[] checked = new boolean[ONEUI_APPS.length];
        for (int i = 0; i < ONEUI_APPS.length; i++) checked[i] = brought.contains(ONEUI_APPS[i]);
        new AlertDialog.Builder(this)
            .setTitle("Bring apps from One UI")
            .setMultiChoiceItems(ONEUI_APPS, checked, (d, which, isChecked) -> checked[which] = isChecked)
            .setPositiveButton("Bring them over", (d, w) -> {
                Set<String> s = new HashSet<>();
                for (int i = 0; i < ONEUI_APPS.length; i++) if (checked[i]) s.add(ONEUI_APPS[i]);
                saveSet("brought", s);
                toast(s.size() + " pretend apps brought over — still signed in, just like real OneOS");
                if (os != null) showHome(os); else showList();
            })
            .setNegativeButton("Cancel", null).show();
    }
}
