package com.google.android.exoplayer2.metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Metadata implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.Metadata> CREATOR = null;
    private final com.google.android.exoplayer2.metadata.Metadata.Entry[] entries;


    /* JADX INFO: compiled from: MusicApp */
    public interface Entry extends android.os.Parcelable {
        default byte[] getWrappedMetadataBytes() {
                r0 = this;
                r0 = 0
                return r0
        }

        default com.google.android.exoplayer2.Format getWrappedMetadataFormat() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    static {
            com.google.android.exoplayer2.metadata.Metadata$1 r0 = new com.google.android.exoplayer2.metadata.Metadata$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.Metadata.CREATOR = r0
            return
    }

    public Metadata(android.os.Parcel r4) {
            r3 = this;
            r3.<init>()
            int r0 = r4.readInt()
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r0 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r0]
            r3.entries = r0
            r0 = 0
        Lc:
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r1 = r3.entries
            int r2 = r1.length
            if (r0 >= r2) goto L22
            java.lang.Class<com.google.android.exoplayer2.metadata.Metadata$Entry> r2 = com.google.android.exoplayer2.metadata.Metadata.Entry.class
            java.lang.ClassLoader r2 = r2.getClassLoader()
            android.os.Parcelable r2 = r4.readParcelable(r2)
            com.google.android.exoplayer2.metadata.Metadata$Entry r2 = (com.google.android.exoplayer2.metadata.Metadata.Entry) r2
            r1[r0] = r2
            int r0 = r0 + 1
            goto Lc
        L22:
            return
    }

    public Metadata(java.util.List<? extends com.google.android.exoplayer2.metadata.Metadata.Entry> r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.size()
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r0 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r0]
            r1.entries = r0
            r2.toArray(r0)
            return
    }

    public Metadata(com.google.android.exoplayer2.metadata.Metadata.Entry... r1) {
            r0 = this;
            r0.<init>()
            r0.entries = r1
            return
    }

    public com.google.android.exoplayer2.metadata.Metadata copyWithAppendedEntries(com.google.android.exoplayer2.metadata.Metadata.Entry... r2) {
            r1 = this;
            int r0 = r2.length
            if (r0 != 0) goto L4
            return r1
        L4:
            com.google.android.exoplayer2.metadata.Metadata r0 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r1 = r1.entries
            java.lang.Object[] r1 = com.google.android.exoplayer2.util.Util.nullSafeArrayConcatenation(r1, r2)
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r1 = (com.google.android.exoplayer2.metadata.Metadata.Entry[]) r1
            r0.<init>(r1)
            return r0
    }

    public com.google.android.exoplayer2.metadata.Metadata copyWithAppendedEntriesFrom(com.google.android.exoplayer2.metadata.Metadata r1) {
            r0 = this;
            if (r1 != 0) goto L3
            return r0
        L3:
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r1 = r1.entries
            com.google.android.exoplayer2.metadata.Metadata r0 = r0.copyWithAppendedEntries(r1)
            return r0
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
            java.lang.Class<com.google.android.exoplayer2.metadata.Metadata> r1 = com.google.android.exoplayer2.metadata.Metadata.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            com.google.android.exoplayer2.metadata.Metadata r3 = (com.google.android.exoplayer2.metadata.Metadata) r3
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = r2.entries
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r3 = r3.entries
            boolean r2 = java.util.Arrays.equals(r2, r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public com.google.android.exoplayer2.metadata.Metadata.Entry get(int r1) {
            r0 = this;
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r0 = r0.entries
            r0 = r0[r1]
            return r0
    }

    public int hashCode() {
            r0 = this;
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r0 = r0.entries
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    public int length() {
            r0 = this;
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r0 = r0.entries
            int r0 = r0.length
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "entries="
            r0.<init>(r1)
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = r2.entries
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r5 = r3.entries
            int r5 = r5.length
            r4.writeInt(r5)
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r3 = r3.entries
            int r5 = r3.length
            r0 = 0
            r1 = r0
        Lb:
            if (r1 >= r5) goto L15
            r2 = r3[r1]
            r4.writeParcelable(r2, r0)
            int r1 = r1 + 1
            goto Lb
        L15:
            return
    }
}
