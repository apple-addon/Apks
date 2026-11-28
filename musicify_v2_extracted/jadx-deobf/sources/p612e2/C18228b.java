package p612e2;

import p479X1.C7584k;
import p479X1.C7587n;
import p479X1.InterfaceC7586m;
import p631f2.AbstractInterpolatorC18373p;

/* JADX INFO: renamed from: e2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18228b extends AbstractInterpolatorC18373p {

    /* JADX INFO: renamed from: a */
    public final C7587n f58594a;

    /* JADX INFO: renamed from: b */
    public C7584k f58595b;

    /* JADX INFO: renamed from: c */
    public InterfaceC7586m f58596c;

    public C18228b() {
        C7587n c7587n = new C7587n();
        c7587n.f25818k = false;
        this.f58594a = c7587n;
        this.f58596c = c7587n;
    }

    @Override // p631f2.AbstractInterpolatorC18373p
    /* JADX INFO: renamed from: a */
    public final float mo24242a() {
        return this.f58596c.mo10083a();
    }

    /* JADX INFO: renamed from: b */
    public final void m24243b(float f10, float f11, float f12, float f13, float f14, float f15) {
        C7587n c7587n = this.f58594a;
        this.f58596c = c7587n;
        c7587n.f25819l = f10;
        boolean z10 = f10 > f11;
        c7587n.f25818k = z10;
        if (z10) {
            c7587n.m10086d(-f12, f10 - f11, f14, f15, f13);
        } else {
            c7587n.m10086d(f12, f11 - f10, f14, f15, f13);
        }
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return this.f58596c.getInterpolation(f10);
    }
}
