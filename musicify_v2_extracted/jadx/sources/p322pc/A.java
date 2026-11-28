package p322pc;

import C4.f;
import E1.C1059s;
import G4.L;
import H0.i;
import L0.m;
import X2.j;
import X2.s;
import Y2.a;
import Z2.H;
import android.content.Context;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p005a3.n;
import p135g3.B;
import p135g3.t;
import p263mc.F;
import p263mc.InterfaceC5482a;
import p263mc.O;
import p302oc.b;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final InterfaceC5482a interfaceC5482a, final float f10, final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        a aVarC;
        C6994q c6994qI = interfaceC6988n.i(-1799330489);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(interfaceC5482a) : c6994qI.C(interfaceC5482a) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.d(f10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O.f65263a.getClass();
            InterfaceC7000t0 interfaceC7000t0C = f.c(O.f65274m, c6994qI);
            float f11 = ((Context) c6994qI.y(j.f25517b)).getResources().getConfiguration().fontScale;
            if (interfaceC5482a != null) {
                c6994qI.P(453239836);
                boolean z11 = ((Boolean) interfaceC7000t0C.getValue()).booleanValue() && interfaceC5482a.isActive();
                boolean z12 = interfaceC5482a instanceof F;
                F f12 = z12 ? (F) interfaceC5482a : null;
                Integer num = f12 != null ? f12.f65221h : null;
                final boolean zEquals = num != null ? num.equals(2) : false;
                boolean zEquals2 = num != null ? num.equals(1) : false;
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (z11) {
                    c6994qI.P(453440592);
                    c6994qI.P(-1925034893);
                    Object objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = new m(7);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    aVarC = C1059s.c((p308oi.a) objA, c6994qI);
                    c6994qI.Y(false);
                } else if (num == null || zEquals2 || zEquals) {
                    c6994qI.P(453677959);
                    c6994qI.P(-1925027236);
                    boolean zC = ((i11 & 14) == 4 || ((i11 & 8) != 0 && c6994qI.C(interfaceC5482a))) | c6994qI.c(zEquals);
                    Object objA2 = c6994qI.A();
                    if (zC || objA2 == c0912a) {
                        objA2 = new p308oi.a() { // from class: pc.w
                            @Override // p308oi.a
                            public final Object invoke() {
                                O.k(O.f65263a, interfaceC5482a.a(), 0, zEquals, 2);
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    aVarC = C1059s.c((p308oi.a) objA2, c6994qI);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(453898493);
                    c6994qI.Y(false);
                    F f13 = (F) interfaceC5482a;
                    F f14 = z12 ? f13 : null;
                    aVarC = n.a(O.e(f13.f65217d, f14 != null ? f14.f65222i : null));
                }
                s.a aVar = s.a.f25535a;
                float f15 = b.f67343m;
                p135g3.j.a(L.b(H.a(t.b(B.f(aVar, (2 * f15) + f10), f15), b.f67342k), aVarC), 0, 0, i.c(701371606, true, new C5721z(f10, z10, interfaceC5482a, f11, num), c6994qI), c6994qI, 3072, 6);
                c6994qI.Y(false);
            } else {
                c6994qI.P(456818693);
                C5709m.a(c6994qI, 0);
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: pc.x
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    float f16 = f10;
                    boolean z13 = z10;
                    A.a(interfaceC5482a, f16, z13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
