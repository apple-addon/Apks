package p740l0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p212K.C3026l0;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p355Qj.InterfaceC4869i0;
import p558b0.C9638T0;
import p558b0.C9664b1;
import p565b7.C9820a;
import p683i1.InterfaceC19053O;
import p756m0.C20448q;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;

/* JADX INFO: renamed from: l0.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Ll0/T0;", "Lo1/Y;", "Ll0/b1;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C20034T0 extends AbstractC20986Y<C20052b1> {

    /* JADX INFO: renamed from: a */
    public final C20085m1 f64729a;

    /* JADX INFO: renamed from: b */
    public final C20082l1 f64730b;

    /* JADX INFO: renamed from: c */
    public final C20448q f64731c;

    /* JADX INFO: renamed from: d */
    public final C9664b1 f64732d;

    /* JADX INFO: renamed from: e */
    public final boolean f64733e;

    /* JADX INFO: renamed from: f */
    public final C9638T0 f64734f;

    /* JADX INFO: renamed from: g */
    public final boolean f64735g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC4709k f64736h;

    /* JADX INFO: renamed from: j */
    public final boolean f64737j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC4869i0<Unit> f64738k;

    public C20034T0(C20085m1 c20085m1, C20082l1 c20082l1, C20448q c20448q, C9664b1 c9664b1, boolean z10, C9638T0 c9638t0, boolean z11, InterfaceC4709k interfaceC4709k, boolean z12, InterfaceC4869i0 interfaceC4869i0) {
        this.f64729a = c20085m1;
        this.f64730b = c20082l1;
        this.f64731c = c20448q;
        this.f64732d = c9664b1;
        this.f64733e = z10;
        this.f64734f = c9638t0;
        this.f64735g = z11;
        this.f64736h = interfaceC4709k;
        this.f64737j = z12;
        this.f64738k = interfaceC4869i0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C20052b1(this.f64729a, this.f64730b, this.f64731c, this.f64732d, this.f64733e, this.f64734f, this.f64735g, this.f64736h, this.f64737j, this.f64738k);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C4059J0 c4059j0;
        C20052b1 c20052b1 = (C20052b1) cVar;
        boolean z10 = c20052b1.f64778W;
        C20085m1 c20085m1 = c20052b1.f64774Q;
        C9638T0 c9638t0 = c20052b1.f64779X;
        C20448q c20448q = c20052b1.f64776U;
        InterfaceC4709k interfaceC4709k = c20052b1.f64781Z;
        boolean z11 = c20052b1.f64782a0;
        InterfaceC4869i0<Unit> interfaceC4869i0 = c20052b1.f64783b0;
        C20085m1 c20085m2 = this.f64729a;
        c20052b1.f64774Q = c20085m2;
        c20052b1.f64775T = this.f64730b;
        C20448q c20448q2 = this.f64731c;
        c20052b1.f64776U = c20448q2;
        c20052b1.f64777V = this.f64732d;
        boolean z12 = this.f64733e;
        c20052b1.f64778W = z12;
        C9638T0 c9638t1 = this.f64734f;
        c20052b1.f64779X = c9638t1;
        c20052b1.f64780Y = this.f64735g;
        InterfaceC4709k interfaceC4709k2 = this.f64736h;
        c20052b1.f64781Z = interfaceC4709k2;
        boolean z13 = this.f64737j;
        c20052b1.f64782a0 = z13;
        InterfaceC4869i0<Unit> interfaceC4869i1 = this.f64738k;
        c20052b1.f64783b0 = interfaceC4869i1;
        if (z12 != z10 || !C19981l.m26521c(c20085m2, c20085m1) || !C19981l.m26521c(c9638t1, c9638t0) || !C19981l.m26521c(interfaceC4869i1, interfaceC4869i0)) {
            if (z12 && (c20052b1.m26578w2() || c20052b1.f64792k0 != null)) {
                c20052b1.m26580y2(false);
            } else if (!z12) {
                c20052b1.m26576u2();
            }
        }
        if (z12 != z10 || z12 != z10 || c9638t1.m13995a() != c9638t0.m13995a() || z13 != z11) {
            C21008k.m27770g(c20052b1).m27572Q();
        }
        boolean zM26521c = C19981l.m26521c(c20448q2, c20448q);
        InterfaceC19053O interfaceC19053O = c20052b1.f64785d0;
        if (!zM26521c) {
            interfaceC19053O.mo25266M0();
            if (c20052b1.f14548H) {
                c20448q2.f66401n = c20052b1.f64793l0;
                if (c20052b1.m26578w2() && (c4059j0 = c20052b1.f64789h0) != null) {
                    c4059j0.mo6132a(null);
                    c20052b1.f64789h0 = C4101g.m6221c(c20052b1.m6437f2(), null, null, new C20064f1(c20448q2, null), 3);
                }
            }
            c20448q2.f66400m = new C9820a(c20052b1, 6);
        }
        boolean zM26521c2 = C19981l.m26521c(interfaceC4709k2, interfaceC4709k);
        C3026l0 c3026l0 = c20052b1.f64784c0;
        if (!zM26521c2) {
            interfaceC19053O.mo25266M0();
            if (c3026l0.f14548H) {
                c3026l0.m4861w2(interfaceC4709k2);
            }
        }
        if (z12 != z10) {
            if (!z12) {
                c20052b1.m27775s2(c3026l0);
            } else {
                c20052b1.m27774r2(c3026l0);
                c3026l0.m4861w2(interfaceC4709k2);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20034T0)) {
            return false;
        }
        C20034T0 c20034t0 = (C20034T0) obj;
        return C19981l.m26521c(this.f64729a, c20034t0.f64729a) && C19981l.m26521c(this.f64730b, c20034t0.f64730b) && C19981l.m26521c(this.f64731c, c20034t0.f64731c) && C19981l.m26521c(this.f64732d, c20034t0.f64732d) && this.f64733e == c20034t0.f64733e && C19981l.m26521c(this.f64734f, c20034t0.f64734f) && this.f64735g == c20034t0.f64735g && C19981l.m26521c(this.f64736h, c20034t0.f64736h) && this.f64737j == c20034t0.f64737j && C19981l.m26521c(this.f64738k, c20034t0.f64738k);
    }

    public final int hashCode() {
        int iHashCode = (this.f64731c.hashCode() + ((this.f64730b.hashCode() + (this.f64729a.hashCode() * 31)) * 31)) * 31;
        C9664b1 c9664b1 = this.f64732d;
        int iM2296b = C1364j.m2296b((this.f64736h.hashCode() + C1364j.m2296b((this.f64734f.hashCode() + C1364j.m2296b(C1364j.m2296b((iHashCode + (c9664b1 == null ? 0 : c9664b1.hashCode())) * 31, 31, this.f64733e), 31, false)) * 961, 31, this.f64735g)) * 31, 31, this.f64737j);
        InterfaceC4869i0<Unit> interfaceC4869i0 = this.f64738k;
        return iM2296b + (interfaceC4869i0 != null ? interfaceC4869i0.hashCode() : 0);
    }

    public final String toString() {
        return "TextFieldDecoratorModifier(textFieldState=" + this.f64729a + ", textLayoutState=" + this.f64730b + ", textFieldSelectionState=" + this.f64731c + ", filter=" + this.f64732d + ", enabled=" + this.f64733e + ", readOnly=false, keyboardOptions=" + this.f64734f + ", keyboardActionHandler=null, singleLine=" + this.f64735g + ", interactionSource=" + this.f64736h + ", isPassword=" + this.f64737j + ", stylusHandwritingTrigger=" + this.f64738k + ')';
    }
}
