package p817pc;

import android.content.Context;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20609F;
import mc.C20618O;
import mc.InterfaceC20626a;
import p048C4.C0558f;
import p089E1.C0984s;
import p151H0.C1853i;
import p295O1.C4292f;
import p295O1.C4294h;
import p388Sa.C5804i;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p500Y2.InterfaceC7896a;
import p542a3.C8401n;
import p651g3.C18637B;
import p651g3.C18660t;
import p651g3.C18665y;
import p797oc.C21181b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21620v {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m28293a(final InterfaceC20626a entity, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC7896a interfaceC7896aM1701c;
        float f10 = C21181b.f69032z;
        C19981l.m26525g(entity, "entity");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-892900821);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(entity) : c25613qMo31819i.mo31797C(entity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            float f11 = ((Context) c25613qMo31819i.mo31835y(C7607j.f25862b)).getResources().getConfiguration().fontScale;
            boolean z10 = C4292f.m6471a(C4294h.m6477c(((C4294h) c25613qMo31819i.mo31835y(C7607j.f25861a)).f14582a), C21181b.f69015i) <= 0;
            double d10 = f11;
            if (d10 < 1.5d || !z10) {
                if (d10 > 1.15d && z10) {
                    f10 = C21181b.f69030x;
                } else if (d10 > 1.15d) {
                    f10 = C21181b.f69031y;
                }
            }
            C20618O.f66915a.getClass();
            boolean z11 = ((Boolean) C0558f.m1089c(C20618O.f66927m, c25613qMo31819i).getValue()).booleanValue() && entity.isActive();
            boolean z12 = entity instanceof C20609F;
            C20609F c20609f = z12 ? (C20609F) entity : null;
            Integer num = c20609f != null ? c20609f.f66873h : null;
            final boolean zEquals = num != null ? num.equals(2) : false;
            boolean zEquals2 = num != null ? num.equals(1) : false;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z11) {
                c25613qMo31819i.mo31810P(1614067478);
                c25613qMo31819i.mo31810P(-779216779);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = new C5804i(5);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                interfaceC7896aM1701c = C0984s.m1701c((InterfaceC21222a) objMo31795A, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else if (num == null || zEquals2 || zEquals) {
                c25613qMo31819i.mo31810P(1614295917);
                c25613qMo31819i.mo31810P(-779209410);
                boolean zMo31813c = ((i11 & 14) == 4 || ((i11 & 8) != 0 && c25613qMo31819i.mo31797C(entity))) | c25613qMo31819i.mo31813c(zEquals);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31813c || objMo31795A2 == c26305a) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: pc.p
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            InterfaceC20626a interfaceC20626a = entity;
                            interfaceC20626a.getClass();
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
                c25613qMo31819i.mo31810P(1614507182);
                c25613qMo31819i.m31917Y(false);
                C20609F c20609f2 = (C20609F) entity;
                C20609F c20609f3 = z12 ? c20609f2 : null;
                interfaceC7896aM1701c = C8401n.m10906a(C20618O.m27176e(c20609f2.f66869d, c20609f3 != null ? c20609f3.f66874i : null));
            }
            InterfaceC7616s interfaceC7616sM24774g = C18637B.m24774g(C18637B.m24770c(InterfaceC7616s.a.f25880a));
            float f12 = C21181b.f69019m;
            C18665y.m24791a(C18660t.m24789d(interfaceC7616sM24774g, f12, 0.0f, f12, 0.0f, 10), 0, 0, C1853i.m3073c(-46727609, true, new C21619u(interfaceC7896aM1701c, f10, entity, f11), c25613qMo31819i), c25613qMo31819i, 3072, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: pc.q
                {
                    float f13 = C21181b.f69006a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    float f13 = C21181b.f69006a;
                    C21620v.m28293a(entity, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
