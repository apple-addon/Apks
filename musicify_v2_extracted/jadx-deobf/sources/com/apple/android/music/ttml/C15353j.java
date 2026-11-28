package com.apple.android.music.ttml;

import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.LyricsSection;
import com.apple.android.music.ttml.javanative.model.LyricsSectionVector;

/* JADX INFO: renamed from: com.apple.android.music.ttml.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15353j {

    /* JADX INFO: renamed from: a */
    public final LyricsSectionVector f52002a;

    public C15353j(LyricsSectionVector lyricsSectionVector) {
        this.f52002a = lyricsSectionVector;
    }

    /* JADX INFO: renamed from: a */
    public final LyricsLine.LyricsLinePtr m19235a(int i10) {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            long j10 = i11;
            LyricsSectionVector lyricsSectionVector = this.f52002a;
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

    /* JADX INFO: renamed from: b */
    public final int m19236b() {
        int i10 = 0;
        int size = 0;
        while (true) {
            long j10 = i10;
            LyricsSectionVector lyricsSectionVector = this.f52002a;
            if (j10 >= lyricsSectionVector.size()) {
                return size;
            }
            size = (int) (lyricsSectionVector.get(j10).get().getLines().size() + ((long) size));
            i10++;
        }
    }
}
