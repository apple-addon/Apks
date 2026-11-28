package p378S0;

import kotlin.Metadata;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p478X0.InterfaceC7566c;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LS0/n;", "Lo1/Y;", "LS0/o;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C5664n extends AbstractC20986Y<C5665o> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC7566c, Unit> f19177a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5664n(InterfaceC21233l<? super InterfaceC7566c, Unit> interfaceC21233l) {
        this.f19177a = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C5665o c5665o = new C5665o();
        c5665o.f19178L = this.f19177a;
        return c5665o;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C5665o) cVar).f19178L = this.f19177a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5664n) {
            return this.f19177a == ((C5664n) obj).f19177a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f19177a.hashCode();
    }
}
