package p517Z;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p786o1.AbstractC20986Y;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;
import p921w1.C24271l;

/* JADX INFO: renamed from: Z.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LZ/e;", "Lo1/Y;", "LZ/i;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C8031e extends AbstractC20986Y<C8035i> {

    /* JADX INFO: renamed from: a */
    public final boolean f27860a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4709k f27861b;

    /* JADX INFO: renamed from: c */
    public final boolean f27862c;

    /* JADX INFO: renamed from: d */
    public final boolean f27863d;

    /* JADX INFO: renamed from: e */
    public final C24271l f27864e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21233l<Boolean, Unit> f27865f;

    public C8031e() {
        throw null;
    }

    public C8031e(boolean z10, InterfaceC4709k interfaceC4709k, boolean z11, boolean z12, C24271l c24271l, InterfaceC21233l interfaceC21233l) {
        this.f27860a = z10;
        this.f27861b = interfaceC4709k;
        this.f27862c = z11;
        this.f27863d = z12;
        this.f27864e = c24271l;
        this.f27865f = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C8035i(this.f27860a, this.f27861b, this.f27862c, this.f27863d, this.f27864e, this.f27865f);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C8035i c8035i = (C8035i) cVar;
        boolean z10 = c8035i.f27873p0;
        boolean z11 = this.f27860a;
        if (z10 != z11) {
            c8035i.f27873p0 = z11;
            C21008k.m27770g(c8035i).m27572Q();
        }
        c8035i.f27874q0 = this.f27865f;
        c8035i.m4825F2(this.f27861b, null, this.f27862c, this.f27863d, null, this.f27864e, c8035i.f27875r0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8031e.class != obj.getClass()) {
            return false;
        }
        C8031e c8031e = (C8031e) obj;
        return this.f27860a == c8031e.f27860a && C19981l.m26521c(this.f27861b, c8031e.f27861b) && this.f27862c == c8031e.f27862c && this.f27863d == c8031e.f27863d && C19981l.m26521c(this.f27864e, c8031e.f27864e) && this.f27865f == c8031e.f27865f;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f27860a) * 31;
        InterfaceC4709k interfaceC4709k = this.f27861b;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((iHashCode + (interfaceC4709k != null ? interfaceC4709k.hashCode() : 0)) * 961, 31, this.f27862c), 31, this.f27863d);
        C24271l c24271l = this.f27864e;
        return this.f27865f.hashCode() + ((iM2296b + (c24271l != null ? Integer.hashCode(c24271l.f81970a) : 0)) * 31);
    }
}
