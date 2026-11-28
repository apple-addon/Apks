package p379S1;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: S1.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5713p extends AbstractC19983n implements InterfaceC21233l<C25549S, InterfaceC25546Q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5688L f19315a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC5694S f19316b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5713p(C5688L c5688l, InterfaceC5694S interfaceC5694S) {
        super(1);
        this.f19315a = c5688l;
        this.f19316b = interfaceC5694S;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC25546Q invoke(C25549S c25549s) {
        C5688L c5688l = this.f19315a;
        c5688l.setPositionProvider(this.f19316b);
        c5688l.m8285o();
        return new C5712o(0);
    }
}
