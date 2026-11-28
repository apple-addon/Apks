package p252m1;

import p042bi.n;
import p291o1.F0;
import p291o1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X extends y0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L f64937b;

    public X(L l) {
        this.f64937b = l;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.internal.n, oi.p] */
    @Override // m1.y0.a
    public final float d(F0 f10) {
        int iY;
        ?? r10 = f10.f64831a;
        if (r10 != 0) {
            return ((Number) r10.invoke(this, Float.valueOf(Float.NaN))).floatValue();
        }
        L l = this.f64937b;
        if (l.l) {
            return Float.NaN;
        }
        L l10 = l;
        while (true) {
            F0 f11 = l10.f66555y;
            float f12 = (f11 == null || (iY = n.Y(f11.f66517b, f10)) < 0) ? Float.NaN : f11.f66518c[iY];
            if (!Float.isNaN(f12)) {
                l10.c0(l.T1(), f10);
                return f10.a(f12, l10.e1(), l.e1());
            }
            L lA0 = l10.A0();
            if (lA0 == null) {
                l10.c0(l.T1(), f10);
                return Float.NaN;
            }
            l10 = lA0;
        }
    }

    @Override // m1.y0.a
    public final O1.n f() {
        return this.f64937b.getLayoutDirection();
    }

    @Override // m1.y0.a
    public final int g() {
        return this.f64937b.T();
    }

    @Override // m1.y0.a, O1.c
    public final float getDensity() {
        return this.f64937b.getDensity();
    }

    @Override // m1.y0.a, O1.c
    public final float y1() {
        return this.f64937b.y1();
    }
}
