package com.google.android.exoplayer2.text.webvtt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Mp4WebvttDecoder extends com.google.android.exoplayer2.text.SimpleSubtitleDecoder {
    private static final int BOX_HEADER_SIZE = 8;
    private static final int TYPE_payl = 1885436268;
    private static final int TYPE_sttg = 1937011815;
    private static final int TYPE_vttc = 1987343459;
    private final com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder builder;
    private final com.google.android.exoplayer2.util.ParsableByteArray sampleData;

    public Mp4WebvttDecoder() {
            r1 = this;
            java.lang.String r0 = "Mp4WebvttDecoder"
            r1.<init>(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>()
            r1.sampleData = r0
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r0 = new com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder
            r0.<init>()
            r1.builder = r0
            return
    }

    private static com.google.android.exoplayer2.text.Cue parseVttCueBox(com.google.android.exoplayer2.util.ParsableByteArray r4, com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder r5, int r6) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r5.reset()
        L3:
            if (r6 <= 0) goto L43
            r0 = 8
            if (r6 < r0) goto L3b
            int r1 = r4.readInt()
            int r2 = r4.readInt()
            int r6 = r6 + (-8)
            int r1 = r1 - r0
            byte[] r0 = r4.data
            int r3 = r4.getPosition()
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.fromUtf8Bytes(r0, r3, r1)
            r4.skipBytes(r1)
            int r6 = r6 - r1
            r1 = 1937011815(0x73747467, float:1.9367696E31)
            if (r2 != r1) goto L2b
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser.parseCueSettingsList(r0, r5)
            goto L3
        L2b:
            r1 = 1885436268(0x7061796c, float:2.7912367E29)
            if (r2 != r1) goto L3
            java.lang.String r0 = r0.trim()
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r2 = 0
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser.parseCueText(r2, r0, r5, r1)
            goto L3
        L3b:
            com.google.android.exoplayer2.text.SubtitleDecoderException r4 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r5 = "Incomplete vtt cue box header found."
            r4.<init>(r5)
            throw r4
        L43:
            com.google.android.exoplayer2.text.webvtt.WebvttCue r4 = r5.build()
            return r4
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    public com.google.android.exoplayer2.text.Subtitle decode(byte[] r1, int r2, int r3, boolean r4) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r0 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r0.sampleData
            int r3 = r3 + r2
            r4.reset(r1, r3)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r0.sampleData
            r1.setPosition(r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L10:
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.sampleData
            int r2 = r2.bytesLeft()
            if (r2 <= 0) goto L51
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.sampleData
            int r2 = r2.bytesLeft()
            r3 = 8
            if (r2 < r3) goto L49
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.sampleData
            int r2 = r2.readInt()
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.sampleData
            int r3 = r3.readInt()
            r4 = 1987343459(0x76747463, float:1.2395323E33)
            if (r3 != r4) goto L41
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.sampleData
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r4 = r0.builder
            int r2 = r2 + (-8)
            com.google.android.exoplayer2.text.Cue r2 = parseVttCueBox(r3, r4, r2)
            r1.add(r2)
            goto L10
        L41:
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.sampleData
            int r2 = r2 + (-8)
            r3.skipBytes(r2)
            goto L10
        L49:
            com.google.android.exoplayer2.text.SubtitleDecoderException r0 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r1 = "Incomplete Mp4Webvtt Top Level box header found."
            r0.<init>(r1)
            throw r0
        L51:
            com.google.android.exoplayer2.text.webvtt.Mp4WebvttSubtitle r0 = new com.google.android.exoplayer2.text.webvtt.Mp4WebvttSubtitle
            r0.<init>(r1)
            return r0
    }
}
