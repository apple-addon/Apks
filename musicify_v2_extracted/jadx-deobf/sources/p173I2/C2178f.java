package p173I2;

import android.view.View;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: I2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2178f {
    /* JADX INFO: renamed from: a */
    public static int m3549a(float f10) {
        int i10 = (int) (0.5f + f10);
        if (i10 != 0) {
            return i10;
        }
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }

    /* JADX INFO: renamed from: b */
    public static void m3550b(View view, ViewOnClickListenerC6669b viewOnClickListenerC6669b, boolean z10) {
        view.setOnClickListener(viewOnClickListenerC6669b);
        view.setClickable(z10);
    }

    /* JADX INFO: renamed from: c */
    public static void m3551c(View view, float f10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), m3549a(f10));
    }

    /* JADX INFO: renamed from: d */
    public static void m3552d(View view, float f10) {
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), m3549a(f10), view.getPaddingBottom());
    }

    /* JADX INFO: renamed from: e */
    public static void m3553e(View view, float f10) {
        view.setPaddingRelative(m3549a(f10), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
    }

    /* JADX INFO: renamed from: f */
    public static void m3554f(View view, float f10) {
        view.setPadding(view.getPaddingLeft(), m3549a(f10), view.getPaddingRight(), view.getPaddingBottom());
    }
}
