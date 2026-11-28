package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DefaultLoadControl implements com.google.android.exoplayer2.LoadControl {
    public static final int DEFAULT_AUDIO_BUFFER_SIZE = 3538944;
    public static final int DEFAULT_BACK_BUFFER_DURATION_MS = 0;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS = 5000;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_MS = 2500;
    public static final int DEFAULT_CAMERA_MOTION_BUFFER_SIZE = 131072;
    public static final int DEFAULT_MAX_BUFFER_MS = 50000;
    public static final int DEFAULT_METADATA_BUFFER_SIZE = 131072;
    public static final int DEFAULT_MIN_BUFFER_MS = 15000;
    public static final int DEFAULT_MUXED_BUFFER_SIZE = 36438016;
    public static final boolean DEFAULT_PRIORITIZE_TIME_OVER_SIZE_THRESHOLDS = true;
    public static final boolean DEFAULT_RETAIN_BACK_BUFFER_FROM_KEYFRAME = false;
    public static final int DEFAULT_TARGET_BUFFER_BYTES = -1;
    public static final int DEFAULT_TEXT_BUFFER_SIZE = 131072;
    public static final int DEFAULT_VIDEO_BUFFER_SIZE = 32768000;
    private final com.google.android.exoplayer2.upstream.DefaultAllocator allocator;
    private final long backBufferDurationUs;
    private final long bufferForPlaybackAfterRebufferUs;
    private final long bufferForPlaybackUs;
    private boolean hasVideo;
    private boolean isBuffering;
    private final long maxBufferUs;
    private final long minBufferAudioUs;
    private final long minBufferVideoUs;
    private final boolean prioritizeTimeOverSizeThresholds;
    private final boolean retainBackBufferFromKeyframe;
    private final int targetBufferBytesOverwrite;
    private int targetBufferSize;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private com.google.android.exoplayer2.upstream.DefaultAllocator allocator;
        private int backBufferDurationMs;
        private int bufferForPlaybackAfterRebufferMs;
        private int bufferForPlaybackMs;
        private boolean createDefaultLoadControlCalled;
        private int maxBufferMs;
        private int minBufferAudioMs;
        private int minBufferVideoMs;
        private boolean prioritizeTimeOverSizeThresholds;
        private boolean retainBackBufferFromKeyframe;
        private int targetBufferBytes;

        public Builder() {
                r1 = this;
                r1.<init>()
                r0 = 15000(0x3a98, float:2.102E-41)
                r1.minBufferAudioMs = r0
                r0 = 50000(0xc350, float:7.0065E-41)
                r1.minBufferVideoMs = r0
                r1.maxBufferMs = r0
                r0 = 2500(0x9c4, float:3.503E-42)
                r1.bufferForPlaybackMs = r0
                r0 = 5000(0x1388, float:7.006E-42)
                r1.bufferForPlaybackAfterRebufferMs = r0
                r0 = -1
                r1.targetBufferBytes = r0
                r0 = 1
                r1.prioritizeTimeOverSizeThresholds = r0
                r0 = 0
                r1.backBufferDurationMs = r0
                r1.retainBackBufferFromKeyframe = r0
                return
        }

        public com.google.android.exoplayer2.DefaultLoadControl createDefaultLoadControl() {
                r14 = this;
                boolean r0 = r14.createDefaultLoadControlCalled
                r1 = 1
                r0 = r0 ^ r1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r14.createDefaultLoadControlCalled = r1
                com.google.android.exoplayer2.upstream.DefaultAllocator r0 = r14.allocator
                if (r0 != 0) goto L16
                com.google.android.exoplayer2.upstream.DefaultAllocator r0 = new com.google.android.exoplayer2.upstream.DefaultAllocator
                r2 = 65536(0x10000, float:9.1835E-41)
                r0.<init>(r1, r2)
                r14.allocator = r0
            L16:
                com.google.android.exoplayer2.DefaultLoadControl r3 = new com.google.android.exoplayer2.DefaultLoadControl
                com.google.android.exoplayer2.upstream.DefaultAllocator r4 = r14.allocator
                int r5 = r14.minBufferAudioMs
                int r6 = r14.minBufferVideoMs
                int r7 = r14.maxBufferMs
                int r8 = r14.bufferForPlaybackMs
                int r9 = r14.bufferForPlaybackAfterRebufferMs
                int r10 = r14.targetBufferBytes
                boolean r11 = r14.prioritizeTimeOverSizeThresholds
                int r12 = r14.backBufferDurationMs
                boolean r13 = r14.retainBackBufferFromKeyframe
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                return r3
        }

        public com.google.android.exoplayer2.DefaultLoadControl.Builder setAllocator(com.google.android.exoplayer2.upstream.DefaultAllocator r2) {
                r1 = this;
                boolean r0 = r1.createDefaultLoadControlCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.allocator = r2
                return r1
        }

        public com.google.android.exoplayer2.DefaultLoadControl.Builder setBackBuffer(int r4, boolean r5) {
                r3 = this;
                boolean r0 = r3.createDefaultLoadControlCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                java.lang.String r0 = "backBufferDurationMs"
                java.lang.String r1 = "0"
                r2 = 0
                com.google.android.exoplayer2.DefaultLoadControl.access$000(r4, r2, r0, r1)
                r3.backBufferDurationMs = r4
                r3.retainBackBufferFromKeyframe = r5
                return r3
        }

        public com.google.android.exoplayer2.DefaultLoadControl.Builder setBufferDurationsMs(int r5, int r6, int r7, int r8) {
                r4 = this;
                boolean r0 = r4.createDefaultLoadControlCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r0 = 0
                java.lang.String r1 = "bufferForPlaybackMs"
                java.lang.String r2 = "0"
                com.google.android.exoplayer2.DefaultLoadControl.access$000(r7, r0, r1, r2)
                java.lang.String r3 = "bufferForPlaybackAfterRebufferMs"
                com.google.android.exoplayer2.DefaultLoadControl.access$000(r8, r0, r3, r2)
                java.lang.String r0 = "minBufferMs"
                com.google.android.exoplayer2.DefaultLoadControl.access$000(r5, r7, r0, r1)
                com.google.android.exoplayer2.DefaultLoadControl.access$000(r5, r8, r0, r3)
                java.lang.String r1 = "maxBufferMs"
                com.google.android.exoplayer2.DefaultLoadControl.access$000(r6, r5, r1, r0)
                r4.minBufferAudioMs = r5
                r4.minBufferVideoMs = r5
                r4.maxBufferMs = r6
                r4.bufferForPlaybackMs = r7
                r4.bufferForPlaybackAfterRebufferMs = r8
                return r4
        }

        public com.google.android.exoplayer2.DefaultLoadControl.Builder setPrioritizeTimeOverSizeThresholds(boolean r2) {
                r1 = this;
                boolean r0 = r1.createDefaultLoadControlCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.prioritizeTimeOverSizeThresholds = r2
                return r1
        }

        public com.google.android.exoplayer2.DefaultLoadControl.Builder setTargetBufferBytes(int r2) {
                r1 = this;
                boolean r0 = r1.createDefaultLoadControlCalled
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r1.targetBufferBytes = r2
                return r1
        }
    }

    public DefaultLoadControl() {
            r3 = this;
            com.google.android.exoplayer2.upstream.DefaultAllocator r0 = new com.google.android.exoplayer2.upstream.DefaultAllocator
            r1 = 1
            r2 = 65536(0x10000, float:9.1835E-41)
            r0.<init>(r1, r2)
            r3.<init>(r0)
            return
    }

    @java.lang.Deprecated
    public DefaultLoadControl(com.google.android.exoplayer2.upstream.DefaultAllocator r12) {
            r11 = this;
            r9 = 0
            r10 = 0
            r2 = 15000(0x3a98, float:2.102E-41)
            r3 = 50000(0xc350, float:7.0065E-41)
            r4 = 50000(0xc350, float:7.0065E-41)
            r5 = 2500(0x9c4, float:3.503E-42)
            r6 = 5000(0x1388, float:7.006E-42)
            r7 = -1
            r8 = 1
            r0 = r11
            r1 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public DefaultLoadControl(com.google.android.exoplayer2.upstream.DefaultAllocator r9, int r10, int r11, int r12, int r13, int r14, int r15, boolean r16, int r17, boolean r18) {
            r8 = this;
            r0 = r14
            r1 = r17
            r8.<init>()
            r2 = 0
            java.lang.String r3 = "bufferForPlaybackMs"
            java.lang.String r4 = "0"
            assertGreaterOrEqual(r13, r2, r3, r4)
            java.lang.String r5 = "bufferForPlaybackAfterRebufferMs"
            assertGreaterOrEqual(r14, r2, r5, r4)
            java.lang.String r6 = "minBufferAudioMs"
            assertGreaterOrEqual(r10, r13, r6, r3)
            java.lang.String r7 = "minBufferVideoMs"
            assertGreaterOrEqual(r11, r13, r7, r3)
            assertGreaterOrEqual(r10, r14, r6, r5)
            assertGreaterOrEqual(r11, r14, r7, r5)
            java.lang.String r3 = "maxBufferMs"
            assertGreaterOrEqual(r12, r10, r3, r6)
            assertGreaterOrEqual(r12, r11, r3, r7)
            java.lang.String r3 = "backBufferDurationMs"
            assertGreaterOrEqual(r1, r2, r3, r4)
            r8.allocator = r9
            long r9 = (long) r10
            long r9 = com.google.android.exoplayer2.C.msToUs(r9)
            r8.minBufferAudioUs = r9
            long r9 = (long) r11
            long r9 = com.google.android.exoplayer2.C.msToUs(r9)
            r8.minBufferVideoUs = r9
            long r9 = (long) r12
            long r9 = com.google.android.exoplayer2.C.msToUs(r9)
            r8.maxBufferUs = r9
            long r9 = (long) r13
            long r9 = com.google.android.exoplayer2.C.msToUs(r9)
            r8.bufferForPlaybackUs = r9
            long r9 = (long) r0
            long r9 = com.google.android.exoplayer2.C.msToUs(r9)
            r8.bufferForPlaybackAfterRebufferUs = r9
            r9 = r15
            r8.targetBufferBytesOverwrite = r9
            r9 = r16
            r8.prioritizeTimeOverSizeThresholds = r9
            long r9 = (long) r1
            long r9 = com.google.android.exoplayer2.C.msToUs(r9)
            r8.backBufferDurationUs = r9
            r9 = r18
            r8.retainBackBufferFromKeyframe = r9
            return
    }

    @java.lang.Deprecated
    public DefaultLoadControl(com.google.android.exoplayer2.upstream.DefaultAllocator r12, int r13, int r14, int r15, int r16, int r17, boolean r18) {
            r11 = this;
            r9 = 0
            r10 = 0
            r3 = r13
            r0 = r11
            r1 = r12
            r2 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static /* synthetic */ void access$000(int r0, int r1, java.lang.String r2, java.lang.String r3) {
            assertGreaterOrEqual(r0, r1, r2, r3)
            return
    }

    private static void assertGreaterOrEqual(int r0, int r1, java.lang.String r2, java.lang.String r3) {
            if (r0 < r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            java.lang.String r2 = " cannot be less than "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0, r1)
            return
    }

    private static int getDefaultBufferSize(int r1) {
            r0 = 131072(0x20000, float:1.83671E-40)
            switch(r1) {
                case 0: goto L14;
                case 1: goto L11;
                case 2: goto Le;
                case 3: goto Ld;
                case 4: goto Ld;
                case 5: goto Ld;
                case 6: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        Lb:
            r1 = 0
            return r1
        Ld:
            return r0
        Le:
            r1 = 32768000(0x1f40000, float:8.9631444E-38)
            return r1
        L11:
            r1 = 3538944(0x360000, float:4.959117E-39)
            return r1
        L14:
            r1 = 36438016(0x22c0000, float:1.2636564E-37)
            return r1
    }

    private static boolean hasVideo(com.google.android.exoplayer2.Renderer[] r4, com.google.android.exoplayer2.trackselection.TrackSelectionArray r5) {
            r0 = 0
            r1 = r0
        L2:
            int r2 = r4.length
            if (r1 >= r2) goto L19
            r2 = r4[r1]
            int r2 = r2.getTrackType()
            r3 = 2
            if (r2 != r3) goto L16
            com.google.android.exoplayer2.trackselection.TrackSelection r2 = r5.get(r1)
            if (r2 == 0) goto L16
            r4 = 1
            return r4
        L16:
            int r1 = r1 + 1
            goto L2
        L19:
            return r0
    }

    private void reset(boolean r2) {
            r1 = this;
            r0 = 0
            r1.targetBufferSize = r0
            r1.isBuffering = r0
            if (r2 == 0) goto Lc
            com.google.android.exoplayer2.upstream.DefaultAllocator r1 = r1.allocator
            r1.reset()
        Lc:
            return
    }

    public int calculateTargetBufferSize(com.google.android.exoplayer2.Renderer[] r3, com.google.android.exoplayer2.trackselection.TrackSelectionArray r4) {
            r2 = this;
            r2 = 0
            r0 = r2
        L2:
            int r1 = r3.length
            if (r2 >= r1) goto L19
            com.google.android.exoplayer2.trackselection.TrackSelection r1 = r4.get(r2)
            if (r1 == 0) goto L16
            r1 = r3[r2]
            int r1 = r1.getTrackType()
            int r1 = getDefaultBufferSize(r1)
            int r0 = r0 + r1
        L16:
            int r2 = r2 + 1
            goto L2
        L19:
            return r0
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public com.google.android.exoplayer2.upstream.Allocator getAllocator() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DefaultAllocator r0 = r0.allocator
            return r0
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public long getBackBufferDurationUs() {
            r2 = this;
            long r0 = r2.backBufferDurationUs
            return r0
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onPrepared() {
            r1 = this;
            r0 = 0
            r1.reset(r0)
            return
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onReleased() {
            r1 = this;
            r0 = 1
            r1.reset(r0)
            return
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onStopped() {
            r1 = this;
            r0 = 1
            r1.reset(r0)
            return
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public void onTracksSelected(com.google.android.exoplayer2.Renderer[] r2, com.google.android.exoplayer2.source.TrackGroupArray r3, com.google.android.exoplayer2.trackselection.TrackSelectionArray r4) {
            r1 = this;
            boolean r3 = hasVideo(r2, r4)
            r1.hasVideo = r3
            int r3 = r1.targetBufferBytesOverwrite
            r0 = -1
            if (r3 != r0) goto Lf
            int r3 = r1.calculateTargetBufferSize(r2, r4)
        Lf:
            r1.targetBufferSize = r3
            com.google.android.exoplayer2.upstream.DefaultAllocator r1 = r1.allocator
            r1.setTargetBufferSize(r3)
            return
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean retainBackBufferFromKeyframe() {
            r0 = this;
            boolean r0 = r0.retainBackBufferFromKeyframe
            return r0
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean shouldContinueLoading(long r9, float r11) {
            r8 = this;
            com.google.android.exoplayer2.upstream.DefaultAllocator r0 = r8.allocator
            int r0 = r0.getTotalBytesAllocated()
            int r1 = r8.targetBufferSize
            r2 = 1
            r3 = 0
            if (r0 < r1) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r3
        Lf:
            boolean r1 = r8.hasVideo
            if (r1 == 0) goto L16
            long r4 = r8.minBufferVideoUs
            goto L18
        L16:
            long r4 = r8.minBufferAudioUs
        L18:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 <= 0) goto L28
            long r4 = com.google.android.exoplayer2.util.Util.getMediaDurationForPlayoutDuration(r4, r11)
            long r6 = r8.maxBufferUs
            long r4 = java.lang.Math.min(r4, r6)
        L28:
            int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r11 >= 0) goto L37
            boolean r9 = r8.prioritizeTimeOverSizeThresholds
            if (r9 != 0) goto L34
            if (r0 != 0) goto L33
            goto L34
        L33:
            r2 = r3
        L34:
            r8.isBuffering = r2
            goto L41
        L37:
            long r1 = r8.maxBufferUs
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r9 >= 0) goto L3f
            if (r0 == 0) goto L41
        L3f:
            r8.isBuffering = r3
        L41:
            boolean r8 = r8.isBuffering
            return r8
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean shouldPrepareNextPeriodForCaching(com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r1, com.google.android.exoplayer2.source.MediaPeriod r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.LoadControl
    public boolean shouldStartPlayback(long r3, float r5, boolean r6) {
            r2 = this;
            long r3 = com.google.android.exoplayer2.util.Util.getPlayoutDurationForMediaDuration(r3, r5)
            if (r6 == 0) goto L9
            long r5 = r2.bufferForPlaybackAfterRebufferUs
            goto Lb
        L9:
            long r5 = r2.bufferForPlaybackUs
        Lb:
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 <= 0) goto L26
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L26
            boolean r3 = r2.prioritizeTimeOverSizeThresholds
            if (r3 != 0) goto L24
            com.google.android.exoplayer2.upstream.DefaultAllocator r3 = r2.allocator
            int r3 = r3.getTotalBytesAllocated()
            int r2 = r2.targetBufferSize
            if (r3 < r2) goto L24
            goto L26
        L24:
            r2 = 0
            return r2
        L26:
            r2 = 1
            return r2
    }
}
