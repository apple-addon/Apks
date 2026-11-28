package com.google.android.exoplayer2.metadata.flac;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class VorbisComment implements com.google.android.exoplayer2.metadata.Metadata.Entry {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.flac.VorbisComment> CREATOR = null;
    public final java.lang.String key;
    public final java.lang.String value;


    static {
            com.google.android.exoplayer2.metadata.flac.VorbisComment$1 r0 = new com.google.android.exoplayer2.metadata.flac.VorbisComment$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.flac.VorbisComment.CREATOR = r0
            return
    }

    public VorbisComment(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = r2.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r1.key = r0
            java.lang.String r2 = r2.readString()
            java.lang.Object r2 = com.google.android.exoplayer2.util.Util.castNonNull(r2)
            java.lang.String r2 = (java.lang.String) r2
            r1.value = r2
            return
    }

    public VorbisComment(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.key = r1
            r0.value = r2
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
            if (r5 == 0) goto L27
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.metadata.flac.VorbisComment> r3 = com.google.android.exoplayer2.metadata.flac.VorbisComment.class
            if (r3 == r2) goto L10
            goto L27
        L10:
            com.google.android.exoplayer2.metadata.flac.VorbisComment r5 = (com.google.android.exoplayer2.metadata.flac.VorbisComment) r5
            java.lang.String r2 = r4.key
            java.lang.String r3 = r5.key
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L27
            java.lang.String r4 = r4.value
            java.lang.String r5 = r5.value
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r1
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.key
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            java.lang.String r3 = r3.value
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VC: "
            r0.<init>(r1)
            java.lang.String r1 = r2.key
            r0.append(r1)
            java.lang.String r1 = "="
            r0.append(r1)
            java.lang.String r2 = r2.value
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = r0.key
            r1.writeString(r2)
            java.lang.String r0 = r0.value
            r1.writeString(r0)
            return
    }
}
