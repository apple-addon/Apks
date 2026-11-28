package com.google.android.exoplayer2.source.hls.playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class HlsMediaPlaylist extends com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist {
    public static final int METHOD_AES_128 = 1;
    public static final int METHOD_SAMPLE_AES_FMP4 = 3;
    public static final int METHOD_SAMPLE_AES_TS = 2;
    public static final int METHOD_TYPE_NONE = 0;
    public static final int PLAYLIST_TYPE_EVENT = 2;
    public static final int PLAYLIST_TYPE_UNKNOWN = 0;
    public static final int PLAYLIST_TYPE_VOD = 1;
    public final int discontinuitySequence;
    public final long durationUs;
    public final boolean hasDiscontinuitySequence;
    public final boolean hasEndTag;
    public final boolean hasProgramDateTime;
    public final long mediaSequence;
    public final int playlistType;
    public final com.google.android.exoplayer2.drm.DrmInitData protectionSchemes;
    public final java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment> segments;
    public final long startOffsetUs;
    public final long startTimeUs;
    public final long targetDurationUs;
    public final int version;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface MethodType {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface PlaylistType {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Segment implements java.lang.Comparable<java.lang.Long> {
        public final long byterangeLength;
        public final long byterangeOffset;
        public final com.google.android.exoplayer2.drm.DrmInitData drmInitData;
        public final long durationUs;
        public final java.lang.String encryptionIV;
        public final java.lang.String encryptionKeyFormat;
        public final java.lang.String encryptionKeyFormatVersion;
        public final int encryptionMethodType;
        public final java.lang.String fullSegmentEncryptionKeyUri;
        public final boolean hasGapTag;
        public final com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment initializationSegment;
        public boolean persistentKey;
        public final int relativeDiscontinuitySequence;
        public final long relativeStartTimeUs;
        public final java.lang.String title;
        public final java.lang.String url;

        public Segment(java.lang.String r18, long r19, long r21, java.lang.String r23, java.lang.String r24) {
                r17 = this;
                r9 = 0
                r16 = 0
                r2 = 0
                java.lang.String r3 = ""
                r4 = 0
                r6 = -1
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r0 = r17
                r1 = r18
                r12 = r19
                r14 = r21
                r10 = r23
                r11 = r24
                r0.<init>(r1, r2, r3, r4, r6, r7, r9, r10, r11, r12, r14, r16)
                return
        }

        public Segment(java.lang.String r22, long r23, long r25, java.lang.String r27, java.lang.String r28, int r29, java.lang.String r30, java.lang.String r31, boolean r32) {
                r21 = this;
                r9 = 0
                r16 = 0
                r2 = 0
                java.lang.String r3 = ""
                r4 = 0
                r6 = -1
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r0 = r21
                r1 = r22
                r12 = r23
                r14 = r25
                r10 = r27
                r11 = r28
                r17 = r29
                r18 = r30
                r19 = r31
                r20 = r32
                r0.<init>(r1, r2, r3, r4, r6, r7, r9, r10, r11, r12, r14, r16, r17, r18, r19, r20)
                return
        }

        public Segment(java.lang.String r1, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment r2, java.lang.String r3, long r4, int r6, long r7, com.google.android.exoplayer2.drm.DrmInitData r9, java.lang.String r10, java.lang.String r11, long r12, long r14, boolean r16) {
                r0 = this;
                r0.<init>()
                r0.url = r1
                r0.initializationSegment = r2
                r0.title = r3
                r0.durationUs = r4
                r0.relativeDiscontinuitySequence = r6
                r0.relativeStartTimeUs = r7
                r0.drmInitData = r9
                r0.fullSegmentEncryptionKeyUri = r10
                r0.encryptionIV = r11
                r0.byterangeOffset = r12
                r0.byterangeLength = r14
                r1 = r16
                r0.hasGapTag = r1
                r1 = 0
                r0.encryptionMethodType = r1
                r1 = 0
                r0.encryptionKeyFormat = r1
                r0.encryptionKeyFormatVersion = r1
                return
        }

        public Segment(java.lang.String r1, com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment r2, java.lang.String r3, long r4, int r6, long r7, com.google.android.exoplayer2.drm.DrmInitData r9, java.lang.String r10, java.lang.String r11, long r12, long r14, boolean r16, int r17, java.lang.String r18, java.lang.String r19, boolean r20) {
                r0 = this;
                r0.<init>()
                r0.url = r1
                r0.initializationSegment = r2
                r0.title = r3
                r0.durationUs = r4
                r0.relativeDiscontinuitySequence = r6
                r0.relativeStartTimeUs = r7
                r0.drmInitData = r9
                r0.fullSegmentEncryptionKeyUri = r10
                r0.encryptionIV = r11
                r0.byterangeOffset = r12
                r0.byterangeLength = r14
                r1 = r16
                r0.hasGapTag = r1
                r1 = r17
                r0.encryptionMethodType = r1
                r1 = r18
                r0.encryptionKeyFormat = r1
                r1 = r19
                r0.encryptionKeyFormatVersion = r1
                r1 = r20
                r0.persistentKey = r1
                return
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(java.lang.Long r5) {
                r4 = this;
                long r0 = r4.relativeStartTimeUs
                long r2 = r5.longValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto Lc
                r4 = 1
                return r4
            Lc:
                long r0 = r4.relativeStartTimeUs
                long r4 = r5.longValue()
                int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r4 >= 0) goto L18
                r4 = -1
                return r4
            L18:
                r4 = 0
                return r4
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Long r1) {
                r0 = this;
                java.lang.Long r1 = (java.lang.Long) r1
                int r0 = r0.compareTo2(r1)
                return r0
        }
    }

    public HlsMediaPlaylist(int r3, java.lang.String r4, java.util.List<java.lang.String> r5, long r6, long r8, boolean r10, int r11, long r12, int r14, long r15, boolean r17, boolean r18, boolean r19, com.google.android.exoplayer2.drm.DrmInitData r20, java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment> r21) {
            r2 = this;
            r0 = r17
            r2.<init>(r4, r5, r0)
            r2.playlistType = r3
            r2.startTimeUs = r8
            r2.hasDiscontinuitySequence = r10
            r2.discontinuitySequence = r11
            r2.mediaSequence = r12
            r2.version = r14
            r3 = r15
            r2.targetDurationUs = r3
            r3 = r18
            r2.hasEndTag = r3
            r3 = r19
            r2.hasProgramDateTime = r3
            r3 = r20
            r2.protectionSchemes = r3
            java.util.List r3 = java.util.Collections.unmodifiableList(r21)
            r2.segments = r3
            boolean r3 = r21.isEmpty()
            r4 = 0
            if (r3 != 0) goto L3f
            r3 = 1
            r8 = r21
            java.lang.Object r3 = J3.C1366x.b(r3, r8)
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment r3 = (com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist.Segment) r3
            long r8 = r3.relativeStartTimeUs
            long r0 = r3.durationUs
            long r8 = r8 + r0
            r2.durationUs = r8
            goto L41
        L3f:
            r2.durationUs = r4
        L41:
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 != 0) goto L4c
            r6 = r8
            goto L54
        L4c:
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 < 0) goto L51
            goto L54
        L51:
            long r3 = r2.durationUs
            long r6 = r6 + r3
        L54:
            r2.startOffsetUs = r6
            return
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    public com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist copy(java.util.List<com.google.android.exoplayer2.offline.StreamKey> r1) {
            r0 = this;
            return r0
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* JADX INFO: renamed from: copy, reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist copy2(java.util.List r1) {
            r0 = this;
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r0 = r0.copy(r1)
            return r0
    }

    public com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist copyWith(long r21, int r23) {
            r20 = this;
            r0 = r20
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r1 = new com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist
            r2 = r1
            int r1 = r0.playlistType
            r3 = r2
            java.lang.String r2 = r0.baseUri
            r4 = r3
            java.util.List<java.lang.String> r3 = r0.tags
            r6 = r4
            long r4 = r0.startOffsetUs
            long r10 = r0.mediaSequence
            int r12 = r0.version
            long r13 = r0.targetDurationUs
            boolean r15 = r0.hasIndependentSegments
            boolean r7 = r0.hasEndTag
            boolean r8 = r0.hasProgramDateTime
            com.google.android.exoplayer2.drm.DrmInitData r9 = r0.protectionSchemes
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r0 = r0.segments
            r17 = r8
            r8 = 1
            r19 = r0
            r0 = r6
            r16 = r7
            r18 = r9
            r6 = r21
            r9 = r23
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r12, r13, r15, r16, r17, r18, r19)
            return r0
    }

    public com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist copyWithEndTag() {
            r22 = this;
            r0 = r22
            boolean r1 = r0.hasEndTag
            if (r1 == 0) goto L7
            return r0
        L7:
            com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r2 = new com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist
            int r3 = r0.playlistType
            java.lang.String r4 = r0.baseUri
            java.util.List<java.lang.String> r5 = r0.tags
            long r6 = r0.startOffsetUs
            long r8 = r0.startTimeUs
            boolean r10 = r0.hasDiscontinuitySequence
            int r11 = r0.discontinuitySequence
            long r12 = r0.mediaSequence
            int r14 = r0.version
            r15 = r2
            long r1 = r0.targetDurationUs
            r16 = r1
            boolean r1 = r0.hasIndependentSegments
            boolean r2 = r0.hasProgramDateTime
            r18 = r1
            com.google.android.exoplayer2.drm.DrmInitData r1 = r0.protectionSchemes
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r0 = r0.segments
            r19 = r2
            r2 = r15
            r15 = r16
            r17 = r18
            r18 = 1
            r21 = r0
            r20 = r1
            r2.<init>(r3, r4, r5, r6, r8, r10, r11, r12, r14, r15, r17, r18, r19, r20, r21)
            return r2
    }

    public long getEndTimeUs() {
            r4 = this;
            long r0 = r4.startTimeUs
            long r2 = r4.durationUs
            long r0 = r0 + r2
            return r0
    }

    public boolean isNewerThan(com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist r7) {
            r6 = this;
            r0 = 1
            if (r7 == 0) goto L2c
            long r1 = r6.mediaSequence
            long r3 = r7.mediaSequence
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto Lc
            goto L2c
        Lc:
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 0
            if (r1 >= 0) goto L12
            return r2
        L12:
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r1 = r6.segments
            int r1 = r1.size()
            java.util.List<com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$Segment> r3 = r7.segments
            int r3 = r3.size()
            if (r1 > r3) goto L2c
            if (r1 != r3) goto L2b
            boolean r6 = r6.hasEndTag
            if (r6 == 0) goto L2b
            boolean r6 = r7.hasEndTag
            if (r6 != 0) goto L2b
            goto L2c
        L2b:
            return r2
        L2c:
            return r0
    }
}
