package com.apple.android.music.ttml;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.apple.android.music.playback.reporting.LyricsSongInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr f50629a;

    public i(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r1) {
            r0 = this;
            r0.<init>()
            r0.f50629a = r1
            return
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final long getAdamId() {
            r2 = this;
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r2 = r2.f50629a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r2 = r2.get()
            long r0 = r2.getAdamId()
            return r0
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final Dk.a getAvailableTiming() {
            r2 = this;
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r2 = r2.f50629a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r2 = r2.get()
            long r0 = r2.getTiming()
            Dk.a[] r2 = Dk.a.values()
            int r0 = (int) r0
            r2 = r2[r0]
            return r2
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final int getDuration() {
            r0 = this;
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r0.f50629a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            int r0 = r0.getDuration()
            return r0
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final java.lang.String getLanguage() {
            r0 = this;
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r0.f50629a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            java.lang.String r0 = r0.getLanguage()
            return r0
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final java.lang.String getLyricsId() {
            r0 = this;
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r0.f50629a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r0 = r0.get()
            java.lang.String r0 = r0.getLyricsId()
            return r0
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final long getQueueId() {
            r2 = this;
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r2 = r2.f50629a
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r2 = r2.get()
            long r0 = r2.getQueueId()
            return r0
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final boolean isTimingLineType() {
            r1 = this;
            Dk.a r1 = r1.getAvailableTiming()
            Dk.a r0 = Dk.a.Line
            if (r1 != r0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }
}
