package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AudioAttributes {
    public static final com.google.android.exoplayer2.audio.AudioAttributes DEFAULT = null;
    public final int allowedCapturePolicy;
    private android.media.AudioAttributes audioAttributesV21;
    public final int contentType;
    public final int flags;
    public final int usage;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.audio.AudioAttributes$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private int allowedCapturePolicy;
        private int contentType;
        private int flags;
        private int usage;

        public Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.contentType = r0
                r1.flags = r0
                r0 = 1
                r1.usage = r0
                r1.allowedCapturePolicy = r0
                return
        }

        public com.google.android.exoplayer2.audio.AudioAttributes build() {
                r6 = this;
                com.google.android.exoplayer2.audio.AudioAttributes r0 = new com.google.android.exoplayer2.audio.AudioAttributes
                int r1 = r6.contentType
                int r2 = r6.flags
                int r3 = r6.usage
                int r4 = r6.allowedCapturePolicy
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        public com.google.android.exoplayer2.audio.AudioAttributes.Builder setAllowedCapturePolicy(int r1) {
                r0 = this;
                r0.allowedCapturePolicy = r1
                return r0
        }

        public com.google.android.exoplayer2.audio.AudioAttributes.Builder setContentType(int r1) {
                r0 = this;
                r0.contentType = r1
                return r0
        }

        public com.google.android.exoplayer2.audio.AudioAttributes.Builder setFlags(int r1) {
                r0 = this;
                r0.flags = r1
                return r0
        }

        public com.google.android.exoplayer2.audio.AudioAttributes.Builder setUsage(int r1) {
                r0 = this;
                r0.usage = r1
                return r0
        }
    }

    static {
            com.google.android.exoplayer2.audio.AudioAttributes$Builder r0 = new com.google.android.exoplayer2.audio.AudioAttributes$Builder
            r0.<init>()
            com.google.android.exoplayer2.audio.AudioAttributes r0 = r0.build()
            com.google.android.exoplayer2.audio.AudioAttributes.DEFAULT = r0
            return
    }

    private AudioAttributes(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.contentType = r1
            r0.flags = r2
            r0.usage = r3
            r0.allowedCapturePolicy = r4
            return
    }

    public /* synthetic */ AudioAttributes(int r1, int r2, int r3, int r4, com.google.android.exoplayer2.audio.AudioAttributes.AnonymousClass1 r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L2b
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.audio.AudioAttributes> r3 = com.google.android.exoplayer2.audio.AudioAttributes.class
            if (r3 == r2) goto L10
            goto L2b
        L10:
            com.google.android.exoplayer2.audio.AudioAttributes r5 = (com.google.android.exoplayer2.audio.AudioAttributes) r5
            int r2 = r4.contentType
            int r3 = r5.contentType
            if (r2 != r3) goto L2b
            int r2 = r4.flags
            int r3 = r5.flags
            if (r2 != r3) goto L2b
            int r2 = r4.usage
            int r3 = r5.usage
            if (r2 != r3) goto L2b
            int r4 = r4.allowedCapturePolicy
            int r5 = r5.allowedCapturePolicy
            if (r4 != r5) goto L2b
            return r0
        L2b:
            return r1
    }

    @android.annotation.TargetApi(21)
    public android.media.AudioAttributes getAudioAttributesV21() {
            r3 = this;
            android.media.AudioAttributes r0 = r3.audioAttributesV21
            if (r0 != 0) goto L2c
            android.media.AudioAttributes$Builder r0 = new android.media.AudioAttributes$Builder
            r0.<init>()
            int r1 = r3.contentType
            android.media.AudioAttributes$Builder r0 = r0.setContentType(r1)
            int r1 = r3.flags
            android.media.AudioAttributes$Builder r0 = r0.setFlags(r1)
            int r1 = r3.usage
            android.media.AudioAttributes$Builder r0 = r0.setUsage(r1)
            int r1 = com.google.android.exoplayer2.util.Util.SDK_INT
            r2 = 29
            if (r1 < r2) goto L26
            int r1 = r3.allowedCapturePolicy
            r0.setAllowedCapturePolicy(r1)
        L26:
            android.media.AudioAttributes r0 = r0.build()
            r3.audioAttributesV21 = r0
        L2c:
            android.media.AudioAttributes r3 = r3.audioAttributesV21
            return r3
    }

    public int hashCode() {
            r2 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r2.contentType
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.flags
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.usage
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r2 = r2.allowedCapturePolicy
            int r0 = r0 + r2
            return r0
    }
}
