package p196J4;

import android.os.Binder;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import p003A3.C0051f;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p112F3.C1255m;
import p118F9.C1362h;
import p195J3.C2499g;
import p195J3.C2509l;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p533Zf.C8295o;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceFutureC8297q;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC2820z1 extends InterfaceC2764q.a {

    /* JADX INFO: renamed from: f */
    public final WeakReference<C2694e1> f9260f;

    /* JADX INFO: renamed from: g */
    public int f9261g;

    /* JADX INFO: renamed from: J4.z1$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T extends C2694e1> {
        /* JADX INFO: renamed from: f */
        void mo3987f(T t9);
    }

    public BinderC2820z1(C2694e1 c2694e1) {
        attachInterface(this, "androidx.media3.session.IMediaController");
        this.f9260f = new WeakReference<>(c2694e1);
        this.f9261g = -1;
    }

    /* JADX INFO: renamed from: A */
    public final <T extends C2694e1> void m4668A(a<T> aVar) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C2694e1 c2694e1 = this.f9260f.get();
            if (c2694e1 == null) {
                return;
            }
            C0519d0.m974S(c2694e1.mo4350t0().f8089e, new RunnableC2790u1(c2694e1, aVar));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: B */
    public final void mo4568B() {
        m4668A(new C2802w1());
    }

    @Override // p196J4.InterfaceC2764q
    @Deprecated
    /* JADX INFO: renamed from: C3 */
    public final void mo4569C3(int i10, Bundle bundle, boolean z10) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(C2745m4.a.f8926d, z10);
        bundle2.putBoolean(C2745m4.a.f8927e, true);
        mo4576Q2(i10, bundle, bundle2);
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: G */
    public final void mo4570G(final int i10, List<Bundle> list) {
        if (list == null || this.f9261g == -1) {
            return;
        }
        try {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            for (int i11 = 0; i11 < list.size(); i11++) {
                Bundle bundle = list.get(i11);
                bundle.getClass();
                aVar.m9111c(C2698f.m4361i(this.f9261g, bundle));
            }
            final C6809l0 c6809l0M9128g = aVar.m9128g();
            m4668A(new a() { // from class: J4.s1
                @Override // p196J4.BinderC2820z1.a
                /* JADX INFO: renamed from: f */
                public final void mo3987f(C2694e1 c2694e1) {
                    if (c2694e1.mo4184k()) {
                        C6809l0 c6809l0 = c2694e1.f8612u;
                        C6809l0 c6809l1 = c2694e1.f8613v;
                        C6809l0 c6809l2 = c6809l0M9128g;
                        c2694e1.f8610s = AbstractC6765E.m9125y(c6809l2);
                        C6809l0 c6809l0M4327L0 = C2694e1.m4327L0(c2694e1.f8611t, c6809l2, c2694e1.f8614w, c2694e1.f8617z, c2694e1.f8591I);
                        c2694e1.f8612u = c6809l0M4327L0;
                        c2694e1.f8613v = C2694e1.m4326K0(c6809l0M4327L0, c6809l2, c2694e1.f8591I, c2694e1.f8614w, c2694e1.f8617z, c2694e1.m4354x0());
                        c2694e1.mo4350t0().m4123n0(new InterfaceC0540o(!c2694e1.f8613v.equals(c6809l1), !c2694e1.f8612u.equals(c6809l0), i10) { // from class: J4.J

                            /* JADX INFO: renamed from: b */
                            public final /* synthetic */ boolean f8237b;

                            /* JADX INFO: renamed from: c */
                            public final /* synthetic */ int f8238c;

                            {
                                this.f8237b = z;
                                this.f8238c = i;
                            }

                            @Override // p047C3.InterfaceC0540o
                            public final void accept(Object obj) {
                                C2544B.a aVar2 = (C2544B.a) obj;
                                C2694e1 c2694e2 = this.f8236a;
                                aVar2.getClass();
                                C8295o c8295oM4139m = C2544B.a.m4139m();
                                if (this.f8237b) {
                                    aVar2.mo4141j();
                                }
                                c8295oM4139m.mo8594o(new RunnableC2609O(c2694e2, c8295oM4139m, this.f8238c), EnumC8288h.INSTANCE);
                            }
                        });
                    }
                }
            });
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for CommandButton", e10);
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: J2 */
    public final void mo4571J2(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            m4668A(new C2499g(InterfaceC25705F.a.m32076b(bundle), 2));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for Commands", e10);
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: L1 */
    public final void mo4572L1(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            m4669j1(i10, C2799v4.m4653a(bundle));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for SessionResult", e10);
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: M2 */
    public final void mo4573M2(int i10, Bundle bundle) {
        int i11;
        if (bundle == null || (i11 = this.f9261g) == -1) {
            return;
        }
        try {
            m4668A(new C2575H0(C2793u4.m4650b(i11, bundle)));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for SessionPositionInfo", e10);
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: O2 */
    public final void mo4574O2(int i10, final int i11, Bundle bundle, final String str) {
        final AbstractServiceC2541A1.a aVarM4058a;
        if (TextUtils.isEmpty(str)) {
            C0550x.m1062g("onChildrenChanged(): Ignoring empty parentId");
            return;
        }
        if (i11 < 0) {
            C0051f.m134f(i11, "onChildrenChanged(): Ignoring negative itemCount: ");
            return;
        }
        if (bundle == null) {
            aVarM4058a = null;
        } else {
            try {
                aVarM4058a = AbstractServiceC2541A1.a.m4058a(bundle);
            } catch (RuntimeException e10) {
                C0550x.m1063h("Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        m4668A(new a() { // from class: J4.x1
            @Override // p196J4.BinderC2820z1.a
            /* JADX INFO: renamed from: f */
            public final void mo3987f(C2694e1 c2694e1) {
                C2812y c2812y = (C2812y) c2694e1;
                if (c2812y.mo4184k()) {
                    C1362h c1362h = new C1362h(c2812y, str, i11, aVarM4058a);
                    C2806x c2806x = c2812y.f9236J;
                    C2806x.a aVar = (C2806x.a) c2806x.f8088d;
                    if (aVar != null) {
                        C0519d0.m974S(c2806x.f8089e, new RunnableC2794v(c1362h, 0, aVar));
                    }
                }
            }
        });
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: P2 */
    public final void mo4575P2(final int i10, Bundle bundle, final Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            C0550x.m1062g("Ignoring custom command with null args.");
            return;
        }
        try {
            final C2775r4 c2775r4M4613a = C2775r4.m4613a(bundle);
            m4668A(new a() { // from class: J4.y1
                @Override // p196J4.BinderC2820z1.a
                /* JADX INFO: renamed from: f */
                public final void mo3987f(C2694e1 c2694e1) {
                    if (c2694e1.mo4184k()) {
                        C2544B c2544bMo4350t0 = c2694e1.mo4350t0();
                        C2775r4 c2775r4 = c2775r4M4613a;
                        c2544bMo4350t0.getClass();
                        C1255m.m2211y(Looper.myLooper() == c2544bMo4350t0.f8089e.getLooper());
                        InterfaceFutureC8297q<C2799v4> interfaceFutureC8297qMo4140i = c2544bMo4350t0.f8088d.mo4140i(c2694e1.mo4350t0(), c2775r4, bundle2);
                        C1255m.m2207u(interfaceFutureC8297qMo4140i, "ControllerCallback#onCustomCommand() must not return null");
                        int i11 = i10;
                        c2694e1.getClass();
                        interfaceFutureC8297qMo4140i.mo8594o(new RunnableC2609O(c2694e1, interfaceFutureC8297qMo4140i, i11), EnumC8288h.INSTANCE);
                    }
                }
            });
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for SessionCommand", e10);
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: Q2 */
    public final void mo4576Q2(int i10, Bundle bundle, Bundle bundle2) {
        int i11;
        if (bundle == null || bundle2 == null || (i11 = this.f9261g) == -1) {
            return;
        }
        try {
            final C2745m4 c2745m4M4499r = C2745m4.m4499r(i11, bundle);
            try {
                final C2745m4.a aVar = new C2745m4.a(bundle2.getBoolean(C2745m4.a.f8926d, false), bundle2.getBoolean(C2745m4.a.f8927e, false));
                m4668A(new a() { // from class: J4.t1
                    @Override // p196J4.BinderC2820z1.a
                    /* JADX INFO: renamed from: f */
                    public final void mo3987f(C2694e1 c2694e1) {
                        c2694e1.m4333F0(c2745m4M4499r, aVar);
                    }
                });
            } catch (RuntimeException e10) {
                C0550x.m1063h("Ignoring malformed Bundle for BundlingExclusions", e10);
            }
        } catch (RuntimeException e11) {
            C0550x.m1063h("Ignoring malformed Bundle for PlayerInfo", e11);
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: R0 */
    public final void mo4577R0(final int i10, List<Bundle> list) {
        if (list == null || this.f9261g == -1) {
            return;
        }
        try {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar = new AbstractC6765E.a();
            for (int i11 = 0; i11 < list.size(); i11++) {
                Bundle bundle = list.get(i11);
                bundle.getClass();
                aVar.m9111c(C2698f.m4361i(this.f9261g, bundle));
            }
            final C6809l0 c6809l0M9128g = aVar.m9128g();
            m4668A(new a() { // from class: J4.q1
                @Override // p196J4.BinderC2820z1.a
                /* JADX INFO: renamed from: f */
                public final void mo3987f(C2694e1 c2694e1) {
                    if (c2694e1.mo4184k()) {
                        C6809l0 c6809l0 = c2694e1.f8612u;
                        C6809l0 c6809l1 = c2694e1.f8613v;
                        C6809l0 c6809l2 = c6809l0M9128g;
                        c2694e1.f8611t = AbstractC6765E.m9125y(c6809l2);
                        C6809l0 c6809l0M4327L0 = C2694e1.m4327L0(c6809l2, c2694e1.f8610s, c2694e1.f8614w, c2694e1.f8617z, c2694e1.f8591I);
                        c2694e1.f8612u = c6809l0M4327L0;
                        c2694e1.f8613v = C2694e1.m4326K0(c6809l0M4327L0, c2694e1.f8610s, c2694e1.f8591I, c2694e1.f8614w, c2694e1.f8617z, c2694e1.m4354x0());
                        c2694e1.mo4350t0().m4123n0(new InterfaceC0540o(!c2694e1.f8613v.equals(c6809l1), !c2694e1.f8612u.equals(c6809l0), i10) { // from class: J4.G

                            /* JADX INFO: renamed from: b */
                            public final /* synthetic */ boolean f8155b;

                            /* JADX INFO: renamed from: c */
                            public final /* synthetic */ int f8156c;

                            {
                                this.f8155b = z;
                                this.f8156c = i;
                            }

                            @Override // p047C3.InterfaceC0540o
                            public final void accept(Object obj) {
                                C2544B.a aVar2 = (C2544B.a) obj;
                                C2694e1 c2694e2 = this.f8154a;
                                aVar2.getClass();
                                C8295o c8295oM4139m = C2544B.a.m4139m();
                                if (this.f8155b) {
                                    aVar2.mo4141j();
                                }
                                c8295oM4139m.mo8594o(new RunnableC2609O(c2694e2, c8295oM4139m, this.f8156c), EnumC8288h.INSTANCE);
                            }
                        });
                    }
                }
            });
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for CommandButton", e10);
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: W0 */
    public final void mo4578W0(int i10, Bundle bundle) {
        int i11;
        if (bundle == null || (i11 = this.f9261g) == -1) {
            return;
        }
        try {
            m4669j1(i10, C2788u.m4645a(i11, bundle));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Ignoring malformed Bundle for LibraryResult", e10);
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: Y2 */
    public final void mo4579Y2(int i10, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            try {
                m4668A(new C2614P(C2781s4.m4616a(bundle), InterfaceC25705F.a.m32076b(bundle2)));
            } catch (RuntimeException e10) {
                C0550x.m1063h("Ignoring malformed Bundle for Commands", e10);
            }
        } catch (RuntimeException e11) {
            C0550x.m1063h("Ignoring malformed Bundle for SessionCommands", e11);
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final <T> void m4669j1(int i10, T t9) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            C2694e1 c2694e1 = this.f9260f.get();
            if (c2694e1 == null) {
                return;
            }
            c2694e1.f8593b.m4609d(i10, t9);
            c2694e1.mo4350t0().m4126p0(new RunnableC2639U0(i10, 0, c2694e1));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: o0 */
    public final void mo4580o0(int i10, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            C2740m c2740mM4497a = C2740m.m4497a(bundle);
            this.f9261g = c2740mM4497a.f8831b;
            m4668A(new C2570G0(c2740mM4497a, 1));
        } catch (RuntimeException e10) {
            C0550x.m1063h("Malformed Bundle for ConnectionResult. Disconnected from the session.", e10);
            mo4568B();
        }
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: t3 */
    public final void mo4581t3(int i10, int i11, Bundle bundle, String str) throws RuntimeException {
        AbstractServiceC2541A1.a aVarM4058a;
        if (TextUtils.isEmpty(str)) {
            C0550x.m1062g("onSearchResultChanged(): Ignoring empty query");
            return;
        }
        if (i11 < 0) {
            C0051f.m134f(i11, "onSearchResultChanged(): Ignoring negative itemCount: ");
            return;
        }
        if (bundle == null) {
            aVarM4058a = null;
        } else {
            try {
                aVarM4058a = AbstractServiceC2541A1.a.m4058a(bundle);
            } catch (RuntimeException e10) {
                C0550x.m1063h("Ignoring malformed Bundle for LibraryParams", e10);
                return;
            }
        }
        m4668A(new C2579I(str, i11, aVarM4058a));
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: w */
    public final void mo4582w(int i10) {
        m4668A(new C2509l());
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: y */
    public final void mo4583y(int i10, final int i11, final int i12) {
        m4668A(new a() { // from class: J4.v1
            @Override // p196J4.BinderC2820z1.a
            /* JADX INFO: renamed from: f */
            public final void mo3987f(C2694e1 c2694e1) {
                c2694e1.m4334G0(i11, i12);
            }
        });
    }

    @Override // p196J4.InterfaceC2764q
    /* JADX INFO: renamed from: z3 */
    public final void mo4584z3(int i10, Bundle bundle) {
        Bundle bundleM1000n = C0519d0.m1000n(bundle);
        if (bundleM1000n == null) {
            C0550x.m1062g("Ignoring null Bundle for extras");
        } else {
            m4668A(new C2638U(bundleM1000n));
        }
    }
}
