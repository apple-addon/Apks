package com.google.android.exoplayer2.metadata.emsg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EventMessageDecoder implements com.google.android.exoplayer2.metadata.MetadataDecoder {
    public EventMessageDecoder() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    public com.google.android.exoplayer2.metadata.Metadata decode(com.google.android.exoplayer2.metadata.MetadataInputBuffer r4) {
            r3 = this;
            java.nio.ByteBuffer r4 = r4.data
            java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
            byte[] r0 = r4.array()
            int r4 = r4.limit()
            com.google.android.exoplayer2.metadata.Metadata r1 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r2.<init>(r0, r4)
            com.google.android.exoplayer2.metadata.emsg.EventMessage r3 = r3.decode(r2)
            r4 = 1
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r4 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r4]
            r0 = 0
            r4[r0] = r3
            r1.<init>(r4)
            return r1
    }

    public com.google.android.exoplayer2.metadata.emsg.EventMessage decode(com.google.android.exoplayer2.util.ParsableByteArray r9) {
            r8 = this;
            java.lang.String r8 = r9.readNullTerminatedString()
            java.lang.Object r8 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r8)
            r1 = r8
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r8 = r9.readNullTerminatedString()
            java.lang.Object r8 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r8)
            r2 = r8
            java.lang.String r2 = (java.lang.String) r2
            long r3 = r9.readUnsignedInt()
            long r5 = r9.readUnsignedInt()
            byte[] r8 = r9.data
            int r0 = r9.getPosition()
            int r9 = r9.limit()
            byte[] r7 = java.util.Arrays.copyOfRange(r8, r0, r9)
            com.google.android.exoplayer2.metadata.emsg.EventMessage r0 = new com.google.android.exoplayer2.metadata.emsg.EventMessage
            r0.<init>(r1, r2, r3, r5, r7)
            return r0
    }
}
