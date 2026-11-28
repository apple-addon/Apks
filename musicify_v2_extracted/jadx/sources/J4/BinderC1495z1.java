package J4;

import C3.C1005x;
import C3.InterfaceC0997o;
import J3.C1338g;
import J3.C1348l;
import android.os.Binder;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: J4.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1495z1 extends InterfaceC1449q.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference<C1391e1> f9149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9150g;

    /* JADX INFO: renamed from: J4.z1$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T extends C1391e1> {
        void f(T t9);
    }

    public BinderC1495z1(C1391e1 c1391e1) {
        attachInterface(this, "androidx.media3.session.IMediaController");
        this.f9149f = new WeakReference<>(c1391e1);
        this.f9150g = -1;
    }

    public final <T extends C1391e1> void A(a<T> aVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C1391e1 c1391e1 = this.f9149f.get();
            if (c1391e1 == null) {
                return;
            }
            C3.d0.S(c1391e1.t0().f7998e, new RunnableC1470u1(c1391e1, aVar));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // J4.InterfaceC1449q
    public final void B() {
        A(new C1480w1());
    }

    @Override // J4.InterfaceC1449q
    @Deprecated
    public final void C3(int i10, Bundle bundle, boolean z10) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(m4.a.f8822d, z10);
        bundle2.putBoolean(m4.a.f8823e, true);
        Q2(i10, bundle, bundle2);
    }

    @Override // J4.InterfaceC1449q
    public final void G(final int i10, List<Bundle> list) {
        if (list == null || this.f9150g == -1) {
            return;
        }
        try {
            Uf.E.b bVar = Uf.E.f22670b;
            Uf.E.a aVar = new Uf.E.a();
            for (int i11 = 0; i11 < list.size(); i11++) {
                Bundle bundle = list.get(i11);
                bundle.getClass();
                aVar.c(C1394f.i(this.f9150g, bundle));
            }
            final Uf.l0 l0VarG = aVar.g();
            A(new a() { // from class: J4.s1
                @Override // J4.BinderC1495z1.a
                public final void f(C1391e1 c1391e1) {
                    if (c1391e1.k()) {
                        Uf.l0 l0Var = c1391e1.f8516u;
                        Uf.l0 l0Var2 = c1391e1.f8517v;
                        Uf.l0 l0Var3 = l0VarG;
                        c1391e1.f8514s = Uf.E.y(l0Var3);
                        Uf.l0 l0VarL0 = C1391e1.L0(c1391e1.f8515t, l0Var3, c1391e1.w, c1391e1.f8520z, c1391e1.f8496I);
                        c1391e1.f8516u = l0VarL0;
                        c1391e1.f8517v = C1391e1.K0(l0VarL0, l0Var3, c1391e1.f8496I, c1391e1.w, c1391e1.f8520z, c1391e1.x0());
                        c1391e1.t0().n0(new InterfaceC0997o(!c1391e1.f8517v.equals(l0Var2), !c1391e1.f8516u.equals(l0Var), i10) { // from class: J4.J

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ boolean f8144b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final /* synthetic */ int f8145c;

                            {
                                this.f8144b = z;
                                this.f8145c = i;
                            }

                            @Override // C3.InterfaceC0997o
                            public final void accept(Object obj) {
                                B.a aVar2 = (B.a) obj;
                                C1391e1 c1391e2 = this.f8143a;
                                aVar2.getClass();
                                Zf.o oVarM = B.a.m();
                                if (this.f8144b) {
                                    aVar2.j();
                                }
                                oVarM.o(new O(c1391e2, oVarM, this.f8145c), Zf.h.INSTANCE);
                            }
                        });
                    }
                }
            });
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for CommandButton", e10);
        }
    }

    @Override // J4.InterfaceC1449q
    public final void J2(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            A(new C1338g(z3.F.a.b(bundle), 2));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for Commands", e10);
        }
    }

    @Override // J4.InterfaceC1449q
    public final void L1(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            j1(i10, v4.a(bundle));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for SessionResult", e10);
        }
    }

    @Override // J4.InterfaceC1449q
    public final void M2(int i10, Bundle bundle) {
        int i11;
        if (bundle == null || (i11 = this.f9150g) == -1) {
            return;
        }
        try {
            A(new H0(u4.b(i11, bundle)));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for SessionPositionInfo", e10);
        }
    }

    @Override // J4.InterfaceC1449q
    public final void O2(int i10, final int i11, Bundle bundle, final String str) {
        final A1.a aVarA;
        if (TextUtils.isEmpty(str)) {
            C1005x.g("onChildrenChanged(): Ignoring empty parentId");
            return;
        }
        if (i11 < 0) {
            A3.f.f(i11, "onChildrenChanged(): Ignoring negative itemCount: ");
            return;
        }
        if (bundle == null) {
            aVarA = null;
        } else {
            try {
                aVarA = A1.a.a(bundle);
            } catch (RuntimeException e10) {
                C1005x.h("Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        A(new a() { // from class: J4.x1
            @Override // J4.BinderC1495z1.a
            public final void f(C1391e1 c1391e1) {
                C1488y c1488y = (C1488y) c1391e1;
                if (c1488y.k()) {
                    F9.h hVar = new F9.h(c1488y, str, i11, aVarA);
                    C1483x c1483x = c1488y.f9125J;
                    C1483x.a aVar = (C1483x.a) c1483x.f7997d;
                    if (aVar != null) {
                        C3.d0.S(c1483x.f7998e, new RunnableC1473v(hVar, 0, aVar));
                    }
                }
            }
        });
    }

    @Override // J4.InterfaceC1449q
    public final void P2(final int i10, Bundle bundle, final Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            C1005x.g("Ignoring custom command with null args.");
            return;
        }
        try {
            final r4 r4VarA = r4.a(bundle);
            A(new a() { // from class: J4.y1
                @Override // J4.BinderC1495z1.a
                public final void f(C1391e1 c1391e1) {
                    if (c1391e1.k()) {
                        B bT0 = c1391e1.t0();
                        r4 r4Var = r4VarA;
                        bT0.getClass();
                        F3.m.y(Looper.myLooper() == bT0.f7998e.getLooper());
                        Zf.q<v4> qVarI = bT0.f7997d.i(c1391e1.t0(), r4Var, bundle2);
                        F3.m.u(qVarI, "ControllerCallback#onCustomCommand() must not return null");
                        int i11 = i10;
                        c1391e1.getClass();
                        qVarI.o(new O(c1391e1, qVarI, i11), Zf.h.INSTANCE);
                    }
                }
            });
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for SessionCommand", e10);
        }
    }

    @Override // J4.InterfaceC1449q
    public final void Q2(int i10, Bundle bundle, Bundle bundle2) {
        int i11;
        if (bundle == null || bundle2 == null || (i11 = this.f9150g) == -1) {
            return;
        }
        try {
            final m4 m4VarR = m4.r(i11, bundle);
            try {
                final m4.a aVar = new m4.a(bundle2.getBoolean(m4.a.f8822d, false), bundle2.getBoolean(m4.a.f8823e, false));
                A(new a() { // from class: J4.t1
                    @Override // J4.BinderC1495z1.a
                    public final void f(C1391e1 c1391e1) {
                        c1391e1.F0(m4VarR, aVar);
                    }
                });
            } catch (RuntimeException e10) {
                C1005x.h("Ignoring malformed Bundle for BundlingExclusions", e10);
            }
        } catch (RuntimeException e11) {
            C1005x.h("Ignoring malformed Bundle for PlayerInfo", e11);
        }
    }

    @Override // J4.InterfaceC1449q
    public final void R0(final int i10, List<Bundle> list) {
        if (list == null || this.f9150g == -1) {
            return;
        }
        try {
            Uf.E.b bVar = Uf.E.f22670b;
            Uf.E.a aVar = new Uf.E.a();
            for (int i11 = 0; i11 < list.size(); i11++) {
                Bundle bundle = list.get(i11);
                bundle.getClass();
                aVar.c(C1394f.i(this.f9150g, bundle));
            }
            final Uf.l0 l0VarG = aVar.g();
            A(new a() { // from class: J4.q1
                @Override // J4.BinderC1495z1.a
                public final void f(C1391e1 c1391e1) {
                    if (c1391e1.k()) {
                        Uf.l0 l0Var = c1391e1.f8516u;
                        Uf.l0 l0Var2 = c1391e1.f8517v;
                        Uf.l0 l0Var3 = l0VarG;
                        c1391e1.f8515t = Uf.E.y(l0Var3);
                        Uf.l0 l0VarL0 = C1391e1.L0(l0Var3, c1391e1.f8514s, c1391e1.w, c1391e1.f8520z, c1391e1.f8496I);
                        c1391e1.f8516u = l0VarL0;
                        c1391e1.f8517v = C1391e1.K0(l0VarL0, c1391e1.f8514s, c1391e1.f8496I, c1391e1.w, c1391e1.f8520z, c1391e1.x0());
                        c1391e1.t0().n0(new InterfaceC0997o(!c1391e1.f8517v.equals(l0Var2), !c1391e1.f8516u.equals(l0Var), i10) { // from class: J4.G

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ boolean f8064b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final /* synthetic */ int f8065c;

                            {
                                this.f8064b = z;
                                this.f8065c = i;
                            }

                            @Override // C3.InterfaceC0997o
                            public final void accept(Object obj) {
                                B.a aVar2 = (B.a) obj;
                                C1391e1 c1391e2 = this.f8063a;
                                aVar2.getClass();
                                Zf.o oVarM = B.a.m();
                                if (this.f8064b) {
                                    aVar2.j();
                                }
                                oVarM.o(new O(c1391e2, oVarM, this.f8065c), Zf.h.INSTANCE);
                            }
                        });
                    }
                }
            });
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for CommandButton", e10);
        }
    }

    @Override // J4.InterfaceC1449q
    public final void W0(int i10, Bundle bundle) {
        int i11;
        if (bundle == null || (i11 = this.f9150g) == -1) {
            return;
        }
        try {
            j1(i10, C1468u.a(i11, bundle));
        } catch (RuntimeException e10) {
            C1005x.h("Ignoring malformed Bundle for LibraryResult", e10);
        }
    }

    @Override // J4.InterfaceC1449q
    public final void Y2(int i10, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            try {
                A(new P(s4.a(bundle), z3.F.a.b(bundle2)));
            } catch (RuntimeException e10) {
                C1005x.h("Ignoring malformed Bundle for Commands", e10);
            }
        } catch (RuntimeException e11) {
            C1005x.h("Ignoring malformed Bundle for SessionCommands", e11);
        }
    }

    public final <T> void j1(int i10, T t9) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C1391e1 c1391e1 = this.f9149f.get();
            if (c1391e1 == null) {
                return;
            }
            c1391e1.f8498b.d(i10, t9);
            c1391e1.t0().p0(new U0(i10, 0, c1391e1));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // J4.InterfaceC1449q
    public final void o0(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            C1429m c1429mA = C1429m.a(bundle);
            this.f9150g = c1429mA.f8730b;
            A(new G0(c1429mA, 1));
        } catch (RuntimeException e10) {
            C1005x.h("Malformed Bundle for ConnectionResult. Disconnected from the session.", e10);
            B();
        }
    }

    @Override // J4.InterfaceC1449q
    public final void t3(int i10, int i11, Bundle bundle, String str) throws RuntimeException {
        A1.a aVarA;
        if (TextUtils.isEmpty(str)) {
            C1005x.g("onSearchResultChanged(): Ignoring empty query");
            return;
        }
        if (i11 < 0) {
            A3.f.f(i11, "onSearchResultChanged(): Ignoring negative itemCount: ");
            return;
        }
        if (bundle == null) {
            aVarA = null;
        } else {
            try {
                aVarA = A1.a.a(bundle);
            } catch (RuntimeException e10) {
                C1005x.h("Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        A(new I(str, i11, aVarA));
    }

    @Override // J4.InterfaceC1449q
    public final void w(int i10) {
        A(new C1348l());
    }

    @Override // J4.InterfaceC1449q
    public final void y(int i10, final int i11, final int i12) {
        A(new a() { // from class: J4.v1
            @Override // J4.BinderC1495z1.a
            public final void f(C1391e1 c1391e1) {
                c1391e1.G0(i11, i12);
            }
        });
    }

    @Override // J4.InterfaceC1449q
    public final void z3(int i10, Bundle bundle) {
        Bundle bundleN = C3.d0.n(bundle);
        if (bundleN == null) {
            C1005x.g("Ignoring null Bundle for extras");
        } else {
            A(new U(bundleN));
        }
    }
}
