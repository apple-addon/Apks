package com.google.android.exoplayer2.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ColorInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.video.ColorInfo> CREATOR = null;
    public final int colorRange;
    public final int colorSpace;
    public final int colorTransfer;
    private int hashCode;
    public final byte[] hdrStaticInfo;


    static {
            com.google.android.exoplayer2.video.ColorInfo$1 r0 = new com.google.android.exoplayer2.video.ColorInfo$1
            r0.<init>()
            com.google.android.exoplayer2.video.ColorInfo.CREATOR = r0
            return
    }

    public ColorInfo(int r1, int r2, int r3, byte[] r4) {
            r0 = this;
            r0.<init>()
            r0.colorSpace = r1
            r0.colorRange = r2
            r0.colorTransfer = r3
            r0.hdrStaticInfo = r4
            return
    }

    public ColorInfo(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.readInt()
            r1.colorSpace = r0
            int r0 = r2.readInt()
            r1.colorRange = r0
            int r0 = r2.readInt()
            r1.colorTransfer = r0
            boolean r0 = com.google.android.exoplayer2.util.Util.readBoolean(r2)
            if (r0 == 0) goto L20
            byte[] r2 = r2.createByteArray()
            goto L21
        L20:
            r2 = 0
        L21:
            r1.hdrStaticInfo = r2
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
            if (r5 == 0) goto L2f
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.video.ColorInfo> r3 = com.google.android.exoplayer2.video.ColorInfo.class
            if (r3 == r2) goto L10
            goto L2f
        L10:
            com.google.android.exoplayer2.video.ColorInfo r5 = (com.google.android.exoplayer2.video.ColorInfo) r5
            int r2 = r4.colorSpace
            int r3 = r5.colorSpace
            if (r2 != r3) goto L2f
            int r2 = r4.colorRange
            int r3 = r5.colorRange
            if (r2 != r3) goto L2f
            int r2 = r4.colorTransfer
            int r3 = r5.colorTransfer
            if (r2 != r3) goto L2f
            byte[] r4 = r4.hdrStaticInfo
            byte[] r5 = r5.hdrStaticInfo
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L2f
            return r0
        L2f:
            return r1
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.hashCode
            if (r0 != 0) goto L1e
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r2.colorSpace
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.colorRange
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.colorTransfer
            int r0 = r0 + r1
            int r0 = r0 * 31
            byte[] r1 = r2.hdrStaticInfo
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            r2.hashCode = r1
        L1e:
            int r2 = r2.hashCode
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ColorInfo("
            r0.<init>(r1)
            int r1 = r3.colorSpace
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            int r2 = r3.colorRange
            r0.append(r2)
            r0.append(r1)
            int r2 = r3.colorTransfer
            r0.append(r2)
            r0.append(r1)
            byte[] r3 = r3.hdrStaticInfo
            if (r3 == 0) goto L27
            r3 = 1
            goto L28
        L27:
            r3 = 0
        L28:
            java.lang.String r1 = ")"
            java.lang.String r3 = J3.C1340h.b(r0, r3, r1)
            return r3
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.colorSpace
            r1.writeInt(r2)
            int r2 = r0.colorRange
            r1.writeInt(r2)
            int r2 = r0.colorTransfer
            r1.writeInt(r2)
            byte[] r2 = r0.hdrStaticInfo
            if (r2 == 0) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = 0
        L16:
            com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
            byte[] r0 = r0.hdrStaticInfo
            if (r0 == 0) goto L20
            r1.writeByteArray(r0)
        L20:
            return
    }
}
