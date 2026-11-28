package p150H;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p170I.C2046C0;
import p438V0.C7003l0;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1830s0 extends AbstractC19983n implements InterfaceC21233l<InterfaceC6967M, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0.a.C25966a f5926a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2046C0.a.C25966a f5927b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2046C0.a.C25966a f5928c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1830s0(C2046C0.a.C25966a c25966a, C2046C0.a.C25966a c25966a2, C2046C0.a.C25966a c25966a3) {
        super(1);
        this.f5926a = c25966a;
        this.f5927b = c25966a2;
        this.f5928c = c25966a3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(InterfaceC6967M interfaceC6967M) {
        InterfaceC6967M interfaceC6967M2 = interfaceC6967M;
        C2046C0.a.C25966a c25966a = this.f5926a;
        interfaceC6967M2.mo9354r(c25966a != null ? ((Number) c25966a.getValue()).floatValue() : 1.0f);
        C2046C0.a.C25966a c25966a2 = this.f5927b;
        interfaceC6967M2.mo9355r0(c25966a2 != null ? ((Number) c25966a2.getValue()).floatValue() : 1.0f);
        interfaceC6967M2.mo9351f1(c25966a2 != null ? ((Number) c25966a2.getValue()).floatValue() : 1.0f);
        C2046C0.a.C25966a c25966a3 = this.f5928c;
        interfaceC6967M2.mo9357y0(c25966a3 != null ? ((C7003l0) c25966a3.getValue()).f23591a : C7003l0.f23589b);
        return Unit.f64582a;
    }
}
