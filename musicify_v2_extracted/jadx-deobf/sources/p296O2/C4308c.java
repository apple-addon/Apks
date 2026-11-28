package p296O2;

import gi.AbstractC18775c;
import p215K2.InterfaceC3125i;
import p355Qj.InterfaceC4864g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4308c implements InterfaceC3125i<AbstractC4310e> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3125i<AbstractC4310e> f14603a;

    public C4308c(InterfaceC3125i<AbstractC4310e> interfaceC3125i) {
        this.f14603a = interfaceC3125i;
    }

    @Override // p215K2.InterfaceC3125i
    /* JADX INFO: renamed from: a */
    public final Object mo4920a(InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        return this.f14603a.mo4920a(new C4307b(interfaceC21237p, null), abstractC18775c);
    }

    @Override // p215K2.InterfaceC3125i
    public final InterfaceC4864g<AbstractC4310e> getData() {
        return this.f14603a.getData();
    }
}
