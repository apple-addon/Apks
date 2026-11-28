package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioRendererUtil {
    private static final java.lang.String TAG = "AudioRendererUtil";

    private AudioRendererUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static float calculateVolumeFromLoudness(float r6, float r7) {
            boolean r0 = java.lang.Float.isNaN(r6)
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto L2c
            boolean r0 = java.lang.Float.isNaN(r7)
            if (r0 == 0) goto Lf
            goto L2c
        Lf:
            float r7 = r7 - r6
            r6 = 1101004800(0x41a00000, float:20.0)
            float r7 = r7 / r6
            double r6 = (double) r7
            r2 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r6 = java.lang.Math.pow(r2, r6)
            float r6 = (float) r6
            double r2 = (double) r6
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 <= 0) goto L23
            goto L2c
        L23:
            r0 = 0
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 >= 0) goto L2b
            r1 = 0
            goto L2c
        L2b:
            r1 = r6
        L2c:
            return r1
    }

    public static boolean equalsFormatForReconfiguration(com.google.android.exoplayer2.Format r5, com.google.android.exoplayer2.Format r6) {
            r0 = 0
            if (r5 == 0) goto Ldd
            if (r6 != 0) goto Lf
            java.lang.Class r1 = r6.getClass()
            java.lang.Class<com.google.android.exoplayer2.Format> r2 = com.google.android.exoplayer2.Format.class
            if (r1 == r2) goto Lf
            goto Ldd
        Lf:
            int r1 = r5.bitDepth
            int r2 = r6.bitDepth
            if (r1 != r2) goto Ldd
            int r1 = r5.width
            int r2 = r6.width
            if (r1 != r2) goto Ldd
            int r1 = r5.height
            int r2 = r6.height
            if (r1 != r2) goto Ldd
            float r1 = r5.frameRate
            float r2 = r6.frameRate
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto Ldd
            int r1 = r5.rotationDegrees
            int r2 = r6.rotationDegrees
            if (r1 != r2) goto Ldd
            float r1 = r5.pixelWidthHeightRatio
            float r2 = r6.pixelWidthHeightRatio
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto Ldd
            int r1 = r5.stereoMode
            int r2 = r6.stereoMode
            if (r1 != r2) goto Ldd
            int r1 = r5.channelCount
            int r2 = r6.channelCount
            if (r1 != r2) goto Ldd
            int r1 = r5.sampleRate
            int r2 = r6.sampleRate
            if (r1 != r2) goto Ldd
            int r1 = r5.pcmEncoding
            int r2 = r6.pcmEncoding
            if (r1 != r2) goto Ldd
            long r1 = r5.subsampleOffsetUs
            long r3 = r6.subsampleOffsetUs
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto Ldd
            int r1 = r5.selectionFlags
            int r2 = r6.selectionFlags
            if (r1 != r2) goto Ldd
            java.lang.String r1 = r5.f52480id
            java.lang.String r2 = r6.f52480id
            boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r1, r2)
            if (r1 == 0) goto Ldd
            int r1 = r5.accessibilityChannel
            int r2 = r6.accessibilityChannel
            if (r1 != r2) goto Ldd
            java.lang.String r1 = r5.containerMimeType
            java.lang.String r2 = r6.containerMimeType
            boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r1, r2)
            if (r1 == 0) goto Ldd
            java.lang.String r1 = r5.sampleMimeType
            java.lang.String r2 = r6.sampleMimeType
            boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r1, r2)
            if (r1 == 0) goto Ldd
            java.lang.String r1 = r5.codecs
            java.lang.String r2 = r6.codecs
            boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r1, r2)
            if (r1 == 0) goto Ldd
            com.google.android.exoplayer2.drm.DrmInitData r1 = r5.drmInitData
            com.google.android.exoplayer2.drm.DrmInitData r2 = r6.drmInitData
            boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r1, r2)
            if (r1 == 0) goto Ldd
            com.google.android.exoplayer2.video.ColorInfo r1 = r5.colorInfo
            com.google.android.exoplayer2.video.ColorInfo r2 = r6.colorInfo
            boolean r1 = com.google.android.exoplayer2.util.Util.areEqual(r1, r2)
            if (r1 == 0) goto Ldd
            byte[] r1 = r5.projectionData
            byte[] r2 = r6.projectionData
            boolean r1 = java.util.Arrays.equals(r1, r2)
            if (r1 == 0) goto Ldd
            java.util.List<byte[]> r1 = r5.initializationData
            int r1 = r1.size()
            java.util.List<byte[]> r2 = r6.initializationData
            int r2 = r2.size()
            if (r1 == r2) goto Lb8
            goto Ldd
        Lb8:
            r1 = r0
        Lb9:
            java.util.List<byte[]> r2 = r5.initializationData
            int r2 = r2.size()
            if (r1 >= r2) goto Ldb
            java.util.List<byte[]> r2 = r5.initializationData
            java.lang.Object r2 = r2.get(r1)
            byte[] r2 = (byte[]) r2
            java.util.List<byte[]> r3 = r6.initializationData
            java.lang.Object r3 = r3.get(r1)
            byte[] r3 = (byte[]) r3
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 != 0) goto Ld8
            return r0
        Ld8:
            int r1 = r1 + 1
            goto Lb9
        Ldb:
            r5 = 1
            return r5
        Ldd:
            return r0
    }
}
