package p170I;

import com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3081m;
import p295O1.C4302p;
import p295O1.C4304r;
import p298O4.C4350G;
import p298O4.C4351H;
import p419U0.C6543c;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;
import p985z1.C25650H;
import p985z1.C25651I;

/* JADX INFO: renamed from: I.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2100c1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6793a;

    public /* synthetic */ C2100c1(int i10) {
        this.f6793a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6793a) {
            case 0:
                C2137p c2137p = (C2137p) obj;
                float f10 = c2137p.f6879a;
                return new C6543c((((long) Float.floatToRawIntBits(c2137p.f6880b)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32));
            case 1:
                C4350G destination = (C4350G) obj;
                C19981l.m26525g(destination, "destination");
                C4351H c4351h = destination.f14821c;
                if (c4351h == null || c4351h.f14831g.f17142c != destination.f14820b.f17135e) {
                    return null;
                }
                return c4351h;
            case 2:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 3:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9346P(1);
                return Unit.f64582a;
            case 4:
                InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f64582a;
            case 5:
                return String.valueOf(((Integer) obj).intValue());
            case 6:
                return MetricsLoggingEvent._init_$lambda$0((MetricsLoggingEvent) obj);
            case 7:
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                C4304r[] c4304rArr = C4302p.f14591b;
                C25651I c25651i = C25650H.f88185x;
                Boolean bool = Boolean.FALSE;
                C19981l.m26521c(obj2, bool);
                InterfaceC21233l<Object, Object> interfaceC21233l = c25651i.f88192b;
                C4302p c4302p = obj2 != null ? (C4302p) interfaceC21233l.invoke(obj2) : null;
                C19981l.m26522d(c4302p);
                Object obj3 = list.get(1);
                C19981l.m26521c(obj3, bool);
                C4302p c4302p2 = obj3 != null ? (C4302p) interfaceC21233l.invoke(obj3) : null;
                C19981l.m26522d(c4302p2);
                return new C3081m(c4302p.f14593a, c4302p2.f14593a);
        }
    }
}
