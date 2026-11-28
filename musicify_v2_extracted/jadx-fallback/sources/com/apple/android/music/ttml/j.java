package com.apple.android.music.ttml;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.ttml.javanative.model.LyricsSectionVector f50630a;

    public j(com.apple.android.music.ttml.javanative.model.LyricsSectionVector r1) {
            r0 = this;
            r0.<init>()
            r0.f50630a = r1
            return
    }

    public final com.apple.android.music.ttml.javanative.model.LyricsLine.LyricsLinePtr a(int r10) {
            r9 = this;
            r0 = 0
            r1 = r0
        L2:
            long r2 = (long) r0
            com.apple.android.music.ttml.javanative.model.LyricsSectionVector r4 = r9.f50630a
            long r5 = r4.size()
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L37
            com.apple.android.music.ttml.javanative.model.LyricsSection$LyricsSectionPtr r2 = r4.get(r2)
            com.apple.android.music.ttml.javanative.model.LyricsSection$LyricsSectionNative r3 = r2.get()
            com.apple.android.music.ttml.javanative.model.LyricsLineVector r3 = r3.getLines()
            long r3 = r3.size()
            long r5 = (long) r10
            long r7 = (long) r1
            long r7 = r7 + r3
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 < 0) goto L28
            int r1 = (int) r7
            int r0 = r0 + 1
            goto L2
        L28:
            com.apple.android.music.ttml.javanative.model.LyricsSection$LyricsSectionNative r9 = r2.get()
            com.apple.android.music.ttml.javanative.model.LyricsLineVector r9 = r9.getLines()
            int r10 = r10 - r1
            long r0 = (long) r10
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r9 = r9.get(r0)
            return r9
        L37:
            r9 = 0
            return r9
    }

    public final int b() {
            r7 = this;
            r0 = 0
            r1 = r0
        L2:
            long r2 = (long) r0
            com.apple.android.music.ttml.javanative.model.LyricsSectionVector r4 = r7.f50630a
            long r5 = r4.size()
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 >= 0) goto L23
            com.apple.android.music.ttml.javanative.model.LyricsSection$LyricsSectionPtr r2 = r4.get(r2)
            long r3 = (long) r1
            com.apple.android.music.ttml.javanative.model.LyricsSection$LyricsSectionNative r1 = r2.get()
            com.apple.android.music.ttml.javanative.model.LyricsLineVector r1 = r1.getLines()
            long r1 = r1.size()
            long r1 = r1 + r3
            int r1 = (int) r1
            int r0 = r0 + 1
            goto L2
        L23:
            return r1
    }
}
