package Mc;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12428c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f12429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ActivityManager f12430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b f12431c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f12432d;

        public a(Context context) {
            this.f12432d = 1;
            this.f12429a = context;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            this.f12430b = activityManager;
            this.f12431c = new b(context.getResources().getDisplayMetrics());
            if (activityManager.isLowRamDevice()) {
                this.f12432d = 0.0f;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DisplayMetrics f12433a;

        public b(DisplayMetrics displayMetrics) {
            this.f12433a = displayMetrics;
        }
    }

    public e(a aVar) {
        Context context = aVar.f12429a;
        ActivityManager activityManager = aVar.f12430b;
        int i10 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
        this.f12428c = i10;
        int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = aVar.f12431c.f12433a;
        float f10 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        float f11 = aVar.f12432d;
        int iRound2 = Math.round(f10 * f11);
        int iRound3 = Math.round(f10 * 2.0f);
        int i11 = iRound - i10;
        if (iRound3 + iRound2 <= i11) {
            this.f12427b = iRound3;
            this.f12426a = iRound2;
        } else {
            float f12 = i11 / (f11 + 2.0f);
            this.f12427b = Math.round(2.0f * f12);
            this.f12426a = Math.round(f12 * f11);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            Formatter.formatFileSize(context, this.f12427b);
            Formatter.formatFileSize(context, this.f12426a);
            Formatter.formatFileSize(context, i10);
            Formatter.formatFileSize(context, iRound);
            activityManager.getMemoryClass();
            activityManager.isLowRamDevice();
        }
    }
}
