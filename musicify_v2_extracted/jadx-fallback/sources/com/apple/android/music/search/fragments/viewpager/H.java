package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment$setupViewPager$1", f = "SearchViewPagerFragment.kt", l = {107}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment f48881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment f48882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment f48884d;

    public H(com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.search.fragments.viewpager.H> r2) {
            r0 = this;
            r0.f48884d = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.search.fragments.viewpager.H r1 = new com.apple.android.music.search.fragments.viewpager.H
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r0 = r0.f48884d
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.search.fragments.viewpager.H r0 = (com.apple.android.music.search.fragments.viewpager.H) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f48883c
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r3 = r10.f48884d
            r8 = 1
            r9 = 0
            if (r1 == 0) goto L1c
            if (r1 != r8) goto L14
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r0 = r10.f48882b
            com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment r10 = r10.f48881a
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L46 java.util.concurrent.CancellationException -> Lda
            goto L3e
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1c:
            p020ai.r.b(r11)
            ja.M0 r11 = p202ja.M0.f60526a     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> Lda
            r10.f48881a = r3     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> Lda
            r10.f48882b = r3     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> Lda
            r10.f48883c = r8     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> Lda
            r11.getClass()     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> Lda
            ja.E0 r11 = p202ja.M0.c()     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> Lda
            java.lang.Integer r1 = new java.lang.Integer     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> Lda
            r1.<init>(r9)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> Lda
            O2.e$a<java.lang.Integer> r2 = p202ja.M0.f60530e     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> Lda
            java.lang.Object r11 = r11.e(r2, r1, r10)     // Catch: java.lang.Exception -> L45 java.util.concurrent.CancellationException -> Lda
            if (r11 != r0) goto L3c
            return r0
        L3c:
            r10 = r3
            r0 = r10
        L3e:
            java.lang.Number r11 = (java.lang.Number) r11     // Catch: java.lang.Exception -> L46 java.util.concurrent.CancellationException -> Lda
            int r10 = r11.intValue()     // Catch: java.lang.Exception -> L46 java.util.concurrent.CancellationException -> Lda
            goto L4a
        L45:
            r10 = r3
        L46:
            int r11 = com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment.f48977k0
            r0 = r10
            r10 = r9
        L4a:
            r0.f48981i0 = r10
            boolean r10 = r3.canLoadContent()
            if (r10 != 0) goto L54
            r3.f48981i0 = r8
        L54:
            android.os.Bundle r10 = r3.getArguments()
            if (r10 == 0) goto L62
            java.lang.String r11 = "intent_key_fragments_to_pop"
            int r10 = r10.getInt(r11, r9)
            r7 = r10
            goto L63
        L62:
            r7 = r9
        L63:
            com.apple.android.music.search.a r2 = new com.apple.android.music.search.a
            boolean r4 = r3.isAddMusicToPlaylistMode()
            int r5 = r3.f2842a0
            int r6 = r3.f2843b0
            r2.<init>(r3, r4, r5, r6, r7)
            r3.f48979g0 = r2
            androidx.viewpager2.widget.ViewPager2 r10 = r3.f48978f0
            r11 = 0
            if (r10 == 0) goto L7c
            androidx.recyclerview.widget.RecyclerView$f r0 = r10.getAdapter()
            goto L7d
        L7c:
            r0 = r11
        L7d:
            com.apple.android.music.search.a r1 = r3.f48979g0
            java.util.Objects.toString(r10)
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            androidx.viewpager2.widget.ViewPager2 r10 = r3.f48978f0
            if (r10 == 0) goto L90
            androidx.recyclerview.widget.RecyclerView$f r11 = r10.getAdapter()
        L90:
            if (r11 != 0) goto Lad
            com.apple.android.music.search.a r10 = r3.f48979g0
            if (r10 == 0) goto Lad
            androidx.viewpager2.widget.ViewPager2 r11 = r3.f48978f0
            if (r11 == 0) goto L9d
            r11.setAdapter(r10)
        L9d:
            androidx.viewpager2.widget.ViewPager2 r10 = r3.f48978f0
            if (r10 == 0) goto La6
            int r11 = r3.f48981i0
            r10.d(r11, r9)
        La6:
            androidx.viewpager2.widget.ViewPager2 r10 = r3.f48978f0
            if (r10 == 0) goto Lad
            r10.setOrientation(r9)
        Lad:
            com.google.android.material.tabs.TabLayout r10 = r3.f48980h0
            if (r10 == 0) goto Lc2
            androidx.viewpager2.widget.ViewPager2 r11 = r3.f48978f0
            if (r11 == 0) goto Lc2
            com.google.android.material.tabs.c r0 = new com.google.android.material.tabs.c
            J4.Z r1 = new J4.Z
            r2 = 7
            r1.<init>(r3, r2)
            r0.<init>(r10, r11, r8, r1)
            r3.f48982j0 = r0
        Lc2:
            com.google.android.material.tabs.c r10 = r3.f48982j0
            if (r10 == 0) goto Lc9
            r10.a()
        Lc9:
            androidx.viewpager2.widget.ViewPager2 r10 = r3.f48978f0
            if (r10 == 0) goto Ld0
            r10.setUserInputEnabled(r9)
        Ld0:
            androidx.viewpager2.widget.ViewPager2 r10 = r3.f48978f0
            if (r10 == 0) goto Ld7
            r10.setOffscreenPageLimit(r8)
        Ld7:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lda:
            r0 = move-exception
            r10 = r0
            throw r10
    }
}
