package com.google.android.exoplayer2.text.dvb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DvbDecoder extends com.google.android.exoplayer2.text.SimpleSubtitleDecoder {
    private final com.google.android.exoplayer2.text.dvb.DvbParser parser;

    public DvbDecoder(java.util.List<byte[]> r3) {
            r2 = this;
            java.lang.String r0 = "DvbDecoder"
            r2.<init>(r0)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 0
            java.lang.Object r3 = r3.get(r1)
            byte[] r3 = (byte[]) r3
            r0.<init>(r3)
            int r3 = r0.readUnsignedShort()
            int r0 = r0.readUnsignedShort()
            com.google.android.exoplayer2.text.dvb.DvbParser r1 = new com.google.android.exoplayer2.text.dvb.DvbParser
            r1.<init>(r3, r0)
            r2.parser = r1
            return
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    public com.google.android.exoplayer2.text.Subtitle decode(byte[] r1, int r2, int r3, boolean r4) {
            r0 = this;
            if (r4 == 0) goto L7
            com.google.android.exoplayer2.text.dvb.DvbParser r2 = r0.parser
            r2.reset()
        L7:
            com.google.android.exoplayer2.text.dvb.DvbSubtitle r2 = new com.google.android.exoplayer2.text.dvb.DvbSubtitle
            com.google.android.exoplayer2.text.dvb.DvbParser r0 = r0.parser
            java.util.List r0 = r0.decode(r1, r3)
            r2.<init>(r0)
            return r2
    }
}
