package Sb;

/* JADX INFO: renamed from: Sb.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC2207h5 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20200b;

    public /* synthetic */ RunnableC2207h5(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20199a = r2
            r0.f20200b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            java.lang.Object r0 = r5.f20200b
            int r5 = r5.f20199a
            switch(r5) {
                case 0: goto La4;
                case 1: goto L89;
                case 2: goto L81;
                case 3: goto Ld;
                default: goto L7;
            }
        L7:
            com.google.android.exoplayer2.source.ads.AdsLoader r0 = (com.google.android.exoplayer2.source.ads.AdsLoader) r0
            r0.stop()
            return
        Ld:
            com.apple.android.music.utils.y r0 = (com.apple.android.music.utils.C4184y) r0
            java.lang.String r5 = r0.f51478q
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Exception -> L7b
            r5.<init>()     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = "responseCode"
            int r2 = r0.f51477p     // Catch: java.lang.Exception -> L7b
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> L7b
            r5.put(r1, r2)     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = "responseMessage"
            java.lang.String r2 = r0.f51478q     // Catch: java.lang.Exception -> L7b
            r5.put(r1, r2)     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = "sessionId"
            java.lang.String r2 = r0.f51470h     // Catch: java.lang.Exception -> L7b
            r5.put(r1, r2)     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = "guid"
            P8.a r2 = p242la.C5335f0.z()     // Catch: java.lang.Exception -> L7b
            com.apple.android.music.foothill.impl.d r2 = r2.a()     // Catch: java.lang.Exception -> L7b
            java.lang.String r2 = r2.a()     // Catch: java.lang.Exception -> L7b
            r5.put(r1, r2)     // Catch: java.lang.Exception -> L7b
            boolean r1 = r0.f51469g     // Catch: java.lang.Exception -> L7b
            if (r1 == 0) goto L4b
            java.lang.String r1 = "deepLink"
            java.lang.String r2 = "true"
            r5.put(r1, r2)     // Catch: java.lang.Exception -> L7b
        L4b:
            r5.toString()     // Catch: java.lang.Exception -> L7b
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L7b
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r5, r1)     // Catch: java.lang.Exception -> L7b
            H7.c r1 = new H7.c     // Catch: java.lang.Exception -> L7b
            r1.<init>(r5)     // Catch: java.lang.Exception -> L7b
            Mh.a r5 = new Mh.a     // Catch: java.lang.Exception -> L7b
            r5.<init>(r1)     // Catch: java.lang.Exception -> L7b
            com.apple.android.music.utils.y$h r1 = new com.apple.android.music.utils.y$h     // Catch: java.lang.Exception -> L7b
            r1.<init>(r0)     // Catch: java.lang.Exception -> L7b
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0     // Catch: java.lang.Exception -> L7b
            r2.<init>()     // Catch: java.lang.Exception -> L7b
            I6.t r3 = new I6.t     // Catch: java.lang.Exception -> L7b
            r4 = 5
            r3.<init>(r0, r4)     // Catch: java.lang.Exception -> L7b
            r2.f40435a = r3     // Catch: java.lang.Exception -> L7b
            com.apple.android.music.common.D0$a r2 = r2.a()     // Catch: java.lang.Exception -> L7b
            r5.j(r1, r2)     // Catch: java.lang.Exception -> L7b
            goto L80
        L7b:
            com.apple.android.music.utils.y$c r5 = com.apple.android.music.utils.C4184y.c.STATUS_UNKNOWN
            r0.d(r5)
        L80:
            return
        L81:
            java.lang.String r5 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r0
            r0.O1()
            return
        L89:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r0
            boolean r5 = r0.isVisible()
            if (r5 == 0) goto La3
            android.view.View r5 = r0.getView()
            if (r5 == 0) goto La3
            boolean r5 = r5.isAttachedToWindow()
            r1 = 1
            if (r5 != r1) goto La3
            r0.invalidateOptionsMenu()
        La3:
            return
        La4:
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            return
    }
}
