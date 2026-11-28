package com.google.android.exoplayer2.text.tx3g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Tx3gDecoder extends com.google.android.exoplayer2.text.SimpleSubtitleDecoder {
    private static final char BOM_UTF16_BE = 65279;
    private static final char BOM_UTF16_LE = 65534;
    private static final int DEFAULT_COLOR = -1;
    private static final int DEFAULT_FONT_FACE = 0;
    private static final java.lang.String DEFAULT_FONT_FAMILY = "sans-serif";
    private static final float DEFAULT_VERTICAL_PLACEMENT = 0.85f;
    private static final int FONT_FACE_BOLD = 1;
    private static final int FONT_FACE_ITALIC = 2;
    private static final int FONT_FACE_UNDERLINE = 4;
    private static final int SIZE_ATOM_HEADER = 8;
    private static final int SIZE_BOM_UTF16 = 2;
    private static final int SIZE_SHORT = 2;
    private static final int SIZE_STYLE_RECORD = 12;
    private static final int SPAN_PRIORITY_HIGH = 0;
    private static final int SPAN_PRIORITY_LOW = 16711680;
    private static final java.lang.String TX3G_SERIF = "Serif";
    private static final int TYPE_STYL = 1937013100;
    private static final int TYPE_TBOX = 1952608120;
    private int calculatedVideoTrackHeight;
    private boolean customVerticalPlacement;
    private int defaultColorRgba;
    private int defaultFontFace;
    private java.lang.String defaultFontFamily;
    private float defaultVerticalPlacement;
    private final com.google.android.exoplayer2.util.ParsableByteArray parsableByteArray;

    public Tx3gDecoder(java.util.List<byte[]> r7) {
            r6 = this;
            java.lang.String r0 = "Tx3gDecoder"
            r6.<init>(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>()
            r6.parsableByteArray = r0
            java.lang.String r0 = "sans-serif"
            r1 = 1062836634(0x3f59999a, float:0.85)
            r2 = 0
            if (r7 == 0) goto La8
            int r3 = r7.size()
            r4 = 1
            if (r3 != r4) goto La8
            java.lang.Object r3 = r7.get(r2)
            byte[] r3 = (byte[]) r3
            int r3 = r3.length
            r5 = 48
            if (r3 == r5) goto L31
            java.lang.Object r3 = r7.get(r2)
            byte[] r3 = (byte[]) r3
            int r3 = r3.length
            r5 = 53
            if (r3 != r5) goto La8
        L31:
            java.lang.Object r7 = r7.get(r2)
            byte[] r7 = (byte[]) r7
            r3 = 24
            r5 = r7[r3]
            r6.defaultFontFace = r5
            r5 = 26
            r5 = r7[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r3 = r5 << 24
            r5 = 27
            r5 = r7[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 16
            r3 = r3 | r5
            r5 = 28
            r5 = r7[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            r3 = r3 | r5
            r5 = 29
            r5 = r7[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r3 = r3 | r5
            r6.defaultColorRgba = r3
            int r3 = r7.length
            r5 = 43
            int r3 = r3 - r5
            java.lang.String r3 = com.google.android.exoplayer2.util.Util.fromUtf8Bytes(r7, r5, r3)
            java.lang.String r5 = "Serif"
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L72
            java.lang.String r0 = "serif"
        L72:
            r6.defaultFontFamily = r0
            r0 = 25
            r0 = r7[r0]
            int r0 = r0 * 20
            r6.calculatedVideoTrackHeight = r0
            r3 = r7[r2]
            r3 = r3 & 32
            if (r3 == 0) goto L83
            r2 = r4
        L83:
            r6.customVerticalPlacement = r2
            if (r2 == 0) goto La5
            r2 = 10
            r2 = r7[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r3 = 11
            r7 = r7[r3]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r7 = r7 | r2
            float r7 = (float) r7
            float r0 = (float) r0
            float r7 = r7 / r0
            r6.defaultVerticalPlacement = r7
            r0 = 1041865114(0x3e19999a, float:0.15)
            float r7 = com.google.android.exoplayer2.util.Util.constrainValue(r7, r0, r1)
            r6.defaultVerticalPlacement = r7
            return
        La5:
            r6.defaultVerticalPlacement = r1
            return
        La8:
            r6.defaultFontFace = r2
            r7 = -1
            r6.defaultColorRgba = r7
            r6.defaultFontFamily = r0
            r6.customVerticalPlacement = r2
            r6.defaultVerticalPlacement = r1
            return
    }

    private void applyStyleRecord(com.google.android.exoplayer2.util.ParsableByteArray r10, android.text.SpannableStringBuilder r11) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r9 = this;
            int r0 = r10.bytesLeft()
            r1 = 12
            r2 = 1
            if (r0 < r1) goto Lb
            r0 = r2
            goto Lc
        Lb:
            r0 = 0
        Lc:
            assertTrue(r0)
            int r6 = r10.readUnsignedShort()
            int r7 = r10.readUnsignedShort()
            r0 = 2
            r10.skipBytes(r0)
            int r4 = r10.readUnsignedByte()
            r10.skipBytes(r2)
            int r10 = r10.readInt()
            int r5 = r9.defaultFontFace
            r8 = 0
            r3 = r11
            attachFontFace(r3, r4, r5, r6, r7, r8)
            int r5 = r9.defaultColorRgba
            r4 = r10
            attachColor(r3, r4, r5, r6, r7, r8)
            return
    }

    private static void assertTrue(boolean r1) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            if (r1 == 0) goto L3
            return
        L3:
            com.google.android.exoplayer2.text.SubtitleDecoderException r1 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r0 = "Unexpected subtitle format."
            r1.<init>(r0)
            throw r1
    }

    private static void attachColor(android.text.SpannableStringBuilder r0, int r1, int r2, int r3, int r4, int r5) {
            if (r1 == r2) goto L13
            r2 = r1 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 24
            int r1 = r1 >>> 8
            r1 = r1 | r2
            android.text.style.ForegroundColorSpan r2 = new android.text.style.ForegroundColorSpan
            r2.<init>(r1)
            r1 = r5 | 33
            r0.setSpan(r2, r3, r4, r1)
        L13:
            return
    }

    private static void attachFontFace(android.text.SpannableStringBuilder r5, int r6, int r7, int r8, int r9, int r10) {
            if (r6 == r7) goto L54
            r7 = r10 | 33
            r10 = r6 & 1
            r0 = 0
            r1 = 1
            if (r10 == 0) goto Lc
            r10 = r1
            goto Ld
        Lc:
            r10 = r0
        Ld:
            r2 = r6 & 2
            if (r2 == 0) goto L13
            r2 = r1
            goto L14
        L13:
            r2 = r0
        L14:
            if (r10 == 0) goto L2b
            if (r2 == 0) goto L22
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            r4 = 3
            r3.<init>(r4)
            r5.setSpan(r3, r8, r9, r7)
            goto L36
        L22:
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            r3.<init>(r1)
            r5.setSpan(r3, r8, r9, r7)
            goto L36
        L2b:
            if (r2 == 0) goto L36
            android.text.style.StyleSpan r3 = new android.text.style.StyleSpan
            r4 = 2
            r3.<init>(r4)
            r5.setSpan(r3, r8, r9, r7)
        L36:
            r6 = r6 & 4
            if (r6 == 0) goto L3b
            goto L3c
        L3b:
            r1 = r0
        L3c:
            if (r1 == 0) goto L46
            android.text.style.UnderlineSpan r6 = new android.text.style.UnderlineSpan
            r6.<init>()
            r5.setSpan(r6, r8, r9, r7)
        L46:
            if (r1 != 0) goto L54
            if (r10 != 0) goto L54
            if (r2 != 0) goto L54
            android.text.style.StyleSpan r6 = new android.text.style.StyleSpan
            r6.<init>(r0)
            r5.setSpan(r6, r8, r9, r7)
        L54:
            return
    }

    private static void attachFontFamily(android.text.SpannableStringBuilder r0, java.lang.String r1, java.lang.String r2, int r3, int r4, int r5) {
            if (r1 == r2) goto Lc
            android.text.style.TypefaceSpan r2 = new android.text.style.TypefaceSpan
            r2.<init>(r1)
            r1 = r5 | 33
            r0.setSpan(r2, r3, r4, r1)
        Lc:
            return
    }

    private static java.lang.String readSubtitleText(com.google.android.exoplayer2.util.ParsableByteArray r3) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            int r0 = r3.bytesLeft()
            r1 = 2
            if (r0 < r1) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            assertTrue(r0)
            int r0 = r3.readUnsignedShort()
            if (r0 != 0) goto L16
            java.lang.String r3 = ""
            return r3
        L16:
            int r2 = r3.bytesLeft()
            if (r2 < r1) goto L35
            char r1 = r3.peekChar()
            r2 = 65279(0xfeff, float:9.1475E-41)
            if (r1 == r2) goto L2a
            r2 = 65534(0xfffe, float:9.1833E-41)
            if (r1 != r2) goto L35
        L2a:
            java.lang.String r1 = "UTF-16"
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            java.lang.String r3 = r3.readString(r0, r1)
            return r3
        L35:
            java.lang.String r1 = "UTF-8"
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            java.lang.String r3 = r3.readString(r0, r1)
            return r3
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    public com.google.android.exoplayer2.text.Subtitle decode(byte[] r10, int r11, int r12, boolean r13) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r9 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r13 = r9.parsableByteArray
            int r12 = r12 + r11
            r13.reset(r10, r12)
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r9.parsableByteArray
            r10.setPosition(r11)
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r9.parsableByteArray     // Catch: java.lang.Exception -> Lce
            java.lang.String r10 = readSubtitleText(r10)     // Catch: java.lang.Exception -> Lce
            boolean r11 = r10.isEmpty()     // Catch: java.lang.Exception -> Lce
            if (r11 == 0) goto L1a
            com.google.android.exoplayer2.text.tx3g.Tx3gSubtitle r9 = com.google.android.exoplayer2.text.tx3g.Tx3gSubtitle.EMPTY     // Catch: java.lang.Exception -> Lce
            return r9
        L1a:
            android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
            r0.<init>(r10)
            int r1 = r9.defaultFontFace
            int r4 = r0.length()
            r5 = 16711680(0xff0000, float:2.3418052E-38)
            r2 = 0
            r3 = 0
            attachFontFace(r0, r1, r2, r3, r4, r5)
            int r1 = r9.defaultColorRgba
            int r4 = r0.length()
            r2 = -1
            attachColor(r0, r1, r2, r3, r4, r5)
            java.lang.String r1 = r9.defaultFontFamily
            int r4 = r0.length()
            java.lang.String r2 = "sans-serif"
            attachFontFamily(r0, r1, r2, r3, r4, r5)
            float r10 = r9.defaultVerticalPlacement
            r3 = r10
        L44:
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r9.parsableByteArray
            int r10 = r10.bytesLeft()
            r11 = 8
            if (r10 < r11) goto Lb7
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r9.parsableByteArray
            int r10 = r10.getPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r11 = r9.parsableByteArray
            int r11 = r11.readInt()
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r9.parsableByteArray
            int r12 = r12.readInt()
            r13 = 1937013100(0x7374796c, float:1.936925E31)
            r1 = 2
            r2 = 0
            r4 = 1
            if (r12 != r13) goto L85
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r9.parsableByteArray
            int r12 = r12.bytesLeft()
            if (r12 < r1) goto L71
            goto L72
        L71:
            r4 = r2
        L72:
            assertTrue(r4)
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r9.parsableByteArray
            int r12 = r12.readUnsignedShort()
        L7b:
            if (r2 >= r12) goto Lb0
            com.google.android.exoplayer2.util.ParsableByteArray r13 = r9.parsableByteArray
            r9.applyStyleRecord(r13, r0)
            int r2 = r2 + 1
            goto L7b
        L85:
            r13 = 1952608120(0x74626f78, float:7.176025E31)
            if (r12 != r13) goto Lb0
            boolean r12 = r9.customVerticalPlacement
            if (r12 == 0) goto Lb0
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r9.parsableByteArray
            int r12 = r12.bytesLeft()
            if (r12 < r1) goto L97
            r2 = r4
        L97:
            assertTrue(r2)
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r9.parsableByteArray
            int r12 = r12.readUnsignedShort()
            float r12 = (float) r12
            int r13 = r9.calculatedVideoTrackHeight
            float r13 = (float) r13
            float r12 = r12 / r13
            r13 = 1041865114(0x3e19999a, float:0.15)
            r1 = 1062836634(0x3f59999a, float:0.85)
            float r12 = com.google.android.exoplayer2.util.Util.constrainValue(r12, r13, r1)
            r3 = r12
        Lb0:
            com.google.android.exoplayer2.util.ParsableByteArray r12 = r9.parsableByteArray
            int r10 = r10 + r11
            r12.setPosition(r10)
            goto L44
        Lb7:
            com.google.android.exoplayer2.text.tx3g.Tx3gSubtitle r9 = new com.google.android.exoplayer2.text.tx3g.Tx3gSubtitle
            r1 = r0
            com.google.android.exoplayer2.text.Cue r0 = new com.google.android.exoplayer2.text.Cue
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.<init>(r0)
            return r9
        Lce:
            com.google.android.exoplayer2.text.tx3g.Tx3gSubtitle r9 = com.google.android.exoplayer2.text.tx3g.Tx3gSubtitle.EMPTY
            return r9
    }
}
