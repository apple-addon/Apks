package com.apple.android.music.playback.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest", f = "PlayerDrmManager.kt", l = {487}, m = "run")
public final class PlayerDrmManager$CertificateDataRequest$run$1 extends p150gi.c {
    java.lang.Object L$0;
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ com.apple.android.music.playback.drm.PlayerDrmManager.CertificateDataRequest this$0;

    public PlayerDrmManager$CertificateDataRequest$run$1(com.apple.android.music.playback.drm.PlayerDrmManager.CertificateDataRequest r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest$run$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            com.apple.android.music.playback.drm.PlayerDrmManager$CertificateDataRequest r2 = r1.this$0
            java.lang.Object r1 = r2.run(r1)
            return r1
    }
}
