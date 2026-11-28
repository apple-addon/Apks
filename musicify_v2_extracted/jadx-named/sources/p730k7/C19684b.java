package p730k7;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0309d;
import p129G.C1477b;
import p212K.C2962K0;
import p282N8.C3932d;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p388Sa.C5769F;
import p419U0.C6544d;
import p567b9.C9888i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19684b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m26267a(C19689g anchor, final C20704w c20704w, final C3932d c3932d, InterfaceC21222a onDismissed, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10) {
        C19689g c19689g;
        InterfaceC21222a interfaceC21222a;
        final InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(anchor, "anchor");
        C19981l.m26525g(onDismissed, "onDismissed");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(656812967);
        int i11 = i10 | (c25613qMo31819i.mo31809O(anchor) ? 4 : 2) | (c25613qMo31819i.mo31809O(c20704w) ? 32 : 16) | (c25613qMo31819i.mo31797C(c3932d) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onDismissed) ? 16384 : C16311C.ROLE_FLAG_EASY_TO_READ) | 196608;
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            c19689g = anchor;
            interfaceC21222a = onDismissed;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C6544d c6544d = (C6544d) anchor.f63492b.getValue();
            if (c6544d == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C0309d(anchor, c20704w, c3932d, onDismissed, i10, 1);
                    return;
                }
                return;
            }
            c19689g = anchor;
            interfaceC21222a = onDismissed;
            String str = C19688f.f63488a;
            c25613qMo31819i.mo31810P(-1222354616);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C5769F(4);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1222352871);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c3932d);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C2962K0(c3932d, 6);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C1477b.m2528b(c3932d, str, null, interfaceC21222a2, (InterfaceC21222a) objMo31795A2, null, c25613qMo31819i, ((i11 >> 9) & 14) | 3504, 32);
            c25613qMo31819i.mo31810P(-1222346857);
            boolean z10 = ((i11 & 14) == 4) | ((57344 & i11) == 16384);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C9888i(c19689g, 4, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            interfaceC4280i2 = aVar;
            C19691i.m26274a(c6544d, (InterfaceC21222a) objMo31795A3, c20704w, C4303q.m6520s(c25613qMo31819i, R.string.tooltip_classical_description_album), interfaceC4280i2, c25613qMo31819i, ((i11 << 3) & 896) | 24576, 0);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            final C19689g c19689g2 = c19689g;
            final InterfaceC21222a interfaceC21222a3 = interfaceC21222a;
            c25550s0M31919a1.f87827d = new InterfaceC21237p(c20704w, c3932d, interfaceC21222a3, interfaceC4280i2, i10) { // from class: k7.a

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C20704w f63483b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C3932d f63484c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f63485d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC4280i f63486e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(385);
                    C20704w c20704w2 = this.f63483b;
                    InterfaceC21222a interfaceC21222a4 = this.f63485d;
                    InterfaceC4280i interfaceC4280i3 = this.f63486e;
                    C19684b.m26267a(this.f63482a, c20704w2, this.f63484c, interfaceC21222a4, interfaceC4280i3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
