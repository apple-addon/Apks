package p377S;

import kotlin.Metadata;
import kotlin.Unit;
import p118F9.C1361g;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p397T.C6218a;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;
import p808p1.C21394I0;

/* JADX INFO: renamed from: S.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS/K0;", "Lo1/Y;", "LS/Q0;", "foundation-layout"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5542K0 extends AbstractC20986Y<C5554Q0> {

    /* JADX INFO: renamed from: a */
    public final float f18845a;

    /* JADX INFO: renamed from: b */
    public final float f18846b;

    /* JADX INFO: renamed from: c */
    public final float f18847c;

    /* JADX INFO: renamed from: d */
    public final float f18848d;

    /* JADX INFO: renamed from: e */
    public final boolean f18849e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21233l<C21394I0, Unit> f18850f;

    public C5542K0() {
        throw null;
    }

    public C5542K0(float f10, float f11, float f12, float f13, InterfaceC21233l interfaceC21233l) {
        this.f18845a = f10;
        this.f18846b = f11;
        this.f18847c = f12;
        this.f18848d = f13;
        boolean z10 = true;
        this.f18849e = true;
        this.f18850f = interfaceC21233l;
        boolean z11 = (f10 >= 0.0f || Float.isNaN(f10)) & (f11 >= 0.0f || Float.isNaN(f11)) & (f12 >= 0.0f || Float.isNaN(f12));
        if (f13 < 0.0f && !Float.isNaN(f13)) {
            z10 = false;
        }
        if (!z11 || !z10) {
            C6218a.m8500a("Padding must be non-negative");
        }
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5554Q0 c5554q0 = new C5554Q0();
        c5554q0.f18895L = this.f18845a;
        c5554q0.f18896M = this.f18846b;
        c5554q0.f18897Q = this.f18847c;
        c5554q0.f18898T = this.f18848d;
        c5554q0.f18899U = this.f18849e;
        return c5554q0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C5554Q0 c5554q0 = (C5554Q0) cVar;
        c5554q0.f18895L = this.f18845a;
        c5554q0.f18896M = this.f18846b;
        c5554q0.f18897Q = this.f18847c;
        c5554q0.f18898T = this.f18848d;
        c5554q0.f18899U = this.f18849e;
    }

    public final boolean equals(Object obj) {
        C5542K0 c5542k0 = obj instanceof C5542K0 ? (C5542K0) obj : null;
        return c5542k0 != null && C4292f.m6472e(this.f18845a, c5542k0.f18845a) && C4292f.m6472e(this.f18846b, c5542k0.f18846b) && C4292f.m6472e(this.f18847c, c5542k0.f18847c) && C4292f.m6472e(this.f18848d, c5542k0.f18848d) && this.f18849e == c5542k0.f18849e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18849e) + C1361g.m2290b(this.f18848d, C1361g.m2290b(this.f18847c, C1361g.m2290b(this.f18846b, Float.hashCode(this.f18845a) * 31, 31), 31), 31);
    }
}
