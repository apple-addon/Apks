package com.apple.android.music.ttml;

import com.apple.android.music.playback.reporting.PlayActivityEventsReporter;
import com.apple.android.music.ttml.javanative.model.SongInfo;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SongInfo.SongInfoPtr f50627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f50628b = -1;

    public final void a(long j10, boolean z10) {
        SongInfo.SongInfoPtr songInfoPtr = this.f50627a;
        ((songInfoPtr == null || songInfoPtr.get() == null) ? "null" : Long.valueOf(this.f50627a.get().getAdamId())).toString();
        SongInfo.SongInfoPtr songInfoPtr2 = this.f50627a;
        if (songInfoPtr2 != null && this.f50628b != -1 && songInfoPtr2.get() != null) {
            PlayActivityEventsReporter.getInstance().addLyricsPlayEvent(new i(this.f50627a), this.f50628b, j10, 7, z10);
        }
        this.f50627a = null;
        this.f50628b = -1;
    }

    public final void b(SongInfo.SongInfoPtr songInfoPtr, long j10) {
        Object objValueOf = "null";
        ((songInfoPtr == null || songInfoPtr.get() == null) ? "null" : Long.valueOf(songInfoPtr.get().getAdamId())).toString();
        if (songInfoPtr != null && songInfoPtr.get() != null) {
            objValueOf = Long.valueOf(songInfoPtr.get().getQueueId());
        }
        objValueOf.toString();
        this.f50627a = songInfoPtr;
        this.f50628b = (int) j10;
        PlayActivityEventsReporter.getInstance().startLyricsPlayEvent();
    }
}
