package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/fragment/NavHostContainerFragment;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NavHostContainerFragment extends androidx.fragment.app.ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public M9.d f41507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.common.EnumC3570z f41508b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41509a = null;

        static {
                com.apple.android.music.common.z[] r0 = com.apple.android.music.common.EnumC3570z.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.z r1 = com.apple.android.music.common.EnumC3570z.HOME     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.z r1 = com.apple.android.music.common.EnumC3570z.NEW     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.common.z r1 = com.apple.android.music.common.EnumC3570z.RADIO     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.common.z r1 = com.apple.android.music.common.EnumC3570z.LIBRARY     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.common.z r1 = com.apple.android.music.common.EnumC3570z.SEARCH     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.common.fragment.NavHostContainerFragment.a.f41509a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p468x2.InterfaceC6767k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.NavHostContainerFragment f41510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O4.J f41511b;

        public b(com.apple.android.music.common.fragment.NavHostContainerFragment r1, O4.J r2) {
                r0 = this;
                r0.<init>()
                r0.f41510a = r1
                r0.f41511b = r2
                return
        }

        @Override // p468x2.InterfaceC6767k
        public final boolean c(android.view.MenuItem r2) {
                r1 = this;
                java.lang.String r0 = "menuItem"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.common.fragment.NavHostContainerFragment r0 = r1.f41510a
                boolean r0 = r0.isHidden()
                if (r0 != 0) goto L1d
                int r2 = r2.getItemId()
                r0 = 16908332(0x102002c, float:2.3877352E-38)
                if (r2 != r0) goto L1d
                O4.J r1 = r1.f41511b
                boolean r1 = r1.f()
                return r1
            L1d:
                r1 = 0
                return r1
        }

        @Override // p468x2.InterfaceC6767k
        public final void d(android.view.Menu r1, android.view.MenuInflater r2) {
                r0 = this;
                java.lang.String r0 = "menu"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "menuInflater"
                kotlin.jvm.internal.l.g(r2, r0)
                return
        }
    }

    public NavHostContainerFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @android.annotation.SuppressLint({"RestrictedApi"})
    public final void d1(O4.J r4, boolean r5) {
            r3 = this;
            R4.m r4 = r4.f14735b
            Qj.l0 r4 = r4.f16896h
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.common.fragment.y r1 = new com.apple.android.music.common.fragment.y
            r2 = 0
            r1.<init>(r4, r3, r5, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final boolean e1(M9.d r3) {
            r2 = this;
            androidx.fragment.app.G r2 = r2.getChildFragmentManager()
            r0 = 2131363892(0x7f0a0834, float:1.8347606E38)
            androidx.fragment.app.o r2 = r2.D(r0)
            boolean r0 = r2 instanceof androidx.navigation.fragment.NavHostFragment
            r1 = 0
            if (r0 == 0) goto L13
            androidx.navigation.fragment.NavHostFragment r2 = (androidx.navigation.fragment.NavHostFragment) r2
            goto L14
        L13:
            r2 = r1
        L14:
            if (r2 == 0) goto L1a
            O4.J r1 = r2.d1()
        L1a:
            if (r1 == 0) goto L21
            r1.h(r3)
            r2 = 1
            return r2
        L21:
            r2 = 0
            return r2
    }

    public final M9.d f1(O4.J r5, O4.H r6) {
            r4 = this;
            androidx.fragment.app.t r0 = r4.getActivity()
            boolean r1 = r0 instanceof com.apple.android.music.common.MainActivity
            r2 = 0
            if (r1 == 0) goto Lc
            com.apple.android.music.common.MainActivity r0 = (com.apple.android.music.common.MainActivity) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 == 0) goto L13
            androidx.drawerlayout.widget.DrawerLayout r2 = r0.f1()
        L13:
            com.apple.android.music.common.fragment.x r0 = new com.apple.android.music.common.fragment.x
            r1 = 0
            r0.<init>(r4, r1, r5)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            int r3 = O4.H.f14643h
            O4.G r6 = O4.H.a.a(r6)
            R4.o r6 = r6.f14633b
            int r6 = r6.f16919e
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r1.add(r6)
            com.apple.android.music.common.fragment.z r6 = new com.apple.android.music.common.fragment.z
            r6.<init>(r0)
            S4.a r0 = new S4.a
            r0.<init>(r1, r2, r6)
            M9.d r6 = new M9.d
            androidx.fragment.app.t r4 = r4.requireActivity()
            java.lang.String r1 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            r6.<init>(r4, r0)
            r5.a(r6)
            return r6
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r8, android.view.ViewGroup r9, android.os.Bundle r10) {
            r7 = this;
            java.lang.String r10 = "inflater"
            kotlin.jvm.internal.l.g(r8, r10)
            q8.W2 r10 = androidx.databinding.g.f30585b
            r0 = 2131558988(0x7f0d024c, float:1.8743307E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r8 = androidx.databinding.g.d(r8, r0, r9, r1, r10)
            q8.T4 r8 = (p338q8.T4) r8
            androidx.fragment.app.G r9 = r7.getChildFragmentManager()
            r10 = 2131363892(0x7f0a0834, float:1.8347606E38)
            androidx.fragment.app.o r9 = r9.D(r10)
            boolean r10 = r9 instanceof androidx.navigation.fragment.NavHostFragment
            r0 = 0
            if (r10 == 0) goto L24
            androidx.navigation.fragment.NavHostFragment r9 = (androidx.navigation.fragment.NavHostFragment) r9
            goto L25
        L24:
            r9 = r0
        L25:
            androidx.fragment.app.t r10 = r7.getActivity()
            boolean r2 = r10 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r2 == 0) goto L30
            com.apple.android.music.common.activity.TopNavigationActivity r10 = (com.apple.android.music.common.activity.TopNavigationActivity) r10
            goto L31
        L30:
            r10 = r0
        L31:
            r2 = 1
            if (r10 == 0) goto L41
            if (r9 == 0) goto L41
            androidx.fragment.app.G r3 = r9.getChildFragmentManager()
            if (r3 == 0) goto L41
            com.apple.android.music.common.activity.TopNavigationActivity$a r10 = r10.f41299Y0
            r3.Y(r10, r2)
        L41:
            if (r9 == 0) goto L7d
            O4.J r10 = r9.d1()
            if (r10 == 0) goto L7d
            R4.m r3 = r10.f14735b
            O4.T r4 = r3.f16906s
            r4.getClass()
            java.lang.Class<androidx.navigation.fragment.FragmentNavigator> r5 = androidx.navigation.fragment.FragmentNavigator.class
            java.lang.String r5 = O4.T.a.a(r5)
            O4.S r4 = r4.b(r5)
            androidx.navigation.fragment.FragmentNavigator r4 = (androidx.navigation.fragment.FragmentNavigator) r4
            boolean r4 = r4 instanceof M9.n
            if (r4 != 0) goto L7e
            M9.n r4 = new M9.n
            android.content.Context r5 = r7.requireContext()
            java.lang.String r6 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            androidx.fragment.app.G r9 = r9.getChildFragmentManager()
            java.lang.String r6 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.l.f(r9, r6)
            r4.<init>(r5, r9)
            O4.T r9 = r3.f16906s
            r9.a(r4)
            goto L7e
        L7d:
            r10 = r0
        L7e:
            android.os.Bundle r9 = r7.getArguments()
            if (r9 == 0) goto L94
            M9.p r3 = M9.p.f12358a
            r3.getClass()
            java.lang.String r3 = M9.p.f12361d
            java.lang.Class<com.apple.android.music.common.z> r4 = com.apple.android.music.common.EnumC3570z.class
            java.io.Serializable r9 = com.apple.android.music.utils.ExtensionsKt.l(r9, r3, r4)
            com.apple.android.music.common.z r9 = (com.apple.android.music.common.EnumC3570z) r9
            goto L95
        L94:
            r9 = r0
        L95:
            r7.f41508b = r9
            if (r10 == 0) goto Le9
            O4.K r9 = r10.c()
            if (r9 == 0) goto Le9
            com.apple.android.music.common.z r3 = r7.f41508b
            if (r3 != 0) goto La5
            r3 = -1
            goto Lad
        La5:
            int[] r4 = com.apple.android.music.common.fragment.NavHostContainerFragment.a.f41509a
            int r3 = r3.ordinal()
            r3 = r4[r3]
        Lad:
            if (r3 == r2) goto Le1
            r2 = 2
            if (r3 == r2) goto Ldd
            r2 = 3
            if (r3 == r2) goto Ld9
            r2 = 4
            if (r3 == r2) goto Ld5
            r2 = 5
            if (r3 != r2) goto Lbf
            r2 = 2131820550(0x7f110006, float:1.9273818E38)
            goto Le4
        Lbf:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            com.apple.android.music.common.z r7 = r7.f41508b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Unrecognized BottomTab: "
            r9.<init>(r10)
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            r8.<init>(r7)
            throw r8
        Ld5:
            r2 = 2131820546(0x7f110002, float:1.927381E38)
            goto Le4
        Ld9:
            r2 = 2131820549(0x7f110005, float:1.9273816E38)
            goto Le4
        Ldd:
            r2 = 2131820548(0x7f110004, float:1.9273814E38)
            goto Le4
        Le1:
            r2 = 2131820545(0x7f110001, float:1.9273808E38)
        Le4:
            O4.H r9 = r9.b(r2)
            goto Lea
        Le9:
            r9 = r0
        Lea:
            if (r10 == 0) goto Lfe
            O4.K r2 = r10.c()
            if (r2 == 0) goto Lfe
            r3 = 2131820547(0x7f110003, float:1.9273812E38)
            O4.H r2 = r2.b(r3)
            if (r9 == 0) goto Lfe
            r9.u(r2)
        Lfe:
            if (r9 == 0) goto L164
            android.os.Bundle r2 = r7.getArguments()
            R4.m r3 = r10.f14735b
            r3.r(r9, r2)
            r7.d1(r10, r1)
            boolean r1 = r7.isHidden()
            if (r1 != 0) goto L118
            M9.d r9 = r7.f1(r10, r9)
            r7.f41507a = r9
        L118:
            androidx.fragment.app.t r9 = r7.getActivity()
            if (r9 == 0) goto L15c
            com.apple.android.music.common.fragment.NavHostContainerFragment$b r1 = new com.apple.android.music.common.fragment.NavHostContainerFragment$b
            r1.<init>(r7, r10)
            androidx.lifecycle.C r7 = r7.getViewLifecycleOwner()
            java.lang.String r10 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r7, r10)
            x2.j r9 = r9.f57006c
            java.util.concurrent.CopyOnWriteArrayList<x2.k> r10 = r9.f82868b
            r10.add(r1)
            java.lang.Runnable r10 = r9.f82867a
            r10.run()
            androidx.lifecycle.u r7 = r7.getLifecycle()
            java.util.HashMap r10 = r9.f82869c
            java.lang.Object r2 = r10.remove(r1)
            x2.j$a r2 = (p468x2.C6766j.a) r2
            if (r2 == 0) goto L14f
            androidx.lifecycle.u r3 = r2.f82870a
            x2.i r4 = r2.f82871b
            r3.d(r4)
            r2.f82871b = r0
        L14f:
            x2.i r0 = new x2.i
            r0.<init>(r9, r1)
            x2.j$a r9 = new x2.j$a
            r9.<init>(r7, r0)
            r10.put(r1, r9)
        L15c:
            android.view.View r7 = r8.f30564d
            java.lang.String r8 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            return r7
        L164:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            com.apple.android.music.common.z r7 = r7.f41508b
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "BottomTab: "
            r9.<init>(r10)
            r9.append(r7)
            java.lang.String r7 = "   Unable to inflate nav graph. Something is very wrong!"
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            r8.<init>(r7)
            throw r8
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            super.onDestroyView()
            M9.d r0 = r3.f41507a
            r1 = 0
            if (r0 == 0) goto L11
            boolean r0 = r3.e1(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L12
        L11:
            r0 = r1
        L12:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L1c
            r3.f41507a = r1
        L1c:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean r3) {
            r2 = this;
            super.onHiddenChanged(r3)
            r0 = 0
            if (r3 == 0) goto L1f
            M9.d r3 = r2.f41507a
            if (r3 == 0) goto L13
            boolean r3 = r2.e1(r3)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            goto L14
        L13:
            r3 = r0
        L14:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r1)
            if (r3 == 0) goto L4e
            r2.f41507a = r0
            return
        L1f:
            androidx.fragment.app.G r3 = r2.getChildFragmentManager()
            r1 = 2131363892(0x7f0a0834, float:1.8347606E38)
            androidx.fragment.app.o r3 = r3.D(r1)
            boolean r1 = r3 instanceof androidx.navigation.fragment.NavHostFragment
            if (r1 == 0) goto L31
            androidx.navigation.fragment.NavHostFragment r3 = (androidx.navigation.fragment.NavHostFragment) r3
            goto L32
        L31:
            r3 = r0
        L32:
            if (r3 == 0) goto L39
            O4.J r3 = r3.d1()
            goto L3a
        L39:
            r3 = r0
        L3a:
            if (r3 == 0) goto L42
            R4.m r0 = r3.f14735b
            O4.H r0 = r0.g()
        L42:
            if (r0 == 0) goto L4e
            M9.d r0 = r2.f1(r3, r0)
            r2.f41507a = r0
            r0 = 1
            r2.d1(r3, r0)
        L4e:
            return
    }
}
