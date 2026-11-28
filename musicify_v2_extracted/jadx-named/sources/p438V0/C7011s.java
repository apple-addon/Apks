package p438V0;

import kotlin.Metadata;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p786o1.AbstractC20995d0;
import p786o1.C21008k;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: V0.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LV0/s;", "Lo1/Y;", "LV0/t;", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
final class C7011s extends AbstractC20986Y<C7012t> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC6967M, Unit> f23597a;

    /* JADX WARN: Multi-variable type inference failed */
    public C7011s(InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l) {
        this.f23597a = interfaceC21233l;
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new C7012t(this.f23597a);
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final void mo3014c(InterfaceC4280i.c cVar) {
        AbstractC20995d0 abstractC20995d0;
        C7012t c7012t = (C7012t) cVar;
        InterfaceC21233l<InterfaceC6967M, Unit> interfaceC21233l = this.f23597a;
        c7012t.f23598L = interfaceC21233l;
        if (c7012t.f14549a.f14548H && (abstractC20995d0 = C21008k.m27768e(c7012t, 2).f68385U) != null) {
            abstractC20995d0.m27738g2(interfaceC21233l, true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7011s) {
            return this.f23597a == ((C7011s) obj).f23597a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f23597a.hashCode();
    }
}
