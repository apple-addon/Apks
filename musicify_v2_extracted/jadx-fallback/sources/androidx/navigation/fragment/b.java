package androidx.navigation.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@O4.S.b("dialog")
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigation/fragment/b;", "LO4/S;", "Landroidx/navigation/fragment/b$a;", "a", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b extends O4.S<androidx.navigation.fragment.b.a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f32419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.fragment.app.G f32420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashSet f32421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.navigation.fragment.b.C0381b f32422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.LinkedHashMap f32423g;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends O4.G implements O4.InterfaceC1800j {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.String f32424g;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // O4.G
        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                r1 = 0
                if (r4 == 0) goto L1f
                boolean r2 = r4 instanceof androidx.navigation.fragment.b.a
                if (r2 != 0) goto Lc
                goto L1f
            Lc:
                boolean r2 = super.equals(r4)
                if (r2 == 0) goto L1f
                java.lang.String r3 = r3.f32424g
                androidx.navigation.fragment.b$a r4 = (androidx.navigation.fragment.b.a) r4
                java.lang.String r4 = r4.f32424g
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 == 0) goto L1f
                return r0
            L1f:
                return r1
        }

        @Override // O4.G
        public final int hashCode() {
                r1 = this;
                int r0 = super.hashCode()
                int r0 = r0 * 31
                java.lang.String r1 = r1.f32424g
                if (r1 == 0) goto Lf
                int r1 = r1.hashCode()
                goto L10
            Lf:
                r1 = 0
            L10:
                int r0 = r0 + r1
                return r0
        }

        @Override // O4.G
        public final void s(android.content.Context r2, android.util.AttributeSet r3) {
                r1 = this;
                super.s(r2, r3)
                android.content.res.Resources r2 = r2.getResources()
                int[] r0 = androidx.navigation.fragment.j.f32440a
                android.content.res.TypedArray r2 = r2.obtainAttributes(r3, r0)
                java.lang.String r3 = "obtainAttributes(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                r3 = 0
                java.lang.String r3 = r2.getString(r3)
                if (r3 == 0) goto L1b
                r1.f32424g = r3
            L1b:
                r2.recycle()
                return
        }

        public final java.lang.String u() {
                r1 = this;
                java.lang.String r1 = r1.f32424g
                if (r1 == 0) goto La
                java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
                kotlin.jvm.internal.l.e(r1, r0)
                return r1
            La:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "DialogFragment class was not set"
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.fragment.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0381b implements androidx.lifecycle.A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.navigation.fragment.b f32425a;

        /* JADX INFO: renamed from: androidx.navigation.fragment.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f32426a = null;

            static {
                    androidx.lifecycle.u$a[] r0 = androidx.lifecycle.AbstractC2922u.a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_STOP     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    androidx.navigation.fragment.b.C0381b.a.f32426a = r0
                    return
            }
        }

        public C0381b(androidx.navigation.fragment.b r1) {
                r0 = this;
                r0.<init>()
                r0.f32425a = r1
                return
        }

        @Override // androidx.lifecycle.A
        public final void i(androidx.lifecycle.C r6, androidx.lifecycle.AbstractC2922u.a r7) {
                r5 = this;
                int[] r0 = androidx.navigation.fragment.b.C0381b.a.f32426a
                int r7 = r7.ordinal()
                r7 = r0[r7]
                r0 = 1
                androidx.navigation.fragment.b r1 = r5.f32425a
                if (r7 == r0) goto Lf0
                r0 = 2
                r2 = 0
                if (r7 == r0) goto Lb5
                r0 = 3
                if (r7 == r0) goto L5b
                r0 = 4
                if (r7 == r0) goto L19
                goto L12a
            L19:
                androidx.fragment.app.DialogFragment r6 = (androidx.fragment.app.DialogFragment) r6
                O4.U r7 = r1.b()
                Qj.l0 r7 = r7.f14703f
                Qj.j0 r7 = r7.f16135a
                java.lang.Object r7 = r7.getValue()
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                java.util.Iterator r7 = r7.iterator()
            L2d:
                boolean r0 = r7.hasNext()
                if (r0 == 0) goto L48
                java.lang.Object r0 = r7.next()
                r3 = r0
                O4.s r3 = (O4.C1808s) r3
                java.lang.String r3 = r3.f14725f
                java.lang.String r4 = r6.getTag()
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 == 0) goto L2d
                r2 = r0
                goto L2d
            L48:
                O4.s r2 = (O4.C1808s) r2
                if (r2 == 0) goto L53
                O4.U r7 = r1.b()
                r7.b(r2)
            L53:
                androidx.lifecycle.u r6 = r6.getLifecycle()
                r6.d(r5)
                return
            L5b:
                androidx.fragment.app.DialogFragment r6 = (androidx.fragment.app.DialogFragment) r6
                android.app.Dialog r5 = r6.requireDialog()
                boolean r5 = r5.isShowing()
                if (r5 != 0) goto L12a
                O4.U r5 = r1.b()
                Qj.l0 r5 = r5.f14702e
                Qj.j0 r5 = r5.f16135a
                java.lang.Object r5 = r5.getValue()
                java.util.List r5 = (java.util.List) r5
                int r7 = r5.size()
                java.util.ListIterator r7 = r5.listIterator(r7)
            L7d:
                boolean r0 = r7.hasPrevious()
                if (r0 == 0) goto L9a
                java.lang.Object r0 = r7.previous()
                O4.s r0 = (O4.C1808s) r0
                java.lang.String r0 = r0.f14725f
                java.lang.String r2 = r6.getTag()
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                if (r0 == 0) goto L7d
                int r7 = r7.nextIndex()
                goto L9b
            L9a:
                r7 = -1
            L9b:
                java.lang.Object r0 = p042bi.v.e0(r7, r5)
                O4.s r0 = (O4.C1808s) r0
                java.lang.Object r5 = p042bi.v.m0(r5)
                boolean r5 = kotlin.jvm.internal.l.c(r5, r0)
                if (r5 != 0) goto Lae
                r6.toString()
            Lae:
                if (r0 == 0) goto L12a
                r5 = 0
                r1.l(r7, r0, r5)
                return
            Lb5:
                androidx.fragment.app.DialogFragment r6 = (androidx.fragment.app.DialogFragment) r6
                O4.U r5 = r1.b()
                Qj.l0 r5 = r5.f14703f
                Qj.j0 r5 = r5.f16135a
                java.lang.Object r5 = r5.getValue()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.Iterator r5 = r5.iterator()
            Lc9:
                boolean r7 = r5.hasNext()
                if (r7 == 0) goto Le4
                java.lang.Object r7 = r5.next()
                r0 = r7
                O4.s r0 = (O4.C1808s) r0
                java.lang.String r0 = r0.f14725f
                java.lang.String r3 = r6.getTag()
                boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
                if (r0 == 0) goto Lc9
                r2 = r7
                goto Lc9
            Le4:
                O4.s r2 = (O4.C1808s) r2
                if (r2 == 0) goto L12a
                O4.U r5 = r1.b()
                r5.b(r2)
                return
            Lf0:
                androidx.fragment.app.DialogFragment r6 = (androidx.fragment.app.DialogFragment) r6
                O4.U r5 = r1.b()
                Qj.l0 r5 = r5.f14702e
                Qj.j0 r5 = r5.f16135a
                java.lang.Object r5 = r5.getValue()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                boolean r7 = r5 instanceof java.util.Collection
                if (r7 == 0) goto L10e
                r7 = r5
                java.util.Collection r7 = (java.util.Collection) r7
                boolean r7 = r7.isEmpty()
                if (r7 == 0) goto L10e
                goto L12b
            L10e:
                java.util.Iterator r5 = r5.iterator()
            L112:
                boolean r7 = r5.hasNext()
                if (r7 == 0) goto L12b
                java.lang.Object r7 = r5.next()
                O4.s r7 = (O4.C1808s) r7
                java.lang.String r7 = r7.f14725f
                java.lang.String r0 = r6.getTag()
                boolean r7 = kotlin.jvm.internal.l.c(r7, r0)
                if (r7 == 0) goto L112
            L12a:
                return
            L12b:
                r6.dismiss()
                return
        }
    }

    public b(android.content.Context r1, androidx.fragment.app.G r2) {
            r0 = this;
            r0.<init>()
            r0.f32419c = r1
            r0.f32420d = r2
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f32421e = r1
            androidx.navigation.fragment.b$b r1 = new androidx.navigation.fragment.b$b
            r1.<init>(r0)
            r0.f32422f = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f32423g = r1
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
            androidx.fragment.app.G r5 = r3.f32420d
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
            androidx.fragment.app.G r1 = r3.f32420d
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r4.next()
            O4.s r0 = (O4.C1808s) r0
            java.lang.String r2 = r0.f14725f
            androidx.fragment.app.o r1 = r1.E(r2)
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
            if (r1 == 0) goto L35
            androidx.lifecycle.u r1 = r1.getLifecycle()
            if (r1 == 0) goto L35
            androidx.navigation.fragment.b$b r0 = r3.f32422f
            r1.a(r0)
            goto L11
        L35:
            java.util.LinkedHashSet r1 = r3.f32421e
            java.lang.String r0 = r0.f14725f
            r1.add(r0)
            goto L11
        L3d:
            androidx.navigation.fragment.a r4 = new androidx.navigation.fragment.a
            r4.<init>(r3)
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.K> r3 = r1.f30894o
            r3.add(r4)
            return
    }

    @Override // O4.S
    public final void f(O4.C1808s r6) {
            r5 = this;
            androidx.fragment.app.G r0 = r5.f32420d
            boolean r1 = r0.Q()
            if (r1 == 0) goto L9
            return
        L9:
            java.util.LinkedHashMap r1 = r5.f32423g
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
            androidx.navigation.fragment.b$b r4 = r5.f32422f
            r3.d(r4)
            r1.dismiss()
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
            androidx.fragment.app.G r0 = r4.f32420d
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
            r3.dismiss()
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
            android.content.Context r4 = r5.f32419c
            if (r2 != r3) goto L2b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r4.getPackageName()
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
        L2b:
            androidx.fragment.app.G r2 = r5.f32420d
            androidx.fragment.app.x r2 = r2.K()
            r4.getClassLoader()
            androidx.fragment.app.o r1 = r2.a(r1)
            java.lang.String r2 = "instantiate(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Class r2 = r1.getClass()
            java.lang.Class<androidx.fragment.app.DialogFragment> r3 = androidx.fragment.app.DialogFragment.class
            boolean r2 = r3.isAssignableFrom(r2)
            if (r2 == 0) goto L65
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
            R4.c r0 = r6.f14727h
            android.os.Bundle r0 = r0.a()
            r1.setArguments(r0)
            androidx.lifecycle.u r0 = r1.getLifecycle()
            androidx.navigation.fragment.b$b r2 = r5.f32422f
            r0.a(r2)
            java.util.LinkedHashMap r5 = r5.f32423g
            java.lang.String r6 = r6.f14725f
            r5.put(r6, r1)
            return r1
        L65:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Dialog destination "
            r5.<init>(r6)
            java.lang.String r6 = r0.u()
            r5.append(r6)
            java.lang.String r6 = " is not an instance of DialogFragment"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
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
