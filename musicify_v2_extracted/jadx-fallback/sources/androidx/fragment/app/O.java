package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.fragment.app.A f30962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.fragment.app.Q f30963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.fragment.app.ComponentCallbacksC2867o f30964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30966e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f30967a;

        public a(android.view.View r1) {
                r0 = this;
                r0.<init>()
                r0.f30967a = r1
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r1) {
                r0 = this;
                android.view.View r1 = r0.f30967a
                r1.removeOnAttachStateChangeListener(r0)
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                x2.E.c.b(r1)
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30968a = null;

        static {
                androidx.lifecycle.u$b[] r0 = androidx.lifecycle.AbstractC2922u.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.fragment.app.O.b.f30968a = r0
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.RESUMED     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = androidx.fragment.app.O.b.f30968a     // Catch: java.lang.NoSuchFieldError -> L1d
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.STARTED     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = androidx.fragment.app.O.b.f30968a     // Catch: java.lang.NoSuchFieldError -> L28
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.CREATED     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = androidx.fragment.app.O.b.f30968a     // Catch: java.lang.NoSuchFieldError -> L33
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    public O(androidx.fragment.app.A r2, androidx.fragment.app.Q r3, androidx.fragment.app.ComponentCallbacksC2867o r4) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f30965d = r0
            r0 = -1
            r1.f30966e = r0
            r1.f30962a = r2
            r1.f30963b = r3
            r1.f30964c = r4
            return
    }

    public O(androidx.fragment.app.A r3, androidx.fragment.app.Q r4, androidx.fragment.app.ComponentCallbacksC2867o r5, android.os.Bundle r6) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f30965d = r0
            r1 = -1
            r2.f30966e = r1
            r2.f30962a = r3
            r2.f30963b = r4
            r2.f30964c = r5
            r2 = 0
            r5.mSavedViewState = r2
            r5.mSavedViewRegistryState = r2
            r5.mBackStackNesting = r0
            r5.mInLayout = r0
            r5.mAdded = r0
            androidx.fragment.app.o r3 = r5.mTarget
            if (r3 == 0) goto L21
            java.lang.String r3 = r3.mWho
            goto L22
        L21:
            r3 = r2
        L22:
            r5.mTargetWho = r3
            r5.mTarget = r2
            r5.mSavedFragmentState = r6
            java.lang.String r2 = "arguments"
            android.os.Bundle r2 = r6.getBundle(r2)
            r5.mArguments = r2
            return
    }

    public O(androidx.fragment.app.A r2, androidx.fragment.app.Q r3, java.lang.ClassLoader r4, androidx.fragment.app.C2875x r5, android.os.Bundle r6) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f30965d = r0
            r0 = -1
            r1.f30966e = r0
            r1.f30962a = r2
            r1.f30963b = r3
            java.lang.String r2 = "state"
            android.os.Parcelable r2 = r6.getParcelable(r2)
            androidx.fragment.app.N r2 = (androidx.fragment.app.N) r2
            androidx.fragment.app.o r2 = r2.a(r5, r4)
            r1.f30964c = r2
            r2.mSavedFragmentState = r6
            java.lang.String r1 = "arguments"
            android.os.Bundle r1 = r6.getBundle(r1)
            if (r1 == 0) goto L28
            r1.setClassLoader(r4)
        L28:
            r2.setArguments(r1)
            r1 = 2
            boolean r1 = androidx.fragment.app.G.M(r1)
            if (r1 == 0) goto L35
            java.util.Objects.toString(r2)
        L35:
            return
    }

    public final void a() {
            r7 = this;
            r0 = -1
            androidx.fragment.app.o r1 = r7.f30964c
            android.view.ViewGroup r2 = r1.mContainer
            androidx.fragment.app.o r2 = androidx.fragment.app.G.F(r2)
            androidx.fragment.app.o r3 = r1.getParentFragment()
            if (r2 == 0) goto L45
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L45
            int r3 = r1.mContainerId
            W2.b$b r4 = W2.b.f24733a
            W2.m r4 = new W2.m
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Attempting to nest fragment "
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r6 = " within the view of parent fragment "
            r5.append(r6)
            r5.append(r2)
            java.lang.String r2 = " via container with ID "
            r5.append(r2)
            java.lang.String r2 = " without using parent's childFragmentManager"
            java.lang.String r2 = G8.m.b(r3, r2, r5)
            r4.<init>(r1, r2)
            W2.b.b(r4)
            W2.b$b r2 = W2.b.a(r1)
            r2.getClass()
        L45:
            androidx.fragment.app.Q r7 = r7.f30963b
            r7.getClass()
            android.view.ViewGroup r2 = r1.mContainer
            if (r2 != 0) goto L4f
            goto L8a
        L4f:
            java.util.ArrayList<androidx.fragment.app.o> r7 = r7.f30975a
            int r3 = r7.indexOf(r1)
            int r4 = r3 + (-1)
        L57:
            if (r4 < 0) goto L70
            java.lang.Object r5 = r7.get(r4)
            androidx.fragment.app.o r5 = (androidx.fragment.app.ComponentCallbacksC2867o) r5
            android.view.ViewGroup r6 = r5.mContainer
            if (r6 != r2) goto L6e
            android.view.View r5 = r5.mView
            if (r5 == 0) goto L6e
            int r7 = r2.indexOfChild(r5)
            int r0 = r7 + 1
            goto L8a
        L6e:
            int r4 = r4 + r0
            goto L57
        L70:
            int r3 = r3 + 1
            int r4 = r7.size()
            if (r3 >= r4) goto L8a
            java.lang.Object r4 = r7.get(r3)
            androidx.fragment.app.o r4 = (androidx.fragment.app.ComponentCallbacksC2867o) r4
            android.view.ViewGroup r5 = r4.mContainer
            if (r5 != r2) goto L70
            android.view.View r4 = r4.mView
            if (r4 == 0) goto L70
            int r0 = r2.indexOfChild(r4)
        L8a:
            android.view.ViewGroup r7 = r1.mContainer
            android.view.View r1 = r1.mView
            r7.addView(r1, r0)
            return
    }

    public final void b() {
            r7 = this;
            r0 = 3
            boolean r0 = androidx.fragment.app.G.M(r0)
            androidx.fragment.app.o r1 = r7.f30964c
            if (r0 == 0) goto Lc
            java.util.Objects.toString(r1)
        Lc:
            androidx.fragment.app.o r0 = r1.mTarget
            r2 = 0
            java.lang.String r3 = " that does not belong to this FragmentManager!"
            java.lang.String r4 = " declared target fragment "
            java.lang.String r5 = "Fragment "
            androidx.fragment.app.Q r6 = r7.f30963b
            if (r0 == 0) goto L4c
            java.lang.String r0 = r0.mWho
            java.util.HashMap<java.lang.String, androidx.fragment.app.O> r6 = r6.f30976b
            java.lang.Object r0 = r6.get(r0)
            androidx.fragment.app.O r0 = (androidx.fragment.app.O) r0
            if (r0 == 0) goto L2f
            androidx.fragment.app.o r3 = r1.mTarget
            java.lang.String r3 = r3.mWho
            r1.mTargetWho = r3
            r1.mTarget = r2
            r2 = r0
            goto L73
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            r0.append(r1)
            r0.append(r4)
            androidx.fragment.app.o r1 = r1.mTarget
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L4c:
            java.lang.String r0 = r1.mTargetWho
            if (r0 == 0) goto L73
            java.util.HashMap<java.lang.String, androidx.fragment.app.O> r2 = r6.f30976b
            java.lang.Object r0 = r2.get(r0)
            r2 = r0
            androidx.fragment.app.O r2 = (androidx.fragment.app.O) r2
            if (r2 == 0) goto L5c
            goto L73
        L5c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = r1.mTargetWho
            java.lang.String r0 = J3.B.a(r0, r1, r3)
            r7.<init>(r0)
            throw r7
        L73:
            if (r2 == 0) goto L78
            r2.i()
        L78:
            androidx.fragment.app.G r0 = r1.mFragmentManager
            androidx.fragment.app.y<?> r2 = r0.f30901v
            r1.mHost = r2
            androidx.fragment.app.o r0 = r0.f30902x
            r1.mParentFragment = r0
            androidx.fragment.app.A r7 = r7.f30962a
            r0 = 0
            r7.g(r1, r0)
            r1.performAttach()
            r7.b(r1, r0)
            return
    }

    public final int c() {
            r13 = this;
            androidx.fragment.app.o r0 = r13.f30964c
            androidx.fragment.app.G r1 = r0.mFragmentManager
            if (r1 != 0) goto L9
            int r13 = r0.mState
            return r13
        L9:
            int r1 = r13.f30966e
            int[] r2 = androidx.fragment.app.O.b.f30968a
            androidx.lifecycle.u$b r3 = r0.mMaxState
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 5
            r4 = 3
            r5 = -1
            r6 = 4
            r7 = 2
            r8 = 1
            if (r2 == r8) goto L37
            if (r2 == r7) goto L33
            if (r2 == r4) goto L2e
            if (r2 == r6) goto L28
            int r1 = java.lang.Math.min(r1, r5)
            goto L37
        L28:
            r2 = 0
            int r1 = java.lang.Math.min(r1, r2)
            goto L37
        L2e:
            int r1 = java.lang.Math.min(r1, r8)
            goto L37
        L33:
            int r1 = java.lang.Math.min(r1, r3)
        L37:
            boolean r2 = r0.mFromLayout
            if (r2 == 0) goto L63
            boolean r2 = r0.mInLayout
            if (r2 == 0) goto L54
            int r13 = r13.f30966e
            int r1 = java.lang.Math.max(r13, r7)
            android.view.View r13 = r0.mView
            if (r13 == 0) goto L63
            android.view.ViewParent r13 = r13.getParent()
            if (r13 != 0) goto L63
            int r1 = java.lang.Math.min(r1, r7)
            goto L63
        L54:
            int r13 = r13.f30966e
            if (r13 >= r6) goto L5f
            int r13 = r0.mState
            int r1 = java.lang.Math.min(r1, r13)
            goto L63
        L5f:
            int r1 = java.lang.Math.min(r1, r8)
        L63:
            boolean r13 = r0.mAdded
            if (r13 != 0) goto L6b
            int r1 = java.lang.Math.min(r1, r8)
        L6b:
            android.view.ViewGroup r13 = r0.mContainer
            r2 = 0
            if (r13 == 0) goto Lbd
            androidx.fragment.app.G r9 = r0.getParentFragmentManager()
            androidx.fragment.app.d0 r13 = androidx.fragment.app.d0.f(r13, r9)
            r13.getClass()
            androidx.fragment.app.d0$b r9 = r13.d(r0)
            if (r9 == 0) goto L84
            androidx.fragment.app.d0$b$a r9 = r9.f31059b
            goto L85
        L84:
            r9 = r2
        L85:
            java.util.ArrayList r13 = r13.f31054c
            java.util.Iterator r13 = r13.iterator()
        L8b:
            boolean r10 = r13.hasNext()
            if (r10 == 0) goto La5
            java.lang.Object r10 = r13.next()
            r11 = r10
            androidx.fragment.app.d0$b r11 = (androidx.fragment.app.d0.b) r11
            androidx.fragment.app.o r12 = r11.f31060c
            boolean r12 = kotlin.jvm.internal.l.c(r12, r0)
            if (r12 == 0) goto L8b
            boolean r11 = r11.f31063f
            if (r11 != 0) goto L8b
            goto La6
        La5:
            r10 = r2
        La6:
            androidx.fragment.app.d0$b r10 = (androidx.fragment.app.d0.b) r10
            if (r10 == 0) goto Lac
            androidx.fragment.app.d0$b$a r2 = r10.f31059b
        Lac:
            if (r9 != 0) goto Lb0
            r13 = r5
            goto Lb8
        Lb0:
            int[] r13 = androidx.fragment.app.d0.c.f31067a
            int r10 = r9.ordinal()
            r13 = r13[r10]
        Lb8:
            if (r13 == r5) goto Lbd
            if (r13 == r8) goto Lbd
            r2 = r9
        Lbd:
            androidx.fragment.app.d0$b$a r13 = androidx.fragment.app.d0.b.a.ADDING
            if (r2 != r13) goto Lc7
            r13 = 6
            int r1 = java.lang.Math.min(r1, r13)
            goto Le3
        Lc7:
            androidx.fragment.app.d0$b$a r13 = androidx.fragment.app.d0.b.a.REMOVING
            if (r2 != r13) goto Ld0
            int r1 = java.lang.Math.max(r1, r4)
            goto Le3
        Ld0:
            boolean r13 = r0.mRemoving
            if (r13 == 0) goto Le3
            boolean r13 = r0.isInBackStack()
            if (r13 == 0) goto Ldf
            int r1 = java.lang.Math.min(r1, r8)
            goto Le3
        Ldf:
            int r1 = java.lang.Math.min(r1, r5)
        Le3:
            boolean r13 = r0.mDeferStart
            if (r13 == 0) goto Lef
            int r13 = r0.mState
            if (r13 >= r3) goto Lef
            int r1 = java.lang.Math.min(r1, r6)
        Lef:
            boolean r13 = androidx.fragment.app.G.M(r7)
            if (r13 == 0) goto Lf8
            java.util.Objects.toString(r0)
        Lf8:
            return r1
    }

    public final void d() {
            r8 = this;
            androidx.fragment.app.o r0 = r8.f30964c
            boolean r1 = r0.mFromLayout
            if (r1 == 0) goto L7
            return
        L7:
            r1 = 3
            boolean r2 = androidx.fragment.app.G.M(r1)
            if (r2 == 0) goto L11
            java.util.Objects.toString(r0)
        L11:
            android.os.Bundle r2 = r0.mSavedFragmentState
            r3 = 0
            if (r2 == 0) goto L1d
            java.lang.String r4 = "savedInstanceState"
            android.os.Bundle r2 = r2.getBundle(r4)
            goto L1e
        L1d:
            r2 = r3
        L1e:
            android.view.LayoutInflater r4 = r0.performGetLayoutInflater(r2)
            android.view.ViewGroup r5 = r0.mContainer
            if (r5 == 0) goto L29
            r3 = r5
            goto Lb7
        L29:
            int r5 = r0.mContainerId
            if (r5 == 0) goto Lb7
            r3 = -1
            if (r5 == r3) goto La9
            androidx.fragment.app.G r3 = r0.mFragmentManager
            androidx.fragment.app.v r3 = r3.w
            android.view.View r3 = r3.c(r5)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            if (r3 != 0) goto L78
            boolean r5 = r0.mRestored
            if (r5 == 0) goto L41
            goto Lb7
        L41:
            android.content.res.Resources r8 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L4c
            int r1 = r0.mContainerId     // Catch: android.content.res.Resources.NotFoundException -> L4c
            java.lang.String r8 = r8.getResourceName(r1)     // Catch: android.content.res.Resources.NotFoundException -> L4c
            goto L4e
        L4c:
            java.lang.String r8 = "unknown"
        L4e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "No view found for id 0x"
            r2.<init>(r3)
            int r3 = r0.mContainerId
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r3 = " ("
            r2.append(r3)
            r2.append(r8)
            java.lang.String r8 = ") for fragment "
            r2.append(r8)
            r2.append(r0)
            java.lang.String r8 = r2.toString()
            r1.<init>(r8)
            throw r1
        L78:
            boolean r5 = r3 instanceof androidx.fragment.app.FragmentContainerView
            if (r5 != 0) goto Lb7
            W2.b$b r5 = W2.b.f24733a
            W2.l r5 = new W2.l
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Attempting to add fragment "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r7 = " to container "
            r6.append(r7)
            r6.append(r3)
            java.lang.String r7 = " which is not a FragmentContainerView"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r0, r6)
            W2.b.b(r5)
            W2.b$b r5 = W2.b.a(r0)
            r5.getClass()
            goto Lb7
        La9:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot create fragment "
            java.lang.String r2 = " for a container view with no id"
            java.lang.String r0 = A.b.d(r1, r0, r2)
            r8.<init>(r0)
            throw r8
        Lb7:
            r0.mContainer = r3
            r0.performCreateView(r4, r3, r2)
            android.view.View r4 = r0.mView
            r5 = 2
            if (r4 == 0) goto L13e
            boolean r1 = androidx.fragment.app.G.M(r1)
            if (r1 == 0) goto Lca
            java.util.Objects.toString(r0)
        Lca:
            android.view.View r1 = r0.mView
            r4 = 0
            r1.setSaveFromParentEnabled(r4)
            android.view.View r1 = r0.mView
            r6 = 2131362815(0x7f0a03ff, float:1.8345421E38)
            r1.setTag(r6, r0)
            if (r3 == 0) goto Ldd
            r8.a()
        Ldd:
            boolean r1 = r0.mHidden
            if (r1 == 0) goto Le8
            android.view.View r1 = r0.mView
            r3 = 8
            r1.setVisibility(r3)
        Le8:
            android.view.View r1 = r0.mView
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r1 = r1.isAttachedToWindow()
            if (r1 == 0) goto Lf8
            android.view.View r1 = r0.mView
            x2.E.c.b(r1)
            goto L102
        Lf8:
            android.view.View r1 = r0.mView
            androidx.fragment.app.O$a r3 = new androidx.fragment.app.O$a
            r3.<init>(r1)
            r1.addOnAttachStateChangeListener(r3)
        L102:
            r0.performViewCreated()
            androidx.fragment.app.A r8 = r8.f30962a
            android.view.View r1 = r0.mView
            r8.m(r0, r1, r2, r4)
            android.view.View r8 = r0.mView
            int r8 = r8.getVisibility()
            android.view.View r1 = r0.mView
            float r1 = r1.getAlpha()
            r0.setPostOnViewCreatedAlpha(r1)
            android.view.ViewGroup r1 = r0.mContainer
            if (r1 == 0) goto L13e
            if (r8 != 0) goto L13e
            android.view.View r8 = r0.mView
            android.view.View r8 = r8.findFocus()
            if (r8 == 0) goto L138
            r0.setFocusedView(r8)
            boolean r1 = androidx.fragment.app.G.M(r5)
            if (r1 == 0) goto L138
            r8.toString()
            java.util.Objects.toString(r0)
        L138:
            android.view.View r8 = r0.mView
            r1 = 0
            r8.setAlpha(r1)
        L13e:
            r0.mState = r5
            return
    }

    public final void e() {
            r10 = this;
            r0 = 3
            boolean r1 = androidx.fragment.app.G.M(r0)
            androidx.fragment.app.o r2 = r10.f30964c
            if (r1 == 0) goto Lc
            java.util.Objects.toString(r2)
        Lc:
            boolean r1 = r2.mRemoving
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1a
            boolean r1 = r2.isInBackStack()
            if (r1 != 0) goto L1a
            r1 = r3
            goto L1b
        L1a:
            r1 = r4
        L1b:
            r5 = 0
            androidx.fragment.app.Q r6 = r10.f30963b
            if (r1 == 0) goto L29
            boolean r7 = r2.mBeingSaved
            if (r7 != 0) goto L29
            java.lang.String r7 = r2.mWho
            r6.i(r7, r5)
        L29:
            if (r1 != 0) goto L56
            androidx.fragment.app.J r7 = r6.f30978d
            java.util.HashMap<java.lang.String, androidx.fragment.app.o> r8 = r7.f30939a
            java.lang.String r9 = r2.mWho
            boolean r8 = r8.containsKey(r9)
            if (r8 != 0) goto L38
            goto L3f
        L38:
            boolean r8 = r7.f30942d
            if (r8 == 0) goto L3f
            boolean r7 = r7.f30943e
            goto L40
        L3f:
            r7 = r3
        L40:
            if (r7 == 0) goto L43
            goto L56
        L43:
            java.lang.String r10 = r2.mTargetWho
            if (r10 == 0) goto L53
            androidx.fragment.app.o r10 = r6.b(r10)
            if (r10 == 0) goto L53
            boolean r0 = r10.mRetainInstance
            if (r0 == 0) goto L53
            r2.mTarget = r10
        L53:
            r2.mState = r4
            return
        L56:
            androidx.fragment.app.y<?> r7 = r2.mHost
            boolean r8 = r7 instanceof androidx.lifecycle.g0
            if (r8 == 0) goto L61
            androidx.fragment.app.J r3 = r6.f30978d
            boolean r3 = r3.f30943e
            goto L6a
        L61:
            androidx.fragment.app.t r7 = r7.f31160b
            if (r7 == 0) goto L6a
            boolean r7 = r7.isChangingConfigurations()
            r3 = r3 ^ r7
        L6a:
            if (r1 == 0) goto L70
            boolean r1 = r2.mBeingSaved
            if (r1 == 0) goto L72
        L70:
            if (r3 == 0) goto L85
        L72:
            androidx.fragment.app.J r1 = r6.f30978d
            r1.getClass()
            boolean r0 = androidx.fragment.app.G.M(r0)
            if (r0 == 0) goto L80
            java.util.Objects.toString(r2)
        L80:
            java.lang.String r0 = r2.mWho
            r1.b(r0, r4)
        L85:
            r2.performDestroy()
            androidx.fragment.app.A r0 = r10.f30962a
            r0.d(r2, r4)
            java.util.ArrayList r0 = r6.d()
            java.util.Iterator r0 = r0.iterator()
        L95:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb4
            java.lang.Object r1 = r0.next()
            androidx.fragment.app.O r1 = (androidx.fragment.app.O) r1
            if (r1 == 0) goto L95
            java.lang.String r3 = r2.mWho
            androidx.fragment.app.o r1 = r1.f30964c
            java.lang.String r4 = r1.mTargetWho
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L95
            r1.mTarget = r2
            r1.mTargetWho = r5
            goto L95
        Lb4:
            java.lang.String r0 = r2.mTargetWho
            if (r0 == 0) goto Lbe
            androidx.fragment.app.o r0 = r6.b(r0)
            r2.mTarget = r0
        Lbe:
            r6.h(r10)
            return
    }

    public final void f() {
            r3 = this;
            r0 = 3
            boolean r0 = androidx.fragment.app.G.M(r0)
            androidx.fragment.app.o r1 = r3.f30964c
            if (r0 == 0) goto Lc
            java.util.Objects.toString(r1)
        Lc:
            android.view.ViewGroup r0 = r1.mContainer
            if (r0 == 0) goto L17
            android.view.View r2 = r1.mView
            if (r2 == 0) goto L17
            r0.removeView(r2)
        L17:
            r1.performDestroyView()
            androidx.fragment.app.A r3 = r3.f30962a
            r0 = 0
            r3.n(r1, r0)
            r3 = 0
            r1.mContainer = r3
            r1.mView = r3
            r1.mViewLifecycleOwner = r3
            androidx.lifecycle.MutableLiveData<androidx.lifecycle.C> r2 = r1.mViewLifecycleOwnerLiveData
            r2.setValue(r3)
            r1.mInLayout = r0
            return
    }

    public final void g() {
            r4 = this;
            r0 = 3
            boolean r1 = androidx.fragment.app.G.M(r0)
            androidx.fragment.app.o r2 = r4.f30964c
            if (r1 == 0) goto Lc
            java.util.Objects.toString(r2)
        Lc:
            r2.performDetach()
            androidx.fragment.app.A r1 = r4.f30962a
            r3 = 0
            r1.e(r2, r3)
            r1 = -1
            r2.mState = r1
            r1 = 0
            r2.mHost = r1
            r2.mParentFragment = r1
            r2.mFragmentManager = r1
            boolean r1 = r2.mRemoving
            if (r1 == 0) goto L2a
            boolean r1 = r2.isInBackStack()
            if (r1 != 0) goto L2a
            goto L43
        L2a:
            androidx.fragment.app.Q r4 = r4.f30963b
            androidx.fragment.app.J r4 = r4.f30978d
            java.util.HashMap<java.lang.String, androidx.fragment.app.o> r1 = r4.f30939a
            java.lang.String r3 = r2.mWho
            boolean r1 = r1.containsKey(r3)
            if (r1 != 0) goto L39
            goto L40
        L39:
            boolean r1 = r4.f30942d
            if (r1 == 0) goto L40
            boolean r4 = r4.f30943e
            goto L41
        L40:
            r4 = 1
        L41:
            if (r4 == 0) goto L4f
        L43:
            boolean r4 = androidx.fragment.app.G.M(r0)
            if (r4 == 0) goto L4c
            java.util.Objects.toString(r2)
        L4c:
            r2.initState()
        L4f:
            return
    }

    public final void h() {
            r5 = this;
            androidx.fragment.app.o r0 = r5.f30964c
            boolean r1 = r0.mFromLayout
            if (r1 == 0) goto L54
            boolean r1 = r0.mInLayout
            if (r1 == 0) goto L54
            boolean r1 = r0.mPerformedCreateView
            if (r1 != 0) goto L54
            r1 = 3
            boolean r1 = androidx.fragment.app.G.M(r1)
            if (r1 == 0) goto L18
            java.util.Objects.toString(r0)
        L18:
            android.os.Bundle r1 = r0.mSavedFragmentState
            r2 = 0
            if (r1 == 0) goto L24
            java.lang.String r3 = "savedInstanceState"
            android.os.Bundle r1 = r1.getBundle(r3)
            goto L25
        L24:
            r1 = r2
        L25:
            android.view.LayoutInflater r3 = r0.performGetLayoutInflater(r1)
            r0.performCreateView(r3, r2, r1)
            android.view.View r2 = r0.mView
            if (r2 == 0) goto L54
            r3 = 0
            r2.setSaveFromParentEnabled(r3)
            android.view.View r2 = r0.mView
            r4 = 2131362815(0x7f0a03ff, float:1.8345421E38)
            r2.setTag(r4, r0)
            boolean r2 = r0.mHidden
            if (r2 == 0) goto L47
            android.view.View r2 = r0.mView
            r4 = 8
            r2.setVisibility(r4)
        L47:
            r0.performViewCreated()
            androidx.fragment.app.A r5 = r5.f30962a
            android.view.View r2 = r0.mView
            r5.m(r0, r2, r1, r3)
            r5 = 2
            r0.mState = r5
        L54:
            return
    }

    public final void i() {
            r9 = this;
            boolean r0 = r9.f30965d
            r1 = 2
            androidx.fragment.app.o r2 = r9.f30964c
            if (r0 == 0) goto L11
            boolean r9 = androidx.fragment.app.G.M(r1)
            if (r9 == 0) goto L10
            java.util.Objects.toString(r2)
        L10:
            return
        L11:
            r0 = 1
            r3 = 0
            r9.f30965d = r0     // Catch: java.lang.Throwable -> L34
            r4 = r3
        L16:
            int r5 = r9.c()     // Catch: java.lang.Throwable -> L34
            int r6 = r2.mState     // Catch: java.lang.Throwable -> L34
            r7 = 3
            androidx.fragment.app.Q r8 = r9.f30963b
            if (r5 == r6) goto L178
            androidx.fragment.app.A r4 = r9.f30962a
            if (r5 <= r6) goto Ld4
            int r6 = r6 + 1
            r5 = 0
            java.lang.String r8 = "savedInstanceState"
            switch(r6) {
                case 0: goto Lcf;
                case 1: goto La8;
                case 2: goto La0;
                case 3: goto L87;
                case 4: goto L4d;
                case 5: goto L3c;
                case 6: goto L37;
                case 7: goto L2f;
                default: goto L2d;
            }
        L2d:
            goto L175
        L2f:
            r9.k()     // Catch: java.lang.Throwable -> L34
            goto L175
        L34:
            r0 = move-exception
            goto L214
        L37:
            r4 = 6
            r2.mState = r4     // Catch: java.lang.Throwable -> L34
            goto L175
        L3c:
            boolean r5 = androidx.fragment.app.G.M(r7)     // Catch: java.lang.Throwable -> L34
            if (r5 == 0) goto L45
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        L45:
            r2.performStart()     // Catch: java.lang.Throwable -> L34
            r4.k(r2, r3)     // Catch: java.lang.Throwable -> L34
            goto L175
        L4d:
            android.view.View r4 = r2.mView     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L82
            android.view.ViewGroup r4 = r2.mContainer     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L82
            androidx.fragment.app.G r5 = r2.getParentFragmentManager()     // Catch: java.lang.Throwable -> L34
            androidx.fragment.app.d0 r4 = androidx.fragment.app.d0.f(r4, r5)     // Catch: java.lang.Throwable -> L34
            android.view.View r5 = r2.mView     // Catch: java.lang.Throwable -> L34
            int r5 = r5.getVisibility()     // Catch: java.lang.Throwable -> L34
            androidx.fragment.app.d0$b$b$a r6 = androidx.fragment.app.d0.b.EnumC0356b.Companion     // Catch: java.lang.Throwable -> L34
            r6.getClass()     // Catch: java.lang.Throwable -> L34
            androidx.fragment.app.d0$b$b r5 = androidx.fragment.app.d0.b.EnumC0356b.a.b(r5)     // Catch: java.lang.Throwable -> L34
            r4.getClass()     // Catch: java.lang.Throwable -> L34
            java.lang.String r6 = "finalState"
            kotlin.jvm.internal.l.g(r5, r6)     // Catch: java.lang.Throwable -> L34
            boolean r6 = androidx.fragment.app.G.M(r1)     // Catch: java.lang.Throwable -> L34
            if (r6 == 0) goto L7d
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        L7d:
            androidx.fragment.app.d0$b$a r6 = androidx.fragment.app.d0.b.a.ADDING     // Catch: java.lang.Throwable -> L34
            r4.a(r5, r6, r9)     // Catch: java.lang.Throwable -> L34
        L82:
            r4 = 4
            r2.mState = r4     // Catch: java.lang.Throwable -> L34
            goto L175
        L87:
            boolean r6 = androidx.fragment.app.G.M(r7)     // Catch: java.lang.Throwable -> L34
            if (r6 == 0) goto L90
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        L90:
            android.os.Bundle r6 = r2.mSavedFragmentState     // Catch: java.lang.Throwable -> L34
            if (r6 == 0) goto L98
            android.os.Bundle r5 = r6.getBundle(r8)     // Catch: java.lang.Throwable -> L34
        L98:
            r2.performActivityCreated(r5)     // Catch: java.lang.Throwable -> L34
            r4.a(r2, r5, r3)     // Catch: java.lang.Throwable -> L34
            goto L175
        La0:
            r9.h()     // Catch: java.lang.Throwable -> L34
            r9.d()     // Catch: java.lang.Throwable -> L34
            goto L175
        La8:
            boolean r6 = androidx.fragment.app.G.M(r7)     // Catch: java.lang.Throwable -> L34
            if (r6 == 0) goto Lb1
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        Lb1:
            android.os.Bundle r6 = r2.mSavedFragmentState     // Catch: java.lang.Throwable -> L34
            if (r6 == 0) goto Lb9
            android.os.Bundle r5 = r6.getBundle(r8)     // Catch: java.lang.Throwable -> L34
        Lb9:
            boolean r6 = r2.mIsCreated     // Catch: java.lang.Throwable -> L34
            if (r6 != 0) goto Lc8
            r4.h(r3)     // Catch: java.lang.Throwable -> L34
            r2.performCreate(r5)     // Catch: java.lang.Throwable -> L34
            r4.c(r2, r5, r3)     // Catch: java.lang.Throwable -> L34
            goto L175
        Lc8:
            r2.mState = r0     // Catch: java.lang.Throwable -> L34
            r2.restoreChildFragmentState()     // Catch: java.lang.Throwable -> L34
            goto L175
        Lcf:
            r9.b()     // Catch: java.lang.Throwable -> L34
            goto L175
        Ld4:
            int r6 = r6 + (-1)
            switch(r6) {
                case -1: goto L172;
                case 0: goto L155;
                case 1: goto L14f;
                case 2: goto L14a;
                case 3: goto L102;
                case 4: goto Lf1;
                case 5: goto Lec;
                case 6: goto Ldb;
                default: goto Ld9;
            }     // Catch: java.lang.Throwable -> L34
        Ld9:
            goto L175
        Ldb:
            boolean r5 = androidx.fragment.app.G.M(r7)     // Catch: java.lang.Throwable -> L34
            if (r5 == 0) goto Le4
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        Le4:
            r2.performPause()     // Catch: java.lang.Throwable -> L34
            r4.f(r2, r3)     // Catch: java.lang.Throwable -> L34
            goto L175
        Lec:
            r4 = 5
            r2.mState = r4     // Catch: java.lang.Throwable -> L34
            goto L175
        Lf1:
            boolean r5 = androidx.fragment.app.G.M(r7)     // Catch: java.lang.Throwable -> L34
            if (r5 == 0) goto Lfa
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        Lfa:
            r2.performStop()     // Catch: java.lang.Throwable -> L34
            r4.l(r2, r3)     // Catch: java.lang.Throwable -> L34
            goto L175
        L102:
            boolean r4 = androidx.fragment.app.G.M(r7)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L10b
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        L10b:
            boolean r4 = r2.mBeingSaved     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L119
            java.lang.String r4 = r2.mWho     // Catch: java.lang.Throwable -> L34
            android.os.Bundle r5 = r9.l()     // Catch: java.lang.Throwable -> L34
            r8.i(r4, r5)     // Catch: java.lang.Throwable -> L34
            goto L124
        L119:
            android.view.View r4 = r2.mView     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L124
            android.util.SparseArray<android.os.Parcelable> r4 = r2.mSavedViewState     // Catch: java.lang.Throwable -> L34
            if (r4 != 0) goto L124
            r9.m()     // Catch: java.lang.Throwable -> L34
        L124:
            android.view.View r4 = r2.mView     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L147
            android.view.ViewGroup r4 = r2.mContainer     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L147
            androidx.fragment.app.G r5 = r2.getParentFragmentManager()     // Catch: java.lang.Throwable -> L34
            androidx.fragment.app.d0 r4 = androidx.fragment.app.d0.f(r4, r5)     // Catch: java.lang.Throwable -> L34
            r4.getClass()     // Catch: java.lang.Throwable -> L34
            boolean r5 = androidx.fragment.app.G.M(r1)     // Catch: java.lang.Throwable -> L34
            if (r5 == 0) goto L140
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        L140:
            androidx.fragment.app.d0$b$b r5 = androidx.fragment.app.d0.b.EnumC0356b.REMOVED     // Catch: java.lang.Throwable -> L34
            androidx.fragment.app.d0$b$a r6 = androidx.fragment.app.d0.b.a.REMOVING     // Catch: java.lang.Throwable -> L34
            r4.a(r5, r6, r9)     // Catch: java.lang.Throwable -> L34
        L147:
            r2.mState = r7     // Catch: java.lang.Throwable -> L34
            goto L175
        L14a:
            r2.mInLayout = r3     // Catch: java.lang.Throwable -> L34
            r2.mState = r1     // Catch: java.lang.Throwable -> L34
            goto L175
        L14f:
            r9.f()     // Catch: java.lang.Throwable -> L34
            r2.mState = r0     // Catch: java.lang.Throwable -> L34
            goto L175
        L155:
            boolean r4 = r2.mBeingSaved     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L16e
            java.lang.String r4 = r2.mWho     // Catch: java.lang.Throwable -> L34
            java.util.HashMap<java.lang.String, android.os.Bundle> r5 = r8.f30977c     // Catch: java.lang.Throwable -> L34
            java.lang.Object r4 = r5.get(r4)     // Catch: java.lang.Throwable -> L34
            android.os.Bundle r4 = (android.os.Bundle) r4     // Catch: java.lang.Throwable -> L34
            if (r4 != 0) goto L16e
            java.lang.String r4 = r2.mWho     // Catch: java.lang.Throwable -> L34
            android.os.Bundle r5 = r9.l()     // Catch: java.lang.Throwable -> L34
            r8.i(r4, r5)     // Catch: java.lang.Throwable -> L34
        L16e:
            r9.e()     // Catch: java.lang.Throwable -> L34
            goto L175
        L172:
            r9.g()     // Catch: java.lang.Throwable -> L34
        L175:
            r4 = r0
            goto L16
        L178:
            if (r4 != 0) goto L1b6
            r4 = -1
            if (r6 != r4) goto L1b6
            boolean r4 = r2.mRemoving     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L1b6
            boolean r4 = r2.isInBackStack()     // Catch: java.lang.Throwable -> L34
            if (r4 != 0) goto L1b6
            boolean r4 = r2.mBeingSaved     // Catch: java.lang.Throwable -> L34
            if (r4 != 0) goto L1b6
            boolean r4 = androidx.fragment.app.G.M(r7)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L194
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        L194:
            androidx.fragment.app.J r4 = r8.f30978d     // Catch: java.lang.Throwable -> L34
            r4.getClass()     // Catch: java.lang.Throwable -> L34
            boolean r5 = androidx.fragment.app.G.M(r7)     // Catch: java.lang.Throwable -> L34
            if (r5 == 0) goto L1a2
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        L1a2:
            java.lang.String r5 = r2.mWho     // Catch: java.lang.Throwable -> L34
            r4.b(r5, r0)     // Catch: java.lang.Throwable -> L34
            r8.h(r9)     // Catch: java.lang.Throwable -> L34
            boolean r4 = androidx.fragment.app.G.M(r7)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L1b3
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        L1b3:
            r2.initState()     // Catch: java.lang.Throwable -> L34
        L1b6:
            boolean r4 = r2.mHiddenChanged     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L211
            android.view.View r4 = r2.mView     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L1f5
            android.view.ViewGroup r4 = r2.mContainer     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L1f5
            androidx.fragment.app.G r5 = r2.getParentFragmentManager()     // Catch: java.lang.Throwable -> L34
            androidx.fragment.app.d0 r4 = androidx.fragment.app.d0.f(r4, r5)     // Catch: java.lang.Throwable -> L34
            boolean r5 = r2.mHidden     // Catch: java.lang.Throwable -> L34
            if (r5 == 0) goto L1e2
            r4.getClass()     // Catch: java.lang.Throwable -> L34
            boolean r1 = androidx.fragment.app.G.M(r1)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L1da
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        L1da:
            androidx.fragment.app.d0$b$b r1 = androidx.fragment.app.d0.b.EnumC0356b.GONE     // Catch: java.lang.Throwable -> L34
            androidx.fragment.app.d0$b$a r5 = androidx.fragment.app.d0.b.a.NONE     // Catch: java.lang.Throwable -> L34
            r4.a(r1, r5, r9)     // Catch: java.lang.Throwable -> L34
            goto L1f5
        L1e2:
            r4.getClass()     // Catch: java.lang.Throwable -> L34
            boolean r1 = androidx.fragment.app.G.M(r1)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L1ee
            java.util.Objects.toString(r2)     // Catch: java.lang.Throwable -> L34
        L1ee:
            androidx.fragment.app.d0$b$b r1 = androidx.fragment.app.d0.b.EnumC0356b.VISIBLE     // Catch: java.lang.Throwable -> L34
            androidx.fragment.app.d0$b$a r5 = androidx.fragment.app.d0.b.a.NONE     // Catch: java.lang.Throwable -> L34
            r4.a(r1, r5, r9)     // Catch: java.lang.Throwable -> L34
        L1f5:
            androidx.fragment.app.G r1 = r2.mFragmentManager     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L205
            boolean r4 = r2.mAdded     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L205
            boolean r4 = androidx.fragment.app.G.N(r2)     // Catch: java.lang.Throwable -> L34
            if (r4 == 0) goto L205
            r1.f30871F = r0     // Catch: java.lang.Throwable -> L34
        L205:
            r2.mHiddenChanged = r3     // Catch: java.lang.Throwable -> L34
            boolean r0 = r2.mHidden     // Catch: java.lang.Throwable -> L34
            r2.onHiddenChanged(r0)     // Catch: java.lang.Throwable -> L34
            androidx.fragment.app.G r0 = r2.mChildFragmentManager     // Catch: java.lang.Throwable -> L34
            r0.o()     // Catch: java.lang.Throwable -> L34
        L211:
            r9.f30965d = r3
            return
        L214:
            r9.f30965d = r3
            throw r0
    }

    public final void j(java.lang.ClassLoader r3) {
            r2 = this;
            androidx.fragment.app.o r2 = r2.f30964c
            android.os.Bundle r0 = r2.mSavedFragmentState
            if (r0 != 0) goto L7
            goto L5f
        L7:
            r0.setClassLoader(r3)
            android.os.Bundle r3 = r2.mSavedFragmentState
            java.lang.String r0 = "savedInstanceState"
            android.os.Bundle r3 = r3.getBundle(r0)
            if (r3 != 0) goto L1e
            android.os.Bundle r3 = r2.mSavedFragmentState
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r3.putBundle(r0, r1)
        L1e:
            android.os.Bundle r3 = r2.mSavedFragmentState
            java.lang.String r0 = "viewState"
            android.util.SparseArray r3 = r3.getSparseParcelableArray(r0)
            r2.mSavedViewState = r3
            android.os.Bundle r3 = r2.mSavedFragmentState
            java.lang.String r0 = "viewRegistryState"
            android.os.Bundle r3 = r3.getBundle(r0)
            r2.mSavedViewRegistryState = r3
            android.os.Bundle r3 = r2.mSavedFragmentState
            java.lang.String r0 = "state"
            android.os.Parcelable r3 = r3.getParcelable(r0)
            androidx.fragment.app.N r3 = (androidx.fragment.app.N) r3
            if (r3 == 0) goto L58
            java.lang.String r0 = r3.f30960x
            r2.mTargetWho = r0
            int r0 = r3.f30961y
            r2.mTargetRequestCode = r0
            java.lang.Boolean r0 = r2.mSavedUserVisibleHint
            if (r0 == 0) goto L54
            boolean r3 = r0.booleanValue()
            r2.mUserVisibleHint = r3
            r3 = 0
            r2.mSavedUserVisibleHint = r3
            goto L58
        L54:
            boolean r3 = r3.f30949H
            r2.mUserVisibleHint = r3
        L58:
            boolean r3 = r2.mUserVisibleHint
            if (r3 != 0) goto L5f
            r3 = 1
            r2.mDeferStart = r3
        L5f:
            return
    }

    public final void k() {
            r4 = this;
            r0 = 3
            boolean r0 = androidx.fragment.app.G.M(r0)
            androidx.fragment.app.o r1 = r4.f30964c
            if (r0 == 0) goto Lc
            java.util.Objects.toString(r1)
        Lc:
            android.view.View r0 = r1.getFocusedView()
            if (r0 == 0) goto L40
            android.view.View r2 = r1.mView
            if (r0 != r2) goto L17
            goto L21
        L17:
            android.view.ViewParent r2 = r0.getParent()
        L1b:
            if (r2 == 0) goto L40
            android.view.View r3 = r1.mView
            if (r2 != r3) goto L3b
        L21:
            r0.requestFocus()
            r2 = 2
            boolean r2 = androidx.fragment.app.G.M(r2)
            if (r2 == 0) goto L40
            r0.toString()
            java.util.Objects.toString(r1)
            android.view.View r0 = r1.mView
            android.view.View r0 = r0.findFocus()
            java.util.Objects.toString(r0)
            goto L40
        L3b:
            android.view.ViewParent r2 = r2.getParent()
            goto L1b
        L40:
            r0 = 0
            r1.setFocusedView(r0)
            r1.performResume()
            androidx.fragment.app.A r2 = r4.f30962a
            r3 = 0
            r2.i(r1, r3)
            androidx.fragment.app.Q r4 = r4.f30963b
            java.lang.String r2 = r1.mWho
            r4.i(r2, r0)
            r1.mSavedFragmentState = r0
            r1.mSavedViewState = r0
            r1.mSavedViewRegistryState = r0
            return
    }

    public final android.os.Bundle l() {
            r5 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            androidx.fragment.app.o r1 = r5.f30964c
            int r2 = r1.mState
            r3 = -1
            if (r2 != r3) goto L13
            android.os.Bundle r2 = r1.mSavedFragmentState
            if (r2 == 0) goto L13
            r0.putAll(r2)
        L13:
            androidx.fragment.app.N r2 = new androidx.fragment.app.N
            r2.<init>(r1)
            java.lang.String r4 = "state"
            r0.putParcelable(r4, r2)
            int r2 = r1.mState
            if (r2 <= r3) goto L79
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r1.performSaveInstanceState(r2)
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L34
            java.lang.String r3 = "savedInstanceState"
            r0.putBundle(r3, r2)
        L34:
            androidx.fragment.app.A r3 = r5.f30962a
            r4 = 0
            r3.j(r1, r2, r4)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            k5.d r3 = r1.mSavedStateRegistryController
            r3.b(r2)
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L4f
            java.lang.String r3 = "registryState"
            r0.putBundle(r3, r2)
        L4f:
            androidx.fragment.app.G r2 = r1.mChildFragmentManager
            android.os.Bundle r2 = r2.c0()
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L60
            java.lang.String r3 = "childFragmentManager"
            r0.putBundle(r3, r2)
        L60:
            android.view.View r2 = r1.mView
            if (r2 == 0) goto L67
            r5.m()
        L67:
            android.util.SparseArray<android.os.Parcelable> r5 = r1.mSavedViewState
            if (r5 == 0) goto L70
            java.lang.String r2 = "viewState"
            r0.putSparseParcelableArray(r2, r5)
        L70:
            android.os.Bundle r5 = r1.mSavedViewRegistryState
            if (r5 == 0) goto L79
            java.lang.String r2 = "viewRegistryState"
            r0.putBundle(r2, r5)
        L79:
            android.os.Bundle r5 = r1.mArguments
            if (r5 == 0) goto L82
            java.lang.String r1 = "arguments"
            r0.putBundle(r1, r5)
        L82:
            return r0
    }

    public final void m() {
            r2 = this;
            androidx.fragment.app.o r2 = r2.f30964c
            android.view.View r0 = r2.mView
            if (r0 != 0) goto L7
            goto L3c
        L7:
            r0 = 2
            boolean r0 = androidx.fragment.app.G.M(r0)
            if (r0 == 0) goto L16
            java.util.Objects.toString(r2)
            android.view.View r0 = r2.mView
            java.util.Objects.toString(r0)
        L16:
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            android.view.View r1 = r2.mView
            r1.saveHierarchyState(r0)
            int r1 = r0.size()
            if (r1 <= 0) goto L28
            r2.mSavedViewState = r0
        L28:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            androidx.fragment.app.Z r1 = r2.mViewLifecycleOwner
            k5.d r1 = r1.f31026f
            r1.b(r0)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L3c
            r2.mSavedViewRegistryState = r0
        L3c:
            return
    }
}
