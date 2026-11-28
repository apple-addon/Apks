package com.apple.android.music.search.fragments.activityfragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends androidx.recyclerview.widget.RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f48861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment f48862b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f48863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment f48864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f48865c;

        public a(android.view.View r1, com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r2, androidx.recyclerview.widget.RecyclerView r3) {
                r0 = this;
                r0.<init>()
                r0.f48863a = r1
                r0.f48864b = r2
                r0.f48865c = r3
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                android.view.View r1 = r0.f48863a
                int r2 = r1.getTop()
                com.apple.android.music.search.d r3 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
                com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r3 = r0.f48864b
                com.apple.android.music.common.MainActivityViewModel r4 = r3.getMainViewModel()
                androidx.lifecycle.MutableLiveData r4 = r4.getLiveStatusBarHeight()
                java.lang.Object r4 = r4.getValue()
                java.lang.Integer r4 = (java.lang.Integer) r4
                if (r4 == 0) goto L22
                int r4 = r4.intValue()
                goto L23
            L22:
                r4 = 0
            L23:
                int r2 = r2 - r4
                androidx.recyclerview.widget.RecyclerView r0 = r0.f48865c
                int r0 = r0.computeVerticalScrollOffset()
                int r0 = java.lang.Math.min(r0, r2)
                float r0 = (float) r0
                float r0 = -r0
                r1.setTranslationY(r0)
                q8.B4 r1 = r3.f48842e
                if (r1 == 0) goto L3e
                eightbitlab.com.blurview.BlurView r1 = r1.f69601a0
                if (r1 == 0) goto L3e
                r1.setTranslationY(r0)
            L3e:
                return
        }
    }

    public e(android.view.View r1, com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r2) {
            r0 = this;
            r0.f48861a = r1
            r0.f48862b = r2
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(androidx.recyclerview.widget.RecyclerView r2, int r3, int r4) {
            r1 = this;
            java.lang.String r3 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r3)
            android.view.View r3 = r1.f48861a
            boolean r4 = r3.isLaidOut()
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r1 = r1.f48862b
            if (r4 == 0) goto L4b
            boolean r4 = r3.isLayoutRequested()
            if (r4 != 0) goto L4b
            int r4 = r3.getTop()
            com.apple.android.music.search.d r0 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            com.apple.android.music.common.MainActivityViewModel r0 = r1.getMainViewModel()
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveStatusBarHeight()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L30
            int r0 = r0.intValue()
            goto L31
        L30:
            r0 = 0
        L31:
            int r4 = r4 - r0
            int r2 = r2.computeVerticalScrollOffset()
            int r2 = java.lang.Math.min(r2, r4)
            float r2 = (float) r2
            float r2 = -r2
            r3.setTranslationY(r2)
            q8.B4 r1 = r1.f48842e
            if (r1 == 0) goto L4a
            eightbitlab.com.blurview.BlurView r1 = r1.f69601a0
            if (r1 == 0) goto L4a
            r1.setTranslationY(r2)
        L4a:
            return
        L4b:
            com.apple.android.music.search.fragments.activityfragment.e$a r4 = new com.apple.android.music.search.fragments.activityfragment.e$a
            r4.<init>(r3, r1, r2)
            r3.addOnLayoutChangeListener(r4)
            return
    }
}
