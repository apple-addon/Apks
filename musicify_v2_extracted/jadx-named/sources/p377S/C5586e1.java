package p377S;

import kotlin.Metadata;
import p118F9.C1361g;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p786o1.AbstractC20986Y;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/e1;", "Lo1/Y;", "LS/g1;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5586e1 extends AbstractC20986Y<C5592g1> {

    /* JADX INFO: renamed from: a */
    public final float f18990a;

    /* JADX INFO: renamed from: b */
    public final float f18991b;

    /* JADX INFO: renamed from: c */
    public final float f18992c;

    /* JADX INFO: renamed from: d */
    public final float f18993d;

    /* JADX INFO: renamed from: e */
    public final boolean f18994e;

    public C5586e1() {
        throw null;
    }

    public C5586e1(float f10, float f11, float f12, float f13, boolean z10, C21390G0.a aVar) {
        this.f18990a = f10;
        this.f18991b = f11;
        this.f18992c = f12;
        this.f18993d = f13;
        this.f18994e = z10;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5592g1 c5592g1 = new C5592g1();
        c5592g1.f19011L = this.f18990a;
        c5592g1.f19012M = this.f18991b;
        c5592g1.f19013Q = this.f18992c;
        c5592g1.f19014T = this.f18993d;
        c5592g1.f19015U = this.f18994e;
        return c5592g1;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5592g1 c5592g1 = (C5592g1) cVar;
        c5592g1.f19011L = this.f18990a;
        c5592g1.f19012M = this.f18991b;
        c5592g1.f19013Q = this.f18992c;
        c5592g1.f19014T = this.f18993d;
        c5592g1.f19015U = this.f18994e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5586e1)) {
            return false;
        }
        C5586e1 c5586e1 = (C5586e1) obj;
        return C4292f.m6472e(this.f18990a, c5586e1.f18990a) && C4292f.m6472e(this.f18991b, c5586e1.f18991b) && C4292f.m6472e(this.f18992c, c5586e1.f18992c) && C4292f.m6472e(this.f18993d, c5586e1.f18993d) && this.f18994e == c5586e1.f18994e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18994e) + C1361g.m2290b(this.f18993d, C1361g.m2290b(this.f18992c, C1361g.m2290b(this.f18991b, Float.hashCode(this.f18990a) * 31, 31), 31), 31);
    }

    public /* synthetic */ C5586e1(float f10, float f11, float f12, float f13, boolean z10, C21390G0.a aVar, int i10) {
        this((i10 & 1) != 0 ? Float.NaN : f10, (i10 & 2) != 0 ? Float.NaN : f11, (i10 & 4) != 0 ? Float.NaN : f12, (i10 & 8) != 0 ? Float.NaN : f13, z10, aVar);
    }
}
