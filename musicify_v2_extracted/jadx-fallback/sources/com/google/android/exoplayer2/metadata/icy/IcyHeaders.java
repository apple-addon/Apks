package com.google.android.exoplayer2.metadata.icy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class IcyHeaders implements com.google.android.exoplayer2.metadata.Metadata.Entry {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.icy.IcyHeaders> CREATOR = null;
    public static final java.lang.String REQUEST_HEADER_ENABLE_METADATA_NAME = "Icy-MetaData";
    public static final java.lang.String REQUEST_HEADER_ENABLE_METADATA_VALUE = "1";
    private static final java.lang.String RESPONSE_HEADER_BITRATE = "icy-br";
    private static final java.lang.String RESPONSE_HEADER_GENRE = "icy-genre";
    private static final java.lang.String RESPONSE_HEADER_METADATA_INTERVAL = "icy-metaint";
    private static final java.lang.String RESPONSE_HEADER_NAME = "icy-name";
    private static final java.lang.String RESPONSE_HEADER_PUB = "icy-pub";
    private static final java.lang.String RESPONSE_HEADER_URL = "icy-url";
    private static final java.lang.String TAG = "IcyHeaders";
    public final int bitrate;
    public final java.lang.String genre;
    public final boolean isPublic;
    public final int metadataInterval;
    public final java.lang.String name;
    public final java.lang.String url;


    static {
            com.google.android.exoplayer2.metadata.icy.IcyHeaders$1 r0 = new com.google.android.exoplayer2.metadata.icy.IcyHeaders$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.icy.IcyHeaders.CREATOR = r0
            return
    }

    public IcyHeaders(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, boolean r6, int r7) {
            r1 = this;
            r1.<init>()
            r0 = -1
            if (r7 == r0) goto Lb
            if (r7 <= 0) goto L9
            goto Lb
        L9:
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r1.bitrate = r2
            r1.genre = r3
            r1.name = r4
            r1.url = r5
            r1.isPublic = r6
            r1.metadataInterval = r7
            return
    }

    public IcyHeaders(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.readInt()
            r1.bitrate = r0
            java.lang.String r0 = r2.readString()
            r1.genre = r0
            java.lang.String r0 = r2.readString()
            r1.name = r0
            java.lang.String r0 = r2.readString()
            r1.url = r0
            boolean r0 = com.google.android.exoplayer2.util.Util.readBoolean(r2)
            r1.isPublic = r0
            int r2 = r2.readInt()
            r1.metadataInterval = r2
            return
    }

    public static com.google.android.exoplayer2.metadata.icy.IcyHeaders parse(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r14) {
            java.lang.String r0 = "Invalid metadata interval: "
            java.lang.String r1 = "Invalid bitrate: "
            java.lang.String r2 = "icy-br"
            java.lang.Object r2 = r14.get(r2)
            java.util.List r2 = (java.util.List) r2
            java.lang.String r3 = "IcyHeaders"
            r4 = 1
            r5 = 0
            r6 = -1
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r2.get(r5)
            java.lang.String r2 = (java.lang.String) r2
            int r7 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L36
            int r7 = r7 * 1000
            if (r7 <= 0) goto L23
            r1 = r4
            goto L34
        L23:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L37
            r8.<init>(r1)     // Catch: java.lang.NumberFormatException -> L37
            r8.append(r2)     // Catch: java.lang.NumberFormatException -> L37
            java.lang.String r1 = r8.toString()     // Catch: java.lang.NumberFormatException -> L37
            com.google.android.exoplayer2.util.Log.w(r3, r1)     // Catch: java.lang.NumberFormatException -> L37
            r1 = r5
            r7 = r6
        L34:
            r8 = r7
            goto L40
        L36:
            r7 = r6
        L37:
            java.lang.String r1 = "Invalid bitrate header: "
            C3.C0993k.i(r1, r2, r3)
            r1 = r5
            goto L34
        L3e:
            r1 = r5
            r8 = r6
        L40:
            java.lang.String r2 = "icy-genre"
            java.lang.Object r2 = r14.get(r2)
            java.util.List r2 = (java.util.List) r2
            r7 = 0
            if (r2 == 0) goto L54
            java.lang.Object r1 = r2.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            r9 = r1
            r1 = r4
            goto L55
        L54:
            r9 = r7
        L55:
            java.lang.String r2 = "icy-name"
            java.lang.Object r2 = r14.get(r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L68
            java.lang.Object r1 = r2.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            r10 = r1
            r1 = r4
            goto L69
        L68:
            r10 = r7
        L69:
            java.lang.String r2 = "icy-url"
            java.lang.Object r2 = r14.get(r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L7c
            java.lang.Object r1 = r2.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            r11 = r1
            r1 = r4
            goto L7d
        L7c:
            r11 = r7
        L7d:
            java.lang.String r2 = "icy-pub"
            java.lang.Object r2 = r14.get(r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L96
            java.lang.Object r1 = r2.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "1"
            boolean r1 = r1.equals(r2)
            r12 = r1
            r1 = r4
            goto L97
        L96:
            r12 = r5
        L97:
            java.lang.String r2 = "icy-metaint"
            java.lang.Object r14 = r14.get(r2)
            java.util.List r14 = (java.util.List) r14
            if (r14 == 0) goto Lc0
            java.lang.Object r14 = r14.get(r5)
            java.lang.String r14 = (java.lang.String) r14
            int r2 = java.lang.Integer.parseInt(r14)     // Catch: java.lang.NumberFormatException -> Lc3
            if (r2 <= 0) goto Laf
            r6 = r2
            goto Lbf
        Laf:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> Lc2
            r4.<init>(r0)     // Catch: java.lang.NumberFormatException -> Lc2
            r4.append(r14)     // Catch: java.lang.NumberFormatException -> Lc2
            java.lang.String r4 = r4.toString()     // Catch: java.lang.NumberFormatException -> Lc2
            com.google.android.exoplayer2.util.Log.w(r3, r4)     // Catch: java.lang.NumberFormatException -> Lc2
            r4 = r1
        Lbf:
            r1 = r4
        Lc0:
            r13 = r6
            goto Lc7
        Lc2:
            r6 = r2
        Lc3:
            C3.C0993k.i(r0, r14, r3)
            goto Lc0
        Lc7:
            if (r1 == 0) goto Lce
            com.google.android.exoplayer2.metadata.icy.IcyHeaders r7 = new com.google.android.exoplayer2.metadata.icy.IcyHeaders
            r7.<init>(r8, r9, r10, r11, r12, r13)
        Lce:
            return r7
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
            if (r5 == 0) goto L43
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.metadata.icy.IcyHeaders> r3 = com.google.android.exoplayer2.metadata.icy.IcyHeaders.class
            if (r3 == r2) goto L10
            goto L43
        L10:
            com.google.android.exoplayer2.metadata.icy.IcyHeaders r5 = (com.google.android.exoplayer2.metadata.icy.IcyHeaders) r5
            int r2 = r4.bitrate
            int r3 = r5.bitrate
            if (r2 != r3) goto L43
            java.lang.String r2 = r4.genre
            java.lang.String r3 = r5.genre
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L43
            java.lang.String r2 = r4.name
            java.lang.String r3 = r5.name
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L43
            java.lang.String r2 = r4.url
            java.lang.String r3 = r5.url
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L43
            boolean r2 = r4.isPublic
            boolean r3 = r5.isPublic
            if (r2 != r3) goto L43
            int r4 = r4.metadataInterval
            int r5 = r5.metadataInterval
            if (r4 != r5) goto L43
            return r0
        L43:
            return r1
    }

    public int hashCode() {
            r3 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r3.bitrate
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.genre
            r2 = 0
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = r2
        L12:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.name
            if (r1 == 0) goto L1e
            int r1 = r1.hashCode()
            goto L1f
        L1e:
            r1 = r2
        L1f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.url
            if (r1 == 0) goto L2a
            int r2 = r1.hashCode()
        L2a:
            int r0 = r0 + r2
            int r0 = r0 * 31
            boolean r1 = r3.isPublic
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r3 = r3.metadataInterval
            int r0 = r0 + r3
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IcyHeaders: name=\""
            r0.<init>(r1)
            java.lang.String r1 = r2.name
            r0.append(r1)
            java.lang.String r1 = "\", genre=\""
            r0.append(r1)
            java.lang.String r1 = r2.genre
            r0.append(r1)
            java.lang.String r1 = "\", bitrate="
            r0.append(r1)
            int r1 = r2.bitrate
            r0.append(r1)
            java.lang.String r1 = ", metadataInterval="
            r0.append(r1)
            int r2 = r2.metadataInterval
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            int r2 = r0.bitrate
            r1.writeInt(r2)
            java.lang.String r2 = r0.genre
            r1.writeString(r2)
            java.lang.String r2 = r0.name
            r1.writeString(r2)
            java.lang.String r2 = r0.url
            r1.writeString(r2)
            boolean r2 = r0.isPublic
            com.google.android.exoplayer2.util.Util.writeBoolean(r1, r2)
            int r0 = r0.metadataInterval
            r1.writeInt(r0)
            return
    }
}
