package p242la;

import F9.k;
import Gj.A;
import I.C1239g;
import I.C1251m;
import I.D;
import Nj.K;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import O1.f;
import Rb.I;
import S.C2062f1;
import S.C2076l;
import S.InterfaceC2095v;
import Sb.J4;
import Sb.R2;
import Sb.V2;
import V0.N;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p221k8.C5187f1;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.q;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S0 implements q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f63730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5382v0 f63731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f63732c;

    public S0(j2 j2Var, float f10, C5382v0 c5382v0, long j10) {
        this.f63730a = f10;
        this.f63731b = c5382v0;
        this.f63732c = j10;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x025e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0267  */
    /* JADX WARN: Code duplicated, block: B:64:0x026f  */
    /* JADX WARN: Code duplicated, block: B:67:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:75:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x0322  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n.a.C0912a c0912a;
        InterfaceC5434a0 interfaceC5434a0D;
        int iHashCode;
        J0 j0Q;
        i iVarC;
        Comparable comparableK;
        f fVar;
        InterfaceC5453k interfaceC5453k;
        boolean zO;
        Object objA;
        InterfaceC2095v BoxWithConstraints = interfaceC2095v;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            float fD = BoxWithConstraints.d();
            float f10 = 0;
            if (f.a(fD, f10) > 0) {
                float f11 = fD * 0.5f;
                boolean zE = I.e(interfaceC6988n2);
                float f12 = ((Configuration) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29971a)).screenHeightDp;
                float f13 = h2.f64001b;
                float f14 = f12 + f13;
                f fVar2 = (f) o.k(new f(f11 * 3.0f), new f(f14));
                interfaceC6988n2.P(-253287028);
                float fH = this.f63730a;
                if (zE) {
                    fH = C5365p0.h(fH, fVar2.f14397a, interfaceC6988n2);
                }
                float f15 = fH;
                interfaceC6988n2.J();
                float f16 = f11 * f15;
                float f17 = f16 * 3.0f;
                float f18 = f16 + f17;
                C5525w c5525wM = Gj.f.m(interfaceC6988n2);
                i.a aVar = i.a.f14365a;
                i iVarI = C2062f1.i(C2062f1.e(aVar, 1.0f), f18);
                e eVar = c.a.f14339a;
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
                int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q2 = interfaceC6988n2.q();
                i iVarC2 = h.c(iVarI, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
                H1.c(interfaceC5434a0D2, cVar, interfaceC6988n2);
                InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
                H1.c(j0Q2, eVar2, interfaceC6988n2);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                H1.a(interfaceC6988n2, numValueOf, bVar);
                InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
                H1.b(interfaceC6988n2, c0784a);
                InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC2, dVar, interfaceC6988n2);
                C5382v0 c5382v0 = this.f63731b;
                String str = c5382v0.f64195d;
                if (str == null || A.Q(str)) {
                    str = null;
                }
                interfaceC6988n2.P(-715404682);
                boolean zO2 = interfaceC6988n2.O(str);
                Object objA2 = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
                if (zO2 || objA2 == c0912a2) {
                    objA2 = C4.f.h(Boolean.FALSE);
                    interfaceC6988n2.t(objA2);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
                interfaceC6988n2.J();
                Y0.e eVarA = N.a(interfaceC6988n2);
                Y0.e eVarA2 = N.a(interfaceC6988n2);
                D1 d1B = C1239g.b(((Boolean) interfaceC7000t0.getValue()).booleanValue() ? 0.0f : 1.0f, C1251m.f(BR.sidePadding, 0, D.f6594a, 2), "ArtistHeaderTabletPosterAlpha", interfaceC6988n2, 3072, 20);
                R2 r2B = V2.b(c5382v0.f64193b, fD, f11, 2.0f, c5382v0.f64194c, interfaceC6988n2);
                D1 d1C = V2.c(r2B, "ArtistHeaderTabletStillReveal", interfaceC6988n2);
                interfaceC6988n2.P(-715280686);
                boolean zO3 = interfaceC6988n2.O(d1B) | interfaceC6988n2.O(d1C);
                Object objA3 = interfaceC6988n2.A();
                if (zO3 || objA3 == c0912a2) {
                    objA3 = new p024b0.D(d1B, 2, d1C);
                    interfaceC6988n2.t(objA3);
                }
                a aVar3 = (a) objA3;
                interfaceC6988n2.J();
                interfaceC6988n2.P(-715272317);
                boolean zO4 = interfaceC6988n2.O(str);
                Object objA4 = interfaceC6988n2.A();
                if (zO4 || objA4 == c0912a2) {
                    objA4 = new J4(interfaceC7000t0, 4);
                    interfaceC6988n2.t(objA4);
                }
                p308oi.l lVar = (p308oi.l) objA4;
                interfaceC6988n2.J();
                long j10 = this.f63732c;
                String str2 = str;
                D1 d1J = C5365p0.j(f12, j10, f16, false, !zE, f11, interfaceC6988n2, BR.showDescription, 16);
                i totalHeight = C2062f1.e(aVar, 1.0f);
                l.g(totalHeight, "$this$totalHeight");
                i iVarF = C2062f1.f(totalHeight, f18);
                interfaceC6988n2.P(-715233534);
                boolean zO5 = interfaceC6988n2.O(d1J);
                Object objA5 = interfaceC6988n2.A();
                if (zO5) {
                    c0912a = c0912a2;
                } else {
                    c0912a = c0912a2;
                    if (objA5 == c0912a) {
                    }
                    interfaceC6988n2.J();
                    i iVarC3 = S0.l.c(iVarF, (p308oi.l) objA5);
                    interfaceC5434a0D = C2076l.d(eVar, false);
                    iHashCode = Long.hashCode(interfaceC6988n2.m());
                    j0Q = interfaceC6988n2.q();
                    iVarC = h.c(iVarC3, interfaceC6988n2);
                    if (interfaceC6988n2.k() != null) {
                        K.g();
                        throw null;
                    }
                    interfaceC6988n2.G();
                    if (interfaceC6988n2.g()) {
                        interfaceC6988n2.H(aVar2);
                    } else {
                        interfaceC6988n2.r();
                    }
                    H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
                    H1.c(j0Q, eVar2, interfaceC6988n2);
                    k.e(iHashCode, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
                    H1.c(iVarC, dVar, interfaceC6988n2);
                    comparableK = o.k(new f(f17), o.k(new f((d1J.f63514b + f13) - f16), new f(f14)));
                    fVar = new f(f10);
                    if (comparableK.compareTo(fVar) < 0) {
                        comparableK = fVar;
                    }
                    f fVar3 = (f) comparableK;
                    if (f15 > 1.0f) {
                        interfaceC5453k = InterfaceC5453k.a.f64979a;
                    } else {
                        interfaceC5453k = InterfaceC5453k.a.f64982d;
                    }
                    interfaceC6988n2.P(1180934235);
                    zO = interfaceC6988n2.O(interfaceC7000t0);
                    objA = interfaceC6988n2.A();
                    if (zO || objA == c0912a) {
                        objA = new C5187f1(interfaceC7000t0, 1);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    Y0.i iVar = Y0.e.f26541y;
                    T0.i(c5382v0, str2, f16, f17, fVar3.f14397a, c5525wM, r2B, aVar3, lVar, f11, eVarA, eVarA2, (a) objA, zE, interfaceC5453k, f15, interfaceC6988n2, 0);
                    T0.f(c5525wM, C5365p0.i(f11, f16), fD, d1J.f63514b, j10, interfaceC6988n2, 0);
                    interfaceC6988n2.u();
                    interfaceC6988n2.u();
                }
                objA5 = new G7.f(d1J, 4);
                interfaceC6988n2.t(objA5);
                interfaceC6988n2.J();
                i iVarC4 = S0.l.c(iVarF, (p308oi.l) objA5);
                interfaceC5434a0D = C2076l.d(eVar, false);
                iHashCode = Long.hashCode(interfaceC6988n2.m());
                j0Q = interfaceC6988n2.q();
                iVarC = h.c(iVarC4, interfaceC6988n2);
                if (interfaceC6988n2.k() != null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
                H1.c(j0Q, eVar2, interfaceC6988n2);
                k.e(iHashCode, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
                H1.c(iVarC, dVar, interfaceC6988n2);
                comparableK = o.k(new f(f17), o.k(new f((d1J.f63514b + f13) - f16), new f(f14)));
                fVar = new f(f10);
                if (comparableK.compareTo(fVar) < 0) {
                    comparableK = fVar;
                }
                f fVar4 = (f) comparableK;
                if (f15 > 1.0f) {
                    interfaceC5453k = InterfaceC5453k.a.f64979a;
                } else {
                    interfaceC5453k = InterfaceC5453k.a.f64982d;
                }
                interfaceC6988n2.P(1180934235);
                zO = interfaceC6988n2.O(interfaceC7000t0);
                objA = interfaceC6988n2.A();
                if (zO) {
                    objA = new C5187f1(interfaceC7000t0, 1);
                    interfaceC6988n2.t(objA);
                } else {
                    objA = new C5187f1(interfaceC7000t0, 1);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                Y0.i iVar2 = Y0.e.f26541y;
                T0.i(c5382v0, str2, f16, f17, fVar4.f14397a, c5525wM, r2B, aVar3, lVar, f11, eVarA, eVarA2, (a) objA, zE, interfaceC5453k, f15, interfaceC6988n2, 0);
                T0.f(c5525wM, C5365p0.i(f11, f16), fD, d1J.f63514b, j10, interfaceC6988n2, 0);
                interfaceC6988n2.u();
                interfaceC6988n2.u();
            }
        }
        return Unit.f62964a;
    }
}
