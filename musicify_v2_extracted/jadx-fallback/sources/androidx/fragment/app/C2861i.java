package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2861i extends androidx.fragment.app.d0 {

    /* JADX INFO: renamed from: androidx.fragment.app.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.fragment.app.C2861i.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f31079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f31080d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public androidx.fragment.app.C2872u.a f31081e;

        public a(androidx.fragment.app.d0.b r1, p352r2.d r2, boolean r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.f31079c = r3
                return
        }

        public final androidx.fragment.app.C2872u.a c(android.content.Context r9) {
                r8 = this;
                boolean r0 = r8.f31080d
                if (r0 == 0) goto L7
                androidx.fragment.app.u$a r8 = r8.f31081e
                return r8
            L7:
                androidx.fragment.app.d0$b r0 = r8.f31082a
                androidx.fragment.app.d0$b$b r1 = r0.f31058a
                androidx.fragment.app.d0$b$b r2 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE
                r3 = 0
                r4 = 1
                if (r1 != r2) goto L13
                r1 = r4
                goto L14
            L13:
                r1 = r3
            L14:
                androidx.fragment.app.o r0 = r0.f31060c
                int r2 = r0.getNextTransition()
                boolean r5 = r8.f31079c
                if (r5 == 0) goto L2a
                if (r1 == 0) goto L25
                int r5 = r0.getPopEnterAnim()
                goto L35
            L25:
                int r5 = r0.getPopExitAnim()
                goto L35
            L2a:
                if (r1 == 0) goto L31
                int r5 = r0.getEnterAnim()
                goto L35
            L31:
                int r5 = r0.getExitAnim()
            L35:
                r0.setAnimations(r3, r3, r3, r3)
                android.view.ViewGroup r3 = r0.mContainer
                r6 = 0
                if (r3 == 0) goto L4b
                r7 = 2131364709(0x7f0a0b65, float:1.8349263E38)
                java.lang.Object r3 = r3.getTag(r7)
                if (r3 == 0) goto L4b
                android.view.ViewGroup r3 = r0.mContainer
                r3.setTag(r7, r6)
            L4b:
                android.view.ViewGroup r3 = r0.mContainer
                if (r3 == 0) goto L57
                android.animation.LayoutTransition r3 = r3.getLayoutTransition()
                if (r3 == 0) goto L57
                goto L10b
            L57:
                android.view.animation.Animation r3 = r0.onCreateAnimation(r2, r1, r5)
                if (r3 == 0) goto L64
                androidx.fragment.app.u$a r6 = new androidx.fragment.app.u$a
                r6.<init>(r3)
                goto L10b
            L64:
                android.animation.Animator r0 = r0.onCreateAnimator(r2, r1, r5)
                if (r0 == 0) goto L71
                androidx.fragment.app.u$a r6 = new androidx.fragment.app.u$a
                r6.<init>(r0)
                goto L10b
            L71:
                if (r5 != 0) goto Lce
                if (r2 == 0) goto Lce
                r0 = 4097(0x1001, float:5.741E-42)
                if (r2 == r0) goto Lc4
                r0 = 8194(0x2002, float:1.1482E-41)
                if (r2 == r0) goto Lba
                r0 = 8197(0x2005, float:1.1486E-41)
                if (r2 == r0) goto La8
                r0 = 4099(0x1003, float:5.744E-42)
                if (r2 == r0) goto L9e
                r0 = 4100(0x1004, float:5.745E-42)
                if (r2 == r0) goto L8c
                r0 = -1
            L8a:
                r5 = r0
                goto Lce
            L8c:
                if (r1 == 0) goto L96
                r0 = 16842936(0x10100b8, float:2.3694074E-38)
                int r0 = androidx.fragment.app.C2872u.a(r9, r0)
                goto L8a
            L96:
                r0 = 16842937(0x10100b9, float:2.3694076E-38)
                int r0 = androidx.fragment.app.C2872u.a(r9, r0)
                goto L8a
            L9e:
                if (r1 == 0) goto La4
                r0 = 2130837509(0x7f020005, float:1.7279974E38)
                goto L8a
            La4:
                r0 = 2130837510(0x7f020006, float:1.7279976E38)
                goto L8a
            La8:
                if (r1 == 0) goto Lb2
                r0 = 16842938(0x10100ba, float:2.369408E-38)
                int r0 = androidx.fragment.app.C2872u.a(r9, r0)
                goto L8a
            Lb2:
                r0 = 16842939(0x10100bb, float:2.3694082E-38)
                int r0 = androidx.fragment.app.C2872u.a(r9, r0)
                goto L8a
            Lba:
                if (r1 == 0) goto Lc0
                r0 = 2130837507(0x7f020003, float:1.727997E38)
                goto L8a
            Lc0:
                r0 = 2130837508(0x7f020004, float:1.7279972E38)
                goto L8a
            Lc4:
                if (r1 == 0) goto Lca
                r0 = 2130837511(0x7f020007, float:1.7279978E38)
                goto L8a
            Lca:
                r0 = 2130837512(0x7f020008, float:1.727998E38)
                goto L8a
            Lce:
                if (r5 == 0) goto L10b
                android.content.res.Resources r0 = r9.getResources()
                java.lang.String r0 = r0.getResourceTypeName(r5)
                java.lang.String r1 = "anim"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto Lef
                android.view.animation.Animation r1 = android.view.animation.AnimationUtils.loadAnimation(r9, r5)     // Catch: android.content.res.Resources.NotFoundException -> Led java.lang.RuntimeException -> Lef
                if (r1 == 0) goto L10b
                androidx.fragment.app.u$a r2 = new androidx.fragment.app.u$a     // Catch: android.content.res.Resources.NotFoundException -> Led java.lang.RuntimeException -> Lef
                r2.<init>(r1)     // Catch: android.content.res.Resources.NotFoundException -> Led java.lang.RuntimeException -> Lef
            Leb:
                r6 = r2
                goto L10b
            Led:
                r8 = move-exception
                throw r8
            Lef:
                android.animation.Animator r1 = android.animation.AnimatorInflater.loadAnimator(r9, r5)     // Catch: java.lang.RuntimeException -> Lfb
                if (r1 == 0) goto L10b
                androidx.fragment.app.u$a r2 = new androidx.fragment.app.u$a     // Catch: java.lang.RuntimeException -> Lfb
                r2.<init>(r1)     // Catch: java.lang.RuntimeException -> Lfb
                goto Leb
            Lfb:
                r1 = move-exception
                if (r0 != 0) goto L10a
                android.view.animation.Animation r9 = android.view.animation.AnimationUtils.loadAnimation(r9, r5)
                if (r9 == 0) goto L10b
                androidx.fragment.app.u$a r6 = new androidx.fragment.app.u$a
                r6.<init>(r9)
                goto L10b
            L10a:
                throw r1
            L10b:
                r8.f31081e = r6
                r8.f31080d = r4
                return r6
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.fragment.app.d0.b f31082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p352r2.d f31083b;

        public b(androidx.fragment.app.d0.b r1, p352r2.d r2) {
                r0 = this;
                r0.<init>()
                r0.f31082a = r1
                r0.f31083b = r2
                return
        }

        public final void a() {
                r2 = this;
                androidx.fragment.app.d0$b r0 = r2.f31082a
                r2.d r2 = r2.f31083b
                java.util.LinkedHashSet r1 = r0.f31062e
                boolean r2 = r1.remove(r2)
                if (r2 == 0) goto L15
                boolean r2 = r1.isEmpty()
                if (r2 == 0) goto L15
                r0.b()
            L15:
                return
        }

        public final boolean b() {
                r3 = this;
                androidx.fragment.app.d0$b$b$a r0 = androidx.fragment.app.d0.b.EnumC0356b.Companion
                androidx.fragment.app.d0$b r3 = r3.f31082a
                androidx.fragment.app.o r1 = r3.f31060c
                android.view.View r1 = r1.mView
                java.lang.String r2 = "operation.fragment.mView"
                kotlin.jvm.internal.l.f(r1, r2)
                r0.getClass()
                androidx.fragment.app.d0$b$b r0 = androidx.fragment.app.d0.b.EnumC0356b.a.a(r1)
                androidx.fragment.app.d0$b$b r3 = r3.f31058a
                if (r0 == r3) goto L21
                androidx.fragment.app.d0$b$b r1 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE
                if (r0 == r1) goto L1f
                if (r3 == r1) goto L1f
                goto L21
            L1f:
                r3 = 0
                return r3
            L21:
                r3 = 1
                return r3
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends androidx.fragment.app.C2861i.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Object f31084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f31085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.Object f31086e;

        public c(androidx.fragment.app.d0.b r3, p352r2.d r4, boolean r5, boolean r6) {
                r2 = this;
                r2.<init>(r3, r4)
                androidx.fragment.app.d0$b$b r4 = r3.f31058a
                androidx.fragment.app.d0$b$b r0 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE
                androidx.fragment.app.o r1 = r3.f31060c
                if (r4 != r0) goto L17
                if (r5 == 0) goto L12
                java.lang.Object r4 = r1.getReenterTransition()
                goto L22
            L12:
                java.lang.Object r4 = r1.getEnterTransition()
                goto L22
            L17:
                if (r5 == 0) goto L1e
                java.lang.Object r4 = r1.getReturnTransition()
                goto L22
            L1e:
                java.lang.Object r4 = r1.getExitTransition()
            L22:
                r2.f31084c = r4
                androidx.fragment.app.d0$b$b r3 = r3.f31058a
                if (r3 != r0) goto L34
                if (r5 == 0) goto L2f
                boolean r3 = r1.getAllowReturnTransitionOverlap()
                goto L35
            L2f:
                boolean r3 = r1.getAllowEnterTransitionOverlap()
                goto L35
            L34:
                r3 = 1
            L35:
                r2.f31085d = r3
                if (r6 == 0) goto L45
                if (r5 == 0) goto L40
                java.lang.Object r3 = r1.getSharedElementReturnTransition()
                goto L46
            L40:
                java.lang.Object r3 = r1.getSharedElementEnterTransition()
                goto L46
            L45:
                r3 = 0
            L46:
                r2.f31086e = r3
                return
        }

        public final androidx.fragment.app.Y c() {
                r4 = this;
                java.lang.Object r0 = r4.f31084c
                androidx.fragment.app.Y r1 = r4.d(r0)
                java.lang.Object r2 = r4.f31086e
                androidx.fragment.app.Y r3 = r4.d(r2)
                if (r1 == 0) goto L3f
                if (r3 == 0) goto L3f
                if (r1 != r3) goto L13
                goto L3f
            L13:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r3 = "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "
                r1.<init>(r3)
                androidx.fragment.app.d0$b r4 = r4.f31082a
                androidx.fragment.app.o r4 = r4.f31060c
                r1.append(r4)
                java.lang.String r4 = " returned Transition "
                r1.append(r4)
                r1.append(r0)
                java.lang.String r4 = " which uses a different Transition  type than its shared element transition "
                r1.append(r4)
                r1.append(r2)
                java.lang.String r4 = r1.toString()
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r4 = r4.toString()
                r0.<init>(r4)
                throw r0
            L3f:
                if (r1 != 0) goto L42
                return r3
            L42:
                return r1
        }

        public final androidx.fragment.app.Y d(java.lang.Object r4) {
                r3 = this;
                if (r4 != 0) goto L4
                r3 = 0
                return r3
            L4:
                androidx.fragment.app.U r0 = androidx.fragment.app.T.f31004a
                if (r0 == 0) goto Ld
                boolean r1 = r4 instanceof android.transition.Transition
                if (r1 == 0) goto Ld
                return r0
            Ld:
                androidx.fragment.app.Y r0 = androidx.fragment.app.T.f31005b
                if (r0 == 0) goto L18
                boolean r1 = r0.e(r4)
                if (r1 == 0) goto L18
                return r0
            L18:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Transition "
                r1.<init>(r2)
                r1.append(r4)
                java.lang.String r4 = " for fragment "
                r1.append(r4)
                androidx.fragment.app.d0$b r3 = r3.f31082a
                androidx.fragment.app.o r3 = r3.f31060c
                r1.append(r3)
                java.lang.String r3 = " is not a valid framework Transition or AndroidX Transition"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.<init>(r3)
                throw r0
        }
    }

    public static void i(android.view.View r4, java.util.ArrayList r5) {
            boolean r0 = r4 instanceof android.view.ViewGroup
            if (r0 == 0) goto L30
            r0 = r4
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r1 = p468x2.G.f82793a
            boolean r1 = r0.isTransitionGroup()
            if (r1 == 0) goto L19
            boolean r0 = r5.contains(r4)
            if (r0 != 0) goto L39
            r5.add(r4)
            return
        L19:
            int r4 = r0.getChildCount()
            r1 = 0
        L1e:
            if (r1 >= r4) goto L39
            android.view.View r2 = r0.getChildAt(r1)
            int r3 = r2.getVisibility()
            if (r3 != 0) goto L2d
            i(r2, r5)
        L2d:
            int r1 = r1 + 1
            goto L1e
        L30:
            boolean r0 = r5.contains(r4)
            if (r0 != 0) goto L39
            r5.add(r4)
        L39:
            return
    }

    public static void j(F.C1093a r4, android.view.View r5) {
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            java.lang.String r0 = x2.E.d.e(r5)
            if (r0 == 0) goto Lb
            r4.put(r0, r5)
        Lb:
            boolean r0 = r5 instanceof android.view.ViewGroup
            if (r0 == 0) goto L28
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            int r0 = r5.getChildCount()
            r1 = 0
        L16:
            if (r1 >= r0) goto L28
            android.view.View r2 = r5.getChildAt(r1)
            int r3 = r2.getVisibility()
            if (r3 != 0) goto L25
            j(r4, r2)
        L25:
            int r1 = r1 + 1
            goto L16
        L28:
            return
    }

    @Override // androidx.fragment.app.d0
    public final void b(java.util.ArrayList r37, boolean r38) {
            r36 = this;
            r1 = r36
            r0 = r38
            java.util.Iterator r3 = r37.iterator()
        L8:
            boolean r4 = r3.hasNext()
            java.lang.String r7 = "operation.fragment.mView"
            if (r4 == 0) goto L30
            java.lang.Object r4 = r3.next()
            r8 = r4
            androidx.fragment.app.d0$b r8 = (androidx.fragment.app.d0.b) r8
            androidx.fragment.app.d0$b$b$a r9 = androidx.fragment.app.d0.b.EnumC0356b.Companion
            androidx.fragment.app.o r10 = r8.f31060c
            android.view.View r10 = r10.mView
            kotlin.jvm.internal.l.f(r10, r7)
            r9.getClass()
            androidx.fragment.app.d0$b$b r9 = androidx.fragment.app.d0.b.EnumC0356b.a.a(r10)
            androidx.fragment.app.d0$b$b r10 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE
            if (r9 != r10) goto L8
            androidx.fragment.app.d0$b$b r8 = r8.f31058a
            if (r8 == r10) goto L8
            goto L31
        L30:
            r4 = 0
        L31:
            r8 = r4
            androidx.fragment.app.d0$b r8 = (androidx.fragment.app.d0.b) r8
            int r3 = r37.size()
            r4 = r37
            java.util.ListIterator r3 = r4.listIterator(r3)
        L3e:
            boolean r9 = r3.hasPrevious()
            if (r9 == 0) goto L64
            java.lang.Object r9 = r3.previous()
            r10 = r9
            androidx.fragment.app.d0$b r10 = (androidx.fragment.app.d0.b) r10
            androidx.fragment.app.d0$b$b$a r11 = androidx.fragment.app.d0.b.EnumC0356b.Companion
            androidx.fragment.app.o r12 = r10.f31060c
            android.view.View r12 = r12.mView
            kotlin.jvm.internal.l.f(r12, r7)
            r11.getClass()
            androidx.fragment.app.d0$b$b r11 = androidx.fragment.app.d0.b.EnumC0356b.a.a(r12)
            androidx.fragment.app.d0$b$b r12 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE
            if (r11 == r12) goto L3e
            androidx.fragment.app.d0$b$b r10 = r10.f31058a
            if (r10 != r12) goto L3e
            goto L65
        L64:
            r9 = 0
        L65:
            androidx.fragment.app.d0$b r9 = (androidx.fragment.app.d0.b) r9
            r10 = 2
            boolean r3 = androidx.fragment.app.G.M(r10)
            if (r3 == 0) goto L74
            java.util.Objects.toString(r8)
            java.util.Objects.toString(r9)
        L74:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.ArrayList r12 = p042bi.v.O0(r4)
            java.lang.Object r13 = p042bi.v.l0(r4)
            androidx.fragment.app.d0$b r13 = (androidx.fragment.app.d0.b) r13
            androidx.fragment.app.o r13 = r13.f31060c
            java.util.Iterator r14 = r4.iterator()
        L8e:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto Lb7
            java.lang.Object r15 = r14.next()
            androidx.fragment.app.d0$b r15 = (androidx.fragment.app.d0.b) r15
            androidx.fragment.app.o r15 = r15.f31060c
            androidx.fragment.app.o$k r15 = r15.mAnimationInfo
            r16 = 1
            androidx.fragment.app.o$k r6 = r13.mAnimationInfo
            r17 = r10
            int r10 = r6.f31117b
            r15.f31117b = r10
            int r10 = r6.f31118c
            r15.f31118c = r10
            int r10 = r6.f31119d
            r15.f31119d = r10
            int r6 = r6.f31120e
            r15.f31120e = r6
            r10 = r17
            goto L8e
        Lb7:
            r17 = r10
            r16 = 1
            java.util.Iterator r4 = r4.iterator()
        Lbf:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L10a
            java.lang.Object r6 = r4.next()
            androidx.fragment.app.d0$b r6 = (androidx.fragment.app.d0.b) r6
            r2.d r13 = new r2.d
            r13.<init>()
            r6.d()
            java.util.LinkedHashSet r14 = r6.f31062e
            r14.add(r13)
            androidx.fragment.app.i$a r15 = new androidx.fragment.app.i$a
            r15.<init>(r6, r13, r0)
            r3.add(r15)
            r2.d r13 = new r2.d
            r13.<init>()
            r6.d()
            r14.add(r13)
            androidx.fragment.app.i$c r14 = new androidx.fragment.app.i$c
            if (r0 == 0) goto Lf6
            if (r6 != r8) goto Lf4
        Lf1:
            r10 = r16
            goto Lf9
        Lf4:
            r10 = 0
            goto Lf9
        Lf6:
            if (r6 != r9) goto Lf4
            goto Lf1
        Lf9:
            r14.<init>(r6, r13, r0, r10)
            r11.add(r14)
            androidx.fragment.app.d r10 = new androidx.fragment.app.d
            r10.<init>(r12, r6, r1)
            java.util.ArrayList r6 = r6.f31061d
            r6.add(r10)
            goto Lbf
        L10a:
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r13 = r11.iterator()
        L118:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L12f
            java.lang.Object r14 = r13.next()
            r15 = r14
            androidx.fragment.app.i$c r15 = (androidx.fragment.app.C2861i.c) r15
            boolean r15 = r15.b()
            if (r15 != 0) goto L118
            r4.add(r14)
            goto L118
        L12f:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r4 = r4.iterator()
        L138:
            boolean r14 = r4.hasNext()
            if (r14 == 0) goto L14f
            java.lang.Object r14 = r4.next()
            r15 = r14
            androidx.fragment.app.i$c r15 = (androidx.fragment.app.C2861i.c) r15
            androidx.fragment.app.Y r15 = r15.c()
            if (r15 == 0) goto L138
            r13.add(r14)
            goto L138
        L14f:
            java.util.Iterator r4 = r13.iterator()
            r13 = 0
        L154:
            boolean r14 = r4.hasNext()
            if (r14 == 0) goto L196
            java.lang.Object r14 = r4.next()
            androidx.fragment.app.i$c r14 = (androidx.fragment.app.C2861i.c) r14
            androidx.fragment.app.Y r15 = r14.c()
            if (r13 == 0) goto L194
            if (r15 != r13) goto L169
            goto L194
        L169:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Mixing framework transitions and AndroidX transitions is not allowed. Fragment "
            r0.<init>(r1)
            androidx.fragment.app.d0$b r1 = r14.f31082a
            androidx.fragment.app.o r1 = r1.f31060c
            r0.append(r1)
            java.lang.String r1 = " returned Transition "
            r0.append(r1)
            java.lang.Object r1 = r14.f31084c
            r0.append(r1)
            java.lang.String r1 = " which uses a different Transition type than other Fragments."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L194:
            r13 = r15
            goto L154
        L196:
            android.view.ViewGroup r14 = r1.f31052a
            if (r13 != 0) goto L1bc
            java.util.Iterator r0 = r11.iterator()
        L19e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1b5
            java.lang.Object r2 = r0.next()
            androidx.fragment.app.i$c r2 = (androidx.fragment.app.C2861i.c) r2
            androidx.fragment.app.d0$b r4 = r2.f31082a
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r6.put(r4, r5)
            r2.a()
            goto L19e
        L1b5:
            r26 = r3
            r7 = r6
            r10 = r9
            r9 = r12
            goto L648
        L1bc:
            android.view.View r4 = new android.view.View
            android.content.Context r15 = r14.getContext()
            r4.<init>(r15)
            android.graphics.Rect r15 = new android.graphics.Rect
            r15.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            F.a r2 = new F.a
            r2.<init>()
            java.util.Iterator r25 = r11.iterator()
            r26 = r3
            r1 = 0
            r3 = 0
            r27 = 0
        L1e3:
            boolean r18 = r25.hasNext()
            if (r18 == 0) goto L4af
            java.lang.Object r18 = r25.next()
            r28 = r11
            r11 = r18
            androidx.fragment.app.i$c r11 = (androidx.fragment.app.C2861i.c) r11
            java.lang.Object r11 = r11.f31086e
            if (r11 == 0) goto L49f
            if (r8 == 0) goto L49f
            if (r9 == 0) goto L49f
            java.lang.Object r3 = r13.f(r11)
            java.lang.Object r3 = r13.r(r3)
            androidx.fragment.app.o r11 = r9.f31060c
            r29 = r1
            java.util.ArrayList r1 = r11.getSharedElementSourceNames()
            r30 = r12
            java.lang.String r12 = "lastIn.fragment.sharedElementSourceNames"
            kotlin.jvm.internal.l.f(r1, r12)
            androidx.fragment.app.o r12 = r8.f31060c
            r31 = r7
            java.util.ArrayList r7 = r12.getSharedElementSourceNames()
            r32 = r6
            java.lang.String r6 = "firstOut.fragment.sharedElementSourceNames"
            kotlin.jvm.internal.l.f(r7, r6)
            java.util.ArrayList r6 = r12.getSharedElementTargetNames()
            r33 = r4
            java.lang.String r4 = "firstOut.fragment.sharedElementTargetNames"
            kotlin.jvm.internal.l.f(r6, r4)
            int r4 = r6.size()
            r34 = r15
            r15 = 0
        L233:
            if (r15 >= r4) goto L252
            r18 = r4
            java.lang.Object r4 = r6.get(r15)
            int r4 = r1.indexOf(r4)
            r19 = r6
            r6 = -1
            if (r4 == r6) goto L24b
            java.lang.Object r6 = r7.get(r15)
            r1.set(r4, r6)
        L24b:
            int r15 = r15 + 1
            r4 = r18
            r6 = r19
            goto L233
        L252:
            java.util.ArrayList r4 = r11.getSharedElementTargetNames()
            java.lang.String r6 = "lastIn.fragment.sharedElementTargetNames"
            kotlin.jvm.internal.l.f(r4, r6)
            if (r0 != 0) goto L26b
            k2.w r6 = r12.getExitTransitionCallback()
            k2.w r7 = r11.getEnterTransitionCallback()
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r6, r7)
            goto L278
        L26b:
            k2.w r6 = r12.getEnterTransitionCallback()
            k2.w r7 = r11.getExitTransitionCallback()
            kotlin.Pair r15 = new kotlin.Pair
            r15.<init>(r6, r7)
        L278:
            java.lang.Object r6 = r15.component1()
            k2.w r6 = (p215k2.w) r6
            java.lang.Object r7 = r15.component2()
            k2.w r7 = (p215k2.w) r7
            int r15 = r1.size()
            r18 = r6
            r6 = 0
        L28b:
            if (r6 >= r15) goto L2a9
            java.lang.Object r19 = r1.get(r6)
            r20 = r7
            r7 = r19
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r19 = r4.get(r6)
            r21 = r6
            r6 = r19
            java.lang.String r6 = (java.lang.String) r6
            r2.put(r7, r6)
            int r6 = r21 + 1
            r7 = r20
            goto L28b
        L2a9:
            r20 = r7
            boolean r6 = androidx.fragment.app.G.M(r17)
            if (r6 == 0) goto L2d3
            java.util.Iterator r6 = r4.iterator()
        L2b5:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L2c2
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            goto L2b5
        L2c2:
            java.util.Iterator r6 = r1.iterator()
        L2c6:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L2d3
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            goto L2c6
        L2d3:
            F.a r6 = new F.a
            r6.<init>()
            android.view.View r7 = r12.mView
            java.lang.String r15 = "firstOut.fragment.mView"
            kotlin.jvm.internal.l.f(r7, r15)
            j(r6, r7)
            r6.p(r1)
            if (r18 == 0) goto L333
            boolean r7 = androidx.fragment.app.G.M(r17)
            if (r7 == 0) goto L2f0
            r8.toString()
        L2f0:
            int r7 = r1.size()
            r24 = -1
            int r7 = r7 + (-1)
            if (r7 < 0) goto L33a
        L2fa:
            int r15 = r7 + (-1)
            java.lang.Object r7 = r1.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r18 = r6.get(r7)
            android.view.View r18 = (android.view.View) r18
            if (r18 != 0) goto L310
            r2.remove(r7)
            r19 = r15
            goto L32b
        L310:
            java.util.WeakHashMap<android.view.View, x2.Q> r19 = p468x2.E.f82782a
            r19 = r15
            java.lang.String r15 = x2.E.d.e(r18)
            boolean r15 = kotlin.jvm.internal.l.c(r7, r15)
            if (r15 != 0) goto L32b
            java.lang.Object r7 = r2.remove(r7)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r15 = x2.E.d.e(r18)
            r2.put(r15, r7)
        L32b:
            if (r19 >= 0) goto L32e
            goto L33a
        L32e:
            r7 = r19
            r24 = -1
            goto L2fa
        L333:
            java.util.Set r7 = r6.keySet()
            r2.p(r7)
        L33a:
            F.a r7 = new F.a
            r7.<init>()
            android.view.View r15 = r11.mView
            r23 = r10
            java.lang.String r10 = "lastIn.fragment.mView"
            kotlin.jvm.internal.l.f(r15, r10)
            j(r7, r15)
            r7.p(r4)
            java.util.Collection r10 = r2.values()
            r7.p(r10)
            if (r20 == 0) goto L3b9
            boolean r10 = androidx.fragment.app.G.M(r17)
            if (r10 == 0) goto L360
            r9.toString()
        L360:
            int r10 = r4.size()
            r24 = -1
            int r10 = r10 + (-1)
            if (r10 < 0) goto L3b6
        L36a:
            int r15 = r10 + (-1)
            java.lang.Object r10 = r4.get(r10)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r18 = r7.get(r10)
            android.view.View r18 = (android.view.View) r18
            r19 = r15
            java.lang.String r15 = "name"
            if (r18 != 0) goto L38d
            kotlin.jvm.internal.l.f(r10, r15)
            java.lang.String r10 = androidx.fragment.app.T.b(r2, r10)
            if (r10 == 0) goto L38a
            r2.remove(r10)
        L38a:
            r20 = r4
            goto L3ab
        L38d:
            java.util.WeakHashMap<android.view.View, x2.Q> r20 = p468x2.E.f82782a
            r20 = r4
            java.lang.String r4 = x2.E.d.e(r18)
            boolean r4 = kotlin.jvm.internal.l.c(r10, r4)
            if (r4 != 0) goto L3ab
            kotlin.jvm.internal.l.f(r10, r15)
            java.lang.String r4 = androidx.fragment.app.T.b(r2, r10)
            if (r4 == 0) goto L3ab
            java.lang.String r10 = x2.E.d.e(r18)
            r2.put(r4, r10)
        L3ab:
            if (r19 >= 0) goto L3af
        L3ad:
            r10 = -1
            goto L3d5
        L3af:
            r10 = r19
            r4 = r20
            r24 = -1
            goto L36a
        L3b6:
            r20 = r4
            goto L3ad
        L3b9:
            r20 = r4
            androidx.fragment.app.U r4 = androidx.fragment.app.T.f31004a
            int r4 = r2.f3590c
            int r4 = r4 + (-1)
            r10 = -1
        L3c2:
            if (r10 >= r4) goto L3d5
            java.lang.Object r15 = r2.l(r4)
            java.lang.String r15 = (java.lang.String) r15
            boolean r15 = r7.containsKey(r15)
            if (r15 != 0) goto L3d3
            r2.j(r4)
        L3d3:
            int r4 = r4 + r10
            goto L3c2
        L3d5:
            java.util.Set r4 = r2.keySet()
            java.util.Set r15 = r6.entrySet()
            androidx.fragment.app.j r10 = new androidx.fragment.app.j
            r10.<init>(r4)
            r4 = 0
            p042bi.s.H(r15, r10, r4)
            java.util.Collection r10 = r2.values()
            java.util.Set r15 = r7.entrySet()
            androidx.fragment.app.j r4 = new androidx.fragment.app.j
            r4.<init>(r10)
            r10 = 0
            p042bi.s.H(r15, r4, r10)
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L416
            r5.clear()
            r23.clear()
            r10 = r23
            r11 = r28
            r1 = r29
            r12 = r30
            r7 = r31
            r6 = r32
            r4 = r33
            r15 = r34
            r3 = 0
            goto L1e3
        L416:
            androidx.fragment.app.T.a(r11, r12, r0, r6)
            androidx.fragment.app.g r4 = new androidx.fragment.app.g
            r4.<init>(r9, r8, r0, r7)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r14, r4)
            java.util.Collection r4 = r6.values()
            r5.addAll(r4)
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto L43f
            r4 = 0
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r1 = r6.get(r1)
            android.view.View r1 = (android.view.View) r1
            r13.m(r1, r3)
            goto L441
        L43f:
            r1 = r29
        L441:
            java.util.Collection r4 = r7.values()
            r6 = r23
            r6.addAll(r4)
            boolean r4 = r20.isEmpty()
            if (r4 != 0) goto L470
            r10 = r20
            r4 = 0
            java.lang.Object r10 = r10.get(r4)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r4 = r7.get(r10)
            android.view.View r4 = (android.view.View) r4
            if (r4 == 0) goto L470
            C3.c r7 = new C3.c
            r10 = r34
            r7.<init>(r13, r4, r10)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r14, r7)
            r27 = r16
        L46d:
            r4 = r33
            goto L473
        L470:
            r10 = r34
            goto L46d
        L473:
            r13.p(r3, r4, r5)
            r20 = 0
            r21 = 0
            r22 = r3
            r19 = r3
            r23 = r6
            r18 = r13
            r18.l(r19, r20, r21, r22, r23)
            r15 = r18
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r7 = r32
            r7.put(r8, r3)
            r7.put(r9, r3)
            r13 = r15
            r3 = r19
            r11 = r28
        L496:
            r12 = r30
            r15 = r10
            r10 = r6
            r6 = r7
            r7 = r31
            goto L1e3
        L49f:
            r29 = r1
            r31 = r7
            r30 = r12
            r7 = r6
            r6 = r10
            r10 = r15
            r15 = r13
            r13 = r15
            r11 = r28
            r1 = r29
            goto L496
        L4af:
            r29 = r1
            r31 = r7
            r28 = r11
            r30 = r12
            r7 = r6
            r6 = r10
            r10 = r15
            r15 = r13
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r28.iterator()
            r11 = 0
            r12 = 0
        L4c6:
            boolean r13 = r1.hasNext()
            if (r13 == 0) goto L5bf
            java.lang.Object r13 = r1.next()
            androidx.fragment.app.i$c r13 = (androidx.fragment.app.C2861i.c) r13
            boolean r18 = r13.b()
            r38 = r1
            androidx.fragment.app.d0$b r1 = r13.f31082a
            if (r18 == 0) goto L4e7
            r24 = r2
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r7.put(r1, r2)
            r13.a()
            goto L506
        L4e7:
            r24 = r2
            java.lang.Object r2 = r13.f31084c
            java.lang.Object r2 = r15.f(r2)
            if (r3 == 0) goto L4f8
            if (r1 == r8) goto L4f5
            if (r1 != r9) goto L4f8
        L4f5:
            r18 = r16
            goto L4fa
        L4f8:
            r18 = 0
        L4fa:
            if (r2 != 0) goto L50b
            if (r18 != 0) goto L506
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r7.put(r1, r2)
            r13.a()
        L506:
            r1 = r38
            r2 = r24
            goto L4c6
        L50b:
            r25 = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r32 = r6
            androidx.fragment.app.o r6 = r1.f31060c
            r33 = r9
            android.view.View r9 = r6.mView
            r34 = r3
            r3 = r31
            kotlin.jvm.internal.l.f(r9, r3)
            i(r9, r5)
            if (r18 == 0) goto L53b
            if (r1 != r8) goto L532
            java.util.Set r9 = p042bi.v.R0(r25)
            java.util.Collection r9 = (java.util.Collection) r9
            r5.removeAll(r9)
            goto L53b
        L532:
            java.util.Set r9 = p042bi.v.R0(r32)
            java.util.Collection r9 = (java.util.Collection) r9
            r5.removeAll(r9)
        L53b:
            boolean r9 = r5.isEmpty()
            if (r9 == 0) goto L54b
            r15.a(r4, r2)
            r31 = r3
        L546:
            r18 = r4
            r9 = r30
            goto L583
        L54b:
            r15.b(r2, r5)
            r22 = 0
            r23 = 0
            r20 = r2
            r19 = r2
            r21 = r5
            r18 = r15
            r18.l(r19, r20, r21, r22, r23)
            androidx.fragment.app.d0$b$b r9 = r1.f31058a
            r31 = r3
            androidx.fragment.app.d0$b$b r3 = androidx.fragment.app.d0.b.EnumC0356b.GONE
            if (r9 != r3) goto L546
            r9 = r30
            r9.remove(r1)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r5)
            r18 = r4
            android.view.View r4 = r6.mView
            r3.remove(r4)
            android.view.View r4 = r6.mView
            r15.k(r2, r4, r3)
            androidx.fragment.app.h r3 = new androidx.fragment.app.h
            r3.<init>(r5)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r14, r3)
        L583:
            androidx.fragment.app.d0$b$b r3 = r1.f31058a
            androidx.fragment.app.d0$b$b r4 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE
            if (r3 != r4) goto L594
            r0.addAll(r5)
            if (r27 == 0) goto L591
            r15.n(r2, r10)
        L591:
            r3 = r29
            goto L599
        L594:
            r3 = r29
            r15.m(r3, r2)
        L599:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r7.put(r1, r4)
            boolean r1 = r13.f31085d
            if (r1 == 0) goto L5ba
            java.lang.Object r11 = r15.j(r11, r2)
        L5a6:
            r1 = r38
            r29 = r3
            r30 = r9
            r4 = r18
            r2 = r24
            r5 = r25
            r6 = r32
            r9 = r33
            r3 = r34
            goto L4c6
        L5ba:
            java.lang.Object r12 = r15.j(r12, r2)
            goto L5a6
        L5bf:
            r24 = r2
            r1 = r3
            r25 = r5
            r32 = r6
            r33 = r9
            r9 = r30
            java.lang.Object r2 = r15.i(r11, r12, r1)
            if (r2 != 0) goto L5d4
            r10 = r33
            goto L648
        L5d4:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r28.iterator()
        L5dd:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L5f4
            java.lang.Object r5 = r4.next()
            r6 = r5
            androidx.fragment.app.i$c r6 = (androidx.fragment.app.C2861i.c) r6
            boolean r6 = r6.b()
            if (r6 != 0) goto L5dd
            r3.add(r5)
            goto L5dd
        L5f4:
            java.util.Iterator r3 = r3.iterator()
        L5f8:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L63e
            java.lang.Object r4 = r3.next()
            androidx.fragment.app.i$c r4 = (androidx.fragment.app.C2861i.c) r4
            java.lang.Object r5 = r4.f31084c
            androidx.fragment.app.d0$b r6 = r4.f31082a
            r10 = r33
            if (r1 == 0) goto L613
            if (r6 == r8) goto L610
            if (r6 != r10) goto L613
        L610:
            r11 = r16
            goto L614
        L613:
            r11 = 0
        L614:
            if (r5 != 0) goto L618
            if (r11 == 0) goto L63b
        L618:
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            boolean r5 = r14.isLaidOut()
            if (r5 != 0) goto L630
            boolean r5 = androidx.fragment.app.G.M(r17)
            if (r5 == 0) goto L62c
            java.util.Objects.toString(r14)
            java.util.Objects.toString(r6)
        L62c:
            r4.a()
            goto L63b
        L630:
            C3.e r5 = new C3.e
            r11 = 3
            r5.<init>(r4, r11, r6)
            r2.d r4 = r4.f31083b
            r15.o(r2, r4, r5)
        L63b:
            r33 = r10
            goto L5f8
        L63e:
            r10 = r33
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r3 = r14.isLaidOut()
            if (r3 != 0) goto L64b
        L648:
            r12 = 0
            goto L738
        L64b:
            r3 = 4
            androidx.fragment.app.T.c(r3, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r32.size()
            r5 = 0
        L659:
            if (r5 >= r4) goto L675
            r6 = r32
            java.lang.Object r11 = r6.get(r5)
            android.view.View r11 = (android.view.View) r11
            java.util.WeakHashMap<android.view.View, x2.Q> r12 = p468x2.E.f82782a
            java.lang.String r12 = x2.E.d.e(r11)
            r3.add(r12)
            r12 = 0
            x2.E.d.n(r11, r12)
            int r5 = r5 + 1
            r32 = r6
            goto L659
        L675:
            r6 = r32
            boolean r4 = androidx.fragment.app.G.M(r17)
            if (r4 == 0) goto L6b5
            java.util.Iterator r4 = r25.iterator()
        L681:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L699
            java.lang.Object r5 = r4.next()
            java.lang.String r11 = "sharedElementFirstOutViews"
            kotlin.jvm.internal.l.f(r5, r11)
            android.view.View r5 = (android.view.View) r5
            r5.toString()
            x2.E.d.e(r5)
            goto L681
        L699:
            java.util.Iterator r4 = r6.iterator()
        L69d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L6b5
            java.lang.Object r5 = r4.next()
            java.lang.String r11 = "sharedElementLastInViews"
            kotlin.jvm.internal.l.f(r5, r11)
            android.view.View r5 = (android.view.View) r5
            r5.toString()
            x2.E.d.e(r5)
            goto L69d
        L6b5:
            r15.c(r14, r2)
            int r2 = r6.size()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = 0
        L6c2:
            if (r5 >= r2) goto L71b
            r11 = r25
            java.lang.Object r12 = r11.get(r5)
            android.view.View r12 = (android.view.View) r12
            java.util.WeakHashMap<android.view.View, x2.Q> r13 = p468x2.E.f82782a
            java.lang.String r13 = x2.E.d.e(r12)
            r4.add(r13)
            if (r13 != 0) goto L6e0
            r19 = r2
            r23 = r4
            r18 = r5
            r12 = r24
            goto L710
        L6e0:
            r23 = r4
            r4 = 0
            x2.E.d.n(r12, r4)
            r12 = r24
            java.lang.Object r18 = r12.get(r13)
            r4 = r18
            java.lang.String r4 = (java.lang.String) r4
            r18 = r5
            r5 = 0
        L6f3:
            r19 = r2
            if (r5 >= r2) goto L710
            java.lang.Object r2 = r3.get(r5)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L70b
            java.lang.Object r2 = r6.get(r5)
            android.view.View r2 = (android.view.View) r2
            x2.E.d.n(r2, r13)
            goto L710
        L70b:
            int r5 = r5 + 1
            r2 = r19
            goto L6f3
        L710:
            int r5 = r18 + 1
            r25 = r11
            r24 = r12
            r2 = r19
            r4 = r23
            goto L6c2
        L71b:
            r19 = r2
            r23 = r4
            r11 = r25
            androidx.fragment.app.X r18 = new androidx.fragment.app.X
            r21 = r3
            r20 = r6
            r22 = r11
            r18.<init>(r19, r20, r21, r22, r23)
            r2 = r18
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r14, r2)
            r12 = 0
            androidx.fragment.app.T.c(r12, r0)
            r15.q(r1, r11, r6)
        L738:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r6 = r7.containsValue(r0)
            android.content.Context r11 = r14.getContext()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r15 = r26.iterator()
            r4 = r12
        L74c:
            boolean r0 = r15.hasNext()
            java.lang.String r1 = "context"
            if (r0 == 0) goto L7de
            java.lang.Object r0 = r15.next()
            r5 = r0
            androidx.fragment.app.i$a r5 = (androidx.fragment.app.C2861i.a) r5
            boolean r0 = r5.b()
            if (r0 == 0) goto L766
            r5.a()
        L764:
            r2 = r4
            goto L798
        L766:
            kotlin.jvm.internal.l.f(r11, r1)
            androidx.fragment.app.u$a r0 = r5.c(r11)
            if (r0 != 0) goto L773
            r5.a()
            goto L764
        L773:
            android.animation.Animator r0 = r0.f31151b
            if (r0 != 0) goto L77b
            r13.add(r5)
            goto L764
        L77b:
            r2 = r4
            androidx.fragment.app.d0$b r4 = r5.f31082a
            java.lang.Object r1 = r7.get(r4)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            androidx.fragment.app.o r3 = r4.f31060c
            if (r1 == 0) goto L79a
            boolean r0 = androidx.fragment.app.G.M(r17)
            if (r0 == 0) goto L795
            java.util.Objects.toString(r3)
        L795:
            r5.a()
        L798:
            r4 = r2
            goto L74c
        L79a:
            androidx.fragment.app.d0$b$b r1 = r4.f31058a
            androidx.fragment.app.d0$b$b r2 = androidx.fragment.app.d0.b.EnumC0356b.GONE
            if (r1 != r2) goto L7a3
            r1 = r16
            goto L7a4
        L7a3:
            r1 = r12
        L7a4:
            if (r1 == 0) goto L7a9
            r9.remove(r4)
        L7a9:
            android.view.View r2 = r3.mView
            r14.startViewTransition(r2)
            r3 = r0
            androidx.fragment.app.k r0 = new androidx.fragment.app.k
            r12 = r3
            r3 = r1
            r1 = r36
            r0.<init>(r1, r2, r3, r4, r5)
            r35 = r1
            r1 = r0
            r0 = r35
            r12.addListener(r1)
            r12.setTarget(r2)
            r12.start()
            boolean r1 = androidx.fragment.app.G.M(r17)
            if (r1 == 0) goto L7cf
            r4.toString()
        L7cf:
            androidx.fragment.app.e r1 = new androidx.fragment.app.e
            r1.<init>(r12, r4)
            r2.d r2 = r5.f31083b
            r2.a(r1)
            r4 = r16
            r12 = 0
            goto L74c
        L7de:
            r0 = r36
            r2 = r4
            java.util.Iterator r3 = r13.iterator()
        L7e5:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L864
            java.lang.Object r4 = r3.next()
            androidx.fragment.app.i$a r4 = (androidx.fragment.app.C2861i.a) r4
            androidx.fragment.app.d0$b r5 = r4.f31082a
            androidx.fragment.app.o r7 = r5.f31060c
            if (r6 == 0) goto L804
            boolean r5 = androidx.fragment.app.G.M(r17)
            if (r5 == 0) goto L800
            java.util.Objects.toString(r7)
        L800:
            r4.a()
            goto L7e5
        L804:
            if (r2 == 0) goto L813
            boolean r5 = androidx.fragment.app.G.M(r17)
            if (r5 == 0) goto L80f
            java.util.Objects.toString(r7)
        L80f:
            r4.a()
            goto L7e5
        L813:
            android.view.View r7 = r7.mView
            kotlin.jvm.internal.l.f(r11, r1)
            androidx.fragment.app.u$a r12 = r4.c(r11)
            java.lang.String r13 = "Required value was null."
            if (r12 == 0) goto L85e
            android.view.animation.Animation r12 = r12.f31150a
            if (r12 == 0) goto L858
            androidx.fragment.app.d0$b$b r13 = r5.f31058a
            androidx.fragment.app.d0$b$b r15 = androidx.fragment.app.d0.b.EnumC0356b.REMOVED
            if (r13 == r15) goto L831
            r7.startAnimation(r12)
            r4.a()
            goto L84d
        L831:
            r14.startViewTransition(r7)
            androidx.fragment.app.u$b r13 = new androidx.fragment.app.u$b
            r13.<init>(r12, r14, r7)
            androidx.fragment.app.m r12 = new androidx.fragment.app.m
            r12.<init>(r7, r4, r0, r5)
            r13.setAnimationListener(r12)
            r7.startAnimation(r13)
            boolean r12 = androidx.fragment.app.G.M(r17)
            if (r12 == 0) goto L84d
            r5.toString()
        L84d:
            androidx.fragment.app.f r12 = new androidx.fragment.app.f
            r12.<init>(r7, r4, r0, r5)
            r2.d r4 = r4.f31083b
            r4.a(r12)
            goto L7e5
        L858:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r13)
            throw r0
        L85e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r13)
            throw r0
        L864:
            java.util.Iterator r0 = r9.iterator()
        L868:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L883
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.d0$b r1 = (androidx.fragment.app.d0.b) r1
            androidx.fragment.app.o r2 = r1.f31060c
            android.view.View r2 = r2.mView
            androidx.fragment.app.d0$b$b r1 = r1.f31058a
            java.lang.String r3 = "view"
            kotlin.jvm.internal.l.f(r2, r3)
            r1.a(r2)
            goto L868
        L883:
            r9.clear()
            boolean r0 = androidx.fragment.app.G.M(r17)
            if (r0 == 0) goto L892
            java.util.Objects.toString(r8)
            java.util.Objects.toString(r10)
        L892:
            return
    }
}
