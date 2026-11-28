package Sa;

/* JADX INFO: renamed from: Sa.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2147v implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19319c;

    public /* synthetic */ C2147v(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19317a = r2
            r0.f19318b = r1
            r0.f19319c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f19317a
            switch(r0) {
                case 0: goto L35;
                case 1: goto L22;
                default: goto L5;
            }
        L5:
            com.apple.android.music.model.Song r5 = (com.apple.android.music.model.Song) r5
            java.lang.String r0 = "enrichedSong"
            kotlin.jvm.internal.l.g(r5, r0)
            android.os.Handler r0 = com.apple.android.music.player.C3890e.f46362d
            com.apple.android.music.player.d r1 = new com.apple.android.music.player.d
            java.lang.Object r2 = r4.f19318b
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r4.f19319c
            z3.y r4 = (p509z3.y) r4
            r3 = 0
            r1.<init>(r5, r2, r4, r3)
            r0.post(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L22:
            o5.a r5 = (p295o5.a) r5
            java.lang.Object r0 = r4.f19318b
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r0 = (com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl) r0
            java.lang.Object r4 = r4.f19319c
            com.apple.android.music.data.emoji.db.entities.EmojiSubGroup r4 = (com.apple.android.music.data.emoji.db.entities.EmojiSubGroup) r4
            long r4 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.d(r0, r4, r5)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            return r4
        L35:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            java.lang.Object r0 = r4.f19318b
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r0
            java.lang.Object r4 = r4.f19319c
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r4 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.b) r4
            kotlin.Unit r4 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.f(r0, r4, r5)
            return r4
    }
}
