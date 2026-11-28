package p446w0;

import F9.b;
import H0.h;
import I.B0;
import O0.c;
import O0.e;
import O0.i;
import S.C2076l;
import S.O0;
import V0.C2558y;
import V0.f0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.K;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.D;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p486y0.EnumC6893m;
import p486y0.O;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.P0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: renamed from: w0.i5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6427i5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f79261d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f79263f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79258a = K.SMALLEST_WIDTH_TABLET;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79259b = 30;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79260c = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f79262e = 6;

    static {
        float f10 = 8;
        f79261d = f10;
        f79263f = f10;
    }

    public static final void a(final h hVar, h hVar2, h hVar3, X x10, final long j10, long j11, InterfaceC6988n interfaceC6988n, final int i10) {
        h hVar4;
        long j12;
        X x11;
        h hVar5;
        boolean z10;
        int i11;
        boolean z11;
        C6994q c6994qI = interfaceC6988n.i(-931325388);
        int i12 = i10 | (c6994qI.C(hVar) ? 4 : 2) | (c6994qI.C(hVar2) ? 32 : 16) | (c6994qI.C(hVar3) ? 256 : 128) | (c6994qI.O(x10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.f(j10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.f(j11) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if (c6994qI.s(i12 & 1, (74899 & i12) != 74898)) {
            i.a aVar = i.a.f14365a;
            i iVarJ = O0.j(aVar, f79260c, 0.0f, hVar3 == null ? f79261d : 0, 0.0f, 10);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new C6385c5();
                c6994qI.t(objA);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA;
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarJ, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarH = O0.h(D.b(aVar, MimeTypes.BASE_TYPE_TEXT), 0.0f, f79262e, 1);
            e eVar2 = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
            int iK2 = c6994qI.K();
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK2))) {
                b.b(iK2, c6994qI, iK2, bVar);
            }
            H1.c(iVarC2, dVar, c6994qI);
            B0.g(i12 & 14, hVar, c6994qI, true);
            if (hVar2 != null) {
                c6994qI.P(-1014168049);
                i iVarB = D.b(aVar, "action");
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
                int iK3 = c6994qI.K();
                J0 j0T3 = c6994qI.T();
                i iVarC3 = O0.h.c(iVarB, c6994qI);
                c6994qI.G();
                i11 = 8;
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994qI);
                H1.c(j0T3, eVar, c6994qI);
                if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK3))) {
                    b.b(iK3, c6994qI, iK3, bVar);
                }
                H1.c(iVarC3, dVar, c6994qI);
                x11 = x10;
                hVar4 = hVar2;
                F.b(new P0[]{C6519w0.f79895a.b(new C2558y(j10)), S5.f78580a.b(x11)}, hVar4, c6994qI, 8 | (i12 & 112));
                c6994qI.Y(true);
                z10 = false;
                c6994qI.Y(false);
            } else {
                hVar4 = hVar2;
                x11 = x10;
                z10 = false;
                i11 = 8;
                c6994qI.P(-1013852841);
                c6994qI.Y(false);
            }
            if (hVar3 != null) {
                c6994qI.P(-1013804481);
                i iVarB2 = D.b(aVar, "dismissAction");
                InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(eVar2, z10);
                int iK4 = c6994qI.K();
                J0 j0T4 = c6994qI.T();
                i iVarC4 = O0.h.c(iVarB2, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D3, cVar, c6994qI);
                H1.c(j0T4, eVar, c6994qI);
                if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK4))) {
                    b.b(iK4, c6994qI, iK4, bVar);
                }
                H1.c(iVarC4, dVar, c6994qI);
                j12 = j11;
                hVar5 = hVar3;
                F.a(C6519w0.f79895a.b(new C2558y(j12)), hVar5, c6994qI, i11 | ((i12 >> 3) & 112));
                z11 = true;
                c6994qI.Y(true);
                c6994qI.Y(false);
            } else {
                hVar5 = hVar3;
                j12 = j11;
                z11 = true;
                c6994qI.P(-1013535401);
                c6994qI.Y(z10);
            }
            c6994qI.Y(z11);
        } else {
            hVar4 = hVar2;
            j12 = j11;
            x11 = x10;
            hVar5 = hVar3;
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final h hVar6 = hVar5;
            final X x12 = x11;
            final long j13 = j12;
            final h hVar7 = hVar4;
            s0A0.f85921d = new p(hVar7, hVar6, x12, j10, j13, i10) { // from class: w0.a5

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ h f78905b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ h f78906c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ X f78907d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f78908e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f78909f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    h hVar8 = this.f78904a;
                    long j14 = this.f78908e;
                    long j15 = this.f78909f;
                    C6427i5.a(hVar8, this.f78905b, this.f78906c, this.f78907d, j14, j15, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final i iVar, final h hVar, final h hVar2, final f0 f0Var, final long j10, final long j11, final long j12, final long j13, final h hVar3, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        h hVar4;
        int i12;
        long j14;
        C6994q c6994qI = interfaceC6988n.i(-1218779924);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            hVar4 = hVar;
            i11 |= c6994qI.C(hVar4) ? 32 : 16;
        } else {
            hVar4 = hVar;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.c(false) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(f0Var) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.f(j10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.f(j11) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.f(j12) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            int i13 = i11;
            j14 = j13;
            i12 = i13 | (c6994qI.f(j14) ? 67108864 : 33554432);
        } else {
            i12 = i11;
            j14 = j13;
        }
        if ((805306368 & i10) == 0) {
            i12 |= c6994qI.C(hVar3) ? 536870912 : 268435456;
        }
        int i14 = i12;
        if (c6994qI.s(i14 & 1, (306783379 & i14) != 306783378)) {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            int i15 = i14 >> 9;
            C6455m5.a(iVar, f0Var, j10, j11, 0.0f, O.f84313d, null, H0.i.c(-1343524879, true, new C6399e5(hVar4, hVar3, hVar2, j12, j14), c6994qI), c6994qI, (i14 & 14) | 12779520 | (i15 & 112) | (i15 & 896) | (i15 & 7168), 80);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.Z4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar5 = hVar3;
                    C6427i5.b(iVar, hVar, hVar2, f0Var, j10, j11, j12, j13, hVar5, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final N4 n10, i iVar, f0 f0Var, long j10, long j11, long j12, long j13, long j14, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        final i iVar2;
        final f0 f0Var2;
        final long j15;
        final long j16;
        final long j17;
        final long j18;
        final long j19;
        long j20;
        long j21;
        long jE;
        long jE2;
        f0 f0Var3;
        int i12;
        long j22;
        h hVar;
        C6994q c6994qI = interfaceC6988n.i(274621471);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(n10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i13 = i11 | BR.textColorOverride;
        if ((i10 & 3072) == 0) {
            i13 = i11 | 1456;
        }
        if ((i10 & 24576) == 0) {
            i13 |= C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i13 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i13 |= 524288;
        }
        if ((12582912 & i10) == 0) {
            i13 |= 4194304;
        }
        if ((100663296 & i10) == 0) {
            i13 |= 33554432;
        }
        if (c6994qI.s(i13 & 1, (38347923 & i13) != 38347922)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                iVar2 = i.a.f14365a;
                f0 f0VarB = C6391d4.b(O.f84314e, c6994qI);
                long jE3 = C6478q0.e(O.f84312c, c6994qI);
                long jE4 = C6478q0.e(O.f84316g, c6994qI);
                EnumC6893m enumC6893m = O.f84310a;
                long jE5 = C6478q0.e(enumC6893m, c6994qI);
                j20 = jE3;
                j21 = jE4;
                jE = C6478q0.e(enumC6893m, c6994qI);
                jE2 = C6478q0.e(O.f84315f, c6994qI);
                f0Var3 = f0VarB;
                i12 = i13 & (-268434433);
                j22 = jE5;
            } else {
                c6994qI.I();
                int i14 = i13 & (-268434433);
                f0Var3 = f0Var;
                j20 = j10;
                j21 = j11;
                j22 = j12;
                jE = j13;
                jE2 = j14;
                i12 = i14;
                iVar2 = iVar;
            }
            c6994qI.Z();
            String strA = n10.a().a();
            h hVarC = null;
            if (strA != null) {
                c6994qI.P(-663815981);
                h hVarC2 = H0.i.c(-1378313599, true, new C6420h5(j22, n10, strA), c6994qI);
                c6994qI.Y(false);
                hVar = hVarC2;
            } else {
                c6994qI.P(-663517017);
                c6994qI.Y(false);
                hVar = null;
            }
            if (n10.a().b()) {
                c6994qI.P(-663364652);
                hVarC = H0.i.c(-1812633777, true, new V0(n10, 1), c6994qI);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-662974393);
                c6994qI.Y(false);
            }
            c6994q = c6994qI;
            b(O0.f(iVar2, 12), hVar, hVarC, f0Var3, j20, j21, jE, jE2, H0.i.c(-1266389126, true, new C6406f5(n10), c6994qI), c6994q, ((i12 << 3) & 7168) | C.ENCODING_PCM_32BIT);
            j17 = j22;
            f0Var2 = f0Var3;
            j15 = j20;
            j16 = j21;
            j18 = jE;
            j19 = jE2;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            iVar2 = iVar;
            f0Var2 = f0Var;
            j15 = j10;
            j16 = j11;
            j17 = j12;
            j18 = j13;
            j19 = j14;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.Y4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    long j23 = j18;
                    long j24 = j19;
                    C6427i5.c(n10, iVar2, f0Var2, j15, j16, j17, j23, j24, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
