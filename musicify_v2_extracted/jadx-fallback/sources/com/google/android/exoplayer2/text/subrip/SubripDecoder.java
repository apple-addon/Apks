package com.google.android.exoplayer2.text.subrip;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SubripDecoder extends com.google.android.exoplayer2.text.SimpleSubtitleDecoder {
    private static final java.lang.String ALIGN_BOTTOM_LEFT = "{\\an1}";
    private static final java.lang.String ALIGN_BOTTOM_MID = "{\\an2}";
    private static final java.lang.String ALIGN_BOTTOM_RIGHT = "{\\an3}";
    private static final java.lang.String ALIGN_MID_LEFT = "{\\an4}";
    private static final java.lang.String ALIGN_MID_MID = "{\\an5}";
    private static final java.lang.String ALIGN_MID_RIGHT = "{\\an6}";
    private static final java.lang.String ALIGN_TOP_LEFT = "{\\an7}";
    private static final java.lang.String ALIGN_TOP_MID = "{\\an8}";
    private static final java.lang.String ALIGN_TOP_RIGHT = "{\\an9}";
    private static final float END_FRACTION = 0.92f;
    private static final float MID_FRACTION = 0.5f;
    private static final float START_FRACTION = 0.08f;
    private static final java.lang.String SUBRIP_ALIGNMENT_TAG = "\\{\\\\an[1-9]\\}";
    private static final java.util.regex.Pattern SUBRIP_TAG_PATTERN = null;
    private static final java.lang.String SUBRIP_TIMECODE = "(?:(\\d+):)?(\\d+):(\\d+),(\\d+)";
    private static final java.util.regex.Pattern SUBRIP_TIMING_LINE = null;
    private static final java.lang.String TAG = "SubripDecoder";
    private final java.util.ArrayList<java.lang.String> tags;
    private final java.lang.StringBuilder textBuilder;

    static {
            java.lang.String r0 = "\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.subrip.SubripDecoder.SUBRIP_TIMING_LINE = r0
            java.lang.String r0 = "\\{\\\\.*?\\}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.subrip.SubripDecoder.SUBRIP_TAG_PATTERN = r0
            return
    }

    public SubripDecoder() {
            r1 = this;
            java.lang.String r0 = "SubripDecoder"
            r1.<init>(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1.textBuilder = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.tags = r0
            return
    }

    private com.google.android.exoplayer2.text.Cue buildCue(android.text.Spanned r18, java.lang.String r19) {
            r17 = this;
            r0 = r19
            if (r0 != 0) goto Lc
            com.google.android.exoplayer2.text.Cue r0 = new com.google.android.exoplayer2.text.Cue
            r2 = r18
            r0.<init>(r2)
            return r0
        Lc:
            r2 = r18
            int r1 = r0.hashCode()
            java.lang.String r3 = "{\\an1}"
            java.lang.String r5 = "{\\an2}"
            java.lang.String r6 = "{\\an3}"
            java.lang.String r7 = "{\\an4}"
            java.lang.String r9 = "{\\an5}"
            java.lang.String r10 = "{\\an6}"
            java.lang.String r11 = "{\\an7}"
            java.lang.String r13 = "{\\an8}"
            java.lang.String r14 = "{\\an9}"
            r16 = 0
            r4 = 3
            r8 = 4
            r15 = 1
            r12 = 2
            switch(r1) {
                case -685620710: goto L6f;
                case -685620679: goto L67;
                case -685620648: goto L5f;
                case -685620617: goto L57;
                case -685620586: goto L4f;
                case -685620555: goto L47;
                case -685620524: goto L3f;
                case -685620493: goto L36;
                case -685620462: goto L2e;
                default: goto L2d;
            }
        L2d:
            goto L78
        L2e:
            boolean r1 = r0.equals(r14)
            if (r1 == 0) goto L78
            r1 = 5
            goto L79
        L36:
            boolean r1 = r0.equals(r13)
            if (r1 == 0) goto L78
            r1 = 8
            goto L79
        L3f:
            boolean r1 = r0.equals(r11)
            if (r1 == 0) goto L78
            r1 = r12
            goto L79
        L47:
            boolean r1 = r0.equals(r10)
            if (r1 == 0) goto L78
            r1 = r8
            goto L79
        L4f:
            boolean r1 = r0.equals(r9)
            if (r1 == 0) goto L78
            r1 = 7
            goto L79
        L57:
            boolean r1 = r0.equals(r7)
            if (r1 == 0) goto L78
            r1 = r15
            goto L79
        L5f:
            boolean r1 = r0.equals(r6)
            if (r1 == 0) goto L78
            r1 = r4
            goto L79
        L67:
            boolean r1 = r0.equals(r5)
            if (r1 == 0) goto L78
            r1 = 6
            goto L79
        L6f:
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L78
            r1 = r16
            goto L79
        L78:
            r1 = -1
        L79:
            if (r1 == 0) goto L8a
            if (r1 == r15) goto L8a
            if (r1 == r12) goto L8a
            if (r1 == r4) goto L88
            if (r1 == r8) goto L88
            r8 = 5
            if (r1 == r8) goto L88
            r8 = r15
            goto L8c
        L88:
            r8 = r12
            goto L8c
        L8a:
            r8 = r16
        L8c:
            int r1 = r0.hashCode()
            switch(r1) {
                case -685620710: goto Ld5;
                case -685620679: goto Lcd;
                case -685620648: goto Lc5;
                case -685620617: goto Lbd;
                case -685620586: goto Lb5;
                case -685620555: goto Lac;
                case -685620524: goto La4;
                case -685620493: goto L9c;
                case -685620462: goto L94;
                default: goto L93;
            }
        L93:
            goto Lde
        L94:
            boolean r0 = r0.equals(r14)
            if (r0 == 0) goto Lde
            r0 = 5
            goto Ldf
        L9c:
            boolean r0 = r0.equals(r13)
            if (r0 == 0) goto Lde
            r0 = 4
            goto Ldf
        La4:
            boolean r0 = r0.equals(r11)
            if (r0 == 0) goto Lde
            r0 = r4
            goto Ldf
        Lac:
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto Lde
            r0 = 8
            goto Ldf
        Lb5:
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto Lde
            r0 = 7
            goto Ldf
        Lbd:
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto Lde
            r0 = 6
            goto Ldf
        Lc5:
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto Lde
            r0 = r12
            goto Ldf
        Lcd:
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto Lde
            r0 = r15
            goto Ldf
        Ld5:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto Lde
            r0 = r16
            goto Ldf
        Lde:
            r0 = -1
        Ldf:
            if (r0 == 0) goto Lf2
            if (r0 == r15) goto Lf2
            if (r0 == r12) goto Lf2
            if (r0 == r4) goto Lef
            r1 = 4
            if (r0 == r1) goto Lef
            r1 = 5
            if (r0 == r1) goto Lef
            r6 = r15
            goto Lf3
        Lef:
            r6 = r16
            goto Lf3
        Lf2:
            r6 = r12
        Lf3:
            com.google.android.exoplayer2.text.Cue r1 = new com.google.android.exoplayer2.text.Cue
            float r4 = getFractionalPositionForAnchorType(r6)
            float r7 = getFractionalPositionForAnchorType(r8)
            r9 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r3 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
    }

    public static float getFractionalPositionForAnchorType(int r1) {
            if (r1 == 0) goto L15
            r0 = 1
            if (r1 == r0) goto L12
            r0 = 2
            if (r1 != r0) goto Lc
            r1 = 1064011039(0x3f6b851f, float:0.92)
            return r1
        Lc:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        L12:
            r1 = 1056964608(0x3f000000, float:0.5)
            return r1
        L15:
            r1 = 1034147594(0x3da3d70a, float:0.08)
            return r1
    }

    private static long parseTimecode(java.util.regex.Matcher r6, int r7) {
            int r0 = r7 + 1
            java.lang.String r0 = r6.group(r0)
            long r0 = java.lang.Long.parseLong(r0)
            r2 = 3600000(0x36ee80, double:1.7786363E-317)
            long r0 = r0 * r2
            int r2 = r7 + 2
            java.lang.String r2 = r6.group(r2)
            long r2 = java.lang.Long.parseLong(r2)
            r4 = 60000(0xea60, double:2.9644E-319)
            long r2 = r2 * r4
            long r2 = r2 + r0
            int r0 = r7 + 3
            java.lang.String r0 = r6.group(r0)
            long r0 = java.lang.Long.parseLong(r0)
            r4 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r4
            long r0 = r0 + r2
            int r7 = r7 + 4
            java.lang.String r6 = r6.group(r7)
            long r6 = java.lang.Long.parseLong(r6)
            long r6 = r6 + r0
            long r6 = r6 * r4
            return r6
    }

    private java.lang.String processLine(java.lang.String r6, java.util.ArrayList<java.lang.String> r7) {
            r5 = this;
            java.lang.String r5 = r6.trim()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.text.subrip.SubripDecoder.SUBRIP_TAG_PATTERN
            java.util.regex.Matcher r5 = r0.matcher(r5)
            r0 = 0
        L10:
            boolean r1 = r5.find()
            if (r1 == 0) goto L2f
            java.lang.String r1 = r5.group()
            r7.add(r1)
            int r2 = r5.start()
            int r2 = r2 - r0
            int r1 = r1.length()
            int r3 = r2 + r1
            java.lang.String r4 = ""
            r6.replace(r2, r3, r4)
            int r0 = r0 + r1
            goto L10
        L2f:
            java.lang.String r5 = r6.toString()
            return r5
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    public com.google.android.exoplayer2.text.Subtitle decode(byte[] r5, int r6, int r7, boolean r8) {
            r4 = this;
            java.lang.String r6 = "SubripDecoder"
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            com.google.android.exoplayer2.util.LongArray r0 = new com.google.android.exoplayer2.util.LongArray
            r0.<init>()
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1.<init>(r5, r7)
        L11:
            java.lang.String r5 = r1.readLine()
            if (r5 == 0) goto Lc9
            int r7 = r5.length()
            if (r7 != 0) goto L1e
            goto L11
        L1e:
            java.lang.Integer.parseInt(r5)     // Catch: java.lang.NumberFormatException -> Lbe
            java.lang.String r5 = r1.readLine()
            if (r5 != 0) goto L2e
            java.lang.String r4 = "Unexpected end"
            com.google.android.exoplayer2.util.Log.w(r6, r4)
            goto Lc9
        L2e:
            java.util.regex.Pattern r7 = com.google.android.exoplayer2.text.subrip.SubripDecoder.SUBRIP_TIMING_LINE
            java.util.regex.Matcher r7 = r7.matcher(r5)
            boolean r2 = r7.matches()
            if (r2 == 0) goto Lb3
            r5 = 1
            long r2 = parseTimecode(r7, r5)
            r0.add(r2)
            r5 = 6
            long r2 = parseTimecode(r7, r5)
            r0.add(r2)
            java.lang.StringBuilder r5 = r4.textBuilder
            r7 = 0
            r5.setLength(r7)
            java.util.ArrayList<java.lang.String> r5 = r4.tags
            r5.clear()
            java.lang.String r5 = r1.readLine()
        L59:
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 != 0) goto L7e
            java.lang.StringBuilder r2 = r4.textBuilder
            int r2 = r2.length()
            if (r2 <= 0) goto L6e
            java.lang.StringBuilder r2 = r4.textBuilder
            java.lang.String r3 = "<br>"
            r2.append(r3)
        L6e:
            java.lang.StringBuilder r2 = r4.textBuilder
            java.util.ArrayList<java.lang.String> r3 = r4.tags
            java.lang.String r5 = r4.processLine(r5, r3)
            r2.append(r5)
            java.lang.String r5 = r1.readLine()
            goto L59
        L7e:
            java.lang.StringBuilder r5 = r4.textBuilder
            java.lang.String r5 = r5.toString()
            android.text.Spanned r5 = android.text.Html.fromHtml(r5)
        L88:
            java.util.ArrayList<java.lang.String> r2 = r4.tags
            int r2 = r2.size()
            if (r7 >= r2) goto La4
            java.util.ArrayList<java.lang.String> r2 = r4.tags
            java.lang.Object r2 = r2.get(r7)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "\\{\\\\an[1-9]\\}"
            boolean r3 = r2.matches(r3)
            if (r3 == 0) goto La1
            goto La5
        La1:
            int r7 = r7 + 1
            goto L88
        La4:
            r2 = 0
        La5:
            com.google.android.exoplayer2.text.Cue r5 = r4.buildCue(r5, r2)
            r8.add(r5)
            com.google.android.exoplayer2.text.Cue r5 = com.google.android.exoplayer2.text.Cue.EMPTY
            r8.add(r5)
            goto L11
        Lb3:
            java.lang.String r7 = "Skipping invalid timing: "
            java.lang.String r5 = r7.concat(r5)
            com.google.android.exoplayer2.util.Log.w(r6, r5)
            goto L11
        Lbe:
            java.lang.String r7 = "Skipping invalid index: "
            java.lang.String r5 = r7.concat(r5)
            com.google.android.exoplayer2.util.Log.w(r6, r5)
            goto L11
        Lc9:
            int r4 = r8.size()
            com.google.android.exoplayer2.text.Cue[] r4 = new com.google.android.exoplayer2.text.Cue[r4]
            r8.toArray(r4)
            long[] r5 = r0.toArray()
            com.google.android.exoplayer2.text.subrip.SubripSubtitle r6 = new com.google.android.exoplayer2.text.subrip.SubripSubtitle
            r6.<init>(r4, r5)
            return r6
    }
}
