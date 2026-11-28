package com.apple.android.music.common.actionsheet.lyrics;

import com.apple.android.music.ttml.javanative.model.LyricsLine;
import p118F9.C1364j;
import p149Gj.C1708A;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11700a {
    /* JADX INFO: renamed from: a */
    public static final String m15938a(LyricsLine.LyricsLineNative lyricsLineNative) {
        String htmlBackgroundVocalsLineText = lyricsLineNative.getHtmlBackgroundVocalsLineText();
        if (htmlBackgroundVocalsLineText == null || C1708A.m2860Q(htmlBackgroundVocalsLineText)) {
            return lyricsLineNative.getHtmlLineText();
        }
        return C2495e.m3980a(lyricsLineNative.getHtmlLineText(), " ", lyricsLineNative.getKeepParenthesis() ? lyricsLineNative.getHtmlBackgroundVocalsLineText() : C1364j.m2297c("(", lyricsLineNative.getHtmlBackgroundVocalsLineText(), ")"));
    }
}
