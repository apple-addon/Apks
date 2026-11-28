package p265Mc;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: renamed from: Mc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3698e {

    /* JADX INFO: renamed from: a */
    public final int f12578a;

    /* JADX INFO: renamed from: b */
    public final int f12579b;

    /* JADX INFO: renamed from: c */
    public final int f12580c;

    /* JADX INFO: renamed from: Mc.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f12581a;

        /* JADX INFO: renamed from: b */
        public final ActivityManager f12582b;

        /* JADX INFO: renamed from: c */
        public final b f12583c;

        /* JADX INFO: renamed from: d */
        public final float f12584d;

        public a(Context context) {
            this.f12584d = 1;
            this.f12581a = context;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            this.f12582b = activityManager;
            this.f12583c = new b(context.getResources().getDisplayMetrics());
            if (activityManager.isLowRamDevice()) {
                this.f12584d = 0.0f;
            }
        }
    }

    /* JADX INFO: renamed from: Mc.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final DisplayMetrics f12585a;

        public b(DisplayMetrics displayMetrics) {
            this.f12585a = displayMetrics;
        }
    }

    public C3698e(a aVar) {
        Context context = aVar.f12581a;
        ActivityManager activityManager = aVar.f12582b;
        int i10 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
        this.f12580c = i10;
        int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = aVar.f12583c.f12585a;
        float f10 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        float f11 = aVar.f12584d;
        int iRound2 = Math.round(f10 * f11);
        int iRound3 = Math.round(f10 * 2.0f);
        int i11 = iRound - i10;
        if (iRound3 + iRound2 <= i11) {
            this.f12579b = iRound3;
            this.f12578a = iRound2;
        } else {
            float f12 = i11 / (f11 + 2.0f);
            this.f12579b = Math.round(2.0f * f12);
            this.f12578a = Math.round(f12 * f11);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            Formatter.formatFileSize(context, this.f12579b);
            Formatter.formatFileSize(context, this.f12578a);
            Formatter.formatFileSize(context, i10);
            Formatter.formatFileSize(context, iRound);
            activityManager.getMemoryClass();
            activityManager.isLowRamDevice();
        }
    }
}
