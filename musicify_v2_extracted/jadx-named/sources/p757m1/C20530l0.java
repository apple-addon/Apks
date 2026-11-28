package p757m1;

import kotlin.Metadata;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m1.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lm1/l0;", "Lo1/Y;", "Lm1/o0;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C20530l0 extends AbstractC20986Y<C20536o0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC20458A, Unit> f66642a;

    /* JADX WARN: Multi-variable type inference failed */
    public C20530l0(InterfaceC21233l<? super InterfaceC20458A, Unit> interfaceC21233l) {
        this.f66642a = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C20536o0 c20536o0 = new C20536o0();
        c20536o0.f66644L = this.f66642a;
        return c20536o0;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C20536o0) cVar).f66644L = this.f66642a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20530l0) {
            return this.f66642a == ((C20530l0) obj).f66642a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f66642a.hashCode();
    }
}
