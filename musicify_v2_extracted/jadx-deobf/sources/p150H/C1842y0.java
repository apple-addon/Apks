package p150H;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1842y0 extends AbstractC19983n implements InterfaceC21233l<InterfaceC6967M, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f5953a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Boolean> f5954b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1842y0(InterfaceC21222a interfaceC21222a, boolean z10) {
        super(1);
        this.f5953a = z10;
        this.f5954b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(InterfaceC6967M interfaceC6967M) {
        interfaceC6967M.mo9356v0(!this.f5953a && this.f5954b.invoke().booleanValue());
        return Unit.f64582a;
    }
}
