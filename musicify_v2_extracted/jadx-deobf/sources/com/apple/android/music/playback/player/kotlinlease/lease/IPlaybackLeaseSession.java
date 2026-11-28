package com.apple.android.music.playback.player.kotlinlease.lease;

import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u00002\u00020\u0001:\u0001)J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u000eJ \u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u0018\u0010\u0016J \u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u001a\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010\u0004R\u001c\u0010(\u001a\u00020\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010 \"\u0004\b&\u0010'¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;", "", "", TtmlNode.START, "()V", "", "refreshesAutomatically", "()Z", "value", "setRefreshesAutomatically", "(Z)V", "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;", "listener", "addListener", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;)V", "removeListener", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;", "message", "LHj/a;", "timeout", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "getAsset-8Mi8wO0", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAsset", "beginLease-8Mi8wO0", "beginLease", "refreshLease-8Mi8wO0", "refreshLease", "endLease", "cancelAllAssetRequests", "", "getNextSequence", "()J", "", "getCurrentLeaseInformation", "()Ljava/lang/String;", "release", "getAutomaticRefreshTimeout-UwyO8pc", "setAutomaticRefreshTimeout-LRDsOJo", "(J)V", "automaticRefreshTimeout", "Listener", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IPlaybackLeaseSession {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;", "", "onLeaseEnded", "", "errorCode", "", "onError", PlayerConstants.KEY_ITEMID, "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface Listener {
        void onError(int errorCode, String itemId);

        void onLeaseEnded(int errorCode);
    }

    void addListener(Listener listener);

    /* JADX INFO: renamed from: beginLease-8Mi8wO0, reason: not valid java name */
    Object mo32324beginLease8Mi8wO0(PlaybackLeaseMessage playbackLeaseMessage, long j10, Continuation<? super LeasePlaybackResponse> continuation);

    void cancelAllAssetRequests();

    void endLease();

    /* JADX INFO: renamed from: getAsset-8Mi8wO0, reason: not valid java name */
    Object mo32325getAsset8Mi8wO0(PlaybackLeaseMessage playbackLeaseMessage, long j10, Continuation<? super LeasePlaybackResponse> continuation);

    /* JADX INFO: renamed from: getAutomaticRefreshTimeout-UwyO8pc, reason: not valid java name */
    long mo32326getAutomaticRefreshTimeoutUwyO8pc();

    String getCurrentLeaseInformation();

    long getNextSequence();

    /* JADX INFO: renamed from: refreshLease-8Mi8wO0, reason: not valid java name */
    Object mo32327refreshLease8Mi8wO0(PlaybackLeaseMessage playbackLeaseMessage, long j10, Continuation<? super LeasePlaybackResponse> continuation);

    boolean refreshesAutomatically();

    void release();

    void removeListener(Listener listener);

    /* JADX INFO: renamed from: setAutomaticRefreshTimeout-LRDsOJo, reason: not valid java name */
    void mo32328setAutomaticRefreshTimeoutLRDsOJo(long j10);

    void setRefreshesAutomatically(boolean value);

    void start();
}
