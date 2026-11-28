package p493y7;

import D7.d;
import D7.g;
import D7.n;
import D7.r;
import H0.h;
import K.C1570y0;
import O.C1769p0;
import O0.i;
import Rb.I;
import S.C2062f1;
import S.InterfaceC2095v;
import S.T0;
import Sb.B5;
import Sb.C2332z5;
import T4.B;
import U.C2403c;
import U.E;
import U.L;
import U4.b;
import U4.e;
import W8.a;
import Wb.s;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p453w7.C6585w;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f85056H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ h f85057L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final /* synthetic */ l<E, Unit> f85058M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f85059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0 f85060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<Pair<String, p<InterfaceC6988n, Integer, Unit>>> f85061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e<D7.p> f85062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f85063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f85064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2332z5 f85065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f85066h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D7.q f85067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ r f85068k;
    public final /* synthetic */ l<H, Unit> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p<n, d, Unit> f85069x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p<n, g, Unit> f85070y;

    public t(L l, T0 t9, List list, e eVar, InterfaceC7000t0 interfaceC7000t0, s sVar, C2332z5 c2332z5, boolean z10, D7.q qVar, r rVar, l lVar, p pVar, p pVar2, p pVar3, h hVar, l lVar2) {
        this.f85059a = l;
        this.f85060b = t9;
        this.f85061c = list;
        this.f85062d = eVar;
        this.f85063e = interfaceC7000t0;
        this.f85064f = sVar;
        this.f85065g = c2332z5;
        this.f85066h = z10;
        this.f85067j = qVar;
        this.f85068k = rVar;
        this.l = lVar;
        this.f85069x = pVar;
        this.f85070y = pVar2;
        this.f85056H = pVar3;
        this.f85057L = hVar;
        this.f85058M = lVar2;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
        B5 b5A;
        InterfaceC2095v BoxWithConstraints = interfaceC2095v;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            float fD = BoxWithConstraints.d();
            interfaceC6988n2.P(-160152813);
            interfaceC6988n2.P(-1598951919);
            boolean z10 = I.a(interfaceC6988n2) && !ExtensionsKt.n(interfaceC6988n2);
            interfaceC6988n2.J();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10) {
                interfaceC6988n2.P(-1598950415);
                interfaceC6988n2.P(631110198);
                E1 e10 = Rb.n.f17010e;
                X xD = ((p036bc.g) interfaceC6988n2.y(e10)).f35713q.d(interfaceC6988n2);
                X xD2 = ((p036bc.g) interfaceC6988n2.y(e10)).f35713q.d(interfaceC6988n2);
                W8.e.f24820a.getClass();
                boolean z11 = W8.e.a(interfaceC6988n2).compareTo(a.CLASS_5) >= 0;
                interfaceC6988n2.P(343757927);
                int i10 = ExtensionsKt.n(interfaceC6988n2) ? 2 : 1;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-2003879271);
                boolean zO = interfaceC6988n2.O(xD) | interfaceC6988n2.O(xD2) | interfaceC6988n2.c(z11) | interfaceC6988n2.d(fD) | interfaceC6988n2.e(i10);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == c0912a) {
                    B5.c cVar = new B5.c(xD, xD2, i10, i10, z11, fD);
                    interfaceC6988n2.t(cVar);
                    objA = cVar;
                }
                b5A = (B5.c) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1598949780);
                b5A = B5.b.a(interfaceC6988n2, 6);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            i iVarE = C2062f1.e(ExtensionsKt.b(i.a.f14365a, "com.apple.android.music:id/recycler_view", interfaceC6988n2), 1.0f);
            interfaceC6988n2.P(252163292);
            final List<Pair<String, p<InterfaceC6988n, Integer, Unit>>> list = this.f85061c;
            boolean zO2 = interfaceC6988n2.O(list) | interfaceC6988n2.C(this.f85062d) | interfaceC6988n2.O(this.f85063e) | interfaceC6988n2.O(this.f85064f) | interfaceC6988n2.O(this.f85065g) | interfaceC6988n2.O(b5A) | interfaceC6988n2.c(this.f85066h);
            final D7.q qVar = this.f85067j;
            boolean zO3 = zO2 | interfaceC6988n2.O(qVar);
            final r rVar = this.f85068k;
            boolean zO4 = zO3 | interfaceC6988n2.O(rVar) | interfaceC6988n2.O(this.l) | interfaceC6988n2.O(this.f85069x) | interfaceC6988n2.O(this.f85070y) | interfaceC6988n2.O(this.f85056H) | interfaceC6988n2.O(this.f85057L) | interfaceC6988n2.O(this.f85058M);
            Object objA2 = interfaceC6988n2.A();
            if (zO4 || objA2 == c0912a) {
                final l<H, Unit> lVar = this.l;
                final p<n, d, Unit> pVar = this.f85069x;
                final e<D7.p> eVar = this.f85062d;
                final p<InterfaceC6988n, Integer, Unit> pVar2 = this.f85056H;
                final h hVar = this.f85057L;
                final l<E, Unit> lVar2 = this.f85058M;
                final s sVar = this.f85064f;
                final C2332z5 c2332z5 = this.f85065g;
                final boolean z12 = this.f85066h;
                final p<n, g, Unit> pVar3 = this.f85070y;
                final InterfaceC7000t0 interfaceC7000t0 = this.f85063e;
                final B5 b10 = b5A;
                l lVar3 = new l() { // from class: y7.p
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        E LazyColumn = (E) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        for (Pair pair : list) {
                            E.f(LazyColumn, (String) pair.component1(), new h(-529854200, new C6585w(1, (p) pair.component2()), true), 2);
                        }
                        e eVar2 = eVar;
                        LazyColumn.b(((B) eVar2.f22067d.getValue()).d(), new b(new C1769p0(8), eVar2), new U4.a(new C1570y0(8), eVar2), new h(-181162442, new C6920q(eVar2, sVar, c2332z5, b10, z12, qVar, rVar, lVar, pVar, pVar3, interfaceC7000t0), true));
                        p pVar4 = pVar2;
                        if (pVar4 != null) {
                            E.f(LazyColumn, "footer", new h(1497525092, new r(pVar4), true), 2);
                        }
                        h hVar2 = hVar;
                        if (hVar2 != null) {
                            E.f(LazyColumn, "show_complete_album", new h(-1698071603, new s(hVar2), true), 2);
                        }
                        lVar2.invoke(LazyColumn);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(lVar3);
                objA2 = lVar3;
            }
            interfaceC6988n2.J();
            C2403c.a(iVarE, this.f85059a, this.f85060b, null, null, null, false, null, (l) objA2, interfaceC6988n2, 0, 504);
        }
        return Unit.f62964a;
    }
}
