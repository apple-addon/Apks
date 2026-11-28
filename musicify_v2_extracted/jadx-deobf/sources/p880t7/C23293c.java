package p880t7;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p438V0.C7009q;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p902ui.C23530a;
import p921w1.C24249H;
import p921w1.C24270k;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: t7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C23293c implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f77859a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f77860b;

    public /* synthetic */ C23293c(int i10, InterfaceC21222a interfaceC21222a) {
        this.f77859a = i10;
        this.f77860b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f77859a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                C23292b c23292b = (C23292b) this.f77860b.invoke();
                graphicsLayer.mo9340F(c23292b.f77855a);
                float f10 = c23292b.f77856b;
                graphicsLayer.mo9355r0(f10);
                graphicsLayer.mo9351f1(f10);
                graphicsLayer.mo9357y0(C7009q.m9456a(0.5f, 0.0f));
                break;
            default:
                InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                Object objInvoke = this.f77860b.invoke();
                if (Float.isNaN(((Number) objInvoke).floatValue())) {
                    objInvoke = null;
                }
                Float f11 = (Float) objInvoke;
                C24249H.m30473m(interfaceC24253L, new C24270k(f11 != null ? f11.floatValue() : 0.0f, new C23530a(0.0f, 1.0f), 0));
                break;
        }
        return Unit.f64582a;
    }
}
