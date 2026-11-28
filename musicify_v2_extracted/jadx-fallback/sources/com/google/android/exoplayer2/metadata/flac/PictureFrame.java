package com.google.android.exoplayer2.metadata.flac;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class PictureFrame implements com.google.android.exoplayer2.metadata.Metadata.Entry {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.flac.PictureFrame> CREATOR = null;
    public final int colors;
    public final int depth;
    public final java.lang.String description;
    public final int height;
    public final java.lang.String mimeType;
    public final byte[] pictureData;
    public final int pictureType;
    public final int width;


    static {
            com.google.android.exoplayer2.metadata.flac.PictureFrame$1 r0 = new com.google.android.exoplayer2.metadata.flac.PictureFrame$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.flac.PictureFrame.CREATOR = r0
            return
    }

    public PictureFrame(int r1, java.lang.String r2, java.lang.String r3, int r4, int r5, int r6, int r7, byte[] r8) {
            r0 = this;
            r0.<init>()
            r0.pictureType = r1
            r0.mimeType = r2
            r0.description = r3
            r0.width = r4
            r0.height = r5
            r0.depth = r6
            r0.colors = r7
            r0.pictureData = r8
            return
    }

    public PictureFrame(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.readInt()
            r1.pictureType = r0
            java.lang.String r0 = r2.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.mimeType = r0
            java.lang.String r0 = r2.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.description = r0
            int r0 = r2.readInt()
            r1.width = r0
            int r0 = r2.readInt()
            r1.height = r0
            int r0 = r2.readInt()
            r1.depth = r0
            int r0 = r2.readInt()
            r1.colors = r0
            byte[] r2 = r2.createByteArray()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Util.castNonNull(r2)
            byte[] r2 = (byte[]) r2
            r1.pictureData = r2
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
            if (r5 == 0) goto L4f
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.metadata.flac.PictureFrame> r3 = com.google.android.exoplayer2.metadata.flac.PictureFrame.class
            if (r3 == r2) goto L10
            goto L4f
        L10:
            com.google.android.exoplayer2.metadata.flac.PictureFrame r5 = (com.google.android.exoplayer2.metadata.flac.PictureFrame) r5
            int r2 = r4.pictureType
            int r3 = r5.pictureType
            if (r2 != r3) goto L4f
            java.lang.String r2 = r4.mimeType
            java.lang.String r3 = r5.mimeType
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L4f
            java.lang.String r2 = r4.description
            java.lang.String r3 = r5.description
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L4f
            int r2 = r4.width
            int r3 = r5.width
            if (r2 != r3) goto L4f
            int r2 = r4.height
            int r3 = r5.height
            if (r2 != r3) goto L4f
            int r2 = r4.depth
            int r3 = r5.depth
            if (r2 != r3) goto L4f
            int r2 = r4.colors
            int r3 = r5.colors
            if (r2 != r3) goto L4f
            byte[] r4 = r4.pictureData
            byte[] r5 = r5.pictureData
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L4f
            return r0
        L4f:
            return r1
    }

    public int hashCode() {
            r3 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r3.pictureType
            int r0 = r0 + r1
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.mimeType
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.description
            int r0 = J3.C.a(r0, r1, r2)
            int r2 = r3.width
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.height
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.depth
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.colors
            int r0 = r0 + r2
            int r0 = r0 * r1
            byte[] r3 = r3.pictureData
            int r3 = java.util.Arrays.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Picture: mimeType="
            r0.<init>(r1)
            java.lang.String r1 = r2.mimeType
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r2 = r2.description
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.pictureType
            r1.writeInt(r2)
            java.lang.String r2 = r0.mimeType
            r1.writeString(r2)
            java.lang.String r2 = r0.description
            r1.writeString(r2)
            int r2 = r0.width
            r1.writeInt(r2)
            int r2 = r0.height
            r1.writeInt(r2)
            int r2 = r0.depth
            r1.writeInt(r2)
            int r2 = r0.colors
            r1.writeInt(r2)
            byte[] r0 = r0.pictureData
            r1.writeByteArray(r0)
            return
    }
}
