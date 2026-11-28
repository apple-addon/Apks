package p439vc;

import H0.h;
import H0.i;
import X2.s;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.j;
import p135g3.z;
import p263mc.InterfaceC5482a;
import p308oi.q;
import p322pc.C5711o;
import p322pc.O;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f77603a = new h(1460369482, a.f77606a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f77604b = new h(-1272031251, b.f77607a, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f77605c = new h(-705179633, C0854c.f77608a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<z, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f77606a = new a();

        @Override // p308oi.q
        public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
            z Row = zVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            l.g(Row, "$this$Row");
            s.a aVar = s.a.f25535a;
            s sVarA = Row.a(B.a(aVar));
            j.a(Row.a(B.g(B.c(aVar))), 0, 0, i.c(-1889527660, true, new p439vc.a(sVarA), interfaceC6988n2), interfaceC6988n2, 3072, 6);
            j.a(Row.a(B.g(B.c(aVar))), 0, 0, i.c(1140043709, true, new p439vc.b(sVarA), interfaceC6988n2), interfaceC6988n2, 3072, 6);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f77607a = new b();

        @Override // p308oi.q
        public final Unit invoke(Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num2.intValue() & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C5711o.a(0.0f, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: vc.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0854c implements q<InterfaceC5482a, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0854c f77608a = new C0854c();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC5482a interfaceC5482a, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC5482a item = interfaceC5482a;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "item");
            if ((iIntValue & 6) == 0) {
                iIntValue |= (iIntValue & 8) == 0 ? interfaceC6988n2.O(item) : interfaceC6988n2.C(item) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O.a(item, p302oc.b.f67354y, false, interfaceC6988n2, (iIntValue & 14) | 48, 4);
            }
            return Unit.f62964a;
        }
    }
}
