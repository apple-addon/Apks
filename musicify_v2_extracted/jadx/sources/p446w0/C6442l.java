package p446w0;

import Ba.k0;
import F9.b;
import H0.h;
import I.B0;
import O0.i;
import S.O0;
import S.T0;
import S1.H;
import V0.f0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.sheets.C4287g;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p057cb.C0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.T;

/* JADX INFO: renamed from: w0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6442l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79334a = BR.margin;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79335b = 560;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79336c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f79337d = 12;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final T0 f79338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final T0 f79339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final T0 f79340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final T f79341h;

    static {
        float f10 = 24;
        f79338e = new T0(f10, f10, f10, f10);
        float f11 = 16;
        O0.b(0.0f, 0.0f, 0.0f, f11, 7);
        f79339f = O0.b(0.0f, 0.0f, 0.0f, f11, 7);
        f79340g = O0.b(0.0f, 0.0f, 0.0f, f10, 7);
        f79341h = new T(new k0(6));
    }

    public static final void a(final h hVar, i.a aVar, final p pVar, final h hVar2, final f0 f0Var, final long j10, final float f10, final long j11, final long j12, final long j13, final long j14, InterfaceC6988n interfaceC6988n, final int i10) {
        final i.a aVar2;
        C6994q c6994qI = interfaceC6988n.i(1378716401);
        int i11 = i10 | 48 | (c6994qI.C(null) ? 256 : 128) | (c6994qI.C(pVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(hVar2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(f0Var) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.f(j10) ? 1048576 : 524288) | (c6994qI.d(f10) ? 8388608 : 4194304) | (c6994qI.f(j11) ? 67108864 : 33554432) | (c6994qI.f(j12) ? 536870912 : 268435456);
        if (c6994qI.s(i11 & 1, ((i11 & 306783379) == 306783378 && (((c6994qI.f(j13) ? (char) 4 : (char) 2) | (c6994qI.f(j14) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            i.a aVar3 = i.a.f14365a;
            int i12 = i11 >> 12;
            C6455m5.a(aVar3, f0Var, j10, 0L, f10, 0.0f, null, H0.i.c(-652798794, true, new C6400f(pVar, hVar2, j12, j13, j14, j11, hVar), c6994qI), c6994qI, (i12 & 896) | (i12 & 112) | 12582918 | ((i11 >> 9) & 57344), 104);
            aVar2 = aVar3;
        } else {
            c6994qI.I();
            aVar2 = aVar;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(aVar2, pVar, hVar2, f0Var, j10, f10, j11, j12, j13, j14, i10) { // from class: w0.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i.a f78972b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p f78973c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ h f78974d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ f0 f78975e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ long f78976f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f78977g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ long f78978h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ long f78979j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ long f78980k;
                public final /* synthetic */ long l;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(7);
                    h hVar3 = this.f78971a;
                    long j15 = this.f78980k;
                    long j16 = this.l;
                    C6442l.a(hVar3, this.f78972b, this.f78973c, this.f78974d, this.f78975e, this.f78976f, this.f78977g, this.f78978h, this.f78979j, j15, j16, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-917637668);
        if (c6994qI.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new C6414h();
                c6994qI.t(objA);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA;
            i.a aVar = i.a.f14365a;
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            B0.g(6, hVar, c6994qI, true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0(hVar, i10);
        }
    }

    public static final void c(final a aVar, final h hVar, final i iVar, final p pVar, final p pVar2, final h hVar2, final f0 f0Var, final long j10, final long j11, final long j12, final long j13, final float f10, final H h3, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        h hVar3;
        p pVar3;
        int i13;
        C6994q c6994qI = interfaceC6988n.i(-867616355);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            hVar3 = hVar;
            i12 |= c6994qI.C(hVar3) ? 32 : 16;
        } else {
            hVar3 = hVar;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            pVar3 = pVar;
            i12 |= c6994qI.C(pVar3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            pVar3 = pVar;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.C(null) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i12 |= c6994qI.C(pVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c6994qI.C(hVar2) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= c6994qI.O(f0Var) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c6994qI.f(j10) ? 67108864 : 33554432;
        }
        if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c6994qI.f(j11) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c6994qI.f(j12) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.f(j13) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.d(f10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c6994qI.O(h3) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i14 = i13;
        if (c6994qI.s(i12 & 1, ((i12 & 306783379) == 306783378 && (i14 & 1171) == 1170) ? false : true)) {
            d(aVar, iVar, h3, H0.i.c(527420759, true, new C6435k(pVar2, hVar2, f0Var, j10, f10, j11, j12, j13, pVar3, hVar3), c6994qI), c6994qI, (i12 & 14) | 3072 | ((i12 >> 3) & 112) | ((i14 >> 3) & 896), 0);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    h hVar4 = hVar;
                    float f11 = f10;
                    H h10 = h3;
                    C6442l.c(aVar, hVar4, iVar, pVar, pVar2, hVar2, f0Var, j10, j11, j12, j13, f11, h10, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(a aVar, i iVar, H h3, h hVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(24925658);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(h3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(hVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if (c6994qI.s(i12 & 1, (i12 & 1171) != 1170)) {
            if (i13 != 0) {
                iVar = i.a.f14365a;
            }
            if (i14 != 0) {
                h3 = new H(7, false, false);
            }
            ((InterfaceC6518w) c6994qI.y(f79341h)).a(new C6525x(aVar, iVar, h3, hVar), c6994qI, 0);
        } else {
            c6994qI.I();
        }
        i iVar2 = iVar;
        H h10 = h3;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C4287g(aVar, iVar2, h10, hVar, i10, i11);
        }
    }
}
