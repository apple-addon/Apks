package com.google.android.exoplayer2.text.webvtt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class WebvttCueParser {
    private static final char CHAR_AMPERSAND = '&';
    private static final char CHAR_GREATER_THAN = '>';
    private static final char CHAR_LESS_THAN = '<';
    private static final char CHAR_SEMI_COLON = ';';
    private static final char CHAR_SLASH = '/';
    private static final char CHAR_SPACE = ' ';
    public static final java.util.regex.Pattern CUE_HEADER_PATTERN = null;
    private static final java.util.regex.Pattern CUE_SETTING_PATTERN = null;
    private static final java.lang.String ENTITY_AMPERSAND = "amp";
    private static final java.lang.String ENTITY_GREATER_THAN = "gt";
    private static final java.lang.String ENTITY_LESS_THAN = "lt";
    private static final java.lang.String ENTITY_NON_BREAK_SPACE = "nbsp";
    private static final int STYLE_BOLD = 1;
    private static final int STYLE_ITALIC = 2;
    private static final java.lang.String TAG = "WebvttCueParser";
    private static final java.lang.String TAG_BOLD = "b";
    private static final java.lang.String TAG_CLASS = "c";
    private static final java.lang.String TAG_ITALIC = "i";
    private static final java.lang.String TAG_LANG = "lang";
    private static final java.lang.String TAG_UNDERLINE = "u";
    private static final java.lang.String TAG_VOICE = "v";
    private final java.lang.StringBuilder textBuilder;

    /* JADX INFO: compiled from: MusicApp */
    public static final class StartTag {
        private static final java.lang.String[] NO_CLASSES = null;
        public final java.lang.String[] classes;
        public final java.lang.String name;
        public final int position;
        public final java.lang.String voice;

        static {
                r0 = 0
                java.lang.String[] r0 = new java.lang.String[r0]
                com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StartTag.NO_CLASSES = r0
                return
        }

        private StartTag(java.lang.String r1, int r2, java.lang.String r3, java.lang.String[] r4) {
                r0 = this;
                r0.<init>()
                r0.position = r2
                r0.name = r1
                r0.voice = r3
                r0.classes = r4
                return
        }

        public static com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StartTag buildStartTag(java.lang.String r4, int r5) {
                java.lang.String r4 = r4.trim()
                boolean r0 = r4.isEmpty()
                r1 = 1
                r0 = r0 ^ r1
                com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
                java.lang.String r0 = " "
                int r0 = r4.indexOf(r0)
                r2 = -1
                r3 = 0
                if (r0 != r2) goto L1a
                java.lang.String r0 = ""
                goto L27
            L1a:
                java.lang.String r2 = r4.substring(r0)
                java.lang.String r2 = r2.trim()
                java.lang.String r4 = r4.substring(r3, r0)
                r0 = r2
            L27:
                java.lang.String r2 = "\\."
                java.lang.String[] r4 = com.google.android.exoplayer2.util.Util.split(r4, r2)
                r2 = r4[r3]
                int r3 = r4.length
                if (r3 <= r1) goto L3a
                int r3 = r4.length
                java.lang.Object[] r4 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopyOfRange(r4, r1, r3)
                java.lang.String[] r4 = (java.lang.String[]) r4
                goto L3c
            L3a:
                java.lang.String[] r4 = com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StartTag.NO_CLASSES
            L3c:
                com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StartTag r1 = new com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StartTag
                r1.<init>(r2, r5, r0, r4)
                return r1
        }

        public static com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StartTag buildWholeCueVirtualTag() {
                com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StartTag r0 = new com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StartTag
                r1 = 0
                java.lang.String[] r2 = new java.lang.String[r1]
                java.lang.String r3 = ""
                r0.<init>(r3, r1, r3, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class StyleMatch implements java.lang.Comparable<com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StyleMatch> {
        public final int score;
        public final com.google.android.exoplayer2.text.webvtt.WebvttCssStyle style;

        public StyleMatch(int r1, com.google.android.exoplayer2.text.webvtt.WebvttCssStyle r2) {
                r0 = this;
                r0.<init>()
                r0.score = r1
                r0.style = r2
                return
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StyleMatch r1) {
                r0 = this;
                int r0 = r0.score
                int r1 = r1.score
                int r0 = r0 - r1
                return r0
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StyleMatch r1) {
                r0 = this;
                com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StyleMatch r1 = (com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StyleMatch) r1
                int r0 = r0.compareTo2(r1)
                return r0
        }
    }

    static {
            java.lang.String r0 = "^(\\S+)\\s+-->\\s+(\\S+)(.*)?$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser.CUE_HEADER_PATTERN = r0
            java.lang.String r0 = "(\\S+?):(\\S+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser.CUE_SETTING_PATTERN = r0
            return
    }

    public WebvttCueParser() {
            r1 = this;
            r1.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1.textBuilder = r0
            return
    }

    private static void applyEntity(java.lang.String r2, android.text.SpannableStringBuilder r3) {
            r2.getClass()
            r0 = -1
            int r1 = r2.hashCode()
            switch(r1) {
                case 3309: goto L2d;
                case 3464: goto L22;
                case 96708: goto L17;
                case 3374865: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L37
        Lc:
            java.lang.String r1 = "nbsp"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L15
            goto L37
        L15:
            r0 = 3
            goto L37
        L17:
            java.lang.String r1 = "amp"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L20
            goto L37
        L20:
            r0 = 2
            goto L37
        L22:
            java.lang.String r1 = "lt"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L2b
            goto L37
        L2b:
            r0 = 1
            goto L37
        L2d:
            java.lang.String r1 = "gt"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L36
            goto L37
        L36:
            r0 = 0
        L37:
            switch(r0) {
                case 0: goto L65;
                case 1: goto L5f;
                case 2: goto L59;
                case 3: goto L53;
                default: goto L3a;
            }
        L3a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "ignoring unsupported entity: '&"
            r3.<init>(r0)
            r3.append(r2)
            java.lang.String r2 = ";'"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "WebvttCueParser"
            com.google.android.exoplayer2.util.Log.w(r3, r2)
            return
        L53:
            r2 = 32
            r3.append(r2)
            return
        L59:
            r2 = 38
            r3.append(r2)
            return
        L5f:
            r2 = 60
            r3.append(r2)
            return
        L65:
            r2 = 62
            r3.append(r2)
            return
    }

    private static void applySpansForTag(java.lang.String r9, com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StartTag r10, android.text.SpannableStringBuilder r11, java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCssStyle> r12, java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StyleMatch> r13) {
            r0 = 2
            r1 = 0
            r2 = 1
            int r3 = r10.position
            int r4 = r11.length()
            java.lang.String r5 = r10.name
            r5.getClass()
            r6 = 33
            r7 = -1
            int r8 = r5.hashCode()
            switch(r8) {
                case 0: goto L5b;
                case 98: goto L50;
                case 99: goto L45;
                case 105: goto L3a;
                case 117: goto L2f;
                case 118: goto L24;
                case 3314158: goto L19;
                default: goto L18;
            }
        L18:
            goto L65
        L19:
            java.lang.String r8 = "lang"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L22
            goto L65
        L22:
            r7 = 6
            goto L65
        L24:
            java.lang.String r8 = "v"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L2d
            goto L65
        L2d:
            r7 = 5
            goto L65
        L2f:
            java.lang.String r8 = "u"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L38
            goto L65
        L38:
            r7 = 4
            goto L65
        L3a:
            java.lang.String r8 = "i"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L43
            goto L65
        L43:
            r7 = 3
            goto L65
        L45:
            java.lang.String r8 = "c"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L4e
            goto L65
        L4e:
            r7 = r0
            goto L65
        L50:
            java.lang.String r8 = "b"
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L59
            goto L65
        L59:
            r7 = r2
            goto L65
        L5b:
            java.lang.String r8 = ""
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L64
            goto L65
        L64:
            r7 = r1
        L65:
            switch(r7) {
                case 0: goto L83;
                case 1: goto L7b;
                case 2: goto L83;
                case 3: goto L72;
                case 4: goto L69;
                case 5: goto L83;
                case 6: goto L83;
                default: goto L68;
            }
        L68:
            goto L9c
        L69:
            android.text.style.UnderlineSpan r0 = new android.text.style.UnderlineSpan
            r0.<init>()
            r11.setSpan(r0, r3, r4, r6)
            goto L83
        L72:
            android.text.style.StyleSpan r5 = new android.text.style.StyleSpan
            r5.<init>(r0)
            r11.setSpan(r5, r3, r4, r6)
            goto L83
        L7b:
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            r0.<init>(r2)
            r11.setSpan(r0, r3, r4, r6)
        L83:
            r13.clear()
            getApplicableStyles(r12, r9, r10, r13)
            int r9 = r13.size()
        L8d:
            if (r1 >= r9) goto L9c
            java.lang.Object r10 = r13.get(r1)
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StyleMatch r10 = (com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StyleMatch) r10
            com.google.android.exoplayer2.text.webvtt.WebvttCssStyle r10 = r10.style
            applyStyleToText(r11, r10, r3, r4)
            int r1 = r1 + r2
            goto L8d
        L9c:
            return
    }

    private static void applyStyleToText(android.text.SpannableStringBuilder r3, com.google.android.exoplayer2.text.webvtt.WebvttCssStyle r4, int r5, int r6) {
            if (r4 != 0) goto L4
            goto L86
        L4:
            int r0 = r4.getStyle()
            r1 = -1
            r2 = 33
            if (r0 == r1) goto L19
            android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
            int r1 = r4.getStyle()
            r0.<init>(r1)
            r3.setSpan(r0, r5, r6, r2)
        L19:
            boolean r0 = r4.isLinethrough()
            if (r0 == 0) goto L27
            android.text.style.StrikethroughSpan r0 = new android.text.style.StrikethroughSpan
            r0.<init>()
            r3.setSpan(r0, r5, r6, r2)
        L27:
            boolean r0 = r4.isUnderline()
            if (r0 == 0) goto L35
            android.text.style.UnderlineSpan r0 = new android.text.style.UnderlineSpan
            r0.<init>()
            r3.setSpan(r0, r5, r6, r2)
        L35:
            boolean r0 = r4.hasFontColor()
            if (r0 == 0) goto L47
            android.text.style.ForegroundColorSpan r0 = new android.text.style.ForegroundColorSpan
            int r1 = r4.getFontColor()
            r0.<init>(r1)
            r3.setSpan(r0, r5, r6, r2)
        L47:
            boolean r0 = r4.hasBackgroundColor()
            if (r0 == 0) goto L59
            android.text.style.BackgroundColorSpan r0 = new android.text.style.BackgroundColorSpan
            int r1 = r4.getBackgroundColor()
            r0.<init>(r1)
            r3.setSpan(r0, r5, r6, r2)
        L59:
            java.lang.String r0 = r4.getFontFamily()
            if (r0 == 0) goto L6b
            android.text.style.TypefaceSpan r0 = new android.text.style.TypefaceSpan
            java.lang.String r1 = r4.getFontFamily()
            r0.<init>(r1)
            r3.setSpan(r0, r5, r6, r2)
        L6b:
            android.text.Layout$Alignment r0 = r4.getTextAlign()
            if (r0 == 0) goto L79
            android.text.style.AlignmentSpan$Standard r1 = new android.text.style.AlignmentSpan$Standard
            r1.<init>(r0)
            r3.setSpan(r1, r5, r6, r2)
        L79:
            int r0 = r4.getFontSizeUnit()
            r1 = 1
            if (r0 == r1) goto La4
            r1 = 2
            if (r0 == r1) goto L97
            r1 = 3
            if (r0 == r1) goto L87
        L86:
            return
        L87:
            android.text.style.RelativeSizeSpan r0 = new android.text.style.RelativeSizeSpan
            float r4 = r4.getFontSize()
            r1 = 1120403456(0x42c80000, float:100.0)
            float r4 = r4 / r1
            r0.<init>(r4)
            r3.setSpan(r0, r5, r6, r2)
            return
        L97:
            android.text.style.RelativeSizeSpan r0 = new android.text.style.RelativeSizeSpan
            float r4 = r4.getFontSize()
            r0.<init>(r4)
            r3.setSpan(r0, r5, r6, r2)
            return
        La4:
            android.text.style.AbsoluteSizeSpan r0 = new android.text.style.AbsoluteSizeSpan
            float r4 = r4.getFontSize()
            int r4 = (int) r4
            r0.<init>(r4, r1)
            r3.setSpan(r0, r5, r6, r2)
            return
    }

    private static int findEndOfTag(java.lang.String r1, int r2) {
            r0 = 62
            int r2 = r1.indexOf(r0, r2)
            r0 = -1
            if (r2 != r0) goto Le
            int r1 = r1.length()
            return r1
        Le:
            int r2 = r2 + 1
            return r2
    }

    private static void getApplicableStyles(java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCssStyle> r6, java.lang.String r7, com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StartTag r8, java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StyleMatch> r9) {
            int r0 = r6.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L24
            java.lang.Object r2 = r6.get(r1)
            com.google.android.exoplayer2.text.webvtt.WebvttCssStyle r2 = (com.google.android.exoplayer2.text.webvtt.WebvttCssStyle) r2
            java.lang.String r3 = r8.name
            java.lang.String[] r4 = r8.classes
            java.lang.String r5 = r8.voice
            int r3 = r2.getSpecificityScore(r7, r3, r4, r5)
            if (r3 <= 0) goto L21
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StyleMatch r4 = new com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StyleMatch
            r4.<init>(r3, r2)
            r9.add(r4)
        L21:
            int r1 = r1 + 1
            goto L5
        L24:
            java.util.Collections.sort(r9)
            return
    }

    private static java.lang.String getTagName(java.lang.String r1) {
            java.lang.String r1 = r1.trim()
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            java.lang.String r0 = "[ \\.]"
            java.lang.String[] r1 = com.google.android.exoplayer2.util.Util.splitAtFirst(r1, r0)
            r0 = 0
            r1 = r1[r0]
            return r1
    }

    private static boolean isSupportedTag(java.lang.String r4) {
            r0 = 1
            r1 = 0
            r4.getClass()
            r2 = -1
            int r3 = r4.hashCode()
            switch(r3) {
                case 98: goto L45;
                case 99: goto L3a;
                case 105: goto L2f;
                case 117: goto L24;
                case 118: goto L19;
                case 3314158: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L4f
        Le:
            java.lang.String r3 = "lang"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L17
            goto L4f
        L17:
            r2 = 5
            goto L4f
        L19:
            java.lang.String r3 = "v"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L22
            goto L4f
        L22:
            r2 = 4
            goto L4f
        L24:
            java.lang.String r3 = "u"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L2d
            goto L4f
        L2d:
            r2 = 3
            goto L4f
        L2f:
            java.lang.String r3 = "i"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L38
            goto L4f
        L38:
            r2 = 2
            goto L4f
        L3a:
            java.lang.String r3 = "c"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L43
            goto L4f
        L43:
            r2 = r0
            goto L4f
        L45:
            java.lang.String r3 = "b"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L4e
            goto L4f
        L4e:
            r2 = r1
        L4f:
            switch(r2) {
                case 0: goto L53;
                case 1: goto L53;
                case 2: goto L53;
                case 3: goto L53;
                case 4: goto L53;
                case 5: goto L53;
                default: goto L52;
            }
        L52:
            return r1
        L53:
            return r0
    }

    private static boolean parseCue(java.lang.String r5, java.util.regex.Matcher r6, com.google.android.exoplayer2.util.ParsableByteArray r7, com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder r8, java.lang.StringBuilder r9, java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCssStyle> r10) {
            r0 = 0
            r1 = 1
            java.lang.String r2 = r6.group(r1)     // Catch: java.lang.NumberFormatException -> L4e
            long r2 = com.google.android.exoplayer2.text.webvtt.WebvttParserUtil.parseTimestampUs(r2)     // Catch: java.lang.NumberFormatException -> L4e
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r2 = r8.setStartTime(r2)     // Catch: java.lang.NumberFormatException -> L4e
            r3 = 2
            java.lang.String r3 = r6.group(r3)     // Catch: java.lang.NumberFormatException -> L4e
            long r3 = com.google.android.exoplayer2.text.webvtt.WebvttParserUtil.parseTimestampUs(r3)     // Catch: java.lang.NumberFormatException -> L4e
            r2.setEndTime(r3)     // Catch: java.lang.NumberFormatException -> L4e
            r2 = 3
            java.lang.String r6 = r6.group(r2)
            parseCueSettingsList(r6, r8)
            r9.setLength(r0)
            java.lang.String r6 = r7.readLine()
        L29:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L46
            int r0 = r9.length()
            if (r0 <= 0) goto L3a
            java.lang.String r0 = "\n"
            r9.append(r0)
        L3a:
            java.lang.String r6 = r6.trim()
            r9.append(r6)
            java.lang.String r6 = r7.readLine()
            goto L29
        L46:
            java.lang.String r6 = r9.toString()
            parseCueText(r5, r6, r8, r10)
            return r1
        L4e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "Skipping cue with bad header: "
            r5.<init>(r7)
            java.lang.String r6 = r6.group()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "WebvttCueParser"
            com.google.android.exoplayer2.util.Log.w(r6, r5)
            return r0
    }

    public static void parseCueSettingsList(java.lang.String r5, com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder r6) {
            java.lang.String r0 = "WebvttCueParser"
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.text.webvtt.WebvttCueParser.CUE_SETTING_PATTERN
            java.util.regex.Matcher r5 = r1.matcher(r5)
        L8:
            boolean r1 = r5.find()
            if (r1 == 0) goto L83
            r1 = 1
            java.lang.String r1 = r5.group(r1)
            r2 = 2
            java.lang.String r2 = r5.group(r2)
            java.lang.String r3 = "line"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.NumberFormatException -> L6d
            if (r3 == 0) goto L24
            parseLineAttribute(r2, r6)     // Catch: java.lang.NumberFormatException -> L6d
            goto L8
        L24:
            java.lang.String r3 = "align"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.NumberFormatException -> L6d
            if (r3 == 0) goto L34
            int r1 = parseTextAlignment(r2)     // Catch: java.lang.NumberFormatException -> L6d
            r6.setTextAlignment(r1)     // Catch: java.lang.NumberFormatException -> L6d
            goto L8
        L34:
            java.lang.String r3 = "position"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.NumberFormatException -> L6d
            if (r3 == 0) goto L40
            parsePositionAttribute(r2, r6)     // Catch: java.lang.NumberFormatException -> L6d
            goto L8
        L40:
            java.lang.String r3 = "size"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.NumberFormatException -> L6d
            if (r3 == 0) goto L50
            float r1 = com.google.android.exoplayer2.text.webvtt.WebvttParserUtil.parsePercentage(r2)     // Catch: java.lang.NumberFormatException -> L6d
            r6.setWidth(r1)     // Catch: java.lang.NumberFormatException -> L6d
            goto L8
        L50:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L6d
            r3.<init>()     // Catch: java.lang.NumberFormatException -> L6d
            java.lang.String r4 = "Unknown cue setting "
            r3.append(r4)     // Catch: java.lang.NumberFormatException -> L6d
            r3.append(r1)     // Catch: java.lang.NumberFormatException -> L6d
            java.lang.String r1 = ":"
            r3.append(r1)     // Catch: java.lang.NumberFormatException -> L6d
            r3.append(r2)     // Catch: java.lang.NumberFormatException -> L6d
            java.lang.String r1 = r3.toString()     // Catch: java.lang.NumberFormatException -> L6d
            com.google.android.exoplayer2.util.Log.w(r0, r1)     // Catch: java.lang.NumberFormatException -> L6d
            goto L8
        L6d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Skipping bad cue setting: "
            r1.<init>(r2)
            java.lang.String r2 = r5.group()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.google.android.exoplayer2.util.Log.w(r0, r1)
            goto L8
        L83:
            return
    }

    public static void parseCueText(java.lang.String r11, java.lang.String r12, com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder r13, java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCssStyle> r14) {
            android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
            r0.<init>()
            java.util.ArrayDeque r1 = new java.util.ArrayDeque
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            r4 = r3
        L11:
            int r5 = r12.length()
            if (r4 >= r5) goto Lce
            char r5 = r12.charAt(r4)
            r6 = 38
            if (r5 == r6) goto L9a
            r6 = 60
            if (r5 == r6) goto L29
            r0.append(r5)
            int r4 = r4 + 1
            goto L11
        L29:
            int r5 = r4 + 1
            int r6 = r12.length()
            if (r5 < r6) goto L32
            goto L6f
        L32:
            char r6 = r12.charAt(r5)
            r7 = 47
            r8 = 1
            if (r6 != r7) goto L3d
            r6 = r8
            goto L3e
        L3d:
            r6 = r3
        L3e:
            int r5 = findEndOfTag(r12, r5)
            int r9 = r5 + (-2)
            char r10 = r12.charAt(r9)
            if (r10 != r7) goto L4c
            r7 = r8
            goto L4d
        L4c:
            r7 = r3
        L4d:
            if (r6 == 0) goto L50
            r8 = 2
        L50:
            int r4 = r4 + r8
            if (r7 == 0) goto L54
            goto L56
        L54:
            int r9 = r5 + (-1)
        L56:
            java.lang.String r4 = r12.substring(r4, r9)
            java.lang.String r8 = r4.trim()
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L65
            goto L6f
        L65:
            java.lang.String r8 = getTagName(r4)
            boolean r9 = isSupportedTag(r8)
            if (r9 != 0) goto L71
        L6f:
            r4 = r5
            goto L11
        L71:
            if (r6 == 0) goto L8c
        L73:
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L7a
            goto L6f
        L7a:
            java.lang.Object r4 = r1.pop()
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StartTag r4 = (com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StartTag) r4
            applySpansForTag(r11, r4, r0, r14, r2)
            java.lang.String r4 = r4.name
            boolean r4 = r4.equals(r8)
            if (r4 == 0) goto L73
            goto L6f
        L8c:
            if (r7 != 0) goto L6f
            int r6 = r0.length()
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StartTag r4 = com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StartTag.buildStartTag(r4, r6)
            r1.push(r4)
            goto L6f
        L9a:
            int r4 = r4 + 1
            r6 = 59
            int r6 = r12.indexOf(r6, r4)
            r7 = 32
            int r7 = r12.indexOf(r7, r4)
            r8 = -1
            if (r6 != r8) goto Lad
            r6 = r7
            goto Lb4
        Lad:
            if (r7 != r8) goto Lb0
            goto Lb4
        Lb0:
            int r6 = java.lang.Math.min(r6, r7)
        Lb4:
            if (r6 == r8) goto Lc9
            java.lang.String r4 = r12.substring(r4, r6)
            applyEntity(r4, r0)
            if (r6 != r7) goto Lc4
            java.lang.String r4 = " "
            r0.append(r4)
        Lc4:
            int r6 = r6 + 1
            r4 = r6
            goto L11
        Lc9:
            r0.append(r5)
            goto L11
        Lce:
            boolean r12 = r1.isEmpty()
            if (r12 != 0) goto Lde
            java.lang.Object r12 = r1.pop()
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StartTag r12 = (com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StartTag) r12
            applySpansForTag(r11, r12, r0, r14, r2)
            goto Lce
        Lde:
            com.google.android.exoplayer2.text.webvtt.WebvttCueParser$StartTag r12 = com.google.android.exoplayer2.text.webvtt.WebvttCueParser.StartTag.buildWholeCueVirtualTag()
            applySpansForTag(r11, r12, r0, r14, r2)
            r13.setText(r0)
            return
    }

    private static void parseLineAttribute(java.lang.String r3, com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder r4) {
            r0 = 44
            int r0 = r3.indexOf(r0)
            r1 = -1
            r2 = 0
            if (r0 == r1) goto L1b
            int r1 = r0 + 1
            java.lang.String r1 = r3.substring(r1)
            int r1 = parsePositionAnchor(r1)
            r4.setLineAnchor(r1)
            java.lang.String r3 = r3.substring(r2, r0)
        L1b:
            java.lang.String r0 = "%"
            boolean r0 = r3.endsWith(r0)
            if (r0 == 0) goto L2f
            float r3 = com.google.android.exoplayer2.text.webvtt.WebvttParserUtil.parsePercentage(r3)
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r3 = r4.setLine(r3)
            r3.setLineType(r2)
            return
        L2f:
            int r3 = java.lang.Integer.parseInt(r3)
            if (r3 >= 0) goto L37
            int r3 = r3 + (-1)
        L37:
            float r3 = (float) r3
            com.google.android.exoplayer2.text.webvtt.WebvttCue$Builder r3 = r4.setLine(r3)
            r4 = 1
            r3.setLineType(r4)
            return
    }

    private static int parsePositionAnchor(java.lang.String r5) {
            r0 = 2
            r1 = 1
            r2 = 0
            r5.getClass()
            r3 = -1
            int r4 = r5.hashCode()
            switch(r4) {
                case -1364013995: goto L30;
                case -1074341483: goto L25;
                case 100571: goto L1a;
                case 109757538: goto Lf;
                default: goto Le;
            }
        Le:
            goto L3a
        Lf:
            java.lang.String r4 = "start"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L18
            goto L3a
        L18:
            r3 = 3
            goto L3a
        L1a:
            java.lang.String r4 = "end"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L23
            goto L3a
        L23:
            r3 = r0
            goto L3a
        L25:
            java.lang.String r4 = "middle"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L2e
            goto L3a
        L2e:
            r3 = r1
            goto L3a
        L30:
            java.lang.String r4 = "center"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L39
            goto L3a
        L39:
            r3 = r2
        L3a:
            switch(r3) {
                case 0: goto L4d;
                case 1: goto L4d;
                case 2: goto L4c;
                case 3: goto L4b;
                default: goto L3d;
            }
        L3d:
            java.lang.String r0 = "Invalid anchor value: "
            java.lang.String r5 = r0.concat(r5)
            java.lang.String r0 = "WebvttCueParser"
            com.google.android.exoplayer2.util.Log.w(r0, r5)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            return r5
        L4b:
            return r2
        L4c:
            return r0
        L4d:
            return r1
    }

    private static void parsePositionAttribute(java.lang.String r2, com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder r3) {
            r0 = 44
            int r0 = r2.indexOf(r0)
            r1 = -1
            if (r0 == r1) goto L1b
            int r1 = r0 + 1
            java.lang.String r1 = r2.substring(r1)
            int r1 = parsePositionAnchor(r1)
            r3.setPositionAnchor(r1)
            r1 = 0
            java.lang.String r2 = r2.substring(r1, r0)
        L1b:
            float r2 = com.google.android.exoplayer2.text.webvtt.WebvttParserUtil.parsePercentage(r2)
            r3.setPosition(r2)
            return
    }

    private static int parseTextAlignment(java.lang.String r7) {
            r0 = 5
            r1 = 4
            r2 = 3
            r3 = 1
            r7.getClass()
            r4 = 2
            r5 = -1
            int r6 = r7.hashCode()
            switch(r6) {
                case -1364013995: goto L48;
                case -1074341483: goto L3d;
                case 100571: goto L32;
                case 3317767: goto L27;
                case 108511772: goto L1c;
                case 109757538: goto L11;
                default: goto L10;
            }
        L10:
            goto L52
        L11:
            java.lang.String r6 = "start"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L1a
            goto L52
        L1a:
            r5 = r0
            goto L52
        L1c:
            java.lang.String r6 = "right"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L25
            goto L52
        L25:
            r5 = r1
            goto L52
        L27:
            java.lang.String r6 = "left"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L30
            goto L52
        L30:
            r5 = r2
            goto L52
        L32:
            java.lang.String r6 = "end"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L3b
            goto L52
        L3b:
            r5 = r4
            goto L52
        L3d:
            java.lang.String r6 = "middle"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L46
            goto L52
        L46:
            r5 = r3
            goto L52
        L48:
            java.lang.String r6 = "center"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L51
            goto L52
        L51:
            r5 = 0
        L52:
            switch(r5) {
                case 0: goto L65;
                case 1: goto L65;
                case 2: goto L64;
                case 3: goto L63;
                case 4: goto L62;
                case 5: goto L61;
                default: goto L55;
            }
        L55:
            java.lang.String r0 = "Invalid alignment value: "
            java.lang.String r7 = r0.concat(r7)
            java.lang.String r0 = "WebvttCueParser"
            com.google.android.exoplayer2.util.Log.w(r0, r7)
            return r4
        L61:
            return r3
        L62:
            return r0
        L63:
            return r1
        L64:
            return r2
        L65:
            return r4
    }

    public boolean parseCue(com.google.android.exoplayer2.util.ParsableByteArray r10, com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder r11, java.util.List<com.google.android.exoplayer2.text.webvtt.WebvttCssStyle> r12) {
            r9 = this;
            java.lang.String r0 = r10.readLine()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.util.regex.Pattern r2 = com.google.android.exoplayer2.text.webvtt.WebvttCueParser.CUE_HEADER_PATTERN
            java.util.regex.Matcher r4 = r2.matcher(r0)
            boolean r3 = r4.matches()
            if (r3 == 0) goto L1f
            r3 = 0
            java.lang.StringBuilder r7 = r9.textBuilder
            r5 = r10
            r6 = r11
            r8 = r12
            boolean r9 = parseCue(r3, r4, r5, r6, r7, r8)
            return r9
        L1f:
            r5 = r10
            r3 = r11
            r8 = r12
            java.lang.String r10 = r5.readLine()
            if (r10 != 0) goto L29
            return r1
        L29:
            java.util.regex.Matcher r10 = r2.matcher(r10)
            boolean r11 = r10.matches()
            if (r11 == 0) goto L41
            java.lang.String r0 = r0.trim()
            java.lang.StringBuilder r4 = r9.textBuilder
            r1 = r10
            r2 = r5
            r5 = r8
            boolean r9 = parseCue(r0, r1, r2, r3, r4, r5)
            return r9
        L41:
            return r1
    }
}
