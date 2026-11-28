package p389Sb;

import com.apple.android.music.common.views.DancingProgressBar;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p195J3.C2448C;
import p294O0.InterfaceC4280i;
import p343Q7.C4743b;
import p358R1.C4926e;
import p377S.C5589f1;
import p388Sa.C5782T;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5907M0 {
    /* JADX INFO: renamed from: a */
    public static final void m8340a(final long j10, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(751196849);
        int i11 = (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(InterfaceC4280i.a.f14547a, C5886J0.f19837a);
            c25613qMo31819i.mo31810P(-431721374);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C4743b(2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            Object objM3855d = C2448C.m3855d(-431714255, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = new C5782T(1);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objM3855d;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-431719324);
            boolean z10 = (i11 & 14) == 4;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: Sb.K0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        DancingProgressBar view = (DancingProgressBar) obj;
                        C19981l.m26525g(view, "view");
                        view.setBarColor(C1255m.m2187L(j10));
                        if (!view.f43462j) {
                            view.m16121b();
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C4926e.m7170a(interfaceC21233l, interfaceC4280iM8203n, null, interfaceC21233l2, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, 3126, 4);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, i10) { // from class: Sb.L0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ long f19864a;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C5907M0.m8340a(this.f19864a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
