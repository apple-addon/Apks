package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@O4.S.b("dialog")
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LM9/l;", "LO4/S;", "Landroidx/navigation/fragment/b$a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l extends O4.S<androidx.navigation.fragment.b.a> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f12347h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.common.MainContentActivity f12348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.fragment.app.G f12349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashSet f12350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M9.k f12351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.LinkedHashMap f12352g;

    public l(com.apple.android.music.common.MainContentActivity r2, androidx.fragment.app.G r3) {
            r1 = this;
            java.lang.String r0 = "fragmentManager"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f12348c = r2
            r1.f12349d = r3
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.f12350e = r2
            M9.k r2 = new M9.k
            r2.<init>(r1)
            r1.f12351f = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.f12352g = r2
            return
    }

    @Override // O4.S
    public final O4.G a() {
            r1 = this;
            androidx.navigation.fragment.b$a r0 = new androidx.navigation.fragment.b$a
            r0.<init>(r1)
            return r0
    }

    @Override // O4.S
    public final void d(java.util.List<O4.C1808s> r4, O4.L r5, O4.S.a r6) {
            r3 = this;
            androidx.fragment.app.G r5 = r3.f12349d
            boolean r6 = r5.Q()
            if (r6 == 0) goto L9
            goto L5b
        L9:
            java.util.Iterator r4 = r4.iterator()
        Ld:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L5b
            java.lang.Object r6 = r4.next()
            O4.s r6 = (O4.C1808s) r6
            androidx.fragment.app.DialogFragment r0 = r3.k(r6)
            java.lang.String r1 = r6.f14725f
            r0.show(r5, r1)
            O4.U r0 = r3.b()
            Qj.l0 r0 = r0.f14702e
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = p042bi.v.m0(r0)
            O4.s r0 = (O4.C1808s) r0
            O4.U r1 = r3.b()
            Qj.l0 r1 = r1.f14703f
            Qj.j0 r1 = r1.f16135a
            java.lang.Object r1 = r1.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r1 = p042bi.v.T(r1, r0)
            O4.U r2 = r3.b()
            r2.i(r6)
            if (r0 == 0) goto Ld
            if (r1 != 0) goto Ld
            O4.U r6 = r3.b()
            r6.b(r0)
            goto Ld
        L5b:
            return
    }

    @Override // O4.S
    public final void e(O4.C1812w.a r4) {
            r3 = this;
            super.e(r4)
            Qj.l0 r4 = r4.f14702e
            Qj.j0 r4 = r4.f16135a
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r0 = r4.hasNext()
            androidx.fragment.app.G r1 = r3.f12349d
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r4.next()
            O4.s r0 = (O4.C1808s) r0
            java.lang.String r2 = r0.f14725f
            androidx.fragment.app.o r1 = r1.E(r2)
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
            if (r1 == 0) goto L35
            androidx.lifecycle.u r1 = r1.getLifecycle()
            if (r1 == 0) goto L35
            M9.k r0 = r3.f12351f
            r1.a(r0)
            goto L11
        L35:
            java.util.LinkedHashSet r1 = r3.f12350e
            java.lang.String r0 = r0.f14725f
            r1.add(r0)
            goto L11
        L3d:
            M9.j r4 = new M9.j
            r4.<init>(r3)
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.K> r3 = r1.f30894o
            r3.add(r4)
            return
    }

    @Override // O4.S
    public final void f(O4.C1808s r6) {
            r5 = this;
            androidx.fragment.app.G r0 = r5.f12349d
            boolean r1 = r0.Q()
            if (r1 == 0) goto L9
            return
        L9:
            java.util.LinkedHashMap r1 = r5.f12352g
            java.lang.String r2 = r6.f14725f
            java.lang.Object r1 = r1.get(r2)
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
            if (r1 != 0) goto L21
            androidx.fragment.app.o r1 = r0.E(r2)
            boolean r3 = r1 instanceof androidx.fragment.app.DialogFragment
            if (r3 == 0) goto L20
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
            goto L21
        L20:
            r1 = 0
        L21:
            if (r1 == 0) goto L2f
            androidx.lifecycle.u r3 = r1.getLifecycle()
            M9.k r4 = r5.f12351f
            r3.d(r4)
            com.apple.android.music.utils.ExtensionsKt.w(r1)
        L2f:
            androidx.fragment.app.DialogFragment r1 = r5.k(r6)
            r1.show(r0, r2)
            O4.U r5 = r5.b()
            r5.d(r6)
            return
    }

    @Override // O4.S
    public final void i(O4.C1808s r5, boolean r6) {
            r4 = this;
            androidx.fragment.app.G r0 = r4.f12349d
            boolean r1 = r0.Q()
            if (r1 == 0) goto L9
            return
        L9:
            O4.U r1 = r4.b()
            Qj.l0 r1 = r1.f14702e
            Qj.j0 r1 = r1.f16135a
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            int r2 = r1.indexOf(r5)
            int r3 = r1.size()
            java.util.List r1 = r1.subList(r2, r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = p042bi.v.x0(r1)
            java.util.Iterator r1 = r1.iterator()
        L2d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L47
            java.lang.Object r3 = r1.next()
            O4.s r3 = (O4.C1808s) r3
            java.lang.String r3 = r3.f14725f
            androidx.fragment.app.o r3 = r0.E(r3)
            if (r3 == 0) goto L2d
            androidx.fragment.app.DialogFragment r3 = (androidx.fragment.app.DialogFragment) r3
            com.apple.android.music.utils.ExtensionsKt.w(r3)
            goto L2d
        L47:
            r4.l(r2, r5, r6)
            return
    }

    public final androidx.fragment.app.DialogFragment k(O4.C1808s r6) {
            r5 = this;
            O4.G r0 = r6.f14721b
            java.lang.String r1 = "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination"
            kotlin.jvm.internal.l.e(r0, r1)
            androidx.navigation.fragment.b$a r0 = (androidx.navigation.fragment.b.a) r0
            java.lang.String r1 = r0.u()
            r2 = 0
            char r2 = r1.charAt(r2)
            r3 = 46
            com.apple.android.music.common.MainContentActivity r4 = r5.f12348c
            if (r2 != r3) goto L20
            java.lang.String r2 = r4.getPackageName()
            java.lang.String r1 = A.c.d(r2, r1)
        L20:
            androidx.fragment.app.G r2 = r5.f12349d
            androidx.fragment.app.x r2 = r2.K()
            r4.getClassLoader()
            androidx.fragment.app.o r1 = r2.a(r1)
            java.lang.String r2 = "instantiate(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Class r2 = r1.getClass()
            java.lang.Class<androidx.fragment.app.DialogFragment> r3 = androidx.fragment.app.DialogFragment.class
            boolean r2 = r3.isAssignableFrom(r2)
            if (r2 == 0) goto L5a
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
            R4.c r0 = r6.f14727h
            android.os.Bundle r0 = r0.a()
            r1.setArguments(r0)
            androidx.lifecycle.u r0 = r1.getLifecycle()
            M9.k r2 = r5.f12351f
            r0.a(r2)
            java.util.LinkedHashMap r5 = r5.f12352g
            java.lang.String r6 = r6.f14725f
            r5.put(r6, r1)
            return r1
        L5a:
            java.lang.String r5 = r0.u()
            java.lang.String r6 = "Dialog destination "
            java.lang.String r0 = " is not an instance of DialogFragment"
            java.lang.String r5 = F9.j.c(r6, r5, r0)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public final void l(int r3, O4.C1808s r4, boolean r5) {
            r2 = this;
            O4.U r0 = r2.b()
            Qj.l0 r0 = r0.f14702e
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            int r3 = r3 + (-1)
            java.lang.Object r3 = p042bi.v.e0(r3, r0)
            O4.s r3 = (O4.C1808s) r3
            O4.U r0 = r2.b()
            Qj.l0 r0 = r0.f14703f
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r0 = r0.getValue()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r0 = p042bi.v.T(r0, r3)
            O4.U r1 = r2.b()
            r1.f(r4, r5)
            if (r3 == 0) goto L3a
            if (r0 != 0) goto L3a
            O4.U r2 = r2.b()
            r2.b(r3)
        L3a:
            return
    }
}
