package p446w0;

import F9.f;
import N5.e0;
import Nj.G;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2076l;
import X.C2679f;
import X.C2680g;
import kotlin.Unit;
import p035bb.b;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p312p1.G0;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.H;
import p447w1.L;
import p447w1.v;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L2 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6461n4 f78348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f78349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G f78350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f78352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f78353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f78354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f78355h;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78356a;

        static {
            int[] iArr = new int[EnumC6468o4.values().length];
            try {
                iArr[EnumC6468o4.Expanded.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6468o4.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f78356a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public L2(C6461n4 c6461n4, p308oi.a<Unit> aVar, G g10, boolean z10, String str, String str2, String str3, p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        this.f78348a = c6461n4;
        this.f78349b = aVar;
        this.f78350c = g10;
        this.f78351d = z10;
        this.f78352e = str;
        this.f78353f = str2;
        this.f78354g = str3;
        this.f78355h = pVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            i.a aVar = i.a.f14365a;
            final C6461n4 c6461n4 = this.f78348a;
            boolean zO = interfaceC6988n2.O(c6461n4);
            p308oi.a<Unit> aVar2 = this.f78349b;
            boolean zO2 = zO | interfaceC6988n2.O(aVar2);
            G g10 = this.f78350c;
            boolean zC = zO2 | interfaceC6988n2.C(g10);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new e0(c6461n4, aVar2, g10, 1);
                interfaceC6988n2.t(objA);
            }
            final p308oi.a aVar3 = (p308oi.a) objA;
            i iVarA = h.a(aVar, G0.f67799a, new q() { // from class: K.Q
                @Override // p308oi.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Q.k kVar;
                    InterfaceC6988n interfaceC6988n3 = (InterfaceC6988n) obj2;
                    ((Integer) obj3).getClass();
                    interfaceC6988n3.P(-756081143);
                    B0 b10 = (B0) interfaceC6988n3.y(E0.f9438a);
                    if (b10 instanceof I0) {
                        interfaceC6988n3.P(-1604682242);
                        interfaceC6988n3.J();
                        kVar = null;
                    } else {
                        interfaceC6988n3.P(-1604549624);
                        Object objA2 = interfaceC6988n3.A();
                        if (objA2 == InterfaceC6988n.a.f86081a) {
                            objA2 = H4.b.b(interfaceC6988n3);
                        }
                        kVar = (Q.k) objA2;
                        interfaceC6988n3.J();
                    }
                    O0.i iVarA2 = U.a(O0.i.a.f14365a, kVar, b10, true, null, aVar3);
                    interfaceC6988n3.J();
                    return iVarA2;
                }
            });
            boolean zC2 = interfaceC6988n2.c(this.f78351d) | interfaceC6988n2.O(c6461n4) | interfaceC6988n2.O(this.f78352e) | interfaceC6988n2.O(aVar2) | interfaceC6988n2.O(this.f78353f) | interfaceC6988n2.C(g10) | interfaceC6988n2.O(this.f78354g);
            Object objA2 = interfaceC6988n2.A();
            if (zC2 || objA2 == c0912a) {
                final String str = this.f78353f;
                final String str2 = this.f78354g;
                final boolean z10 = this.f78351d;
                final String str3 = this.f78352e;
                final p308oi.a<Unit> aVar4 = this.f78349b;
                final G g11 = this.f78350c;
                l lVar = new l() { // from class: w0.G2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        L l = (L) obj;
                        if (z10) {
                            b bVar = new b(aVar4, 7);
                            p445vi.l<Object>[] lVarArr = H.f80111a;
                            l.d(C6561p.f80173v, new C6546a(str3, bVar));
                            C6461n4 c6461n5 = c6461n4;
                            EnumC6468o4 enumC6468o4 = (EnumC6468o4) c6461n5.f79432d.f82715g.getValue();
                            EnumC6468o4 enumC6468o5 = EnumC6468o4.PartiallyExpanded;
                            G g12 = g11;
                            if (enumC6468o4 == enumC6468o5) {
                                l.d(C6561p.f80171t, new C6546a(str, new C2679f(c6461n5, g12, c6461n5, 2)));
                            } else if (c6461n5.f79432d.e().f(enumC6468o5)) {
                                l.d(C6561p.f80172u, new C6546a(str2, new C2680g(c6461n5, 4, g12)));
                            }
                        }
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(lVar);
                objA2 = lVar;
            }
            i iVarB = v.b(iVarA, true, (l) objA2);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarB, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar5);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            this.f78355h.invoke(interfaceC6988n2, 0);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
