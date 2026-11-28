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
import p964y1.EnumC25271a;

/* JADX INFO: renamed from: Z.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LZ/j;", "Lo1/Y;", "LZ/l;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C8036j extends AbstractC20986Y<C8038l> {

    /* JADX INFO: renamed from: a */
    public final EnumC25271a f27876a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4709k f27877b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2958I0 f27878c;

    /* JADX INFO: renamed from: d */
    public final boolean f27879d;

    /* JADX INFO: renamed from: e */
    public final C24271l f27880e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21222a<Unit> f27881f;

    public C8036j() {
        throw null;
    }

    public C8036j(EnumC25271a enumC25271a, InterfaceC4709k interfaceC4709k, InterfaceC2958I0 interfaceC2958I0, boolean z10, C24271l c24271l, InterfaceC21222a interfaceC21222a) {
        this.f27876a = enumC25271a;
        this.f27877b = interfaceC4709k;
        this.f27878c = interfaceC2958I0;
        this.f27879d = z10;
        this.f27880e = c24271l;
        this.f27881f = interfaceC21222a;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C8038l c8038l = new C8038l(this.f27877b, this.f27878c, false, this.f27879d, null, this.f27880e, this.f27881f);
        c8038l.f27884p0 = this.f27876a;
        return c8038l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C8038l c8038l = (C8038l) cVar;
        EnumC25271a enumC25271a = c8038l.f27884p0;
        EnumC25271a enumC25271a2 = this.f27876a;
        if (enumC25271a != enumC25271a2) {
            c8038l.f27884p0 = enumC25271a2;
            C21008k.m27770g(c8038l).m27572Q();
        }
        c8038l.m4825F2(this.f27877b, this.f27878c, false, this.f27879d, null, this.f27880e, this.f27881f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8036j.class != obj.getClass()) {
            return false;
        }
        C8036j c8036j = (C8036j) obj;
        return this.f27876a == c8036j.f27876a && C19981l.m26521c(this.f27877b, c8036j.f27877b) && C19981l.m26521c(this.f27878c, c8036j.f27878c) && this.f27879d == c8036j.f27879d && C19981l.m26521c(this.f27880e, c8036j.f27880e) && this.f27881f == c8036j.f27881f;
    }

    public final int hashCode() {
        int iHashCode = this.f27876a.hashCode() * 31;
        InterfaceC4709k interfaceC4709k = this.f27877b;
        int iHashCode2 = (iHashCode + (interfaceC4709k != null ? interfaceC4709k.hashCode() : 0)) * 31;
        InterfaceC2958I0 interfaceC2958I0 = this.f27878c;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((iHashCode2 + (interfaceC2958I0 != null ? interfaceC2958I0.hashCode() : 0)) * 31, 31, false), 31, this.f27879d);
        C24271l c24271l = this.f27880e;
        return this.f27881f.hashCode() + ((iM2296b + (c24271l != null ? Integer.hashCode(c24271l.f81970a) : 0)) * 31);
    }
}
