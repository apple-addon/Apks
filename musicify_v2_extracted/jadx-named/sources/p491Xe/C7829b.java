package p491Xe;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p177I6.C2282P;
import p788o3.C21043a;
import p788o3.C21044b;
import p788o3.C21045c;

/* JADX INFO: renamed from: Xe.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7829b {

    /* JADX INFO: renamed from: a */
    public static final LinearInterpolator f26708a = new LinearInterpolator();

    /* JADX INFO: renamed from: b */
    public static final C21044b f26709b = new C21044b();

    /* JADX INFO: renamed from: c */
    public static final C21043a f26710c = new C21043a(C21043a.f68504c);

    /* JADX INFO: renamed from: d */
    public static final C21045c f26711d = new C21045c(C21045c.f68506c);

    /* JADX INFO: renamed from: e */
    public static final DecelerateInterpolator f26712e = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public static float m10265a(float f10, float f11, float f12) {
        return C2282P.m3637a(f11, f10, f12, f10);
    }

    /* JADX INFO: renamed from: b */
    public static float m10266b(float f10, float f11, float f12, float f13, float f14) {
        if (f14 <= f12) {
            return f10;
        }
        return f14 >= f13 ? f11 : m10265a(f10, f11, (f14 - f12) / (f13 - f12));
    }

    /* JADX INFO: renamed from: c */
    public static int m10267c(float f10, int i10, int i11) {
        return Math.round(f10 * (i11 - i10)) + i10;
    }
}
