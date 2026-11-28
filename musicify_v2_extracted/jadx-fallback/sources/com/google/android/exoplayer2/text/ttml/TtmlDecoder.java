package com.google.android.exoplayer2.text.ttml;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TtmlDecoder extends com.google.android.exoplayer2.text.SimpleSubtitleDecoder {
    private static final java.lang.String ATTR_BEGIN = "begin";
    private static final java.lang.String ATTR_DURATION = "dur";
    private static final java.lang.String ATTR_END = "end";
    private static final java.lang.String ATTR_IMAGE = "backgroundImage";
    private static final java.lang.String ATTR_REGION = "region";
    private static final java.lang.String ATTR_STYLE = "style";
    private static final java.util.regex.Pattern CELL_RESOLUTION = null;
    private static final java.util.regex.Pattern CLOCK_TIME = null;
    private static final com.google.android.exoplayer2.text.ttml.TtmlDecoder.CellResolution DEFAULT_CELL_RESOLUTION = null;
    private static final com.google.android.exoplayer2.text.ttml.TtmlDecoder.FrameAndTickRate DEFAULT_FRAME_AND_TICK_RATE = null;
    private static final int DEFAULT_FRAME_RATE = 30;
    private static final java.util.regex.Pattern FONT_SIZE = null;
    private static final java.util.regex.Pattern OFFSET_TIME = null;
    private static final java.util.regex.Pattern PERCENTAGE_COORDINATES = null;
    private static final java.util.regex.Pattern PIXEL_COORDINATES = null;
    private static final java.lang.String TAG = "TtmlDecoder";
    private static final java.lang.String TTP = "http://www.w3.org/ns/ttml#parameter";
    private final org.xmlpull.v1.XmlPullParserFactory xmlParserFactory;

    /* JADX INFO: compiled from: MusicApp */
    public static final class CellResolution {
        final int columns;
        final int rows;

        public CellResolution(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.columns = r1
                r0.rows = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class FrameAndTickRate {
        final float effectiveFrameRate;
        final int subFrameRate;
        final int tickRate;

        public FrameAndTickRate(float r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.effectiveFrameRate = r1
                r0.subFrameRate = r2
                r0.tickRate = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class TtsExtent {
        final int height;
        final int width;

        public TtsExtent(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.width = r1
                r0.height = r2
                return
        }
    }

    static {
            java.lang.String r0 = "^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.ttml.TtmlDecoder.CLOCK_TIME = r0
            java.lang.String r0 = "^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.ttml.TtmlDecoder.OFFSET_TIME = r0
            java.lang.String r0 = "^(([0-9]*.)?[0-9]+)(px|em|%)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.ttml.TtmlDecoder.FONT_SIZE = r0
            java.lang.String r0 = "^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.ttml.TtmlDecoder.PERCENTAGE_COORDINATES = r0
            java.lang.String r0 = "^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.ttml.TtmlDecoder.PIXEL_COORDINATES = r0
            java.lang.String r0 = "^(\\d+) (\\d+)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.ttml.TtmlDecoder.CELL_RESOLUTION = r0
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate r0 = new com.google.android.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate
            r1 = 1106247680(0x41f00000, float:30.0)
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.google.android.exoplayer2.text.ttml.TtmlDecoder.DEFAULT_FRAME_AND_TICK_RATE = r0
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution r0 = new com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution
            r1 = 32
            r2 = 15
            r0.<init>(r1, r2)
            com.google.android.exoplayer2.text.ttml.TtmlDecoder.DEFAULT_CELL_RESOLUTION = r0
            return
    }

    public TtmlDecoder() {
            r2 = this;
            java.lang.String r0 = "TtmlDecoder"
            r2.<init>(r0)
            org.xmlpull.v1.XmlPullParserFactory r0 = org.xmlpull.v1.XmlPullParserFactory.newInstance()     // Catch: org.xmlpull.v1.XmlPullParserException -> L10
            r2.xmlParserFactory = r0     // Catch: org.xmlpull.v1.XmlPullParserException -> L10
            r2 = 1
            r0.setNamespaceAware(r2)     // Catch: org.xmlpull.v1.XmlPullParserException -> L10
            return
        L10:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Couldn't create XmlPullParserFactory instance"
            r0.<init>(r1, r2)
            throw r0
    }

    private com.google.android.exoplayer2.text.ttml.TtmlStyle createIfNull(com.google.android.exoplayer2.text.ttml.TtmlStyle r1) {
            r0 = this;
            if (r1 != 0) goto L8
            com.google.android.exoplayer2.text.ttml.TtmlStyle r0 = new com.google.android.exoplayer2.text.ttml.TtmlStyle
            r0.<init>()
            return r0
        L8:
            return r1
    }

    private static boolean isSupportedTag(java.lang.String r1) {
            java.lang.String r0 = "tt"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "head"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "body"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "div"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "p"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "span"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "br"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "style"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "styling"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "layout"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "region"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "metadata"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "image"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "data"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L7b
            java.lang.String r0 = "information"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L79
            goto L7b
        L79:
            r1 = 0
            return r1
        L7b:
            r1 = 1
            return r1
    }

    private com.google.android.exoplayer2.text.ttml.TtmlDecoder.CellResolution parseCellResolution(org.xmlpull.v1.XmlPullParser r7, com.google.android.exoplayer2.text.ttml.TtmlDecoder.CellResolution r8) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r6 = this;
            java.lang.String r6 = "Invalid cell resolution "
            java.lang.String r0 = "http://www.w3.org/ns/ttml#parameter"
            java.lang.String r1 = "cellResolution"
            java.lang.String r7 = r7.getAttributeValue(r0, r1)
            if (r7 != 0) goto Ld
            return r8
        Ld:
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.CELL_RESOLUTION
            java.util.regex.Matcher r0 = r0.matcher(r7)
            boolean r1 = r0.matches()
            java.lang.String r2 = "Ignoring malformed cell resolution: "
            java.lang.String r3 = "TtmlDecoder"
            if (r1 != 0) goto L25
            java.lang.String r6 = r2.concat(r7)
            com.google.android.exoplayer2.util.Log.w(r3, r6)
            return r8
        L25:
            r1 = 1
            java.lang.String r1 = r0.group(r1)     // Catch: java.lang.NumberFormatException -> L5b
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L5b
            r4 = 2
            java.lang.String r0 = r0.group(r4)     // Catch: java.lang.NumberFormatException -> L5b
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L5b
            if (r1 == 0) goto L41
            if (r0 == 0) goto L41
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution r6 = new com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution     // Catch: java.lang.NumberFormatException -> L5b
            r6.<init>(r1, r0)     // Catch: java.lang.NumberFormatException -> L5b
            return r6
        L41:
            com.google.android.exoplayer2.text.SubtitleDecoderException r4 = new com.google.android.exoplayer2.text.SubtitleDecoderException     // Catch: java.lang.NumberFormatException -> L5b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L5b
            r5.<init>(r6)     // Catch: java.lang.NumberFormatException -> L5b
            r5.append(r1)     // Catch: java.lang.NumberFormatException -> L5b
            java.lang.String r6 = " "
            r5.append(r6)     // Catch: java.lang.NumberFormatException -> L5b
            r5.append(r0)     // Catch: java.lang.NumberFormatException -> L5b
            java.lang.String r6 = r5.toString()     // Catch: java.lang.NumberFormatException -> L5b
            r4.<init>(r6)     // Catch: java.lang.NumberFormatException -> L5b
            throw r4     // Catch: java.lang.NumberFormatException -> L5b
        L5b:
            java.lang.String r6 = r2.concat(r7)
            com.google.android.exoplayer2.util.Log.w(r3, r6)
            return r8
    }

    private static void parseFontSize(java.lang.String r7, com.google.android.exoplayer2.text.ttml.TtmlStyle r8) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            java.lang.String r0 = "\\s+"
            java.lang.String[] r0 = com.google.android.exoplayer2.util.Util.split(r7, r0)
            int r1 = r0.length
            r2 = 2
            r3 = 1
            if (r1 != r3) goto L12
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.FONT_SIZE
            java.util.regex.Matcher r0 = r0.matcher(r7)
            goto L24
        L12:
            int r1 = r0.length
            if (r1 != r2) goto L93
            java.util.regex.Pattern r1 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.FONT_SIZE
            r0 = r0[r3]
            java.util.regex.Matcher r0 = r1.matcher(r0)
            java.lang.String r1 = "TtmlDecoder"
            java.lang.String r4 = "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first."
            com.google.android.exoplayer2.util.Log.w(r1, r4)
        L24:
            boolean r1 = r0.matches()
            java.lang.String r4 = "'."
            if (r1 == 0) goto L87
            r7 = 3
            java.lang.String r1 = r0.group(r7)
            r1.getClass()
            r5 = -1
            int r6 = r1.hashCode()
            switch(r6) {
                case 37: goto L53;
                case 3240: goto L48;
                case 3592: goto L3d;
                default: goto L3c;
            }
        L3c:
            goto L5d
        L3d:
            java.lang.String r6 = "px"
            boolean r6 = r1.equals(r6)
            if (r6 != 0) goto L46
            goto L5d
        L46:
            r5 = r2
            goto L5d
        L48:
            java.lang.String r6 = "em"
            boolean r6 = r1.equals(r6)
            if (r6 != 0) goto L51
            goto L5d
        L51:
            r5 = r3
            goto L5d
        L53:
            java.lang.String r6 = "%"
            boolean r6 = r1.equals(r6)
            if (r6 != 0) goto L5c
            goto L5d
        L5c:
            r5 = 0
        L5d:
            switch(r5) {
                case 0: goto L74;
                case 1: goto L70;
                case 2: goto L6c;
                default: goto L60;
            }
        L60:
            com.google.android.exoplayer2.text.SubtitleDecoderException r7 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r8 = "Invalid unit for fontSize: '"
            java.lang.String r8 = F9.j.c(r8, r1, r4)
            r7.<init>(r8)
            throw r7
        L6c:
            r8.setFontSizeUnit(r3)
            goto L77
        L70:
            r8.setFontSizeUnit(r2)
            goto L77
        L74:
            r8.setFontSizeUnit(r7)
        L77:
            java.lang.String r7 = r0.group(r3)
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            float r7 = r7.floatValue()
            r8.setFontSize(r7)
            return
        L87:
            com.google.android.exoplayer2.text.SubtitleDecoderException r8 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r0 = "Invalid expression for fontSize: '"
            java.lang.String r7 = F9.j.c(r0, r7, r4)
            r8.<init>(r7)
            throw r8
        L93:
            com.google.android.exoplayer2.text.SubtitleDecoderException r7 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid number of entries for fontSize: "
            r8.<init>(r1)
            int r0 = r0.length
            java.lang.String r1 = "."
            java.lang.String r8 = G8.m.b(r0, r1, r8)
            r7.<init>(r8)
            throw r7
    }

    private com.google.android.exoplayer2.text.ttml.TtmlDecoder.FrameAndTickRate parseFrameAndTickRates(org.xmlpull.v1.XmlPullParser r6) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r5 = this;
            java.lang.String r5 = "frameRate"
            java.lang.String r0 = "http://www.w3.org/ns/ttml#parameter"
            java.lang.String r5 = r6.getAttributeValue(r0, r5)
            if (r5 == 0) goto Lf
            int r5 = java.lang.Integer.parseInt(r5)
            goto L11
        Lf:
            r5 = 30
        L11:
            java.lang.String r1 = "frameRateMultiplier"
            java.lang.String r1 = r6.getAttributeValue(r0, r1)
            if (r1 == 0) goto L3d
            java.lang.String r2 = " "
            java.lang.String[] r1 = com.google.android.exoplayer2.util.Util.split(r1, r2)
            int r2 = r1.length
            r3 = 2
            if (r2 != r3) goto L35
            r2 = 0
            r2 = r1[r2]
            int r2 = java.lang.Integer.parseInt(r2)
            float r2 = (float) r2
            r3 = 1
            r1 = r1[r3]
            int r1 = java.lang.Integer.parseInt(r1)
            float r1 = (float) r1
            float r2 = r2 / r1
            goto L3f
        L35:
            com.google.android.exoplayer2.text.SubtitleDecoderException r5 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r6 = "frameRateMultiplier doesn't have 2 parts"
            r5.<init>(r6)
            throw r5
        L3d:
            r2 = 1065353216(0x3f800000, float:1.0)
        L3f:
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate r1 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.DEFAULT_FRAME_AND_TICK_RATE
            int r3 = r1.subFrameRate
            java.lang.String r4 = "subFrameRate"
            java.lang.String r4 = r6.getAttributeValue(r0, r4)
            if (r4 == 0) goto L4f
            int r3 = java.lang.Integer.parseInt(r4)
        L4f:
            int r1 = r1.tickRate
            java.lang.String r4 = "tickRate"
            java.lang.String r6 = r6.getAttributeValue(r0, r4)
            if (r6 == 0) goto L5d
            int r1 = java.lang.Integer.parseInt(r6)
        L5d:
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate r6 = new com.google.android.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate
            float r5 = (float) r5
            float r5 = r5 * r2
            r6.<init>(r5, r3, r1)
            return r6
    }

    private java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlStyle> parseHeader(org.xmlpull.v1.XmlPullParser r6, java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlStyle> r7, com.google.android.exoplayer2.text.ttml.TtmlDecoder.CellResolution r8, com.google.android.exoplayer2.text.ttml.TtmlDecoder.TtsExtent r9, java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlRegion> r10, java.util.Map<java.lang.String, java.lang.String> r11) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
            r5 = this;
        L0:
            r6.next()
            java.lang.String r0 = "style"
            boolean r1 = com.google.android.exoplayer2.util.XmlPullParserUtil.isStartTag(r6, r0)
            if (r1 == 0) goto L3e
            java.lang.String r0 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r6, r0)
            com.google.android.exoplayer2.text.ttml.TtmlStyle r1 = new com.google.android.exoplayer2.text.ttml.TtmlStyle
            r1.<init>()
            com.google.android.exoplayer2.text.ttml.TtmlStyle r1 = r5.parseStyleAttributes(r6, r1)
            if (r0 == 0) goto L30
            java.lang.String[] r0 = r5.parseStyleIds(r0)
            int r2 = r0.length
            r3 = 0
        L20:
            if (r3 >= r2) goto L30
            r4 = r0[r3]
            java.lang.Object r4 = r7.get(r4)
            com.google.android.exoplayer2.text.ttml.TtmlStyle r4 = (com.google.android.exoplayer2.text.ttml.TtmlStyle) r4
            r1.chain(r4)
            int r3 = r3 + 1
            goto L20
        L30:
            java.lang.String r0 = r1.getId()
            if (r0 == 0) goto L5d
            java.lang.String r0 = r1.getId()
            r7.put(r0, r1)
            goto L5d
        L3e:
            java.lang.String r0 = "region"
            boolean r0 = com.google.android.exoplayer2.util.XmlPullParserUtil.isStartTag(r6, r0)
            if (r0 == 0) goto L52
            com.google.android.exoplayer2.text.ttml.TtmlRegion r0 = r5.parseRegionAttributes(r6, r8, r9)
            if (r0 == 0) goto L5d
            java.lang.String r1 = r0.f52582id
            r10.put(r1, r0)
            goto L5d
        L52:
            java.lang.String r0 = "metadata"
            boolean r0 = com.google.android.exoplayer2.util.XmlPullParserUtil.isStartTag(r6, r0)
            if (r0 == 0) goto L5d
            r5.parseMetadata(r6, r11)
        L5d:
            java.lang.String r0 = "head"
            boolean r0 = com.google.android.exoplayer2.util.XmlPullParserUtil.isEndTag(r6, r0)
            if (r0 == 0) goto L0
            return r7
    }

    private void parseMetadata(org.xmlpull.v1.XmlPullParser r2, java.util.Map<java.lang.String, java.lang.String> r3) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
            r1 = this;
        L0:
            r2.next()
            java.lang.String r1 = "image"
            boolean r1 = com.google.android.exoplayer2.util.XmlPullParserUtil.isStartTag(r2, r1)
            if (r1 == 0) goto L1a
            java.lang.String r1 = "id"
            java.lang.String r1 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r2, r1)
            if (r1 == 0) goto L1a
            java.lang.String r0 = r2.nextText()
            r3.put(r1, r0)
        L1a:
            java.lang.String r1 = "metadata"
            boolean r1 = com.google.android.exoplayer2.util.XmlPullParserUtil.isEndTag(r2, r1)
            if (r1 == 0) goto L0
            return
    }

    private com.google.android.exoplayer2.text.ttml.TtmlNode parseNode(org.xmlpull.v1.XmlPullParser r26, com.google.android.exoplayer2.text.ttml.TtmlNode r27, java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlRegion> r28, com.google.android.exoplayer2.text.ttml.TtmlDecoder.FrameAndTickRate r29) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            r3 = r29
            r4 = 1
            int r5 = r1.getAttributeCount()
            r6 = 0
            com.google.android.exoplayer2.text.ttml.TtmlStyle r12 = r0.parseStyleAttributes(r1, r6)
            java.lang.String r9 = ""
            r10 = 0
            r13 = r6
            r15 = r13
            r14 = r9
            r6 = r10
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r18 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r20 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L28:
            if (r6 >= r5) goto Le2
            java.lang.String r9 = r1.getAttributeName(r6)
            java.lang.String r11 = r1.getAttributeValue(r6)
            r9.getClass()
            r22 = -1
            int r23 = r9.hashCode()
            switch(r23) {
                case -934795532: goto L9a;
                case 99841: goto L89;
                case 100571: goto L78;
                case 93616297: goto L67;
                case 109780401: goto L56;
                case 1292595405: goto L45;
                default: goto L3e;
            }
        L3e:
            r23 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto Laa
        L45:
            r23 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.String r7 = "backgroundImage"
            boolean r7 = r9.equals(r7)
            if (r7 != 0) goto L53
            goto Laa
        L53:
            r22 = 5
            goto Laa
        L56:
            r23 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.String r7 = "style"
            boolean r7 = r9.equals(r7)
            if (r7 != 0) goto L64
            goto Laa
        L64:
            r22 = 4
            goto Laa
        L67:
            r23 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.String r7 = "begin"
            boolean r7 = r9.equals(r7)
            if (r7 != 0) goto L75
            goto Laa
        L75:
            r22 = 3
            goto Laa
        L78:
            r23 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.String r7 = "end"
            boolean r7 = r9.equals(r7)
            if (r7 != 0) goto L86
            goto Laa
        L86:
            r22 = 2
            goto Laa
        L89:
            r23 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.String r7 = "dur"
            boolean r7 = r9.equals(r7)
            if (r7 != 0) goto L97
            goto Laa
        L97:
            r22 = r4
            goto Laa
        L9a:
            r23 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.String r7 = "region"
            boolean r7 = r9.equals(r7)
            if (r7 != 0) goto La8
            goto Laa
        La8:
            r22 = r10
        Laa:
            switch(r22) {
                case 0: goto Ld6;
                case 1: goto Ld1;
                case 2: goto Lcc;
                case 3: goto Lc7;
                case 4: goto Lbe;
                case 5: goto Lae;
                default: goto Lad;
            }
        Lad:
            goto Lbb
        Lae:
            java.lang.String r7 = "#"
            boolean r7 = r11.startsWith(r7)
            if (r7 == 0) goto Lbb
            java.lang.String r7 = r11.substring(r4)
            r15 = r7
        Lbb:
            r7 = r28
            goto Ldf
        Lbe:
            java.lang.String[] r7 = r0.parseStyleIds(r11)
            int r8 = r7.length
            if (r8 <= 0) goto Lbb
            r13 = r7
            goto Lbb
        Lc7:
            long r16 = parseTimeExpression(r11, r3)
            goto Lbb
        Lcc:
            long r18 = parseTimeExpression(r11, r3)
            goto Lbb
        Ld1:
            long r20 = parseTimeExpression(r11, r3)
            goto Lbb
        Ld6:
            r7 = r28
            boolean r8 = r7.containsKey(r11)
            if (r8 == 0) goto Ldf
            r14 = r11
        Ldf:
            int r6 = r6 + r4
            goto L28
        Le2:
            r23 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r2 == 0) goto Lfb
            long r3 = r2.startTimeUs
            int r0 = (r3 > r23 ? 1 : (r3 == r23 ? 0 : -1))
            if (r0 == 0) goto Lfb
            int r0 = (r16 > r23 ? 1 : (r16 == r23 ? 0 : -1))
            if (r0 == 0) goto Lf5
            long r16 = r16 + r3
        Lf5:
            int r0 = (r18 > r23 ? 1 : (r18 == r23 ? 0 : -1))
            if (r0 == 0) goto Lfb
            long r18 = r18 + r3
        Lfb:
            r8 = r16
            int r0 = (r18 > r23 ? 1 : (r18 == r23 ? 0 : -1))
            if (r0 != 0) goto L107
            int r0 = (r20 > r23 ? 1 : (r20 == r23 ? 0 : -1))
            if (r0 == 0) goto L10a
            long r18 = r8 + r20
        L107:
            r10 = r18
            goto L113
        L10a:
            if (r2 == 0) goto L107
            long r2 = r2.endTimeUs
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L107
            r10 = r2
        L113:
            java.lang.String r7 = r1.getName()
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = com.google.android.exoplayer2.text.ttml.TtmlNode.buildNode(r7, r8, r10, r12, r13, r14, r15)
            return r0
    }

    private com.google.android.exoplayer2.text.ttml.TtmlRegion parseRegionAttributes(org.xmlpull.v1.XmlPullParser r18, com.google.android.exoplayer2.text.ttml.TtmlDecoder.CellResolution r19, com.google.android.exoplayer2.text.ttml.TtmlDecoder.TtsExtent r20) {
            r17 = this;
            r0 = r18
            r1 = r20
            java.lang.String r2 = "id"
            java.lang.String r4 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r0, r2)
            r2 = 0
            if (r4 != 0) goto Le
            return r2
        Le:
            java.lang.String r3 = "origin"
            java.lang.String r3 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r0, r3)
            java.lang.String r5 = "TtmlDecoder"
            if (r3 == 0) goto L14a
            java.util.regex.Pattern r6 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.PERCENTAGE_COORDINATES
            java.util.regex.Matcher r7 = r6.matcher(r3)
            java.util.regex.Pattern r8 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.PIXEL_COORDINATES
            java.util.regex.Matcher r9 = r8.matcher(r3)
            boolean r10 = r7.matches()
            java.lang.String r11 = "Ignoring region with missing tts:extent: "
            java.lang.String r12 = "Ignoring region with malformed origin: "
            r13 = 1120403456(0x42c80000, float:100.0)
            r14 = 2
            r15 = 1
            if (r10 == 0) goto L4d
            java.lang.String r9 = r7.group(r15)     // Catch: java.lang.NumberFormatException -> L45
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L45
            float r9 = r9 / r13
            java.lang.String r7 = r7.group(r14)     // Catch: java.lang.NumberFormatException -> L45
            float r7 = java.lang.Float.parseFloat(r7)     // Catch: java.lang.NumberFormatException -> L45
            float r7 = r7 / r13
            goto L7c
        L45:
            java.lang.String r0 = r12.concat(r3)
            com.google.android.exoplayer2.util.Log.w(r5, r0)
            return r2
        L4d:
            boolean r7 = r9.matches()
            if (r7 == 0) goto L140
            if (r1 != 0) goto L5d
            java.lang.String r0 = r11.concat(r3)
            com.google.android.exoplayer2.util.Log.w(r5, r0)
            return r2
        L5d:
            java.lang.String r7 = r9.group(r15)     // Catch: java.lang.NumberFormatException -> L138
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.NumberFormatException -> L138
            java.lang.String r9 = r9.group(r14)     // Catch: java.lang.NumberFormatException -> L138
            int r9 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L138
            float r7 = (float) r7     // Catch: java.lang.NumberFormatException -> L138
            int r10 = r1.width     // Catch: java.lang.NumberFormatException -> L138
            float r10 = (float) r10     // Catch: java.lang.NumberFormatException -> L138
            float r7 = r7 / r10
            float r9 = (float) r9     // Catch: java.lang.NumberFormatException -> L138
            int r10 = r1.height     // Catch: java.lang.NumberFormatException -> L138
            float r10 = (float) r10
            float r9 = r9 / r10
            r16 = r9
            r9 = r7
            r7 = r16
        L7c:
            java.lang.String r10 = "extent"
            java.lang.String r10 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r0, r10)
            if (r10 == 0) goto L132
            java.util.regex.Matcher r6 = r6.matcher(r10)
            java.util.regex.Matcher r8 = r8.matcher(r10)
            boolean r10 = r6.matches()
            java.lang.String r12 = "Ignoring region with malformed extent: "
            if (r10 == 0) goto Lb0
            java.lang.String r1 = r6.group(r15)     // Catch: java.lang.NumberFormatException -> La8
            float r1 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.NumberFormatException -> La8
            float r1 = r1 / r13
            java.lang.String r6 = r6.group(r14)     // Catch: java.lang.NumberFormatException -> La8
            float r2 = java.lang.Float.parseFloat(r6)     // Catch: java.lang.NumberFormatException -> La8
            float r2 = r2 / r13
        La6:
            r10 = r2
            goto Ldd
        La8:
            java.lang.String r0 = r12.concat(r3)
            com.google.android.exoplayer2.util.Log.w(r5, r0)
            return r2
        Lb0:
            boolean r6 = r8.matches()
            if (r6 == 0) goto L128
            if (r1 != 0) goto Lc0
            java.lang.String r0 = r11.concat(r3)
            com.google.android.exoplayer2.util.Log.w(r5, r0)
            return r2
        Lc0:
            java.lang.String r6 = r8.group(r15)     // Catch: java.lang.NumberFormatException -> L120
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.NumberFormatException -> L120
            java.lang.String r8 = r8.group(r14)     // Catch: java.lang.NumberFormatException -> L120
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.NumberFormatException -> L120
            float r6 = (float) r6     // Catch: java.lang.NumberFormatException -> L120
            int r10 = r1.width     // Catch: java.lang.NumberFormatException -> L120
            float r10 = (float) r10     // Catch: java.lang.NumberFormatException -> L120
            float r6 = r6 / r10
            float r8 = (float) r8     // Catch: java.lang.NumberFormatException -> L120
            int r1 = r1.height     // Catch: java.lang.NumberFormatException -> L120
            float r1 = (float) r1
            float r2 = r8 / r1
            r1 = r6
            goto La6
        Ldd:
            java.lang.String r2 = "displayAlign"
            java.lang.String r0 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r0, r2)
            if (r0 == 0) goto L10d
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r0)
            r0.getClass()
            java.lang.String r2 = "center"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L103
            java.lang.String r2 = "after"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto Lfd
            goto L10d
        Lfd:
            float r7 = r7 + r10
        Lfe:
            r0 = r19
            r6 = r7
            r8 = r14
            goto L10f
        L103:
            r0 = 1073741824(0x40000000, float:2.0)
            float r0 = r10 / r0
            float r7 = r7 + r0
            r0 = r19
            r6 = r7
            r8 = r15
            goto L10f
        L10d:
            r14 = 0
            goto Lfe
        L10f:
            int r0 = r0.rows
            float r0 = (float) r0
            r2 = 1065353216(0x3f800000, float:1.0)
            float r12 = r2 / r0
            com.google.android.exoplayer2.text.ttml.TtmlRegion r3 = new com.google.android.exoplayer2.text.ttml.TtmlRegion
            r7 = 0
            r11 = 1
            r5 = r9
            r9 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r3
        L120:
            java.lang.String r0 = r12.concat(r3)
            com.google.android.exoplayer2.util.Log.w(r5, r0)
            return r2
        L128:
            java.lang.String r0 = "Ignoring region with unsupported extent: "
            java.lang.String r0 = r0.concat(r3)
            com.google.android.exoplayer2.util.Log.w(r5, r0)
            return r2
        L132:
            java.lang.String r0 = "Ignoring region without an extent"
            com.google.android.exoplayer2.util.Log.w(r5, r0)
            return r2
        L138:
            java.lang.String r0 = r12.concat(r3)
            com.google.android.exoplayer2.util.Log.w(r5, r0)
            return r2
        L140:
            java.lang.String r0 = "Ignoring region with unsupported origin: "
            java.lang.String r0 = r0.concat(r3)
            com.google.android.exoplayer2.util.Log.w(r5, r0)
            return r2
        L14a:
            java.lang.String r0 = "Ignoring region without an origin"
            com.google.android.exoplayer2.util.Log.w(r5, r0)
            return r2
    }

    private com.google.android.exoplayer2.text.ttml.TtmlStyle parseStyleAttributes(org.xmlpull.v1.XmlPullParser r13, com.google.android.exoplayer2.text.ttml.TtmlStyle r14) {
            r12 = this;
            r0 = 4
            r1 = 3
            r2 = 2
            r3 = -1
            r4 = 1
            int r5 = r13.getAttributeCount()
            r6 = 0
            r7 = r6
        Lb:
            if (r7 >= r5) goto L1ee
            java.lang.String r8 = r13.getAttributeValue(r7)
            java.lang.String r9 = r13.getAttributeName(r7)
            r9.getClass()
            java.lang.String r10 = "TtmlDecoder"
            int r11 = r9.hashCode()
            switch(r11) {
                case -1550943582: goto L7e;
                case -1224696685: goto L73;
                case -1065511464: goto L68;
                case -879295043: goto L5d;
                case -734428249: goto L52;
                case 3355: goto L47;
                case 94842723: goto L3c;
                case 365601008: goto L31;
                case 1287124693: goto L24;
                default: goto L21;
            }
        L21:
            r9 = r3
            goto L88
        L24:
            java.lang.String r11 = "backgroundColor"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L2d
            goto L21
        L2d:
            r9 = 8
            goto L88
        L31:
            java.lang.String r11 = "fontSize"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L3a
            goto L21
        L3a:
            r9 = 7
            goto L88
        L3c:
            java.lang.String r11 = "color"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L45
            goto L21
        L45:
            r9 = 6
            goto L88
        L47:
            java.lang.String r11 = "id"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L50
            goto L21
        L50:
            r9 = 5
            goto L88
        L52:
            java.lang.String r11 = "fontWeight"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L5b
            goto L21
        L5b:
            r9 = r0
            goto L88
        L5d:
            java.lang.String r11 = "textDecoration"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L66
            goto L21
        L66:
            r9 = r1
            goto L88
        L68:
            java.lang.String r11 = "textAlign"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L71
            goto L21
        L71:
            r9 = r2
            goto L88
        L73:
            java.lang.String r11 = "fontFamily"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L7c
            goto L21
        L7c:
            r9 = r4
            goto L88
        L7e:
            java.lang.String r11 = "fontStyle"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L87
            goto L21
        L87:
            r9 = r6
        L88:
            switch(r9) {
                case 0: goto L1dd;
                case 1: goto L1d4;
                case 2: goto L153;
                case 3: goto Leb;
                case 4: goto Ldb;
                case 5: goto Lc5;
                case 6: goto Lb1;
                case 7: goto La1;
                case 8: goto L8d;
                default: goto L8b;
            }
        L8b:
            goto L1eb
        L8d:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            int r9 = com.google.android.exoplayer2.util.ColorParser.parseTtmlColor(r8)     // Catch: java.lang.IllegalArgumentException -> L9a
            r14.setBackgroundColor(r9)     // Catch: java.lang.IllegalArgumentException -> L9a
            goto L1eb
        L9a:
            java.lang.String r9 = "Failed parsing background value: "
            C3.C0993k.i(r9, r8, r10)
            goto L1eb
        La1:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Laa
            parseFontSize(r8, r14)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Laa
            goto L1eb
        Laa:
            java.lang.String r9 = "Failed parsing fontSize value: "
            C3.C0993k.i(r9, r8, r10)
            goto L1eb
        Lb1:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            int r9 = com.google.android.exoplayer2.util.ColorParser.parseTtmlColor(r8)     // Catch: java.lang.IllegalArgumentException -> Lbe
            r14.setFontColor(r9)     // Catch: java.lang.IllegalArgumentException -> Lbe
            goto L1eb
        Lbe:
            java.lang.String r9 = "Failed parsing color value: "
            C3.C0993k.i(r9, r8, r10)
            goto L1eb
        Lc5:
            java.lang.String r9 = "style"
            java.lang.String r10 = r13.getName()
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L1eb
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setId(r8)
            goto L1eb
        Ldb:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            java.lang.String r9 = "bold"
            boolean r8 = r9.equalsIgnoreCase(r8)
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setBold(r8)
            goto L1eb
        Leb:
            java.lang.String r8 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r8)
            r8.getClass()
            int r9 = r8.hashCode()
            switch(r9) {
                case -1461280213: goto L11c;
                case -1026963764: goto L111;
                case 913457136: goto L106;
                case 1679736913: goto Lfb;
                default: goto Lf9;
            }
        Lf9:
            r8 = r3
            goto L126
        Lfb:
            java.lang.String r9 = "linethrough"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L104
            goto Lf9
        L104:
            r8 = r1
            goto L126
        L106:
            java.lang.String r9 = "nolinethrough"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L10f
            goto Lf9
        L10f:
            r8 = r2
            goto L126
        L111:
            java.lang.String r9 = "underline"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L11a
            goto Lf9
        L11a:
            r8 = r4
            goto L126
        L11c:
            java.lang.String r9 = "nounderline"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L125
            goto Lf9
        L125:
            r8 = r6
        L126:
            switch(r8) {
                case 0: goto L149;
                case 1: goto L13f;
                case 2: goto L135;
                case 3: goto L12b;
                default: goto L129;
            }
        L129:
            goto L1eb
        L12b:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setLinethrough(r4)
            goto L1eb
        L135:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setLinethrough(r6)
            goto L1eb
        L13f:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setUnderline(r4)
            goto L1eb
        L149:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setUnderline(r6)
            goto L1eb
        L153:
            java.lang.String r8 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r8)
            r8.getClass()
            int r9 = r8.hashCode()
            switch(r9) {
                case -1364013995: goto L18f;
                case 100571: goto L184;
                case 3317767: goto L179;
                case 108511772: goto L16e;
                case 109757538: goto L163;
                default: goto L161;
            }
        L161:
            r8 = r3
            goto L199
        L163:
            java.lang.String r9 = "start"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L16c
            goto L161
        L16c:
            r8 = r0
            goto L199
        L16e:
            java.lang.String r9 = "right"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L177
            goto L161
        L177:
            r8 = r1
            goto L199
        L179:
            java.lang.String r9 = "left"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L182
            goto L161
        L182:
            r8 = r2
            goto L199
        L184:
            java.lang.String r9 = "end"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L18d
            goto L161
        L18d:
            r8 = r4
            goto L199
        L18f:
            java.lang.String r9 = "center"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L198
            goto L161
        L198:
            r8 = r6
        L199:
            switch(r8) {
                case 0: goto L1c9;
                case 1: goto L1be;
                case 2: goto L1b3;
                case 3: goto L1a8;
                case 4: goto L19d;
                default: goto L19c;
            }
        L19c:
            goto L1eb
        L19d:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            android.text.Layout$Alignment r8 = android.text.Layout.Alignment.ALIGN_NORMAL
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setTextAlign(r8)
            goto L1eb
        L1a8:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            android.text.Layout$Alignment r8 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setTextAlign(r8)
            goto L1eb
        L1b3:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            android.text.Layout$Alignment r8 = android.text.Layout.Alignment.ALIGN_NORMAL
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setTextAlign(r8)
            goto L1eb
        L1be:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            android.text.Layout$Alignment r8 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setTextAlign(r8)
            goto L1eb
        L1c9:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            android.text.Layout$Alignment r8 = android.text.Layout.Alignment.ALIGN_CENTER
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setTextAlign(r8)
            goto L1eb
        L1d4:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setFontFamily(r8)
            goto L1eb
        L1dd:
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            java.lang.String r9 = "italic"
            boolean r8 = r9.equalsIgnoreCase(r8)
            com.google.android.exoplayer2.text.ttml.TtmlStyle r14 = r14.setItalic(r8)
        L1eb:
            int r7 = r7 + r4
            goto Lb
        L1ee:
            return r14
    }

    private java.lang.String[] parseStyleIds(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = r1.trim()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Le
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            return r0
        Le:
            java.lang.String r1 = "\\s+"
            java.lang.String[] r0 = com.google.android.exoplayer2.util.Util.split(r0, r1)
            return r0
    }

    private static long parseTimeExpression(java.lang.String r13, com.google.android.exoplayer2.text.ttml.TtmlDecoder.FrameAndTickRate r14) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r0 = 4
            r1 = 3
            java.util.regex.Pattern r2 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.CLOCK_TIME
            java.util.regex.Matcher r2 = r2.matcher(r13)
            boolean r3 = r2.matches()
            r4 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L72
            java.lang.String r13 = r2.group(r7)
            long r7 = java.lang.Long.parseLong(r13)
            r9 = 3600(0xe10, double:1.7786E-320)
            long r7 = r7 * r9
            double r7 = (double) r7
            java.lang.String r13 = r2.group(r6)
            long r9 = java.lang.Long.parseLong(r13)
            r11 = 60
            long r9 = r9 * r11
            double r9 = (double) r9
            double r7 = r7 + r9
            java.lang.String r13 = r2.group(r1)
            long r9 = java.lang.Long.parseLong(r13)
            double r9 = (double) r9
            double r7 = r7 + r9
            java.lang.String r13 = r2.group(r0)
            r0 = 0
            if (r13 == 0) goto L45
            double r9 = java.lang.Double.parseDouble(r13)
            goto L46
        L45:
            r9 = r0
        L46:
            double r7 = r7 + r9
            r13 = 5
            java.lang.String r13 = r2.group(r13)
            if (r13 == 0) goto L58
            long r9 = java.lang.Long.parseLong(r13)
            float r13 = (float) r9
            float r3 = r14.effectiveFrameRate
            float r13 = r13 / r3
            double r9 = (double) r13
            goto L59
        L58:
            r9 = r0
        L59:
            double r7 = r7 + r9
            r13 = 6
            java.lang.String r13 = r2.group(r13)
            if (r13 == 0) goto L6e
            long r0 = java.lang.Long.parseLong(r13)
            double r0 = (double) r0
            int r13 = r14.subFrameRate
            double r2 = (double) r13
            double r0 = r0 / r2
            float r13 = r14.effectiveFrameRate
            double r13 = (double) r13
            double r0 = r0 / r13
        L6e:
            double r7 = r7 + r0
            double r7 = r7 * r4
            long r13 = (long) r7
            return r13
        L72:
            java.util.regex.Pattern r2 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.OFFSET_TIME
            java.util.regex.Matcher r2 = r2.matcher(r13)
            boolean r3 = r2.matches()
            if (r3 == 0) goto Leb
            java.lang.String r13 = r2.group(r7)
            double r8 = java.lang.Double.parseDouble(r13)
            java.lang.String r13 = r2.group(r6)
            r13.getClass()
            r2 = -1
            int r3 = r13.hashCode()
            switch(r3) {
                case 102: goto Lc1;
                case 104: goto Lb6;
                case 109: goto Lab;
                case 116: goto La0;
                case 3494: goto L97;
                default: goto L95;
            }
        L95:
            r0 = r2
            goto Lcb
        L97:
            java.lang.String r1 = "ms"
            boolean r13 = r13.equals(r1)
            if (r13 != 0) goto Lcb
            goto L95
        La0:
            java.lang.String r0 = "t"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto La9
            goto L95
        La9:
            r0 = r1
            goto Lcb
        Lab:
            java.lang.String r0 = "m"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto Lb4
            goto L95
        Lb4:
            r0 = r6
            goto Lcb
        Lb6:
            java.lang.String r0 = "h"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto Lbf
            goto L95
        Lbf:
            r0 = r7
            goto Lcb
        Lc1:
            java.lang.String r0 = "f"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto Lca
            goto L95
        Lca:
            r0 = 0
        Lcb:
            switch(r0) {
                case 0: goto Le4;
                case 1: goto Lde;
                case 2: goto Lda;
                case 3: goto Ld6;
                case 4: goto Lcf;
                default: goto Lce;
            }
        Lce:
            goto Le8
        Lcf:
            r13 = 4652007308841189376(0x408f400000000000, double:1000.0)
        Ld4:
            double r8 = r8 / r13
            goto Le8
        Ld6:
            int r13 = r14.tickRate
            double r13 = (double) r13
            goto Ld4
        Lda:
            r13 = 4633641066610819072(0x404e000000000000, double:60.0)
        Ldc:
            double r8 = r8 * r13
            goto Le8
        Lde:
            r13 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            goto Ldc
        Le4:
            float r13 = r14.effectiveFrameRate
            double r13 = (double) r13
            goto Ld4
        Le8:
            double r8 = r8 * r4
            long r13 = (long) r8
            return r13
        Leb:
            com.google.android.exoplayer2.text.SubtitleDecoderException r14 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r0 = "Malformed time expression: "
            java.lang.String r13 = A.b.e(r0, r13)
            r14.<init>(r13)
            throw r14
    }

    private com.google.android.exoplayer2.text.ttml.TtmlDecoder.TtsExtent parseTtsExtent(org.xmlpull.v1.XmlPullParser r5) {
            r4 = this;
            java.lang.String r4 = "extent"
            java.lang.String r4 = com.google.android.exoplayer2.util.XmlPullParserUtil.getAttributeValue(r5, r4)
            r5 = 0
            if (r4 != 0) goto La
            return r5
        La:
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.PIXEL_COORDINATES
            java.util.regex.Matcher r0 = r0.matcher(r4)
            boolean r1 = r0.matches()
            java.lang.String r2 = "TtmlDecoder"
            if (r1 != 0) goto L22
            java.lang.String r0 = "Ignoring non-pixel tts extent: "
            java.lang.String r4 = r0.concat(r4)
            com.google.android.exoplayer2.util.Log.w(r2, r4)
            return r5
        L22:
            r1 = 1
            java.lang.String r1 = r0.group(r1)     // Catch: java.lang.NumberFormatException -> L3a
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L3a
            r3 = 2
            java.lang.String r0 = r0.group(r3)     // Catch: java.lang.NumberFormatException -> L3a
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L3a
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$TtsExtent r3 = new com.google.android.exoplayer2.text.ttml.TtmlDecoder$TtsExtent     // Catch: java.lang.NumberFormatException -> L3a
            r3.<init>(r1, r0)     // Catch: java.lang.NumberFormatException -> L3a
            return r3
        L3a:
            java.lang.String r0 = "Ignoring malformed tts extent: "
            java.lang.String r4 = r0.concat(r4)
            com.google.android.exoplayer2.util.Log.w(r2, r4)
            return r5
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    public com.google.android.exoplayer2.text.Subtitle decode(byte[] r18, int r19, int r20, boolean r21) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r17 = this;
            r1 = r17
            org.xmlpull.v1.XmlPullParserFactory r0 = r1.xmlParserFactory     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            org.xmlpull.v1.XmlPullParser r2 = r0.newPullParser()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r3.<init>()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.util.HashMap r6 = new java.util.HashMap     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r6.<init>()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.util.HashMap r7 = new java.util.HashMap     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r7.<init>()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.lang.String r0 = ""
            com.google.android.exoplayer2.text.ttml.TtmlRegion r4 = new com.google.android.exoplayer2.text.ttml.TtmlRegion     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r5 = 0
            r4.<init>(r5)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r6.put(r0, r4)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r4 = 0
            r8 = r18
            r9 = r20
            r0.<init>(r8, r4, r9)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r2.setInput(r0, r5)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.util.ArrayDeque r8 = new java.util.ArrayDeque     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r8.<init>()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            int r0 = r2.getEventType()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate r9 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.DEFAULT_FRAME_AND_TICK_RATE     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution r10 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.DEFAULT_CELL_RESOLUTION     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r11 = r9
            r9 = r4
            r4 = r11
            r11 = r10
            r10 = r5
        L41:
            r12 = 1
            if (r0 == r12) goto Lf4
            java.lang.Object r12 = r8.peek()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            com.google.android.exoplayer2.text.ttml.TtmlNode r12 = (com.google.android.exoplayer2.text.ttml.TtmlNode) r12     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r14 = 2
            if (r9 != 0) goto Le1
            java.lang.String r15 = r2.getName()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.lang.String r13 = "tt"
            if (r0 != r14) goto Lb6
            boolean r0 = r13.equals(r15)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            if (r0 == 0) goto L69
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate r4 = r1.parseFrameAndTickRates(r2)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution r0 = com.google.android.exoplayer2.text.ttml.TtmlDecoder.DEFAULT_CELL_RESOLUTION     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$CellResolution r11 = r1.parseCellResolution(r2, r0)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            com.google.android.exoplayer2.text.ttml.TtmlDecoder$TtsExtent r5 = r1.parseTtsExtent(r2)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
        L69:
            r16 = r11
            r11 = r4
            r4 = r16
            boolean r0 = isSupportedTag(r15)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.lang.String r13 = "TtmlDecoder"
            if (r0 != 0) goto L96
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r0.<init>()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.lang.String r12 = "Ignoring unsupported tag: "
            r0.append(r12)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.lang.String r12 = r2.getName()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r0.append(r12)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            com.google.android.exoplayer2.util.Log.i(r13, r0)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
        L8e:
            int r9 = r9 + 1
        L90:
            r16 = r11
            r11 = r4
            r4 = r16
            goto Leb
        L96:
            java.lang.String r0 = "head"
            boolean r0 = r0.equals(r15)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            if (r0 == 0) goto La2
            r1.parseHeader(r2, r3, r4, r5, r6, r7)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            goto L90
        La2:
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = r1.parseNode(r2, r12, r6, r11)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Laf java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r8.push(r0)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Laf java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            if (r12 == 0) goto L90
            r12.addChild(r0)     // Catch: com.google.android.exoplayer2.text.SubtitleDecoderException -> Laf java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            goto L90
        Laf:
            r0 = move-exception
            java.lang.String r12 = "Suppressing parser error"
            com.google.android.exoplayer2.util.Log.w(r13, r12, r0)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            goto L8e
        Lb6:
            r14 = 4
            if (r0 != r14) goto Lc5
            java.lang.String r0 = r2.getText()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = com.google.android.exoplayer2.text.ttml.TtmlNode.buildTextNode(r0)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r12.addChild(r0)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            goto Leb
        Lc5:
            r12 = 3
            if (r0 != r12) goto Leb
            java.lang.String r0 = r2.getName()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            boolean r0 = r0.equals(r13)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            if (r0 == 0) goto Ldd
            com.google.android.exoplayer2.text.ttml.TtmlSubtitle r10 = new com.google.android.exoplayer2.text.ttml.TtmlSubtitle     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            java.lang.Object r0 = r8.peek()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = (com.google.android.exoplayer2.text.ttml.TtmlNode) r0     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            r10.<init>(r0, r3, r6, r7)     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
        Ldd:
            r8.pop()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            goto Leb
        Le1:
            if (r0 != r14) goto Le6
            int r9 = r9 + 1
            goto Leb
        Le6:
            r12 = 3
            if (r0 != r12) goto Leb
            int r9 = r9 + (-1)
        Leb:
            r2.next()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            int r0 = r2.getEventType()     // Catch: java.io.IOException -> Lf5 org.xmlpull.v1.XmlPullParserException -> Lfe
            goto L41
        Lf4:
            return r10
        Lf5:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unexpected error when reading input."
            r1.<init>(r2, r0)
            throw r1
        Lfe:
            r0 = move-exception
            com.google.android.exoplayer2.text.SubtitleDecoderException r1 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r2 = "Unable to decode source"
            r1.<init>(r2, r0)
            throw r1
    }
}
