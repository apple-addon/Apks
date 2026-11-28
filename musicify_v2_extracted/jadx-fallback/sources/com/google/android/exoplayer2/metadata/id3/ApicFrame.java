package com.google.android.exoplayer2.metadata.id3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ApicFrame extends com.google.android.exoplayer2.metadata.id3.Id3Frame {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.id3.ApicFrame> CREATOR = null;
    public static final java.lang.String ID = "APIC";
    public final java.lang.String description;
    public final java.lang.String mimeType;
    public final byte[] pictureData;
    public final int pictureType;


    static {
            com.google.android.exoplayer2.metadata.id3.ApicFrame$1 r0 = new com.google.android.exoplayer2.metadata.id3.ApicFrame$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.id3.ApicFrame.CREATOR = r0
            return
    }

    public ApicFrame(android.os.Parcel r2) {
            r1 = this;
            java.lang.String r0 = "APIC"
            r1.<init>(r0)
            java.lang.String r0 = r2.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.mimeType = r0
            java.lang.String r0 = r2.readString()
            r1.description = r0
            int r0 = r2.readInt()
            r1.pictureType = r0
            byte[] r2 = r2.createByteArray()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Util.castNonNull(r2)
            byte[] r2 = (byte[]) r2
            r1.pictureData = r2
            return
    }

    public ApicFrame(java.lang.String r2, java.lang.String r3, int r4, byte[] r5) {
            r1 = this;
            java.lang.String r0 = "APIC"
            r1.<init>(r0)
            r1.mimeType = r2
            r1.description = r3
            r1.pictureType = r4
            r1.pictureData = r5
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L37
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.metadata.id3.ApicFrame> r3 = com.google.android.exoplayer2.metadata.id3.ApicFrame.class
            if (r3 == r2) goto L10
            goto L37
        L10:
            com.google.android.exoplayer2.metadata.id3.ApicFrame r5 = (com.google.android.exoplayer2.metadata.id3.ApicFrame) r5
            int r2 = r4.pictureType
            int r3 = r5.pictureType
            if (r2 != r3) goto L37
            java.lang.String r2 = r4.mimeType
            java.lang.String r3 = r5.mimeType
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L37
            java.lang.String r2 = r4.description
            java.lang.String r3 = r5.description
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L37
            byte[] r4 = r4.pictureData
            byte[] r5 = r5.pictureData
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L37
            return r0
        L37:
            return r1
    }

    public int hashCode() {
            r3 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r3.pictureType
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.mimeType
            r2 = 0
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = r2
        L12:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.description
            if (r1 == 0) goto L1d
            int r2 = r1.hashCode()
        L1d:
            int r0 = r0 + r2
            int r0 = r0 * 31
            byte[] r3 = r3.pictureData
            int r3 = java.util.Arrays.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f52527id
            r0.append(r1)
            java.lang.String r1 = ": mimeType="
            r0.append(r1)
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
            java.lang.String r2 = r0.mimeType
            r1.writeString(r2)
            java.lang.String r2 = r0.description
            r1.writeString(r2)
            int r2 = r0.pictureType
            r1.writeInt(r2)
            byte[] r0 = r0.pictureData
            r1.writeByteArray(r0)
            return
    }
}
