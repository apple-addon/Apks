package R1;

import T0.C2343k;
import T0.InterfaceC2340h;
import T0.J;
import T0.K;
import T0.v;
import T0.z;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import p291o1.AbstractC5575m;
import p291o1.C5571k;
import p291o1.C5573l;
import p291o1.q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends O0.i.c implements z, ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public View f16410L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ViewTreeObserver f16411M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final a f16412Q = new a();

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final b f16413T = new b();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<InterfaceC2340h, Unit> {
        public a() {
            super(1);
        }

        @Override // p308oi.l
        public final Unit invoke(InterfaceC2340h interfaceC2340h) {
            Rect rect;
            InterfaceC2340h interfaceC2340h2 = interfaceC2340h;
            l lVar = l.this;
            View viewA = j.a(lVar);
            if (!viewA.isFocused() && !viewA.hasFocus()) {
                T0.r focusOwner = C5571k.h(lVar).getFocusOwner();
                View viewA2 = C5573l.a(lVar);
                Integer numC = C2343k.c(interfaceC2340h2.b());
                int[] iArr = new int[2];
                viewA2.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewA.getLocationOnScreen(iArr2);
                U0.d dVarQ = focusOwner.q();
                if (dVarQ == null) {
                    rect = null;
                } else {
                    int i10 = (int) dVarQ.f21745a;
                    int i11 = iArr[0];
                    int i12 = iArr2[0];
                    int i13 = (int) dVarQ.f21746b;
                    int i14 = iArr[1];
                    int i15 = iArr2[1];
                    rect = new Rect((i10 + i11) - i12, (i13 + i14) - i15, (((int) dVarQ.f21747c) + i11) - i12, (((int) dVarQ.f21748d) + i14) - i15);
                }
                if (!C2343k.b(viewA, numC, rect)) {
                    interfaceC2340h2.a();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<InterfaceC2340h, Unit> {
        public b() {
            super(1);
        }

        @Override // p308oi.l
        public final Unit invoke(InterfaceC2340h interfaceC2340h) {
            j.a(l.this);
            return Unit.f62964a;
        }
    }

    @Override // O0.i.c
    public final void j2() {
        ViewTreeObserver viewTreeObserver = C5573l.a(this).getViewTreeObserver();
        this.f16411M = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // O0.i.c
    public final void k2() {
        ViewTreeObserver viewTreeObserver = this.f16411M;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.f16411M = null;
        C5573l.a(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.f16410L = null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z10;
        if (C5571k.g(this).f66468L == null) {
            return;
        }
        View viewA = j.a(this);
        T0.r focusOwner = C5571k.h(this).getFocusOwner();
        q0 q0VarH = C5571k.h(this);
        boolean z11 = true;
        if (view != null && !view.equals(q0VarH)) {
            ViewParent parent = view.getParent();
            while (true) {
                if (parent == null) {
                    z10 = false;
                    break;
                } else {
                    if (parent == viewA.getParent()) {
                        z10 = true;
                        break;
                    }
                    parent = parent.getParent();
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (view2 != null && !view2.equals(q0VarH)) {
            ViewParent parent2 = view2.getParent();
            while (true) {
                if (parent2 == null) {
                    z11 = false;
                    break;
                } else if (parent2 == viewA.getParent()) {
                    break;
                } else {
                    parent2 = parent2.getParent();
                }
            }
        } else {
            z11 = false;
            break;
        }
        if (z10 && z11) {
            this.f16410L = view2;
            return;
        }
        if (z11) {
            this.f16410L = view2;
            J jR2 = r2();
            if (jR2.H().e()) {
                return;
            }
            K.e(jR2);
            return;
        }
        if (!z10) {
            this.f16410L = null;
            return;
        }
        this.f16410L = null;
        if (r2().H().a()) {
            focusOwner.r(8, false, false);
        }
    }

    public final J r2() {
        if (!this.f14367a.f14366H) {
            p234l1.a.b("visitLocalDescendants called on an unattached node");
        }
        O0.i.c cVar = this.f14367a;
        if ((cVar.f14370d & 1024) != 0) {
            boolean z10 = false;
            for (O0.i.c cVar2 = cVar.f14372f; cVar2 != null; cVar2 = cVar2.f14372f) {
                if ((cVar2.f14369c & 1024) != 0) {
                    O0.i.c cVarB = cVar2;
                    B0.c cVar3 = null;
                    while (cVarB != null) {
                        if (cVarB instanceof J) {
                            J j10 = (J) cVarB;
                            if (z10) {
                                return j10;
                            }
                            z10 = true;
                        } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                            int i10 = 0;
                            for (O0.i.c cVar4 = ((AbstractC5575m) cVarB).f66782M; cVar4 != null; cVar4 = cVar4.f14372f) {
                                if ((cVar4.f14369c & 1024) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        cVarB = cVar4;
                                    } else {
                                        if (cVar3 == null) {
                                            cVar3 = new B0.c(0, new O0.i.c[16]);
                                        }
                                        if (cVarB != null) {
                                            cVar3.e(cVarB);
                                            cVarB = null;
                                        }
                                        cVar3.e(cVar4);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        cVarB = C5571k.b(cVar3);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @Override // T0.z
    public final void x1(v vVar) {
        vVar.b(false);
        vVar.a(this.f16412Q);
        vVar.c(this.f16413T);
    }
}
