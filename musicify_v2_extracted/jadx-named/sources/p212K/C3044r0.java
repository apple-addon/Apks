package p212K;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p786o1.AbstractC20986Y;

/* JADX INFO: renamed from: K.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LK/r0;", "Lo1/Y;", "LK/v0;", "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C3044r0 extends AbstractC20986Y<C3056v0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4709k f9897a;

    public C3044r0(InterfaceC4709k interfaceC4709k) {
        this.f9897a = interfaceC4709k;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C3056v0 c3056v0 = new C3056v0();
        c3056v0.f9928L = this.f9897a;
        return c3056v0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        C3056v0 c3056v0 = (C3056v0) cVar;
        InterfaceC4709k interfaceC4709k = c3056v0.f9928L;
        InterfaceC4709k interfaceC4709k2 = this.f9897a;
        if (C19981l.m26521c(interfaceC4709k, interfaceC4709k2)) {
            return;
        }
        c3056v0.m4884t2();
        c3056v0.f9928L = interfaceC4709k2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3044r0) && C19981l.m26521c(((C3044r0) obj).f9897a, this.f9897a);
    }

    public final int hashCode() {
        return this.f9897a.hashCode() * 31;
    }
}
