package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eH¦@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "", "execute", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "itemId", "", "action", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;", "playbackQueryParams", "", "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopSubscriptionLease", "", "getSubscriptionStatus", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LeaseRequestExecutor {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ java.lang.Object execute$default(com.apple.android.music.playback.player.kotlinlease.lease.LeaseRequestExecutor r0, java.lang.Long r1, com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r2, java.lang.String r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto Lc
                r5 = r5 & 4
                if (r5 == 0) goto L7
                r3 = 0
            L7:
                java.lang.Object r0 = r0.execute(r1, r2, r3, r4)
                return r0
            Lc:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: execute"
                r0.<init>(r1)
                throw r0
        }
    }

    java.lang.Object execute(java.lang.Long r1, com.apple.android.music.playback.player.kotlinlease.lease.LeaseAction r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse> r4);

    java.lang.Object getSubscriptionStatus(kotlin.coroutines.Continuation<? super java.lang.Integer> r1);

    void stopSubscriptionLease();
}
