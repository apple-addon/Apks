package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TrackGroup implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.source.TrackGroup> CREATOR = null;
    private final com.google.android.exoplayer2.Format[] formats;
    private int hashCode;
    public final int length;


    static {
            com.google.android.exoplayer2.source.TrackGroup$1 r0 = new com.google.android.exoplayer2.source.TrackGroup$1
            r0.<init>()
            com.google.android.exoplayer2.source.TrackGroup.CREATOR = r0
            return
    }

    public TrackGroup(android.os.Parcel r4) {
            r3 = this;
            r3.<init>()
            int r0 = r4.readInt()
            r3.length = r0
            com.google.android.exoplayer2.Format[] r0 = new com.google.android.exoplayer2.Format[r0]
            r3.formats = r0
            r0 = 0
        Le:
            int r1 = r3.length
            if (r0 >= r1) goto L25
            com.google.android.exoplayer2.Format[] r1 = r3.formats
            java.lang.Class<com.google.android.exoplayer2.Format> r2 = com.google.android.exoplayer2.Format.class
            java.lang.ClassLoader r2 = r2.getClassLoader()
            android.os.Parcelable r2 = r4.readParcelable(r2)
            com.google.android.exoplayer2.Format r2 = (com.google.android.exoplayer2.Format) r2
            r1[r0] = r2
            int r0 = r0 + 1
            goto Le
        L25:
            return
    }

    public TrackGroup(com.google.android.exoplayer2.Format... r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.length
            if (r0 <= 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)
            r1.formats = r2
            int r2 = r2.length
            r1.length = r2
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L23
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.source.TrackGroup> r3 = com.google.android.exoplayer2.source.TrackGroup.class
            if (r3 == r2) goto L10
            goto L23
        L10:
            com.google.android.exoplayer2.source.TrackGroup r5 = (com.google.android.exoplayer2.source.TrackGroup) r5
            int r2 = r4.length
            int r3 = r5.length
            if (r2 != r3) goto L23
            com.google.android.exoplayer2.Format[] r4 = r4.formats
            com.google.android.exoplayer2.Format[] r5 = r5.formats
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L23
            return r0
        L23:
            return r1
    }

    public com.google.android.exoplayer2.Format getFormat(int r1) {
            r0 = this;
            com.google.android.exoplayer2.Format[] r0 = r0.formats
            r0 = r0[r1]
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.hashCode
            if (r0 != 0) goto Lf
            com.google.android.exoplayer2.Format[] r0 = r2.formats
            int r0 = java.util.Arrays.hashCode(r0)
            r1 = 527(0x20f, float:7.38E-43)
            int r1 = r1 + r0
            r2.hashCode = r1
        Lf:
            int r2 = r2.hashCode
            return r2
    }

    public int indexOf(com.google.android.exoplayer2.Format r4) {
            r3 = this;
            r0 = 0
        L1:
            com.google.android.exoplayer2.Format[] r1 = r3.formats
            int r2 = r1.length
            if (r0 >= r2) goto Le
            r1 = r1[r0]
            if (r4 != r1) goto Lb
            return r0
        Lb:
            int r0 = r0 + 1
            goto L1
        Le:
            r3 = -1
            return r3
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            int r4 = r2.length
            r3.writeInt(r4)
            r4 = 0
            r0 = r4
        L7:
            int r1 = r2.length
            if (r0 >= r1) goto L15
            com.google.android.exoplayer2.Format[] r1 = r2.formats
            r1 = r1[r0]
            r3.writeParcelable(r1, r4)
            int r0 = r0 + 1
            goto L7
        L15:
            return
    }
}
