package p212K;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p683i1.InterfaceC19053O;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: K.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LK/Y;", "Lo1/Y;", "LK/Z;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C2988Y extends AbstractC20986Y<C2990Z> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4709k f9671a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2958I0 f9672b;

    /* JADX INFO: renamed from: c */
    public final boolean f9673c;

    /* JADX INFO: renamed from: d */
    public final boolean f9674d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21222a<Unit> f9675e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21222a<Unit> f9676f;

    /* JADX INFO: renamed from: g */
    public final boolean f9677g;

    public C2988Y() {
        throw null;
    }

    public C2988Y(InterfaceC4709k interfaceC4709k, InterfaceC2958I0 interfaceC2958I0, boolean z10, boolean z11, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2) {
        this.f9671a = interfaceC4709k;
        this.f9672b = interfaceC2958I0;
        this.f9673c = z10;
        this.f9674d = z11;
        this.f9675e = interfaceC21222a;
        this.f9676f = interfaceC21222a2;
        this.f9677g = true;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C2990Z(this.f9675e, this.f9676f, this.f9677g, this.f9671a, this.f9672b, this.f9673c, this.f9674d);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        InterfaceC19053O interfaceC19053O;
        C2990Z c2990z = (C2990Z) cVar;
        c2990z.f9679p0 = this.f9677g;
        boolean z10 = false;
        boolean z11 = c2990z.f9678o0 == null;
        InterfaceC21222a<Unit> interfaceC21222a = this.f9676f;
        if (z11 != (interfaceC21222a == null)) {
            c2990z.m4832x2();
            C21008k.m27770g(c2990z).m27572Q();
            z10 = true;
        }
        c2990z.f9678o0 = interfaceC21222a;
        boolean z12 = c2990z.f9700X;
        boolean z13 = this.f9674d;
        boolean z14 = z12 != z13 ? true : z10;
        c2990z.m4825F2(this.f9671a, this.f9672b, this.f9673c, z13, null, null, this.f9675e);
        if (!z14 || (interfaceC19053O = c2990z.f9704b0) == null) {
            return;
        }
        interfaceC19053O.mo25266M0();
        Unit unit = Unit.f64582a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2988Y.class != obj.getClass()) {
            return false;
        }
        C2988Y c2988y = (C2988Y) obj;
        return C19981l.m26521c(this.f9671a, c2988y.f9671a) && C19981l.m26521c(this.f9672b, c2988y.f9672b) && this.f9673c == c2988y.f9673c && this.f9674d == c2988y.f9674d && this.f9675e == c2988y.f9675e && this.f9676f == c2988y.f9676f && this.f9677g == c2988y.f9677g;
    }

    public final int hashCode() {
        InterfaceC4709k interfaceC4709k = this.f9671a;
        int iHashCode = (interfaceC4709k != null ? interfaceC4709k.hashCode() : 0) * 31;
        InterfaceC2958I0 interfaceC2958I0 = this.f9672b;
        int iHashCode2 = (this.f9675e.hashCode() + C1364j.m2296b(C1364j.m2296b((iHashCode + (interfaceC2958I0 != null ? interfaceC2958I0.hashCode() : 0)) * 31, 31, this.f9673c), 29791, this.f9674d)) * 961;
        InterfaceC21222a<Unit> interfaceC21222a = this.f9676f;
        return Boolean.hashCode(this.f9677g) + ((iHashCode2 + (interfaceC21222a != null ? interfaceC21222a.hashCode() : 0)) * 961);
    }
}
