package com.apple.android.music.playback.player.mediasource;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class SourceTimelineCaller implements com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller {
    private final com.apple.android.music.playback.player.mediasource.SourceTimelineCaller.MediaSourceCallerListener mediaSourceCallerListener;

    /* JADX INFO: compiled from: MusicApp */
    public interface MediaSourceCallerListener {
        void onSourceInfoRefreshed(com.google.android.exoplayer2.Timeline r1);
    }

    public SourceTimelineCaller(com.apple.android.music.playback.player.mediasource.SourceTimelineCaller.MediaSourceCallerListener r1) {
            r0 = this;
            r0.<init>()
            r0.mediaSourceCallerListener = r1
            return
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
    public void onSourceInfoRefreshed(com.google.android.exoplayer2.source.MediaSource r1, com.google.android.exoplayer2.Timeline r2) {
            r0 = this;
            com.apple.android.music.playback.player.mediasource.SourceTimelineCaller$MediaSourceCallerListener r0 = r0.mediaSourceCallerListener
            r0.onSourceInfoRefreshed(r2)
            return
    }
}
