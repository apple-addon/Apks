package la;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2098c;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: la.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C20297x implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f65862a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c f65863b;

    public /* synthetic */ C20297x(C2098c c2098c, int i10) {
        this.f65862a = i10;
        this.f65863b = c2098c;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
        switch (this.f65862a) {
            case 0:
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9340F(((Number) this.f65863b.m3481d()).floatValue());
                break;
            default:
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9340F(((Number) this.f65863b.m3481d()).floatValue());
                break;
        }
        return Unit.f64582a;
    }
}
