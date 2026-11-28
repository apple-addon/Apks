package p984z0;

import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z0.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25544P implements InterfaceC25573c1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<C25549S, InterfaceC25546Q> f87813a;

    /* JADX INFO: renamed from: b */
    public InterfaceC25546Q f87814b;

    /* JADX WARN: Multi-variable type inference failed */
    public C25544P(InterfaceC21233l<? super C25549S, ? extends InterfaceC25546Q> interfaceC21233l) {
        this.f87813a = interfaceC21233l;
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: d */
    public final void mo1182d() {
        this.f87814b = this.f87813a.invoke(C25555V.f87862a);
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: f */
    public final void mo1184f() {
        InterfaceC25546Q interfaceC25546Q = this.f87814b;
        if (interfaceC25546Q != null) {
            interfaceC25546Q.dispose();
        }
        this.f87814b = null;
    }

    @Override // p984z0.InterfaceC25573c1
    /* JADX INFO: renamed from: e */
    public final void mo1183e() {
    }
}
