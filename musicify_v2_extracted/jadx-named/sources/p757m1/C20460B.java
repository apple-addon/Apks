package p757m1;

import kotlin.Metadata;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: m1.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"Lm1/B;", "Lo1/Y;", "Lm1/N;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C20460B extends AbstractC20986Y<C20484N> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21238q<InterfaceC20514d0, InterfaceC20506Z, C4287a, InterfaceC20510b0> f66469a;

    /* JADX WARN: Multi-variable type inference failed */
    public C20460B(InterfaceC21238q<? super InterfaceC20514d0, ? super InterfaceC20506Z, ? super C4287a, ? extends InterfaceC20510b0> interfaceC21238q) {
        this.f66469a = interfaceC21238q;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        C20484N c20484n = new C20484N();
        c20484n.f66511L = this.f66469a;
        return c20484n;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        ((C20484N) cVar).f66511L = this.f66469a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20460B) {
            return this.f66469a == ((C20460B) obj).f66469a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f66469a.hashCode();
    }
}
