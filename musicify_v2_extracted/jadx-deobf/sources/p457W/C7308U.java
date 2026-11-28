package p457W;

import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p047C3.C0514b;
import p048C4.C0558f;
import p116F7.C1323f;
import p151H0.C1853i;
import p234L0.InterfaceC3413f;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p757m1.C20479K0;
import p757m1.C20483M0;
import p757m1.InterfaceC20485N0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23824m;

/* JADX INFO: renamed from: W.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7308U {
    /* JADX INFO: renamed from: a */
    public static final void m9769a(final InterfaceC23824m interfaceC23824m, final InterfaceC4280i interfaceC4280i, final C7325f0 c7325f0, final InterfaceC7309V interfaceC7309V, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1055276397);
        int i11 = (c25613qMo31819i.mo31797C(interfaceC23824m) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16) | (c25613qMo31819i.mo31809O(c7325f0) ? 256 : 128) | (c25613qMo31819i.mo31809O(interfaceC7309V) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 1171) != 1170)) {
            final InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(interfaceC23824m, c25613qMo31819i);
            C0514b.m945c(C1853i.m3073c(-933153643, true, new InterfaceC21238q() { // from class: W.O
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC4280i interfaceC4280iMo6436d1;
                    InterfaceC3413f interfaceC3413f = (InterfaceC3413f) obj;
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj2;
                    ((Integer) obj3).getClass();
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                    if (objMo31795A == c26305a) {
                        objMo31795A = new C7290H(interfaceC3413f, new C1323f(interfaceC25623t0M1095j, 2));
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    final C7290H c7290h = (C7290H) objMo31795A;
                    Object objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (objMo31795A2 == c26305a) {
                        objMo31795A2 = new C20483M0(new C7300M(c7290h));
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    final C20483M0 c20483m0 = (C20483M0) objMo31795A2;
                    final C7325f0 c7325f1 = c7325f0;
                    if (c7325f1 != null) {
                        interfaceC25604n2.mo31810P(1743490539);
                        final InterfaceC7289G0 interfaceC7289G0 = c7325f1.f24813a;
                        if (interfaceC7289G0 == null) {
                            interfaceC25604n2.mo31810P(887527095);
                            interfaceC7289G0 = C7291H0.f24730a;
                            if (interfaceC7289G0 != null) {
                                interfaceC25604n2.mo31810P(1345554384);
                                interfaceC25604n2.mo31804J();
                            } else {
                                interfaceC25604n2.mo31810P(1345603457);
                                View view = (View) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30413f);
                                boolean zMo31809O = interfaceC25604n2.mo31809O(view);
                                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A3 == c26305a) {
                                    Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                                    objMo31795A3 = tag instanceof InterfaceC7289G0 ? (InterfaceC7289G0) tag : null;
                                    if (objMo31795A3 == null) {
                                        objMo31795A3 = new ViewOnAttachStateChangeListenerC7314a(view);
                                        view.setTag(R.id.compose_prefetch_scheduler, objMo31795A3);
                                    }
                                    interfaceC25604n2.mo31830t(objMo31795A3);
                                }
                                interfaceC25604n2.mo31804J();
                                interfaceC7289G0 = (InterfaceC7289G0) objMo31795A3;
                            }
                        } else {
                            interfaceC25604n2.mo31810P(887526010);
                        }
                        interfaceC25604n2.mo31804J();
                        Object[] objArr = {c7325f1, c7290h, c20483m0, interfaceC7289G0};
                        boolean zMo31809O2 = interfaceC25604n2.mo31809O(c7325f1) | interfaceC25604n2.mo31797C(c7290h) | interfaceC25604n2.mo31797C(c20483m0) | interfaceC25604n2.mo31797C(interfaceC7289G0);
                        Object objMo31795A4 = interfaceC25604n2.mo31795A();
                        if (zMo31809O2 || objMo31795A4 == c26305a) {
                            objMo31795A4 = new InterfaceC21233l() { // from class: W.Q
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj4) {
                                    C7283D0 c7283d0 = new C7283D0(c7290h, c20483m0, interfaceC7289G0);
                                    C7325f0 c7325f2 = c7325f1;
                                    c7325f2.f24816d = c7283d0;
                                    return new C7307T(c7325f2);
                                }
                            };
                            interfaceC25604n2.mo31830t(objMo31795A4);
                        }
                        C25555V.m31751d(objArr, (InterfaceC21233l) objMo31795A4, interfaceC25604n2);
                    } else {
                        interfaceC25604n2.mo31810P(1737291469);
                    }
                    interfaceC25604n2.mo31804J();
                    int i12 = C7327g0.f24826a;
                    InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
                    if (c7325f1 != null && (interfaceC4280iMo6436d1 = interfaceC4280i2.mo6436d1(new C7299L0(c7325f1))) != null) {
                        interfaceC4280i2 = interfaceC4280iMo6436d1;
                    }
                    boolean zMo31809O3 = interfaceC25604n2.mo31809O(c7290h);
                    final InterfaceC7309V interfaceC7309V2 = interfaceC7309V;
                    boolean zMo31809O4 = zMo31809O3 | interfaceC25604n2.mo31809O(interfaceC7309V2);
                    Object objMo31795A5 = interfaceC25604n2.mo31795A();
                    if (zMo31809O4 || objMo31795A5 == c26305a) {
                        objMo31795A5 = new InterfaceC21237p() { // from class: W.S
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj4, Object obj5) {
                                return interfaceC7309V2.mo8792a(new C7311X(c7290h, (InterfaceC20485N0) obj4), ((C4287a) obj5).f14574a);
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A5);
                    }
                    C20479K0.m27023b(c20483m0, interfaceC4280i2, (InterfaceC21237p) objMo31795A5, interfaceC25604n2, 8);
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613qMo31819i, 6);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4280i, c7325f0, interfaceC7309V, i10) { // from class: W.P

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i f24754b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C7325f0 f24755c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC7309V f24756d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C7325f0 c7325f1 = this.f24755c;
                    InterfaceC7309V interfaceC7309V2 = this.f24756d;
                    C7308U.m9769a(this.f24753a, this.f24754b, c7325f1, interfaceC7309V2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
