package com.apple.android.music.collection.mediaapi.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends androidx.viewpager2.widget.ViewPager2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n7.a.d f38583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController f38584b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38585a = null;

        static {
                n7.a$d[] r0 = n7.a.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                n7.a$d r1 = n7.a.d.NONE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                n7.a$d r1 = n7.a.d.CUSTOM_ARTWORK     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                n7.a$d r1 = n7.a.d.GENERATED_ARTWORK     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                n7.a$d r1 = n7.a.d.FOUR_UP     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.collection.mediaapi.controller.d.a.f38585a = r0
                return
        }
    }

    public d(n7.a.d r1, com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r2) {
            r0 = this;
            r0.f38583a = r1
            r0.f38584b = r2
            r0.<init>()
            return
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void c(int r4) {
            r3 = this;
            int[] r0 = com.apple.android.music.collection.mediaapi.controller.d.a.f38585a
            n7.a$d r1 = r3.f38583a
            int r2 = r1.ordinal()
            r0 = r0[r2]
            r2 = 1
            if (r0 == r2) goto L1d
            r2 = 2
            if (r0 == r2) goto L1d
            r2 = 3
            if (r0 == r2) goto L1d
            r2 = 4
            if (r0 != r2) goto L17
            goto L1d
        L17:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L1d:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getTAG$cp()
            java.util.Objects.toString(r1)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r3 = r3.f38584b
            com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getViewModel$p(r3)
            java.util.List r0 = r0.getCoversList()
            r1 = 0
            if (r0 == 0) goto L3b
            java.lang.Object r0 = p042bi.v.e0(r4, r0)
            n7.a$a r0 = (p277n7.a.C0776a) r0
            if (r0 == 0) goto L3b
            int r0 = r0.f65765b
            goto L3c
        L3b:
            r0 = r1
        L3c:
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$setCurrentGeneratedArt$p(r3, r0)
            if (r4 != 0) goto L69
            androidx.viewpager2.widget.ViewPager2 r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$getCoverViewPager$p(r3)
            if (r0 == 0) goto L4c
            android.view.View r0 = r0.getChildAt(r1)
            goto L4d
        L4c:
            r0 = 0
        L4d:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView"
            kotlin.jvm.internal.l.e(r0, r1)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            android.view.View r4 = r0.getChildAt(r4)
            if (r4 == 0) goto L69
            boolean r0 = com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.access$isPlaylistCollaborator$p(r3)
            if (r0 != 0) goto L69
            com.apple.android.music.collection.mediaapi.fragment.Q r0 = new com.apple.android.music.collection.mediaapi.fragment.Q
            r1 = 5
            r0.<init>(r3, r1)
            r4.setOnClickListener(r0)
        L69:
            return
    }
}
