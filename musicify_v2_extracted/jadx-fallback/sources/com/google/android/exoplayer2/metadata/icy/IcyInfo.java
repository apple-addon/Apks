package com.google.android.exoplayer2.metadata.icy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class IcyInfo implements com.google.android.exoplayer2.metadata.Metadata.Entry {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.icy.IcyInfo> CREATOR = null;
    public final byte[] rawMetadata;
    public final java.lang.String title;
    public final java.lang.String url;


    static {
            com.google.android.exoplayer2.metadata.icy.IcyInfo$1 r0 = new com.google.android.exoplayer2.metadata.icy.IcyInfo$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.icy.IcyInfo.CREATOR = r0
            return
    }

    public IcyInfo(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            byte[] r0 = r2.createByteArray()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            byte[] r0 = (byte[]) r0
            r1.rawMetadata = r0
            java.lang.String r0 = r2.readString()
            r1.title = r0
            java.lang.String r2 = r2.readString()
            r1.url = r2
            return
    }

    public IcyInfo(byte[] r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.rawMetadata = r1
            r0.title = r2
            r0.url = r3
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<com.google.android.exoplayer2.metadata.icy.IcyInfo> r1 = com.google.android.exoplayer2.metadata.icy.IcyInfo.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            com.google.android.exoplayer2.metadata.icy.IcyInfo r3 = (com.google.android.exoplayer2.metadata.icy.IcyInfo) r3
            byte[] r2 = r2.rawMetadata
            byte[] r3 = r3.rawMetadata
            boolean r2 = java.util.Arrays.equals(r2, r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public int hashCode() {
            r0 = this;
            byte[] r0 = r0.rawMetadata
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = r5.title
            java.lang.String r1 = r5.url
            byte[] r5 = r5.rawMetadata
            int r5 = r5.length
            java.lang.String r2 = "ICY: title=\""
            java.lang.String r3 = "\", url=\""
            java.lang.String r4 = "\", rawMetadata.length=\""
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            java.lang.String r1 = "\""
            java.lang.String r5 = G8.m.b(r5, r1, r0)
            return r5
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            byte[] r2 = r0.rawMetadata
            r1.writeByteArray(r2)
            java.lang.String r2 = r0.title
            r1.writeString(r2)
            java.lang.String r0 = r0.url
            r1.writeString(r0)
            return
    }
}
