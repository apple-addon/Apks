package p375Ri;

import bi.C10060L;
import bi.C10083v;
import p354Qi.C4813c;
import p354Qi.C4819i;
import p782nj.AbstractC20898m;
import p803oi.InterfaceC21222a;
import sj.AbstractC23226q;

/* JADX INFO: renamed from: Ri.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5472o implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18662a;

    /* JADX INFO: renamed from: b */
    public final Object f18663b;

    /* JADX INFO: renamed from: c */
    public final AbstractC20898m f18664c;

    public /* synthetic */ C5472o(Object obj, AbstractC20898m abstractC20898m, int i10) {
        this.f18662a = i10;
        this.f18663b = obj;
        this.f18664c = abstractC20898m;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f18662a) {
            case 0:
                C4819i c4819i = (C4819i) this.f18663b;
                C4813c c4813c = c4819i.f16106a;
                return C10083v.m14433R0(c4813c.f16094x.mo26890c(((C5479v) this.f18664c).f18673n, c4819i));
            default:
                return C10060L.m14338u(((AbstractC23226q.b) this.f18663b).f77496a.keySet(), ((AbstractC23226q) this.f18664c).mo29518o());
        }
    }
}
