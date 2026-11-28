package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25902c;

    public /* synthetic */ F(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f25900a = r2
            r0.f25901b = r1
            r0.f25902c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r12) {
            r11 = this;
            int r12 = r11.f25900a
            switch(r12) {
                case 0: goto Lc5;
                default: goto L5;
            }
        L5:
            java.lang.Object r12 = r11.f25901b
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r12 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r12
            q8.tb r0 = r12.f38934d
            r1 = 0
            java.lang.String r2 = "mBinding"
            if (r0 == 0) goto Lc1
            java.lang.String r3 = "floatingAppBarContainer"
            androidx.compose.ui.platform.ComposeView r0 = r0.f73568d0
            kotlin.jvm.internal.l.f(r0, r3)
            r3 = 8
            r0.setVisibility(r3)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r4 = r12.f38940g
            if (r4 == 0) goto Lbb
            r9 = 6
            r10 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            android.animation.Animator r0 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.animateHeader$default(r4, r5, r6, r8, r9, r10)
            android.content.Context r3 = r12.getContext()
            int r3 = com.apple.android.music.utils.f1.d(r3)
            java.lang.Object r11 = r11.f25902c
            q8.R1 r11 = (p338q8.R1) r11
            androidx.constraintlayout.widget.ConstraintLayout r11 = r11.f70977X
            int r11 = r11.getHeight()
            int r11 = r3 - r11
            int r11 = r11 / 2
            q8.tb r4 = r12.f38934d
            if (r4 == 0) goto Lb7
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = r4.f73570f0
            int r4 = r4.getPaddingTop()
            int r3 = r4 - r3
            int r3 = r3 + r11
            q8.tb r11 = r12.f38934d
            if (r11 == 0) goto Lb3
            int[] r3 = new int[]{r4, r3}
            androidx.coordinatorlayout.widget.CoordinatorLayout r11 = r11.f73570f0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r4 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            android.animation.ObjectAnimator r11 = android.animation.ObjectAnimator.ofInt(r11, r4, r3)
            if (r0 == 0) goto L64
            long r3 = r0.getDuration()
            goto L66
        L64:
            r3 = 0
        L66:
            r11.setDuration(r3)
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController$e r0 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.Companion
            r0.getClass()
            android.view.animation.PathInterpolator r0 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.access$getHEADER_ANIMATION_INTERPOLATOR$cp()
            r11.setInterpolator(r0)
            r11.start()
            q8.tb r11 = r12.f38934d
            if (r11 == 0) goto Laf
            java.lang.String r0 = "collapseLayout"
            com.google.android.material.appbar.CollapsingToolbarLayout r11 = r11.f73565a0
            kotlin.jvm.internal.l.f(r11, r0)
            android.view.ViewGroup$LayoutParams r0 = r11.getLayoutParams()
            if (r0 == 0) goto La7
            com.google.android.material.appbar.AppBarLayout$e r0 = (com.google.android.material.appbar.AppBarLayout.e) r0
            int r3 = r0.f54257a
            r3 = r3 | 2
            r0.f54257a = r3
            r11.setLayoutParams(r0)
            q8.tb r11 = r12.f38934d
            if (r11 == 0) goto La3
            java.lang.String r0 = "nonUberSearchFilter"
            q8.R1 r11 = r11.f73569e0
            kotlin.jvm.internal.l.f(r11, r0)
            r12.D1(r11)
            return
        La3:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        La7:
            java.lang.NullPointerException r11 = new java.lang.NullPointerException
            java.lang.String r12 = "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams"
            r11.<init>(r12)
            throw r11
        Laf:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        Lb3:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        Lb7:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        Lbb:
            java.lang.String r11 = "playlistPageController"
            kotlin.jvm.internal.l.m(r11)
            throw r1
        Lc1:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        Lc5:
            u.a$d r12 = new u.a$d
            r12.<init>()
            u.a r12 = r12.a()
            java.lang.Object r0 = r11.f25901b
            com.apple.android.music.mediaapi.models.Link r0 = (com.apple.android.music.mediaapi.models.Link) r0
            java.lang.String r0 = r0.getUrl()
            if (r0 == 0) goto L109
            android.net.Uri r1 = android.net.Uri.parse(r0)     // Catch: android.content.ActivityNotFoundException -> L109
            java.lang.String r2 = r1.getScheme()     // Catch: android.content.ActivityNotFoundException -> L109
            java.lang.Object r11 = r11.f25902c
            X8.m0 r11 = (X8.m0) r11
            if (r2 == 0) goto Lf7
            int r2 = r2.length()     // Catch: android.content.ActivityNotFoundException -> L109
            if (r2 != 0) goto Led
            goto Lf7
        Led:
            e.i r11 = r11.f26051a     // Catch: android.content.ActivityNotFoundException -> L109
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: android.content.ActivityNotFoundException -> L109
            r12.a(r11, r0)     // Catch: android.content.ActivityNotFoundException -> L109
            goto L109
        Lf7:
            android.net.Uri$Builder r0 = r1.buildUpon()     // Catch: android.content.ActivityNotFoundException -> L109
            java.lang.String r1 = "https"
            r0.scheme(r1)     // Catch: android.content.ActivityNotFoundException -> L109
            e.i r11 = r11.f26051a     // Catch: android.content.ActivityNotFoundException -> L109
            android.net.Uri r0 = r0.build()     // Catch: android.content.ActivityNotFoundException -> L109
            r12.a(r11, r0)     // Catch: android.content.ActivityNotFoundException -> L109
        L109:
            return
    }
}
