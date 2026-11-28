package com.apple.android.music.ttml;

import com.apple.android.music.playback.reporting.PlayActivityEventsReporter;
import com.apple.android.music.ttml.javanative.model.SongInfo;

/* JADX INFO: renamed from: com.apple.android.music.ttml.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15350g {

    /* JADX INFO: renamed from: a */
    public SongInfo.SongInfoPtr f51999a;

    /* JADX INFO: renamed from: b */
    public int f52000b = -1;

    /* JADX INFO: renamed from: a */
    public final void m19232a(long j10, boolean z10) {
        SongInfo.SongInfoPtr songInfoPtr = this.f51999a;
        ((songInfoPtr == null || songInfoPtr.get() == null) ? "null" : Long.valueOf(this.f51999a.get().getAdamId())).toString();
        SongInfo.SongInfoPtr songInfoPtr2 = this.f51999a;
        if (songInfoPtr2 != null && this.f52000b != -1 && songInfoPtr2.get() != null) {
            PlayActivityEventsReporter.getInstance().addLyricsPlayEvent(new C15352i(this.f51999a), this.f52000b, j10, 7, z10);
        }
        this.f51999a = null;
        this.f52000b = -1;
    }

    /* JADX INFO: renamed from: b */
    public final void m19233b(SongInfo.SongInfoPtr songInfoPtr, long j10) {
        Object objValueOf = "null";
        ((songInfoPtr == null || songInfoPtr.get() == null) ? "null" : Long.valueOf(songInfoPtr.get().getAdamId())).toString();
        if (songInfoPtr != null && songInfoPtr.get() != null) {
            objValueOf = Long.valueOf(songInfoPtr.get().getQueueId());
        }
        objValueOf.toString();
        this.f51999a = songInfoPtr;
        this.f52000b = (int) j10;
        PlayActivityEventsReporter.getInstance().startLyricsPlayEvent();
    }
}
