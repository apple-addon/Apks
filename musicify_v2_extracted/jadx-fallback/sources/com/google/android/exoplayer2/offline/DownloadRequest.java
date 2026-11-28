package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DownloadRequest implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.offline.DownloadRequest> CREATOR = null;
    public static final java.lang.String TYPE_DASH = "dash";
    public static final java.lang.String TYPE_HLS = "hls";
    public static final java.lang.String TYPE_PROGRESSIVE = "progressive";
    public static final java.lang.String TYPE_SS = "ss";
    public final java.lang.String customCacheKey;
    public final byte[] data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final java.lang.String f52530id;
    public final java.util.List<com.google.android.exoplayer2.offline.StreamKey> streamKeys;
    public final java.lang.String type;
    public final android.net.Uri uri;


    /* JADX INFO: compiled from: MusicApp */
    public static class UnsupportedRequestException extends java.io.IOException {
        public UnsupportedRequestException() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.google.android.exoplayer2.offline.DownloadRequest$1 r0 = new com.google.android.exoplayer2.offline.DownloadRequest$1
            r0.<init>()
            com.google.android.exoplayer2.offline.DownloadRequest.CREATOR = r0
            return
    }

    public DownloadRequest(android.os.Parcel r5) {
            r4 = this;
            r4.<init>()
            java.lang.String r0 = r5.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r4.f52530id = r0
            java.lang.String r0 = r5.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r4.type = r0
            java.lang.String r0 = r5.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            android.net.Uri r0 = android.net.Uri.parse(r0)
            r4.uri = r0
            int r0 = r5.readInt()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        L35:
            if (r2 >= r0) goto L49
            java.lang.Class<com.google.android.exoplayer2.offline.StreamKey> r3 = com.google.android.exoplayer2.offline.StreamKey.class
            java.lang.ClassLoader r3 = r3.getClassLoader()
            android.os.Parcelable r3 = r5.readParcelable(r3)
            com.google.android.exoplayer2.offline.StreamKey r3 = (com.google.android.exoplayer2.offline.StreamKey) r3
            r1.add(r3)
            int r2 = r2 + 1
            goto L35
        L49:
            java.util.List r0 = java.util.Collections.unmodifiableList(r1)
            r4.streamKeys = r0
            java.lang.String r0 = r5.readString()
            r4.customCacheKey = r0
            byte[] r5 = r5.createByteArray()
            java.lang.Object r5 = com.google.android.exoplayer2.util.Util.castNonNull(r5)
            byte[] r5 = (byte[]) r5
            r4.data = r5
            return
    }

    public DownloadRequest(java.lang.String r4, java.lang.String r5, android.net.Uri r6, java.util.List<com.google.android.exoplayer2.offline.StreamKey> r7, java.lang.String r8, byte[] r9) {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = "dash"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "hls"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "ss"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L31
        L1b:
            if (r8 != 0) goto L1f
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "customCacheKey must be null for type: "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0, r1)
        L31:
            r3.f52530id = r4
            r3.type = r5
            r3.uri = r6
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r7)
            java.util.Collections.sort(r4)
            java.util.List r4 = java.util.Collections.unmodifiableList(r4)
            r3.streamKeys = r4
            r3.customCacheKey = r8
            if (r9 == 0) goto L4f
            int r4 = r9.length
            byte[] r4 = java.util.Arrays.copyOf(r9, r4)
            goto L51
        L4f:
            byte[] r4 = com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY
        L51:
            r3.data = r4
            return
    }

    public com.google.android.exoplayer2.offline.DownloadRequest copyWithId(java.lang.String r8) {
            r7 = this;
            com.google.android.exoplayer2.offline.DownloadRequest r0 = new com.google.android.exoplayer2.offline.DownloadRequest
            java.lang.String r2 = r7.type
            android.net.Uri r3 = r7.uri
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r4 = r7.streamKeys
            java.lang.String r5 = r7.customCacheKey
            byte[] r6 = r7.data
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public com.google.android.exoplayer2.offline.DownloadRequest copyWithMergedRequest(com.google.android.exoplayer2.offline.DownloadRequest r9) {
            r8 = this;
            java.lang.String r0 = r8.f52530id
            java.lang.String r1 = r9.f52530id
            boolean r0 = r0.equals(r1)
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            java.lang.String r0 = r8.type
            java.lang.String r1 = r9.type
            boolean r0 = r0.equals(r1)
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r0 = r8.streamKeys
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4d
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r0 = r9.streamKeys
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L27
            goto L4d
        L27:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r1 = r8.streamKeys
            r0.<init>(r1)
            r1 = 0
        L2f:
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r2 = r9.streamKeys
            int r2 = r2.size()
            if (r1 >= r2) goto L4b
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r2 = r9.streamKeys
            java.lang.Object r2 = r2.get(r1)
            com.google.android.exoplayer2.offline.StreamKey r2 = (com.google.android.exoplayer2.offline.StreamKey) r2
            boolean r3 = r0.contains(r2)
            if (r3 != 0) goto L48
            r0.add(r2)
        L48:
            int r1 = r1 + 1
            goto L2f
        L4b:
            r5 = r0
            goto L50
        L4d:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            goto L4b
        L50:
            com.google.android.exoplayer2.offline.DownloadRequest r1 = new com.google.android.exoplayer2.offline.DownloadRequest
            java.lang.String r2 = r8.f52530id
            java.lang.String r3 = r8.type
            android.net.Uri r4 = r9.uri
            java.lang.String r6 = r9.customCacheKey
            byte[] r7 = r9.data
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof com.google.android.exoplayer2.offline.DownloadRequest
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.exoplayer2.offline.DownloadRequest r4 = (com.google.android.exoplayer2.offline.DownloadRequest) r4
            java.lang.String r0 = r3.f52530id
            java.lang.String r2 = r4.f52530id
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L46
            java.lang.String r0 = r3.type
            java.lang.String r2 = r4.type
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L46
            android.net.Uri r0 = r3.uri
            android.net.Uri r2 = r4.uri
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L46
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r0 = r3.streamKeys
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r2 = r4.streamKeys
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L46
            java.lang.String r0 = r3.customCacheKey
            java.lang.String r2 = r4.customCacheKey
            boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r2)
            if (r0 == 0) goto L46
            byte[] r3 = r3.data
            byte[] r4 = r4.data
            boolean r3 = java.util.Arrays.equals(r3, r4)
            if (r3 == 0) goto L46
            r3 = 1
            return r3
        L46:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.type
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f52530id
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.type
            int r0 = J3.C.a(r0, r1, r2)
            android.net.Uri r2 = r3.uri
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r0 = r3.streamKeys
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r3.customCacheKey
            if (r2 == 0) goto L2e
            int r2 = r2.hashCode()
            goto L2f
        L2e:
            r2 = 0
        L2f:
            int r0 = r0 + r2
            int r0 = r0 * r1
            byte[] r3 = r3.data
            int r3 = java.util.Arrays.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.type
            r0.append(r1)
            java.lang.String r1 = ":"
            r0.append(r1)
            java.lang.String r2 = r2.f52530id
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            java.lang.String r4 = r2.f52530id
            r3.writeString(r4)
            java.lang.String r4 = r2.type
            r3.writeString(r4)
            android.net.Uri r4 = r2.uri
            java.lang.String r4 = r4.toString()
            r3.writeString(r4)
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r4 = r2.streamKeys
            int r4 = r4.size()
            r3.writeInt(r4)
            r4 = 0
            r0 = r4
        L1e:
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r1 = r2.streamKeys
            int r1 = r1.size()
            if (r0 >= r1) goto L34
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r1 = r2.streamKeys
            java.lang.Object r1 = r1.get(r0)
            android.os.Parcelable r1 = (android.os.Parcelable) r1
            r3.writeParcelable(r1, r4)
            int r0 = r0 + 1
            goto L1e
        L34:
            java.lang.String r4 = r2.customCacheKey
            r3.writeString(r4)
            byte[] r2 = r2.data
            r3.writeByteArray(r2)
            return
    }
}
