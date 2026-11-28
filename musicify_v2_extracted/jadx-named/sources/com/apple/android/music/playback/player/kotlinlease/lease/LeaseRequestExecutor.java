package com.apple.android.music.playback.player.kotlinlease.lease;

import com.apple.android.music.playback.util.PlayerConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eH¦@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;", "", "execute", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", PlayerConstants.KEY_ITEMID, "", "action", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;", "playbackQueryParams", "", "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopSubscriptionLease", "", "getSubscriptionStatus", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface LeaseRequestExecutor {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object execute$default(LeaseRequestExecutor leaseRequestExecutor, Long l, LeaseAction leaseAction, String str, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i10 & 4) != 0) {
                str = null;
            }
            return leaseRequestExecutor.execute(l, leaseAction, str, continuation);
        }
    }

    Object execute(Long l, LeaseAction leaseAction, String str, Continuation<? super LeasePlaybackResponse> continuation);

    Object getSubscriptionStatus(Continuation<? super Integer> continuation);

    void stopSubscriptionLease();
}
