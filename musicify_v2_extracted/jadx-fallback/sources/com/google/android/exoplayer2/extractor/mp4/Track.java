package com.google.android.exoplayer2.extractor.mp4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Track {
    public static final int TRANSFORMATION_CEA608_CDAT = 1;
    public static final int TRANSFORMATION_NONE = 0;
    public final int[] chapterTrackIds;
    public final long durationUs;
    public final long[] editListDurations;
    public final long[] editListMediaTimes;
    public final com.google.android.exoplayer2.Format format;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final int f52515id;
    public final long movieTimescale;
    public final int nalUnitLengthFieldLength;
    private final com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox[] sampleDescriptionEncryptionBoxes;
    public final int sampleTransformation;
    public final long timescale;
    public final int type;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Transformation {
    }

    public Track(int r1, int r2, long r3, long r5, long r7, com.google.android.exoplayer2.Format r9, int r10, com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox[] r11, int r12, long[] r13, long[] r14, int[] r15) {
            r0 = this;
            r0.<init>()
            r0.f52515id = r1
            r0.type = r2
            r0.timescale = r3
            r0.movieTimescale = r5
            r0.durationUs = r7
            r0.format = r9
            r0.sampleTransformation = r10
            r0.sampleDescriptionEncryptionBoxes = r11
            r0.nalUnitLengthFieldLength = r12
            r0.editListDurations = r13
            r0.editListMediaTimes = r14
            r0.chapterTrackIds = r15
            return
    }

    public com.google.android.exoplayer2.extractor.mp4.Track copyWithFormat(com.google.android.exoplayer2.Format r17) {
            r16 = this;
            r0 = r16
            com.google.android.exoplayer2.extractor.mp4.Track r1 = new com.google.android.exoplayer2.extractor.mp4.Track
            r2 = r1
            int r1 = r0.f52515id
            r3 = r2
            int r2 = r0.type
            r5 = r3
            long r3 = r0.timescale
            r7 = r5
            long r5 = r0.movieTimescale
            r9 = r7
            long r7 = r0.durationUs
            int r10 = r0.sampleTransformation
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox[] r11 = r0.sampleDescriptionEncryptionBoxes
            int r12 = r0.nalUnitLengthFieldLength
            long[] r13 = r0.editListDurations
            long[] r14 = r0.editListMediaTimes
            int[] r15 = r0.chapterTrackIds
            r0 = r9
            r9 = r17
            r0.<init>(r1, r2, r3, r5, r7, r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    public com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox getSampleDescriptionEncryptionBox(int r1) {
            r0 = this;
            com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox[] r0 = r0.sampleDescriptionEncryptionBoxes
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            r0 = r0[r1]
            return r0
    }
}
