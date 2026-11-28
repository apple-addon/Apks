package com.apple.android.music.ttml;

import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.LyricsSection;
import com.apple.android.music.ttml.javanative.model.LyricsSectionVector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LyricsSectionVector f50630a;

    public j(LyricsSectionVector lyricsSectionVector) {
        this.f50630a = lyricsSectionVector;
    }

    public final LyricsLine.LyricsLinePtr a(int i10) {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            long j10 = i11;
            LyricsSectionVector lyricsSectionVector = this.f50630a;
            if (j10 >= lyricsSectionVector.size()) {
                return null;
            }
            LyricsSection.LyricsSectionPtr lyricsSectionPtr = lyricsSectionVector.get(j10);
            long j11 = i10;
            long size = ((long) i12) + lyricsSectionPtr.get().getLines().size();
            if (j11 < size) {
                return lyricsSectionPtr.get().getLines().get(i10 - i12);
            }
            i12 = (int) size;
            i11++;
        }
    }

    public final int b() {
        int i10 = 0;
        int size = 0;
        while (true) {
            long j10 = i10;
            LyricsSectionVector lyricsSectionVector = this.f50630a;
            if (j10 >= lyricsSectionVector.size()) {
                return size;
            }
            size = (int) (lyricsSectionVector.get(j10).get().getLines().size() + ((long) size));
            i10++;
        }
    }
}
