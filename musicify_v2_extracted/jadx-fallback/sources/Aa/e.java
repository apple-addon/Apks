package Aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f386b;

    public /* synthetic */ e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f385a = r2
            r0.f386b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            r0 = 0
            r1 = 1
            int r2 = r5.f385a
            switch(r2) {
                case 0: goto L115;
                case 1: goto Ld7;
                case 2: goto L9e;
                case 3: goto L93;
                case 4: goto L79;
                case 5: goto L67;
                case 6: goto L5b;
                case 7: goto L52;
                case 8: goto L18;
                default: goto L7;
            }
        L7:
            int r0 = com.apple.android.music.social.fragments.SocialProfileRoomFragment.f50080c
            ic.b r0 = new ic.b
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = new com.apple.android.music.figarometrics.events.PageRenderEvent
            java.lang.Object r5 = r5.f386b
            com.apple.android.music.social.fragments.SocialProfileRoomFragment r5 = (com.apple.android.music.social.fragments.SocialProfileRoomFragment) r5
            r1.<init>(r5)
            r0.<init>(r1)
            return r0
        L18:
            java.lang.Object r5 = r5.f386b
            com.apple.android.music.settings2.fragment.SettingsFragment r5 = (com.apple.android.music.settings2.fragment.SettingsFragment) r5
            int r0 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            androidx.fragment.app.t r0 = r5.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto L4f
            androidx.fragment.app.t r5 = r5.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            boolean r0 = r5 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto L4f
            O7.g r0 = O7.g.c()
            com.apple.android.music.utils.o r1 = com.apple.android.music.utils.C4153i.f51287c
            if (r1 == 0) goto L40
            r1.dispose()
        L40:
            com.apple.android.music.utils.o r1 = new com.apple.android.music.utils.o
            r1.<init>(r5, r0)
            Xh.b r5 = r0.f14795e
            r5.d(r1)
            com.apple.android.music.utils.C4153i.f51287c = r1
            r0.e()
        L4f:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L52:
            java.lang.Object r5 = r5.f386b
            com.apple.android.music.radio2.RadioViewModel r5 = (com.apple.android.music.radio2.RadioViewModel) r5
            Ah.b r5 = com.apple.android.music.radio2.RadioViewModel.d(r5)
            return r5
        L5b:
            int r0 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
            com.apple.android.music.player2.FullScreenVideoActivity$a r0 = new com.apple.android.music.player2.FullScreenVideoActivity$a
            java.lang.Object r5 = r5.f386b
            com.apple.android.music.player2.FullScreenVideoActivity r5 = (com.apple.android.music.player2.FullScreenVideoActivity) r5
            r0.<init>(r5)
            return r0
        L67:
            java.lang.Object r5 = r5.f386b
            com.apple.android.music.common.views.EmojiSearchFragment r5 = (com.apple.android.music.common.views.EmojiSearchFragment) r5
            androidx.fragment.app.o r5 = r5.requireParentFragment()
            androidx.fragment.app.o r5 = r5.requireParentFragment()
            java.lang.String r0 = "requireParentFragment(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
        L79:
            int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.Object r5 = r5.f386b
            B7.e r5 = (B7.e) r5
            z0.C0 r5 = r5.f942c
            java.lang.Object r5 = r5.getValue()
            B7.b r5 = (B7.b) r5
            if (r5 == 0) goto L8e
            boolean r5 = r5.f926b
            if (r5 != r1) goto L8e
            r0 = r1
        L8e:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            return r5
        L93:
            java.lang.Object r5 = r5.f386b
            I.c r5 = (I.C1231c) r5
            java.lang.Object r5 = r5.d()
            O1.f r5 = (O1.f) r5
            return r5
        L9e:
            java.lang.Object r5 = r5.f386b
            J1.d r5 = (J1.d) r5
            z0.C0 r0 = r5.f7860c
            java.lang.Object r0 = r0.getValue()
            U0.f r0 = (U0.f) r0
            long r0 = r0.f21757a
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lb6
            goto Lc6
        Lb6:
            z0.C0 r0 = r5.f7860c
            java.lang.Object r1 = r0.getValue()
            U0.f r1 = (U0.f) r1
            long r1 = r1.f21757a
            boolean r1 = U0.f.e(r1)
            if (r1 == 0) goto Lc8
        Lc6:
            r5 = 0
            goto Ld6
        Lc8:
            java.lang.Object r0 = r0.getValue()
            U0.f r0 = (U0.f) r0
            long r0 = r0.f21757a
            V0.d0 r5 = r5.f7858a
            android.graphics.Shader r5 = r5.b(r0)
        Ld6:
            return r5
        Ld7:
            java.lang.Object r5 = r5.f386b
            G5.g r5 = (G5.g) r5
            E5.b r2 = r5.f5037c
            java.lang.Object r2 = r2.f3194a
            java.lang.ClassLoader r2 = (java.lang.ClassLoader) r2
            java.lang.String r3 = "androidx.window.extensions.WindowExtensions"
            java.lang.Class r2 = r2.loadClass(r3)
            java.lang.String r3 = "loadClass(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Class[] r3 = new java.lang.Class[r0]
            java.lang.String r4 = "getWindowLayoutComponent"
            java.lang.reflect.Method r2 = r2.getMethod(r4, r3)
            java.lang.Class r5 = r5.b()
            kotlin.jvm.internal.l.d(r2)
            int r3 = r2.getModifiers()
            boolean r3 = java.lang.reflect.Modifier.isPublic(r3)
            if (r3 == 0) goto L110
            java.lang.Class r2 = r2.getReturnType()
            boolean r5 = r2.equals(r5)
            if (r5 == 0) goto L110
            r0 = r1
        L110:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            return r5
        L115:
            java.lang.Object r5 = r5.f386b
            com.apple.android.music.room2.PathRoomFragment r5 = (com.apple.android.music.room2.PathRoomFragment) r5
            androidx.lifecycle.e0$c r5 = com.apple.android.music.room2.PathRoomFragment.t1(r5)
            return r5
    }
}
