package p322pc;

import E1.C1059s;
import H0.i;
import O1.f;
import O1.h;
import Sa.C2135i;
import X2.j;
import X2.s;
import Y2.a;
import android.content.Context;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p005a3.n;
import p135g3.B;
import p135g3.t;
import p135g3.y;
import p263mc.F;
import p263mc.InterfaceC5482a;
import p263mc.O;
import p302oc.b;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: pc.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5717v {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final InterfaceC5482a entity, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        a aVarC;
        float f10 = b.f67355z;
        l.g(entity, "entity");
        C6994q c6994qI = interfaceC6988n.i(-892900821);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(entity) : c6994qI.C(entity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.d(f10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            float f11 = ((Context) c6994qI.y(j.f25517b)).getResources().getConfiguration().fontScale;
            boolean z10 = f.a(h.c(((h) c6994qI.y(j.f25516a)).f14399a), b.f67340i) <= 0;
            double d10 = f11;
            if (d10 < 1.5d || !z10) {
                if (d10 > 1.15d && z10) {
                    f10 = b.f67353x;
                } else if (d10 > 1.15d) {
                    f10 = b.f67354y;
                }
            }
            O.f65263a.getClass();
            boolean z11 = ((Boolean) C4.f.c(O.f65274m, c6994qI).getValue()).booleanValue() && entity.isActive();
            boolean z12 = entity instanceof F;
            F f12 = z12 ? (F) entity : null;
            Integer num = f12 != null ? f12.f65221h : null;
            final boolean zEquals = num != null ? num.equals(2) : false;
            boolean zEquals2 = num != null ? num.equals(1) : false;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z11) {
                c6994qI.P(1614067478);
                c6994qI.P(-779216779);
                Object objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = new C2135i(5);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                aVarC = C1059s.c((p308oi.a) objA, c6994qI);
                c6994qI.Y(false);
            } else if (num == null || zEquals2 || zEquals) {
                c6994qI.P(1614295917);
                c6994qI.P(-779209410);
                boolean zC = ((i11 & 14) == 4 || ((i11 & 8) != 0 && c6994qI.C(entity))) | c6994qI.c(zEquals);
                Object objA2 = c6994qI.A();
                if (zC || objA2 == c0912a) {
                    objA2 = new p308oi.a() { // from class: pc.p
                        @Override // p308oi.a
                        public final Object invoke() {
                            InterfaceC5482a interfaceC5482a = entity;
                            interfaceC5482a.getClass();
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
                c6994qI.P(1614507182);
                c6994qI.Y(false);
                F f13 = (F) entity;
                F f14 = z12 ? f13 : null;
                aVarC = n.a(O.e(f13.f65217d, f14 != null ? f14.f65222i : null));
            }
            s sVarG = B.g(B.c(s.a.f25535a));
            float f15 = b.f67343m;
            y.a(t.d(sVarG, f15, 0.0f, f15, 0.0f, 10), 0, 0, i.c(-46727609, true, new C5716u(aVarC, f10, entity, f11), c6994qI), c6994qI, 3072, 6);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: pc.q
                {
                    float f16 = b.f67331a;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    float f16 = b.f67331a;
                    C5717v.a(entity, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
