package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final java.lang.String a(com.apple.android.music.ttml.javanative.model.LyricsLine.LyricsLineNative r3) {
            java.lang.String r0 = r3.getHtmlBackgroundVocalsLineText()
            if (r0 == 0) goto L2f
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto Ld
            goto L2f
        Ld:
            java.lang.String r0 = r3.getHtmlLineText()
            boolean r1 = r3.getKeepParenthesis()
            if (r1 == 0) goto L1c
            java.lang.String r3 = r3.getHtmlBackgroundVocalsLineText()
            goto L28
        L1c:
            java.lang.String r3 = r3.getHtmlBackgroundVocalsLineText()
            java.lang.String r1 = "("
            java.lang.String r2 = ")"
            java.lang.String r3 = F9.j.c(r1, r3, r2)
        L28:
            java.lang.String r1 = " "
            java.lang.String r3 = J3.C1334e.a(r0, r1, r3)
            return r3
        L2f:
            java.lang.String r3 = r3.getHtmlLineText()
            return r3
    }
}
