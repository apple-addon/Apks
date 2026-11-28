package p517Z;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p212K.InterfaceC2958I0;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p803oi.InterfaceC21222a;
import p921w1.C24271l;

/* JADX INFO: renamed from: Z.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LZ/a;", "Lo1/Y;", "LZ/d;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C8027a extends AbstractC20986Y<C8030d> {

    /* JADX INFO: renamed from: a */
    public final boolean f27847a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4709k f27848b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2958I0 f27849c;

    /* JADX INFO: renamed from: d */
    public final boolean f27850d;

    /* JADX INFO: renamed from: e */
    public final boolean f27851e;

    /* JADX INFO: renamed from: f */
    public final C24271l f27852f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC21222a<Unit> f27853g;

    public C8027a() {
        throw null;
    }

    public C8027a(boolean z10, InterfaceC4709k interfaceC4709k, InterfaceC2958I0 interfaceC2958I0, boolean z11, boolean z12, C24271l c24271l, InterfaceC21222a interfaceC21222a) {
        this.f27847a = z10;
        this.f27848b = interfaceC4709k;
        this.f27849c = interfaceC2958I0;
        this.f27850d = z11;
        this.f27851e = z12;
        this.f27852f = c24271l;
        this.f27853g = interfaceC21222a;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C8030d c8030d = new C8030d(this.f27848b, this.f27849c, this.f27850d, this.f27851e, null, this.f27852f, this.f27853g);
        c8030d.f27859p0 = this.f27847a;
        return c8030d;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C8030d c8030d = (C8030d) cVar;
        boolean z10 = c8030d.f27859p0;
        boolean z11 = this.f27847a;
        if (z10 != z11) {
            c8030d.f27859p0 = z11;
            C21008k.m27770g(c8030d).m27572Q();
        }
        c8030d.m4825F2(this.f27848b, this.f27849c, this.f27850d, this.f27851e, null, this.f27852f, this.f27853g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8027a.class != obj.getClass()) {
            return false;
        }
        C8027a c8027a = (C8027a) obj;
        return this.f27847a == c8027a.f27847a && C19981l.m26521c(this.f27848b, c8027a.f27848b) && C19981l.m26521c(this.f27849c, c8027a.f27849c) && this.f27850d == c8027a.f27850d && this.f27851e == c8027a.f27851e && C19981l.m26521c(this.f27852f, c8027a.f27852f) && this.f27853g == c8027a.f27853g;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f27847a) * 31;
        InterfaceC4709k interfaceC4709k = this.f27848b;
        int iHashCode2 = (iHashCode + (interfaceC4709k != null ? interfaceC4709k.hashCode() : 0)) * 31;
        InterfaceC2958I0 interfaceC2958I0 = this.f27849c;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((iHashCode2 + (interfaceC2958I0 != null ? interfaceC2958I0.hashCode() : 0)) * 31, 31, this.f27850d), 31, this.f27851e);
        C24271l c24271l = this.f27852f;
        return this.f27853g.hashCode() + ((iM2296b + (c24271l != null ? Integer.hashCode(c24271l.f81970a) : 0)) * 31);
    }
}
