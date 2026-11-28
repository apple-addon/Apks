package androidx.navigation.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements androidx.fragment.app.G.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O4.C1812w.a f32436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.navigation.fragment.FragmentNavigator f32437b;

    public g(O4.C1812w.a r1, androidx.navigation.fragment.FragmentNavigator r2) {
            r0 = this;
            r0.<init>()
            r0.f32436a = r1
            r0.f32437b = r2
            return
    }

    @Override // androidx.fragment.app.G.p
    public final void a(androidx.fragment.app.ComponentCallbacksC2867o r11, boolean r12) {
            r10 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.l.g(r11, r0)
            O4.w$a r0 = r10.f32436a
            Qj.l0 r1 = r0.f14702e
            Qj.j0 r1 = r1.f16135a
            java.lang.Object r1 = r1.getValue()
            java.util.Collection r1 = (java.util.Collection) r1
            Qj.l0 r2 = r0.f14703f
            Qj.j0 r2 = r2.f16135a
            java.lang.Object r2 = r2.getValue()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r1 = p042bi.v.u0(r2, r1)
            int r2 = r1.size()
            java.util.ListIterator r1 = r1.listIterator(r2)
        L27:
            boolean r2 = r1.hasPrevious()
            r3 = 0
            if (r2 == 0) goto L42
            java.lang.Object r2 = r1.previous()
            r4 = r2
            O4.s r4 = (O4.C1808s) r4
            java.lang.String r4 = r4.f14725f
            java.lang.String r5 = r11.getTag()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L27
            goto L43
        L42:
            r2 = r3
        L43:
            O4.s r2 = (O4.C1808s) r2
            r1 = 1
            r4 = 0
            androidx.navigation.fragment.FragmentNavigator r10 = r10.f32437b
            if (r12 == 0) goto L5b
            java.util.ArrayList r5 = r10.f32410f
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L5b
            boolean r5 = r11.isRemoving()
            if (r5 == 0) goto L5b
            r5 = r1
            goto L5c
        L5b:
            r5 = r4
        L5c:
            java.util.ArrayList r6 = r10.f32410f
            java.util.Iterator r6 = r6.iterator()
        L62:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L7e
            java.lang.Object r7 = r6.next()
            r8 = r7
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r8 = r8.getFirst()
            java.lang.String r9 = r11.getTag()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L62
            r3 = r7
        L7e:
            kotlin.Pair r3 = (kotlin.Pair) r3
            if (r3 == 0) goto L87
            java.util.ArrayList r6 = r10.f32410f
            r6.remove(r3)
        L87:
            if (r5 != 0) goto L95
            boolean r6 = androidx.navigation.fragment.FragmentNavigator.n()
            if (r6 == 0) goto L95
            r11.toString()
            java.util.Objects.toString(r2)
        L95:
            if (r3 == 0) goto La4
            java.lang.Object r3 = r3.getSecond()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != r1) goto La4
            goto La5
        La4:
            r1 = r4
        La5:
            if (r12 != 0) goto Lbe
            if (r1 != 0) goto Lbe
            if (r2 == 0) goto Lac
            goto Lbe
        Lac:
            java.lang.String r10 = "The fragment "
            java.lang.String r12 = " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager."
            java.lang.String r10 = A.b.d(r10, r11, r12)
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        Lbe:
            if (r2 == 0) goto Ld4
            r10.l(r11, r2, r0)
            if (r5 == 0) goto Ld4
            boolean r10 = androidx.navigation.fragment.FragmentNavigator.n()
            if (r10 == 0) goto Ld1
            r11.toString()
            r2.toString()
        Ld1:
            r0.f(r2, r4)
        Ld4:
            return
    }

    @Override // androidx.fragment.app.G.p
    public final void b(androidx.fragment.app.ComponentCallbacksC2867o r5, boolean r6) {
            r4 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.l.g(r5, r0)
            if (r6 == 0) goto L4e
            O4.w$a r6 = r4.f32436a
            Qj.l0 r0 = r6.f14702e
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L1b:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L35
            java.lang.Object r1 = r0.previous()
            r2 = r1
            O4.s r2 = (O4.C1808s) r2
            java.lang.String r2 = r2.f14725f
            java.lang.String r3 = r5.getTag()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L1b
            goto L36
        L35:
            r1 = 0
        L36:
            O4.s r1 = (O4.C1808s) r1
            androidx.navigation.fragment.FragmentNavigator r4 = r4.f32437b
            r4.getClass()
            boolean r4 = androidx.navigation.fragment.FragmentNavigator.n()
            if (r4 == 0) goto L49
            r5.toString()
            java.util.Objects.toString(r1)
        L49:
            if (r1 == 0) goto L4e
            r6.g(r1)
        L4e:
            return
    }

    @Override // androidx.fragment.app.G.p
    public final void c() {
            r0 = this;
            return
    }
}
