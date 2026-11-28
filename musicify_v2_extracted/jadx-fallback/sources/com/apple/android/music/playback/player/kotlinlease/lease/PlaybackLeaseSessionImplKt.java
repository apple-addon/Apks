package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isSuccessful", "", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)Z", "SV_MediaPlayback_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlaybackLeaseSessionImplKt {
    public static final boolean isSuccessful(com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r0 = r4.getError()
            if (r0 != 0) goto L1d
            double r0 = r4.getLeaseDurationInSeconds()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1d
            boolean r4 = r4.getDidEndLease()
            if (r4 != 0) goto L1d
            r4 = 1
            return r4
        L1d:
            r4 = 0
            return r4
    }
}
