package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultExtractorsFactory implements com.google.android.exoplayer2.extractor.ExtractorsFactory {
    private static final java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.extractor.Extractor> FLAC_EXTENSION_EXTRACTOR_CONSTRUCTOR = null;
    private int adtsFlags;
    private int amrFlags;
    private boolean constantBitrateSeekingEnabled;
    private int fragmentedMp4Flags;
    private int matroskaFlags;
    private int mp3Flags;
    private int mp4Flags;
    private int tsFlags;
    private int tsMode;

    static {
            r0 = 0
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            java.lang.String r2 = "com.google.android.exoplayer2.ext.flac.FlacLibrary"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            java.lang.String r3 = "isAvailable"
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            java.lang.reflect.Method r2 = r2.getMethod(r3, r5)     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            java.lang.Object r2 = r2.invoke(r0, r3)     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            if (r1 == 0) goto L3a
            java.lang.String r1 = "com.google.android.exoplayer2.ext.flac.FlacExtractor"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            java.lang.Class<com.google.android.exoplayer2.extractor.Extractor> r2 = com.google.android.exoplayer2.extractor.Extractor.class
            java.lang.Class r1 = r1.asSubclass(r2)     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            java.lang.reflect.Constructor r0 = r1.getConstructor(r2)     // Catch: java.lang.Exception -> L31 java.lang.ClassNotFoundException -> L3a
            goto L3a
        L31:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Error instantiating FLAC extension"
            r1.<init>(r2, r0)
            throw r1
        L3a:
            com.google.android.exoplayer2.extractor.DefaultExtractorsFactory.FLAC_EXTENSION_EXTRACTOR_CONSTRUCTOR = r0
            return
    }

    public DefaultExtractorsFactory() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.tsMode = r0
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public synchronized com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r5 = this;
            monitor-enter(r5)
            r0 = 14
            com.google.android.exoplayer2.extractor.Extractor[] r0 = new com.google.android.exoplayer2.extractor.Extractor[r0]     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r1 = new com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor     // Catch: java.lang.Throwable -> L9c
            int r2 = r5.matroskaFlags     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L9c
            r2 = 0
            r0[r2] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor r1 = new com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor     // Catch: java.lang.Throwable -> L9c
            int r3 = r5.fragmentedMp4Flags     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L9c
            r3 = 1
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.mp4.Mp4Extractor r1 = new com.google.android.exoplayer2.extractor.mp4.Mp4Extractor     // Catch: java.lang.Throwable -> L9c
            int r3 = r5.mp4Flags     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L9c
            r3 = 2
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.mp3.Mp3Extractor r1 = new com.google.android.exoplayer2.extractor.mp3.Mp3Extractor     // Catch: java.lang.Throwable -> L9c
            int r3 = r5.mp3Flags     // Catch: java.lang.Throwable -> L9c
            boolean r4 = r5.constantBitrateSeekingEnabled     // Catch: java.lang.Throwable -> L9c
            r3 = r3 | r4
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L9c
            r3 = 3
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.ts.AdtsExtractor r1 = new com.google.android.exoplayer2.extractor.ts.AdtsExtractor     // Catch: java.lang.Throwable -> L9c
            int r3 = r5.adtsFlags     // Catch: java.lang.Throwable -> L9c
            boolean r4 = r5.constantBitrateSeekingEnabled     // Catch: java.lang.Throwable -> L9c
            r3 = r3 | r4
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L9c
            r3 = 4
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.ts.Ac3Extractor r1 = new com.google.android.exoplayer2.extractor.ts.Ac3Extractor     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r3 = 5
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.ts.TsExtractor r1 = new com.google.android.exoplayer2.extractor.ts.TsExtractor     // Catch: java.lang.Throwable -> L9c
            int r3 = r5.tsMode     // Catch: java.lang.Throwable -> L9c
            int r4 = r5.tsFlags     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L9c
            r3 = 6
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.flv.FlvExtractor r1 = new com.google.android.exoplayer2.extractor.flv.FlvExtractor     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r3 = 7
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.ogg.OggExtractor r1 = new com.google.android.exoplayer2.extractor.ogg.OggExtractor     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r3 = 8
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.ts.PsExtractor r1 = new com.google.android.exoplayer2.extractor.ts.PsExtractor     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r3 = 9
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.wav.WavExtractor r1 = new com.google.android.exoplayer2.extractor.wav.WavExtractor     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r3 = 10
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.amr.AmrExtractor r1 = new com.google.android.exoplayer2.extractor.amr.AmrExtractor     // Catch: java.lang.Throwable -> L9c
            int r3 = r5.amrFlags     // Catch: java.lang.Throwable -> L9c
            boolean r4 = r5.constantBitrateSeekingEnabled     // Catch: java.lang.Throwable -> L9c
            r3 = r3 | r4
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L9c
            r3 = 11
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.google.android.exoplayer2.extractor.ts.Ac4Extractor r1 = new com.google.android.exoplayer2.extractor.ts.Ac4Extractor     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r3 = 12
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            java.lang.reflect.Constructor<? extends com.google.android.exoplayer2.extractor.Extractor> r1 = com.google.android.exoplayer2.extractor.DefaultExtractorsFactory.FLAC_EXTENSION_EXTRACTOR_CONSTRUCTOR     // Catch: java.lang.Throwable -> L9c
            r3 = 13
            if (r1 == 0) goto La7
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9e
            java.lang.Object r1 = r1.newInstance(r2)     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9e
            com.google.android.exoplayer2.extractor.Extractor r1 = (com.google.android.exoplayer2.extractor.Extractor) r1     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9e
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c java.lang.Exception -> L9e
            goto Lae
        L9c:
            r0 = move-exception
            goto Lb0
        L9e:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L9c
            java.lang.String r2 = "Unexpected error creating FLAC extractor"
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L9c
            throw r1     // Catch: java.lang.Throwable -> L9c
        La7:
            com.google.android.exoplayer2.extractor.flac.FlacExtractor r1 = new com.google.android.exoplayer2.extractor.flac.FlacExtractor     // Catch: java.lang.Throwable -> L9c
            r1.<init>()     // Catch: java.lang.Throwable -> L9c
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
        Lae:
            monitor-exit(r5)
            return r0
        Lb0:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9c
            throw r0
    }

    public synchronized com.google.android.exoplayer2.extractor.DefaultExtractorsFactory setAdtsExtractorFlags(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.adtsFlags = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return r0
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public synchronized com.google.android.exoplayer2.extractor.DefaultExtractorsFactory setAmrExtractorFlags(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.amrFlags = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return r0
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public synchronized com.google.android.exoplayer2.extractor.DefaultExtractorsFactory setConstantBitrateSeekingEnabled(boolean r1) {
            r0 = this;
            monitor-enter(r0)
            r0.constantBitrateSeekingEnabled = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return r0
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public synchronized com.google.android.exoplayer2.extractor.DefaultExtractorsFactory setFragmentedMp4ExtractorFlags(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.fragmentedMp4Flags = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return r0
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public synchronized com.google.android.exoplayer2.extractor.DefaultExtractorsFactory setMatroskaExtractorFlags(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.matroskaFlags = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return r0
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public synchronized com.google.android.exoplayer2.extractor.DefaultExtractorsFactory setMp3ExtractorFlags(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.mp3Flags = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return r0
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public synchronized com.google.android.exoplayer2.extractor.DefaultExtractorsFactory setMp4ExtractorFlags(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.mp4Flags = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return r0
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public synchronized com.google.android.exoplayer2.extractor.DefaultExtractorsFactory setTsExtractorFlags(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.tsFlags = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return r0
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    public synchronized com.google.android.exoplayer2.extractor.DefaultExtractorsFactory setTsExtractorMode(int r1) {
            r0 = this;
            monitor-enter(r0)
            r0.tsMode = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return r0
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }
}
