package p358R1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.C4101g;
import p419U0.C6544d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: R1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4929h extends AbstractC19983n implements InterfaceC21233l<C6544d, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4930i f16607a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4929h(C4930i c4930i) {
        super(1);
        this.f16607a = c4930i;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C6544d c6544d) {
        C6544d c6544d2 = c6544d;
        C4930i c4930i = this.f16607a;
        if (c4930i.f14548H) {
            C4101g.m6221c(c4930i.m6437f2(), null, null, new C4928g(c4930i, c6544d2, null), 3);
        }
        return Unit.f64582a;
    }
}
