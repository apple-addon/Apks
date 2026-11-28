package p358R1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p398T0.C6228J;
import p398T0.C6229K;
import p398T0.C6247k;
import p398T0.InterfaceC6244h;
import p398T0.InterfaceC6254r;
import p398T0.InterfaceC6258v;
import p398T0.InterfaceC6262z;
import p419U0.C6544d;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C21008k;
import p786o1.C21010l;
import p786o1.InterfaceC21021q0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: R1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalFocusChangeListenerC4933l extends InterfaceC4280i.c implements InterfaceC6262z, ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: L */
    public View f16611L;

    /* JADX INFO: renamed from: M */
    public ViewTreeObserver f16612M;

    /* JADX INFO: renamed from: Q */
    public final a f16613Q = new a();

    /* JADX INFO: renamed from: T */
    public final b f16614T = new b();

    /* JADX INFO: renamed from: R1.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<InterfaceC6244h, Unit> {
        public a() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC6244h interfaceC6244h) {
            Rect rect;
            InterfaceC6244h interfaceC6244h2 = interfaceC6244h;
            ViewTreeObserverOnGlobalFocusChangeListenerC4933l viewTreeObserverOnGlobalFocusChangeListenerC4933l = ViewTreeObserverOnGlobalFocusChangeListenerC4933l.this;
            View viewM7175a = C4931j.m7175a(viewTreeObserverOnGlobalFocusChangeListenerC4933l);
            if (!viewM7175a.isFocused() && !viewM7175a.hasFocus()) {
                InterfaceC6254r focusOwner = C21008k.m27771h(viewTreeObserverOnGlobalFocusChangeListenerC4933l).getFocusOwner();
                View viewM27772a = C21010l.m27772a(viewTreeObserverOnGlobalFocusChangeListenerC4933l);
                Integer numM8552c = C6247k.m8552c(interfaceC6244h2.mo8545b());
                int[] iArr = new int[2];
                viewM27772a.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewM7175a.getLocationOnScreen(iArr2);
                C6544d c6544dMo8573q = focusOwner.mo8573q();
                if (c6544dMo8573q == null) {
                    rect = null;
                } else {
                    int i10 = (int) c6544dMo8573q.f22021a;
                    int i11 = iArr[0];
                    int i12 = iArr2[0];
                    int i13 = (int) c6544dMo8573q.f22022b;
                    int i14 = iArr[1];
                    int i15 = iArr2[1];
                    rect = new Rect((i10 + i11) - i12, (i13 + i14) - i15, (((int) c6544dMo8573q.f22023c) + i11) - i12, (((int) c6544dMo8573q.f22024d) + i14) - i15);
                }
                if (!C6247k.m8551b(viewM7175a, numM8552c, rect)) {
                    interfaceC6244h2.mo8544a();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: R1.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<InterfaceC6244h, Unit> {
        public b() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC6244h interfaceC6244h) {
            C4931j.m7175a(ViewTreeObserverOnGlobalFocusChangeListenerC4933l.this);
            return Unit.f64582a;
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        ViewTreeObserver viewTreeObserver = C21010l.m27772a(this).getViewTreeObserver();
        this.f16612M = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        ViewTreeObserver viewTreeObserver = this.f16612M;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.f16612M = null;
        C21010l.m27772a(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.f16611L = null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z10;
        if (C21008k.m27770g(this).f68137L == null) {
            return;
        }
        View viewM7175a = C4931j.m7175a(this);
        InterfaceC6254r focusOwner = C21008k.m27771h(this).getFocusOwner();
        InterfaceC21021q0 interfaceC21021q0M27771h = C21008k.m27771h(this);
        boolean z11 = true;
        if (view != null && !view.equals(interfaceC21021q0M27771h)) {
            ViewParent parent = view.getParent();
            while (true) {
                if (parent == null) {
                    z10 = false;
                    break;
                } else {
                    if (parent == viewM7175a.getParent()) {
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
        if (view2 != null && !view2.equals(interfaceC21021q0M27771h)) {
            ViewParent parent2 = view2.getParent();
            while (true) {
                if (parent2 == null) {
                    z11 = false;
                    break;
                } else if (parent2 == viewM7175a.getParent()) {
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
            this.f16611L = view2;
            return;
        }
        if (z11) {
            this.f16611L = view2;
            C6228J c6228jM7176r2 = m7176r2();
            if (c6228jM7176r2.mo8507H().mo8506e()) {
                return;
            }
            C6229K.m8521e(c6228jM7176r2);
            return;
        }
        if (!z10) {
            this.f16611L = null;
            return;
        }
        this.f16611L = null;
        if (m7176r2().mo8507H().mo8505a()) {
            focusOwner.mo8574r(8, false, false);
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final C6228J m7176r2() {
        if (!this.f14549a.f14548H) {
            C20115a.m26657b("visitLocalDescendants called on an unattached node");
        }
        InterfaceC4280i.c cVar = this.f14549a;
        if ((cVar.f14552d & 1024) != 0) {
            boolean z10 = false;
            for (InterfaceC4280i.c cVar2 = cVar.f14554f; cVar2 != null; cVar2 = cVar2.f14554f) {
                if ((cVar2.f14551c & 1024) != 0) {
                    InterfaceC4280i.c cVarM27765b = cVar2;
                    C0212c c0212c = null;
                    while (cVarM27765b != null) {
                        if (cVarM27765b instanceof C6228J) {
                            C6228J c6228j = (C6228J) cVarM27765b;
                            if (z10) {
                                return c6228j;
                            }
                            z10 = true;
                        } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                            int i10 = 0;
                            for (InterfaceC4280i.c cVar3 = ((AbstractC21012m) cVarM27765b).f68456M; cVar3 != null; cVar3 = cVar3.f14554f) {
                                if ((cVar3.f14551c & 1024) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        cVarM27765b = cVar3;
                                    } else {
                                        if (c0212c == null) {
                                            c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                        }
                                        if (cVarM27765b != null) {
                                            c0212c.m403e(cVarM27765b);
                                            cVarM27765b = null;
                                        }
                                        c0212c.m403e(cVar3);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        cVarM27765b = C21008k.m27765b(c0212c);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @Override // p398T0.InterfaceC6262z
    /* JADX INFO: renamed from: x1 */
    public final void mo7177x1(InterfaceC6258v interfaceC6258v) {
        interfaceC6258v.mo8583b(false);
        interfaceC6258v.mo8582a(this.f16613Q);
        interfaceC6258v.mo8584c(this.f16614T);
    }
}
