package com.google.android.exoplayer2.text.ssa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class SsaStyle {
    public static final int SSA_ALIGNMENT_BOTTOM_CENTER = 2;
    public static final int SSA_ALIGNMENT_BOTTOM_LEFT = 1;
    public static final int SSA_ALIGNMENT_BOTTOM_RIGHT = 3;
    public static final int SSA_ALIGNMENT_MIDDLE_CENTER = 5;
    public static final int SSA_ALIGNMENT_MIDDLE_LEFT = 4;
    public static final int SSA_ALIGNMENT_MIDDLE_RIGHT = 6;
    public static final int SSA_ALIGNMENT_TOP_CENTER = 8;
    public static final int SSA_ALIGNMENT_TOP_LEFT = 7;
    public static final int SSA_ALIGNMENT_TOP_RIGHT = 9;
    public static final int SSA_ALIGNMENT_UNKNOWN = -1;
    private static final java.lang.String TAG = "SsaStyle";
    public final int alignment;
    public final java.lang.String name;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Format {
        public final int alignmentIndex;
        public final int length;
        public final int nameIndex;

        private Format(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.nameIndex = r1
                r0.alignmentIndex = r2
                r0.length = r3
                return
        }

        public static com.google.android.exoplayer2.text.ssa.SsaStyle.Format fromFormatLine(java.lang.String r6) {
                r0 = 7
                java.lang.String r6 = r6.substring(r0)
                java.lang.String r0 = ","
                java.lang.String[] r6 = android.text.TextUtils.split(r6, r0)
                r0 = -1
                r1 = 0
                r2 = r0
                r3 = r2
            Lf:
                int r4 = r6.length
                if (r1 >= r4) goto L36
                r4 = r6[r1]
                java.lang.String r4 = r4.trim()
                java.lang.String r4 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r4)
                r4.getClass()
                java.lang.String r5 = "name"
                boolean r5 = r4.equals(r5)
                if (r5 != 0) goto L32
                java.lang.String r5 = "alignment"
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto L30
                goto L33
            L30:
                r3 = r1
                goto L33
            L32:
                r2 = r1
            L33:
                int r1 = r1 + 1
                goto Lf
            L36:
                if (r2 == r0) goto L3f
                com.google.android.exoplayer2.text.ssa.SsaStyle$Format r0 = new com.google.android.exoplayer2.text.ssa.SsaStyle$Format
                int r6 = r6.length
                r0.<init>(r2, r3, r6)
                return r0
            L3f:
                r6 = 0
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Overrides {
        private static final java.util.regex.Pattern ALIGNMENT_OVERRIDE_PATTERN = null;
        private static final java.util.regex.Pattern BRACES_PATTERN = null;
        private static final java.util.regex.Pattern MOVE_PATTERN = null;
        private static final java.lang.String PADDED_DECIMAL_PATTERN = "\\s*\\d+(?:\\.\\d+)?\\s*";
        private static final java.util.regex.Pattern POSITION_PATTERN = null;
        private static final java.lang.String TAG = "SsaStyle.Overrides";
        public final int alignment;
        public final android.graphics.PointF position;

        static {
                java.lang.String r0 = "\\{([^}]*)\\}"
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.BRACES_PATTERN = r0
                java.lang.String r0 = "\\s*\\d+(?:\\.\\d+)?\\s*"
                java.lang.Object[] r1 = new java.lang.Object[]{r0}
                java.lang.String r2 = "\\\\pos\\((%1$s),(%1$s)\\)"
                java.lang.String r1 = com.google.android.exoplayer2.util.Util.formatInvariant(r2, r1)
                java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
                com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.POSITION_PATTERN = r1
                java.lang.String r1 = "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)"
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                java.lang.String r0 = com.google.android.exoplayer2.util.Util.formatInvariant(r1, r0)
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.MOVE_PATTERN = r0
                java.lang.String r0 = "\\\\an(\\d+)"
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
                com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.ALIGNMENT_OVERRIDE_PATTERN = r0
                return
        }

        private Overrides(int r1, android.graphics.PointF r2) {
                r0 = this;
                r0.<init>()
                r0.alignment = r1
                r0.position = r2
                return
        }

        private static int parseAlignmentOverride(java.lang.String r1) {
                java.util.regex.Pattern r0 = com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.ALIGNMENT_OVERRIDE_PATTERN
                java.util.regex.Matcher r1 = r0.matcher(r1)
                boolean r0 = r1.find()
                if (r0 == 0) goto L16
                r0 = 1
                java.lang.String r1 = r1.group(r0)
                int r1 = com.google.android.exoplayer2.text.ssa.SsaStyle.access$000(r1)
                return r1
            L16:
                r1 = -1
                return r1
        }

        public static com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides parseFromDialogue(java.lang.String r5) {
                java.util.regex.Pattern r0 = com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.BRACES_PATTERN
                java.util.regex.Matcher r5 = r0.matcher(r5)
                r0 = -1
                r1 = 0
                r2 = r0
            L9:
                boolean r3 = r5.find()
                if (r3 == 0) goto L23
                r3 = 1
                java.lang.String r3 = r5.group(r3)
                android.graphics.PointF r4 = parsePosition(r3)     // Catch: java.lang.RuntimeException -> L1b
                if (r4 == 0) goto L1b
                r1 = r4
            L1b:
                int r3 = parseAlignmentOverride(r3)     // Catch: java.lang.RuntimeException -> L9
                if (r3 == r0) goto L9
                r2 = r3
                goto L9
            L23:
                com.google.android.exoplayer2.text.ssa.SsaStyle$Overrides r5 = new com.google.android.exoplayer2.text.ssa.SsaStyle$Overrides
                r5.<init>(r2, r1)
                return r5
        }

        private static android.graphics.PointF parsePosition(java.lang.String r6) {
                java.util.regex.Pattern r0 = com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.POSITION_PATTERN
                java.util.regex.Matcher r0 = r0.matcher(r6)
                java.util.regex.Pattern r1 = com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.MOVE_PATTERN
                java.util.regex.Matcher r1 = r1.matcher(r6)
                boolean r2 = r0.find()
                boolean r3 = r1.find()
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L3b
                if (r3 == 0) goto L32
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='"
                r1.<init>(r2)
                r1.append(r6)
                java.lang.String r6 = "'"
                r1.append(r6)
                java.lang.String r6 = r1.toString()
                java.lang.String r1 = "SsaStyle.Overrides"
                com.google.android.exoplayer2.util.Log.i(r1, r6)
            L32:
                java.lang.String r6 = r0.group(r5)
                java.lang.String r0 = r0.group(r4)
                goto L45
            L3b:
                if (r3 == 0) goto L67
                java.lang.String r6 = r1.group(r5)
                java.lang.String r0 = r1.group(r4)
            L45:
                android.graphics.PointF r1 = new android.graphics.PointF
                java.lang.Object r6 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r6)
                java.lang.String r6 = (java.lang.String) r6
                java.lang.String r6 = r6.trim()
                float r6 = java.lang.Float.parseFloat(r6)
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String r0 = r0.trim()
                float r0 = java.lang.Float.parseFloat(r0)
                r1.<init>(r6, r0)
                return r1
            L67:
                r6 = 0
                return r6
        }

        public static java.lang.String stripStyleOverrides(java.lang.String r1) {
                java.util.regex.Pattern r0 = com.google.android.exoplayer2.text.ssa.SsaStyle.Overrides.BRACES_PATTERN
                java.util.regex.Matcher r1 = r0.matcher(r1)
                java.lang.String r0 = ""
                java.lang.String r1 = r1.replaceAll(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface SsaAlignment {
    }

    private SsaStyle(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.name = r1
            r0.alignment = r2
            return
    }

    public static /* synthetic */ int access$000(java.lang.String r0) {
            int r0 = parseAlignment(r0)
            return r0
    }

    public static com.google.android.exoplayer2.text.ssa.SsaStyle fromStyleLine(java.lang.String r5, com.google.android.exoplayer2.text.ssa.SsaStyle.Format r6) {
            java.lang.String r0 = "Style:"
            boolean r0 = r5.startsWith(r0)
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r0 = 6
            java.lang.String r0 = r5.substring(r0)
            java.lang.String r1 = ","
            java.lang.String[] r0 = android.text.TextUtils.split(r0, r1)
            int r1 = r0.length
            int r2 = r6.length
            r3 = 0
            java.lang.String r4 = "SsaStyle"
            if (r1 == r2) goto L33
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            int r0 = r0.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r5 = new java.lang.Object[]{r6, r0, r5}
            java.lang.String r6 = "Skipping malformed 'Style:' line (expected %s values, found %s): '%s'"
            java.lang.String r5 = com.google.android.exoplayer2.util.Util.formatInvariant(r6, r5)
            com.google.android.exoplayer2.util.Log.w(r4, r5)
            return r3
        L33:
            com.google.android.exoplayer2.text.ssa.SsaStyle r1 = new com.google.android.exoplayer2.text.ssa.SsaStyle     // Catch: java.lang.RuntimeException -> L49
            int r2 = r6.nameIndex     // Catch: java.lang.RuntimeException -> L49
            r2 = r0[r2]     // Catch: java.lang.RuntimeException -> L49
            java.lang.String r2 = r2.trim()     // Catch: java.lang.RuntimeException -> L49
            int r6 = r6.alignmentIndex     // Catch: java.lang.RuntimeException -> L49
            r6 = r0[r6]     // Catch: java.lang.RuntimeException -> L49
            int r6 = parseAlignment(r6)     // Catch: java.lang.RuntimeException -> L49
            r1.<init>(r2, r6)     // Catch: java.lang.RuntimeException -> L49
            return r1
        L49:
            r6 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Skipping malformed 'Style:' line: '"
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = "'"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            com.google.android.exoplayer2.util.Log.w(r4, r5, r6)
            return r3
    }

    private static boolean isValidAlignment(int r0) {
            switch(r0) {
                case 1: goto L5;
                case 2: goto L5;
                case 3: goto L5;
                case 4: goto L5;
                case 5: goto L5;
                case 6: goto L5;
                case 7: goto L5;
                case 8: goto L5;
                case 9: goto L5;
                default: goto L3;
            }
        L3:
            r0 = 0
            return r0
        L5:
            r0 = 1
            return r0
    }

    private static int parseAlignment(java.lang.String r2) {
            java.lang.String r0 = r2.trim()     // Catch: java.lang.NumberFormatException -> Lf
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> Lf
            boolean r1 = isValidAlignment(r0)     // Catch: java.lang.NumberFormatException -> Lf
            if (r1 == 0) goto Lf
            return r0
        Lf:
            java.lang.String r0 = "Ignoring unknown alignment: "
            java.lang.String r1 = "SsaStyle"
            C3.C0993k.i(r0, r2, r1)
            r2 = -1
            return r2
    }
}
