package p446w0;

import B3.h;
import Ba.Y;
import C4.f;
import Ck.V;
import F9.b;
import H.W0;
import I.B0;
import I.e1;
import J3.C1334e;
import K.C1565w;
import K.M;
import O0.c;
import O0.i;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.T0;
import S.Y0;
import Sa.C2142p;
import V0.C2558y;
import V0.a0;
import V0.f0;
import V0.i0;
import Va.m;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3316r1;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import p025b1.d;
import p025b1.e;
import p025b1.g;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p447w1.v;
import p466x0.C6725b0;
import p466x0.P;
import p486y0.A;
import p486y0.C6894n;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78631a = 48;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f78632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final T0 f78633c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f78634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l<C6534y1, Unit> f78635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ i f78636c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i10, l<? super C6534y1, Unit> lVar, i iVar) {
            this.f78634a = i10;
            this.f78635b = lVar;
            this.f78636c = iVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                int i10 = this.f78634a;
                l<C6534y1, Unit> lVar = this.f78635b;
                if (i10 == 0) {
                    interfaceC6988n2.P(-101264927);
                    d dVarB = C6725b0.f82587b;
                    if (dVarB == null) {
                        d.a aVar = new d.a("Filled.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                        int i11 = p025b1.l.f34960a;
                        i0 i0Var = new i0(C2558y.f23304b);
                        e eVar = new e();
                        eVar.f(3.0f, 17.25f);
                        ArrayList<g> arrayList = eVar.f34852a;
                        arrayList.add(new g.s(21.0f));
                        eVar.c(3.75f);
                        eVar.d(17.81f, 9.94f);
                        eVar.e(-3.75f, -3.75f);
                        eVar.d(3.0f, 17.25f);
                        eVar.a();
                        eVar.f(20.71f, 7.04f);
                        eVar.b(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                        eVar.e(-2.34f, -2.34f);
                        eVar.b(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                        eVar.e(-1.83f, 1.83f);
                        eVar.e(3.75f, 3.75f);
                        eVar.e(1.83f, -1.83f);
                        eVar.a();
                        d.a.a(aVar, arrayList, i0Var);
                        dVarB = aVar.b();
                        C6725b0.f82587b = dVarB;
                    }
                    String strL = h.l(interfaceC6988n2, R.string.m3c_date_picker_switch_to_input_mode);
                    boolean zO = interfaceC6988n2.O(lVar);
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == c0912a) {
                        objA = new C2142p(lVar, 11);
                        interfaceC6988n2.t(objA);
                    }
                    U0.e((p308oi.a) objA, dVarB, strL, this.f78636c, false, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(-100967048);
                    d dVarB2 = C6725b0.f82588c;
                    if (dVarB2 == null) {
                        d.a aVar2 = new d.a("Filled.DateRange", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                        int i12 = p025b1.l.f34960a;
                        i0 i0Var2 = new i0(C2558y.f23304b);
                        e eVar2 = new e();
                        eVar2.f(9.0f, 11.0f);
                        eVar2.d(7.0f, 11.0f);
                        eVar2.i(2.0f);
                        eVar2.c(2.0f);
                        eVar2.i(-2.0f);
                        eVar2.a();
                        eVar2.f(13.0f, 11.0f);
                        eVar2.c(-2.0f);
                        eVar2.i(2.0f);
                        eVar2.c(2.0f);
                        eVar2.i(-2.0f);
                        eVar2.a();
                        eVar2.f(17.0f, 11.0f);
                        eVar2.c(-2.0f);
                        eVar2.i(2.0f);
                        eVar2.c(2.0f);
                        eVar2.i(-2.0f);
                        eVar2.a();
                        eVar2.f(19.0f, 4.0f);
                        eVar2.c(-1.0f);
                        eVar2.d(18.0f, 2.0f);
                        eVar2.c(-2.0f);
                        eVar2.i(2.0f);
                        eVar2.d(8.0f, 4.0f);
                        eVar2.d(8.0f, 2.0f);
                        eVar2.d(6.0f, 2.0f);
                        eVar2.i(2.0f);
                        eVar2.d(5.0f, 4.0f);
                        eVar2.b(-1.11f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        eVar2.d(3.0f, 20.0f);
                        eVar2.b(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                        eVar2.c(14.0f);
                        eVar2.b(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        eVar2.d(21.0f, 6.0f);
                        eVar2.b(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        eVar2.a();
                        eVar2.f(19.0f, 20.0f);
                        eVar2.d(5.0f, 20.0f);
                        eVar2.d(5.0f, 9.0f);
                        eVar2.c(14.0f);
                        eVar2.i(11.0f);
                        eVar2.a();
                        d.a.a(aVar2, eVar2.f34852a, i0Var2);
                        dVarB2 = aVar2.b();
                        C6725b0.f82588c = dVarB2;
                    }
                    String strL2 = h.l(interfaceC6988n2, R.string.m3c_date_picker_switch_to_calendar_mode);
                    boolean zO2 = interfaceC6988n2.O(lVar);
                    Object objA2 = interfaceC6988n2.A();
                    if (zO2 || objA2 == c0912a) {
                        objA2 = new V(lVar, 9);
                        interfaceC6988n2.t(objA2);
                    }
                    U0.e((p308oi.a) objA2, dVarB2, strL2, this.f78636c, false, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                }
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    static {
        float f10 = 12;
        f78632b = f10;
        f78633c = O0.b(0.0f, 0.0f, f10, f10, 3);
        float f11 = 24;
        O0.b(f11, 16, f10, 0.0f, 8);
        O0.b(f11, 0.0f, f10, f10, 2);
    }

    public static final void a(i iVar, H0.h hVar, H0.h hVar2, H0.h hVar3, F0 f10, X x10, float f11, H0.h hVar4, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        H0.h hVar5;
        H0.h hVar6;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(1539132883);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            hVar5 = hVar2;
            i11 |= c6994qI.C(hVar5) ? 256 : 128;
        } else {
            hVar5 = hVar2;
        }
        if ((i10 & 3072) == 0) {
            hVar6 = hVar3;
            i11 |= c6994qI.C(hVar6) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            hVar6 = hVar3;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(f10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(x10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.d(f11) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.C(hVar4) ? 8388608 : 4194304;
        }
        int i12 = i11;
        if (c6994qI.s(i12 & 1, (i12 & 4793491) != 4793490)) {
            i iVarR = C2062f1.r(iVar, C6894n.f84644b, 0.0f, 0.0f, 14);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new e1(8);
                c6994qI.t(objA);
            }
            i iVarB = C1565w.b(v.b(iVarR, false, (l) objA), f10.f78134a, a0.f23213a);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            b(hVar, f10.f78135b, f10.f78136c, f11, H0.i.c(-1658370654, true, new R0(hVar5, hVar6, hVar, f10, x10), c6994qI), c6994qI, (i12 & 112) | 196614 | (57344 & (i12 >> 6)));
            c6994q = c6994qI;
            B0.g(14 & (i12 >> 21), hVar4, c6994q, true);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new m(iVar, hVar, hVar2, hVar3, f10, x10, f11, hVar4, i10);
        }
    }

    public static final void b(final H0.h hVar, final long j10, final long j11, final float f10, final H0.h hVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z10;
        i.a aVar = i.a.f14365a;
        C6994q c6994qI = interfaceC6988n.i(2020490761);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.f(j11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.d(f10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(hVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (c6994qI.s(i11 & 1, (74899 & i11) != 74898)) {
            i iVarD1 = C2062f1.e(aVar, 1.0f).d1(hVar != null ? C2062f1.b(aVar, 0.0f, f10, 1) : aVar);
            C2103z c2103zA = C2099x.a(C2057e.f18737g, c.a.f14350m, c6994qI, 6);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarD1, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            if (hVar != null) {
                c6994qI.P(396894187);
                z10 = true;
                Qd.b.d(j10, o6.a(C6894n.f84657p, c6994qI), H0.i.c(1344395458, true, new S0(hVar), c6994qI), c6994qI, ((i11 >> 6) & 14) | BR.showDescription);
                c6994qI.Y(false);
            } else {
                z10 = true;
                c6994qI.P(397163267);
                c6994qI.Y(false);
            }
            F.a(C6519w0.f79895a.b(new C2558y(j11)), hVar2, c6994qI, ((i11 >> 12) & 112) | 8);
            c6994qI.Y(z10);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.N0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    H0.h hVar3 = hVar2;
                    U0.b(hVar, j10, j11, f10, hVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final String str, final boolean z10, final p308oi.a aVar, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final String str2, final F0 f10, InterfaceC6988n interfaceC6988n, final int i10) {
        String str3;
        int i11;
        boolean z15;
        i iVar;
        long j10;
        D1 d1J;
        M mB;
        i.a aVar2 = i.a.f14365a;
        C6994q c6994qI = interfaceC6988n.i(-945355136);
        if ((i10 & 6) == 0) {
            str3 = str;
            i11 = (c6994qI.O(str3) ? 4 : 2) | i10;
        } else {
            str3 = str;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(aVar2) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.c(z11) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.c(z12) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.c(z13) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            z15 = z14;
            i11 |= c6994qI.c(z15) ? 8388608 : 4194304;
        } else {
            z15 = z14;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c6994qI.O(str2) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= c6994qI.O(f10) ? 536870912 : 268435456;
        }
        if (c6994qI.s(i11 & 1, (306783379 & i11) != 306783378)) {
            boolean z16 = (234881024 & i11) == 67108864;
            Object objA = c6994qI.A();
            if (z16 || objA == InterfaceC6988n.a.f86081a) {
                objA = new L0(str2, 0);
                c6994qI.t(objA);
            }
            i iVarB = v.b(aVar2, true, (l) objA);
            f0 f0VarB = C6391d4.b(C6894n.f84646d, c6994qI);
            int i12 = i11 >> 6;
            if (z10) {
                iVar = iVarB;
                j10 = z12 ? f10.f78150r : f10.f78151s;
            } else {
                iVar = iVarB;
                j10 = C2558y.f23310h;
            }
            if (z11) {
                c6994qI.P(-1319856736);
                d1J = W0.a(j10, U2.b(A.DefaultEffects, c6994qI), c6994qI);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1319630064);
                d1J = f.j(new C2558y(j10), c6994qI);
                c6994qI.Y(false);
            }
            long j11 = ((C2558y) d1J.getValue()).f23313a;
            if (!z13 || z10) {
                mB = null;
            } else {
                mB = Bd.c.b(f10.f78153u, C6894n.f84653k);
            }
            C6455m5.b(z10, aVar, iVar, z12, f0VarB, j11, 0.0f, mB, null, H0.i.c(1126347158, true, new T0(str3, f10, z13, z10, z15, z12), c6994qI), c6994qI, i12 & 7294, 1472);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.M0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    F0 f11 = f10;
                    U0.c(str, z10, aVar, z11, z12, z13, z14, str2, f11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final i iVar, final int i10, final l<? super C6534y1, Unit> lVar, final F0 f10, InterfaceC6988n interfaceC6988n, final int i11) {
        C6994q c6994qI = interfaceC6988n.i(-1461252485);
        int i12 = (c6994qI.e(i10) ? 32 : 16) | i11 | (c6994qI.C(lVar) ? 256 : 128) | (c6994qI.O(f10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (c6994qI.s(i12 & 1, (i12 & 1171) != 1170)) {
            F.a(C6519w0.f79895a.b(new C2558y(f10.f78136c)), H0.i.c(-1734512197, true, new a(i10, lVar, iVar), c6994qI), c6994qI, 56);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, lVar, f10, i11) { // from class: w0.O0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f78436b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ l f78437c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ F0 f78438d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(7);
                    F0 f11 = this.f78438d;
                    U0.d(this.f78435a, this.f78436b, this.f78437c, f11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(final p308oi.a aVar, final d dVar, final String str, final i iVar, boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        final boolean z11;
        C6994q c6994qI = interfaceC6988n.i(-368059805);
        int i11 = i10 | (c6994qI.C(aVar) ? 4 : 2) | (c6994qI.O(dVar) ? 32 : 16) | (c6994qI.O(str) ? 256 : 128) | (c6994qI.O(iVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | 24576;
        if (c6994qI.s(i11 & 1, (i11 & 9363) != 9362)) {
            c6.b(V5.a(c6994qI), H0.i.c(-456272562, true, new W0(str), c6994qI), c6.c(c6994qI), null, false, H0.i.c(-1124908186, true, new C3316r1(aVar, iVar, dVar, str, 1), c6994qI), c6994qI, 100663344);
            z11 = true;
        } else {
            c6994qI.I();
            z11 = z10;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(dVar, str, iVar, z11, i10) { // from class: w0.P0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ d f78460b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f78461c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ i f78462d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f78463e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    d dVar2 = this.f78460b;
                    i iVar2 = this.f78462d;
                    boolean z12 = this.f78463e;
                    U0.e(this.f78459a, dVar2, this.f78461c, iVar2, z12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0257  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(final P p8, final l<? super Long, Unit> lVar, final long j10, final Long l, final Long l10, final C6370a4 c6370a4, final H0 h3, final Z3 z10, final F0 f10, final Locale locale, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        i iVarC;
        C6994q c6994q2;
        i.a aVar;
        boolean z11;
        boolean z12;
        boolean z13;
        P p10 = p8;
        final l<? super Long, Unit> lVar2 = lVar;
        F0 f11 = f10;
        Locale locale2 = locale;
        C6994q c6994qI = interfaceC6988n.i(-333300603);
        int i11 = i10 | (c6994qI.O(p10) ? 4 : 2) | (c6994qI.C(lVar2) ? 32 : 16) | (c6994qI.f(j10) ? 256 : 128) | (c6994qI.O(l) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(l10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(c6370a4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(h3) ? 1048576 : 524288) | (c6994qI.O(z10) ? 8388608 : 4194304) | (c6994qI.O(f11) ? 67108864 : 33554432) | (c6994qI.C(locale2) ? 536870912 : 268435456);
        if (c6994qI.s(i11 & 1, (i11 & 306783379) != 306783378)) {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            i.a aVar2 = i.a.f14365a;
            if (c6370a4 != null) {
                c6994qI.P(606579709);
                boolean z14 = ((i11 & 234881024) == 67108864) | ((i11 & 458752) == 131072);
                Object objA = c6994qI.A();
                if (z14 || objA == c0912a) {
                    objA = new com.apple.android.music.data.emoji.db.dao.b(c6370a4, 2, f11);
                    c6994qI.t(objA);
                }
                iVarC = S0.l.c(aVar2, (l) objA);
                c6994qI.Y(false);
            } else {
                c6994qI.P(606771165);
                c6994qI.Y(false);
                iVarC = aVar2;
            }
            i iVarD1 = C2062f1.i(aVar2, f78631a * 6).d1(iVarC);
            C2103z c2103zA = C2099x.a(C2057e.f18736f, c.a.f14350m, c6994qI, 6);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC2 = O0.h.c(iVarD1, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-680088486);
            int i12 = 0;
            int i13 = 0;
            while (i13 < 6) {
                i iVarE = C2062f1.e(aVar2, 1.0f);
                C2047a1 c2047a1A = Y0.a(C2057e.f18736f, c.a.f14349k, c6994qI, 54);
                int iK2 = c6994qI.K();
                J0 j0T2 = c6994qI.T();
                i iVarC3 = O0.h.c(iVarE, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                int i14 = i12;
                E.a aVar4 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                int i15 = i13;
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
                InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
                if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK2))) {
                    b.b(iK2, c6994qI, iK2, bVar2);
                }
                H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
                c6994qI.P(1542622325);
                int i16 = i14;
                int i17 = 0;
                while (i17 < 7) {
                    int i18 = p10.f82555d;
                    if (i16 < i18 || i16 >= i18 + p10.f82554c) {
                        c6994q2 = c6994qI;
                        aVar = aVar2;
                        c6994q2.P(576825328);
                        i iVarR = C2062f1.r(aVar, C6894n.f84647e, C6894n.f84645c, 0.0f, 12);
                        E1 e10 = W1.f78710c;
                        E1.M.c(C2062f1.p(iVarR, ((O1.f) c6994q2.y(e10)).f14397a, ((O1.f) c6994q2.y(e10)).f14397a), c6994q2);
                        c6994q2.Y(false);
                    } else {
                        c6994qI.P(577914947);
                        int i19 = i16 - p10.f82555d;
                        final long j11 = (((long) i19) * 86400000) + p10.f82556e;
                        boolean z15 = j11 == j10;
                        boolean z16 = l != null && j11 == l.longValue();
                        boolean z17 = l10 != null && j11 == l10.longValue();
                        if (c6370a4 != null) {
                            c6994qI.P(578361347);
                            boolean zF = ((i11 & 458752) == 131072) | c6994qI.f(j11);
                            Object objA2 = c6994qI.A();
                            if (zF || objA2 == c0912a) {
                                if (j11 < (l != null ? l.longValue() : Long.MAX_VALUE)) {
                                    z13 = false;
                                } else {
                                    if (j11 <= (l10 != null ? l10.longValue() : Long.MIN_VALUE)) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                }
                                objA2 = f.h(Boolean.valueOf(z13));
                                c6994qI.t(objA2);
                            }
                            boolean zBooleanValue = ((Boolean) ((InterfaceC7000t0) objA2).getValue()).booleanValue();
                            c6994qI.Y(false);
                            z11 = zBooleanValue;
                        } else {
                            c6994qI.P(578890300);
                            c6994qI.Y(false);
                            z11 = false;
                        }
                        boolean z18 = c6370a4 != null;
                        StringBuilder sb2 = new StringBuilder();
                        if (z18) {
                            c6994qI.P(974450583);
                            if (z16) {
                                c6994qI.P(1416909399);
                                sb2.append(h.l(c6994qI, R.string.m3c_date_range_picker_start_headline));
                                z12 = false;
                                c6994qI.Y(false);
                            } else if (z17) {
                                c6994qI.P(1416913397);
                                sb2.append(h.l(c6994qI, R.string.m3c_date_range_picker_end_headline));
                                z12 = false;
                                c6994qI.Y(false);
                            } else if (z11) {
                                c6994qI.P(1416917332);
                                sb2.append(h.l(c6994qI, R.string.m3c_date_range_picker_day_in_range));
                                z12 = false;
                                c6994qI.Y(false);
                            } else {
                                c6994qI.P(974832875);
                                z12 = false;
                                c6994qI.Y(false);
                            }
                            c6994qI.Y(z12);
                        } else {
                            c6994qI.P(974838827);
                            c6994qI.Y(false);
                        }
                        if (z15) {
                            c6994qI.P(1416920485);
                            if (sb2.length() > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(h.l(c6994qI, R.string.m3c_date_picker_today_description));
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(975029291);
                            c6994qI.Y(false);
                        }
                        String string = sb2.length() == 0 ? null : sb2.toString();
                        String strB = h3.b(Long.valueOf(j11), locale2, true);
                        if (strB == null) {
                            strB = "";
                        }
                        String strA = M.a(i19 + 1, locale2);
                        boolean z19 = z16 || z17;
                        boolean zF2 = ((i11 & 112) == 32) | c6994qI.f(j11);
                        Object objA3 = c6994qI.A();
                        if (zF2 || objA3 == c0912a) {
                            objA3 = new p308oi.a() { // from class: w0.J0
                                @Override // p308oi.a
                                public final Object invoke() {
                                    lVar2.invoke(Long.valueOf(j11));
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA3);
                        }
                        p308oi.a aVar5 = (p308oi.a) objA3;
                        boolean zF3 = c6994qI.f(j11) | ((i11 & 29360128) == 8388608);
                        Object objA4 = c6994qI.A();
                        if (zF3 || objA4 == c0912a) {
                            z10.getClass();
                            objA4 = Boolean.valueOf(z10.a(j11));
                            c6994qI.t(objA4);
                        }
                        boolean zBooleanValue2 = ((Boolean) objA4).booleanValue();
                        if (string != null) {
                            strB = C1334e.a(string, ", ", strB);
                        }
                        C6994q c6994q3 = c6994qI;
                        aVar = aVar2;
                        c(strA, z19, aVar5, z16, zBooleanValue2, z15, z11, strB, f11, c6994q3, ((i11 << 3) & 1879048192) | 48);
                        c6994q2 = c6994q3;
                        c6994q2.Y(false);
                    }
                    locale2 = locale;
                    c0912a = c0912a;
                    aVar2 = aVar;
                    c6994qI = c6994q2;
                    i16++;
                    i17++;
                    p10 = p8;
                    lVar2 = lVar;
                    f11 = f10;
                }
                C6994q c6994q4 = c6994qI;
                c6994q4.Y(false);
                c6994q4.Y(true);
                locale2 = locale;
                c0912a = c0912a;
                aVar2 = aVar2;
                c6994qI = c6994q4;
                i12 = i16;
                i13 = i15 + 1;
                p10 = p8;
                lVar2 = lVar;
                f11 = f10;
            }
            c6994q = c6994qI;
            c6994q.Y(false);
            c6994q.Y(true);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(lVar, j10, l, l10, c6370a4, h3, z10, f10, locale, i10) { // from class: w0.K0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l f78319b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f78320c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Long f78321d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Long f78322e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ C6370a4 f78323f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ H0 f78324g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Z3 f78325h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ F0 f78326j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ Locale f78327k;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    F0 f12 = this.f78326j;
                    Locale locale3 = this.f78327k;
                    U0.f(this.f78318a, this.f78319b, this.f78320c, this.f78321d, this.f78322e, this.f78323f, this.f78324g, this.f78325h, f12, locale3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void g(F0 f10, p466x0.M m10, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1849465391);
        int i11 = (i10 & 6) == 0 ? (c6994qI.O(f10) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(m10) ? 32 : 16;
        }
        boolean z10 = false;
        boolean z11 = true;
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            int iD = m10.d();
            List<Pair<String, String>> listH = m10.h();
            ArrayList arrayList = new ArrayList();
            int i12 = iD - 1;
            int size = listH.size();
            for (int i13 = i12; i13 < size; i13++) {
                arrayList.add(listH.get(i13));
            }
            for (int i14 = 0; i14 < i12; i14++) {
                arrayList.add(listH.get(i14));
            }
            X xA = o6.a(C6894n.f84664x, c6994qI);
            i.a aVar = i.a.f14365a;
            float f11 = 0.0f;
            i iVarE = C2062f1.e(C2062f1.b(aVar, 0.0f, f78631a, 1), 1.0f);
            C2047a1 c2047a1A = Y0.a(C2057e.f18736f, c.a.f14349k, c6994qI, 54);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarE, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(24563235);
            int size2 = arrayList.size();
            int i15 = 0;
            while (i15 < size2) {
                Pair pair = (Pair) arrayList.get(i15);
                boolean zO = c6994qI.O(pair);
                Object objA = c6994qI.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new Ba.X(pair, 12);
                    c6994qI.t(objA);
                }
                i iVarR = C2062f1.r(v.a(aVar, (l) objA), C6894n.f84647e, C6894n.f84645c, f11, 12);
                E1 e10 = W1.f78710c;
                i iVarP = C2062f1.p(iVarR, ((O1.f) c6994qI.y(e10)).f14397a, ((O1.f) c6994qI.y(e10)).f14397a);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, z10);
                int iK2 = c6994qI.K();
                J0 j0T2 = c6994qI.T();
                i iVarC2 = O0.h.c(iVarP, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar3 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
                InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
                if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK2))) {
                    b.b(iK2, c6994qI, iK2, bVar2);
                }
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
                boolean z12 = z11;
                C6994q c6994q2 = c6994qI;
                S5.b((String) pair.getSecond(), C2062f1.w(aVar, null, 3), f10.f78137d, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xA, c6994q2, 48, 0, 130040);
                c6994q2.Y(z12);
                i15++;
                z11 = z12;
                c6994qI = c6994q2;
                arrayList = arrayList;
                aVar = aVar;
                f11 = 0.0f;
                size2 = size2;
                z10 = false;
            }
            c6994q = c6994qI;
            c6994q.Y(z10);
            c6994q.Y(z11);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Y(i10, 2, f10, m10);
        }
    }
}
