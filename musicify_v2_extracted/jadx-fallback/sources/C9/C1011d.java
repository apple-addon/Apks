package C9;

/* JADX INFO: renamed from: C9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1011d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1992a;

    public /* synthetic */ C1011d(int r1) {
            r0 = this;
            r0.f1992a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f1992a
            switch(r0) {
                case 0: goto L2c;
                case 1: goto L21;
                case 2: goto L1a;
                case 3: goto L13;
                default: goto L5;
            }
        L5:
            m7.d r1 = (p258m7.d) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.f65134k
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L13:
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.String r0 = com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap.u(r1)
            return r0
        L1a:
            java.lang.String r1 = (java.lang.String) r1
            kotlin.Unit r0 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl.a(r1)
            return r0
        L21:
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            boolean r0 = com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest.b(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2c:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.printStackTrace()
            r0 = 0
            return r0
    }
}
