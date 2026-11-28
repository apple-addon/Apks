package x7;

import Ba.f0;
import F3.m;
import K.C1565w;
import N8.d;
import O0.i;
import Rb.A;
import Rb.C1874c;
import Rb.C1875d;
import Rb.I;
import Rb.n;
import S.C2062f1;
import S.O0;
import S.T0;
import Sa.Z;
import Sb.C2298v;
import Sb.I4;
import U.InterfaceC2404d;
import V0.C2558y;
import V0.a0;
import com.apple.android.music.collection2.fragment.k;
import com.apple.android.music.collection2.fragment.l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import kotlin.Unit;
import p042bi.o;
import p042bi.v;
import p308oi.q;
import p311p0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C7.a f83010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f83011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f83012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f83013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f83014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f83015f;

    public b(C7.a aVar, int i10, ArrayList arrayList, f0 f0Var, k kVar, l lVar) {
        this.f83010a = aVar;
        this.f83011b = i10;
        this.f83012c = arrayList;
        this.f83013d = f0Var;
        this.f83014e = kVar;
        this.f83015f = lVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        T0 t0E;
        p308oi.a aVar;
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            final C7.a aVar2 = this.f83010a;
            StringBuilder sb2 = new StringBuilder();
            String str = aVar2.f1915a;
            sb2.append(str);
            sb2.append("#");
            final int i10 = this.f83011b;
            sb2.append(i10);
            final String string = sb2.toString();
            final d f26924a = ((N8.q) interfaceC6988n2.y(n.f17014i)).getF26924a();
            Integer numValueOf = Integer.valueOf(i10);
            interfaceC6988n2.P(-1060383047);
            boolean zE = interfaceC6988n2.e(i10) | interfaceC6988n2.C(aVar2);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zE || objA == c0912a) {
                objA = new F(i10, aVar2);
                interfaceC6988n2.t(objA);
            }
            p308oi.a aVar3 = (p308oi.a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1060380026);
            boolean zO = interfaceC6988n2.O(string) | interfaceC6988n2.e(i10) | interfaceC6988n2.C(aVar2) | interfaceC6988n2.C(f26924a);
            Object objA2 = interfaceC6988n2.A();
            if (zO || objA2 == c0912a) {
                objA2 = new p308oi.a() { // from class: x7.a
                    @Override // p308oi.a
                    public final Object invoke() {
                        I.c(string, i10, "shelf", 0, null, aVar2.f1916b, null, null, false, null, f26924a, null, null, 7128);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            G.b.b(f26924a, string, numValueOf, aVar3, (p308oi.a) objA2, null, interfaceC6988n2, 0, 32);
            interfaceC6988n2.P(-1899557199);
            C1875d c1875dB = C1874c.b(interfaceC6988n2);
            interfaceC6988n2.P(1867570226);
            boolean zO2 = interfaceC6988n2.O(c1875dB);
            Object objA3 = interfaceC6988n2.A();
            if (zO2 || objA3 == c0912a) {
                objA3 = new C2558y(m.c(com.apple.android.music.utils.F.l(0.04f, m.L(c1875dB.f16992b), m.L(C2558y.f23304b))));
                interfaceC6988n2.t(objA3);
            }
            long j10 = ((C2558y) objA3).f23313a;
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            ArrayList arrayList = aVar2.f1917c;
            int contentType = ((MediaEntity) v.b0(arrayList)).getContentType();
            W8.c cVar = (contentType == 6 || contentType == 37) ? W8.c.f24809c : W8.c.f24807b;
            ArrayList arrayList2 = this.f83012c;
            if (arrayList2.size() == 1) {
                interfaceC6988n2.P(1489059335);
                C2298v.f20504a.getClass();
                T0 t0D = C2298v.d(0.0f, interfaceC6988n2, 48, 1);
                t0E = ExtensionsKt.e(t0D, 0.0f, c.f83017b, 0.0f, c.f83016a + t0D.f18673e, interfaceC6988n2, 5);
                interfaceC6988n2.J();
            } else if (i10 == o.s(arrayList2)) {
                interfaceC6988n2.P(1489471232);
                C2298v.f20504a.getClass();
                T0 t0D2 = C2298v.d(0.0f, interfaceC6988n2, 48, 1);
                t0E = ExtensionsKt.e(t0D2, 0.0f, 0, 0.0f, c.f83016a + t0D2.f18673e, interfaceC6988n2, 5);
                interfaceC6988n2.J();
            } else if (i10 == 0) {
                interfaceC6988n2.P(1489804234);
                interfaceC6988n2.J();
                t0E = O0.b(0.0f, c.f83017b, 0.0f, c.f83016a, 5);
            } else {
                interfaceC6988n2.P(1490049351);
                C2298v.f20504a.getClass();
                t0E = ExtensionsKt.e(C2298v.d(0.0f, interfaceC6988n2, 48, 1), 0.0f, 0, 0.0f, c.f83016a, interfaceC6988n2, 5);
                interfaceC6988n2.J();
            }
            i iVarE = O0.e(C1565w.b(C2062f1.e(i.a.f14365a, 1.0f), j10, a0.f23213a), t0E);
            A a10 = new A(str, 2);
            interfaceC6988n2.P(-1060291761);
            if (aVar2.f1918d) {
                interfaceC6988n2.P(-1060290394);
                f0 f0Var = this.f83013d;
                boolean zO3 = interfaceC6988n2.O(f0Var) | interfaceC6988n2.C(aVar2);
                Object objA4 = interfaceC6988n2.A();
                if (zO3 || objA4 == c0912a) {
                    objA4 = new Z(f0Var, aVar2, 1);
                    interfaceC6988n2.t(objA4);
                }
                aVar = (p308oi.a) objA4;
                interfaceC6988n2.J();
            } else {
                aVar = null;
            }
            p308oi.a aVar4 = aVar;
            interfaceC6988n2.J();
            I4.a(iVarE, aVar2.f1916b, null, arrayList, cVar, 0, false, false, false, string, a10, aVar4, this.f83014e, this.f83015f, false, interfaceC6988n2, 0, 0, 33740);
        }
        return Unit.f62964a;
    }
}
