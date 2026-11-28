package com.google.android.exoplayer2.text.webvtt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class WebvttDecoder extends com.google.android.exoplayer2.text.SimpleSubtitleDecoder {
    private static final java.lang.String COMMENT_START = "NOTE";
    private static final int EVENT_COMMENT = 1;
    private static final int EVENT_CUE = 3;
    private static final int EVENT_END_OF_FILE = 0;
    private static final int EVENT_NONE = -1;
    private static final int EVENT_STYLE_BLOCK = 2;
    private static final java.lang.String STYLE_START = "STYLE";
    private final com.google.android.exoplayer2.text.webvtt.CssParser cssParser;
    private final com.google.android.exoplayer2.text.webvtt.WebvttCueParser cueParser;
    private final java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCssStyle> definedStyles;
    private final com.google.android.exoplayer2.util.ParsableByteArray parsableWebvttData;
    private final com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder webvttCueBuilder;

    public WebvttDecoder() {
            r1 = this;
            java.lang.String r0 = "WebvttDecoder"
            r1.<init>(r0)
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser r0 = new com.google.android.exoplayer2.text.webvtt.WebvttCueParser
            r0.<init>()
            r1.cueParser = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>()
            r1.parsableWebvttData = r0
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r0 = new com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder
            r0.<init>()
            r1.webvttCueBuilder = r0
            com.google.android.exoplayer2.text.webvtt.CssParser r0 = new com.google.android.exoplayer2.text.webvtt.CssParser
            r0.<init>()
            r1.cssParser = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.definedStyles = r0
            return
    }

    private static int getNextEvent(com.google.android.exoplayer2.util.ParsableByteArray r5) {
            r0 = -1
            r1 = 0
            r2 = r0
            r3 = r1
        L4:
            if (r2 != r0) goto L28
            int r3 = r5.getPosition()
            java.lang.String r2 = r5.readLine()
            if (r2 != 0) goto L12
            r2 = r1
            goto L4
        L12:
            java.lang.String r4 = "STYLE"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L1c
            r2 = 2
            goto L4
        L1c:
            java.lang.String r4 = "NOTE"
            boolean r2 = r2.startsWith(r4)
            if (r2 == 0) goto L26
            r2 = 1
            goto L4
        L26:
            r2 = 3
            goto L4
        L28:
            r5.setPosition(r3)
            return r2
    }

    private static void skipComment(com.google.android.exoplayer2.util.ParsableByteArray r1) {
        L0:
            java.lang.String r0 = r1.readLine()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb
            goto L0
        Lb:
            return
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    public com.google.android.exoplayer2.text.Subtitle decode(byte[] r2, int r3, int r4, boolean r5) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r1 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r1.parsableWebvttData
            r5.reset(r2, r4)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r1.parsableWebvttData
            r2.setPosition(r3)
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r2 = r1.webvttCueBuilder
            r2.reset()
            java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCssStyle> r2 = r1.definedStyles
            r2.clear()
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r1.parsableWebvttData     // Catch: com.google.android.exoplayer2.ParserException -> L86
            com.google.android.exoplayer2.text.webvtt.WebvttParserUtil.validateWebvttHeaderLine(r2)     // Catch: com.google.android.exoplayer2.ParserException -> L86
        L19:
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r1.parsableWebvttData
            java.lang.String r2 = r2.readLine()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L26
            goto L19
        L26:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L2b:
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r1.parsableWebvttData
            int r3 = getNextEvent(r3)
            if (r3 == 0) goto L80
            r4 = 1
            if (r3 != r4) goto L3c
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r1.parsableWebvttData
            skipComment(r3)
            goto L2b
        L3c:
            r4 = 2
            if (r3 != r4) goto L60
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L58
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r1.parsableWebvttData
            r3.readLine()
            java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCssStyle> r3 = r1.definedStyles
            com.google.android.exoplayer2.text.webvtt.CssParser r4 = r1.cssParser
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r1.parsableWebvttData
            java.util.List r4 = r4.parseBlock(r5)
            r3.addAll(r4)
            goto L2b
        L58:
            com.google.android.exoplayer2.text.SubtitleDecoderException r1 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r2 = "A style block was found after the first cue."
            r1.<init>(r2)
            throw r1
        L60:
            r4 = 3
            if (r3 != r4) goto L2b
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser r3 = r1.cueParser
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r1.parsableWebvttData
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r5 = r1.webvttCueBuilder
            java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCssStyle> r0 = r1.definedStyles
            boolean r3 = r3.parseCue(r4, r5, r0)
            if (r3 == 0) goto L2b
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r3 = r1.webvttCueBuilder
            com.google.android.exoplayer2.text.webvtt.WebvttCue r3 = r3.build()
            r2.add(r3)
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r3 = r1.webvttCueBuilder
            r3.reset()
            goto L2b
        L80:
            com.google.android.exoplayer2.text.webvtt.WebvttSubtitle r1 = new com.google.android.exoplayer2.text.webvtt.WebvttSubtitle
            r1.<init>(r2)
            return r1
        L86:
            r1 = move-exception
            com.google.android.exoplayer2.text.SubtitleDecoderException r2 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            r2.<init>(r1)
            throw r2
    }
}
