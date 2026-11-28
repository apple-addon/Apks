package com.apple.android.music.ui.modal;

import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import com.apple.android.music.library3.C3690i;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f50788a = 320;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f50789a;

        public a(String str) {
            this.f50789a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p014ac.g.a(null, this.f50789a, null, 0L, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f50790a;

        public b(String str) {
            this.f50790a = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p014ac.e.a(null, this.f50790a, null, 0L, 0, interfaceC6988n2, 0, 29);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ V f50791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ H0.h f50792b;

        public c(V v9, H0.h hVar) {
            this.f50791a = v9;
            this.f50792b = hVar;
        }

        @Override // p308oi.q
        public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            S.A AppleAlertDialog = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(AppleAlertDialog, "$this$AppleAlertDialog");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                V v9 = this.f50791a;
                V.a aVar = V.a.VERTICAL;
                H0.h hVar = this.f50792b;
                O0.i.a aVar2 = O0.i.a.f14365a;
                if (v9.f50798e == aVar) {
                    interfaceC6988n2.P(-1825574270);
                    O0.i iVarC = K.i1.c(C2062f1.h(aVar2, 0.0f, U.f50788a, 1), K.i1.b(interfaceC6988n2), true, true);
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14352o, interfaceC6988n2, 48);
                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                    p506z0.J0 j0Q = interfaceC6988n2.q();
                    O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n2.k() == null) {
                        Nj.K.g();
                        throw null;
                    }
                    interfaceC6988n2.G();
                    if (interfaceC6988n2.g()) {
                        interfaceC6988n2.H(aVar3);
                    } else {
                        interfaceC6988n2.r();
                    }
                    H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                    H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                    hVar.invoke(interfaceC6988n2, 6);
                    interfaceC6988n2.u();
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(-1824991501);
                    O0.i iVarE = C2062f1.e(aVar2, 1.0f);
                    C2047a1 c2047a1A = S.Y0.a(C2057e.f18732b, O0.c.a.f14348j, interfaceC6988n2, 6);
                    int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
                    p506z0.J0 j0Q2 = interfaceC6988n2.q();
                    O0.i iVarC3 = O0.h.c(iVarE, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar4 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n2.k() == null) {
                        Nj.K.g();
                        throw null;
                    }
                    interfaceC6988n2.G();
                    if (interfaceC6988n2.g()) {
                        interfaceC6988n2.H(aVar4);
                    } else {
                        interfaceC6988n2.r();
                    }
                    H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                    H1.c(j0Q2, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                    H1.a(interfaceC6988n2, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                    H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC3, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                    hVar.invoke(interfaceC6988n2, 6);
                    interfaceC6988n2.u();
                    interfaceC6988n2.J();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ V f50793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f50794b;

        public d(V v9, p308oi.a<Unit> aVar) {
            this.f50793a = v9;
            this.f50794b = aVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            long j10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                for (V.b bVar : this.f50793a.f50797d) {
                    String str = bVar.f50800a;
                    if (bVar.f50801b) {
                        interfaceC6988n2.P(604561352);
                        j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35651h;
                        interfaceC6988n2.J();
                    } else {
                        interfaceC6988n2.P(604643657);
                        j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35623J;
                        interfaceC6988n2.J();
                    }
                    long j11 = j10;
                    interfaceC6988n2.P(-1088870685);
                    p308oi.a<Unit> aVar = this.f50794b;
                    boolean zO = interfaceC6988n2.O(aVar) | interfaceC6988n2.O(bVar);
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        objA = new com.apple.android.music.profiles.J(aVar, 1, bVar);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    p014ac.b.a(str, (p308oi.a) objA, null, j11, null, interfaceC6988n2, 0, 20);
                }
            }
            return Unit.f62964a;
        }
    }

    public static final void a(V v9, p308oi.a<Unit> onDismiss, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(1268991569);
        int i11 = (c6994qI.O(v9) ? 4 : 2) | i10 | (c6994qI.C(onDismiss) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(1864453701);
            boolean z10 = ((i11 & 14) == 4) | ((i11 & 112) == 32);
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new Rb.r(onDismiss, 1, v9);
                c6994qI.t(objA);
            }
            p308oi.a aVar = (p308oi.a) objA;
            c6994qI.Y(false);
            H0.h hVarC = H0.i.c(-1921595544, true, new d(v9, aVar), c6994qI);
            S1.H h3 = new S1.H(5, false, v9.f50799f);
            c6994qI.P(1864477634);
            String str = v9.f50838a;
            H0.h hVarC2 = str == null ? null : H0.i.c(-872737758, true, new a(str), c6994qI);
            c6994qI.Y(false);
            c6994qI.P(1864480325);
            String str2 = v9.f50839b;
            H0.h hVarC3 = str2 != null ? H0.i.c(813162177, true, new b(str2), c6994qI) : null;
            c6994qI.Y(false);
            C4116p.b(aVar, null, h3, hVarC2, hVarC3, H0.i.c(-355987099, true, new c(v9, hVarC), c6994qI), c6994qI, 196608, 2);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C3690i(v9, onDismiss, i10, 1);
        }
    }
}
