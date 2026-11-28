package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p438V0.InterfaceC6967M;
import p558b0.InterfaceC9632R0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.S2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5950S2 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20047a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f20048b;

    public /* synthetic */ C5950S2(int i10, InterfaceC21222a interfaceC21222a) {
        this.f20047a = i10;
        this.f20048b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f20047a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9354r(((Number) this.f20048b.invoke()).floatValue());
                break;
            default:
                InterfaceC9632R0 KeyboardActions = (InterfaceC9632R0) obj;
                C19981l.m26525g(KeyboardActions, "$this$KeyboardActions");
                this.f20048b.invoke();
                break;
        }
        return Unit.f64582a;
    }
}
