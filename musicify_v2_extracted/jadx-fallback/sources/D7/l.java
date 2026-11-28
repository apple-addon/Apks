package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2708a;

    public /* synthetic */ l(int r1) {
            r0 = this;
            r0.f2708a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f2708a
            switch(r0) {
                case 0: goto L3d;
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            L0.w r1 = (L0.w) r1
            K1.n$a r2 = (K1.n.a) r2
            int r0 = r2.f9891a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L10:
            android.net.Uri r1 = (android.net.Uri) r1
            android.os.Bundle r2 = (android.os.Bundle) r2
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "url"
            java.lang.String r1 = "https://music.apple.com/us/curator/the-apple-music-1-list-live/1194191879"
            r2.putString(r0, r1)
            java.lang.String r0 = "adamId"
            java.lang.String r1 = "1194191879"
            r2.putString(r0, r1)
            java.lang.String r0 = "intent_key_content_type"
            r1 = 12
            r2.putInt(r0, r1)
            java.lang.String r0 = "intent_key_auto_play_station_id"
            java.lang.String r1 = com.apple.android.music.playback.queue.radio.LiveRadioConstants.APPLE_MUSIC_1_STATION_ID
            r2.putString(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L3d:
            D7.a r1 = (D7.a) r1
            java.util.List r2 = (java.util.List) r2
            java.lang.String r0 = "work"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "groupRowIds"
            kotlin.jvm.internal.l.g(r2, r0)
            D7.j$b r0 = new D7.j$b
            r0.<init>(r1, r2)
            return r0
    }
}
