package V;

import I.B0;
import K.X0;
import K.r1;
import O.D0;
import S.C2057e;
import S.T0;
import W.C2653m;
import W.K0;
import W.p0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p312p1.C5675o0;
import p506z0.C6955a1;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {
    public static final void a(final O0.i iVar, Z z10, final Q q2, final T0 t9, final O.C c10, final boolean z11, final X0 x10, final C2057e.m mVar, final C2057e.InterfaceC0196e interfaceC0196e, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        int i13;
        C6994q c6994q;
        final Z z12;
        C6994q c6994q2;
        int i14;
        boolean z13;
        Z z14;
        p445vi.m mVar2;
        O0.i iVarA;
        C6994q c6994qI = interfaceC6988n.i(708740370);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= (i10 & 512) == 0 ? c6994qI.O(q2) : c6994qI.C(q2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.O(t9) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.c(false) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i10 & 196608) == 0) {
            i12 |= c6994qI.c(true) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c6994qI.O(c10) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= c6994qI.c(z11) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c6994qI.O(x10) ? 67108864 : 33554432;
        }
        if ((i10 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c6994qI.O(mVar) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c6994qI.O(interfaceC0196e) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.C(lVar) ? 32 : 16;
        }
        if (c6994qI.s(i12 & 1, ((i12 & 306783379) == 306783378 && (i13 & 19) == 18) ? false : true)) {
            c6994qI.z0();
            int i15 = i10 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i15 != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            int i16 = i12 >> 3;
            int i17 = i16 & 14;
            int i18 = i17 | (i13 & 112);
            InterfaceC7000t0 interfaceC7000t0J = C4.f.j(lVar, c6994qI);
            int i19 = i12;
            boolean z15 = (((i18 & 14) ^ 6) > 4 && c6994qI.O(z10)) || (i18 & 6) == 4;
            Object objA = c6994qI.A();
            if (z15 || objA == c0912a) {
                C6955a1 c6955a1 = C6955a1.f85997a;
                objA = new C2529u(C4.f.g(new C2528t(C4.f.g(new C2527s(interfaceC7000t0J, 0), c6955a1), 0, z10), c6955a1), D1.class, "value", "getValue()Ljava/lang/Object;", 0);
                c6994qI.t(objA);
            }
            p445vi.m mVar3 = (p445vi.m) objA;
            int i20 = i17 | ((i19 >> 9) & 112);
            boolean z16 = ((((i20 & 112) ^ 48) > 32 && c6994qI.c(false)) || (i20 & 48) == 32) | ((((i20 & 14) ^ 6) > 4 && c6994qI.O(z10)) || (i20 & 6) == 4);
            Object objA2 = c6994qI.A();
            if (z16 || objA2 == c0912a) {
                objA2 = new d0(z10);
                c6994qI.t(objA2);
            }
            d0 d0Var = (d0) objA2;
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                p506z0.S s10 = p506z0.V.f85954a;
                objA3 = B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G g10 = (Nj.G) objA3;
            V0.I i21 = (V0.I) c6994qI.y(C5675o0.f67965g);
            int i22 = (i19 & 524272) | ((i13 << 18) & 3670016) | ((i19 >> 6) & 29360128);
            K0.a aVar = !((Boolean) c6994qI.y(C5675o0.f67979v)).booleanValue() ? K0.f24423a : null;
            boolean zO = ((((i22 & 896) ^ BR.showDescription) > 256 && c6994qI.O(q2)) || (i22 & BR.showDescription) == 256) | ((((i22 & 112) ^ 48) > 32 && c6994qI.O(z10)) || (i22 & 48) == 32) | ((((i22 & 7168) ^ 3072) > 2048 && c6994qI.O(t9)) || (i22 & 3072) == 2048) | ((((57344 & i22) ^ 24576) > 16384 && c6994qI.c(false)) || (i22 & 24576) == 16384) | ((((458752 & i22) ^ 196608) > 131072 && c6994qI.c(true)) || (i22 & 196608) == 131072) | ((((i22 & 3670016) ^ 1572864) > 1048576 && c6994qI.O(interfaceC0196e)) || (i22 & 1572864) == 1048576) | ((((i22 & 29360128) ^ 12582912) > 8388608 && c6994qI.O(mVar)) || (i22 & 12582912) == 8388608) | c6994qI.O(i21);
            Object objA4 = c6994qI.A();
            if (zO || objA4 == c0912a) {
                c6994q2 = c6994qI;
                i14 = 4;
                z13 = true;
                z14 = z10;
                C c11 = new C(z14, t9, mVar3, q2, mVar, interfaceC0196e, g10, i21, aVar);
                mVar2 = mVar3;
                c6994q2.t(c11);
                objA4 = c11;
            } else {
                z14 = z10;
                c6994q2 = c6994qI;
                mVar2 = mVar3;
                i14 = 4;
                z13 = true;
            }
            W.V v9 = (W.V) objA4;
            D0 d10 = D0.Vertical;
            if (z11) {
                c6994q2.P(27281635);
                if (((i17 ^ 6) <= i14 || !c6994q2.O(z14)) && (i16 & 6) != i14) {
                    z13 = false;
                }
                Object objA5 = c6994q2.A();
                if (z13 || objA5 == c0912a) {
                    objA5 = new C2514e(z14);
                    c6994q2.t(objA5);
                }
                iVarA = C2653m.a((C2514e) objA5, z14.f23092n, d10);
                c6994q2.Y(false);
            } else {
                c6994q2.P(27577840);
                c6994q2.Y(false);
                iVarA = O0.i.a.f14365a;
            }
            O0.i iVarA2 = r1.a(p0.a(iVar.d1(z14.f23090k).d1(z14.l), mVar2, d0Var, d10, z11).d1(iVarA).d1(z14.f23091m.f24353k), z14, d10, x10, z11, c10, z14.f23085f, null);
            z12 = z14;
            C6994q c6994q3 = c6994q2;
            W.U.a(mVar2, iVarA2, z12.f23093o, v9, c6994q3, 0);
            c6994q = c6994q3;
        } else {
            c6994q = c6994qI;
            z12 = z10;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: V.y
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i11);
                    T0 t10 = t9;
                    C2057e.InterfaceC0196e interfaceC0196e2 = interfaceC0196e;
                    p308oi.l lVar2 = lVar;
                    D.a(iVar, z12, q2, t10, c10, z11, x10, mVar, interfaceC0196e2, lVar2, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }
}
