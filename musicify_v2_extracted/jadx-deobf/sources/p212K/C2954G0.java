package p212K;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p786o1.AbstractC20986Y;
import p786o1.InterfaceC21006j;

/* JADX INFO: renamed from: K.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LK/G0;", "Lo1/Y;", "LK/H0;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C2954G0 extends AbstractC20986Y<C2956H0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4709k f9562a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2958I0 f9563b;

    public C2954G0(InterfaceC4709k interfaceC4709k, InterfaceC2958I0 interfaceC2958I0) {
        this.f9562a = interfaceC4709k;
        this.f9563b = interfaceC2958I0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        InterfaceC21006j interfaceC21006jMo4786a = this.f9563b.mo4786a(this.f9562a);
        C2956H0 c2956h0 = new C2956H0();
        c2956h0.f9567Q = interfaceC21006jMo4786a;
        c2956h0.m27774r2(interfaceC21006jMo4786a);
        return c2956h0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C2956H0 c2956h0 = (C2956H0) cVar;
        InterfaceC21006j interfaceC21006jMo4786a = this.f9563b.mo4786a(this.f9562a);
        c2956h0.m27775s2(c2956h0.f9567Q);
        c2956h0.f9567Q = interfaceC21006jMo4786a;
        c2956h0.m27774r2(interfaceC21006jMo4786a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2954G0)) {
            return false;
        }
        C2954G0 c2954g0 = (C2954G0) obj;
        return C19981l.m26521c(this.f9562a, c2954g0.f9562a) && C19981l.m26521c(this.f9563b, c2954g0.f9563b);
    }

    public final int hashCode() {
        return this.f9563b.hashCode() + (this.f9562a.hashCode() * 31);
    }
}
