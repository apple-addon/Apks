package p757m1;

import bi.C10075n;
import p295O1.EnumC4300n;
import p786o1.AbstractC20970L;
import p786o1.C20959F0;

/* JADX INFO: renamed from: m1.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20503X extends AbstractC20556y0.a {

    /* JADX INFO: renamed from: b */
    public final AbstractC20970L f66588b;

    public C20503X(AbstractC20970L abstractC20970L) {
        this.f66588b = abstractC20970L;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.internal.n, oi.p] */
    @Override // p757m1.AbstractC20556y0.a
    /* JADX INFO: renamed from: d */
    public final float mo27055d(AbstractC20469F0 abstractC20469F0) {
        int iM14365Y;
        ?? r10 = abstractC20469F0.f66481a;
        if (r10 != 0) {
            return ((Number) r10.invoke(this, Float.valueOf(Float.NaN))).floatValue();
        }
        AbstractC20970L abstractC20970L = this.f66588b;
        if (abstractC20970L.f68225l) {
            return Float.NaN;
        }
        AbstractC20970L abstractC20970L2 = abstractC20970L;
        while (true) {
            C20959F0 c20959f0 = abstractC20970L2.f68227y;
            float f10 = (c20959f0 == null || (iM14365Y = C10075n.m14365Y(c20959f0.f68187b, abstractC20469F0)) < 0) ? Float.NaN : c20959f0.f68188c[iM14365Y];
            if (!Float.isNaN(f10)) {
                abstractC20970L2.m27639c0(abstractC20970L.mo27638T1(), abstractC20469F0);
                return abstractC20469F0.mo27012a(f10, abstractC20970L2.mo27640e1(), abstractC20970L.mo27640e1());
            }
            AbstractC20970L abstractC20970LMo27633A0 = abstractC20970L2.mo27633A0();
            if (abstractC20970LMo27633A0 == null) {
                abstractC20970L2.m27639c0(abstractC20970L.mo27638T1(), abstractC20469F0);
                return Float.NaN;
            }
            abstractC20970L2 = abstractC20970LMo27633A0;
        }
    }

    @Override // p757m1.AbstractC20556y0.a
    /* JADX INFO: renamed from: f */
    public final EnumC4300n mo27020f() {
        return this.f66588b.getLayoutDirection();
    }

    @Override // p757m1.AbstractC20556y0.a
    /* JADX INFO: renamed from: g */
    public final int mo27021g() {
        return this.f66588b.mo27080T();
    }

    @Override // p757m1.AbstractC20556y0.a, p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f66588b.getDensity();
    }

    @Override // p757m1.AbstractC20556y0.a, p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f66588b.mo6325y1();
    }
}
