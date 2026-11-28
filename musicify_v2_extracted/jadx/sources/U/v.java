package U;

import F7.C1124c;
import I.B0;
import K.X0;
import K.r1;
import O.D0;
import S.C2057e;
import S.T0;
import W.C2653m;
import W.K0;
import W.U;
import W.o0;
import W.p0;
import W.z0;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p312p1.C5675o0;
import p506z0.A0;
import p506z0.C6955a1;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {
    public static final void a(final O0.i iVar, final L l, final T0 t9, final boolean z10, final O.C c10, final boolean z11, final X0 x10, O0.e.a aVar, C2057e.m mVar, O0.e.b bVar, C2057e.InterfaceC0196e interfaceC0196e, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        C6994q c6994q;
        final O0.e.a aVar2;
        final C2057e.m mVar2;
        final O0.e.b bVar2;
        final C2057e.InterfaceC0196e interfaceC0196e2;
        int i15;
        O0.e.a aVar3;
        O0.e.b bVar3;
        C2057e.m mVar3;
        C2057e.InterfaceC0196e interfaceC0196e3;
        C6994q c6994q2;
        int i16;
        boolean z12;
        O0.e.a aVar4;
        p445vi.m mVar4;
        O0.i iVarA;
        C6994q c6994qI = interfaceC6988n.i(924924659);
        if ((i10 & 6) == 0) {
            i13 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= c6994qI.O(l) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i13 |= c6994qI.O(t9) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c6994qI.c(false) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i13 |= c6994qI.c(z10) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i13 |= c6994qI.O(c10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c6994qI.c(z11) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= c6994qI.O(x10) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= 33554432;
        }
        int i17 = i12 & 512;
        if (i17 != 0) {
            i13 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
        } else if ((i10 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c6994qI.O(aVar) ? 536870912 : 268435456;
        }
        int i18 = i12 & 1024;
        if (i18 != 0) {
            i14 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i14 = i11 | (c6994qI.O(mVar) ? 4 : 2);
        } else {
            i14 = i11;
        }
        int i19 = i12 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i19 != 0) {
            i14 |= 48;
        } else if ((i11 & 48) == 0) {
            i14 |= c6994qI.O(bVar) ? 32 : 16;
        }
        int i20 = i14;
        int i21 = i12 & 4096;
        if (i21 != 0) {
            i20 |= BR.showDescription;
        } else if ((i11 & BR.showDescription) == 0) {
            i20 |= c6994qI.O(interfaceC0196e) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i20 |= c6994qI.C(lVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if (c6994qI.s(i13 & 1, ((306783379 & i13) == 306783378 && (i20 & 1171) == 1170) ? false : true)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                i15 = i13 & (-234881025);
                aVar3 = i17 != 0 ? null : aVar;
                C2057e.m mVar5 = i18 != 0 ? null : mVar;
                bVar3 = i19 != 0 ? null : bVar;
                if (i21 != 0) {
                    mVar3 = mVar5;
                    interfaceC0196e3 = null;
                } else {
                    mVar3 = mVar5;
                    interfaceC0196e3 = interfaceC0196e;
                }
            } else {
                c6994qI.I();
                i15 = i13 & (-234881025);
                aVar3 = aVar;
                bVar3 = bVar;
                interfaceC0196e3 = interfaceC0196e;
                mVar3 = mVar;
            }
            c6994qI.Z();
            int i22 = i15 >> 3;
            int i23 = i22 & 14;
            int i24 = i23 | ((i20 >> 6) & 112);
            int i25 = i15;
            InterfaceC7000t0 interfaceC7000t0J = C4.f.j(lVar, c6994qI);
            int i26 = i20;
            boolean z13 = (((i24 & 14) ^ 6) > 4 && c6994qI.O(l)) || (i24 & 6) == 4;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z13 || objA == c0912a) {
                final C2405e c2405e = new C2405e();
                c2405e.f21657a = new A0(Log.LOG_LEVEL_OFF);
                c2405e.f21658b = new A0(Log.LOG_LEVEL_OFF);
                C6955a1 c6955a1 = C6955a1.f85997a;
                final p506z0.M mG = C4.f.g(new C1124c(interfaceC7000t0J, 1), c6955a1);
                objA = new r(C4.f.g(new p308oi.a() { // from class: U.q
                    @Override // p308oi.a
                    public final Object invoke() {
                        C2411k c2411k = (C2411k) mG.getValue();
                        L l10 = l;
                        return new C2416p(l10, c2411k, c2405e, new z0((p425ui.f) l10.f21607e.f21591e.getValue(), c2411k));
                    }
                }, c6955a1), D1.class, "value", "getValue()Ljava/lang/Object;", 0);
                c6994qI.t(objA);
            }
            p445vi.m mVar6 = (p445vi.m) objA;
            int i27 = i25 >> 9;
            int i28 = i23 | (i27 & 112);
            boolean z14 = ((((i28 & 112) ^ 48) > 32 && c6994qI.c(z10)) || (i28 & 48) == 32) | ((((i28 & 14) ^ 6) > 4 && c6994qI.O(l)) || (i28 & 6) == 4);
            Object objA2 = c6994qI.A();
            if (z14 || objA2 == c0912a) {
                objA2 = new C2406f(l, z10);
                c6994qI.t(objA2);
            }
            o0 o0Var = (o0) objA2;
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                S s10 = V.f85954a;
                objA3 = B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G g10 = (Nj.G) objA3;
            V0.I i29 = (V0.I) c6994qI.y(C5675o0.f67965g);
            K0.a aVar5 = ((Boolean) c6994qI.y(C5675o0.f67979v)).booleanValue() ? null : K0.f24423a;
            int i30 = i26 << 18;
            int i31 = (i25 & 65520) | (i27 & 3670016) | (i30 & 29360128) | (i30 & 234881024) | ((i26 << 27) & 1879048192);
            boolean zE = ((((i31 & 112) ^ 48) > 32 && c6994qI.O(l)) || (i31 & 48) == 32) | ((((i31 & 896) ^ BR.showDescription) > 256 && c6994qI.O(t9)) || (i31 & BR.showDescription) == 256) | ((((i31 & 7168) ^ 3072) > 2048 && c6994qI.c(false)) || (i31 & 3072) == 2048) | ((((57344 & i31) ^ 24576) > 16384 && c6994qI.c(z10)) || (i31 & 24576) == 16384) | c6994qI.e(0) | ((((i31 & 3670016) ^ 1572864) > 1048576 && c6994qI.O(aVar3)) || (i31 & 1572864) == 1048576) | ((((i31 & 29360128) ^ 12582912) > 8388608 && c6994qI.O(bVar3)) || (i31 & 12582912) == 8388608) | ((((i31 & 234881024) ^ 100663296) > 67108864 && c6994qI.O(interfaceC0196e3)) || (i31 & 100663296) == 67108864) | ((((i31 & 1879048192) ^ com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) > 536870912 && c6994qI.O(mVar3)) || (i31 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | c6994qI.O(i29) | c6994qI.O(aVar5);
            Object objA4 = c6994qI.A();
            if (zE || objA4 == c0912a) {
                c6994q2 = c6994qI;
                i16 = 4;
                z12 = true;
                aVar4 = aVar3;
                u uVar = new u(l, z10, t9, mVar6, mVar3, interfaceC0196e3, g10, i29, aVar5, aVar4, bVar3);
                mVar4 = mVar6;
                c6994q2.t(uVar);
                objA4 = uVar;
            } else {
                mVar4 = mVar6;
                aVar4 = aVar3;
                c6994q2 = c6994qI;
                i16 = 4;
                z12 = true;
            }
            W.V v9 = (W.V) objA4;
            D0 d10 = z10 ? D0.Vertical : D0.Horizontal;
            if (z11) {
                c6994q2.P(-2077147368);
                boolean zE2 = c6994q2.e(0) | (((((i22 & 14) ^ 6) <= i16 || !c6994q2.O(l)) && (i22 & 6) != i16) ? false : z12);
                Object objA5 = c6994q2.A();
                if (zE2 || objA5 == c0912a) {
                    objA5 = new C2407g(l);
                    c6994q2.t(objA5);
                }
                iVarA = C2653m.a((C2407g) objA5, l.f21616o, d10);
                c6994q2.Y(false);
            } else {
                c6994q2.P(-2076718545);
                c6994q2.Y(false);
                iVarA = O0.i.a.f14365a;
            }
            c6994q = c6994q2;
            U.a(mVar4, r1.a(p0.a(iVar.d1(l.l).d1(l.f21614m), mVar4, o0Var, d10, z11).d1(iVarA).d1(l.f21615n.f24353k), l, d10, x10, z11, c10, l.f21609g, null), l.f21617p, v9, c6994q, 0);
            mVar2 = mVar3;
            aVar2 = aVar4;
            interfaceC0196e2 = interfaceC0196e3;
            bVar2 = bVar3;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            aVar2 = aVar;
            mVar2 = mVar;
            bVar2 = bVar;
            interfaceC0196e2 = interfaceC0196e;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: U.s
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i11);
                    p308oi.l lVar2 = lVar;
                    int i32 = i12;
                    v.a(iVar, l, t9, z10, c10, z11, x10, aVar2, mVar2, bVar2, interfaceC0196e2, lVar2, (InterfaceC6988n) obj, iM, iM2, i32);
                    return Unit.f62964a;
                }
            };
        }
    }
}
