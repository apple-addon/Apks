package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2853a extends androidx.fragment.app.S implements androidx.fragment.app.G.k, androidx.fragment.app.G.q {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.fragment.app.G f31027r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f31028s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f31029t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f31030u;

    public C2853a(androidx.fragment.app.G r2) {
            r1 = this;
            r2.K()
            androidx.fragment.app.y<?> r0 = r2.f30901v
            if (r0 == 0) goto Lc
            androidx.fragment.app.t r0 = r0.f31160b
            r0.getClassLoader()
        Lc:
            r1.<init>()
            r0 = -1
            r1.f31029t = r0
            r0 = 0
            r1.f31030u = r0
            r1.f31027r = r2
            return
    }

    public C2853a(androidx.fragment.app.C2853a r6) {
            r5 = this;
            androidx.fragment.app.G r0 = r6.f31027r
            r0.K()
            androidx.fragment.app.G r0 = r6.f31027r
            androidx.fragment.app.y<?> r0 = r0.f30901v
            if (r0 == 0) goto L10
            androidx.fragment.app.t r0 = r0.f31160b
            r0.getClassLoader()
        L10:
            r5.<init>()
            java.util.ArrayList<androidx.fragment.app.S$a> r0 = r6.f30979a
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L54
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.S$a r1 = (androidx.fragment.app.S.a) r1
            java.util.ArrayList<androidx.fragment.app.S$a> r2 = r5.f30979a
            androidx.fragment.app.S$a r3 = new androidx.fragment.app.S$a
            r3.<init>()
            int r4 = r1.f30995a
            r3.f30995a = r4
            androidx.fragment.app.o r4 = r1.f30996b
            r3.f30996b = r4
            boolean r4 = r1.f30997c
            r3.f30997c = r4
            int r4 = r1.f30998d
            r3.f30998d = r4
            int r4 = r1.f30999e
            r3.f30999e = r4
            int r4 = r1.f31000f
            r3.f31000f = r4
            int r4 = r1.f31001g
            r3.f31001g = r4
            androidx.lifecycle.u$b r4 = r1.f31002h
            r3.f31002h = r4
            androidx.lifecycle.u$b r1 = r1.f31003i
            r3.f31003i = r1
            r2.add(r3)
            goto L19
        L54:
            int r0 = r6.f30980b
            r5.f30980b = r0
            int r0 = r6.f30981c
            r5.f30981c = r0
            int r0 = r6.f30982d
            r5.f30982d = r0
            int r0 = r6.f30983e
            r5.f30983e = r0
            int r0 = r6.f30984f
            r5.f30984f = r0
            boolean r0 = r6.f30985g
            r5.f30985g = r0
            boolean r0 = r6.f30986h
            r5.f30986h = r0
            java.lang.String r0 = r6.f30987i
            r5.f30987i = r0
            int r0 = r6.l
            r5.l = r0
            java.lang.CharSequence r0 = r6.f30990m
            r5.f30990m = r0
            int r0 = r6.f30988j
            r5.f30988j = r0
            java.lang.CharSequence r0 = r6.f30989k
            r5.f30989k = r0
            java.util.ArrayList<java.lang.String> r0 = r6.f30991n
            if (r0 == 0) goto L94
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.f30991n = r0
            java.util.ArrayList<java.lang.String> r1 = r6.f30991n
            r0.addAll(r1)
        L94:
            java.util.ArrayList<java.lang.String> r0 = r6.f30992o
            if (r0 == 0) goto La4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.f30992o = r0
            java.util.ArrayList<java.lang.String> r1 = r6.f30992o
            r0.addAll(r1)
        La4:
            boolean r0 = r6.f30993p
            r5.f30993p = r0
            r0 = -1
            r5.f31029t = r0
            r0 = 0
            r5.f31030u = r0
            androidx.fragment.app.G r0 = r6.f31027r
            r5.f31027r = r0
            boolean r0 = r6.f31028s
            r5.f31028s = r0
            int r0 = r6.f31029t
            r5.f31029t = r0
            boolean r6 = r6.f31030u
            r5.f31030u = r6
            return
    }

    @Override // androidx.fragment.app.G.q
    public final boolean a(java.util.ArrayList<androidx.fragment.app.C2853a> r2, java.util.ArrayList<java.lang.Boolean> r3) {
            r1 = this;
            r0 = 2
            boolean r0 = androidx.fragment.app.G.M(r0)
            if (r0 == 0) goto La
            r1.toString()
        La:
            r2.add(r1)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r3.add(r2)
            boolean r2 = r1.f30985g
            if (r2 == 0) goto L28
            androidx.fragment.app.G r2 = r1.f31027r
            java.util.ArrayList<androidx.fragment.app.a> r3 = r2.f30884d
            if (r3 != 0) goto L23
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f30884d = r3
        L23:
            java.util.ArrayList<androidx.fragment.app.a> r2 = r2.f30884d
            r2.add(r1)
        L28:
            r1 = 1
            return r1
    }

    @Override // androidx.fragment.app.S
    public final void d(int r4, androidx.fragment.app.ComponentCallbacksC2867o r5, java.lang.String r6, int r7) {
            r3 = this;
            java.lang.String r0 = r5.mPreviousWho
            if (r0 == 0) goto L7
            W2.b.c(r5, r0)
        L7:
            java.lang.Class r0 = r5.getClass()
            int r1 = r0.getModifiers()
            boolean r2 = r0.isAnonymousClass()
            if (r2 != 0) goto Lb4
            boolean r2 = java.lang.reflect.Modifier.isPublic(r1)
            if (r2 == 0) goto Lb4
            boolean r2 = r0.isMemberClass()
            if (r2 == 0) goto L27
            boolean r1 = java.lang.reflect.Modifier.isStatic(r1)
            if (r1 == 0) goto Lb4
        L27:
            java.lang.String r0 = " now "
            java.lang.String r1 = ": was "
            if (r6 == 0) goto L53
            java.lang.String r2 = r5.mTag
            if (r2 == 0) goto L51
            boolean r2 = r6.equals(r2)
            if (r2 == 0) goto L38
            goto L51
        L38:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Can't change tag of fragment "
            r4.<init>(r7)
            r4.append(r5)
            r4.append(r1)
            java.lang.String r5 = r5.mTag
            java.lang.String r4 = F9.k.c(r4, r5, r0, r6)
            r3.<init>(r4)
            throw r3
        L51:
            r5.mTag = r6
        L53:
            if (r4 == 0) goto La7
            r2 = -1
            if (r4 == r2) goto L86
            int r6 = r5.mFragmentId
            if (r6 == 0) goto L81
            if (r6 != r4) goto L5f
            goto L81
        L5f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Can't change container ID of fragment "
            r6.<init>(r7)
            r6.append(r5)
            r6.append(r1)
            int r5 = r5.mFragmentId
            r6.append(r5)
            r6.append(r0)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r3.<init>(r4)
            throw r3
        L81:
            r5.mFragmentId = r4
            r5.mContainerId = r4
            goto La7
        L86:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Can't add fragment "
            r4.<init>(r7)
            r4.append(r5)
            java.lang.String r5 = " with tag "
            r4.append(r5)
            r4.append(r6)
            java.lang.String r5 = " to container view with no id"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        La7:
            androidx.fragment.app.S$a r4 = new androidx.fragment.app.S$a
            r4.<init>(r5, r7)
            r3.b(r4)
            androidx.fragment.app.G r3 = r3.f31027r
            r5.mFragmentManager = r3
            return
        Lb4:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Fragment "
            r4.<init>(r5)
            java.lang.String r5 = r0.getCanonicalName()
            r4.append(r5)
            java.lang.String r5 = " must be a public static class to be  properly recreated from instance state."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public final void g(int r7) {
            r6 = this;
            boolean r0 = r6.f30985g
            if (r0 != 0) goto L5
            goto L39
        L5:
            r0 = 2
            boolean r1 = androidx.fragment.app.G.M(r0)
            if (r1 == 0) goto Lf
            r6.toString()
        Lf:
            java.util.ArrayList<androidx.fragment.app.S$a> r6 = r6.f30979a
            int r1 = r6.size()
            r2 = 0
        L16:
            if (r2 >= r1) goto L39
            java.lang.Object r3 = r6.get(r2)
            androidx.fragment.app.S$a r3 = (androidx.fragment.app.S.a) r3
            androidx.fragment.app.o r4 = r3.f30996b
            if (r4 == 0) goto L36
            int r5 = r4.mBackStackNesting
            int r5 = r5 + r7
            r4.mBackStackNesting = r5
            boolean r4 = androidx.fragment.app.G.M(r0)
            if (r4 == 0) goto L36
            androidx.fragment.app.o r4 = r3.f30996b
            java.util.Objects.toString(r4)
            androidx.fragment.app.o r3 = r3.f30996b
            int r3 = r3.mBackStackNesting
        L36:
            int r2 = r2 + 1
            goto L16
        L39:
            return
    }

    @Override // androidx.fragment.app.G.k
    public final int getId() {
            r0 = this;
            int r0 = r0.f31029t
            return r0
    }

    @Override // androidx.fragment.app.G.k
    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.f30987i
            return r0
    }

    public final int h(boolean r4) {
            r3 = this;
            boolean r0 = r3.f31028s
            if (r0 != 0) goto L3b
            r0 = 2
            boolean r0 = androidx.fragment.app.G.M(r0)
            r1 = 1
            if (r0 == 0) goto L21
            r3.toString()
            androidx.fragment.app.b0 r0 = new androidx.fragment.app.b0
            r0.<init>()
            java.io.PrintWriter r2 = new java.io.PrintWriter
            r2.<init>(r0)
            java.lang.String r0 = "  "
            r3.k(r0, r2, r1)
            r2.close()
        L21:
            r3.f31028s = r1
            boolean r0 = r3.f30985g
            androidx.fragment.app.G r1 = r3.f31027r
            if (r0 == 0) goto L32
            java.util.concurrent.atomic.AtomicInteger r0 = r1.f30889i
            int r0 = r0.getAndIncrement()
            r3.f31029t = r0
            goto L35
        L32:
            r0 = -1
            r3.f31029t = r0
        L35:
            r1.w(r3, r4)
            int r3 = r3.f31029t
            return r3
        L3b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "commit already called"
            r3.<init>(r4)
            throw r3
    }

    public final void i() {
            r2 = this;
            boolean r0 = r2.f30985g
            if (r0 != 0) goto Ld
            r0 = 0
            r2.f30986h = r0
            androidx.fragment.app.G r1 = r2.f31027r
            r1.z(r2, r0)
            return
        Ld:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "This transaction is already being added to the back stack"
            r2.<init>(r0)
            throw r2
    }

    public final void j() {
            r2 = this;
            boolean r0 = r2.f30985g
            if (r0 != 0) goto Le
            r0 = 0
            r2.f30986h = r0
            androidx.fragment.app.G r0 = r2.f31027r
            r1 = 1
            r0.z(r2, r1)
            return
        Le:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "This transaction is already being added to the back stack"
            r2.<init>(r0)
            throw r2
    }

    public final void k(java.lang.String r6, java.io.PrintWriter r7, boolean r8) {
            r5 = this;
            if (r8 == 0) goto Lcc
            r7.print(r6)
            java.lang.String r0 = "mName="
            r7.print(r0)
            java.lang.String r0 = r5.f30987i
            r7.print(r0)
            java.lang.String r0 = " mIndex="
            r7.print(r0)
            int r0 = r5.f31029t
            r7.print(r0)
            java.lang.String r0 = " mCommitted="
            r7.print(r0)
            boolean r0 = r5.f31028s
            r7.println(r0)
            int r0 = r5.f30984f
            if (r0 == 0) goto L38
            r7.print(r6)
            java.lang.String r0 = "mTransition=#"
            r7.print(r0)
            int r0 = r5.f30984f
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r7.print(r0)
        L38:
            int r0 = r5.f30980b
            if (r0 != 0) goto L40
            int r0 = r5.f30981c
            if (r0 == 0) goto L5f
        L40:
            r7.print(r6)
            java.lang.String r0 = "mEnterAnim=#"
            r7.print(r0)
            int r0 = r5.f30980b
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r7.print(r0)
            java.lang.String r0 = " mExitAnim=#"
            r7.print(r0)
            int r0 = r5.f30981c
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r7.println(r0)
        L5f:
            int r0 = r5.f30982d
            if (r0 != 0) goto L67
            int r0 = r5.f30983e
            if (r0 == 0) goto L86
        L67:
            r7.print(r6)
            java.lang.String r0 = "mPopEnterAnim=#"
            r7.print(r0)
            int r0 = r5.f30982d
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r7.print(r0)
            java.lang.String r0 = " mPopExitAnim=#"
            r7.print(r0)
            int r0 = r5.f30983e
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r7.println(r0)
        L86:
            int r0 = r5.f30988j
            if (r0 != 0) goto L8e
            java.lang.CharSequence r0 = r5.f30989k
            if (r0 == 0) goto La9
        L8e:
            r7.print(r6)
            java.lang.String r0 = "mBreadCrumbTitleRes=#"
            r7.print(r0)
            int r0 = r5.f30988j
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r7.print(r0)
            java.lang.String r0 = " mBreadCrumbTitleText="
            r7.print(r0)
            java.lang.CharSequence r0 = r5.f30989k
            r7.println(r0)
        La9:
            int r0 = r5.l
            if (r0 != 0) goto Lb1
            java.lang.CharSequence r0 = r5.f30990m
            if (r0 == 0) goto Lcc
        Lb1:
            r7.print(r6)
            java.lang.String r0 = "mBreadCrumbShortTitleRes=#"
            r7.print(r0)
            int r0 = r5.l
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r7.print(r0)
            java.lang.String r0 = " mBreadCrumbShortTitleText="
            r7.print(r0)
            java.lang.CharSequence r0 = r5.f30990m
            r7.println(r0)
        Lcc:
            java.util.ArrayList<androidx.fragment.app.S$a> r5 = r5.f30979a
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L190
            r7.print(r6)
            java.lang.String r0 = "Operations:"
            r7.println(r0)
            int r0 = r5.size()
            r1 = 0
        Le1:
            if (r1 >= r0) goto L190
            java.lang.Object r2 = r5.get(r1)
            androidx.fragment.app.S$a r2 = (androidx.fragment.app.S.a) r2
            int r3 = r2.f30995a
            switch(r3) {
                case 0: goto L11d;
                case 1: goto L11a;
                case 2: goto L117;
                case 3: goto L114;
                case 4: goto L111;
                case 5: goto L10e;
                case 6: goto L10b;
                case 7: goto L108;
                case 8: goto L105;
                case 9: goto L102;
                case 10: goto Lff;
                default: goto Lee;
            }
        Lee:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "cmd="
            r3.<init>(r4)
            int r4 = r2.f30995a
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            goto L11f
        Lff:
            java.lang.String r3 = "OP_SET_MAX_LIFECYCLE"
            goto L11f
        L102:
            java.lang.String r3 = "UNSET_PRIMARY_NAV"
            goto L11f
        L105:
            java.lang.String r3 = "SET_PRIMARY_NAV"
            goto L11f
        L108:
            java.lang.String r3 = "ATTACH"
            goto L11f
        L10b:
            java.lang.String r3 = "DETACH"
            goto L11f
        L10e:
            java.lang.String r3 = "SHOW"
            goto L11f
        L111:
            java.lang.String r3 = "HIDE"
            goto L11f
        L114:
            java.lang.String r3 = "REMOVE"
            goto L11f
        L117:
            java.lang.String r3 = "REPLACE"
            goto L11f
        L11a:
            java.lang.String r3 = "ADD"
            goto L11f
        L11d:
            java.lang.String r3 = "NULL"
        L11f:
            r7.print(r6)
            java.lang.String r4 = "  Op #"
            r7.print(r4)
            r7.print(r1)
            java.lang.String r4 = ": "
            r7.print(r4)
            r7.print(r3)
            java.lang.String r3 = " "
            r7.print(r3)
            androidx.fragment.app.o r3 = r2.f30996b
            r7.println(r3)
            if (r8 == 0) goto L18c
            int r3 = r2.f30998d
            if (r3 != 0) goto L146
            int r3 = r2.f30999e
            if (r3 == 0) goto L165
        L146:
            r7.print(r6)
            java.lang.String r3 = "enterAnim=#"
            r7.print(r3)
            int r3 = r2.f30998d
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r7.print(r3)
            java.lang.String r3 = " exitAnim=#"
            r7.print(r3)
            int r3 = r2.f30999e
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r7.println(r3)
        L165:
            int r3 = r2.f31000f
            if (r3 != 0) goto L16d
            int r3 = r2.f31001g
            if (r3 == 0) goto L18c
        L16d:
            r7.print(r6)
            java.lang.String r3 = "popEnterAnim=#"
            r7.print(r3)
            int r3 = r2.f31000f
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r7.print(r3)
            java.lang.String r3 = " popExitAnim=#"
            r7.print(r3)
            int r2 = r2.f31001g
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r7.println(r2)
        L18c:
            int r1 = r1 + 1
            goto Le1
        L190:
            return
    }

    public final androidx.fragment.app.C2853a l(androidx.fragment.app.ComponentCallbacksC2867o r3) {
            r2 = this;
            androidx.fragment.app.G r0 = r3.mFragmentManager
            if (r0 == 0) goto L26
            androidx.fragment.app.G r1 = r2.f31027r
            if (r0 != r1) goto L9
            goto L26
        L9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot hide Fragment attached to a different FragmentManager. Fragment "
            r0.<init>(r1)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            java.lang.String r3 = " is already attached to a FragmentManager."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L26:
            androidx.fragment.app.S$a r0 = new androidx.fragment.app.S$a
            r1 = 4
            r0.<init>(r3, r1)
            r2.b(r0)
            return r2
    }

    public final androidx.fragment.app.C2853a m(androidx.fragment.app.ComponentCallbacksC2867o r3) {
            r2 = this;
            androidx.fragment.app.G r0 = r3.mFragmentManager
            if (r0 == 0) goto L26
            androidx.fragment.app.G r1 = r2.f31027r
            if (r0 != r1) goto L9
            goto L26
        L9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot remove Fragment attached to a different FragmentManager. Fragment "
            r0.<init>(r1)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            java.lang.String r3 = " is already attached to a FragmentManager."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L26:
            androidx.fragment.app.S$a r0 = new androidx.fragment.app.S$a
            r1 = 3
            r0.<init>(r3, r1)
            r2.b(r0)
            return r2
    }

    public final androidx.fragment.app.C2853a n(androidx.fragment.app.ComponentCallbacksC2867o r4, androidx.lifecycle.AbstractC2922u.b r5) {
            r3 = this;
            androidx.fragment.app.G r0 = r4.mFragmentManager
            androidx.fragment.app.G r1 = r3.f31027r
            if (r0 != r1) goto L5c
            androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            java.lang.String r1 = "Cannot set maximum Lifecycle to "
            if (r5 != r0) goto L29
            int r0 = r4.mState
            r2 = -1
            if (r0 > r2) goto L12
            goto L29
        L12:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r1)
            r4.append(r5)
            java.lang.String r5 = " after the Fragment has been created"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L29:
            androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r5 == r0) goto L45
            androidx.fragment.app.S$a r0 = new androidx.fragment.app.S$a
            r0.<init>()
            r1 = 10
            r0.f30995a = r1
            r0.f30996b = r4
            r1 = 0
            r0.f30997c = r1
            androidx.lifecycle.u$b r4 = r4.mMaxState
            r0.f31002h = r4
            r0.f31003i = r5
            r3.b(r0)
            return r3
        L45:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r1)
            r4.append(r5)
            java.lang.String r5 = ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L5c:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Cannot setMaxLifecycle for Fragment not attached to FragmentManager "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public final androidx.fragment.app.C2853a o(androidx.fragment.app.ComponentCallbacksC2867o r3) {
            r2 = this;
            if (r3 == 0) goto L28
            androidx.fragment.app.G r0 = r3.mFragmentManager
            if (r0 == 0) goto L28
            androidx.fragment.app.G r1 = r2.f31027r
            if (r0 != r1) goto Lb
            goto L28
        Lb:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment "
            r0.<init>(r1)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            java.lang.String r3 = " is already attached to a FragmentManager."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L28:
            androidx.fragment.app.S$a r0 = new androidx.fragment.app.S$a
            r1 = 8
            r0.<init>(r3, r1)
            r2.b(r0)
            return r2
    }

    public final androidx.fragment.app.C2853a p(androidx.fragment.app.ComponentCallbacksC2867o r3) {
            r2 = this;
            androidx.fragment.app.G r0 = r3.mFragmentManager
            if (r0 == 0) goto L26
            androidx.fragment.app.G r1 = r2.f31027r
            if (r0 != r1) goto L9
            goto L26
        L9:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot show Fragment attached to a different FragmentManager. Fragment "
            r0.<init>(r1)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            java.lang.String r3 = " is already attached to a FragmentManager."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L26:
            androidx.fragment.app.S$a r0 = new androidx.fragment.app.S$a
            r1 = 5
            r0.<init>(r3, r1)
            r2.b(r0)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 128(0x80, float:1.8E-43)
            r0.<init>(r1)
            java.lang.String r1 = "BackStackEntry{"
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r2)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            int r1 = r2.f31029t
            if (r1 < 0) goto L25
            java.lang.String r1 = " #"
            r0.append(r1)
            int r1 = r2.f31029t
            r0.append(r1)
        L25:
            java.lang.String r1 = r2.f30987i
            if (r1 == 0) goto L33
            java.lang.String r1 = " "
            r0.append(r1)
            java.lang.String r2 = r2.f30987i
            r0.append(r2)
        L33:
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
