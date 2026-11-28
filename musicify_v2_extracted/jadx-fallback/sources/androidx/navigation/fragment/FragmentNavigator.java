package androidx.navigation.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@O4.S.b("fragment")
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0006\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000e\u000f\u0010J+\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator;", "LO4/S;", "Landroidx/navigation/fragment/FragmentNavigator$a;", "", "id", "", "isPop", "deduplicate", "", "addPendingOps", "(Ljava/lang/String;ZZ)V", "", "savedIds", "Ljava/util/Set;", "a", "b", "ClearEntryStateViewModel", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class FragmentNavigator extends O4.S<androidx.navigation.fragment.FragmentNavigator.a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f32407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.fragment.app.G f32408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f32410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.navigation.fragment.c f32411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final S.o1 f32412h;
    private final java.util.Set<java.lang.String> savedIds;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "onCleared", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function0;", "completeTransition", "Ljava/lang/ref/WeakReference;", "getCompleteTransition", "()Ljava/lang/ref/WeakReference;", "setCompleteTransition", "(Ljava/lang/ref/WeakReference;)V", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ClearEntryStateViewModel extends androidx.lifecycle.b0 {
        public java.lang.ref.WeakReference<p308oi.a<kotlin.Unit>> completeTransition;

        public ClearEntryStateViewModel() {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.lang.ref.WeakReference<p308oi.a<kotlin.Unit>> getCompleteTransition() {
                r0 = this;
                java.lang.ref.WeakReference<oi.a<kotlin.Unit>> r0 = r0.completeTransition
                if (r0 == 0) goto L5
                return r0
            L5:
                java.lang.String r0 = "completeTransition"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }

        @Override // androidx.lifecycle.b0
        public void onCleared() {
                r0 = this;
                super.onCleared()
                java.lang.ref.WeakReference r0 = r0.getCompleteTransition()
                java.lang.Object r0 = r0.get()
                oi.a r0 = (p308oi.a) r0
                if (r0 == 0) goto L12
                r0.invoke()
            L12:
                return
        }

        public final void setCompleteTransition(java.lang.ref.WeakReference<p308oi.a<kotlin.Unit>> r2) {
                r1 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.completeTransition = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends O4.G {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.String f32413g;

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
                boolean r2 = r4 instanceof androidx.navigation.fragment.FragmentNavigator.a
                if (r2 != 0) goto Lc
                goto L1f
            Lc:
                boolean r2 = super.equals(r4)
                if (r2 == 0) goto L1f
                java.lang.String r3 = r3.f32413g
                androidx.navigation.fragment.FragmentNavigator$a r4 = (androidx.navigation.fragment.FragmentNavigator.a) r4
                java.lang.String r4 = r4.f32413g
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
                java.lang.String r1 = r1.f32413g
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
                int[] r0 = androidx.navigation.fragment.j.f32441b
                android.content.res.TypedArray r2 = r2.obtainAttributes(r3, r0)
                java.lang.String r3 = "obtainAttributes(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                r3 = 0
                java.lang.String r3 = r2.getString(r3)
                if (r3 == 0) goto L1b
                r1.f32413g = r3
            L1b:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r2.recycle()
                return
        }

        @Override // O4.G
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = super.toString()
                r0.append(r1)
                java.lang.String r1 = " class="
                r0.append(r1)
                java.lang.String r2 = r2.f32413g
                if (r2 != 0) goto L1b
                java.lang.String r2 = "null"
                r0.append(r2)
                goto L1e
            L1b:
                r0.append(r2)
            L1e:
                java.lang.String r2 = r0.toString()
                java.lang.String r0 = "toString(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }

        public final java.lang.String u() {
                r1 = this;
                java.lang.String r1 = r1.f32413g
                if (r1 == 0) goto La
                java.lang.String r0 = "null cannot be cast to non-null type kotlin.String"
                kotlin.jvm.internal.l.e(r1, r0)
                return r1
            La:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Fragment class was not set"
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements O4.S.a {
    }

    public FragmentNavigator(android.content.Context r2, androidx.fragment.app.G r3, int r4) {
            r1 = this;
            java.lang.String r0 = "fragmentManager"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f32407c = r2
            r1.f32408d = r3
            r1.f32409e = r4
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.savedIds = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f32410f = r2
            androidx.navigation.fragment.c r2 = new androidx.navigation.fragment.c
            r2.<init>(r1)
            r1.f32411g = r2
            S.o1 r2 = new S.o1
            r3 = 3
            r2.<init>(r1, r3)
            r1.f32412h = r2
            return
    }

    private final void addPendingOps(java.lang.String r2, boolean r3, boolean r4) {
            r1 = this;
            java.util.ArrayList r1 = r1.f32410f
            if (r4 == 0) goto Ld
            R4.n r4 = new R4.n
            r0 = 2
            r4.<init>(r2, r0)
            p042bi.s.K(r1, r4)
        Ld:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r2, r3)
            r1.add(r4)
            return
    }

    public static /* synthetic */ void k(androidx.navigation.fragment.FragmentNavigator r3, java.lang.String r4, int r5) {
            r0 = r5 & 2
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            r5 = r5 & 4
            if (r5 == 0) goto Le
            goto Lf
        Le:
            r1 = r2
        Lf:
            r3.addPendingOps(r4, r0, r1)
            return
    }

    public static boolean n() {
            java.lang.String r0 = "FragmentManager"
            r1 = 2
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 != 0) goto L14
            java.lang.String r0 = "FragmentNavigator"
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L12
            goto L14
        L12:
            r0 = 0
            return r0
        L14:
            r0 = 1
            return r0
    }

    @Override // O4.S
    public final O4.G a() {
            r1 = this;
            androidx.navigation.fragment.FragmentNavigator$a r0 = new androidx.navigation.fragment.FragmentNavigator$a
            r0.<init>(r1)
            return r0
    }

    @Override // O4.S
    public void d(java.util.List<O4.C1808s> r7, O4.L r8, O4.S.a r9) {
            r6 = this;
            androidx.fragment.app.G r0 = r6.f32408d
            boolean r1 = r0.Q()
            if (r1 == 0) goto La
            goto L9e
        La:
            java.util.Iterator r7 = r7.iterator()
        Le:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L9e
            java.lang.Object r1 = r7.next()
            O4.s r1 = (O4.C1808s) r1
            O4.U r2 = r6.b()
            Qj.l0 r2 = r2.f14702e
            Qj.j0 r2 = r2.f16135a
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            boolean r2 = r2.isEmpty()
            r3 = 0
            if (r8 == 0) goto L51
            if (r2 != 0) goto L51
            boolean r4 = r8.f14650b
            if (r4 == 0) goto L51
            java.util.Set<java.lang.String> r4 = r6.savedIds
            java.lang.String r5 = r1.f14725f
            boolean r4 = r4.remove(r5)
            if (r4 == 0) goto L51
            androidx.fragment.app.G$s r2 = new androidx.fragment.app.G$s
            java.lang.String r4 = r1.f14725f
            r2.<init>(r0, r4)
            r0.w(r2, r3)
            O4.U r2 = r6.b()
            r2.i(r1)
            goto Le
        L51:
            androidx.fragment.app.a r4 = r6.m(r1, r8)
            if (r2 != 0) goto L7b
            O4.U r2 = r6.b()
            Qj.l0 r2 = r2.f14702e
            Qj.j0 r2 = r2.f16135a
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r2 = p042bi.v.m0(r2)
            O4.s r2 = (O4.C1808s) r2
            r5 = 6
            if (r2 == 0) goto L73
            java.lang.String r2 = r2.f14725f
            k(r6, r2, r5)
        L73:
            java.lang.String r2 = r1.f14725f
            k(r6, r2, r5)
            r4.c(r2)
        L7b:
            boolean r2 = r9 instanceof androidx.navigation.fragment.FragmentNavigator.b
            if (r2 != 0) goto L94
            r4.h(r3)
            boolean r2 = n()
            if (r2 == 0) goto L8b
            r1.toString()
        L8b:
            O4.U r2 = r6.b()
            r2.i(r1)
            goto Le
        L94:
            androidx.navigation.fragment.FragmentNavigator$b r9 = (androidx.navigation.fragment.FragmentNavigator.b) r9
            r9.getClass()
            r6 = 0
            p042bi.H.z(r6)
            throw r6
        L9e:
            return
    }

    @Override // O4.S
    public final void e(O4.C1812w.a r4) {
            r3 = this;
            super.e(r4)
            n()
            androidx.navigation.fragment.e r0 = new androidx.navigation.fragment.e
            r0.<init>(r4, r3)
            androidx.fragment.app.G r1 = r3.f32408d
            java.util.concurrent.CopyOnWriteArrayList<androidx.fragment.app.K> r2 = r1.f30894o
            r2.add(r0)
            androidx.navigation.fragment.g r0 = new androidx.navigation.fragment.g
            r0.<init>(r4, r3)
            r1.b(r0)
            return
    }

    @Override // O4.S
    public final void f(O4.C1808s r8) {
            r7 = this;
            androidx.fragment.app.G r0 = r7.f32408d
            boolean r1 = r0.Q()
            if (r1 == 0) goto L9
            return
        L9:
            r1 = 0
            androidx.fragment.app.a r1 = r7.m(r8, r1)
            O4.U r2 = r7.b()
            Qj.l0 r2 = r2.f14702e
            Qj.j0 r2 = r2.f16135a
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            int r3 = r2.size()
            r4 = 0
            r5 = 1
            if (r3 <= r5) goto L4d
            int r3 = p042bi.o.s(r2)
            int r3 = r3 - r5
            java.lang.Object r2 = p042bi.v.e0(r3, r2)
            O4.s r2 = (O4.C1808s) r2
            if (r2 == 0) goto L37
            r3 = 6
            java.lang.String r2 = r2.f14725f
            k(r7, r2, r3)
        L37:
            r2 = 4
            java.lang.String r3 = r8.f14725f
            k(r7, r3, r2)
            androidx.fragment.app.G$r r2 = new androidx.fragment.app.G$r
            r6 = -1
            r2.<init>(r0, r3, r6, r5)
            r0.w(r2, r4)
            r0 = 2
            k(r7, r3, r0)
            r1.c(r3)
        L4d:
            r1.h(r4)
            O4.U r7 = r7.b()
            r7.c(r8)
            return
    }

    @Override // O4.S
    public final void g(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "androidx-nav-fragment:navigator:savedIds"
            java.util.ArrayList r2 = r2.getStringArrayList(r0)
            if (r2 == 0) goto L14
            java.util.Set<java.lang.String> r0 = r1.savedIds
            r0.clear()
            java.util.Set<java.lang.String> r1 = r1.savedIds
            java.util.Collection r1 = (java.util.Collection) r1
            p042bi.s.D(r2, r1)
        L14:
            return
    }

    @Override // O4.S
    public final android.os.Bundle h() {
            r2 = this;
            java.util.Set<java.lang.String> r0 = r2.savedIds
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La
            r2 = 0
            return r2
        La:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.Set<java.lang.String> r2 = r2.savedIds
            java.util.Collection r2 = (java.util.Collection) r2
            r0.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = "androidx-nav-fragment:navigator:savedIds"
            r2.<init>(r1, r0)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r2}
            android.os.Bundle r2 = p352r2.c.a(r2)
            return r2
    }

    @Override // O4.S
    public final void i(O4.C1808s r12, boolean r13) {
            r11 = this;
            androidx.fragment.app.G r0 = r11.f32408d
            boolean r1 = r0.Q()
            if (r1 == 0) goto L9
            return
        L9:
            O4.U r1 = r11.b()
            Qj.l0 r1 = r1.f14702e
            Qj.j0 r1 = r1.f16135a
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            int r2 = r1.indexOf(r12)
            int r3 = r1.size()
            java.util.List r3 = r1.subList(r2, r3)
            java.lang.Object r4 = p042bi.v.b0(r1)
            O4.s r4 = (O4.C1808s) r4
            r5 = 1
            int r2 = r2 - r5
            java.lang.Object r1 = p042bi.v.e0(r2, r1)
            O4.s r1 = (O4.C1808s) r1
            if (r1 == 0) goto L39
            r2 = 6
            java.lang.String r1 = r1.f14725f
            k(r11, r1, r2)
        L39:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r3.iterator()
        L44:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L77
            java.lang.Object r6 = r2.next()
            r7 = r6
            O4.s r7 = (O4.C1808s) r7
            java.util.ArrayList r8 = r11.f32410f
            bi.u r8 = p042bi.v.Q(r8)
            S.z1 r9 = new S.z1
            r10 = 2
            r9.<init>(r10)
            Fj.x r8 = Fj.t.H(r8, r9)
            java.lang.String r9 = r7.f14725f
            boolean r8 = Fj.t.y(r8, r9)
            if (r8 != 0) goto L73
            java.lang.String r8 = r4.f14725f
            java.lang.String r7 = r7.f14725f
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L44
        L73:
            r1.add(r6)
            goto L44
        L77:
            java.util.Iterator r1 = r1.iterator()
        L7b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8e
            java.lang.Object r2 = r1.next()
            O4.s r2 = (O4.C1808s) r2
            java.lang.String r2 = r2.f14725f
            r6 = 4
            k(r11, r2, r6)
            goto L7b
        L8e:
            r1 = 0
            if (r13 == 0) goto Lc3
            java.util.List r2 = p042bi.v.x0(r3)
            java.util.Iterator r2 = r2.iterator()
        L99:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lce
            java.lang.Object r3 = r2.next()
            O4.s r3 = (O4.C1808s) r3
            boolean r5 = kotlin.jvm.internal.l.c(r3, r4)
            if (r5 == 0) goto Laf
            java.util.Objects.toString(r3)
            goto L99
        Laf:
            java.lang.String r5 = r3.f14725f
            androidx.fragment.app.G$t r6 = new androidx.fragment.app.G$t
            r6.<init>(r0, r5)
            r0.w(r6, r1)
            java.util.Set<java.lang.String> r5 = r11.savedIds
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.String r3 = r3.f14725f
            r5.add(r3)
            goto L99
        Lc3:
            androidx.fragment.app.G$r r2 = new androidx.fragment.app.G$r
            r3 = -1
            java.lang.String r4 = r12.f14725f
            r2.<init>(r0, r4, r3, r5)
            r0.w(r2, r1)
        Lce:
            boolean r0 = n()
            if (r0 == 0) goto Ld7
            r12.toString()
        Ld7:
            O4.U r11 = r11.b()
            r11.f(r12, r13)
            return
    }

    public final void l(androidx.fragment.app.ComponentCallbacksC2867o r6, O4.C1808s r7, O4.C1812w.a r8) {
            r5 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.l.g(r6, r0)
            androidx.lifecycle.f0 r0 = r6.getViewModelStore()
            java.lang.String r1 = "<get-viewModelStore>(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            s3.c r1 = new s3.c
            r1.<init>()
            K.o r2 = new K.o
            r3 = 4
            r2.<init>(r3)
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<androidx.navigation.fragment.FragmentNavigator$ClearEntryStateViewModel> r4 = androidx.navigation.fragment.FragmentNavigator.ClearEntryStateViewModel.class
            vi.d r3 = r3.b(r4)
            r1.a(r3, r2)
            s3.b r1 = r1.b()
            s3.a$a r2 = p374s3.a.C0822a.f75177b
            java.lang.String r3 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r2, r3)
            u3.d r3 = new u3.d
            r3.<init>(r0, r1, r2)
            vi.d r0 = p287ni.a.k(r4)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L58
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r0 = r3.a(r1, r0)
            androidx.navigation.fragment.FragmentNavigator$ClearEntryStateViewModel r0 = (androidx.navigation.fragment.FragmentNavigator.ClearEntryStateViewModel) r0
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            androidx.navigation.fragment.f r2 = new androidx.navigation.fragment.f
            r2.<init>(r7, r8, r5, r6)
            r1.<init>(r2)
            r0.setCompleteTransition(r1)
            return
        L58:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Local and anonymous classes can not be ViewModels"
            r5.<init>(r6)
            throw r5
    }

    public final androidx.fragment.app.C2853a m(O4.C1808s r8, O4.L r9) {
            r7 = this;
            O4.G r0 = r8.f14721b
            java.lang.String r1 = "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination"
            kotlin.jvm.internal.l.e(r0, r1)
            androidx.navigation.fragment.FragmentNavigator$a r0 = (androidx.navigation.fragment.FragmentNavigator.a) r0
            R4.c r1 = r8.f14727h
            android.os.Bundle r1 = r1.a()
            java.lang.String r0 = r0.u()
            r2 = 0
            char r3 = r0.charAt(r2)
            r4 = 46
            android.content.Context r5 = r7.f32407c
            if (r3 != r4) goto L31
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r5.getPackageName()
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
        L31:
            androidx.fragment.app.G r3 = r7.f32408d
            androidx.fragment.app.x r4 = r3.K()
            r5.getClassLoader()
            androidx.fragment.app.o r0 = r4.a(r0)
            java.lang.String r4 = "instantiate(...)"
            kotlin.jvm.internal.l.f(r0, r4)
            r0.setArguments(r1)
            androidx.fragment.app.a r1 = new androidx.fragment.app.a
            r1.<init>(r3)
            r3 = -1
            if (r9 == 0) goto L51
            int r4 = r9.f14654f
            goto L52
        L51:
            r4 = r3
        L52:
            if (r9 == 0) goto L57
            int r5 = r9.f14655g
            goto L58
        L57:
            r5 = r3
        L58:
            if (r9 == 0) goto L5d
            int r6 = r9.f14656h
            goto L5e
        L5d:
            r6 = r3
        L5e:
            if (r9 == 0) goto L63
            int r9 = r9.f14657i
            goto L64
        L63:
            r9 = r3
        L64:
            if (r4 != r3) goto L6c
            if (r5 != r3) goto L6c
            if (r6 != r3) goto L6c
            if (r9 == r3) goto L83
        L6c:
            if (r4 == r3) goto L6f
            goto L70
        L6f:
            r4 = r2
        L70:
            if (r5 == r3) goto L73
            goto L74
        L73:
            r5 = r2
        L74:
            if (r6 == r3) goto L77
            goto L78
        L77:
            r6 = r2
        L78:
            if (r9 == r3) goto L7b
            r2 = r9
        L7b:
            r1.f30980b = r4
            r1.f30981c = r5
            r1.f30982d = r6
            r1.f30983e = r2
        L83:
            int r7 = r7.f32409e
            java.lang.String r8 = r8.f14725f
            r1.e(r7, r0, r8)
            r1.o(r0)
            r7 = 1
            r1.f30993p = r7
            return r1
    }
}
