package p446w0;

import C4.f;
import H0.h;
import I.C0;
import I.P0;
import K.Q0;
import O0.i;
import S.T0;
import V0.f0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p132g0.s;
import p308oi.p;
import p466x0.C6755y;
import p466x0.K;
import p486y0.F;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79027b = 24;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79028c = 40;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final T0 f79029d;

    static {
        float f10 = 4;
        f79026a = f10;
        float f11 = 8;
        f79029d = new T0(f11, f10, f11, f10);
    }

    public static final void a(final e6 e6Var, i.a aVar, float f10, f0 f0Var, long j10, long j11, float f11, float f12, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        final i.a aVar2;
        final float f13;
        final f0 f0Var2;
        final long j12;
        final long j13;
        final float f14;
        final float f15;
        float f16;
        long jE;
        int i12;
        float f17;
        float f18;
        long jE2;
        i.a aVar3;
        f0 f0Var3;
        C6994q c6994qI = interfaceC6988n.i(-343758958);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(e6Var) : c6994qI.C(e6Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i13 = i11 | 3504;
        if ((i10 & 24576) == 0) {
            i13 = i11 | 11696;
        }
        if ((196608 & i10) == 0) {
            i13 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i13 |= 524288;
        }
        int i14 = 113246208 | i13;
        if ((805306368 & i10) == 0) {
            i14 |= c6994qI.C(hVar) ? 536870912 : 268435456;
        }
        if (c6994qI.s(i14 & 1, (306783379 & i14) != 306783378)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                i.a aVar4 = i.a.f14365a;
                f16 = V5.f78705a;
                f0 f0VarB = C6391d4.b(F.f84263b, c6994qI);
                jE = C6478q0.e(F.f84264c, c6994qI);
                i12 = i14 & (-4186113);
                f17 = 0;
                f18 = 0;
                jE2 = C6478q0.e(F.f84262a, c6994qI);
                aVar3 = aVar4;
                f0Var3 = f0VarB;
            } else {
                c6994qI.I();
                i12 = i14 & (-4186113);
                aVar3 = aVar;
                f16 = f10;
                f0Var3 = f0Var;
                jE = j10;
                jE2 = j11;
                f17 = f11;
                f18 = f12;
            }
            c6994qI.Z();
            c6994qI.P(-1719831991);
            c6994qI.Y(false);
            int i15 = i12 >> 9;
            c6994q = c6994qI;
            C6455m5.a(aVar3, f0Var3, jE2, 0L, f17, f18, null, H0.i.c(-1573998995, true, new Y5(f16, jE, hVar), c6994qI), c6994q, (57344 & i15) | 12582912 | (i15 & 458752), 72);
            f13 = f16;
            j12 = jE;
            aVar2 = aVar3;
            f0Var2 = f0Var3;
            j13 = jE2;
            f14 = f17;
            f15 = f18;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            aVar2 = aVar;
            f13 = f10;
            f0Var2 = f0Var;
            j12 = j10;
            j13 = j11;
            f14 = f11;
            f15 = f12;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.W5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    c6.a(e6Var, aVar2, f13, f0Var2, j12, j13, f14, f15, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final d6 d6Var, final h hVar, final i6 i6Var, i.a aVar, boolean z10, final h hVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        i.a aVar2;
        final boolean z11;
        C6994q c6994qI = interfaceC6988n.i(-293753984);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(d6Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c6994qI.O(i6Var) : c6994qI.C(i6Var) ? 256 : 128;
        }
        int i12 = i11 | 14380032;
        if ((100663296 & i10) == 0) {
            i12 |= c6994qI.C(hVar2) ? 67108864 : 33554432;
        }
        if (c6994qI.s(i12 & 1, (38347923 & i12) != 38347922)) {
            aVar2 = i.a.f14365a;
            C0 c0D = P0.d(i6Var.f79265b, "tooltip transition", c6994qI, 48);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = f.h(null);
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                new s(interfaceC7000t0, 1);
                objA2 = new f6();
                c6994qI.t(objA2);
            }
            K.a(d6Var, H0.i.c(-527401546, true, new Z5(c0D, hVar, (f6) objA2), c6994qI), i6Var, H0.i.c(-23901870, true, new a6(interfaceC7000t0, hVar2), c6994qI), c6994qI, (i12 & 14) | 100663344 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (i12 & 29360128));
            z11 = true;
        } else {
            c6994qI.I();
            aVar2 = aVar;
            z11 = z10;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final i.a aVar3 = aVar2;
            s0A0.f85921d = new p() { // from class: w0.X5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar3 = hVar;
                    h hVar4 = hVar2;
                    c6.b(d6Var, hVar3, i6Var, aVar3, z11, hVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final i6 c(InterfaceC6988n interfaceC6988n) {
        Q0 q2 = C6755y.f82729a;
        boolean zC = interfaceC6988n.c(false) | interfaceC6988n.O(q2);
        Object objA = interfaceC6988n.A();
        if (zC || objA == InterfaceC6988n.a.f86081a) {
            objA = new i6(q2);
            interfaceC6988n.t(objA);
        }
        return (i6) objA;
    }
}
