package com.google.android.exoplayer2.metadata.id3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ChapterFrame extends com.google.android.exoplayer2.metadata.id3.Id3Frame {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.id3.ChapterFrame> CREATOR = null;
    public static final java.lang.String ID = "CHAP";
    public final java.lang.String chapterId;
    public final long endOffset;
    public final int endTimeMs;
    public final long startOffset;
    public final int startTimeMs;
    private final com.google.android.exoplayer2.metadata.id3.Id3Frame[] subFrames;


    static {
            com.google.android.exoplayer2.metadata.id3.ChapterFrame$1 r0 = new com.google.android.exoplayer2.metadata.id3.ChapterFrame$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.id3.ChapterFrame.CREATOR = r0
            return
    }

    public ChapterFrame(android.os.Parcel r5) {
            r4 = this;
            java.lang.String r0 = "CHAP"
            r4.<init>(r0)
            java.lang.String r0 = r5.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r4.chapterId = r0
            int r0 = r5.readInt()
            r4.startTimeMs = r0
            int r0 = r5.readInt()
            r4.endTimeMs = r0
            long r0 = r5.readLong()
            r4.startOffset = r0
            long r0 = r5.readLong()
            r4.endOffset = r0
            int r0 = r5.readInt()
            com.google.android.exoplayer2.metadata.id3.Id3Frame[] r1 = new com.google.android.exoplayer2.metadata.id3.Id3Frame[r0]
            r4.subFrames = r1
            r1 = 0
        L32:
            if (r1 >= r0) goto L47
            com.google.android.exoplayer2.metadata.id3.Id3Frame[] r2 = r4.subFrames
            java.lang.Class<com.google.android.exoplayer2.metadata.id3.Id3Frame> r3 = com.google.android.exoplayer2.metadata.id3.Id3Frame.class
            java.lang.ClassLoader r3 = r3.getClassLoader()
            android.os.Parcelable r3 = r5.readParcelable(r3)
            com.google.android.exoplayer2.metadata.id3.Id3Frame r3 = (com.google.android.exoplayer2.metadata.id3.Id3Frame) r3
            r2[r1] = r3
            int r1 = r1 + 1
            goto L32
        L47:
            return
    }

    public ChapterFrame(java.lang.String r2, int r3, int r4, long r5, long r7, com.google.android.exoplayer2.metadata.id3.Id3Frame[] r9) {
            r1 = this;
            java.lang.String r0 = "CHAP"
            r1.<init>(r0)
            r1.chapterId = r2
            r1.startTimeMs = r3
            r1.endTimeMs = r4
            r1.startOffset = r5
            r1.endOffset = r7
            r1.subFrames = r9
            return
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L43
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<com.google.android.exoplayer2.metadata.id3.ChapterFrame> r3 = com.google.android.exoplayer2.metadata.id3.ChapterFrame.class
            if (r3 == r2) goto L10
            goto L43
        L10:
            com.google.android.exoplayer2.metadata.id3.ChapterFrame r7 = (com.google.android.exoplayer2.metadata.id3.ChapterFrame) r7
            int r2 = r6.startTimeMs
            int r3 = r7.startTimeMs
            if (r2 != r3) goto L43
            int r2 = r6.endTimeMs
            int r3 = r7.endTimeMs
            if (r2 != r3) goto L43
            long r2 = r6.startOffset
            long r4 = r7.startOffset
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L43
            long r2 = r6.endOffset
            long r4 = r7.endOffset
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L43
            java.lang.String r2 = r6.chapterId
            java.lang.String r3 = r7.chapterId
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L43
            com.google.android.exoplayer2.metadata.id3.Id3Frame[] r6 = r6.subFrames
            com.google.android.exoplayer2.metadata.id3.Id3Frame[] r7 = r7.subFrames
            boolean r6 = java.util.Arrays.equals(r6, r7)
            if (r6 == 0) goto L43
            return r0
        L43:
            return r1
    }

    public com.google.android.exoplayer2.metadata.id3.Id3Frame getSubFrame(int r1) {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.Id3Frame[] r0 = r0.subFrames
            r0 = r0[r1]
            return r0
    }

    public int getSubFrameCount() {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.Id3Frame[] r0 = r0.subFrames
            int r0 = r0.length
            return r0
    }

    public int hashCode() {
            r3 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r3.startTimeMs
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.endTimeMs
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.startOffset
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.endOffset
            int r1 = (int) r1
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.chapterId
            if (r3 == 0) goto L21
            int r3 = r3.hashCode()
            goto L22
        L21:
            r3 = 0
        L22:
            int r0 = r0 + r3
            return r0
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            java.lang.String r5 = r3.chapterId
            r4.writeString(r5)
            int r5 = r3.startTimeMs
            r4.writeInt(r5)
            int r5 = r3.endTimeMs
            r4.writeInt(r5)
            long r0 = r3.startOffset
            r4.writeLong(r0)
            long r0 = r3.endOffset
            r4.writeLong(r0)
            com.google.android.exoplayer2.metadata.id3.Id3Frame[] r5 = r3.subFrames
            int r5 = r5.length
            r4.writeInt(r5)
            com.google.android.exoplayer2.metadata.id3.Id3Frame[] r3 = r3.subFrames
            int r5 = r3.length
            r0 = 0
            r1 = r0
        L24:
            if (r1 >= r5) goto L2e
            r2 = r3[r1]
            r4.writeParcelable(r2, r0)
            int r1 = r1 + 1
            goto L24
        L2e:
            return
    }
}
