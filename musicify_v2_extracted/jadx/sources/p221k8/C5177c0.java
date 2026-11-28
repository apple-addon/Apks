package p221k8;

import N8.q;
import android.content.Context;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.c;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p200j8.x;
import p200j8.y;
import p200j8.z;
import p308oi.a;
import p308oi.p;
import p446w0.C6472p1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: k8.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5177c0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<x> f62326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6472p1 f62327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f62328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f62329d;

    public C5177c0(InterfaceC7000t0 interfaceC7000t0, C6472p1 c6472p1, q qVar, Context context) {
        this.f62326a = interfaceC7000t0;
        this.f62327b = c6472p1;
        this.f62328c = qVar;
        this.f62329d = context;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        x xVarE;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            for (final y type : y.a()) {
                interfaceC6988n2.P(2129169727);
                boolean zO = interfaceC6988n2.O(type);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zO || objA == c0912a) {
                    l.g(type, "type");
                    int i10 = z.a.f60358a[type.ordinal()];
                    if (i10 == 1) {
                        xVarE = z.e();
                    } else if (i10 == 2) {
                        xVarE = z.f();
                    } else if (i10 == 3) {
                        xVarE = z.d();
                    } else if (i10 == 4) {
                        xVarE = z.b();
                    } else {
                        if (i10 != 5) {
                            throw new n();
                        }
                        xVarE = z.c();
                    }
                    objA = xVarE;
                    interfaceC6988n2.t(objA);
                }
                final x xVar = (x) objA;
                interfaceC6988n2.J();
                Pair<Long, Long> pair = xVar.f60354a;
                final InterfaceC7000t0<x> interfaceC7000t0 = this.f62326a;
                x value = interfaceC7000t0.getValue();
                final boolean zEquals = pair.equals(value != null ? value.f60354a : null);
                String strS = O1.q.s(interfaceC6988n2, type.e());
                interfaceC6988n2.P(2129180556);
                boolean zO2 = interfaceC6988n2.O(interfaceC7000t0) | interfaceC6988n2.c(zEquals);
                final C6472p1 c6472p1 = this.f62327b;
                boolean zO3 = zO2 | interfaceC6988n2.O(c6472p1) | interfaceC6988n2.O(xVar);
                final q qVar = this.f62328c;
                boolean zC = zO3 | interfaceC6988n2.C(qVar);
                final Context context = this.f62329d;
                boolean zC2 = zC | interfaceC6988n2.C(context) | interfaceC6988n2.O(type);
                Object objA2 = interfaceC6988n2.A();
                if (zC2 || objA2 == c0912a) {
                    objA2 = new a() { // from class: k8.b0
                        @Override // p308oi.a
                        public final Object invoke() {
                            x xVar2;
                            C6472p1 c6472p2 = c6472p1;
                            if (zEquals) {
                                xVar2 = null;
                                c6472p2.f(null, null);
                            } else {
                                xVar2 = xVar;
                                Pair<Long, Long> pair2 = xVar2.f60354a;
                                c6472p2.f(Long.valueOf(pair2.getFirst().longValue()), Long.valueOf(pair2.getSecond().longValue()));
                                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SELECT;
                                String string = context.getString(type.e());
                                l.f(string, "getString(...)");
                                c.h(qVar, clickTargetType, clickActionType, "dateSpanPicker_".concat(string), null, null, null, null, null, null, 1008);
                            }
                            interfaceC7000t0.setValue(xVar2);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                C5230u0.a(strS, zEquals, (a) objA2, null, interfaceC6988n2, 0, 8);
            }
        }
        return Unit.f62964a;
    }
}
