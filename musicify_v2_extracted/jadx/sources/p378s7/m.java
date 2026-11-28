package p378s7;

import H0.h;
import J3.C1344j;
import O0.i;
import Q.k;
import V0.AbstractC2555v;
import V0.C2558y;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Pair;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p311p0.B0;
import p446w0.B5;
import p446w0.C6510u5;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final i iVar, final String value, final l onValueChange, X x10, final h hVar, final int i10, C6510u5 c6510u5, long j10, int i11, final l onDone, InterfaceC6988n interfaceC6988n, final int i12, final int i13) {
        int i14;
        X x11;
        h hVar2;
        C6510u5 c6510u6;
        long j11;
        int i15;
        int i16;
        C6994q c6994q;
        X x12;
        int i17;
        long j12;
        C6994q c6994q2;
        final X x13;
        final C6510u5 c6510u7;
        final int i18;
        final long j13;
        kotlin.jvm.internal.l.g(value, "value");
        kotlin.jvm.internal.l.g(onValueChange, "onValueChange");
        kotlin.jvm.internal.l.g(onDone, "onDone");
        C6994q c6994qI = interfaceC6988n.i(-1020919968);
        if ((i12 & 6) == 0) {
            i14 = (c6994qI.O(iVar) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c6994qI.O(value) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i14 |= c6994qI.C(onValueChange) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            if ((i13 & 8) == 0) {
                x11 = x10;
                int i19 = c6994qI.O(x11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i14 |= i19;
            } else {
                x11 = x10;
            }
            i14 |= i19;
        } else {
            x11 = x10;
        }
        if ((i12 & 24576) == 0) {
            hVar2 = hVar;
            i14 |= c6994qI.C(hVar2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        } else {
            hVar2 = hVar;
        }
        if ((196608 & i12) == 0) {
            i14 |= c6994qI.e(i10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i12) == 0) {
            if ((i13 & 64) == 0) {
                c6510u6 = c6510u5;
                int i20 = c6994qI.O(c6510u6) ? 1048576 : 524288;
                i14 |= i20;
            } else {
                c6510u6 = c6510u5;
            }
            i14 |= i20;
        } else {
            c6510u6 = c6510u5;
        }
        int i21 = 128 & i13;
        if (i21 != 0) {
            i14 |= 12582912;
            j11 = j10;
            i15 = 1;
        } else {
            j11 = j10;
            i15 = 1;
            if ((i12 & 12582912) == 0) {
                i14 |= c6994qI.f(j11) ? 8388608 : 4194304;
            }
        }
        int i22 = 256 & i13;
        if (i22 != 0) {
            i14 |= 100663296;
            i16 = i11;
        } else {
            i16 = i11;
            if ((i12 & 100663296) == 0) {
                i14 |= c6994qI.e(i16) ? 67108864 : 33554432;
            }
        }
        if ((i12 & C.ENCODING_PCM_32BIT) == 0) {
            i14 |= c6994qI.C(onDone) ? 536870912 : 268435456;
        }
        if ((i14 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
            i18 = i16;
            c6994q2 = c6994qI;
            x13 = x11;
            c6510u7 = c6510u6;
            j13 = j11;
        } else {
            c6994qI.z0();
            if ((i12 & 1) == 0 || c6994qI.g0()) {
                if ((i13 & 8) != 0) {
                    x11 = (X) c6994qI.y(S5.f78580a);
                }
                if ((i13 & 64) != 0) {
                    c6994qI.P(137846211);
                    B5 b10 = B5.f78004a;
                    long j14 = C2558y.f23307e;
                    long jB = C2558y.b(j14, 0.2f);
                    long j15 = C2558y.f23310h;
                    C6510u5 c6510u5D = B5.d(C2558y.b(j14, 0.8f), C2558y.b(j14, 0.6f), C2558y.b(j15, 0.4f), jB, 0L, 0L, 0L, j15, j15, j15, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c6994qI, 2147469260, 4095);
                    c6994q = c6994qI;
                    c6994q.Y(false);
                    c6510u6 = c6510u5D;
                } else {
                    c6994q = c6994qI;
                }
                long j16 = i21 != 0 ? C2558y.f23307e : j10;
                x12 = x11;
                i17 = i22 != 0 ? i15 : i16;
                j12 = j16;
            } else {
                c6994qI.I();
                x12 = x11;
                c6510u6 = c6510u6;
                j12 = j11;
                c6994q = c6994qI;
                i17 = i16;
            }
            c6994q.Z();
            c6994q.P(1239738867);
            Object objA = c6994q.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = AbstractC2555v.a.h(new Pair[]{new Pair(Float.valueOf(0.0f), new C2558y(C2558y.b(C2558y.f23307e, 0.05f))), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.b(C2558y.f23304b, 0.05f)))}, 0.0f, 0.0f, 6);
                c6994q.t(objA);
            }
            AbstractC2555v abstractC2555v = (AbstractC2555v) objA;
            Object objD = J3.C.d(1239746035, c6994q, false);
            if (objD == c0912a) {
                objD = C1344j.c(c6994q);
            }
            k kVar = (k) objD;
            c6994q.Y(false);
            int i23 = i15;
            c6994q2 = c6994q;
            F.a(B0.f67495a.b(c6510u6.f79846k), H0.i.c(1908761248, true, new l(iVar, i17 == i23 ? i23 : 0, value, onDone, x12, c6510u6, onValueChange, i17, abstractC2555v, kVar, hVar2, i10, j12), c6994q2), c6994q2, 56);
            x13 = x12;
            c6510u7 = c6510u6;
            i18 = i17;
            j13 = j12;
        }
        S0 s0A0 = c6994q2.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: s7.g
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i12 | 1);
                    h hVar3 = hVar;
                    l lVar = onDone;
                    int i24 = i13;
                    m.a(iVar, value, onValueChange, x13, hVar3, i10, c6510u7, j13, i18, lVar, (InterfaceC6988n) obj, iM, i24);
                    return Unit.f62964a;
                }
            };
        }
    }
}
