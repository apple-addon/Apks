package com.apple.android.music.ttml;

import com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp;
import com.apple.android.music.ttml.javanative.model.LyricsLineVector;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JÑ\u0001\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000b2\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bj\u0002`\u000e2\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bj\u0002`\u00102\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bj\u0002`\u00122\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\bj\u0002`\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/ttml/SongInfoTimeProcessor;", "Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;", "<init>", "()V", "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;", "songInfo", "", "songPositionInMs", "Lkotlin/Function3;", "Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;", "", "Lcom/apple/android/music/ttml/OnLineCallback;", "lineCallback", "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;", "Lcom/apple/android/music/ttml/OnWordCallback;", "wordCallback", "Lcom/apple/android/music/ttml/OnBgWordCallback;", "bgWordCallback", "Lcom/apple/android/music/ttml/OnPrWordCallback;", "prWordCallback", "Lcom/apple/android/music/ttml/OnPrBgWordCallback;", "prBgWordCallback", "processEvents", "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;JLoi/q;Loi/q;Loi/q;Loi/q;Loi/q;)J", "", "apply", "applyLyricsOffset", "(Z)V", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SongInfoTimeProcessor extends SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative {
    public final void applyLyricsOffset(boolean apply) {
        applyLyricsOffset_(apply);
    }

    public final long processEvents(SongInfo.SongInfoPtr songInfo, long songPositionInMs, final InterfaceC21238q<? super Long, ? super LyricsLineVector, ? super Long, Unit> lineCallback, final InterfaceC21238q<? super Long, ? super LyricsWordVector, ? super Long, Unit> wordCallback, final InterfaceC21238q<? super Long, ? super LyricsWordVector, ? super Long, Unit> bgWordCallback, final InterfaceC21238q<? super Long, ? super LyricsWordVector, ? super Long, Unit> prWordCallback, final InterfaceC21238q<? super Long, ? super LyricsWordVector, ? super Long, Unit> prBgWordCallback) {
        C19981l.m26525g(songInfo, "songInfo");
        C19981l.m26525g(lineCallback, "lineCallback");
        C19981l.m26525g(wordCallback, "wordCallback");
        C19981l.m26525g(bgWordCallback, "bgWordCallback");
        C19981l.m26525g(prWordCallback, "prWordCallback");
        C19981l.m26525g(prBgWordCallback, "prBgWordCallback");
        SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnLineEventCallback onLineEventCallback = new SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnLineEventCallback() { // from class: com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$lineEventCallback$1
            @Override // com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnLineEventCallback
            public void call(long forPosition, LyricsLineVector lyricLines, long deadline) {
                C19981l.m26525g(lyricLines, "lyricLines");
                lineCallback.invoke(Long.valueOf(forPosition), lyricLines, Long.valueOf(deadline));
            }
        };
        SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnWordEventCallback onWordEventCallback = new SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnWordEventCallback() { // from class: com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$wordEventCallback$1
            @Override // com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnWordEventCallback
            public void call(long forPosition, LyricsWordVector words, long deadline) {
                C19981l.m26525g(words, "words");
                wordCallback.invoke(Long.valueOf(forPosition), words, Long.valueOf(deadline));
            }
        };
        SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnBgWordEventCallback onBgWordEventCallback = new SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnBgWordEventCallback() { // from class: com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$bgWordEventCallback$1
            @Override // com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnBgWordEventCallback
            public void call(long forPosition, LyricsWordVector bgWords, long deadline) {
                C19981l.m26525g(bgWords, "bgWords");
                bgWordCallback.invoke(Long.valueOf(forPosition), bgWords, Long.valueOf(deadline));
            }
        };
        SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnPrWordEventCallback onPrWordEventCallback = new SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnPrWordEventCallback() { // from class: com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$prWordEventCallback$1
            @Override // com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnPrWordEventCallback
            public void call(long forPosition, LyricsWordVector prWords, long deadline) {
                C19981l.m26525g(prWords, "prWords");
                prWordCallback.invoke(Long.valueOf(forPosition), prWords, Long.valueOf(deadline));
            }
        };
        SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnPrBgWordEventCallback onPrBgWordEventCallback = new SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnPrBgWordEventCallback() { // from class: com.apple.android.music.ttml.SongInfoTimeProcessor$processEvents$prBgWordEventCallback$1
            @Override // com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnPrBgWordEventCallback
            public void call(long forPosition, LyricsWordVector prBgWords, long deadline) {
                C19981l.m26525g(prBgWords, "prBgWords");
                prBgWordCallback.invoke(Long.valueOf(forPosition), prBgWords, Long.valueOf(deadline));
            }
        };
        long jProcessEvents_ = processEvents_(songInfo, songPositionInMs, onLineEventCallback, onWordEventCallback, onBgWordEventCallback, onPrWordEventCallback, onPrBgWordEventCallback);
        onPrWordEventCallback.deallocate();
        onBgWordEventCallback.deallocate();
        onWordEventCallback.deallocate();
        onLineEventCallback.deallocate();
        onPrBgWordEventCallback.deallocate();
        return jProcessEvents_;
    }
}
