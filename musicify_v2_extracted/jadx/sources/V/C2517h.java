package V;

import H.e1;
import I.InterfaceC1274y;
import K.X0;
import K.a1;
import S.C2057e;
import S.T0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: V.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2517h {
    public static final void a(final InterfaceC2511b.a aVar, final O0.i iVar, final Z z10, final T0 t9, C2057e.m mVar, final C2057e.InterfaceC0196e interfaceC0196e, O.C c10, boolean z11, X0 x10, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        T0 t10;
        final C2057e.m mVar2;
        final O.C c11;
        final boolean z12;
        final X0 x11;
        C2057e.m mVar3;
        O.C c12;
        X0 x0A;
        int i13;
        boolean z13;
        C6994q c6994qI = interfaceC6988n.i(-2072102870);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(aVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            iVar2 = iVar;
            i12 |= c6994qI.O(iVar2) ? 32 : 16;
        } else {
            iVar2 = iVar;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            t10 = t9;
            i12 |= c6994qI.O(t10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            t10 = t9;
        }
        int i14 = i12 | 24576;
        if ((i10 & 196608) == 0) {
            i14 |= ((i11 & 32) == 0 && c6994qI.O(mVar)) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i14 |= c6994qI.O(interfaceC0196e) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i14 |= 4194304;
        }
        int i15 = 100663296 | i14;
        if ((805306368 & i10) == 0) {
            i15 = 369098752 | i14;
        }
        int i16 = c6994qI.C(lVar) ? 4 : 2;
        if (c6994qI.s(i15 & 1, ((306783379 & i15) == 306783378 && (i16 & 3) == 2) ? false : true)) {
            c6994qI.z0();
            int i17 = i10 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i17 == 0 || c6994qI.g0()) {
                if ((i11 & 32) != 0) {
                    mVar3 = C2057e.f18733c;
                    i15 &= -458753;
                } else {
                    mVar3 = mVar;
                }
                InterfaceC1274y interfaceC1274yA = e1.a(c6994qI);
                boolean zO = c6994qI.O(interfaceC1274yA);
                Object objA = c6994qI.A();
                if (zO || objA == c0912a) {
                    objA = new O.C(interfaceC1274yA);
                    c6994qI.t(objA);
                }
                c12 = (O.C) objA;
                x0A = a1.a(c6994qI);
                i13 = i15 & (-1908408321);
                z13 = true;
            } else {
                c6994qI.I();
                if ((i11 & 32) != 0) {
                    i15 &= -458753;
                }
                int i18 = i15 & (-1908408321);
                c12 = c10;
                z13 = z11;
                x0A = x10;
                i13 = i18;
                mVar3 = mVar;
            }
            c6994qI.Z();
            int i19 = (i13 & 14) | ((i13 >> 15) & 112);
            boolean z14 = ((((i19 & 14) ^ 6) > 4 && c6994qI.O(aVar)) || (i19 & 6) == 4) | ((((i19 & 112) ^ 48) > 32 && c6994qI.O(interfaceC0196e)) || (i19 & 48) == 32);
            Object objA2 = c6994qI.A();
            if (z14 || objA2 == c0912a) {
                objA2 = new C2513d(new C2516g(aVar, interfaceC0196e));
                c6994qI.t(objA2);
            }
            int i20 = i13 >> 3;
            int i21 = ((i16 << 3) & 112) | ((i13 >> 18) & 14);
            boolean z15 = z13;
            O.C c13 = c12;
            O0.i iVar3 = iVar2;
            T0 t11 = t10;
            C2057e.m mVar4 = mVar3;
            D.a(iVar3, z10, (Q) objA2, t11, c13, z15, x0A, mVar4, interfaceC0196e, lVar, c6994qI, (i20 & 29360128) | (i20 & 14) | 196608 | (i20 & 112) | (i13 & 7168) | (57344 & i13) | ((i13 << 12) & 1879048192), i21);
            mVar2 = mVar4;
            x11 = x0A;
            z12 = z15;
            c11 = c13;
        } else {
            c6994qI.I();
            mVar2 = mVar;
            c11 = c10;
            z12 = z11;
            x11 = x10;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: V.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    InterfaceC2511b.a aVar2 = aVar;
                    T0 t12 = t9;
                    C2057e.InterfaceC0196e interfaceC0196e2 = interfaceC0196e;
                    p308oi.l lVar2 = lVar;
                    C2517h.a(aVar2, iVar, z10, t12, mVar2, interfaceC0196e2, c11, z12, x11, lVar2, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
