package com.apple.android.music.ttml;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JÑ\u0001\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000b2\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000e2\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bj\u0002`\u00102\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bj\u0002`\u00122\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bj\u0002`\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/ttml/SongInfoTimeProcessor;", "Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;", "<init>", "()V", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;", "songInfo", "", "songPositionInMs", "Lkotlin/Function3;", "Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;", "", "Lcom/apple/android/music/ttml/OnLineCallback;", "lineCallback", "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;", "Lcom/apple/android/music/ttml/OnWordCallback;", "wordCallback", "Lcom/apple/android/music/ttml/OnBgWordCallback;", "bgWordCallback", "Lcom/apple/android/music/ttml/OnPrWordCallback;", "prWordCallback", "Lcom/apple/android/music/ttml/OnPrBgWordCallback;", "prBgWordCallback", "processEvents", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;JLoi/q;Loi/q;Loi/q;Loi/q;Loi/q;)J", "", "apply", "applyLyricsOffset", "(Z)V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongInfoTimeProcessor extends com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative {
    public SongInfoTimeProcessor() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void applyLyricsOffset(boolean r1) {
            r0 = this;
            r0.applyLyricsOffset_(r1)
            return
    }

    public final long processEvents(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r2, long r3, p308oi.q<? super java.lang.Long, ? super com.apple.android.music.ttml.javanative.model.LyricsLineVector, ? super java.lang.Long, kotlin.Unit> r5, p308oi.q<? super java.lang.Long, ? super com.apple.android.music.ttml.javanative.model.LyricsWordVector, ? super java.lang.Long, kotlin.Unit> r6, p308oi.q<? super java.lang.Long, ? super com.apple.android.music.ttml.javanative.model.LyricsWordVector, ? super java.lang.Long, kotlin.Unit> r7, p308oi.q<? super java.lang.Long, ? super com.apple.android.music.ttml.javanative.model.LyricsWordVector, ? super java.lang.Long, kotlin.Unit> r8, p308oi.q<? super java.lang.Long, ? super com.apple.android.music.ttml.javanative.model.LyricsWordVector, ? super java.lang.Long, kotlin.Unit> r9) {
            r1 = this;
            java.lang.String r0 = "songInfo"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "lineCallback"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "wordCallback"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "bgWordCallback"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "prWordCallback"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "prBgWordCallback"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = r5
            com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$lineEventCallback$1 r5 = new com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$lineEventCallback$1
            r5.<init>(r0)
            r0 = r6
            com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$wordEventCallback$1 r6 = new com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$wordEventCallback$1
            r6.<init>(r0)
            r0 = r7
            com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$bgWordEventCallback$1 r7 = new com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$bgWordEventCallback$1
            r7.<init>(r0)
            r0 = r8
            com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$prWordEventCallback$1 r8 = new com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$prWordEventCallback$1
            r8.<init>(r0)
            r0 = r9
            com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$prBgWordEventCallback$1 r9 = new com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$prBgWordEventCallback$1
            r9.<init>(r0)
            long r1 = r1.processEvents_(r2, r3, r5, r6, r7, r8, r9)
            r8.deallocate()
            r7.deallocate()
            r6.deallocate()
            r5.deallocate()
            r9.deallocate()
            return r1
    }
}
