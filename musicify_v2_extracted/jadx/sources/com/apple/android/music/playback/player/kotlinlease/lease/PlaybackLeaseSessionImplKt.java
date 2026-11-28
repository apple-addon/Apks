package com.apple.android.music.playback.player.kotlinlease.lease;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, d2 = {"isSuccessful", "", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)Z", "SV_MediaPlayback_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlaybackLeaseSessionImplKt {
    public static final boolean isSuccessful(LeasePlaybackResponse leasePlaybackResponse) {
        l.g(leasePlaybackResponse, "<this>");
        return leasePlaybackResponse.getError() == null && leasePlaybackResponse.getLeaseDurationInSeconds() > 0.0d && !leasePlaybackResponse.getDidEndLease();
    }
}
