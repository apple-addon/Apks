package I;

import com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6728a;

    public /* synthetic */ c1(int i10) {
        this.f6728a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6728a) {
            case 0:
                C1257p c1257p = (C1257p) obj;
                float f10 = c1257p.f6814a;
                return new U0.c((((long) Float.floatToRawIntBits(c1257p.f6815b)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32));
            case 1:
                O4.G destination = (O4.G) obj;
                kotlin.jvm.internal.l.g(destination, "destination");
                O4.H h3 = destination.f14634c;
                if (h3 == null || h3.f14644g.f16926c != destination.f14633b.f16919e) {
                    return null;
                }
                return h3;
            case 2:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 3:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.P(1);
                return Unit.f62964a;
            case 4:
                p447w1.L clearAndSetSemantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f62964a;
            case 5:
                return String.valueOf(((Integer) obj).intValue());
            case 6:
                return MetricsLoggingEvent._init_$lambda$0((MetricsLoggingEvent) obj);
            case 7:
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                O1.r[] rVarArr = O1.p.f14408b;
                p507z1.I i10 = p507z1.H.f86268x;
                Boolean bool = Boolean.FALSE;
                kotlin.jvm.internal.l.c(obj2, bool);
                p308oi.l<Object, Object> lVar = i10.f86275b;
                O1.p pVar = obj2 != null ? (O1.p) lVar.invoke(obj2) : null;
                kotlin.jvm.internal.l.d(pVar);
                Object obj3 = list.get(1);
                kotlin.jvm.internal.l.c(obj3, bool);
                O1.p pVar2 = obj3 != null ? (O1.p) lVar.invoke(obj3) : null;
                kotlin.jvm.internal.l.d(pVar2);
                return new K1.m(pVar.f14410a, pVar2.f14410a);
        }
    }
}
