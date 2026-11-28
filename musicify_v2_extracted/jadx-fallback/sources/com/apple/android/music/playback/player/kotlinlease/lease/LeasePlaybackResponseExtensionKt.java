package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "toLeasePlaybackResponse", "(Ltb/f;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "", "TAG", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LeasePlaybackResponseExtensionKt {
    private static final java.lang.String TAG = "LeasePlaybackResponse";

    public static final com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse toLeasePlaybackResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            B extends com.apple.android.music.storeapi.modelprivate.Response r2 = r2.f76211b
            java.util.Map r2 = Pb.e.d(r2)
            r2.size()
            java.lang.String r2 = com.apple.android.music.playback.util.SerializationUtils.serializeStringObjectMap(r2)
            gk.c$a r0 = gk.AbstractC5005c.f58899d     // Catch: p044bk.i -> L27
            r0.getClass()     // Catch: p044bk.i -> L27
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse$Companion r1 = com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse.Companion     // Catch: p044bk.i -> L27
            bk.c r1 = r1.serializer()     // Catch: p044bk.i -> L27
            java.lang.Object r2 = r0.b(r1, r2)     // Catch: p044bk.i -> L27
            r0 = r2
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r0 = (com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse) r0     // Catch: p044bk.i -> L27
            com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse r2 = (com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse) r2     // Catch: p044bk.i -> L27
            return r2
        L27:
            r2 = 0
            return r2
    }
}
