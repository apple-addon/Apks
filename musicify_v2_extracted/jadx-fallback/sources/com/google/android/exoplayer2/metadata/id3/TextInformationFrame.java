package com.google.android.exoplayer2.metadata.id3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TextInformationFrame extends com.google.android.exoplayer2.metadata.id3.Id3Frame {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.id3.TextInformationFrame> CREATOR = null;
    public final java.lang.String description;
    public final java.lang.String value;


    static {
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame$1 r0 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame.CREATOR = r0
            return
    }

    public TextInformationFrame(android.os.Parcel r2) {
            r1 = this;
            java.lang.String r0 = r2.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.<init>(r0)
            java.lang.String r0 = r2.readString()
            r1.description = r0
            java.lang.String r2 = r2.readString()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Util.castNonNull(r2)
            java.lang.String r2 = (java.lang.String) r2
            r1.value = r2
            return
    }

    public TextInformationFrame(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1)
            r0.description = r2
            r0.value = r3
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L31
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.metadata.id3.TextInformationFrame> r3 = com.google.android.exoplayer2.metadata.id3.TextInformationFrame.class
            if (r3 == r2) goto L10
            goto L31
        L10:
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r5 = (com.google.android.exoplayer2.metadata.id3.TextInformationFrame) r5
            java.lang.String r2 = r4.f52527id
            java.lang.String r3 = r5.f52527id
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L31
            java.lang.String r2 = r4.description
            java.lang.String r3 = r5.description
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L31
            java.lang.String r4 = r4.value
            java.lang.String r5 = r5.value
            boolean r4 = com.google.android.exoplayer2.util.Util.areEqual(r4, r5)
            if (r4 == 0) goto L31
            return r0
        L31:
            return r1
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f52527id
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            java.lang.String r1 = r4.description
            r3 = 0
            if (r1 == 0) goto L14
            int r1 = r1.hashCode()
            goto L15
        L14:
            r1 = r3
        L15:
            int r0 = r0 + r1
            int r0 = r0 * r2
            java.lang.String r4 = r4.value
            if (r4 == 0) goto L1f
            int r3 = r4.hashCode()
        L1f:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f52527id
            r0.append(r1)
            java.lang.String r1 = ": description="
            r0.append(r1)
            java.lang.String r1 = r2.description
            r0.append(r1)
            java.lang.String r1 = ": value="
            r0.append(r1)
            java.lang.String r2 = r2.value
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = r0.f52527id
            r1.writeString(r2)
            java.lang.String r2 = r0.description
            r1.writeString(r2)
            java.lang.String r0 = r0.value
            r1.writeString(r0)
            return
    }
}
