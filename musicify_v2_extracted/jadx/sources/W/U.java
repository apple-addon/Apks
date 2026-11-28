package W;

import C3.C0984b;
import F7.C1127f;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import kotlin.Unit;
import p252m1.N0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {
    public static final void a(final p445vi.m mVar, final O0.i iVar, final C2640f0 c2640f0, final V v9, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(1055276397);
        int i11 = (c6994qI.C(mVar) ? 4 : 2) | i10 | (c6994qI.O(iVar) ? 32 : 16) | (c6994qI.O(c2640f0) ? 256 : 128) | (c6994qI.O(v9) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (c6994qI.s(i11 & 1, (i11 & 1171) != 1170)) {
            final InterfaceC7000t0 interfaceC7000t0J = C4.f.j(mVar, c6994qI);
            C0984b.c(H0.i.c(-933153643, true, new p308oi.q() { // from class: W.O
                @Override // p308oi.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    O0.i iVarD1;
                    L0.f fVar = (L0.f) obj;
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                    ((Integer) obj3).getClass();
                    Object objA = interfaceC6988n2.A();
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    if (objA == c0912a) {
                        objA = new H(fVar, new C1127f(interfaceC7000t0J, 2));
                        interfaceC6988n2.t(objA);
                    }
                    final H h3 = (H) objA;
                    Object objA2 = interfaceC6988n2.A();
                    if (objA2 == c0912a) {
                        objA2 = new p252m1.M0(new M(h3));
                        interfaceC6988n2.t(objA2);
                    }
                    final p252m1.M0 m10 = (p252m1.M0) objA2;
                    final C2640f0 c2640f1 = c2640f0;
                    if (c2640f1 != null) {
                        interfaceC6988n2.P(1743490539);
                        final G0 g10 = c2640f1.f24493a;
                        if (g10 == null) {
                            interfaceC6988n2.P(887527095);
                            g10 = H0.f24410a;
                            if (g10 != null) {
                                interfaceC6988n2.P(1345554384);
                                interfaceC6988n2.J();
                            } else {
                                interfaceC6988n2.P(1345603457);
                                View view = (View) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29976f);
                                boolean zO = interfaceC6988n2.O(view);
                                Object objA3 = interfaceC6988n2.A();
                                if (zO || objA3 == c0912a) {
                                    Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                                    objA3 = tag instanceof G0 ? (G0) tag : null;
                                    if (objA3 == null) {
                                        objA3 = new ViewOnAttachStateChangeListenerC2629a(view);
                                        view.setTag(R.id.compose_prefetch_scheduler, objA3);
                                    }
                                    interfaceC6988n2.t(objA3);
                                }
                                interfaceC6988n2.J();
                                g10 = (G0) objA3;
                            }
                        } else {
                            interfaceC6988n2.P(887526010);
                        }
                        interfaceC6988n2.J();
                        Object[] objArr = {c2640f1, h3, m10, g10};
                        boolean zO2 = interfaceC6988n2.O(c2640f1) | interfaceC6988n2.C(h3) | interfaceC6988n2.C(m10) | interfaceC6988n2.C(g10);
                        Object objA4 = interfaceC6988n2.A();
                        if (zO2 || objA4 == c0912a) {
                            objA4 = new p308oi.l() { // from class: W.Q
                                @Override // p308oi.l
                                public final Object invoke(Object obj4) {
                                    D0 d10 = new D0(h3, m10, g10);
                                    C2640f0 c2640f2 = c2640f1;
                                    c2640f2.f24496d = d10;
                                    return new T(c2640f2);
                                }
                            };
                            interfaceC6988n2.t(objA4);
                        }
                        p506z0.V.d(objArr, (p308oi.l) objA4, interfaceC6988n2);
                    } else {
                        interfaceC6988n2.P(1737291469);
                    }
                    interfaceC6988n2.J();
                    int i12 = C2642g0.f24506a;
                    O0.i iVar2 = iVar;
                    if (c2640f1 != null && (iVarD1 = iVar2.d1(new L0(c2640f1))) != null) {
                        iVar2 = iVarD1;
                    }
                    boolean zO3 = interfaceC6988n2.O(h3);
                    final V v10 = v9;
                    boolean zO4 = zO3 | interfaceC6988n2.O(v10);
                    Object objA5 = interfaceC6988n2.A();
                    if (zO4 || objA5 == c0912a) {
                        objA5 = new p308oi.p() { // from class: W.S
                            @Override // p308oi.p
                            public final Object invoke(Object obj4, Object obj5) {
                                return v10.a(new X(h3, (N0) obj4), ((O1.a) obj5).f14391a);
                            }
                        };
                        interfaceC6988n2.t(objA5);
                    }
                    p252m1.K0.b(m10, iVar2, (p308oi.p) objA5, interfaceC6988n2, 8);
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, 6);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(iVar, c2640f0, v9, i10) { // from class: W.P

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ O0.i f24434b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C2640f0 f24435c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ V f24436d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    C2640f0 c2640f1 = this.f24435c;
                    V v10 = this.f24436d;
                    U.a(this.f24433a, this.f24434b, c2640f1, v10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
