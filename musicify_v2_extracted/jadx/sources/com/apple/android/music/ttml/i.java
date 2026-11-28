package com.apple.android.music.ttml;

import com.apple.android.music.playback.reporting.LyricsSongInfo;
import com.apple.android.music.ttml.javanative.model.SongInfo;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements LyricsSongInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SongInfo.SongInfoPtr f50629a;

    public i(SongInfo.SongInfoPtr songInfoPtr) {
        this.f50629a = songInfoPtr;
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final long getAdamId() {
        return this.f50629a.get().getAdamId();
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final Dk.a getAvailableTiming() {
        return Dk.a.values()[(int) this.f50629a.get().getTiming()];
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final int getDuration() {
        return this.f50629a.get().getDuration();
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final String getLanguage() {
        return this.f50629a.get().getLanguage();
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final String getLyricsId() {
        return this.f50629a.get().getLyricsId();
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final long getQueueId() {
        return this.f50629a.get().getQueueId();
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final boolean isTimingLineType() {
        return getAvailableTiming() == Dk.a.Line;
    }
}
