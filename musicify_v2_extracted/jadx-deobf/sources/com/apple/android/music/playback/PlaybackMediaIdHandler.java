package com.apple.android.music.playback;

import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/playback/PlaybackMediaIdHandler;", "", "supportsMediaId", "", "mediaId", "", "createProviderForMediaId", "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface PlaybackMediaIdHandler {
    Object createProviderForMediaId(String str, Continuation<? super PlaybackQueueItemProvider> continuation);

    boolean supportsMediaId(String mediaId);
}
