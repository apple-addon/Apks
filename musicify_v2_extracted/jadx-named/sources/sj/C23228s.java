package sj;

import bi.C10060L;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: sj.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23228s implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final AbstractC23226q.b f77510a;

    /* JADX INFO: renamed from: b */
    public final AbstractC23226q f77511b;

    public C23228s(AbstractC23226q.b bVar, AbstractC23226q abstractC23226q) {
        this.f77510a = bVar;
        this.f77511b = abstractC23226q;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        return C10060L.m14338u(this.f77510a.f77497b.keySet(), this.f77511b.mo29519p());
    }
}
