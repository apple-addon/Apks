package com.google.android.exoplayer2.text.ttml;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class TtmlNode {
    public static final java.lang.String ANONYMOUS_REGION_ID = "";
    public static final java.lang.String ATTR_ID = "id";
    public static final java.lang.String ATTR_TTS_BACKGROUND_COLOR = "backgroundColor";
    public static final java.lang.String ATTR_TTS_COLOR = "color";
    public static final java.lang.String ATTR_TTS_DISPLAY_ALIGN = "displayAlign";
    public static final java.lang.String ATTR_TTS_EXTENT = "extent";
    public static final java.lang.String ATTR_TTS_FONT_FAMILY = "fontFamily";
    public static final java.lang.String ATTR_TTS_FONT_SIZE = "fontSize";
    public static final java.lang.String ATTR_TTS_FONT_STYLE = "fontStyle";
    public static final java.lang.String ATTR_TTS_FONT_WEIGHT = "fontWeight";
    public static final java.lang.String ATTR_TTS_ORIGIN = "origin";
    public static final java.lang.String ATTR_TTS_TEXT_ALIGN = "textAlign";
    public static final java.lang.String ATTR_TTS_TEXT_DECORATION = "textDecoration";
    public static final java.lang.String BOLD = "bold";
    public static final java.lang.String CENTER = "center";
    public static final java.lang.String END = "end";
    public static final java.lang.String ITALIC = "italic";
    public static final java.lang.String LEFT = "left";
    public static final java.lang.String LINETHROUGH = "linethrough";
    public static final java.lang.String NO_LINETHROUGH = "nolinethrough";
    public static final java.lang.String NO_UNDERLINE = "nounderline";
    public static final java.lang.String RIGHT = "right";
    public static final java.lang.String START = "start";
    public static final java.lang.String TAG_BODY = "body";
    public static final java.lang.String TAG_BR = "br";
    public static final java.lang.String TAG_DATA = "data";
    public static final java.lang.String TAG_DIV = "div";
    public static final java.lang.String TAG_HEAD = "head";
    public static final java.lang.String TAG_IMAGE = "image";
    public static final java.lang.String TAG_INFORMATION = "information";
    public static final java.lang.String TAG_LAYOUT = "layout";
    public static final java.lang.String TAG_METADATA = "metadata";
    public static final java.lang.String TAG_P = "p";
    public static final java.lang.String TAG_REGION = "region";
    public static final java.lang.String TAG_SPAN = "span";
    public static final java.lang.String TAG_STYLE = "style";
    public static final java.lang.String TAG_STYLING = "styling";
    public static final java.lang.String TAG_TT = "tt";
    public static final java.lang.String UNDERLINE = "underline";
    private java.util.List<com.google.android.exoplayer2.text.ttml.TtmlNode> children;
    public final long endTimeUs;
    public final java.lang.String imageId;
    public final boolean isTextNode;
    private final java.util.HashMap<java.lang.String, java.lang.Integer> nodeEndsByRegion;
    private final java.util.HashMap<java.lang.String, java.lang.Integer> nodeStartsByRegion;
    public final java.lang.String regionId;
    public final long startTimeUs;
    public final com.google.android.exoplayer2.text.ttml.TtmlStyle style;
    private final java.lang.String[] styleIds;
    public final java.lang.String tag;
    public final java.lang.String text;

    private TtmlNode(java.lang.String r1, java.lang.String r2, long r3, long r5, com.google.android.exoplayer2.text.ttml.TtmlStyle r7, java.lang.String[] r8, java.lang.String r9, java.lang.String r10) {
            r0 = this;
            r0.<init>()
            r0.tag = r1
            r0.text = r2
            r0.imageId = r10
            r0.style = r7
            r0.styleIds = r8
            if (r2 == 0) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            r0.isTextNode = r1
            r0.startTimeUs = r3
            r0.endTimeUs = r5
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r9)
            java.lang.String r1 = (java.lang.String) r1
            r0.regionId = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.nodeStartsByRegion = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.nodeEndsByRegion = r1
            return
    }

    private void applyStyleToOutput(java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlStyle> r2, android.text.SpannableStringBuilder r3, int r4, int r5) {
            r1 = this;
            com.google.android.exoplayer2.text.ttml.TtmlStyle r0 = r1.style
            java.lang.String[] r1 = r1.styleIds
            com.google.android.exoplayer2.text.ttml.TtmlStyle r1 = com.google.android.exoplayer2.text.ttml.TtmlRenderUtil.resolveStyle(r0, r1, r2)
            if (r1 == 0) goto Ld
            com.google.android.exoplayer2.text.ttml.TtmlRenderUtil.applyStylesToSpan(r3, r4, r5, r1)
        Ld:
            return
    }

    public static com.google.android.exoplayer2.text.ttml.TtmlNode buildNode(java.lang.String r11, long r12, long r14, com.google.android.exoplayer2.text.ttml.TtmlStyle r16, java.lang.String[] r17, java.lang.String r18, java.lang.String r19) {
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = new com.google.android.exoplayer2.text.ttml.TtmlNode
            r2 = 0
            r1 = r11
            r3 = r12
            r5 = r14
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10)
            return r0
    }

    public static com.google.android.exoplayer2.text.ttml.TtmlNode buildTextNode(java.lang.String r11) {
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = new com.google.android.exoplayer2.text.ttml.TtmlNode
            java.lang.String r2 = com.google.android.exoplayer2.text.ttml.TtmlRenderUtil.applyTextElementSpacePolicy(r11)
            java.lang.String r9 = ""
            r10 = 0
            r1 = 0
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = 0
            r8 = 0
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10)
            return r0
    }

    private android.text.SpannableStringBuilder cleanUpText(android.text.SpannableStringBuilder r7) {
            r6 = this;
            int r6 = r7.length()
            r0 = 0
            r1 = r0
        L6:
            r2 = 32
            if (r1 >= r6) goto L2e
            char r3 = r7.charAt(r1)
            if (r3 != r2) goto L2b
            int r3 = r1 + 1
            r4 = r3
        L13:
            int r5 = r7.length()
            if (r4 >= r5) goto L22
            char r5 = r7.charAt(r4)
            if (r5 != r2) goto L22
            int r4 = r4 + 1
            goto L13
        L22:
            int r4 = r4 - r3
            if (r4 <= 0) goto L2b
            int r2 = r1 + r4
            r7.delete(r1, r2)
            int r6 = r6 - r4
        L2b:
            int r1 = r1 + 1
            goto L6
        L2e:
            if (r6 <= 0) goto L3c
            char r1 = r7.charAt(r0)
            if (r1 != r2) goto L3c
            r1 = 1
            r7.delete(r0, r1)
            int r6 = r6 + (-1)
        L3c:
            r1 = r0
        L3d:
            int r3 = r6 + (-1)
            r4 = 10
            if (r1 >= r3) goto L5b
            char r3 = r7.charAt(r1)
            if (r3 != r4) goto L58
            int r3 = r1 + 1
            char r4 = r7.charAt(r3)
            if (r4 != r2) goto L58
            int r4 = r1 + 2
            r7.delete(r3, r4)
            int r6 = r6 + (-1)
        L58:
            int r1 = r1 + 1
            goto L3d
        L5b:
            if (r6 <= 0) goto L68
            char r1 = r7.charAt(r3)
            if (r1 != r2) goto L68
            r7.delete(r3, r6)
            int r6 = r6 + (-1)
        L68:
            int r1 = r6 + (-1)
            if (r0 >= r1) goto L82
            char r1 = r7.charAt(r0)
            if (r1 != r2) goto L7f
            int r1 = r0 + 1
            char r3 = r7.charAt(r1)
            if (r3 != r4) goto L7f
            r7.delete(r0, r1)
            int r6 = r6 + (-1)
        L7f:
            int r0 = r0 + 1
            goto L68
        L82:
            if (r6 <= 0) goto L8d
            char r0 = r7.charAt(r1)
            if (r0 != r4) goto L8d
            r7.delete(r1, r6)
        L8d:
            return r7
    }

    private void getEventTimes(java.util.TreeSet<java.lang.Long> r7, boolean r8) {
            r6 = this;
            java.lang.String r0 = "p"
            java.lang.String r1 = r6.tag
            boolean r0 = r0.equals(r1)
            java.lang.String r1 = "div"
            java.lang.String r2 = r6.tag
            boolean r1 = r1.equals(r2)
            if (r8 != 0) goto L1a
            if (r0 != 0) goto L1a
            if (r1 == 0) goto L39
            java.lang.String r1 = r6.imageId
            if (r1 == 0) goto L39
        L1a:
            long r1 = r6.startTimeUs
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L2c
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r7.add(r1)
        L2c:
            long r1 = r6.endTimeUs
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L39
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r7.add(r1)
        L39:
            java.util.List<com.google.android.exoplayer2.text.ttml.TtmlNode> r1 = r6.children
            if (r1 != 0) goto L3e
            goto L5e
        L3e:
            r1 = 0
            r2 = r1
        L40:
            java.util.List<com.google.android.exoplayer2.text.ttml.TtmlNode> r3 = r6.children
            int r3 = r3.size()
            if (r2 >= r3) goto L5e
            java.util.List<com.google.android.exoplayer2.text.ttml.TtmlNode> r3 = r6.children
            java.lang.Object r3 = r3.get(r2)
            com.google.android.exoplayer2.text.ttml.TtmlNode r3 = (com.google.android.exoplayer2.text.ttml.TtmlNode) r3
            if (r8 != 0) goto L57
            if (r0 == 0) goto L55
            goto L57
        L55:
            r4 = r1
            goto L58
        L57:
            r4 = 1
        L58:
            r3.getEventTimes(r7, r4)
            int r2 = r2 + 1
            goto L40
        L5e:
            return
    }

    private static android.text.SpannableStringBuilder getRegionOutput(java.lang.String r1, java.util.Map<java.lang.String, android.text.SpannableStringBuilder> r2) {
            boolean r0 = r2.containsKey(r1)
            if (r0 != 0) goto Le
            android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
            r0.<init>()
            r2.put(r1, r0)
        Le:
            java.lang.Object r1 = r2.get(r1)
            android.text.SpannableStringBuilder r1 = (android.text.SpannableStringBuilder) r1
            return r1
    }

    private void traverseForImage(long r3, java.lang.String r5, java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r6) {
            r2 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = r2.regionId
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            java.lang.String r5 = r2.regionId
        Ld:
            boolean r0 = r2.isActive(r3)
            if (r0 == 0) goto L2c
            java.lang.String r0 = "div"
            java.lang.String r1 = r2.tag
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2c
            java.lang.String r0 = r2.imageId
            if (r0 == 0) goto L2c
            android.util.Pair r3 = new android.util.Pair
            java.lang.String r2 = r2.imageId
            r3.<init>(r5, r2)
            r6.add(r3)
            return
        L2c:
            r0 = 0
        L2d:
            int r1 = r2.getChildCount()
            if (r0 >= r1) goto L3d
            com.google.android.exoplayer2.text.ttml.TtmlNode r1 = r2.getChild(r0)
            r1.traverseForImage(r3, r5, r6)
            int r0 = r0 + 1
            goto L2d
        L3d:
            return
    }

    private void traverseForStyle(long r6, java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlStyle> r8, java.util.Map<java.lang.String, android.text.SpannableStringBuilder> r9) {
            r5 = this;
            boolean r0 = r5.isActive(r6)
            if (r0 != 0) goto L7
            goto L5e
        L7:
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r5.nodeEndsByRegion
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L4e
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.util.HashMap<java.lang.String, java.lang.Integer> r4 = r5.nodeStartsByRegion
            boolean r4 = r4.containsKey(r3)
            if (r4 == 0) goto L38
            java.util.HashMap<java.lang.String, java.lang.Integer> r2 = r5.nodeStartsByRegion
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
        L38:
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r2 == r1) goto L11
            java.lang.Object r3 = r9.get(r3)
            android.text.SpannableStringBuilder r3 = (android.text.SpannableStringBuilder) r3
            r5.applyStyleToOutput(r8, r3, r2, r1)
            goto L11
        L4e:
            int r0 = r5.getChildCount()
            if (r2 >= r0) goto L5e
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = r5.getChild(r2)
            r0.traverseForStyle(r6, r8, r9)
            int r2 = r2 + 1
            goto L4e
        L5e:
            return
    }

    private void traverseForText(long r9, boolean r11, java.lang.String r12, java.util.Map<java.lang.String, android.text.SpannableStringBuilder> r13) {
            r8 = this;
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r8.nodeStartsByRegion
            r0.clear()
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r8.nodeEndsByRegion
            r0.clear()
            java.lang.String r0 = "metadata"
            java.lang.String r1 = r8.tag
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L16
            goto Le0
        L16:
            java.lang.String r0 = ""
            java.lang.String r1 = r8.regionId
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L22
        L20:
            r4 = r12
            goto L25
        L22:
            java.lang.String r12 = r8.regionId
            goto L20
        L25:
            boolean r12 = r8.isTextNode
            if (r12 == 0) goto L35
            if (r11 == 0) goto L35
            android.text.SpannableStringBuilder r9 = getRegionOutput(r4, r13)
            java.lang.String r8 = r8.text
            r9.append(r8)
            return
        L35:
            java.lang.String r12 = "br"
            java.lang.String r0 = r8.tag
            boolean r12 = r12.equals(r0)
            if (r12 == 0) goto L4b
            if (r11 == 0) goto L4b
            android.text.SpannableStringBuilder r8 = getRegionOutput(r4, r13)
            r9 = 10
            r8.append(r9)
            return
        L4b:
            boolean r12 = r8.isActive(r9)
            if (r12 == 0) goto Le0
            java.util.Set r12 = r13.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L59:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r12.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = r8.nodeStartsByRegion
            java.lang.Object r2 = r0.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.getValue()
            android.text.SpannableStringBuilder r0 = (android.text.SpannableStringBuilder) r0
            int r0 = r0.length()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r2, r0)
            goto L59
        L7f:
            java.lang.String r12 = "p"
            java.lang.String r0 = r8.tag
            boolean r12 = r12.equals(r0)
            r6 = 0
            r7 = r6
        L89:
            int r0 = r8.getChildCount()
            if (r7 >= r0) goto La8
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = r8.getChild(r7)
            if (r11 != 0) goto L9c
            if (r12 == 0) goto L98
            goto L9c
        L98:
            r3 = r6
            r1 = r9
            r5 = r13
            goto La0
        L9c:
            r1 = 1
            r3 = r1
            r5 = r13
            r1 = r9
        La0:
            r0.traverseForText(r1, r3, r4, r5)
            int r7 = r7 + 1
            r9 = r1
            r13 = r5
            goto L89
        La8:
            r5 = r13
            if (r12 == 0) goto Lb2
            android.text.SpannableStringBuilder r9 = getRegionOutput(r4, r5)
            com.google.android.exoplayer2.text.ttml.TtmlRenderUtil.endParagraph(r9)
        Lb2:
            java.util.Set r9 = r5.entrySet()
            java.util.Iterator r9 = r9.iterator()
        Lba:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Le0
            java.lang.Object r10 = r9.next()
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            java.util.HashMap<java.lang.String, java.lang.Integer> r11 = r8.nodeEndsByRegion
            java.lang.Object r12 = r10.getKey()
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r10 = r10.getValue()
            android.text.SpannableStringBuilder r10 = (android.text.SpannableStringBuilder) r10
            int r10 = r10.length()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r11.put(r12, r10)
            goto Lba
        Le0:
            return
    }

    public void addChild(com.google.android.exoplayer2.text.ttml.TtmlNode r2) {
            r1 = this;
            java.util.List<com.google.android.exoplayer2.text.ttml.TtmlNode> r0 = r1.children
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.children = r0
        Lb:
            java.util.List<com.google.android.exoplayer2.text.ttml.TtmlNode> r1 = r1.children
            r1.add(r2)
            return
    }

    public com.google.android.exoplayer2.text.ttml.TtmlNode getChild(int r1) {
            r0 = this;
            java.util.List<com.google.android.exoplayer2.text.ttml.TtmlNode> r0 = r0.children
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.text.ttml.TtmlNode r0 = (com.google.android.exoplayer2.text.ttml.TtmlNode) r0
            return r0
        Lb:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            r0.<init>()
            throw r0
    }

    public int getChildCount() {
            r0 = this;
            java.util.List<com.google.android.exoplayer2.text.ttml.TtmlNode> r0 = r0.children
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.size()
            return r0
    }

    public java.util.List<com.google.android.exoplayer2.text.Cue> getCues(long r19, java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlStyle> r21, java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ttml.TtmlRegion> r22, java.util.Map<java.lang.String, java.lang.String> r23) {
            r18 = this;
            r0 = r18
            r1 = r19
            r6 = r22
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.String r3 = r0.regionId
            r0.traverseForImage(r1, r3, r7)
            java.util.TreeMap r5 = new java.util.TreeMap
            r5.<init>()
            r3 = 0
            java.lang.String r4 = r0.regionId
            r0.traverseForText(r1, r3, r4, r5)
            r3 = r21
            r0.traverseForStyle(r1, r3, r5)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r7.iterator()
        L29:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L6c
            java.lang.Object r3 = r2.next()
            android.util.Pair r3 = (android.util.Pair) r3
            java.lang.Object r4 = r3.second
            r7 = r23
            java.lang.Object r4 = r7.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L42
            goto L29
        L42:
            r8 = 0
            byte[] r4 = android.util.Base64.decode(r4, r8)
            int r9 = r4.length
            android.graphics.Bitmap r11 = android.graphics.BitmapFactory.decodeByteArray(r4, r8, r9)
            java.lang.Object r3 = r3.first
            java.lang.Object r3 = r6.get(r3)
            com.google.android.exoplayer2.text.ttml.TtmlRegion r3 = (com.google.android.exoplayer2.text.ttml.TtmlRegion) r3
            com.google.android.exoplayer2.text.Cue r10 = new com.google.android.exoplayer2.text.Cue
            float r12 = r3.position
            float r14 = r3.line
            int r15 = r3.lineAnchor
            float r4 = r3.width
            float r3 = r3.height
            r13 = 0
            r17 = r3
            r16 = r4
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            r1.add(r10)
            goto L29
        L6c:
            java.util.Set r2 = r5.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L74:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lb2
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Object r4 = r6.get(r4)
            com.google.android.exoplayer2.text.ttml.TtmlRegion r4 = (com.google.android.exoplayer2.text.ttml.TtmlRegion) r4
            com.google.android.exoplayer2.text.Cue r7 = new com.google.android.exoplayer2.text.Cue
            java.lang.Object r3 = r3.getValue()
            android.text.SpannableStringBuilder r3 = (android.text.SpannableStringBuilder) r3
            android.text.SpannableStringBuilder r8 = r0.cleanUpText(r3)
            float r10 = r4.line
            int r11 = r4.lineType
            int r12 = r4.lineAnchor
            float r13 = r4.position
            float r15 = r4.width
            int r3 = r4.textSizeType
            float r4 = r4.textSize
            r9 = 0
            r14 = -2147483648(0xffffffff80000000, float:-0.0)
            r16 = r3
            r17 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r1.add(r7)
            goto L74
        Lb2:
            return r1
    }

    public long[] getEventTimesUs() {
            r5 = this;
            java.util.TreeSet r0 = new java.util.TreeSet
            r0.<init>()
            r1 = 0
            r5.getEventTimes(r0, r1)
            int r5 = r0.size()
            long[] r5 = new long[r5]
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L29
            java.lang.Object r2 = r0.next()
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            int r4 = r1 + 1
            r5[r1] = r2
            r1 = r4
            goto L13
        L29:
            return r5
    }

    public java.lang.String[] getStyleIds() {
            r0 = this;
            java.lang.String[] r0 = r0.styleIds
            return r0
    }

    public boolean isActive(long r7) {
            r6 = this;
            long r0 = r6.startTimeUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L11
            long r4 = r6.endTimeUs
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L2f
        L11:
            int r4 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r4 > 0) goto L1b
            long r4 = r6.endTimeUs
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L2f
        L1b:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L25
            long r2 = r6.endTimeUs
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 < 0) goto L2f
        L25:
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 > 0) goto L31
            long r0 = r6.endTimeUs
            int r6 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r6 >= 0) goto L31
        L2f:
            r6 = 1
            return r6
        L31:
            r6 = 0
            return r6
    }
}
