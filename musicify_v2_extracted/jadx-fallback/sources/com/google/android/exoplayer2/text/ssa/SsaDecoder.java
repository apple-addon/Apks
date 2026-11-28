package com.google.android.exoplayer2.text.ssa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SsaDecoder extends com.google.android.exoplayer2.text.SimpleSubtitleDecoder {
    private static final float DEFAULT_MARGIN = 0.05f;
    private static final java.lang.String DIALOGUE_LINE_PREFIX = "Dialogue:";
    static final java.lang.String FORMAT_LINE_PREFIX = "Format:";
    private static final java.util.regex.Pattern SSA_TIMECODE_PATTERN = null;
    static final java.lang.String STYLE_LINE_PREFIX = "Style:";
    private static final java.lang.String TAG = "SsaDecoder";
    private final com.google.android.exoplayer2.text.ssa.SsaDialogueFormat dialogueFormatFromInitializationData;
    private final boolean haveInitializationData;
    private float screenHeight;
    private float screenWidth;
    private java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ssa.SsaStyle> styles;

    static {
            java.lang.String r0 = "(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.google.android.exoplayer2.text.ssa.SsaDecoder.SSA_TIMECODE_PATTERN = r0
            return
    }

    public SsaDecoder() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public SsaDecoder(java.util.List<byte[]> r4) {
            r3 = this;
            java.lang.String r0 = "SsaDecoder"
            r3.<init>(r0)
            r0 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r3.screenWidth = r0
            r3.screenHeight = r0
            r0 = 0
            if (r4 == 0) goto L46
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L46
            r1 = 1
            r3.haveInitializationData = r1
            java.lang.Object r0 = r4.get(r0)
            byte[] r0 = (byte[]) r0
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.fromUtf8Bytes(r0)
            java.lang.String r2 = "Format:"
            boolean r2 = r0.startsWith(r2)
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
            com.google.android.exoplayer2.text.ssa.SsaDialogueFormat r0 = com.google.android.exoplayer2.text.ssa.SsaDialogueFormat.fromFormatLine(r0)
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.text.ssa.SsaDialogueFormat r0 = (com.google.android.exoplayer2.text.ssa.SsaDialogueFormat) r0
            r3.dialogueFormatFromInitializationData = r0
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            java.lang.Object r4 = r4.get(r1)
            byte[] r4 = (byte[]) r4
            r0.<init>(r4)
            r3.parseHeader(r0)
            return
        L46:
            r3.haveInitializationData = r0
            r4 = 0
            r3.dialogueFormatFromInitializationData = r4
            return
    }

    private static int addCuePlacerholderByTime(long r3, java.util.List<java.lang.Long> r5, java.util.List<java.util.List<com.google.android.exoplayer2.text.Cue>> r6) {
            int r0 = r5.size()
            int r0 = r0 + (-1)
        L6:
            if (r0 < 0) goto L2b
            java.lang.Object r1 = r5.get(r0)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L17
            return r0
        L17:
            java.lang.Object r1 = r5.get(r0)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L28
            int r0 = r0 + 1
            goto L2c
        L28:
            int r0 = r0 + (-1)
            goto L6
        L2b:
            r0 = 0
        L2c:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r5.add(r0, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            if (r0 != 0) goto L3b
            r3.<init>()
            goto L46
        L3b:
            int r4 = r0 + (-1)
            java.lang.Object r4 = r6.get(r4)
            java.util.Collection r4 = (java.util.Collection) r4
            r3.<init>(r4)
        L46:
            r6.add(r0, r3)
            return r0
    }

    private static float computeDefaultLineOrPosition(int r1) {
            if (r1 == 0) goto L13
            r0 = 1
            if (r1 == r0) goto L10
            r0 = 2
            if (r1 == r0) goto Lc
            r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            return r1
        Lc:
            r1 = 1064514355(0x3f733333, float:0.95)
            return r1
        L10:
            r1 = 1056964608(0x3f000000, float:0.5)
            return r1
        L13:
            r1 = 1028443341(0x3d4ccccd, float:0.05)
            return r1
    }

    private static com.google.android.exoplayer2.text.Cue createCue(java.lang.String r10, com.google.android.exoplayer2.text.ssa.SsaStyle r11, com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides r12, float r13, float r14) {
            int r0 = r12.alignment
            r1 = -1
            if (r0 == r1) goto L6
            goto Lc
        L6:
            if (r11 == 0) goto Lb
            int r0 = r11.alignment
            goto Lc
        Lb:
            r0 = r1
        Lc:
            int r8 = toPositionAnchor(r0)
            int r6 = toLineAnchor(r0)
            android.graphics.PointF r11 = r12.position
            if (r11 == 0) goto L2c
            r12 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r1 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r1 == 0) goto L2c
            int r12 = (r13 > r12 ? 1 : (r13 == r12 ? 0 : -1))
            if (r12 == 0) goto L2c
            float r12 = r11.x
            float r12 = r12 / r13
            float r11 = r11.y
            float r11 = r11 / r14
        L29:
            r4 = r11
            r7 = r12
            goto L35
        L2c:
            float r12 = computeDefaultLineOrPosition(r8)
            float r11 = computeDefaultLineOrPosition(r6)
            goto L29
        L35:
            com.google.android.exoplayer2.text.Cue r1 = new com.google.android.exoplayer2.text.Cue
            android.text.Layout$Alignment r3 = toTextAlignment(r0)
            r5 = 0
            r9 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r2 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
    }

    private void parseDialogueLine(java.lang.String r11, com.google.android.exoplayer2.text.ssa.SsaDialogueFormat r12, java.util.List<java.util.List<com.google.android.exoplayer2.text.Cue>> r13, java.util.List<java.lang.Long> r14) {
            r10 = this;
            java.lang.String r0 = "Dialogue:"
            boolean r0 = r11.startsWith(r0)
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r0 = 9
            java.lang.String r0 = r11.substring(r0)
            int r1 = r12.length
            java.lang.String r2 = ","
            java.lang.String[] r0 = r0.split(r2, r1)
            int r1 = r0.length
            int r2 = r12.length
            java.lang.String r3 = "SsaDecoder"
            if (r1 == r2) goto L28
            java.lang.String r10 = "Skipping dialogue line with fewer columns than format: "
            java.lang.String r10 = r10.concat(r11)
            com.google.android.exoplayer2.util.Log.w(r3, r10)
            return
        L28:
            int r1 = r12.startTimeIndex
            r1 = r0[r1]
            long r1 = parseTimecodeUs(r1)
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            java.lang.String r7 = "Skipping invalid timing: "
            if (r6 != 0) goto L43
            java.lang.String r10 = r7.concat(r11)
            com.google.android.exoplayer2.util.Log.w(r3, r10)
            return
        L43:
            int r6 = r12.endTimeIndex
            r6 = r0[r6]
            long r8 = parseTimecodeUs(r6)
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 != 0) goto L57
            java.lang.String r10 = r7.concat(r11)
            com.google.android.exoplayer2.util.Log.w(r3, r10)
            return
        L57:
            java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ssa.SsaStyle> r11 = r10.styles
            if (r11 == 0) goto L6d
            int r3 = r12.styleIndex
            r4 = -1
            if (r3 == r4) goto L6d
            r3 = r0[r3]
            java.lang.String r3 = r3.trim()
            java.lang.Object r11 = r11.get(r3)
            com.google.android.exoplayer2.text.ssa.SsaStyle r11 = (com.google.android.exoplayer2.text.ssa.SsaStyle) r11
            goto L6e
        L6d:
            r11 = 0
        L6e:
            int r12 = r12.textIndex
            r12 = r0[r12]
            com.google.android.exoplayer2.text.ssa.SsaStyle$Overrides r0 = com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.parseFromDialogue(r12)
            java.lang.String r12 = com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.stripStyleOverrides(r12)
            java.lang.String r3 = "\\\\N"
            java.lang.String r4 = "\n"
            java.lang.String r12 = r12.replaceAll(r3, r4)
            java.lang.String r3 = "\\\\n"
            java.lang.String r12 = r12.replaceAll(r3, r4)
            float r3 = r10.screenWidth
            float r10 = r10.screenHeight
            com.google.android.exoplayer2.text.Cue r10 = createCue(r12, r11, r0, r3, r10)
            int r11 = addCuePlacerholderByTime(r1, r14, r13)
            int r12 = addCuePlacerholderByTime(r8, r14, r13)
        L98:
            if (r11 >= r12) goto La6
            java.lang.Object r14 = r13.get(r11)
            java.util.List r14 = (java.util.List) r14
            r14.add(r10)
            int r11 = r11 + 1
            goto L98
        La6:
            return
    }

    private void parseEventBody(com.google.android.exoplayer2.util.ParsableByteArray r4, java.util.List<java.util.List<com.google.android.exoplayer2.text.Cue>> r5, java.util.List<java.lang.Long> r6) {
            r3 = this;
            boolean r0 = r3.haveInitializationData
            if (r0 == 0) goto L7
            com.google.android.exoplayer2.text.ssa.SsaDialogueFormat r0 = r3.dialogueFormatFromInitializationData
            goto L8
        L7:
            r0 = 0
        L8:
            java.lang.String r1 = r4.readLine()
            if (r1 == 0) goto L35
            java.lang.String r2 = "Format:"
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto L1b
            com.google.android.exoplayer2.text.ssa.SsaDialogueFormat r0 = com.google.android.exoplayer2.text.ssa.SsaDialogueFormat.fromFormatLine(r1)
            goto L8
        L1b:
            java.lang.String r2 = "Dialogue:"
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto L8
            if (r0 != 0) goto L31
            java.lang.String r2 = "Skipping dialogue line before complete format: "
            java.lang.String r1 = r2.concat(r1)
            java.lang.String r2 = "SsaDecoder"
            com.google.android.exoplayer2.util.Log.w(r2, r1)
            goto L8
        L31:
            r3.parseDialogueLine(r1, r0, r5, r6)
            goto L8
        L35:
            return
    }

    private void parseHeader(com.google.android.exoplayer2.util.ParsableByteArray r3) {
            r2 = this;
        L0:
            java.lang.String r0 = r3.readLine()
            if (r0 == 0) goto L39
            java.lang.String r1 = "[Script Info]"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L12
            r2.parseScriptInfo(r3)
            goto L0
        L12:
            java.lang.String r1 = "[V4+ Styles]"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L21
            java.util.Map r0 = parseStyles(r3)
            r2.styles = r0
            goto L0
        L21:
            java.lang.String r1 = "[V4 Styles]"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L31
            java.lang.String r0 = "SsaDecoder"
            java.lang.String r1 = "[V4 Styles] are not supported"
            com.google.android.exoplayer2.util.Log.i(r0, r1)
            goto L0
        L31:
            java.lang.String r1 = "[Events]"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L0
        L39:
            return
    }

    private void parseScriptInfo(com.google.android.exoplayer2.util.ParsableByteArray r5) {
            r4 = this;
        L0:
            java.lang.String r0 = r5.readLine()
            if (r0 == 0) goto L59
            int r1 = r5.bytesLeft()
            if (r1 == 0) goto L14
            int r1 = r5.peekUnsignedByte()
            r2 = 91
            if (r1 == r2) goto L59
        L14:
            java.lang.String r1 = ":"
            java.lang.String[] r0 = r0.split(r1)
            int r1 = r0.length
            r2 = 2
            if (r1 == r2) goto L1f
            goto L0
        L1f:
            r1 = 0
            r1 = r0[r1]
            java.lang.String r1 = r1.trim()
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r1)
            r1.getClass()
            r2 = 1
            java.lang.String r3 = "playresx"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L4c
            java.lang.String r3 = "playresy"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3f
            goto L0
        L3f:
            r0 = r0[r2]     // Catch: java.lang.NumberFormatException -> L0
            java.lang.String r0 = r0.trim()     // Catch: java.lang.NumberFormatException -> L0
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.NumberFormatException -> L0
            r4.screenHeight = r0     // Catch: java.lang.NumberFormatException -> L0
            goto L0
        L4c:
            r0 = r0[r2]     // Catch: java.lang.NumberFormatException -> L0
            java.lang.String r0 = r0.trim()     // Catch: java.lang.NumberFormatException -> L0
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.NumberFormatException -> L0
            r4.screenWidth = r0     // Catch: java.lang.NumberFormatException -> L0
            goto L0
        L59:
            return
    }

    private static java.util.Map<java.lang.String, com.google.android.exoplayer2.text.ssa.SsaStyle> parseStyles(com.google.android.exoplayer2.util.ParsableByteArray r5) {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1 = 0
        L6:
            java.lang.String r2 = r5.readLine()
            if (r2 == 0) goto L49
            int r3 = r5.bytesLeft()
            if (r3 == 0) goto L1a
            int r3 = r5.peekUnsignedByte()
            r4 = 91
            if (r3 == r4) goto L49
        L1a:
            java.lang.String r3 = "Format:"
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L27
            com.google.android.exoplayer2.text.ssa.SsaStyle$Format r1 = com.google.android.exoplayer2.text.ssa.SsaStyle.Format.fromFormatLine(r2)
            goto L6
        L27:
            java.lang.String r3 = "Style:"
            boolean r3 = r2.startsWith(r3)
            if (r3 == 0) goto L6
            if (r1 != 0) goto L3d
            java.lang.String r3 = "Skipping 'Style:' line before 'Format:' line: "
            java.lang.String r2 = r3.concat(r2)
            java.lang.String r3 = "SsaDecoder"
            com.google.android.exoplayer2.util.Log.w(r3, r2)
            goto L6
        L3d:
            com.google.android.exoplayer2.text.ssa.SsaStyle r2 = com.google.android.exoplayer2.text.ssa.SsaStyle.fromStyleLine(r2, r1)
            if (r2 == 0) goto L6
            java.lang.String r3 = r2.name
            r0.put(r3, r2)
            goto L6
        L49:
            return r0
    }

    private static long parseTimecodeUs(java.lang.String r6) {
            java.util.regex.Pattern r0 = com.google.android.exoplayer2.text.ssa.SsaDecoder.SSA_TIMECODE_PATTERN
            java.lang.String r6 = r6.trim()
            java.util.regex.Matcher r6 = r0.matcher(r6)
            boolean r0 = r6.matches()
            if (r0 != 0) goto L16
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        L16:
            r0 = 1
            java.lang.String r0 = r6.group(r0)
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            long r0 = java.lang.Long.parseLong(r0)
            r2 = 3600000000(0xd693a400, double:1.778636325E-314)
            long r0 = r0 * r2
            r2 = 2
            java.lang.String r2 = r6.group(r2)
            java.lang.Object r2 = com.google.android.exoplayer2.util.Util.castNonNull(r2)
            java.lang.String r2 = (java.lang.String) r2
            long r2 = java.lang.Long.parseLong(r2)
            r4 = 60000000(0x3938700, double:2.96439388E-316)
            long r2 = r2 * r4
            long r2 = r2 + r0
            r0 = 3
            java.lang.String r0 = r6.group(r0)
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            long r0 = java.lang.Long.parseLong(r0)
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r4
            long r0 = r0 + r2
            r2 = 4
            java.lang.String r6 = r6.group(r2)
            java.lang.Object r6 = com.google.android.exoplayer2.util.Util.castNonNull(r6)
            java.lang.String r6 = (java.lang.String) r6
            long r2 = java.lang.Long.parseLong(r6)
            r4 = 10000(0x2710, double:4.9407E-320)
            long r2 = r2 * r4
            long r2 = r2 + r0
            return r2
    }

    private static int toLineAnchor(int r3) {
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            switch(r3) {
                case -1: goto L13;
                case 0: goto L5;
                case 1: goto L11;
                case 2: goto L11;
                case 3: goto L11;
                case 4: goto Lf;
                case 5: goto Lf;
                case 6: goto Lf;
                case 7: goto Ld;
                case 8: goto Ld;
                case 9: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = "Unknown alignment: "
            java.lang.String r2 = "SsaDecoder"
            J3.C1344j.g(r3, r1, r2)
            return r0
        Ld:
            r3 = 0
            return r3
        Lf:
            r3 = 1
            return r3
        L11:
            r3 = 2
            return r3
        L13:
            return r0
    }

    private static int toPositionAnchor(int r3) {
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            switch(r3) {
                case -1: goto L13;
                case 0: goto L5;
                case 1: goto L11;
                case 2: goto Lf;
                case 3: goto Ld;
                case 4: goto L11;
                case 5: goto Lf;
                case 6: goto Ld;
                case 7: goto L11;
                case 8: goto Lf;
                case 9: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = "Unknown alignment: "
            java.lang.String r2 = "SsaDecoder"
            J3.C1344j.g(r3, r1, r2)
            return r0
        Ld:
            r3 = 2
            return r3
        Lf:
            r3 = 1
            return r3
        L11:
            r3 = 0
            return r3
        L13:
            return r0
    }

    private static android.text.Layout.Alignment toTextAlignment(int r3) {
            r0 = 0
            switch(r3) {
                case -1: goto L15;
                case 0: goto L4;
                case 1: goto L12;
                case 2: goto Lf;
                case 3: goto Lc;
                case 4: goto L12;
                case 5: goto Lf;
                case 6: goto Lc;
                case 7: goto L12;
                case 8: goto Lf;
                case 9: goto Lc;
                default: goto L4;
            }
        L4:
            java.lang.String r1 = "Unknown alignment: "
            java.lang.String r2 = "SsaDecoder"
            J3.C1344j.g(r3, r1, r2)
            return r0
        Lc:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            return r3
        Lf:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_CENTER
            return r3
        L12:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_NORMAL
            return r3
        L15:
            return r0
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    public com.google.android.exoplayer2.text.Subtitle decode(byte[] r2, int r3, int r4, boolean r5) {
            r1 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>(r2, r4)
            boolean r2 = r1.haveInitializationData
            if (r2 != 0) goto L16
            r1.parseHeader(r0)
        L16:
            r1.parseEventBody(r0, r3, r5)
            com.google.android.exoplayer2.text.ssa.SsaSubtitle r1 = new com.google.android.exoplayer2.text.ssa.SsaSubtitle
            r1.<init>(r3, r5)
            return r1
    }
}
