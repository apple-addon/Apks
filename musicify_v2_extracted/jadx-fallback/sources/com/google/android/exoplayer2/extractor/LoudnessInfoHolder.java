package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;", "", "<init>", "()V", "normalizationInfo", "Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;", "value", "", "loudness", "getLoudness", "()F", "setFromMetadata", "", "metadata", "Lcom/google/android/exoplayer2/metadata/Metadata;", "setFromComment", "data", "", "hasLoudnessInfo", "Companion", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoudnessInfoHolder {
    public static final com.google.android.exoplayer2.extractor.LoudnessInfoHolder.Companion Companion = null;
    private static final java.lang.String LOUDNESS_COMMENT_PATTERN = "^ ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})";
    private static final java.lang.String LOUDNESS_DESCRIPTION = "iTunNORM";
    private static final java.lang.String LOUDNESS_DOMAIN = "com.apple.iTunes";
    private static final float REFERENCE_LOUDNESS_LUFS = -16.0f;
    private static final java.lang.String TAG = null;
    private static final float kNormalizationPowerGainCoeff = 1000.0f;
    private float loudness;
    private com.google.android.exoplayer2.extractor.LoudnessInfoHolder.Companion.NormalizationData normalizationInfo;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion;", "", "<init>", "()V", "TAG", "", "LOUDNESS_DOMAIN", "LOUDNESS_DESCRIPTION", "LOUDNESS_COMMENT_PATTERN", "kNormalizationPowerGainCoeff", "", "REFERENCE_LOUDNESS_LUFS", "NormalizationData", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;", "", "avgPerceivedPowerCoeff", "", "maxPerceivedPowerCoeff", "maxPerceivedPowerMsec", "peakAmplitude", "peakAmplitudeMsec", "<init>", "([I[I[I[I[I)V", "getAvgPerceivedPowerCoeff", "()[I", "getMaxPerceivedPowerCoeff", "getMaxPerceivedPowerMsec", "getPeakAmplitude", "getPeakAmplitudeMsec", "equals", "", "other", "hashCode", "", "toString", "", "component1", "component2", "component3", "component4", "component5", "copy", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NormalizationData {
            private final int[] avgPerceivedPowerCoeff;
            private final int[] maxPerceivedPowerCoeff;
            private final int[] maxPerceivedPowerMsec;
            private final int[] peakAmplitude;
            private final int[] peakAmplitudeMsec;

            public NormalizationData(int[] r2, int[] r3, int[] r4, int[] r5, int[] r6) {
                    r1 = this;
                    java.lang.String r0 = "avgPerceivedPowerCoeff"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "maxPerceivedPowerCoeff"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "maxPerceivedPowerMsec"
                    kotlin.jvm.internal.l.g(r4, r0)
                    java.lang.String r0 = "peakAmplitude"
                    kotlin.jvm.internal.l.g(r5, r0)
                    java.lang.String r0 = "peakAmplitudeMsec"
                    kotlin.jvm.internal.l.g(r6, r0)
                    r1.<init>()
                    r1.avgPerceivedPowerCoeff = r2
                    r1.maxPerceivedPowerCoeff = r3
                    r1.maxPerceivedPowerMsec = r4
                    r1.peakAmplitude = r5
                    r1.peakAmplitudeMsec = r6
                    return
            }

            public static /* synthetic */ com.google.android.exoplayer2.extractor.LoudnessInfoHolder.Companion.NormalizationData copy$default(com.google.android.exoplayer2.extractor.LoudnessInfoHolder.Companion.NormalizationData r0, int[] r1, int[] r2, int[] r3, int[] r4, int[] r5, int r6, java.lang.Object r7) {
                    r7 = r6 & 1
                    if (r7 == 0) goto L6
                    int[] r1 = r0.avgPerceivedPowerCoeff
                L6:
                    r7 = r6 & 2
                    if (r7 == 0) goto Lc
                    int[] r2 = r0.maxPerceivedPowerCoeff
                Lc:
                    r7 = r6 & 4
                    if (r7 == 0) goto L12
                    int[] r3 = r0.maxPerceivedPowerMsec
                L12:
                    r7 = r6 & 8
                    if (r7 == 0) goto L18
                    int[] r4 = r0.peakAmplitude
                L18:
                    r6 = r6 & 16
                    if (r6 == 0) goto L1e
                    int[] r5 = r0.peakAmplitudeMsec
                L1e:
                    r6 = r4
                    r7 = r5
                    r4 = r2
                    r5 = r3
                    r2 = r0
                    r3 = r1
                    com.google.android.exoplayer2.extractor.LoudnessInfoHolder$Companion$NormalizationData r0 = r2.copy(r3, r4, r5, r6, r7)
                    return r0
            }

            public final int[] component1() {
                    r0 = this;
                    int[] r0 = r0.avgPerceivedPowerCoeff
                    return r0
            }

            public final int[] component2() {
                    r0 = this;
                    int[] r0 = r0.maxPerceivedPowerCoeff
                    return r0
            }

            public final int[] component3() {
                    r0 = this;
                    int[] r0 = r0.maxPerceivedPowerMsec
                    return r0
            }

            public final int[] component4() {
                    r0 = this;
                    int[] r0 = r0.peakAmplitude
                    return r0
            }

            public final int[] component5() {
                    r0 = this;
                    int[] r0 = r0.peakAmplitudeMsec
                    return r0
            }

            public final com.google.android.exoplayer2.extractor.LoudnessInfoHolder.Companion.NormalizationData copy(int[] r7, int[] r8, int[] r9, int[] r10, int[] r11) {
                    r6 = this;
                    java.lang.String r6 = "avgPerceivedPowerCoeff"
                    kotlin.jvm.internal.l.g(r7, r6)
                    java.lang.String r6 = "maxPerceivedPowerCoeff"
                    kotlin.jvm.internal.l.g(r8, r6)
                    java.lang.String r6 = "maxPerceivedPowerMsec"
                    kotlin.jvm.internal.l.g(r9, r6)
                    java.lang.String r6 = "peakAmplitude"
                    kotlin.jvm.internal.l.g(r10, r6)
                    java.lang.String r6 = "peakAmplitudeMsec"
                    kotlin.jvm.internal.l.g(r11, r6)
                    com.google.android.exoplayer2.extractor.LoudnessInfoHolder$Companion$NormalizationData r0 = new com.google.android.exoplayer2.extractor.LoudnessInfoHolder$Companion$NormalizationData
                    r1 = r7
                    r2 = r8
                    r3 = r9
                    r4 = r10
                    r5 = r11
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r0
            }

            public boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    if (r5 == 0) goto Lb
                    java.lang.Class r1 = r5.getClass()
                    goto Lc
                Lb:
                    r1 = 0
                Lc:
                    java.lang.Class<com.google.android.exoplayer2.extractor.LoudnessInfoHolder$Companion$NormalizationData> r2 = com.google.android.exoplayer2.extractor.LoudnessInfoHolder.Companion.NormalizationData.class
                    boolean r1 = r2.equals(r1)
                    r2 = 0
                    if (r1 != 0) goto L16
                    return r2
                L16:
                    java.lang.String r1 = "null cannot be cast to non-null type com.google.android.exoplayer2.extractor.LoudnessInfoHolder.Companion.NormalizationData"
                    kotlin.jvm.internal.l.e(r5, r1)
                    com.google.android.exoplayer2.extractor.LoudnessInfoHolder$Companion$NormalizationData r5 = (com.google.android.exoplayer2.extractor.LoudnessInfoHolder.Companion.NormalizationData) r5
                    int[] r1 = r4.avgPerceivedPowerCoeff
                    int[] r3 = r5.avgPerceivedPowerCoeff
                    boolean r1 = java.util.Arrays.equals(r1, r3)
                    if (r1 != 0) goto L28
                    return r2
                L28:
                    int[] r1 = r4.maxPerceivedPowerCoeff
                    int[] r3 = r5.maxPerceivedPowerCoeff
                    boolean r1 = java.util.Arrays.equals(r1, r3)
                    if (r1 != 0) goto L33
                    return r2
                L33:
                    int[] r1 = r4.maxPerceivedPowerMsec
                    int[] r3 = r5.maxPerceivedPowerMsec
                    boolean r1 = java.util.Arrays.equals(r1, r3)
                    if (r1 != 0) goto L3e
                    return r2
                L3e:
                    int[] r1 = r4.peakAmplitude
                    int[] r3 = r5.peakAmplitude
                    boolean r1 = java.util.Arrays.equals(r1, r3)
                    if (r1 != 0) goto L49
                    return r2
                L49:
                    int[] r4 = r4.peakAmplitudeMsec
                    int[] r5 = r5.peakAmplitudeMsec
                    boolean r4 = java.util.Arrays.equals(r4, r5)
                    if (r4 != 0) goto L54
                    return r2
                L54:
                    return r0
            }

            public final int[] getAvgPerceivedPowerCoeff() {
                    r0 = this;
                    int[] r0 = r0.avgPerceivedPowerCoeff
                    return r0
            }

            public final int[] getMaxPerceivedPowerCoeff() {
                    r0 = this;
                    int[] r0 = r0.maxPerceivedPowerCoeff
                    return r0
            }

            public final int[] getMaxPerceivedPowerMsec() {
                    r0 = this;
                    int[] r0 = r0.maxPerceivedPowerMsec
                    return r0
            }

            public final int[] getPeakAmplitude() {
                    r0 = this;
                    int[] r0 = r0.peakAmplitude
                    return r0
            }

            public final int[] getPeakAmplitudeMsec() {
                    r0 = this;
                    int[] r0 = r0.peakAmplitudeMsec
                    return r0
            }

            public int hashCode() {
                    r2 = this;
                    int[] r0 = r2.avgPerceivedPowerCoeff
                    int r0 = java.util.Arrays.hashCode(r0)
                    int r0 = r0 * 31
                    int[] r1 = r2.maxPerceivedPowerCoeff
                    int r1 = java.util.Arrays.hashCode(r1)
                    int r1 = r1 + r0
                    int r1 = r1 * 31
                    int[] r0 = r2.maxPerceivedPowerMsec
                    int r0 = java.util.Arrays.hashCode(r0)
                    int r0 = r0 + r1
                    int r0 = r0 * 31
                    int[] r1 = r2.peakAmplitude
                    int r1 = java.util.Arrays.hashCode(r1)
                    int r1 = r1 + r0
                    int r1 = r1 * 31
                    int[] r2 = r2.peakAmplitudeMsec
                    int r2 = java.util.Arrays.hashCode(r2)
                    int r2 = r2 + r1
                    return r2
            }

            public java.lang.String toString() {
                    r5 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "NormalizationData[avgPerceivedPowerCoeff: "
                    r0.<init>(r1)
                    int[] r1 = r5.avgPerceivedPowerCoeff
                    r2 = 0
                    r1 = r1[r2]
                    r0.append(r1)
                    java.lang.String r1 = ", "
                    r0.append(r1)
                    int[] r3 = r5.avgPerceivedPowerCoeff
                    r4 = 1
                    r3 = r3[r4]
                    r0.append(r3)
                    java.lang.String r3 = ", maxPerceivedPowerCoeff: "
                    r0.append(r3)
                    int[] r3 = r5.maxPerceivedPowerCoeff
                    r3 = r3[r2]
                    r0.append(r3)
                    r0.append(r1)
                    int[] r3 = r5.maxPerceivedPowerCoeff
                    r3 = r3[r4]
                    r0.append(r3)
                    java.lang.String r3 = ", maxPerceivedPowerMsec: "
                    r0.append(r3)
                    int[] r3 = r5.maxPerceivedPowerMsec
                    r3 = r3[r2]
                    r0.append(r3)
                    r0.append(r1)
                    int[] r3 = r5.maxPerceivedPowerMsec
                    r3 = r3[r4]
                    r0.append(r3)
                    java.lang.String r3 = ", peakAmplitude: "
                    r0.append(r3)
                    int[] r3 = r5.peakAmplitude
                    r3 = r3[r2]
                    r0.append(r3)
                    r0.append(r1)
                    int[] r3 = r5.peakAmplitude
                    r3 = r3[r4]
                    r0.append(r3)
                    java.lang.String r3 = ", peakAmplitudeMsec: "
                    r0.append(r3)
                    int[] r3 = r5.peakAmplitudeMsec
                    r2 = r3[r2]
                    r0.append(r2)
                    r0.append(r1)
                    int[] r5 = r5.peakAmplitudeMsec
                    r5 = r5[r4]
                    r1 = 93
                    java.lang.String r5 = J3.C1366x.d(r0, r5, r1)
                    return r5
            }
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.google.android.exoplayer2.extractor.LoudnessInfoHolder$Companion r0 = new com.google.android.exoplayer2.extractor.LoudnessInfoHolder$Companion
            r1 = 0
            r0.<init>(r1)
            com.google.android.exoplayer2.extractor.LoudnessInfoHolder.Companion = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.google.android.exoplayer2.extractor.LoudnessInfoHolder> r1 = com.google.android.exoplayer2.extractor.LoudnessInfoHolder.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.i()
            com.google.android.exoplayer2.extractor.LoudnessInfoHolder.TAG = r0
            return
    }

    public LoudnessInfoHolder() {
            r1 = this;
            r1.<init>()
            r0 = 2143289344(0x7fc00000, float:NaN)
            r1.loudness = r0
            return
    }

    private final boolean setFromComment(java.lang.String r11) {
            r10 = this;
            java.lang.String r0 = "^ ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.String r1 = "compile(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = "input"
            kotlin.jvm.internal.l.g(r11, r1)
            java.util.regex.Matcher r0 = r0.matcher(r11)
            java.lang.String r1 = "matcher(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 0
            Gj.k r11 = Gj.p.d(r0, r1, r11)
            if (r11 != 0) goto L22
            goto L131
        L22:
            java.util.List r0 = r11.b()     // Catch: java.lang.NumberFormatException -> L131
            java.util.List r11 = r11.b()     // Catch: java.lang.NumberFormatException -> L131
            bi.a r11 = (p042bi.AbstractC3137a) r11     // Catch: java.lang.NumberFormatException -> L131
            int r11 = r11.d()     // Catch: java.lang.NumberFormatException -> L131
            bi.c r0 = (p042bi.AbstractC3139c) r0     // Catch: java.lang.NumberFormatException -> L131
            bi.c$d r2 = new bi.c$d     // Catch: java.lang.NumberFormatException -> L131
            r3 = 1
            r2.<init>(r0, r3, r11)     // Catch: java.lang.NumberFormatException -> L131
            com.google.android.exoplayer2.extractor.LoudnessInfoHolder$Companion$NormalizationData r4 = new com.google.android.exoplayer2.extractor.LoudnessInfoHolder$Companion$NormalizationData     // Catch: java.lang.NumberFormatException -> L131
            java.lang.Object r11 = r2.get(r1)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.NumberFormatException -> L131
            r0 = 16
            int r11 = java.lang.Integer.parseInt(r11, r0)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.Object r5 = r2.get(r3)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.NumberFormatException -> L131
            int r5 = java.lang.Integer.parseInt(r5, r0)     // Catch: java.lang.NumberFormatException -> L131
            int[] r5 = new int[]{r11, r5}     // Catch: java.lang.NumberFormatException -> L131
            r11 = 2
            java.lang.Object r11 = r2.get(r11)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.NumberFormatException -> L131
            int r11 = java.lang.Integer.parseInt(r11, r0)     // Catch: java.lang.NumberFormatException -> L131
            r6 = 3
            java.lang.Object r6 = r2.get(r6)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.NumberFormatException -> L131
            int r6 = java.lang.Integer.parseInt(r6, r0)     // Catch: java.lang.NumberFormatException -> L131
            int[] r6 = new int[]{r11, r6}     // Catch: java.lang.NumberFormatException -> L131
            r11 = 4
            java.lang.Object r11 = r2.get(r11)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.NumberFormatException -> L131
            int r11 = java.lang.Integer.parseInt(r11, r0)     // Catch: java.lang.NumberFormatException -> L131
            r7 = 5
            java.lang.Object r7 = r2.get(r7)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.NumberFormatException -> L131
            int r7 = java.lang.Integer.parseInt(r7, r0)     // Catch: java.lang.NumberFormatException -> L131
            int[] r7 = new int[]{r11, r7}     // Catch: java.lang.NumberFormatException -> L131
            r11 = 6
            java.lang.Object r11 = r2.get(r11)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.NumberFormatException -> L131
            int r11 = java.lang.Integer.parseInt(r11, r0)     // Catch: java.lang.NumberFormatException -> L131
            r8 = 7
            java.lang.Object r8 = r2.get(r8)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.NumberFormatException -> L131
            int r8 = java.lang.Integer.parseInt(r8, r0)     // Catch: java.lang.NumberFormatException -> L131
            int[] r8 = new int[]{r11, r8}     // Catch: java.lang.NumberFormatException -> L131
            r11 = 8
            java.lang.Object r11 = r2.get(r11)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.NumberFormatException -> L131
            int r11 = java.lang.Integer.parseInt(r11, r0)     // Catch: java.lang.NumberFormatException -> L131
            r9 = 9
            java.lang.Object r2 = r2.get(r9)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.NumberFormatException -> L131
            int r0 = java.lang.Integer.parseInt(r2, r0)     // Catch: java.lang.NumberFormatException -> L131
            int[] r9 = new int[]{r11, r0}     // Catch: java.lang.NumberFormatException -> L131
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.NumberFormatException -> L131
            r10.normalizationInfo = r4     // Catch: java.lang.NumberFormatException -> L131
            int[] r11 = r4.getAvgPerceivedPowerCoeff()     // Catch: java.lang.NumberFormatException -> L131
            r11 = r11[r1]     // Catch: java.lang.NumberFormatException -> L131
            int[] r0 = r4.getAvgPerceivedPowerCoeff()     // Catch: java.lang.NumberFormatException -> L131
            r0 = r0[r3]     // Catch: java.lang.NumberFormatException -> L131
            int r11 = java.lang.Math.max(r11, r0)     // Catch: java.lang.NumberFormatException -> L131
            float r11 = (float) r11     // Catch: java.lang.NumberFormatException -> L131
            int[] r0 = r4.getPeakAmplitude()     // Catch: java.lang.NumberFormatException -> L131
            r0 = r0[r1]     // Catch: java.lang.NumberFormatException -> L131
            int[] r2 = r4.getPeakAmplitude()     // Catch: java.lang.NumberFormatException -> L131
            r2 = r2[r3]     // Catch: java.lang.NumberFormatException -> L131
            int r0 = java.lang.Math.max(r0, r2)     // Catch: java.lang.NumberFormatException -> L131
            float r0 = (float) r0     // Catch: java.lang.NumberFormatException -> L131
            r4.toString()     // Catch: java.lang.NumberFormatException -> L131
            r2 = 0
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 > 0) goto Lee
            goto L131
        Lee:
            r4 = 1148846080(0x447a0000, float:1000.0)
            float r4 = r4 / r11
            double r4 = (double) r4     // Catch: java.lang.NumberFormatException -> L131
            double r4 = java.lang.Math.sqrt(r4)     // Catch: java.lang.NumberFormatException -> L131
            float r11 = (float) r4     // Catch: java.lang.NumberFormatException -> L131
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L106
            float r2 = r11 * r0
            r4 = 1189355520(0x46e42000, float:29200.0)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L106
            float r11 = r4 / r0
        L106:
            double r4 = (double) r11     // Catch: java.lang.NumberFormatException -> L131
            double r4 = java.lang.Math.log10(r4)     // Catch: java.lang.NumberFormatException -> L131
            float r0 = (float) r4     // Catch: java.lang.NumberFormatException -> L131
            r2 = 1101004800(0x41a00000, float:20.0)
            float r0 = r0 * r2
            r2 = -1048576000(0xffffffffc1800000, float:-16.0)
            float r2 = r2 - r0
            r0 = 10
            float r0 = (float) r0     // Catch: java.lang.NumberFormatException -> L131
            float r2 = r2 * r0
            double r4 = (double) r2     // Catch: java.lang.NumberFormatException -> L131
            double r4 = java.lang.Math.rint(r4)     // Catch: java.lang.NumberFormatException -> L131
            float r2 = (float) r4     // Catch: java.lang.NumberFormatException -> L131
            float r2 = r2 / r0
            r10.loudness = r2     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String r10 = "%5.2f"
            java.lang.Float r11 = java.lang.Float.valueOf(r11)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.Object[] r11 = new java.lang.Object[]{r11}     // Catch: java.lang.NumberFormatException -> L131
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r3)     // Catch: java.lang.NumberFormatException -> L131
            java.lang.String.format(r10, r11)     // Catch: java.lang.NumberFormatException -> L131
            return r3
        L131:
            return r1
    }

    public final float getLoudness() {
            r0 = this;
            float r0 = r0.loudness
            return r0
    }

    public final boolean hasLoudnessInfo() {
            r1 = this;
            com.google.android.exoplayer2.extractor.LoudnessInfoHolder$Companion$NormalizationData r0 = r1.normalizationInfo
            if (r0 == 0) goto Le
            float r1 = r1.loudness
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public final boolean setFromMetadata(com.google.android.exoplayer2.metadata.Metadata r7) {
            r6 = this;
            java.lang.String r0 = "metadata"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = r7.length()
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L3d
            com.google.android.exoplayer2.metadata.Metadata$Entry r3 = r7.get(r2)
            boolean r4 = r3 instanceof com.google.android.exoplayer2.metadata.id3.InternalFrame
            if (r4 == 0) goto L3a
            com.google.android.exoplayer2.metadata.id3.InternalFrame r3 = (com.google.android.exoplayer2.metadata.id3.InternalFrame) r3
            java.lang.String r4 = r3.domain
            java.lang.String r5 = "com.apple.iTunes"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L3a
            java.lang.String r4 = r3.description
            java.lang.String r5 = "iTunNORM"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L3a
            java.lang.String r3 = r3.text
            java.lang.String r4 = "text"
            kotlin.jvm.internal.l.f(r3, r4)
            boolean r3 = r6.setFromComment(r3)
            if (r3 == 0) goto L3a
            r6 = 1
            return r6
        L3a:
            int r2 = r2 + 1
            goto Lb
        L3d:
            return r1
    }
}
