package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Dh.e, p152h.b, Dh.g, com.apple.android.music.player.PlayerTransitionImageView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5092b;

    public /* synthetic */ e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5091a = r2
            r0.f5092b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f5092b
            int r1 = r1.f5091a
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            switch(r1) {
                case 0: goto L14;
                default: goto L9;
            }
        L9:
            if (r2 == 0) goto Le
            r2.getMessage()
        Le:
            com.apple.android.music.settings.fragment.NotificationsSettingsFragment r0 = (com.apple.android.music.settings.fragment.NotificationsSettingsFragment) r0
            r0.onResponseError(r2)
            return
        L14:
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "addDownloadableArtist query operation resulted in ERROR "
            G8.x r0 = (G8.x) r0
            r0.k(r1)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r3) {
            r2 = this;
            com.apple.android.music.common.O r3 = (com.apple.android.music.common.O) r3
            java.lang.Object r2 = r2.f5092b
            com.apple.android.music.common.N r2 = (com.apple.android.music.common.N) r2
            r2.getClass()
            com.apple.android.music.model.CollectionItemView r0 = r3.f40600d
            com.apple.android.music.common.M r1 = new com.apple.android.music.common.M
            r1.<init>(r0)
            r2.v(r3, r1)
            return r3
    }

    @Override // p152h.b
    public void c(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r3 = r3.f5092b
            com.apple.android.music.commerce.fragments.StorePageFragment r3 = (com.apple.android.music.commerce.fragments.StorePageFragment) r3
            h.a r4 = (p152h.a) r4
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.fragment.app.t r0 = r3.requireActivity()     // Catch: java.lang.Exception -> L2a
            Ee.l r1 = new Ee.l     // Catch: java.lang.Exception -> L2a
            p283ne.C5538m.h(r0)     // Catch: java.lang.Exception -> L2a
            Xd.s r2 = new Xd.s     // Catch: java.lang.Exception -> L2a
            r2.<init>()     // Catch: java.lang.Exception -> L2a
            r1.<init>(r0, r2)     // Catch: java.lang.Exception -> L2a
            android.content.Intent r4 = r4.f58946b     // Catch: java.lang.Exception -> L2a
            java.lang.String r4 = r1.e(r4)     // Catch: java.lang.Exception -> L2a
            com.apple.android.music.commerce.WebViewModel r0 = r3.A1()     // Catch: java.lang.Exception -> L2a
            r0.setCarrierBundlePhoneNumber(r4)     // Catch: java.lang.Exception -> L2a
            return
        L2a:
            com.apple.android.music.commerce.WebViewModel r3 = r3.A1()
            r4 = 0
            r3.setCarrierBundlePhoneNumber(r4)
            return
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.a
    public void run() {
            r1 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            java.lang.Object r1 = r1.f5092b
            com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r1
            r1.g1()
            return
    }
}
