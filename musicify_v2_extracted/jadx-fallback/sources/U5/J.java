package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22098c;

    public /* synthetic */ J(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f22096a = r2
            r0.f22097b = r1
            r0.f22098c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            java.lang.Object r0 = r8.f22098c
            java.lang.Object r1 = r8.f22097b
            int r8 = r8.f22096a
            switch(r8) {
                case 0: goto Lbb;
                case 1: goto La5;
                case 2: goto L6b;
                case 3: goto L50;
                default: goto L9;
            }
        L9:
            z0.S r9 = (p506z0.S) r9
            int r8 = com.apple.android.music.concerts.ConcertHubFragment.f42745d
            java.lang.String r8 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.concerts.ConcertHubFragment r1 = (com.apple.android.music.concerts.ConcertHubFragment) r1
            com.apple.android.music.concerts.ConcertHubViewModel r8 = r1.t1()
            z0.t0 r8 = r8.getShowDateBottomSheetState()
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L3a
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r8 = r0.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r8
            if (r8 == 0) goto L35
            int r8 = r8.length
            if (r8 != 0) goto L3a
        L35:
            r8 = 0
            com.apple.android.music.metrics.c.i(r1, r8)
            goto L4a
        L3a:
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "pageDisplayType"
            java.lang.String r0 = "cardView"
            r8.<init>(r9, r0)
            java.util.Map r8 = p042bi.G.o(r8)
            com.apple.android.music.metrics.c.i(r1, r8)
        L4a:
            com.apple.android.music.concerts.ConcertHubFragment$b r8 = new com.apple.android.music.concerts.ConcertHubFragment$b
            r8.<init>()
            return r8
        L50:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e r9 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e) r9
            java.lang.String r8 = "highlightProps"
            kotlin.jvm.internal.l.g(r9, r8)
            int r4 = r9.f47123a
            int r5 = r9.f47124b
            r2 = r1
            com.apple.android.music.player.A r2 = (com.apple.android.music.player.A) r2
            r3 = r0
            com.apple.android.music.player.A$a r3 = (com.apple.android.music.player.A.a) r3
            int r6 = r9.f47127e
            boolean r7 = r9.f47130h
            r2.W(r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L6b:
            Y5.b$b$b r9 = (Y5.b.AbstractC0289b.C0290b) r9
            java.lang.String r8 = "error"
            kotlin.jvm.internal.l.g(r9, r8)
            i6.e r8 = r9.f26729b
            java.lang.Throwable r8 = r8.f59582c
            r8.getMessage()
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r8 = r0.getValue()
            java.lang.String r8 = (java.lang.String) r8
            com.apple.android.music.common.N r9 = com.apple.android.music.common.N.INSTANCE
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            r1.getTitle()
            com.apple.android.music.common.N r9 = com.apple.android.music.common.N.INSTANCE
            r9.getClass()
            java.lang.String r9 = com.apple.android.music.common.N.t(r1)
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto La2
            boolean r8 = android.text.TextUtils.isEmpty(r9)
            if (r8 != 0) goto La2
            i7.j r8 = p179i7.j.INSTANCE
            r8.v(r9)
        La2:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        La5:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            r9.booleanValue()
            java.util.HashMap<java.lang.String, java.lang.String> r8 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r1.setValue(r9)
            q7.l r8 = p337q7.l.NONE
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lbb:
            o5.a r9 = (p295o5.a) r9
            java.lang.String r8 = "_connection"
            kotlin.jvm.internal.l.g(r9, r8)
            U5.S r1 = (U5.S) r1
            U5.S$a r8 = r1.f22116b
            U5.z r0 = (U5.z) r0
            r8.insert(r9, r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
