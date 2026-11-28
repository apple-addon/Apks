package com.google.android.exoplayer2.metadata.icy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class IcyDecoder implements com.google.android.exoplayer2.metadata.MetadataDecoder {
    private static final java.util.regex.Pattern METADATA_ELEMENT = null;
    private static final java.lang.String STREAM_KEY_NAME = "streamtitle";
    private static final java.lang.String STREAM_KEY_URL = "streamurl";
    private final java.nio.charset.CharsetDecoder iso88591Decoder;
    private final java.nio.charset.CharsetDecoder utf8Decoder;

    static {
            java.lang.String r0 = "(.+?)='(.*?)';"
            r1 = 32
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r1)
            com.google.android.exoplayer2.metadata.icy.IcyDecoder.METADATA_ELEMENT = r0
            return
    }

    public IcyDecoder() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            java.nio.charset.CharsetDecoder r0 = r0.newDecoder()
            r1.utf8Decoder = r0
            java.lang.String r0 = "ISO-8859-1"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            java.nio.charset.CharsetDecoder r0 = r0.newDecoder()
            r1.iso88591Decoder = r0
            return
    }

    private java.lang.String decodeToString(java.nio.ByteBuffer r2) {
            r1 = this;
            java.nio.charset.CharsetDecoder r0 = r1.utf8Decoder     // Catch: java.lang.Throwable -> L13 java.nio.charset.CharacterCodingException -> L1d
            java.nio.CharBuffer r0 = r0.decode(r2)     // Catch: java.lang.Throwable -> L13 java.nio.charset.CharacterCodingException -> L1d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L13 java.nio.charset.CharacterCodingException -> L1d
            java.nio.charset.CharsetDecoder r1 = r1.utf8Decoder
            r1.reset()
            r2.rewind()
            return r0
        L13:
            r0 = move-exception
            java.nio.charset.CharsetDecoder r1 = r1.utf8Decoder
            r1.reset()
            r2.rewind()
            throw r0
        L1d:
            java.nio.charset.CharsetDecoder r0 = r1.utf8Decoder
            r0.reset()
            r2.rewind()
            java.nio.charset.CharsetDecoder r0 = r1.iso88591Decoder     // Catch: java.lang.Throwable -> L38 java.nio.charset.CharacterCodingException -> L42
            java.nio.CharBuffer r0 = r0.decode(r2)     // Catch: java.lang.Throwable -> L38 java.nio.charset.CharacterCodingException -> L42
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L38 java.nio.charset.CharacterCodingException -> L42
            java.nio.charset.CharsetDecoder r1 = r1.iso88591Decoder
            r1.reset()
            r2.rewind()
            return r0
        L38:
            r0 = move-exception
            java.nio.charset.CharsetDecoder r1 = r1.iso88591Decoder
            r1.reset()
            r2.rewind()
            throw r0
        L42:
            java.nio.charset.CharsetDecoder r1 = r1.iso88591Decoder
            r1.reset()
            r2.rewind()
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    public com.google.android.exoplayer2.metadata.Metadata decode(com.google.android.exoplayer2.metadata.MetadataInputBuffer r8) {
            r7 = this;
            r0 = 0
            r1 = 1
            java.nio.ByteBuffer r8 = r8.data
            java.lang.Object r8 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r8)
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            java.lang.String r7 = r7.decodeToString(r8)
            int r2 = r8.limit()
            byte[] r2 = new byte[r2]
            r8.get(r2)
            r8 = 0
            if (r7 != 0) goto L29
            com.google.android.exoplayer2.metadata.Metadata r7 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.icy.IcyInfo r3 = new com.google.android.exoplayer2.metadata.icy.IcyInfo
            r3.<init>(r2, r8, r8)
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r8 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r8[r0] = r3
            r7.<init>(r8)
            return r7
        L29:
            java.util.regex.Pattern r3 = com.google.android.exoplayer2.metadata.icy.IcyDecoder.METADATA_ELEMENT
            java.util.regex.Matcher r7 = r3.matcher(r7)
            r3 = r8
            r4 = r0
        L31:
            boolean r4 = r7.find(r4)
            if (r4 == 0) goto L60
            java.lang.String r4 = r7.group(r1)
            java.lang.String r4 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r4)
            r5 = 2
            java.lang.String r5 = r7.group(r5)
            r4.getClass()
            java.lang.String r6 = "streamurl"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L5a
            java.lang.String r6 = "streamtitle"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L58
            goto L5b
        L58:
            r8 = r5
            goto L5b
        L5a:
            r3 = r5
        L5b:
            int r4 = r7.end()
            goto L31
        L60:
            com.google.android.exoplayer2.metadata.Metadata r7 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.icy.IcyInfo r4 = new com.google.android.exoplayer2.metadata.icy.IcyInfo
            r4.<init>(r2, r8, r3)
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r8 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r8[r0] = r4
            r7.<init>(r8)
            return r7
    }
}
