package E5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3193b;

    public /* synthetic */ a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3192a = r2
            r0.f3193b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r17 = this;
            r0 = r17
            r1 = 0
            r2 = 1
            java.lang.Object r3 = r0.f3193b
            int r0 = r0.f3192a
            switch(r0) {
                case 0: goto L2d1;
                case 1: goto L2ca;
                case 2: goto L2c1;
                case 3: goto L297;
                case 4: goto L55;
                case 5: goto L43;
                case 6: goto L2c;
                case 7: goto L25;
                case 8: goto L1a;
                case 9: goto L12;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.replayinapp.ReplayRoomFragment r3 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r3
            kotlin.Unit r0 = com.apple.android.music.replayinapp.ReplayRoomFragment.E1(r3)
            return r0
        L12:
            w0.N4 r3 = (p446w0.N4) r3
            r3.b()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1a:
            com.apple.mediaservices.amskit.network.HTTPResponse r3 = (com.apple.mediaservices.amskit.network.HTTPResponse) r3
            int r0 = com.apple.mediaservices.amskit.network.HTTPResponse.j(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L25:
            com.apple.mediaservices.amsfacade.internal.AmsApiImpl r3 = (com.apple.mediaservices.amsfacade.internal.AmsApiImpl) r3
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r0 = com.apple.mediaservices.amsfacade.internal.AmsApiImpl.j(r3)
            return r0
        L2c:
            int r0 = com.apple.android.music.room.MultiRoomFragment.f48582f
            com.apple.android.music.room.MultiRoomFragment r3 = (com.apple.android.music.room.MultiRoomFragment) r3
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r3.getFloatingElementsViewModel()
            r0.setTopGradientVisible(r2)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r3.getFloatingElementsViewModel()
            com.apple.android.music.viewmodel.h r1 = com.apple.android.music.viewmodel.h.AUTO
            r0.setSystemBarAppearance(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L43:
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r3.getLibraryAttributes()
            if (r0 == 0) goto L4f
            int r1 = r0.getPinAction()
        L4f:
            z0.A0 r0 = new z0.A0
            r0.<init>(r1)
            return r0
        L55:
            androidx.navigation.fragment.NavHostFragment r3 = (androidx.navigation.fragment.NavHostFragment) r3
            android.content.Context r0 = r3.getContext()
            if (r0 == 0) goto L28f
            O4.J r4 = new O4.J
            r4.<init>(r0)
            R4.m r5 = r4.f14735b
            r5.getClass()
            androidx.lifecycle.C r6 = r5.f16901n
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto L70
            goto L88
        L70:
            androidx.lifecycle.C r6 = r5.f16901n
            R4.g r7 = r5.f16905r
            if (r6 == 0) goto L7f
            androidx.lifecycle.u r6 = r6.getLifecycle()
            if (r6 == 0) goto L7f
            r6.d(r7)
        L7f:
            r5.f16901n = r3
            androidx.lifecycle.u r6 = r3.getLifecycle()
            r6.a(r7)
        L88:
            androidx.lifecycle.f0 r6 = r3.getViewModelStore()
            java.lang.String r7 = "<get-viewModelStore>(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            androidx.navigation.NavControllerViewModel r7 = r5.f16902o
            androidx.navigation.NavControllerViewModel$a r8 = androidx.navigation.NavControllerViewModel.Companion
            r8.getClass()
            androidx.navigation.NavControllerViewModel r8 = androidx.navigation.NavControllerViewModel.a.a(r6)
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto La3
            goto Lb1
        La3:
            bi.l<O4.s> r7 = r5.f16894f
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L287
            androidx.navigation.NavControllerViewModel r6 = androidx.navigation.NavControllerViewModel.a.a(r6)
            r5.f16902o = r6
        Lb1:
            androidx.navigation.fragment.b r6 = new androidx.navigation.fragment.b
            android.content.Context r7 = r3.requireContext()
            java.lang.String r8 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            androidx.fragment.app.G r9 = r3.getChildFragmentManager()
            java.lang.String r10 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            r6.<init>(r7, r9)
            O4.T r7 = r5.f16906s
            r7.a(r6)
            androidx.navigation.fragment.FragmentNavigator r6 = new androidx.navigation.fragment.FragmentNavigator
            android.content.Context r9 = r3.requireContext()
            kotlin.jvm.internal.l.f(r9, r8)
            androidx.fragment.app.G r8 = r3.getChildFragmentManager()
            kotlin.jvm.internal.l.f(r8, r10)
            int r10 = r3.getId()
            if (r10 == 0) goto Le7
            r11 = -1
            if (r10 == r11) goto Le7
            goto Lea
        Le7:
            r10 = 2131363879(0x7f0a0827, float:1.834758E38)
        Lea:
            r6.<init>(r9, r8, r10)
            r7.a(r6)
            k5.c r6 = r3.getSavedStateRegistry()
            java.lang.String r7 = "android-support-nav:fragment:navControllerState"
            android.os.Bundle r6 = r6.a(r7)
            if (r6 == 0) goto L223
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r6.setClassLoader(r0)
            java.lang.String r0 = "android-support-nav:controller:navigatorState"
            boolean r9 = r6.containsKey(r0)
            if (r9 == 0) goto L110
            android.os.Bundle r0 = p218k5.b.b(r0, r6)
            goto L111
        L110:
            r0 = 0
        L111:
            r5.f16892d = r0
            java.lang.String r0 = "android-support-nav:controller:backStack"
            boolean r9 = r6.containsKey(r0)
            if (r9 == 0) goto L128
            java.util.ArrayList r0 = p218k5.b.c(r0, r6)
            android.os.Bundle[] r9 = new android.os.Bundle[r1]
            java.lang.Object[] r0 = r0.toArray(r9)
            android.os.Bundle[] r0 = (android.os.Bundle[]) r0
            goto L129
        L128:
            r0 = 0
        L129:
            r5.f16893e = r0
            java.util.LinkedHashMap r0 = r5.f16900m
            r0.clear()
            java.lang.String r9 = "android-support-nav:controller:backStackDestIds"
            boolean r10 = r6.containsKey(r9)
            if (r10 == 0) goto L17e
            java.lang.String r10 = "android-support-nav:controller:backStackIds"
            boolean r11 = r6.containsKey(r10)
            if (r11 == 0) goto L17e
            int[] r11 = r6.getIntArray(r9)
            if (r11 == 0) goto L189
            java.util.ArrayList r9 = r6.getStringArrayList(r10)
            if (r9 == 0) goto L183
            int r10 = r11.length
            r12 = r1
            r13 = r12
        L14f:
            if (r12 >= r10) goto L17e
            r14 = r11[r12]
            int r15 = r13 + 1
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r17 = 0
            java.util.LinkedHashMap r8 = r5.l
            r16 = r2
            java.lang.Object r2 = r9.get(r13)
            java.lang.String r1 = ""
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 != 0) goto L172
            java.lang.Object r1 = r9.get(r13)
            java.lang.String r1 = (java.lang.String) r1
            goto L174
        L172:
            r1 = r17
        L174:
            r8.put(r14, r1)
            int r12 = r12 + 1
            r13 = r15
            r2 = r16
            r1 = 0
            goto L14f
        L17e:
            r16 = r2
            r17 = 0
            goto L18f
        L183:
            r17 = 0
            B3.h.n(r10)
            throw r17
        L189:
            r17 = 0
            B3.h.n(r9)
            throw r17
        L18f:
            java.lang.String r1 = "android-support-nav:controller:backStackStates"
            boolean r2 = r6.containsKey(r1)
            if (r2 == 0) goto L200
            java.util.ArrayList r2 = r6.getStringArrayList(r1)
            if (r2 == 0) goto L1fc
            java.util.Iterator r1 = r2.iterator()
        L1a1:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L200
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "android-support-nav:controller:backStackStates:"
            r8.<init>(r9)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r10 = "key"
            kotlin.jvm.internal.l.g(r8, r10)
            boolean r8 = r6.containsKey(r8)
            if (r8 == 0) goto L1a1
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r9)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.util.ArrayList r8 = p218k5.b.c(r8, r6)
            bi.l r9 = new bi.l
            int r10 = r8.size()
            r9.<init>(r10)
            java.util.Iterator r8 = r8.iterator()
        L1e3:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L1f8
            java.lang.Object r10 = r8.next()
            android.os.Bundle r10 = (android.os.Bundle) r10
            O4.t r11 = new O4.t
            r11.<init>(r10)
            r9.addLast(r11)
            goto L1e3
        L1f8:
            r0.put(r2, r9)
            goto L1a1
        L1fc:
            B3.h.n(r1)
            throw r17
        L200:
            java.lang.String r0 = "android-support-nav:controller:deepLinkHandled"
            r1 = 0
            boolean r2 = r6.getBoolean(r0, r1)
            if (r2 != 0) goto L214
            r1 = r16
            boolean r0 = r6.getBoolean(r0, r1)
            if (r0 != r1) goto L214
            r0 = r17
            goto L218
        L214:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
        L218:
            if (r0 == 0) goto L21f
            boolean r0 = r0.booleanValue()
            goto L220
        L21f:
            r0 = 0
        L220:
            r4.f14738e = r0
            goto L225
        L223:
            r17 = 0
        L225:
            k5.c r0 = r3.getSavedStateRegistry()
            androidx.navigation.fragment.h r1 = new androidx.navigation.fragment.h
            r1.<init>(r4)
            r0.c(r7, r1)
            k5.c r0 = r3.getSavedStateRegistry()
            java.lang.String r1 = "android-support-nav:fragment:graphId"
            android.os.Bundle r0 = r0.a(r1)
            if (r0 == 0) goto L243
            int r0 = r0.getInt(r1)
            r3.f32416c = r0
        L243:
            k5.c r0 = r3.getSavedStateRegistry()
            androidx.navigation.fragment.i r2 = new androidx.navigation.fragment.i
            r2.<init>(r3)
            r0.c(r1, r2)
            int r0 = r3.f32416c
            if (r0 == 0) goto L261
            O4.K r1 = r4.c()
            O4.H r0 = r1.b(r0)
            r2 = r17
            r5.r(r0, r2)
            goto L286
        L261:
            r2 = r17
            android.os.Bundle r0 = r3.getArguments()
            if (r0 == 0) goto L26e
            int r1 = r0.getInt(r1)
            goto L26f
        L26e:
            r1 = 0
        L26f:
            if (r0 == 0) goto L278
            java.lang.String r2 = "android-support-nav:fragment:startDestinationArgs"
            android.os.Bundle r8 = r0.getBundle(r2)
            goto L279
        L278:
            r8 = r2
        L279:
            if (r1 == 0) goto L286
            O4.K r0 = r4.c()
            O4.H r0 = r0.b(r1)
            r5.r(r0, r8)
        L286:
            return r4
        L287:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "ViewModelStore should be set before setGraph call"
            r0.<init>(r1)
            throw r0
        L28f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "NavController cannot be created before the fragment is attached"
            r0.<init>(r1)
            throw r0
        L297:
            Wb.A r3 = (Wb.A) r3
            z0.z0 r0 = r3.f24848e
            float r0 = r0.a()
            float r0 = -r0
            z0.A0 r1 = r3.f24846c
            int r1 = r1.p()
            float r2 = r3.e()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L2b1
            r1 = 0
            goto L2bc
        L2b1:
            float r2 = r3.e()
            float r0 = r0 / r2
            int r0 = (int) r0
            r2 = 0
            int r1 = p425ui.j.h(r0, r2, r1)
        L2bc:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            return r0
        L2c1:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r0 = r3.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r0
            return r0
        L2ca:
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r3 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel) r3
            kotlin.Unit r0 = com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.c(r3)
            return r0
        L2d1:
            r1 = r2
            E5.b r3 = (E5.b) r3
            java.lang.Object r0 = r3.f3194a
            java.lang.ClassLoader r0 = (java.lang.ClassLoader) r0
            java.lang.String r2 = "androidx.window.extensions.WindowExtensionsProvider"
            java.lang.Class r0 = r0.loadClass(r2)
            java.lang.String r2 = "loadClass(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]
            java.lang.String r6 = "getWindowExtensions"
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r6, r5)
            java.lang.Object r3 = r3.f3194a
            java.lang.ClassLoader r3 = (java.lang.ClassLoader) r3
            java.lang.String r5 = "androidx.window.extensions.WindowExtensions"
            java.lang.Class r3 = r3.loadClass(r5)
            kotlin.jvm.internal.l.f(r3, r2)
            kotlin.jvm.internal.l.d(r0)
            java.lang.Class r2 = r0.getReturnType()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L311
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isPublic(r0)
            if (r0 == 0) goto L311
            goto L312
        L311:
            r1 = r4
        L312:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
    }
}
