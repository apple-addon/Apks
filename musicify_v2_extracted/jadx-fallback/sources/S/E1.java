package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18567b;

    public /* synthetic */ E1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18566a = r2
            r0.f18567b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
            java.lang.Object r0 = r5.f18567b
            int r5 = r5.f18566a
            switch(r5) {
                case 0: goto L58;
                default: goto L7;
            }
        L7:
            java.lang.String r6 = (java.lang.String) r6
            android.os.Bundle r7 = (android.os.Bundle) r7
            java.lang.String r5 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            java.lang.String r5 = "key"
            kotlin.jvm.internal.l.g(r6, r5)
            java.lang.String r5 = "listenerBundle"
            kotlin.jvm.internal.l.g(r7, r5)
            java.lang.String r5 = "reaction_fragment_latest"
            java.lang.String r5 = r7.getString(r5)
            com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r0
            com.apple.android.music.common.actionsheet.ReactionsViewModel r6 = r0.R1()
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.getLatestReaction()
            if (r6 == 0) goto L32
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L32
            r6.getReaction()
        L32:
            com.apple.android.music.common.actionsheet.ReactionsViewModel r6 = r0.R1()
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.getLatestReaction()
            if (r6 == 0) goto L47
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
            if (r6 == 0) goto L47
            java.lang.String r6 = r6.getReaction()
            goto L48
        L47:
            r6 = 0
        L48:
            boolean r6 = kotlin.jvm.internal.l.c(r6, r5)
            if (r6 != 0) goto L55
            com.apple.android.music.common.actionsheet.ReactionsViewModel r6 = r0.R1()
            r6.updateReaction(r5)
        L55:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L58:
            O1.l r6 = (O1.l) r6
            O1.n r7 = (O1.n) r7
            long r5 = r6.f14406a
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r1
            int r5 = (int) r5
            O0.c$c r0 = (O0.c.InterfaceC0144c) r0
            r6 = 0
            int r5 = r0.a(r6, r5)
            long r6 = (long) r6
            r0 = 32
            long r6 = r6 << r0
            long r3 = (long) r5
            long r0 = r3 & r1
            long r5 = r6 | r0
            O1.j r7 = new O1.j
            r7.<init>(r5)
            return r7
    }
}
