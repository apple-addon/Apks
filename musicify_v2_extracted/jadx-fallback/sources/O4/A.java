package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14594b;

    public /* synthetic */ A(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f14593a = r2
            r0.f14594b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r8 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r8.f14594b
            int r8 = r8.f14593a
            switch(r8) {
                case 0: goto L125;
                case 1: goto L114;
                case 2: goto L107;
                case 3: goto Led;
                case 4: goto Lb0;
                case 5: goto L8f;
                case 6: goto L7d;
                case 7: goto L75;
                case 8: goto L59;
                default: goto L9;
            }
        L9:
            z1.t r2 = (p507z1.C7031t) r2
            java.util.ArrayList r8 = r2.f86409e
            boolean r2 = r8.isEmpty()
            if (r2 == 0) goto L14
            goto L46
        L14:
            r1 = 0
            java.lang.Object r1 = r8.get(r1)
            r2 = r1
            z1.v r2 = (p507z1.C7033v) r2
            H1.d r2 = r2.f86417a
            A1.q r2 = r2.f5983i
            float r2 = r2.c()
            int r3 = p042bi.o.s(r8)
            if (r0 > r3) goto L46
            r4 = r0
        L2b:
            java.lang.Object r5 = r8.get(r4)
            r6 = r5
            z1.v r6 = (p507z1.C7033v) r6
            H1.d r6 = r6.f86417a
            A1.q r6 = r6.f5983i
            float r6 = r6.c()
            int r7 = java.lang.Float.compare(r2, r6)
            if (r7 >= 0) goto L42
            r1 = r5
            r2 = r6
        L42:
            if (r4 == r3) goto L46
            int r4 = r4 + r0
            goto L2b
        L46:
            z1.v r1 = (p507z1.C7033v) r1
            if (r1 == 0) goto L53
            H1.d r8 = r1.f86417a
            A1.q r8 = r8.f5983i
            float r8 = r8.c()
            goto L54
        L53:
            r8 = 0
        L54:
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            return r8
        L59:
            u0.m r2 = (p410u0.m) r2
            float r8 = r2.a()
            z0.z0 r0 = r2.f76384g
            float r0 = r0.a()
            float r8 = r8 / r0
            r0 = 1065353216(0x3f800000, float:1.0)
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 < 0) goto L6d
            goto L70
        L6d:
            r0 = 1050253722(0x3e99999a, float:0.3)
        L70:
            java.lang.Float r8 = java.lang.Float.valueOf(r0)
            return r8
        L75:
            p9.h r8 = new p9.h
            com.apple.android.music.mediaapi.cache.MediaApiCache_Impl r2 = (com.apple.android.music.mediaapi.cache.MediaApiCache_Impl) r2
            r8.<init>(r2)
            return r8
        L7d:
            int r8 = com.apple.android.music.concerts.ConcertHubFragment.f42745d
            com.apple.android.music.common.views.b0 r8 = new com.apple.android.music.common.views.b0
            r0 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            r8.<init>(r0)
            com.apple.android.music.concerts.ConcertHubFragment r2 = (com.apple.android.music.concerts.ConcertHubFragment) r2
            r2.onOptionsItemSelected(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L8f:
            int r8 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r2 = (com.apple.android.music.settings2.fragment.SettingsFragment) r2
            O4.w r8 = E1.M.g(r2)
            r0 = 2131361927(0x7f0a0087, float:1.834362E38)
            r8.e(r0, r1, r1, r1)
            androidx.fragment.app.t r8 = r2.getActivity()
            boolean r0 = r8 instanceof com.apple.android.music.common.MainActivity
            if (r0 == 0) goto La8
            r1 = r8
            com.apple.android.music.common.MainActivity r1 = (com.apple.android.music.common.MainActivity) r1
        La8:
            if (r1 == 0) goto Lad
            r1.n1()
        Lad:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lb0:
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r2 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment) r2
            r2.f46560f1 = r1
            boolean r8 = r2.isResumed()
            r1 = 3
            if (r8 == 0) goto Ldc
            boolean r8 = r2.isHidden()
            if (r8 != 0) goto Ldc
            boolean r8 = r2.h1(r1)
            if (r8 == 0) goto Ldc
            com.apple.android.music.model.BaseContentItem r8 = r2.f46818c
            if (r8 == 0) goto Lea
            java.lang.String r8 = r8.getId()
            if (r8 == 0) goto Lea
            r2.n2()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r8 = r2.f46569m1
            com.apple.android.music.model.BaseContentItem r0 = r2.f46818c
            r8.loadLyrics(r0)
            goto Lea
        Ldc:
            r2.isResumed()
            r2.isHidden()
            r2.h1(r1)
            r2.f46563i1 = r0
            r2.o2()
        Lea:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Led:
            int r8 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            boolean r8 = F9.o.t()
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = (com.apple.android.music.library3.LibraryComposeContentFragment) r2
            if (r8 == 0) goto Lfe
            r2.F()
            r2.invalidateOptionsMenu()
            goto L101
        Lfe:
            r2.Z0()
        L101:
            r2.u()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L107:
            W.r0 r2 = (W.r0) r2
            W.o0 r8 = r2.f24569M
            float r8 = r8.f()
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            return r8
        L114:
            I.c r2 = (I.C1231c) r2
            java.lang.Object r8 = r2.d()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            return r8
        L125:
            O4.E r2 = (O4.E) r2
            java.lang.Object r8 = r2.f14616j
            java.lang.Object r8 = r8.getValue()
            kotlin.Pair r8 = (kotlin.Pair) r8
            if (r8 == 0) goto L139
            java.lang.Object r8 = r8.getFirst()
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L13e
        L139:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L13e:
            return r8
    }
}
