package p398T0;

import kotlin.Metadata;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LT0/d;", "Lo1/Y;", "LT0/f;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C6240d extends AbstractC20986Y<C6242f> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC6225G, Unit> f20976a;

    /* JADX WARN: Multi-variable type inference failed */
    public C6240d(InterfaceC21233l<? super InterfaceC6225G, Unit> interfaceC21233l) {
        this.f20976a = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C6242f c6242f = new C6242f();
        c6242f.f20977L = this.f20976a;
        return c6242f;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C6242f) cVar).f20977L = this.f20976a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6240d) {
            return this.f20976a == ((C6240d) obj).f20976a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20976a.hashCode();
    }
}
