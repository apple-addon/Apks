package com.apple.android.music.common.actionsheet.lyrics;

import Gj.A;
import J3.C1334e;
import com.apple.android.music.ttml.javanative.model.LyricsLine;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final String a(LyricsLine.LyricsLineNative lyricsLineNative) {
        String htmlBackgroundVocalsLineText = lyricsLineNative.getHtmlBackgroundVocalsLineText();
        if (htmlBackgroundVocalsLineText == null || A.Q(htmlBackgroundVocalsLineText)) {
            return lyricsLineNative.getHtmlLineText();
        }
        return C1334e.a(lyricsLineNative.getHtmlLineText(), " ", lyricsLineNative.getKeepParenthesis() ? lyricsLineNative.getHtmlBackgroundVocalsLineText() : F9.j.c("(", lyricsLineNative.getHtmlBackgroundVocalsLineText(), ")"));
    }
}
