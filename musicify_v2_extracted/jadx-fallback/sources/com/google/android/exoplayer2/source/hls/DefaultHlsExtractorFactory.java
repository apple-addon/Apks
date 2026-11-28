package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultHlsExtractorFactory implements com.google.android.exoplayer2.source.hls.HlsExtractorFactory {
    public static final java.lang.String AAC_FILE_EXTENSION = ".aac";
    public static final java.lang.String AC3_FILE_EXTENSION = ".ac3";
    public static final java.lang.String AC4_FILE_EXTENSION = ".ac4";
    public static final java.lang.String CMF_FILE_EXTENSION_PREFIX = ".cmf";
    public static final java.lang.String EC3_FILE_EXTENSION = ".ec3";
    public static final java.lang.String M4_FILE_EXTENSION_PREFIX = ".m4";
    public static final java.lang.String MP3_FILE_EXTENSION = ".mp3";
    public static final java.lang.String MP4_FILE_EXTENSION = ".mp4";
    public static final java.lang.String MP4_FILE_EXTENSION_PREFIX = ".mp4";
    public static final java.lang.String VTT_FILE_EXTENSION = ".vtt";
    public static final java.lang.String WEBVTT_FILE_EXTENSION = ".webvtt";
    private final boolean exposeCea608WhenMissingDeclarations;
    private final int payloadReaderFactoryFlags;

    public DefaultHlsExtractorFactory() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1)
            return
    }

    public DefaultHlsExtractorFactory(int r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.payloadReaderFactoryFlags = r1
            r0.exposeCea608WhenMissingDeclarations = r2
            return
    }

    private static com.google.android.exoplayer2.source.hls.HlsExtractorFactory.Result buildResult(com.google.android.exoplayer2.extractor.Extractor r3) {
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r0 = new com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result
            boolean r1 = r3 instanceof com.google.android.exoplayer2.extractor.ts.AdtsExtractor
            if (r1 != 0) goto L15
            boolean r1 = r3 instanceof com.google.android.exoplayer2.extractor.ts.Ac3Extractor
            if (r1 != 0) goto L15
            boolean r1 = r3 instanceof com.google.android.exoplayer2.extractor.ts.Ac4Extractor
            if (r1 != 0) goto L15
            boolean r1 = r3 instanceof com.google.android.exoplayer2.extractor.mp3.Mp3Extractor
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            goto L16
        L15:
            r1 = 1
        L16:
            boolean r2 = isReusable(r3)
            r0.<init>(r3, r1, r2)
            return r0
    }

    private static com.google.android.exoplayer2.source.hls.HlsExtractorFactory.Result buildResultForSameExtractorType(com.google.android.exoplayer2.extractor.Extractor r1, com.google.android.exoplayer2.Format r2, com.google.android.exoplayer2.util.TimestampAdjuster r3) {
            boolean r0 = r1 instanceof com.google.android.exoplayer2.source.hls.WebvttExtractor
            if (r0 == 0) goto L10
            com.google.android.exoplayer2.source.hls.WebvttExtractor r1 = new com.google.android.exoplayer2.source.hls.WebvttExtractor
            java.lang.String r2 = r2.language
            r1.<init>(r2, r3)
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r1 = buildResult(r1)
            return r1
        L10:
            boolean r2 = r1 instanceof com.google.android.exoplayer2.extractor.ts.AdtsExtractor
            if (r2 == 0) goto L1e
            com.google.android.exoplayer2.extractor.ts.AdtsExtractor r1 = new com.google.android.exoplayer2.extractor.ts.AdtsExtractor
            r1.<init>()
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r1 = buildResult(r1)
            return r1
        L1e:
            boolean r2 = r1 instanceof com.google.android.exoplayer2.extractor.ts.Ac3Extractor
            if (r2 == 0) goto L2c
            com.google.android.exoplayer2.extractor.ts.Ac3Extractor r1 = new com.google.android.exoplayer2.extractor.ts.Ac3Extractor
            r1.<init>()
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r1 = buildResult(r1)
            return r1
        L2c:
            boolean r2 = r1 instanceof com.google.android.exoplayer2.extractor.ts.Ac4Extractor
            if (r2 == 0) goto L3a
            com.google.android.exoplayer2.extractor.ts.Ac4Extractor r1 = new com.google.android.exoplayer2.extractor.ts.Ac4Extractor
            r1.<init>()
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r1 = buildResult(r1)
            return r1
        L3a:
            boolean r1 = r1 instanceof com.google.android.exoplayer2.extractor.mp3.Mp3Extractor
            if (r1 == 0) goto L48
            com.google.android.exoplayer2.extractor.mp3.Mp3Extractor r1 = new com.google.android.exoplayer2.extractor.mp3.Mp3Extractor
            r1.<init>()
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r1 = buildResult(r1)
            return r1
        L48:
            r1 = 0
            return r1
    }

    private com.google.android.exoplayer2.extractor.Extractor createExtractorByFileExtension(android.net.Uri r4, com.google.android.exoplayer2.Format r5, java.util.List<com.google.android.exoplayer2.Format> r6, com.google.android.exoplayer2.util.TimestampAdjuster r7) {
            r3 = this;
            java.lang.String r4 = r4.getLastPathSegment()
            if (r4 != 0) goto L8
            java.lang.String r4 = ""
        L8:
            java.lang.String r0 = r5.sampleMimeType
            java.lang.String r1 = "text/vtt"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto La7
            java.lang.String r0 = ".webvtt"
            boolean r0 = r4.endsWith(r0)
            if (r0 != 0) goto La7
            java.lang.String r0 = ".vtt"
            boolean r0 = r4.endsWith(r0)
            if (r0 == 0) goto L24
            goto La7
        L24:
            java.lang.String r0 = ".aac"
            boolean r0 = r4.endsWith(r0)
            if (r0 == 0) goto L32
            com.google.android.exoplayer2.extractor.ts.AdtsExtractor r3 = new com.google.android.exoplayer2.extractor.ts.AdtsExtractor
            r3.<init>()
            return r3
        L32:
            java.lang.String r0 = ".ac3"
            boolean r0 = r4.endsWith(r0)
            if (r0 != 0) goto La1
            java.lang.String r0 = ".ec3"
            boolean r0 = r4.endsWith(r0)
            if (r0 == 0) goto L43
            goto La1
        L43:
            java.lang.String r0 = ".ac4"
            boolean r0 = r4.endsWith(r0)
            if (r0 == 0) goto L51
            com.google.android.exoplayer2.extractor.ts.Ac4Extractor r3 = new com.google.android.exoplayer2.extractor.ts.Ac4Extractor
            r3.<init>()
            return r3
        L51:
            java.lang.String r0 = ".mp3"
            boolean r0 = r4.endsWith(r0)
            if (r0 == 0) goto L62
            com.google.android.exoplayer2.extractor.mp3.Mp3Extractor r3 = new com.google.android.exoplayer2.extractor.mp3.Mp3Extractor
            r4 = 0
            r5 = 0
            r3.<init>(r4, r5)
            return r3
        L62:
            java.lang.String r0 = ".mp4"
            boolean r1 = r4.endsWith(r0)
            if (r1 != 0) goto L9c
            int r1 = r4.length()
            int r1 = r1 + (-4)
            java.lang.String r2 = ".m4"
            boolean r1 = r4.startsWith(r2, r1)
            if (r1 != 0) goto L9c
            int r1 = r4.length()
            int r1 = r1 + (-5)
            boolean r0 = r4.startsWith(r0, r1)
            if (r0 != 0) goto L9c
            int r0 = r4.length()
            int r0 = r0 + (-5)
            java.lang.String r1 = ".cmf"
            boolean r4 = r4.startsWith(r1, r0)
            if (r4 == 0) goto L93
            goto L9c
        L93:
            int r4 = r3.payloadReaderFactoryFlags
            boolean r3 = r3.exposeCea608WhenMissingDeclarations
            com.google.android.exoplayer2.extractor.ts.TsExtractor r3 = createTsExtractor(r4, r3, r5, r6, r7)
            return r3
        L9c:
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor r3 = createFragmentedMp4Extractor(r7, r5, r6)
            return r3
        La1:
            com.google.android.exoplayer2.extractor.ts.Ac3Extractor r3 = new com.google.android.exoplayer2.extractor.ts.Ac3Extractor
            r3.<init>()
            return r3
        La7:
            com.google.android.exoplayer2.source.hls.WebvttExtractor r3 = new com.google.android.exoplayer2.source.hls.WebvttExtractor
            java.lang.String r4 = r5.language
            r3.<init>(r4, r7)
            return r3
    }

    private static com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor createFragmentedMp4Extractor(com.google.android.exoplayer2.util.TimestampAdjuster r2, com.google.android.exoplayer2.Format r3, java.util.List<com.google.android.exoplayer2.Format> r4) {
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor r0 = new com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor
            boolean r3 = isFmp4Variant(r3)
            if (r3 == 0) goto La
            r3 = 4
            goto Lb
        La:
            r3 = 0
        Lb:
            if (r4 == 0) goto Le
            goto L10
        Le:
            java.util.List r4 = java.util.Collections.EMPTY_LIST
        L10:
            r1 = 0
            r0.<init>(r3, r2, r1, r4)
            return r0
    }

    private static com.google.android.exoplayer2.extractor.ts.TsExtractor createTsExtractor(int r1, boolean r2, com.google.android.exoplayer2.Format r3, java.util.List<com.google.android.exoplayer2.Format> r4, com.google.android.exoplayer2.util.TimestampAdjuster r5) {
            r0 = r1 | 16
            if (r4 == 0) goto L7
            r0 = r1 | 48
            goto L18
        L7:
            if (r2 == 0) goto L16
            java.lang.String r1 = "application/cea-608"
            r2 = 0
            r4 = 0
            com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createTextSampleFormat(r4, r1, r2, r4)
            java.util.List r4 = java.util.Collections.singletonList(r1)
            goto L18
        L16:
            java.util.List r4 = java.util.Collections.EMPTY_LIST
        L18:
            java.lang.String r1 = r3.codecs
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L3c
            java.lang.String r2 = "audio/mp4a-latm"
            java.lang.String r3 = com.google.android.exoplayer2.util.MimeTypes.getAudioMediaMimeType(r1)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L2e
            r0 = r0 | 2
        L2e:
            java.lang.String r2 = "video/avc"
            java.lang.String r1 = com.google.android.exoplayer2.util.MimeTypes.getVideoMediaMimeType(r1)
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L3c
            r0 = r0 | 4
        L3c:
            com.google.android.exoplayer2.extractor.ts.TsExtractor r1 = new com.google.android.exoplayer2.extractor.ts.TsExtractor
            com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory r2 = new com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory
            r2.<init>(r0, r4)
            r3 = 2
            r1.<init>(r3, r5, r2)
            return r1
    }

    private static boolean isFmp4Variant(com.google.android.exoplayer2.Format r4) {
            com.google.android.exoplayer2.metadata.Metadata r4 = r4.metadata
            r0 = 0
            if (r4 != 0) goto L6
            return r0
        L6:
            r1 = r0
        L7:
            int r2 = r4.length()
            if (r1 >= r2) goto L23
            com.google.android.exoplayer2.metadata.Metadata$Entry r2 = r4.get(r1)
            boolean r3 = r2 instanceof com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry
            if (r3 == 0) goto L20
            com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry r2 = (com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry) r2
            java.util.List<com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry$VariantInfo> r4 = r2.variantInfos
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ 1
            return r4
        L20:
            int r1 = r1 + 1
            goto L7
        L23:
            return r0
    }

    private static boolean isReusable(com.google.android.exoplayer2.extractor.Extractor r1) {
            boolean r0 = r1 instanceof com.google.android.exoplayer2.extractor.ts.TsExtractor
            if (r0 != 0) goto Lb
            boolean r1 = r1 instanceof com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor
            if (r1 == 0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            r1 = 1
            return r1
    }

    private static boolean sniffQuietly(com.google.android.exoplayer2.extractor.Extractor r0, com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.lang.InterruptedException, java.io.IOException {
            boolean r0 = r0.sniff(r1)     // Catch: java.lang.Throwable -> L8 java.io.EOFException -> Ld
            r1.resetPeekPosition()
            return r0
        L8:
            r0 = move-exception
            r1.resetPeekPosition()
            throw r0
        Ld:
            r1.resetPeekPosition()
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.source.hls.HlsExtractorFactory
    public com.google.android.exoplayer2.source.hls.HlsExtractorFactory.Result createExtractor(com.google.android.exoplayer2.extractor.Extractor r3, android.net.Uri r4, com.google.android.exoplayer2.Format r5, java.util.List<com.google.android.exoplayer2.Format> r6, com.google.android.exoplayer2.util.TimestampAdjuster r7, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r8, com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.lang.InterruptedException, java.io.IOException {
            r2 = this;
            if (r3 == 0) goto L28
            boolean r8 = isReusable(r3)
            if (r8 == 0) goto Ld
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r2 = buildResult(r3)
            return r2
        Ld:
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r8 = buildResultForSameExtractorType(r3, r5, r7)
            if (r8 == 0) goto L14
            goto L28
        L14:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getSimpleName()
            java.lang.String r4 = "Unexpected previousExtractor type: "
            java.lang.String r3 = r4.concat(r3)
            r2.<init>(r3)
            throw r2
        L28:
            com.google.android.exoplayer2.extractor.Extractor r3 = r2.createExtractorByFileExtension(r4, r5, r6, r7)
            r9.resetPeekPosition()
            boolean r4 = sniffQuietly(r3, r9)
            if (r4 == 0) goto L3a
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r2 = buildResult(r3)
            return r2
        L3a:
            boolean r4 = r3 instanceof com.google.android.exoplayer2.source.hls.WebvttExtractor
            if (r4 != 0) goto L50
            com.google.android.exoplayer2.source.hls.WebvttExtractor r4 = new com.google.android.exoplayer2.source.hls.WebvttExtractor
            java.lang.String r8 = r5.language
            r4.<init>(r8, r7)
            boolean r8 = sniffQuietly(r4, r9)
            if (r8 == 0) goto L50
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r2 = buildResult(r4)
            return r2
        L50:
            boolean r4 = r3 instanceof com.google.android.exoplayer2.extractor.ts.AdtsExtractor
            if (r4 != 0) goto L64
            com.google.android.exoplayer2.extractor.ts.AdtsExtractor r4 = new com.google.android.exoplayer2.extractor.ts.AdtsExtractor
            r4.<init>()
            boolean r8 = sniffQuietly(r4, r9)
            if (r8 == 0) goto L64
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r2 = buildResult(r4)
            return r2
        L64:
            boolean r4 = r3 instanceof com.google.android.exoplayer2.extractor.ts.Ac3Extractor
            if (r4 != 0) goto L78
            com.google.android.exoplayer2.extractor.ts.Ac3Extractor r4 = new com.google.android.exoplayer2.extractor.ts.Ac3Extractor
            r4.<init>()
            boolean r8 = sniffQuietly(r4, r9)
            if (r8 == 0) goto L78
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r2 = buildResult(r4)
            return r2
        L78:
            boolean r4 = r3 instanceof com.google.android.exoplayer2.extractor.ts.Ac4Extractor
            if (r4 != 0) goto L8c
            com.google.android.exoplayer2.extractor.ts.Ac4Extractor r4 = new com.google.android.exoplayer2.extractor.ts.Ac4Extractor
            r4.<init>()
            boolean r8 = sniffQuietly(r4, r9)
            if (r8 == 0) goto L8c
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r2 = buildResult(r4)
            return r2
        L8c:
            boolean r4 = r3 instanceof com.google.android.exoplayer2.extractor.mp3.Mp3Extractor
            if (r4 != 0) goto La3
            com.google.android.exoplayer2.extractor.mp3.Mp3Extractor r4 = new com.google.android.exoplayer2.extractor.mp3.Mp3Extractor
            r8 = 0
            r0 = 0
            r4.<init>(r8, r0)
            boolean r8 = sniffQuietly(r4, r9)
            if (r8 == 0) goto La3
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r2 = buildResult(r4)
            return r2
        La3:
            boolean r4 = r3 instanceof com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor
            if (r4 != 0) goto Lb6
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor r4 = createFragmentedMp4Extractor(r7, r5, r6)
            boolean r8 = sniffQuietly(r4, r9)
            if (r8 == 0) goto Lb6
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r2 = buildResult(r4)
            return r2
        Lb6:
            boolean r4 = r3 instanceof com.google.android.exoplayer2.extractor.ts.TsExtractor
            if (r4 != 0) goto Lcd
            int r4 = r2.payloadReaderFactoryFlags
            boolean r2 = r2.exposeCea608WhenMissingDeclarations
            com.google.android.exoplayer2.extractor.ts.TsExtractor r2 = createTsExtractor(r4, r2, r5, r6, r7)
            boolean r4 = sniffQuietly(r2, r9)
            if (r4 == 0) goto Lcd
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r2 = buildResult(r2)
            return r2
        Lcd:
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory$Result r2 = buildResult(r3)
            return r2
    }
}
