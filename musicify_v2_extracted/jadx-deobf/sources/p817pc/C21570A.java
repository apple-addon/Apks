package p817pc;

import android.content.Context;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import mc.C20609F;
import mc.C20618O;
import mc.InterfaceC20626a;
import p048C4.C0558f;
import p089E1.C0984s;
import p134G4.C1516L;
import p151H0.C1853i;
import p234L0.C3420m;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p500Y2.InterfaceC7896a;
import p520Z2.C8063H;
import p542a3.C8401n;
import p651g3.C18637B;
import p651g3.C18650j;
import p651g3.C18660t;
import p797oc.C21181b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: pc.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21570A {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m28265a(final InterfaceC20626a interfaceC20626a, final float f10, final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC7896a interfaceC7896aM1701c;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1799330489);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(interfaceC20626a) : c25613qMo31819i.mo31797C(interfaceC20626a) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C20618O.f66915a.getClass();
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(C20618O.f66927m, c25613qMo31819i);
            float f11 = ((Context) c25613qMo31819i.mo31835y(C7607j.f25862b)).getResources().getConfiguration().fontScale;
            if (interfaceC20626a != null) {
                c25613qMo31819i.mo31810P(453239836);
                boolean z11 = ((Boolean) interfaceC25623t0M1089c.getValue()).booleanValue() && interfaceC20626a.isActive();
                boolean z12 = interfaceC20626a instanceof C20609F;
                C20609F c20609f = z12 ? (C20609F) interfaceC20626a : null;
                Integer num = c20609f != null ? c20609f.f66873h : null;
                final boolean zEquals = num != null ? num.equals(2) : false;
                boolean zEquals2 = num != null ? num.equals(1) : false;
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (z11) {
                    c25613qMo31819i.mo31810P(453440592);
                    c25613qMo31819i.mo31810P(-1925034893);
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = new C3420m(7);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    interfaceC7896aM1701c = C0984s.m1701c((InterfaceC21222a) objMo31795A, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                } else if (num == null || zEquals2 || zEquals) {
                    c25613qMo31819i.mo31810P(453677959);
                    c25613qMo31819i.mo31810P(-1925027236);
                    boolean zMo31813c = ((i11 & 14) == 4 || ((i11 & 8) != 0 && c25613qMo31819i.mo31797C(interfaceC20626a))) | c25613qMo31819i.mo31813c(zEquals);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31813c || objMo31795A2 == c26305a) {
                        objMo31795A2 = new InterfaceC21222a() { // from class: pc.w
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                C20618O.m27182k(C20618O.f66915a, interfaceC20626a.mo27167a(), 0, zEquals, 2);
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    interfaceC7896aM1701c = C0984s.m1701c((InterfaceC21222a) objMo31795A2, c25613qMo31819i);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(453898493);
                    c25613qMo31819i.m31917Y(false);
                    C20609F c20609f2 = (C20609F) interfaceC20626a;
                    C20609F c20609f3 = z12 ? c20609f2 : null;
                    interfaceC7896aM1701c = C8401n.m10906a(C20618O.m27176e(c20609f2.f66869d, c20609f3 != null ? c20609f3.f66874i : null));
                }
                InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
                float f12 = C21181b.f69019m;
                C18650j.m24782a(C1516L.m2613b(C8063H.m10616a(C18660t.m24787b(C18637B.m24773f(aVar, (2 * f12) + f10), f12), C21181b.f69017k), interfaceC7896aM1701c), 0, 0, C1853i.m3073c(701371606, true, new C21624z(f10, z10, interfaceC20626a, f11, num), c25613qMo31819i), c25613qMo31819i, 3072, 6);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(456818693);
                C21611m.m28291a(c25613qMo31819i, 0);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: pc.x
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    float f13 = f10;
                    boolean z13 = z10;
                    C21570A.m28265a(interfaceC20626a, f13, z13, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
