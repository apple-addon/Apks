package p331q0;

import Aa.f;
import F7.z;
import F9.b;
import H0.h;
import I.C1231c;
import I.C1235e;
import I.C1253n;
import I.D;
import I.R0;
import Nj.K;
import O0.c;
import O0.i;
import Q1.a;
import S.C2076l;
import V0.L;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.C0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.R1;
import p042bi.v;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p312p1.InterfaceC5658g;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.H;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68975a;

        static {
            int[] iArr = new int[F0.values().length];
            try {
                iArr[F0.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[F0.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[F0.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f68975a = iArr;
        }
    }

    public static final void a(final E0 e10, i iVar, InterfaceC6988n interfaceC6988n, int i10) {
        boolean z10;
        h hVar = C5788v.f69301a;
        C6994q c6994qI = interfaceC6988n.i(1354335728);
        int i11 = (i10 & 6) == 0 ? ((i10 & 8) == 0 ? c6994qI.O(e10) : c6994qI.C(e10) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new U();
                c6994qI.t(objA);
            }
            final U u9 = (U) objA;
            c6994qI.y(AndroidCompositionLocals_androidKt.f29971a);
            final String string = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getString(R.string.mc2_snackbar_pane_title);
            boolean zC = l.c(e10, u9.f69025a);
            ArrayList arrayList = u9.f69026b;
            if (zC) {
                z10 = false;
                c6994qI.P(83728146);
            } else {
                c6994qI.P(93279711);
                u9.f69025a = e10;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    arrayList2.add(((T) arrayList.get(i12)).f69023a);
                }
                final ArrayList arrayListO0 = v.O0(arrayList2);
                if (!arrayListO0.contains(e10)) {
                    arrayListO0.add(e10);
                }
                arrayList.clear();
                ArrayList arrayListA = Q1.a.a(arrayListO0);
                int size2 = arrayListA.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    final E0 e11 = (E0) arrayListA.get(i13);
                    arrayList.add(new T(e11, H0.i.c(-1032415134, true, new q() { // from class: q0.H0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            p pVar = (p) obj;
                            InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= interfaceC6988n2.C(pVar) ? 4 : 2;
                            }
                            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 19) != 18)) {
                                E0 e12 = e10;
                                final E0 e13 = e11;
                                final boolean zC2 = l.c(e13, e12);
                                int i14 = zC2 ? 150 : 75;
                                int i15 = (!zC2 || a.a(arrayListO0).size() == 1) ? 0 : 75;
                                R0 r10 = new R0(i14, i15, D.f6597d);
                                boolean zC3 = interfaceC6988n2.C(e13);
                                U u10 = u9;
                                boolean zC4 = zC3 | interfaceC6988n2.C(u10);
                                Object objA2 = interfaceC6988n2.A();
                                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                                if (zC4 || objA2 == c0912a) {
                                    objA2 = new z(e13, 5, u10);
                                    interfaceC6988n2.t(objA2);
                                }
                                p308oi.a aVar = (p308oi.a) objA2;
                                Object objA3 = interfaceC6988n2.A();
                                if (objA3 == c0912a) {
                                    objA3 = C1235e.a(!zC2 ? 1.0f : 0.0f);
                                    interfaceC6988n2.t(objA3);
                                }
                                C1231c c1231c = (C1231c) objA3;
                                Boolean boolValueOf = Boolean.valueOf(zC2);
                                boolean zC5 = interfaceC6988n2.C(c1231c) | interfaceC6988n2.c(zC2) | interfaceC6988n2.C(r10) | interfaceC6988n2.O(aVar);
                                Object objA4 = interfaceC6988n2.A();
                                if (zC5 || objA4 == c0912a) {
                                    L0 l10 = new L0(c1231c, zC2, r10, aVar, null);
                                    interfaceC6988n2.t(l10);
                                    objA4 = l10;
                                }
                                V.g(boolValueOf, (p) objA4, interfaceC6988n2);
                                C1253n<T, V> c1253n = c1231c.f6717c;
                                R0 r11 = new R0(i14, i15, D.f6594a);
                                Object objA5 = interfaceC6988n2.A();
                                if (objA5 == c0912a) {
                                    objA5 = C1235e.a(zC2 ? 0.8f : 1.0f);
                                    interfaceC6988n2.t(objA5);
                                }
                                C1231c c1231c2 = (C1231c) objA5;
                                Boolean boolValueOf2 = Boolean.valueOf(zC2);
                                boolean zC6 = interfaceC6988n2.C(c1231c2) | interfaceC6988n2.c(zC2) | interfaceC6988n2.C(r11);
                                Object objA6 = interfaceC6988n2.A();
                                if (zC6 || objA6 == c0912a) {
                                    objA6 = new M0(c1231c2, zC2, r11, null);
                                    interfaceC6988n2.t(objA6);
                                }
                                V.g(boolValueOf2, (p) objA6, interfaceC6988n2);
                                C1253n<T, V> c1253n2 = c1231c2.f6717c;
                                i iVarB = L.b(i.a.f14365a, ((Number) c1253n2.f6803b.getValue()).floatValue(), ((Number) c1253n2.f6803b.getValue()).floatValue(), ((Number) c1253n.f6803b.getValue()).floatValue(), 0.0f, null, 131064);
                                boolean zC7 = interfaceC6988n2.c(zC2);
                                final String str = string;
                                boolean zO = zC7 | interfaceC6988n2.O(str) | interfaceC6988n2.C(e13);
                                Object objA7 = interfaceC6988n2.A();
                                if (zO || objA7 == c0912a) {
                                    objA7 = new p308oi.l() { // from class: q0.I0
                                        @Override // p308oi.l
                                        public final Object invoke(Object obj4) {
                                            p447w1.L l = (p447w1.L) obj4;
                                            if (zC2) {
                                                H.k(l, 0);
                                            }
                                            H.l(str, l);
                                            l.d(C6561p.f80173v, new C6546a(null, new f(e13, 15)));
                                            return Unit.f62964a;
                                        }
                                    };
                                    interfaceC6988n2.t(objA7);
                                }
                                i iVarB2 = p447w1.v.b(iVarB, false, (p308oi.l) objA7);
                                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
                                int iK = interfaceC6988n2.K();
                                J0 j0Q = interfaceC6988n2.q();
                                i iVarC = O0.h.c(iVarB2, interfaceC6988n2);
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
                                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                                if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                                    F9.f.d(iK, interfaceC6988n2, iK, bVar);
                                }
                                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                                pVar.invoke(interfaceC6988n2, Integer.valueOf(iIntValue & 14));
                                interfaceC6988n2.u();
                            } else {
                                interfaceC6988n2.I();
                            }
                            return Unit.f62964a;
                        }
                    }, c6994qI)));
                }
                z10 = false;
            }
            c6994qI.Y(z10);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, z10);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            S0 s0W = c6994qI.w();
            if (s0W == null) {
                throw new IllegalStateException("no recompose scope found");
            }
            c6994qI.o(s0W);
            u9.f69027c = s0W;
            c6994qI.P(-1757732554);
            int size3 = arrayList.size();
            for (int i14 = 0; i14 < size3; i14++) {
                T t9 = (T) arrayList.get(i14);
                E0 e12 = t9.f69023a;
                c6994qI.F(-1515535286, e12);
                t9.f69024b.invoke(H0.i.c(2017516783, true, new R1(e12, 3), c6994qI), c6994qI, 6);
                c6994qI.Y(false);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0(i10, 1, e10, iVar);
        }
    }

    public static final void b(final N0 n10, final i.a aVar, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(1351125615);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(n10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | BR.textColorOverride;
        if (c6994qI.s(i12 & 1, (i12 & BR.forceLyricsButtonEnabled) != 146)) {
            aVar = i.a.f14365a;
            hVar = C5788v.f69301a;
            E0 e10 = (E0) n10.f68989a.getValue();
            InterfaceC5658g interfaceC5658g = (InterfaceC5658g) c6994qI.y(C5675o0.f67959a);
            boolean zC = c6994qI.C(e10) | c6994qI.C(interfaceC5658g);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new J0(e10, interfaceC5658g, null);
                c6994qI.t(objA);
            }
            V.g(e10, (p) objA, c6994qI);
            a((E0) n10.f68989a.getValue(), aVar, c6994qI, i12 & 1008);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: q0.G0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    i.a aVar2 = aVar;
                    h hVar2 = hVar;
                    K0.b(n10, aVar2, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
