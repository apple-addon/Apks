package p087E;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: E.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0914d extends Drawable {

    /* JADX INFO: renamed from: a */
    public static final double f3010a = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a */
    public static float m1589a(float f10, float f11, boolean z10) {
        if (!z10) {
            return f10;
        }
        return (float) (((1.0d - f3010a) * ((double) f11)) + ((double) f10));
    }

    /* JADX INFO: renamed from: b */
    public static float m1590b(float f10, float f11, boolean z10) {
        if (!z10) {
            return f10 * 1.5f;
        }
        return (float) (((1.0d - f3010a) * ((double) f11)) + ((double) (f10 * 1.5f)));
    }
}
