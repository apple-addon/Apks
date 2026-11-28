package com.google.android.exoplayer2.trackselection;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MappingTrackSelector extends com.google.android.exoplayer2.trackselection.TrackSelector {
    private com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo;

    /* JADX INFO: compiled from: MusicApp */
    public static final class MappedTrackInfo {
        public static final int RENDERER_SUPPORT_EXCEEDS_CAPABILITIES_TRACKS = 2;
        public static final int RENDERER_SUPPORT_NO_TRACKS = 0;
        public static final int RENDERER_SUPPORT_PLAYABLE_TRACKS = 3;
        public static final int RENDERER_SUPPORT_UNSUPPORTED_TRACKS = 1;

        @java.lang.Deprecated
        public final int length;
        private final int rendererCount;
        private final int[][][] rendererFormatSupports;
        private final int[] rendererMixedMimeTypeAdaptiveSupports;
        private final com.google.android.exoplayer2.source.TrackGroupArray[] rendererTrackGroups;
        private final int[] rendererTrackTypes;
        private final com.google.android.exoplayer2.source.TrackGroupArray unmappedTrackGroups;

        public MappedTrackInfo(int[] r1, com.google.android.exoplayer2.source.TrackGroupArray[] r2, int[] r3, int[][][] r4, com.google.android.exoplayer2.source.TrackGroupArray r5) {
                r0 = this;
                r0.<init>()
                r0.rendererTrackTypes = r1
                r0.rendererTrackGroups = r2
                r0.rendererFormatSupports = r4
                r0.rendererMixedMimeTypeAdaptiveSupports = r3
                r0.unmappedTrackGroups = r5
                int r1 = r1.length
                r0.rendererCount = r1
                r0.length = r1
                return
        }

        public int getAdaptiveSupport(int r7, int r8, boolean r9) {
                r6 = this;
                com.google.android.exoplayer2.source.TrackGroupArray[] r0 = r6.rendererTrackGroups
                r0 = r0[r7]
                com.google.android.exoplayer2.source.TrackGroup r0 = r0.get(r8)
                int r0 = r0.length
                int[] r1 = new int[r0]
                r2 = 0
                r3 = r2
            Le:
                if (r2 >= r0) goto L24
                int r4 = r6.getTrackSupport(r7, r8, r2)
                r5 = 4
                if (r4 == r5) goto L1c
                if (r9 == 0) goto L21
                r5 = 3
                if (r4 != r5) goto L21
            L1c:
                int r4 = r3 + 1
                r1[r3] = r2
                r3 = r4
            L21:
                int r2 = r2 + 1
                goto Le
            L24:
                int[] r9 = java.util.Arrays.copyOf(r1, r3)
                int r6 = r6.getAdaptiveSupport(r7, r8, r9)
                return r6
        }

        public int getAdaptiveSupport(int r8, int r9, int[] r10) {
                r7 = this;
                r0 = 0
                r1 = 16
                r2 = 0
                r3 = r1
                r4 = r2
                r1 = r0
                r2 = r1
            L8:
                int r5 = r10.length
                if (r0 >= r5) goto L3c
                r5 = r10[r0]
                com.google.android.exoplayer2.source.TrackGroupArray[] r6 = r7.rendererTrackGroups
                r6 = r6[r8]
                com.google.android.exoplayer2.source.TrackGroup r6 = r6.get(r9)
                com.google.android.exoplayer2.Format r5 = r6.getFormat(r5)
                java.lang.String r5 = r5.sampleMimeType
                int r6 = r2 + 1
                if (r2 != 0) goto L21
                r4 = r5
                goto L28
            L21:
                boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r4, r5)
                r2 = r2 ^ 1
                r1 = r1 | r2
            L28:
                int[][][] r2 = r7.rendererFormatSupports
                r2 = r2[r8]
                r2 = r2[r9]
                r2 = r2[r0]
                int r2 = com.google.android.exoplayer2.RendererCapabilities.getAdaptiveSupport(r2)
                int r3 = java.lang.Math.min(r3, r2)
                int r0 = r0 + 1
                r2 = r6
                goto L8
            L3c:
                if (r1 == 0) goto L47
                int[] r7 = r7.rendererMixedMimeTypeAdaptiveSupports
                r7 = r7[r8]
                int r7 = java.lang.Math.min(r3, r7)
                return r7
            L47:
                return r3
        }

        public int getRendererCount() {
                r0 = this;
                int r0 = r0.rendererCount
                return r0
        }

        public int getRendererSupport(int r10) {
                r9 = this;
                int[][][] r9 = r9.rendererFormatSupports
                r9 = r9[r10]
                int r10 = r9.length
                r0 = 0
                r1 = r0
                r2 = r1
            L8:
                if (r1 >= r10) goto L36
                r3 = r9[r1]
                int r4 = r3.length
                r5 = r0
            Le:
                if (r5 >= r4) goto L33
                r6 = r3[r5]
                int r6 = com.google.android.exoplayer2.RendererCapabilities.getFormatSupport(r6)
                r7 = 1
                if (r6 == 0) goto L2c
                if (r6 == r7) goto L2c
                r8 = 2
                if (r6 == r8) goto L2c
                r7 = 3
                if (r6 == r7) goto L2b
                r9 = 4
                if (r6 != r9) goto L25
                return r7
            L25:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>()
                throw r9
            L2b:
                r7 = r8
            L2c:
                int r2 = java.lang.Math.max(r2, r7)
                int r5 = r5 + 1
                goto Le
            L33:
                int r1 = r1 + 1
                goto L8
            L36:
                return r2
        }

        public int getRendererType(int r1) {
                r0 = this;
                int[] r0 = r0.rendererTrackTypes
                r0 = r0[r1]
                return r0
        }

        @java.lang.Deprecated
        public int getTrackFormatSupport(int r1, int r2, int r3) {
                r0 = this;
                int r0 = r0.getTrackSupport(r1, r2, r3)
                return r0
        }

        public com.google.android.exoplayer2.source.TrackGroupArray getTrackGroups(int r1) {
                r0 = this;
                com.google.android.exoplayer2.source.TrackGroupArray[] r0 = r0.rendererTrackGroups
                r0 = r0[r1]
                return r0
        }

        public int getTrackSupport(int r1, int r2, int r3) {
                r0 = this;
                int[][][] r0 = r0.rendererFormatSupports
                r0 = r0[r1]
                r0 = r0[r2]
                r0 = r0[r3]
                int r0 = com.google.android.exoplayer2.RendererCapabilities.getFormatSupport(r0)
                return r0
        }

        @java.lang.Deprecated
        public int getTrackTypeRendererSupport(int r1) {
                r0 = this;
                int r0 = r0.getTypeSupport(r1)
                return r0
        }

        public int getTypeSupport(int r4) {
                r3 = this;
                r0 = 0
                r1 = r0
            L2:
                int r2 = r3.rendererCount
                if (r0 >= r2) goto L17
                int[] r2 = r3.rendererTrackTypes
                r2 = r2[r0]
                if (r2 != r4) goto L14
                int r2 = r3.getRendererSupport(r0)
                int r1 = java.lang.Math.max(r1, r2)
            L14:
                int r0 = r0 + 1
                goto L2
            L17:
                return r1
        }

        @java.lang.Deprecated
        public com.google.android.exoplayer2.source.TrackGroupArray getUnassociatedTrackGroups() {
                r0 = this;
                com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.getUnmappedTrackGroups()
                return r0
        }

        public com.google.android.exoplayer2.source.TrackGroupArray getUnmappedTrackGroups() {
                r0 = this;
                com.google.android.exoplayer2.source.TrackGroupArray r0 = r0.unmappedTrackGroups
                return r0
        }
    }

    public MappingTrackSelector() {
            r0 = this;
            r0.<init>()
            return
    }

    private static int[] getFormatSupport(com.google.android.exoplayer2.RendererCapabilities r3, com.google.android.exoplayer2.source.TrackGroup r4) throws com.google.android.exoplayer2.ExoPlaybackException {
            int r0 = r4.length
            int[] r0 = new int[r0]
            r1 = 0
        L5:
            int r2 = r4.length
            if (r1 >= r2) goto L16
            com.google.android.exoplayer2.Format r2 = r4.getFormat(r1)
            int r2 = r3.supportsFormat(r2)
            r0[r1] = r2
            int r1 = r1 + 1
            goto L5
        L16:
            return r0
    }

    private static int[] getMixedMimeTypeAdaptationSupports(com.google.android.exoplayer2.RendererCapabilities[] r4) throws com.google.android.exoplayer2.ExoPlaybackException {
            int r0 = r4.length
            int[] r1 = new int[r0]
            r2 = 0
        L4:
            if (r2 >= r0) goto L11
            r3 = r4[r2]
            int r3 = r3.supportsMixedMimeTypeAdaptation()
            r1[r2] = r3
            int r2 = r2 + 1
            goto L4
        L11:
            return r1
    }

    public int findRenderer(com.google.android.exoplayer2.RendererCapabilities[] r10, com.google.android.exoplayer2.source.TrackGroup r11, int[] r12, boolean r13) throws com.google.android.exoplayer2.ExoPlaybackException {
            r9 = this;
            int r9 = r10.length
            r0 = 0
            r1 = 1
            r2 = r0
            r3 = r2
            r4 = r1
        L6:
            int r5 = r10.length
            if (r2 >= r5) goto L3b
            r5 = r10[r2]
            r6 = r0
            r7 = r6
        Ld:
            int r8 = r11.length
            if (r6 >= r8) goto L24
            com.google.android.exoplayer2.Format r8 = r11.getFormat(r6)
            int r8 = r5.supportsFormat(r8)
            int r8 = com.google.android.exoplayer2.RendererCapabilities.getFormatSupport(r8)
            int r7 = java.lang.Math.max(r7, r8)
            int r6 = r6 + 1
            goto Ld
        L24:
            r5 = r12[r2]
            if (r5 != 0) goto L2a
            r5 = r1
            goto L2b
        L2a:
            r5 = r0
        L2b:
            if (r7 > r3) goto L35
            if (r7 != r3) goto L38
            if (r13 == 0) goto L38
            if (r4 != 0) goto L38
            if (r5 == 0) goto L38
        L35:
            r9 = r2
            r4 = r5
            r3 = r7
        L38:
            int r2 = r2 + 1
            goto L6
        L3b:
            return r9
    }

    public final com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo getCurrentMappedTrackInfo() {
            r0 = this;
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo r0 = r0.currentMappedTrackInfo
            return r0
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    public final void onSelectionActivated(java.lang.Object r1) {
            r0 = this;
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo r1 = (com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo) r1
            r0.currentMappedTrackInfo = r1
            return
    }

    public abstract android.util.Pair<com.google.android.exoplayer2.RendererConfiguration[], com.google.android.exoplayer2.trackselection.TrackSelection[]> selectTracks(com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo r1, int[][][] r2, int[] r3, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r4) throws com.google.android.exoplayer2.ExoPlaybackException;

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector
    public final com.google.android.exoplayer2.trackselection.TrackSelectorResult selectTracks(com.google.android.exoplayer2.RendererCapabilities[] r12, com.google.android.exoplayer2.source.TrackGroupArray r13, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r14, com.google.android.exoplayer2.Timeline r15) throws com.google.android.exoplayer2.ExoPlaybackException {
            r11 = this;
            int r15 = r12.length
            int r15 = r13.length
            java.lang.Object r15 = r14.periodUid
            java.util.Objects.toString(r15)
            int r15 = r12.length
            r0 = 1
            int r15 = r15 + r0
            int[] r15 = new int[r15]
            int r1 = r12.length
            int r1 = r1 + r0
            com.google.android.exoplayer2.source.TrackGroup[][] r2 = new com.google.android.exoplayer2.source.TrackGroup[r1][]
            int r3 = r12.length
            int r3 = r3 + r0
            int[][][] r8 = new int[r3][][]
            r3 = 0
            r4 = r3
        L17:
            if (r4 >= r1) goto L26
            int r5 = r13.length
            com.google.android.exoplayer2.source.TrackGroup[] r6 = new com.google.android.exoplayer2.source.TrackGroup[r5]
            r2[r4] = r6
            int[][] r5 = new int[r5][]
            r8[r4] = r5
            int r4 = r4 + 1
            goto L17
        L26:
            int[] r7 = getMixedMimeTypeAdaptationSupports(r12)
            r1 = r3
        L2b:
            int r4 = r13.length
            if (r1 >= r4) goto L65
            com.google.android.exoplayer2.source.TrackGroup r4 = r13.get(r1)
            com.google.android.exoplayer2.Format r5 = r4.getFormat(r3)
            java.lang.String r5 = r5.sampleMimeType
            int r5 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r5)
            r6 = 4
            if (r5 != r6) goto L42
            r5 = r0
            goto L43
        L42:
            r5 = r3
        L43:
            int r5 = r11.findRenderer(r12, r4, r15, r5)
            int r6 = r12.length
            if (r5 != r6) goto L4f
            int r6 = r4.length
            int[] r6 = new int[r6]
            goto L55
        L4f:
            r6 = r12[r5]
            int[] r6 = getFormatSupport(r6, r4)
        L55:
            r9 = r15[r5]
            r10 = r2[r5]
            r10[r9] = r4
            r4 = r8[r5]
            r4[r9] = r6
            int r9 = r9 + r0
            r15[r5] = r9
            int r1 = r1 + 1
            goto L2b
        L65:
            int r13 = r12.length
            com.google.android.exoplayer2.source.TrackGroupArray[] r6 = new com.google.android.exoplayer2.source.TrackGroupArray[r13]
            int r13 = r12.length
            int[] r5 = new int[r13]
        L6b:
            int r13 = r12.length
            if (r3 >= r13) goto L94
            r13 = r15[r3]
            com.google.android.exoplayer2.source.TrackGroupArray r0 = new com.google.android.exoplayer2.source.TrackGroupArray
            r1 = r2[r3]
            java.lang.Object[] r1 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r1, r13)
            com.google.android.exoplayer2.source.TrackGroup[] r1 = (com.google.android.exoplayer2.source.TrackGroup[]) r1
            r0.<init>(r1)
            r6[r3] = r0
            r0 = r8[r3]
            java.lang.Object[] r13 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r0, r13)
            int[][] r13 = (int[][]) r13
            r8[r3] = r13
            r13 = r12[r3]
            int r13 = r13.getTrackType()
            r5[r3] = r13
            int r3 = r3 + 1
            goto L6b
        L94:
            int r13 = r12.length
            r13 = r15[r13]
            com.google.android.exoplayer2.source.TrackGroupArray r9 = new com.google.android.exoplayer2.source.TrackGroupArray
            int r12 = r12.length
            r12 = r2[r12]
            java.lang.Object[] r12 = com.google.android.exoplayer2.util.Util.nullSafeArrayCopy(r12, r13)
            com.google.android.exoplayer2.source.TrackGroup[] r12 = (com.google.android.exoplayer2.source.TrackGroup[]) r12
            r9.<init>(r12)
            com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo r4 = new com.google.android.exoplayer2.trackselection.MappingTrackSelector$MappedTrackInfo
            r4.<init>(r5, r6, r7, r8, r9)
            android.util.Pair r11 = r11.selectTracks(r4, r8, r7, r14)
            com.google.android.exoplayer2.trackselection.TrackSelectorResult r12 = new com.google.android.exoplayer2.trackselection.TrackSelectorResult
            java.lang.Object r13 = r11.first
            com.google.android.exoplayer2.RendererConfiguration[] r13 = (com.google.android.exoplayer2.RendererConfiguration[]) r13
            java.lang.Object r11 = r11.second
            com.google.android.exoplayer2.trackselection.TrackSelection[] r11 = (com.google.android.exoplayer2.trackselection.TrackSelection[]) r11
            r12.<init>(r13, r11, r4)
            return r12
    }
}
