package p808p1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p438V0.InterfaceC7016x;
import p478X0.InterfaceC7568e;
import p498Y0.C7880e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p1.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21504z0 extends AbstractC19983n implements InterfaceC21233l<InterfaceC7568e, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21375A0 f69750a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21504z0(C21375A0 c21375a0) {
        super(1);
        this.f69750a = c21375a0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(InterfaceC7568e interfaceC7568e) {
        InterfaceC7568e interfaceC7568e2 = interfaceC7568e;
        InterfaceC7016x interfaceC7016xM10019a = interfaceC7568e2.mo10004E1().m10019a();
        InterfaceC21237p<? super InterfaceC7016x, ? super C7880e, Unit> interfaceC21237p = this.f69750a.f69441d;
        if (interfaceC21237p != null) {
            interfaceC21237p.invoke(interfaceC7016xM10019a, interfaceC7568e2.mo10004E1().f25718b);
        }
        return Unit.f64582a;
    }
}
