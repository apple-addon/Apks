package com.apple.android.music.playback.player.mediasource;

import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class SourceTimelineCaller implements MediaSource.MediaSourceCaller {
    private final MediaSourceCallerListener mediaSourceCallerListener;

    /* JADX INFO: compiled from: MusicApp */
    public interface MediaSourceCallerListener {
        void onSourceInfoRefreshed(Timeline timeline);
    }

    public SourceTimelineCaller(MediaSourceCallerListener mediaSourceCallerListener) {
        this.mediaSourceCallerListener = mediaSourceCallerListener;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
    public void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
        this.mediaSourceCallerListener.onSourceInfoRefreshed(timeline);
    }
}
