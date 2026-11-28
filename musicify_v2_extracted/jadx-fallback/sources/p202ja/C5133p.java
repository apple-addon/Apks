package p202ja;

/* JADX INFO: renamed from: ja.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$previousCcLanguageFlow$1", f = "ClosedCaptionPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5133p extends p150gi.i implements p308oi.r<java.lang.String, java.lang.Integer, java.lang.Integer, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.model.MediaPlayerTrackInfo>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.String f60895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ int f60896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f60897c;

    @Override // p308oi.r
    public final java.lang.Object invoke(java.lang.String r2, java.lang.Integer r3, java.lang.Integer r4, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.model.MediaPlayerTrackInfo> r5) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r1 = r3.intValue()
            java.lang.Number r4 = (java.lang.Number) r4
            int r3 = r4.intValue()
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            ja.p r4 = new ja.p
            r0 = 4
            r4.<init>(r0, r5)
            r4.f60895a = r2
            r4.f60896b = r1
            r4.f60897c = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r1 = r4.invokeSuspend(r1)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            java.lang.String r4 = r3.f60895a
            int r0 = r3.f60896b
            int r3 = r3.f60897c
            int r1 = r4.length()
            if (r1 != 0) goto L12
            goto L1a
        L12:
            java.lang.String r1 = "disabled"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L1c
        L1a:
            r3 = 0
            return r3
        L1c:
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r1 = new com.apple.android.music.playback.model.MediaPlayerTrackInfo
            r2 = -1
            r1.<init>(r0, r2, r4, r3)
            return r1
    }
}
