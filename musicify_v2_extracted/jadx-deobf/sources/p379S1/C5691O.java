package p379S1;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p420U1.C6552F;
import p420U1.C6554H;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: S1.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5691O extends AbstractC19983n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19273a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19274b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5691O(Object obj, int i10) {
        super(1);
        this.f19273a = i10;
        this.f19274b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19273a) {
            case 0:
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) obj;
                C5688L c5688l = (C5688L) this.f19274b;
                Handler handler = c5688l.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC21222a.invoke();
                } else {
                    Handler handler2 = c5688l.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC5690N(interfaceC21222a, 0));
                    }
                }
                break;
            default:
                C6554H.m8848a((InterfaceC24253L) obj, (C6552F) this.f19274b);
                break;
        }
        return Unit.f64582a;
    }
}
