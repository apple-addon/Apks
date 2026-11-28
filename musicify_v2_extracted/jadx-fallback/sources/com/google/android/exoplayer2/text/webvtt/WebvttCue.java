package com.google.android.exoplayer2.text.webvtt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class WebvttCue extends com.google.android.exoplayer2.text.Cue {
    private static final float DEFAULT_POSITION = 0.5f;
    public final long endTime;
    public final long startTime;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.text.webvtt.WebvttCue$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Builder {
        private static final java.lang.String TAG = "WebvttCueBuilder";
        public static final int TEXT_ALIGNMENT_CENTER = 2;
        public static final int TEXT_ALIGNMENT_END = 3;
        public static final int TEXT_ALIGNMENT_LEFT = 4;
        public static final int TEXT_ALIGNMENT_RIGHT = 5;
        public static final int TEXT_ALIGNMENT_START = 1;
        private long endTime;
        private float line;
        private int lineAnchor;
        private int lineType;
        private float position;
        private int positionAnchor;
        private long startTime;
        private java.lang.CharSequence text;
        private int textAlignment;
        private float width;

        /* JADX INFO: compiled from: MusicApp */
        @java.lang.annotation.Documented
        @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
        public @interface TextAlignment {
        }

        public Builder() {
                r0 = this;
                r0.<init>()
                r0.reset()
                return
        }

        private static float computeLine(float r4, int r5) {
                r0 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                r2 = 1065353216(0x3f800000, float:1.0)
                if (r1 == 0) goto L15
                if (r5 != 0) goto L15
                r3 = 0
                int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                if (r3 < 0) goto L14
                int r3 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r3 <= 0) goto L15
            L14:
                return r2
            L15:
                if (r1 == 0) goto L18
                return r4
            L18:
                if (r5 != 0) goto L1b
                return r2
            L1b:
                return r0
        }

        private static android.text.Layout.Alignment convertTextAlignment(int r2) {
                r0 = 1
                if (r2 == r0) goto L1e
                r0 = 2
                if (r2 == r0) goto L1b
                r0 = 3
                if (r2 == r0) goto L18
                r0 = 4
                if (r2 == r0) goto L1e
                r0 = 5
                if (r2 == r0) goto L18
                java.lang.String r0 = "Unknown textAlignment: "
                java.lang.String r1 = "WebvttCueBuilder"
                J3.C1344j.g(r2, r0, r1)
                r2 = 0
                return r2
            L18:
                android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_OPPOSITE
                return r2
            L1b:
                android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_CENTER
                return r2
            L1e:
                android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
                return r2
        }

        private static float deriveMaxSize(int r2, float r3) {
                r0 = 1065353216(0x3f800000, float:1.0)
                if (r2 == 0) goto L22
                r1 = 1
                if (r2 == r1) goto L15
                r0 = 2
                if (r2 != r0) goto Lb
                return r3
            Lb:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r2 = java.lang.String.valueOf(r2)
                r3.<init>(r2)
                throw r3
            L15:
                r2 = 1056964608(0x3f000000, float:0.5)
                int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                r1 = 1073741824(0x40000000, float:2.0)
                if (r2 > 0) goto L1f
                float r3 = r3 * r1
                return r3
            L1f:
                float r0 = r0 - r3
                float r0 = r0 * r1
                return r0
            L22:
                float r0 = r0 - r3
                return r0
        }

        private static float derivePosition(int r1) {
                r0 = 4
                if (r1 == r0) goto Lc
                r0 = 5
                if (r1 == r0) goto L9
                r1 = 1056964608(0x3f000000, float:0.5)
                return r1
            L9:
                r1 = 1065353216(0x3f800000, float:1.0)
                return r1
            Lc:
                r1 = 0
                return r1
        }

        private static int derivePositionAnchor(int r2) {
                r0 = 1
                if (r2 == r0) goto Lf
                r1 = 3
                if (r2 == r1) goto Ld
                r1 = 4
                if (r2 == r1) goto Lf
                r1 = 5
                if (r2 == r1) goto Ld
                return r0
            Ld:
                r2 = 2
                return r2
            Lf:
                r2 = 0
                return r2
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue build() {
                r15 = this;
                float r0 = r15.line
                int r1 = r15.lineType
                float r0 = computeLine(r0, r1)
                r15.line = r0
                float r0 = r15.position
                r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L1b
                int r0 = r15.textAlignment
                float r0 = derivePosition(r0)
                r15.position = r0
            L1b:
                int r0 = r15.positionAnchor
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r0 != r1) goto L29
                int r0 = r15.textAlignment
                int r0 = derivePositionAnchor(r0)
                r15.positionAnchor = r0
            L29:
                float r0 = r15.width
                int r1 = r15.positionAnchor
                float r2 = r15.position
                float r1 = deriveMaxSize(r1, r2)
                float r0 = java.lang.Math.min(r0, r1)
                r15.width = r0
                com.google.android.exoplayer2.text.webvtt.WebvttCue r1 = new com.google.android.exoplayer2.text.webvtt.WebvttCue
                long r2 = r15.startTime
                long r4 = r15.endTime
                java.lang.CharSequence r0 = r15.text
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                r6 = r0
                java.lang.CharSequence r6 = (java.lang.CharSequence) r6
                int r0 = r15.textAlignment
                android.text.Layout$Alignment r7 = convertTextAlignment(r0)
                float r8 = r15.line
                int r9 = r15.lineType
                int r10 = r15.lineAnchor
                float r11 = r15.position
                int r12 = r15.positionAnchor
                float r13 = r15.width
                r14 = 0
                r1.<init>(r2, r4, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                return r1
        }

        public void reset() {
                r2 = this;
                r0 = 0
                r2.startTime = r0
                r2.endTime = r0
                r0 = 0
                r2.text = r0
                r0 = 2
                r2.textAlignment = r0
                r0 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r2.line = r0
                r1 = 1
                r2.lineType = r1
                r1 = 0
                r2.lineAnchor = r1
                r2.position = r0
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2.positionAnchor = r0
                r0 = 1065353216(0x3f800000, float:1.0)
                r2.width = r0
                return
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder setEndTime(long r1) {
                r0 = this;
                r0.endTime = r1
                return r0
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder setLine(float r1) {
                r0 = this;
                r0.line = r1
                return r0
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder setLineAnchor(int r1) {
                r0 = this;
                r0.lineAnchor = r1
                return r0
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder setLineType(int r1) {
                r0 = this;
                r0.lineType = r1
                return r0
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder setPosition(float r1) {
                r0 = this;
                r0.position = r1
                return r0
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder setPositionAnchor(int r1) {
                r0 = this;
                r0.positionAnchor = r1
                return r0
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder setStartTime(long r1) {
                r0 = this;
                r0.startTime = r1
                return r0
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder setText(java.lang.CharSequence r1) {
                r0 = this;
                r0.text = r1
                return r0
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder setTextAlignment(int r1) {
                r0 = this;
                r0.textAlignment = r1
                return r0
        }

        public com.google.android.exoplayer2.text.webvtt.WebvttCue.Builder setWidth(float r1) {
                r0 = this;
                r0.width = r1
                return r0
        }
    }

    private WebvttCue(long r10, long r12, java.lang.CharSequence r14, android.text.Layout.Alignment r15, float r16, int r17, int r18, float r19, int r20, float r21) {
            r9 = this;
            r0 = r9
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.startTime = r10
            r9.endTime = r12
            return
    }

    public /* synthetic */ WebvttCue(long r1, long r3, java.lang.CharSequence r5, android.text.Layout.Alignment r6, float r7, int r8, int r9, float r10, int r11, float r12, com.google.android.exoplayer2.text.webvtt.WebvttCue.AnonymousClass1 r13) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public boolean isNormalCue() {
            r2 = this;
            float r0 = r2.line
            r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L13
            float r2 = r2.position
            r0 = 1056964608(0x3f000000, float:0.5)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L13
            r2 = 1
            return r2
        L13:
            r2 = 0
            return r2
    }
}
