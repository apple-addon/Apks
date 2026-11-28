package Xe;

import I6.P;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f26355a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p293o3.b f26356b = new p293o3.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p293o3.a f26357c = new p293o3.a(p293o3.a.f66830c);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p293o3.c f26358d = new p293o3.c(p293o3.c.f66832c);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f26359e = new DecelerateInterpolator();

    public static float a(float f10, float f11, float f12) {
        return P.a(f11, f10, f12, f10);
    }

    public static float b(float f10, float f11, float f12, float f13, float f14) {
        if (f14 <= f12) {
            return f10;
        }
        return f14 >= f13 ? f11 : a(f10, f11, (f14 - f12) / (f13 - f12));
    }

    public static int c(float f10, int i10, int i11) {
        return Math.round(f10 * (i11 - i10)) + i10;
    }
}
