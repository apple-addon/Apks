package p503Y5;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Y5.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7938u extends AbstractC19983n implements InterfaceC21233l<C7919b.b, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<C7919b.b.C26068b, Unit> f27147a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7938u(InterfaceC21233l interfaceC21233l) {
        super(1);
        this.f27147a = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C7919b.b bVar) {
        C7919b.b bVar2 = bVar;
        if (!(bVar2 instanceof C7919b.b.c) && !(bVar2 instanceof C7919b.b.d)) {
            if (bVar2 instanceof C7919b.b.C26068b) {
                InterfaceC21233l<C7919b.b.C26068b, Unit> interfaceC21233l = this.f27147a;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke((C7919b.b.C26068b) bVar2);
                }
            } else {
                boolean z10 = bVar2 instanceof C7919b.b.a;
            }
        }
        return Unit.f64582a;
    }
}
