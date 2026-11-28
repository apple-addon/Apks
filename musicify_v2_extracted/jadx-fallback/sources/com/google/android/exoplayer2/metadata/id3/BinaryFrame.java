package com.google.android.exoplayer2.metadata.id3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinaryFrame extends com.google.android.exoplayer2.metadata.id3.Id3Frame {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.id3.BinaryFrame> CREATOR = null;
    public final byte[] data;


    static {
            com.google.android.exoplayer2.metadata.id3.BinaryFrame$1 r0 = new com.google.android.exoplayer2.metadata.id3.BinaryFrame$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.id3.BinaryFrame.CREATOR = r0
            return
    }

    public BinaryFrame(android.os.Parcel r2) {
            r1 = this;
            java.lang.String r0 = r2.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.<init>(r0)
            byte[] r2 = r2.createByteArray()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Util.castNonNull(r2)
            byte[] r2 = (byte[]) r2
            r1.data = r2
            return
    }

    public BinaryFrame(java.lang.String r1, byte[] r2) {
            r0 = this;
            r0.<init>(r1)
            r0.data = r2
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L27
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.metadata.id3.BinaryFrame> r3 = com.google.android.exoplayer2.metadata.id3.BinaryFrame.class
            if (r3 == r2) goto L10
            goto L27
        L10:
            com.google.android.exoplayer2.metadata.id3.BinaryFrame r5 = (com.google.android.exoplayer2.metadata.id3.BinaryFrame) r5
            java.lang.String r2 = r4.f52527id
            java.lang.String r3 = r5.f52527id
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L27
            byte[] r4 = r4.data
            byte[] r5 = r5.data
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r1
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f52527id
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            byte[] r3 = r3.data
            int r3 = java.util.Arrays.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = r0.f52527id
            r1.writeString(r2)
            byte[] r0 = r0.data
            r1.writeByteArray(r0)
            return
    }
}
