package p293O;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: O.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LO/Q0;", "Lo1/Y;", "LO/a1;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C4176Q0 extends AbstractC20986Y<C4196a1> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4208e1 f14017a;

    /* JADX INFO: renamed from: b */
    public final EnumC4150D0 f14018b;

    /* JADX INFO: renamed from: c */
    public final boolean f14019c;

    /* JADX INFO: renamed from: d */
    public final boolean f14020d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4709k f14021e;

    public C4176Q0(InterfaceC4208e1 interfaceC4208e1, EnumC4150D0 enumC4150D0, boolean z10, boolean z11, InterfaceC4709k interfaceC4709k) {
        this.f14017a = interfaceC4208e1;
        this.f14018b = enumC4150D0;
        this.f14019c = z10;
        this.f14020d = z11;
        this.f14021e = interfaceC4709k;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        InterfaceC4709k interfaceC4709k = this.f14021e;
        return new C4196a1(null, null, this.f14018b, this.f14017a, interfaceC4709k, null, this.f14019c, this.f14020d);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        InterfaceC4709k interfaceC4709k = this.f14021e;
        ((C4196a1) cVar).m6367M2(null, null, this.f14018b, this.f14017a, interfaceC4709k, null, this.f14019c, this.f14020d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4176Q0)) {
            return false;
        }
        C4176Q0 c4176q0 = (C4176Q0) obj;
        return C19981l.m26521c(this.f14017a, c4176q0.f14017a) && this.f14018b == c4176q0.f14018b && this.f14019c == c4176q0.f14019c && this.f14020d == c4176q0.f14020d && C19981l.m26521c(this.f14021e, c4176q0.f14021e);
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b(C1364j.m2296b((this.f14018b.hashCode() + (this.f14017a.hashCode() * 31)) * 961, 31, this.f14019c), 961, this.f14020d);
        InterfaceC4709k interfaceC4709k = this.f14021e;
        return (iM2296b + (interfaceC4709k != null ? interfaceC4709k.hashCode() : 0)) * 31;
    }
}
