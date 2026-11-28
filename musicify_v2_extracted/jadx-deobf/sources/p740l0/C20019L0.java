package p740l0;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p212K.C3039p1;
import p292Nj.C4059J0;
import p292Nj.InterfaceC4124r0;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p438V0.C6997i0;
import p662h0.C18858o;
import p662h0.C18860q;
import p662h0.EnumC18859p;
import p756m0.C20448q;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p807p0.InterfaceC21358s;

/* JADX INFO: renamed from: l0.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Ll0/L0;", "Lo1/Y;", "Ll0/P0;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final /* data */ class C20019L0 extends AbstractC20986Y<C20027P0> {

    /* JADX INFO: renamed from: a */
    public final boolean f64677a;

    /* JADX INFO: renamed from: b */
    public final boolean f64678b;

    /* JADX INFO: renamed from: c */
    public final C20082l1 f64679c;

    /* JADX INFO: renamed from: d */
    public final C20085m1 f64680d;

    /* JADX INFO: renamed from: e */
    public final C20448q f64681e;

    /* JADX INFO: renamed from: f */
    public final C6997i0 f64682f;

    /* JADX INFO: renamed from: g */
    public final boolean f64683g;

    /* JADX INFO: renamed from: h */
    public final C3039p1 f64684h;

    /* JADX INFO: renamed from: j */
    public final EnumC4150D0 f64685j;

    /* JADX INFO: renamed from: k */
    public final C18860q f64686k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC21358s f64687l;

    public C20019L0(boolean z10, boolean z11, C20082l1 c20082l1, C20085m1 c20085m1, C20448q c20448q, C6997i0 c6997i0, boolean z12, C3039p1 c3039p1, EnumC4150D0 enumC4150D0, C18860q c18860q, InterfaceC21358s interfaceC21358s) {
        this.f64677a = z10;
        this.f64678b = z11;
        this.f64679c = c20082l1;
        this.f64680d = c20085m1;
        this.f64681e = c20448q;
        this.f64682f = c6997i0;
        this.f64683g = z12;
        this.f64684h = c3039p1;
        this.f64685j = enumC4150D0;
        this.f64686k = c18860q;
        this.f64687l = interfaceC21358s;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C20027P0(this.f64677a, this.f64678b, this.f64679c, this.f64680d, this.f64681e, this.f64682f, this.f64683g, this.f64684h, this.f64685j, this.f64686k, this.f64687l);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        InterfaceC4124r0 andSet;
        C20027P0 c20027p0 = (C20027P0) cVar;
        boolean zM26560u2 = c20027p0.m26560u2();
        boolean z10 = c20027p0.f64697Q;
        C20085m1 c20085m1 = c20027p0.f64700V;
        C20082l1 c20082l1 = c20027p0.f64699U;
        C20448q c20448q = c20027p0.f64701W;
        C3039p1 c3039p1 = c20027p0.f64704Z;
        boolean z11 = this.f64677a;
        c20027p0.f64697Q = z11;
        boolean z12 = this.f64678b;
        c20027p0.f64698T = z12;
        C20082l1 c20082l2 = this.f64679c;
        c20027p0.f64699U = c20082l2;
        C20085m1 c20085m2 = this.f64680d;
        c20027p0.f64700V = c20085m2;
        C20448q c20448q2 = this.f64681e;
        c20027p0.f64701W = c20448q2;
        c20027p0.f64702X = this.f64682f;
        c20027p0.f64703Y = this.f64683g;
        C3039p1 c3039p2 = this.f64684h;
        c20027p0.f64704Z = c3039p2;
        c20027p0.f64705a0 = this.f64685j;
        C18860q c18860q = this.f64686k;
        c20027p0.f64706b0 = c18860q;
        c20027p0.f64707c0 = this.f64687l;
        c20027p0.f64714j0.mo26956u2(c20085m2, c20448q2, c20082l2, z11 || z12);
        C18858o c18858o = c20027p0.f64715k0;
        c18858o.f60558Q.f60565a = null;
        c18858o.f60558Q = c18860q;
        c18860q.f60565a = c18858o;
        c18860q.f60566b = c18858o.f14548H ? EnumC18859p.Attached : EnumC18859p.Detached;
        if (!c20027p0.m26560u2()) {
            C4059J0 c4059j0 = c20027p0.f64709e0;
            if (c4059j0 != null) {
                c4059j0.mo6132a(null);
            }
            c20027p0.f64709e0 = null;
            C20002D c20002d = c20027p0.f64708d0;
            if (c20002d != null && (andSet = c20002d.f64644b.getAndSet(null)) != null) {
                andSet.mo6132a(null);
            }
        } else if (!z10 || !C19981l.m26521c(c20085m1, c20085m2) || !zM26560u2) {
            c20027p0.m26561v2();
        }
        if (C19981l.m26521c(c20085m1, c20085m2) && C19981l.m26521c(c20082l1, c20082l2) && C19981l.m26521c(c20448q, c20448q2) && C19981l.m26521c(c3039p1, c3039p2)) {
            return;
        }
        C21008k.m27770g(c20027p0).m27571P();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20019L0)) {
            return false;
        }
        C20019L0 c20019l0 = (C20019L0) obj;
        return this.f64677a == c20019l0.f64677a && this.f64678b == c20019l0.f64678b && C19981l.m26521c(this.f64679c, c20019l0.f64679c) && C19981l.m26521c(this.f64680d, c20019l0.f64680d) && C19981l.m26521c(this.f64681e, c20019l0.f64681e) && C19981l.m26521c(this.f64682f, c20019l0.f64682f) && this.f64683g == c20019l0.f64683g && C19981l.m26521c(this.f64684h, c20019l0.f64684h) && this.f64685j == c20019l0.f64685j && C19981l.m26521c(this.f64686k, c20019l0.f64686k) && C19981l.m26521c(this.f64687l, c20019l0.f64687l);
    }

    public final int hashCode() {
        int iHashCode = (this.f64686k.hashCode() + ((this.f64685j.hashCode() + ((this.f64684h.hashCode() + C1364j.m2296b((this.f64682f.hashCode() + ((this.f64681e.hashCode() + ((this.f64680d.hashCode() + ((this.f64679c.hashCode() + C1364j.m2296b(Boolean.hashCode(this.f64677a) * 31, 31, this.f64678b)) * 31)) * 31)) * 31)) * 31, 31, this.f64683g)) * 31)) * 31)) * 31;
        InterfaceC21358s interfaceC21358s = this.f64687l;
        return iHashCode + (interfaceC21358s == null ? 0 : interfaceC21358s.hashCode());
    }

    public final String toString() {
        return "TextFieldCoreModifier(isFocused=" + this.f64677a + ", isDragHovered=" + this.f64678b + ", textLayoutState=" + this.f64679c + ", textFieldState=" + this.f64680d + ", textFieldSelectionState=" + this.f64681e + ", cursorBrush=" + this.f64682f + ", writeable=" + this.f64683g + ", scrollState=" + this.f64684h + ", orientation=" + this.f64685j + ", toolbarRequester=" + this.f64686k + ", platformSelectionBehaviors=" + this.f64687l + ')';
    }
}
