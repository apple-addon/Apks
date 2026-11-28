package com.google.android.exoplayer2.metadata.emsg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EventMessage implements com.google.android.exoplayer2.metadata.Metadata.Entry {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.emsg.EventMessage> CREATOR = null;
    private static final com.google.android.exoplayer2.Format ID3_FORMAT = null;
    public static final java.lang.String ID3_SCHEME_ID_AOM = "https://aomedia.org/emsg/ID3";
    private static final java.lang.String ID3_SCHEME_ID_APPLE = "https://developer.apple.com/streaming/emsg-id3";
    private static final com.google.android.exoplayer2.Format SCTE35_FORMAT = null;
    public static final java.lang.String SCTE35_SCHEME_ID = "urn:scte:scte35:2014:bin";
    public final long durationMs;
    private int hashCode;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final long f52526id;
    public final byte[] messageData;
    public final java.lang.String schemeIdUri;
    public final java.lang.String value;


    static {
            r0 = 0
            java.lang.String r1 = "application/id3"
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createSampleFormat(r0, r1, r2)
            com.google.android.exoplayer2.metadata.emsg.EventMessage.ID3_FORMAT = r1
            java.lang.String r1 = "application/x-scte35"
            com.google.android.exoplayer2.Format r0 = com.google.android.exoplayer2.Format.createSampleFormat(r0, r1, r2)
            com.google.android.exoplayer2.metadata.emsg.EventMessage.SCTE35_FORMAT = r0
            com.google.android.exoplayer2.metadata.emsg.EventMessage$1 r0 = new com.google.android.exoplayer2.metadata.emsg.EventMessage$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.emsg.EventMessage.CREATOR = r0
            return
    }

    public EventMessage(android.os.Parcel r3) {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = r3.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.schemeIdUri = r0
            java.lang.String r0 = r3.readString()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.value = r0
            long r0 = r3.readLong()
            r2.durationMs = r0
            long r0 = r3.readLong()
            r2.f52526id = r0
            byte[] r3 = r3.createByteArray()
            java.lang.Object r3 = com.google.android.exoplayer2.util.Util.castNonNull(r3)
            byte[] r3 = (byte[]) r3
            r2.messageData = r3
            return
    }

    public EventMessage(java.lang.String r1, java.lang.String r2, long r3, long r5, byte[] r7) {
            r0 = this;
            r0.<init>()
            r0.schemeIdUri = r1
            r0.value = r2
            r0.durationMs = r3
            r0.f52526id = r5
            r0.messageData = r7
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L41
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<com.google.android.exoplayer2.metadata.emsg.EventMessage> r3 = com.google.android.exoplayer2.metadata.emsg.EventMessage.class
            if (r3 == r2) goto L10
            goto L41
        L10:
            com.google.android.exoplayer2.metadata.emsg.EventMessage r7 = (com.google.android.exoplayer2.metadata.emsg.EventMessage) r7
            long r2 = r6.durationMs
            long r4 = r7.durationMs
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L41
            long r2 = r6.f52526id
            long r4 = r7.f52526id
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L41
            java.lang.String r2 = r6.schemeIdUri
            java.lang.String r3 = r7.schemeIdUri
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L41
            java.lang.String r2 = r6.value
            java.lang.String r3 = r7.value
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L41
            byte[] r6 = r6.messageData
            byte[] r7 = r7.messageData
            boolean r6 = java.util.Arrays.equals(r6, r7)
            if (r6 == 0) goto L41
            return r0
        L41:
            return r1
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public byte[] getWrappedMetadataBytes() {
            r1 = this;
            com.google.android.exoplayer2.Format r0 = r1.getWrappedMetadataFormat()
            if (r0 == 0) goto L9
            byte[] r1 = r1.messageData
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public com.google.android.exoplayer2.Format getWrappedMetadataFormat() {
            r2 = this;
            java.lang.String r2 = r2.schemeIdUri
            r2.getClass()
            r0 = -1
            int r1 = r2.hashCode()
            switch(r1) {
                case -1468477611: goto L24;
                case -795945609: goto L19;
                case 1303648457: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L2e
        Le:
            java.lang.String r1 = "https://developer.apple.com/streaming/emsg-id3"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L17
            goto L2e
        L17:
            r0 = 2
            goto L2e
        L19:
            java.lang.String r1 = "https://aomedia.org/emsg/ID3"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L22
            goto L2e
        L22:
            r0 = 1
            goto L2e
        L24:
            java.lang.String r1 = "urn:scte:scte35:2014:bin"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L2d
            goto L2e
        L2d:
            r0 = 0
        L2e:
            switch(r0) {
                case 0: goto L36;
                case 1: goto L33;
                case 2: goto L33;
                default: goto L31;
            }
        L31:
            r2 = 0
            return r2
        L33:
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.metadata.emsg.EventMessage.ID3_FORMAT
            return r2
        L36:
            com.google.android.exoplayer2.Format r2 = com.google.android.exoplayer2.metadata.emsg.EventMessage.SCTE35_FORMAT
            return r2
    }

    public int hashCode() {
            r6 = this;
            int r0 = r6.hashCode
            if (r0 != 0) goto L3c
            java.lang.String r0 = r6.schemeIdUri
            r1 = 0
            if (r0 == 0) goto Le
            int r0 = r0.hashCode()
            goto Lf
        Le:
            r0 = r1
        Lf:
            r2 = 527(0x20f, float:7.38E-43)
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.String r0 = r6.value
            if (r0 == 0) goto L1c
            int r1 = r0.hashCode()
        L1c:
            int r2 = r2 + r1
            int r2 = r2 * 31
            long r0 = r6.durationMs
            r3 = 32
            long r4 = r0 >>> r3
            long r0 = r0 ^ r4
            int r0 = (int) r0
            int r2 = r2 + r0
            int r2 = r2 * 31
            long r0 = r6.f52526id
            long r3 = r0 >>> r3
            long r0 = r0 ^ r3
            int r0 = (int) r0
            int r2 = r2 + r0
            int r2 = r2 * 31
            byte[] r0 = r6.messageData
            int r0 = java.util.Arrays.hashCode(r0)
            int r0 = r0 + r2
            r6.hashCode = r0
        L3c:
            int r6 = r6.hashCode
            return r6
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EMSG: scheme="
            r0.<init>(r1)
            java.lang.String r1 = r3.schemeIdUri
            r0.append(r1)
            java.lang.String r1 = ", id="
            r0.append(r1)
            long r1 = r3.f52526id
            r0.append(r1)
            java.lang.String r1 = ", durationMs="
            r0.append(r1)
            long r1 = r3.durationMs
            r0.append(r1)
            java.lang.String r1 = ", value="
            r0.append(r1)
            java.lang.String r3 = r3.value
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            java.lang.String r4 = r2.schemeIdUri
            r3.writeString(r4)
            java.lang.String r4 = r2.value
            r3.writeString(r4)
            long r0 = r2.durationMs
            r3.writeLong(r0)
            long r0 = r2.f52526id
            r3.writeLong(r0)
            byte[] r2 = r2.messageData
            r3.writeByteArray(r2)
            return
    }
}
