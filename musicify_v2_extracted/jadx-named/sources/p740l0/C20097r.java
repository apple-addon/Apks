package p740l0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0290M;
import p089E1.C0952L;
import p089E1.C0964Y;
import p089E1.C0982q;
import p089E1.InterfaceC0942B;
import p118F9.C1364j;
import p135G5.C1549e;
import p294O0.InterfaceC4280i;
import p398T0.C6219A;
import p558b0.C9641U0;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p807p0.C21353p0;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Ll0/r;", "Lo1/Y;", "Ll0/t;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C20097r extends AbstractC20986Y<C20101t> {

    /* JADX INFO: renamed from: a */
    public final C0964Y f64981a;

    /* JADX INFO: renamed from: b */
    public final C0952L f64982b;

    /* JADX INFO: renamed from: c */
    public final C9641U0 f64983c;

    /* JADX INFO: renamed from: d */
    public final boolean f64984d;

    /* JADX INFO: renamed from: e */
    public final boolean f64985e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC0942B f64986f;

    /* JADX INFO: renamed from: g */
    public final C21353p0 f64987g;

    /* JADX INFO: renamed from: h */
    public final C0982q f64988h;

    /* JADX INFO: renamed from: j */
    public final C6219A f64989j;

    public C20097r(C0964Y c0964y, C0952L c0952l, C9641U0 c9641u0, boolean z10, boolean z11, InterfaceC0942B interfaceC0942B, C21353p0 c21353p0, C0982q c0982q, C6219A c6219a) {
        this.f64981a = c0964y;
        this.f64982b = c0952l;
        this.f64983c = c9641u0;
        this.f64984d = z10;
        this.f64985e = z11;
        this.f64986f = interfaceC0942B;
        this.f64987g = c21353p0;
        this.f64988h = c0982q;
        this.f64989j = c6219a;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C20101t c20101t = new C20101t();
        c20101t.f64991Q = this.f64981a;
        c20101t.f64992T = this.f64982b;
        c20101t.f64993U = this.f64983c;
        c20101t.f64994V = this.f64984d;
        c20101t.f64995W = this.f64985e;
        c20101t.f64996X = this.f64986f;
        C21353p0 c21353p0 = this.f64987g;
        c20101t.f64997Y = c21353p0;
        c20101t.f64998Z = this.f64988h;
        c20101t.f64999a0 = this.f64989j;
        c21353p0.f69345g = new C0290M(c20101t, 9);
        return c20101t;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C20101t c20101t = (C20101t) cVar;
        boolean z10 = c20101t.f64994V;
        C0982q c0982q = c20101t.f64998Z;
        C21353p0 c21353p0 = c20101t.f64997Y;
        c20101t.f64991Q = this.f64981a;
        C0952L c0952l = this.f64982b;
        c20101t.f64992T = c0952l;
        c20101t.f64993U = this.f64983c;
        boolean z11 = this.f64984d;
        c20101t.f64994V = z11;
        c20101t.f64996X = this.f64986f;
        C21353p0 c21353p1 = this.f64987g;
        c20101t.f64997Y = c21353p1;
        C0982q c0982q2 = this.f64988h;
        c20101t.f64998Z = c0982q2;
        c20101t.f64999a0 = this.f64989j;
        if (z11 == z10 && z11 == z10 && C19981l.m26521c(c0982q2, c0982q)) {
            if (this.f64985e != c20101t.f64995W || !C25664W.m31988d(c0952l.f3075b)) {
                C21008k.m27770g(c20101t).m27572Q();
            }
        } else {
            C21008k.m27770g(c20101t).m27572Q();
        }
        if (C19981l.m26521c(c21353p1, c21353p0)) {
            return;
        }
        c21353p1.f69345g = new C1549e(c20101t, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20097r)) {
            return false;
        }
        C20097r c20097r = (C20097r) obj;
        return C19981l.m26521c(this.f64981a, c20097r.f64981a) && C19981l.m26521c(this.f64982b, c20097r.f64982b) && C19981l.m26521c(this.f64983c, c20097r.f64983c) && this.f64984d == c20097r.f64984d && this.f64985e == c20097r.f64985e && C19981l.m26521c(this.f64986f, c20097r.f64986f) && C19981l.m26521c(this.f64987g, c20097r.f64987g) && C19981l.m26521c(this.f64988h, c20097r.f64988h) && C19981l.m26521c(this.f64989j, c20097r.f64989j);
    }

    public final int hashCode() {
        return this.f64989j.hashCode() + ((this.f64988h.hashCode() + ((this.f64987g.hashCode() + ((this.f64986f.hashCode() + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((this.f64983c.hashCode() + ((this.f64982b.hashCode() + (this.f64981a.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.f64984d), 31, this.f64985e)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.f64981a + ", value=" + this.f64982b + ", state=" + this.f64983c + ", readOnly=false, enabled=" + this.f64984d + ", isPassword=" + this.f64985e + ", offsetMapping=" + this.f64986f + ", manager=" + this.f64987g + ", imeOptions=" + this.f64988h + ", focusRequester=" + this.f64989j + ')';
    }
}
