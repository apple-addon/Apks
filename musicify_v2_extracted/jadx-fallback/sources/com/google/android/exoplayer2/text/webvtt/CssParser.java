package com.google.android.exoplayer2.text.webvtt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class CssParser {
    private static final java.lang.String PROPERTY_BGCOLOR = "background-color";
    private static final java.lang.String PROPERTY_FONT_FAMILY = "font-family";
    private static final java.lang.String PROPERTY_FONT_STYLE = "font-style";
    private static final java.lang.String PROPERTY_FONT_WEIGHT = "font-weight";
    private static final java.lang.String PROPERTY_TEXT_DECORATION = "text-decoration";
    private static final java.lang.String RULE_END = "}";
    private static final java.lang.String RULE_START = "{";
    private static final java.lang.String VALUE_BOLD = "bold";
    private static final java.lang.String VALUE_ITALIC = "italic";
    private static final java.lang.String VALUE_UNDERLINE = "underline";
    private static final java.util.regex.Pattern VOICE_NAME_PATTERN = null;
    private final java.lang.StringBuilder stringBuilder;
    private final com.google.android.exoplayer2.util.ParsableByteArray styleInput;

    static {
            java.lang.String r0 = "\\[voice=\"([^\"]*)\"\\]"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.webvtt.CssParser.VOICE_NAME_PATTERN = r0
            return
    }

    public CssParser() {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>()
            r1.styleInput = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1.stringBuilder = r0
            return
    }

    private void applySelectorToStyle(com.google.android.exoplayer2.text.webvtt.WebvttCssStyle r6, java.lang.String r7) {
            r5 = this;
            java.lang.String r5 = ""
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L9
            goto L5f
        L9:
            r5 = 91
            int r5 = r7.indexOf(r5)
            r0 = -1
            r1 = 0
            r2 = 1
            if (r5 == r0) goto L2f
            java.util.regex.Pattern r3 = com.google.android.exoplayer2.text.webvtt.CssParser.VOICE_NAME_PATTERN
            java.lang.String r4 = r7.substring(r5)
            java.util.regex.Matcher r3 = r3.matcher(r4)
            boolean r4 = r3.matches()
            if (r4 == 0) goto L2b
            java.lang.String r3 = r3.group(r2)
            r6.setTargetVoice(r3)
        L2b:
            java.lang.String r7 = r7.substring(r1, r5)
        L2f:
            java.lang.String r5 = "\\."
            java.lang.String[] r5 = com.google.android.exoplayer2.util.Util.split(r7, r5)
            r7 = r5[r1]
            r3 = 35
            int r3 = r7.indexOf(r3)
            if (r3 == r0) goto L4f
            java.lang.String r0 = r7.substring(r1, r3)
            r6.setTargetTagName(r0)
            int r3 = r3 + r2
            java.lang.String r7 = r7.substring(r3)
            r6.setTargetId(r7)
            goto L52
        L4f:
            r6.setTargetTagName(r7)
        L52:
            int r7 = r5.length
            if (r7 <= r2) goto L5f
            int r7 = r5.length
            java.lang.Object[] r5 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopyOfRange(r5, r2, r7)
            java.lang.String[] r5 = (java.lang.String[]) r5
            r6.setTargetClasses(r5)
        L5f:
            return
    }

    private static boolean maybeSkipComment(com.google.android.exoplayer2.util.ParsableByteArray r7) {
            int r0 = r7.getPosition()
            int r1 = r7.limit()
            byte[] r2 = r7.data
            int r3 = r0 + 2
            if (r3 > r1) goto L3c
            int r3 = r0 + 1
            r4 = r2[r0]
            r5 = 47
            if (r4 != r5) goto L3c
            int r0 = r0 + 2
            r3 = r2[r3]
            r4 = 42
            if (r3 != r4) goto L3c
        L1e:
            int r3 = r0 + 1
            if (r3 >= r1) goto L32
            r6 = r2[r0]
            char r6 = (char) r6
            if (r6 != r4) goto L30
            r6 = r2[r3]
            char r6 = (char) r6
            if (r6 != r5) goto L30
            int r0 = r0 + 2
            r1 = r0
            goto L1e
        L30:
            r0 = r3
            goto L1e
        L32:
            int r0 = r7.getPosition()
            int r1 = r1 - r0
            r7.skipBytes(r1)
            r7 = 1
            return r7
        L3c:
            r7 = 0
            return r7
    }

    private static boolean maybeSkipWhitespace(com.google.android.exoplayer2.util.ParsableByteArray r2) {
            int r0 = r2.getPosition()
            char r0 = peekCharAtPosition(r2, r0)
            r1 = 9
            if (r0 == r1) goto L1e
            r1 = 10
            if (r0 == r1) goto L1e
            r1 = 12
            if (r0 == r1) goto L1e
            r1 = 13
            if (r0 == r1) goto L1e
            r1 = 32
            if (r0 == r1) goto L1e
            r2 = 0
            return r2
        L1e:
            r0 = 1
            r2.skipBytes(r0)
            return r0
    }

    private static java.lang.String parseIdentifier(com.google.android.exoplayer2.util.ParsableByteArray r5, java.lang.StringBuilder r6) {
            r0 = 0
            r6.setLength(r0)
            int r1 = r5.getPosition()
            int r2 = r5.limit()
        Lc:
            if (r1 >= r2) goto L46
            if (r0 != 0) goto L46
            byte[] r3 = r5.data
            r3 = r3[r1]
            char r3 = (char) r3
            r4 = 65
            if (r3 < r4) goto L1d
            r4 = 90
            if (r3 <= r4) goto L40
        L1d:
            r4 = 97
            if (r3 < r4) goto L25
            r4 = 122(0x7a, float:1.71E-43)
            if (r3 <= r4) goto L40
        L25:
            r4 = 48
            if (r3 < r4) goto L2d
            r4 = 57
            if (r3 <= r4) goto L40
        L2d:
            r4 = 35
            if (r3 == r4) goto L40
            r4 = 45
            if (r3 == r4) goto L40
            r4 = 46
            if (r3 == r4) goto L40
            r4 = 95
            if (r3 != r4) goto L3e
            goto L40
        L3e:
            r0 = 1
            goto Lc
        L40:
            int r1 = r1 + 1
            r6.append(r3)
            goto Lc
        L46:
            int r0 = r5.getPosition()
            int r1 = r1 - r0
            r5.skipBytes(r1)
            java.lang.String r5 = r6.toString()
            return r5
    }

    public static java.lang.String parseNextToken(com.google.android.exoplayer2.util.ParsableByteArray r2, java.lang.StringBuilder r3) {
            skipWhitespaceAndComments(r2)
            int r0 = r2.bytesLeft()
            if (r0 != 0) goto Lb
            r2 = 0
            return r2
        Lb:
            java.lang.String r3 = parseIdentifier(r2, r3)
            java.lang.String r0 = ""
            boolean r1 = r0.equals(r3)
            if (r1 != 0) goto L18
            return r3
        L18:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            int r2 = r2.readUnsignedByte()
            char r2 = (char) r2
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            return r2
    }

    private static java.lang.String parsePropertyValue(com.google.android.exoplayer2.util.ParsableByteArray r5, java.lang.StringBuilder r6) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
        L6:
            if (r1 != 0) goto L2e
            int r2 = r5.getPosition()
            java.lang.String r3 = parseNextToken(r5, r6)
            if (r3 != 0) goto L14
            r5 = 0
            return r5
        L14:
            java.lang.String r4 = "}"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L29
            java.lang.String r4 = ";"
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L25
            goto L29
        L25:
            r0.append(r3)
            goto L6
        L29:
            r5.setPosition(r2)
            r1 = 1
            goto L6
        L2e:
            java.lang.String r5 = r0.toString()
            return r5
    }

    private static java.lang.String parseSelector(com.google.android.exoplayer2.util.ParsableByteArray r4, java.lang.StringBuilder r5) {
            skipWhitespaceAndComments(r4)
            int r0 = r4.bytesLeft()
            r1 = 0
            r2 = 5
            if (r0 >= r2) goto Lc
            return r1
        Lc:
            java.lang.String r0 = r4.readString(r2)
            java.lang.String r2 = "::cue"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L19
            return r1
        L19:
            int r0 = r4.getPosition()
            java.lang.String r2 = parseNextToken(r4, r5)
            if (r2 != 0) goto L24
            return r1
        L24:
            java.lang.String r3 = "{"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L32
            r4.setPosition(r0)
            java.lang.String r4 = ""
            return r4
        L32:
            java.lang.String r0 = "("
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3f
            java.lang.String r0 = readCueTarget(r4)
            goto L40
        L3f:
            r0 = r1
        L40:
            java.lang.String r4 = parseNextToken(r4, r5)
            java.lang.String r5 = ")"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L4d
            return r1
        L4d:
            return r0
    }

    private static void parseStyleDeclaration(com.google.android.exoplayer2.util.ParsableByteArray r4, com.google.android.exoplayer2.text.webvtt.WebvttCssStyle r5, java.lang.StringBuilder r6) {
            skipWhitespaceAndComments(r4)
            java.lang.String r0 = parseIdentifier(r4, r6)
            java.lang.String r1 = ""
            boolean r2 = r1.equals(r0)
            if (r2 == 0) goto L11
            goto Lb4
        L11:
            java.lang.String r2 = ":"
            java.lang.String r3 = parseNextToken(r4, r6)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1f
            goto Lb4
        L1f:
            skipWhitespaceAndComments(r4)
            java.lang.String r2 = parsePropertyValue(r4, r6)
            if (r2 == 0) goto Lb4
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L30
            goto Lb4
        L30:
            int r1 = r4.getPosition()
            java.lang.String r6 = parseNextToken(r4, r6)
            java.lang.String r3 = ";"
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L41
            goto L4c
        L41:
            java.lang.String r3 = "}"
            boolean r6 = r3.equals(r6)
            if (r6 == 0) goto Lb4
            r4.setPosition(r1)
        L4c:
            java.lang.String r4 = "color"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L5c
            int r4 = com.google.android.exoplayer2.util.ColorParser.parseCssColor(r2)
            r5.setFontColor(r4)
            return
        L5c:
            java.lang.String r4 = "background-color"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L6c
            int r4 = com.google.android.exoplayer2.util.ColorParser.parseCssColor(r2)
            r5.setBackgroundColor(r4)
            return
        L6c:
            java.lang.String r4 = "text-decoration"
            boolean r4 = r4.equals(r0)
            r6 = 1
            if (r4 == 0) goto L81
            java.lang.String r4 = "underline"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto Lb4
            r5.setUnderline(r6)
            return
        L81:
            java.lang.String r4 = "font-family"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L8d
            r5.setFontFamily(r2)
            return
        L8d:
            java.lang.String r4 = "font-weight"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto La1
            java.lang.String r4 = "bold"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto Lb4
            r5.setBold(r6)
            return
        La1:
            java.lang.String r4 = "font-style"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto Lb4
            java.lang.String r4 = "italic"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto Lb4
            r5.setItalic(r6)
        Lb4:
            return
    }

    private static char peekCharAtPosition(com.google.android.exoplayer2.util.ParsableByteArray r0, int r1) {
            byte[] r0 = r0.data
            r0 = r0[r1]
            char r0 = (char) r0
            return r0
    }

    private static java.lang.String readCueTarget(com.google.android.exoplayer2.util.ParsableByteArray r5) {
            int r0 = r5.getPosition()
            int r1 = r5.limit()
            r2 = 0
            r3 = r2
        La:
            if (r0 >= r1) goto L1f
            if (r3 != 0) goto L1f
            byte[] r3 = r5.data
            int r4 = r0 + 1
            r0 = r3[r0]
            char r0 = (char) r0
            r3 = 41
            if (r0 != r3) goto L1c
            r0 = 1
            r3 = r0
            goto L1d
        L1c:
            r3 = r2
        L1d:
            r0 = r4
            goto La
        L1f:
            int r0 = r0 + (-1)
            int r1 = r5.getPosition()
            int r0 = r0 - r1
            java.lang.String r5 = r5.readString(r0)
            java.lang.String r5 = r5.trim()
            return r5
    }

    public static void skipStyleBlock(com.google.android.exoplayer2.util.ParsableByteArray r1) {
        L0:
            java.lang.String r0 = r1.readLine()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L0
            return
    }

    public static void skipWhitespaceAndComments(com.google.android.exoplayer2.util.ParsableByteArray r3) {
            r0 = 1
        L1:
            r1 = r0
        L2:
            int r2 = r3.bytesLeft()
            if (r2 <= 0) goto L19
            if (r1 == 0) goto L19
            boolean r1 = maybeSkipWhitespace(r3)
            if (r1 != 0) goto L1
            boolean r1 = maybeSkipComment(r3)
            if (r1 == 0) goto L17
            goto L1
        L17:
            r1 = 0
            goto L2
        L19:
            return
    }

    public java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCssStyle> parseBlock(com.google.android.exoplayer2.util.ParsableByteArray r7) {
            r6 = this;
            java.lang.StringBuilder r0 = r6.stringBuilder
            r1 = 0
            r0.setLength(r1)
            int r0 = r7.getPosition()
            skipStyleBlock(r7)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r6.styleInput
            byte[] r3 = r7.data
            int r7 = r7.getPosition()
            r2.reset(r3, r7)
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.styleInput
            r7.setPosition(r0)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L22:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.styleInput
            java.lang.StringBuilder r2 = r6.stringBuilder
            java.lang.String r0 = parseSelector(r0, r2)
            if (r0 == 0) goto L80
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r6.styleInput
            java.lang.StringBuilder r3 = r6.stringBuilder
            java.lang.String r2 = parseNextToken(r2, r3)
            java.lang.String r3 = "{"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L3d
            goto L80
        L3d:
            com.google.android.exoplayer2.text.webvtt.WebvttCssStyle r2 = new com.google.android.exoplayer2.text.webvtt.WebvttCssStyle
            r2.<init>()
            r6.applySelectorToStyle(r2, r0)
            r0 = 0
            r3 = r1
        L47:
            java.lang.String r4 = "}"
            if (r3 != 0) goto L76
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.styleInput
            int r0 = r0.getPosition()
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r6.styleInput
            java.lang.StringBuilder r5 = r6.stringBuilder
            java.lang.String r3 = parseNextToken(r3, r5)
            if (r3 == 0) goto L64
            boolean r4 = r4.equals(r3)
            if (r4 == 0) goto L62
            goto L64
        L62:
            r4 = r1
            goto L65
        L64:
            r4 = 1
        L65:
            if (r4 != 0) goto L73
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r6.styleInput
            r5.setPosition(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.styleInput
            java.lang.StringBuilder r5 = r6.stringBuilder
            parseStyleDeclaration(r0, r2, r5)
        L73:
            r0 = r3
            r3 = r4
            goto L47
        L76:
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L22
            r7.add(r2)
            goto L22
        L80:
            return r7
    }
}
