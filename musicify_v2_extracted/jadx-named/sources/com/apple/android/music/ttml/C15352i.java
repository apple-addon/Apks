package com.apple.android.music.ttml;

import com.apple.android.music.playback.reporting.LyricsSongInfo;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import p086Dk.EnumC0910a;

/* JADX INFO: renamed from: com.apple.android.music.ttml.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15352i implements LyricsSongInfo {

    /* JADX INFO: renamed from: a */
    public final SongInfo.SongInfoPtr f52001a;

    public C15352i(SongInfo.SongInfoPtr songInfoPtr) {
        this.f52001a = songInfoPtr;
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final long getAdamId() {
        return this.f52001a.get().getAdamId();
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final EnumC0910a getAvailableTiming() {
        return EnumC0910a.values()[(int) this.f52001a.get().getTiming()];
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final int getDuration() {
        return this.f52001a.get().getDuration();
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final String getLanguage() {
        return this.f52001a.get().getLanguage();
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final String getLyricsId() {
        return this.f52001a.get().getLyricsId();
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final long getQueueId() {
        return this.f52001a.get().getQueueId();
    }

    @Override // com.apple.android.music.playback.reporting.LyricsSongInfo
    public final boolean isTimingLineType() {
        return getAvailableTiming() == EnumC0910a.Line;
    }
}
