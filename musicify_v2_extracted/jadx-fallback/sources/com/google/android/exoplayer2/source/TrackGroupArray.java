package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TrackGroupArray implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.source.TrackGroupArray> CREATOR = null;
    public static final com.google.android.exoplayer2.source.TrackGroupArray EMPTY = null;
    private int hashCode;
    public final int length;
    private final com.google.android.exoplayer2.source.TrackGroup[] trackGroups;


    static {
            com.google.android.exoplayer2.source.TrackGroupArray r0 = new com.google.android.exoplayer2.source.TrackGroupArray
            r1 = 0
            com.google.android.exoplayer2.source.TrackGroup[] r1 = new com.google.android.exoplayer2.source.TrackGroup[r1]
            r0.<init>(r1)
            com.google.android.exoplayer2.source.TrackGroupArray.EMPTY = r0
            com.google.android.exoplayer2.source.TrackGroupArray$1 r0 = new com.google.android.exoplayer2.source.TrackGroupArray$1
            r0.<init>()
            com.google.android.exoplayer2.source.TrackGroupArray.CREATOR = r0
            return
    }

    public TrackGroupArray(android.os.Parcel r4) {
            r3 = this;
            r3.<init>()
            int r0 = r4.readInt()
            r3.length = r0
            com.google.android.exoplayer2.source.TrackGroup[] r0 = new com.google.android.exoplayer2.source.TrackGroup[r0]
            r3.trackGroups = r0
            r0 = 0
        Le:
            int r1 = r3.length
            if (r0 >= r1) goto L25
            com.google.android.exoplayer2.source.TrackGroup[] r1 = r3.trackGroups
            java.lang.Class<com.google.android.exoplayer2.source.TrackGroup> r2 = com.google.android.exoplayer2.source.TrackGroup.class
            java.lang.ClassLoader r2 = r2.getClassLoader()
            android.os.Parcelable r2 = r4.readParcelable(r2)
            com.google.android.exoplayer2.source.TrackGroup r2 = (com.google.android.exoplayer2.source.TrackGroup) r2
            r1[r0] = r2
            int r0 = r0 + 1
            goto Le
        L25:
            return
    }

    public TrackGroupArray(com.google.android.exoplayer2.source.TrackGroup... r1) {
            r0 = this;
            r0.<init>()
            r0.trackGroups = r1
            int r1 = r1.length
            r0.length = r1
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
            java.lang.Class<com.google.android.exoplayer2.source.TrackGroupArray> r3 = com.google.android.exoplayer2.source.TrackGroupArray.class
            if (r3 == r2) goto L10
            goto L23
        L10:
            com.google.android.exoplayer2.source.TrackGroupArray r5 = (com.google.android.exoplayer2.source.TrackGroupArray) r5
            int r2 = r4.length
            int r3 = r5.length
            if (r2 != r3) goto L23
            com.google.android.exoplayer2.source.TrackGroup[] r4 = r4.trackGroups
            com.google.android.exoplayer2.source.TrackGroup[] r5 = r5.trackGroups
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L23
            return r0
        L23:
            return r1
    }

    public com.google.android.exoplayer2.source.TrackGroup get(int r1) {
            r0 = this;
            com.google.android.exoplayer2.source.TrackGroup[] r0 = r0.trackGroups
            r0 = r0[r1]
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.hashCode
            if (r0 != 0) goto Lc
            com.google.android.exoplayer2.source.TrackGroup[] r0 = r1.trackGroups
            int r0 = java.util.Arrays.hashCode(r0)
            r1.hashCode = r0
        Lc:
            int r1 = r1.hashCode
            return r1
    }

    public int indexOf(com.google.android.exoplayer2.source.TrackGroup r3) {
            r2 = this;
            r0 = 0
        L1:
            int r1 = r2.length
            if (r0 >= r1) goto Lf
            com.google.android.exoplayer2.source.TrackGroup[] r1 = r2.trackGroups
            r1 = r1[r0]
            if (r1 != r3) goto Lc
            return r0
        Lc:
            int r0 = r0 + 1
            goto L1
        Lf:
            r2 = -1
            return r2
    }

    public boolean isEmpty() {
            r0 = this;
            int r0 = r0.length
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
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
            com.google.android.exoplayer2.source.TrackGroup[] r1 = r2.trackGroups
            r1 = r1[r0]
            r3.writeParcelable(r1, r4)
            int r0 = r0 + 1
            goto L7
        L15:
            return
    }
}
