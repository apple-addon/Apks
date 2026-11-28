package p024b0;

/* JADX INFO: renamed from: b0.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3046u0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f34694b;

    public /* synthetic */ C3046u0(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f34693a = r2
            r0.f34694b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            z0.t0 r0 = r2.f34694b
            int r2 = r2.f34693a
            switch(r2) {
                case 0: goto L2e;
                case 1: goto L1b;
                default: goto L7;
            }
        L7:
            java.lang.Object r2 = r0.getValue()
            com.apple.android.music.lyrics.StaticLyricsFragment r2 = (com.apple.android.music.lyrics.StaticLyricsFragment) r2
            com.apple.android.music.common.views.b0 r0 = new com.apple.android.music.common.views.b0
            r1 = 2131364298(0x7f0a09ca, float:1.834843E38)
            r0.<init>(r1)
            r2.onOptionsItemSelected(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1b:
            int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.Object r2 = r0.getValue()
            kotlin.Pair r2 = (kotlin.Pair) r2
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r2.getFirst()
            com.apple.android.music.mediaapi.models.Album r2 = (com.apple.android.music.mediaapi.models.Album) r2
            goto L2d
        L2c:
            r2 = 0
        L2d:
            return r2
        L2e:
            java.lang.Object r2 = r0.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.booleanValue()
            return r2
    }
}
