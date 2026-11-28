package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Format implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.Format> CREATOR = null;
    public static final int NO_VALUE = -1;
    public static final long OFFSET_SAMPLE_RELATIVE = Long.MAX_VALUE;
    public static final float UNSET_LOUDNESS = Float.NaN;
    public final int accessibilityChannel;
    public int bitDepth;
    public final int bitrate;
    public final int channelCount;
    public final java.lang.String codecs;
    public final com.google.android.exoplayer2.video.ColorInfo colorInfo;
    public final java.lang.String containerMimeType;
    public final com.google.android.exoplayer2.drm.DrmInitData drmInitData;
    public final int encoderDelay;
    public final int encoderPadding;
    public final java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> exoMediaCryptoType;
    public final float frameRate;
    private int hashCode;
    public final int height;
    public final boolean iTunesEncryptionScheme;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final java.lang.String f52480id;
    public final java.util.List<byte[]> initializationData;
    public final java.lang.String label;
    public final java.lang.String language;
    public final float loudness;
    public final int maxInputSize;
    public final com.google.android.exoplayer2.metadata.Metadata metadata;
    public final int pcmEncoding;
    public final float pixelWidthHeightRatio;
    public final byte[] projectionData;
    public final int roleFlags;
    public final int rotationDegrees;
    public final java.lang.String sampleMimeType;
    public final int sampleRate;
    public final int selectionFlags;
    public final int stereoMode;
    public final long subsampleOffsetUs;
    public final int width;


    static {
            com.google.android.exoplayer2.Format$1 r0 = new com.google.android.exoplayer2.Format$1
            r0.<init>()
            com.google.android.exoplayer2.Format.CREATOR = r0
            return
    }

    public Format(android.os.Parcel r5) {
            r4 = this;
            r4.<init>()
            java.lang.String r0 = r5.readString()
            r4.f52480id = r0
            java.lang.String r0 = r5.readString()
            r4.label = r0
            int r0 = r5.readInt()
            r4.selectionFlags = r0
            int r0 = r5.readInt()
            r4.roleFlags = r0
            int r0 = r5.readInt()
            r4.bitrate = r0
            java.lang.String r0 = r5.readString()
            r4.codecs = r0
            java.lang.Class<com.google.android.exoplayer2.metadata.Metadata> r0 = com.google.android.exoplayer2.metadata.Metadata.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r5.readParcelable(r0)
            com.google.android.exoplayer2.metadata.Metadata r0 = (com.google.android.exoplayer2.metadata.Metadata) r0
            r4.metadata = r0
            java.lang.String r0 = r5.readString()
            r4.containerMimeType = r0
            java.lang.String r0 = r5.readString()
            r4.sampleMimeType = r0
            int r0 = r5.readInt()
            r4.maxInputSize = r0
            int r0 = r5.readInt()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r4.initializationData = r1
            r1 = 0
        L53:
            if (r1 >= r0) goto L61
            java.util.List<byte[]> r2 = r4.initializationData
            byte[] r3 = r5.createByteArray()
            r2.add(r3)
            int r1 = r1 + 1
            goto L53
        L61:
            java.lang.Class<com.google.android.exoplayer2.drm.DrmInitData> r0 = com.google.android.exoplayer2.drm.DrmInitData.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r5.readParcelable(r0)
            com.google.android.exoplayer2.drm.DrmInitData r0 = (com.google.android.exoplayer2.drm.DrmInitData) r0
            r4.drmInitData = r0
            long r0 = r5.readLong()
            r4.subsampleOffsetUs = r0
            int r0 = r5.readInt()
            r4.width = r0
            int r0 = r5.readInt()
            r4.height = r0
            float r0 = r5.readFloat()
            r4.frameRate = r0
            int r0 = r5.readInt()
            r4.rotationDegrees = r0
            float r0 = r5.readFloat()
            r4.pixelWidthHeightRatio = r0
            boolean r0 = com.google.android.exoplayer2.util.Util.readBoolean(r5)
            r1 = 0
            if (r0 == 0) goto L9f
            byte[] r0 = r5.createByteArray()
            goto La0
        L9f:
            r0 = r1
        La0:
            r4.projectionData = r0
            int r0 = r5.readInt()
            r4.stereoMode = r0
            java.lang.Class<com.google.android.exoplayer2.video.ColorInfo> r0 = com.google.android.exoplayer2.video.ColorInfo.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r5.readParcelable(r0)
            com.google.android.exoplayer2.video.ColorInfo r0 = (com.google.android.exoplayer2.video.ColorInfo) r0
            r4.colorInfo = r0
            int r0 = r5.readInt()
            r4.channelCount = r0
            int r0 = r5.readInt()
            r4.sampleRate = r0
            int r0 = r5.readInt()
            r4.pcmEncoding = r0
            int r0 = r5.readInt()
            r4.encoderDelay = r0
            int r0 = r5.readInt()
            r4.encoderPadding = r0
            java.lang.String r0 = r5.readString()
            r4.language = r0
            int r0 = r5.readInt()
            r4.accessibilityChannel = r0
            r4.exoMediaCryptoType = r1
            boolean r0 = com.google.android.exoplayer2.util.Util.readBoolean(r5)
            r4.iTunesEncryptionScheme = r0
            int r0 = r5.readInt()
            r4.bitDepth = r0
            float r5 = r5.readFloat()
            r4.loudness = r5
            return
    }

    public Format(java.lang.String r1, java.lang.String r2, int r3, int r4, int r5, java.lang.String r6, com.google.android.exoplayer2.metadata.Metadata r7, java.lang.String r8, java.lang.String r9, int r10, java.util.List<byte[]> r11, com.google.android.exoplayer2.drm.DrmInitData r12, long r13, int r15, int r16, float r17, int r18, float r19, byte[] r20, int r21, com.google.android.exoplayer2.video.ColorInfo r22, int r23, int r24, int r25, int r26, int r27, java.lang.String r28, int r29, java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r30, boolean r31, int r32, float r33) {
            r0 = this;
            r0.<init>()
            r0.f52480id = r1
            r0.label = r2
            r0.selectionFlags = r3
            r0.roleFlags = r4
            r0.bitrate = r5
            r0.codecs = r6
            r0.metadata = r7
            r0.containerMimeType = r8
            r0.sampleMimeType = r9
            r0.maxInputSize = r10
            if (r11 != 0) goto L1b
            java.util.List r11 = java.util.Collections.EMPTY_LIST
        L1b:
            r0.initializationData = r11
            r0.drmInitData = r12
            r0.subsampleOffsetUs = r13
            r0.width = r15
            r1 = r16
            r0.height = r1
            r1 = r17
            r0.frameRate = r1
            r1 = 0
            r2 = -1
            r3 = r18
            if (r3 != r2) goto L32
            r3 = r1
        L32:
            r0.rotationDegrees = r3
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r19 > r3 ? 1 : (r19 == r3 ? 0 : -1))
            if (r3 != 0) goto L3d
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L3f
        L3d:
            r3 = r19
        L3f:
            r0.pixelWidthHeightRatio = r3
            r3 = r20
            r0.projectionData = r3
            r3 = r21
            r0.stereoMode = r3
            r3 = r22
            r0.colorInfo = r3
            r3 = r23
            r0.channelCount = r3
            r3 = r24
            r0.sampleRate = r3
            r3 = r25
            r0.pcmEncoding = r3
            r3 = r26
            if (r3 != r2) goto L5e
            r3 = r1
        L5e:
            r0.encoderDelay = r3
            r3 = r27
            if (r3 != r2) goto L65
            goto L66
        L65:
            r1 = r3
        L66:
            r0.encoderPadding = r1
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.normalizeLanguageCode(r28)
            r0.language = r1
            r1 = r29
            r0.accessibilityChannel = r1
            r1 = r30
            r0.exoMediaCryptoType = r1
            r1 = r31
            r0.iTunesEncryptionScheme = r1
            r1 = r32
            r0.bitDepth = r1
            r1 = r33
            r0.loudness = r1
            return
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.Format createAudioContainerFormat(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, int r17, int r18, int r19, java.util.List<byte[]> r20, int r21, java.lang.String r22) {
            r5 = 0
            r11 = 0
            r1 = 0
            r0 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r12 = r22
            com.google.android.exoplayer2.Format r13 = createAudioContainerFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    public static com.google.android.exoplayer2.Format createAudioContainerFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, com.google.android.exoplayer2.metadata.Metadata r39, int r40, int r41, int r42, java.util.List<byte[]> r43, int r44, int r45, java.lang.String r46) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r10 = -1
            r12 = 0
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r15 = -1
            r16 = -1
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r25 = -1
            r26 = -1
            r27 = -1
            r29 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r2 = r35
            r8 = r36
            r9 = r37
            r6 = r38
            r7 = r39
            r5 = r40
            r23 = r41
            r24 = r42
            r11 = r43
            r3 = r44
            r4 = r45
            r28 = r46
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createAudioSampleFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, int r37, int r38, int r39, int r40, int r41, int r42, int r43, java.util.List<byte[]> r44, com.google.android.exoplayer2.drm.DrmInitData r45, int r46, java.lang.String r47, com.google.android.exoplayer2.metadata.Metadata r48) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r2 = 0
            r4 = 0
            r8 = 0
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r15 = -1
            r16 = -1
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r29 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r9 = r35
            r6 = r36
            r5 = r37
            r10 = r38
            r23 = r39
            r24 = r40
            r25 = r41
            r26 = r42
            r27 = r43
            r11 = r44
            r12 = r45
            r3 = r46
            r28 = r47
            r7 = r48
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createAudioSampleFormat(java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, int r19, int r20, int r21, int r22, java.util.List<byte[]> r23, com.google.android.exoplayer2.drm.DrmInitData r24, int r25, java.lang.String r26) {
            r9 = -1
            r14 = 0
            r8 = -1
            r0 = r15
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r26
            com.google.android.exoplayer2.Format r15 = createAudioSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r15
    }

    public static com.google.android.exoplayer2.Format createAudioSampleFormat(java.lang.String r12, java.lang.String r13, java.lang.String r14, int r15, int r16, int r17, int r18, java.util.List<byte[]> r19, com.google.android.exoplayer2.drm.DrmInitData r20, int r21, java.lang.String r22) {
            r7 = -1
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            com.google.android.exoplayer2.Format r12 = createAudioSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.Format createContainerFormat(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, int r14, java.lang.String r15) {
            r1 = 0
            r7 = 0
            r0 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r8 = r15
            com.google.android.exoplayer2.Format r9 = createContainerFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public static com.google.android.exoplayer2.Format createContainerFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, int r39, int r40, int r41, java.lang.String r42) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r7 = 0
            r10 = -1
            r11 = 0
            r12 = 0
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r15 = -1
            r16 = -1
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r23 = -1
            r24 = -1
            r25 = -1
            r26 = -1
            r27 = -1
            r29 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r2 = r35
            r8 = r36
            r9 = r37
            r6 = r38
            r5 = r39
            r3 = r40
            r4 = r41
            r28 = r42
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createImageSampleFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, int r37, int r38, java.util.List<byte[]> r39, java.lang.String r40, com.google.android.exoplayer2.drm.DrmInitData r41) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r2 = 0
            r4 = 0
            r7 = 0
            r8 = 0
            r10 = -1
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r15 = -1
            r16 = -1
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r23 = -1
            r24 = -1
            r25 = -1
            r26 = -1
            r27 = -1
            r29 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r9 = r35
            r6 = r36
            r5 = r37
            r3 = r38
            r11 = r39
            r28 = r40
            r12 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createSampleFormat(java.lang.String r34, java.lang.String r35, long r36) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = -1
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = -1
            r11 = 0
            r12 = 0
            r15 = -1
            r16 = -1
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r23 = -1
            r24 = -1
            r25 = -1
            r26 = -1
            r27 = -1
            r28 = 0
            r29 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r9 = r35
            r13 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createSampleFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, int r37, com.google.android.exoplayer2.drm.DrmInitData r38) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r2 = 0
            r3 = 0
            r4 = 0
            r7 = 0
            r8 = 0
            r10 = -1
            r11 = 0
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r15 = -1
            r16 = -1
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r23 = -1
            r24 = -1
            r25 = -1
            r26 = -1
            r27 = -1
            r28 = 0
            r29 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r9 = r35
            r6 = r36
            r5 = r37
            r12 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createTextContainerFormat(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, int r15, int r16, int r17, java.lang.String r18) {
            r9 = -1
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            com.google.android.exoplayer2.Format r10 = createTextContainerFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public static com.google.android.exoplayer2.Format createTextContainerFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, int r39, int r40, int r41, java.lang.String r42, int r43) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r7 = 0
            r10 = -1
            r11 = 0
            r12 = 0
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r15 = -1
            r16 = -1
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r23 = -1
            r24 = -1
            r25 = -1
            r26 = -1
            r27 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r2 = r35
            r8 = r36
            r9 = r37
            r6 = r38
            r5 = r39
            r3 = r40
            r4 = r41
            r28 = r42
            r29 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createTextSampleFormat(java.lang.String r1, java.lang.String r2, int r3, java.lang.String r4) {
            r0 = 0
            com.google.android.exoplayer2.Format r1 = createTextSampleFormat(r1, r2, r3, r4, r0)
            return r1
    }

    public static com.google.android.exoplayer2.Format createTextSampleFormat(java.lang.String r11, java.lang.String r12, int r13, java.lang.String r14, com.google.android.exoplayer2.drm.DrmInitData r15) {
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.util.List r10 = java.util.Collections.EMPTY_LIST
            r2 = 0
            r3 = -1
            r6 = -1
            r0 = r11
            r1 = r12
            r4 = r13
            r5 = r14
            r7 = r15
            com.google.android.exoplayer2.Format r11 = createTextSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r10)
            return r11
    }

    public static com.google.android.exoplayer2.Format createTextSampleFormat(java.lang.String r11, java.lang.String r12, java.lang.String r13, int r14, int r15, java.lang.String r16, int r17, com.google.android.exoplayer2.drm.DrmInitData r18) {
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.util.List r10 = java.util.Collections.EMPTY_LIST
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            com.google.android.exoplayer2.Format r11 = createTextSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r10)
            return r11
    }

    public static com.google.android.exoplayer2.Format createTextSampleFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, int r37, int r38, java.lang.String r39, int r40, com.google.android.exoplayer2.drm.DrmInitData r41, long r42, java.util.List<byte[]> r44) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r2 = 0
            r4 = 0
            r7 = 0
            r8 = 0
            r10 = -1
            r15 = -1
            r16 = -1
            r17 = -1082130432(0xffffffffbf800000, float:-1.0)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r23 = -1
            r24 = -1
            r25 = -1
            r26 = -1
            r27 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r9 = r35
            r6 = r36
            r5 = r37
            r3 = r38
            r28 = r39
            r29 = r40
            r12 = r41
            r13 = r42
            r11 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createTextSampleFormat(java.lang.String r11, java.lang.String r12, java.lang.String r13, int r14, int r15, java.lang.String r16, com.google.android.exoplayer2.drm.DrmInitData r17, long r18) {
            r6 = -1
            java.util.List r10 = java.util.Collections.EMPTY_LIST
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r7 = r17
            r8 = r18
            com.google.android.exoplayer2.Format r11 = createTextSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r10)
            return r11
    }

    @java.lang.Deprecated
    public static com.google.android.exoplayer2.Format createVideoContainerFormat(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, int r17, int r18, int r19, float r20, java.util.List<byte[]> r21, int r22) {
            r5 = 0
            r12 = 0
            r1 = 0
            r0 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            com.google.android.exoplayer2.Format r13 = createVideoContainerFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    public static com.google.android.exoplayer2.Format createVideoContainerFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, com.google.android.exoplayer2.metadata.Metadata r39, int r40, int r41, int r42, float r43, int r44, int r45, java.util.List<byte[]> r46, int r47, int r48) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r10 = -1
            r12 = 0
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r25 = -1
            r26 = -1
            r27 = -1
            r28 = 0
            r29 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r2 = r35
            r8 = r36
            r9 = r37
            r6 = r38
            r7 = r39
            r5 = r40
            r15 = r41
            r16 = r42
            r17 = r43
            r24 = r44
            r23 = r45
            r11 = r46
            r3 = r47
            r4 = r48
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createVideoContainerFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, com.google.android.exoplayer2.metadata.Metadata r39, int r40, int r41, int r42, float r43, int r44, java.util.List<byte[]> r45, int r46, int r47) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r10 = -1
            r12 = 0
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r23 = -1
            r25 = -1
            r26 = -1
            r27 = -1
            r28 = 0
            r29 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r2 = r35
            r8 = r36
            r9 = r37
            r6 = r38
            r7 = r39
            r5 = r40
            r15 = r41
            r16 = r42
            r17 = r43
            r24 = r44
            r11 = r45
            r3 = r46
            r4 = r47
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createVideoContainerFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, com.google.android.exoplayer2.metadata.Metadata r39, int r40, int r41, int r42, float r43, java.util.List<byte[]> r44, int r45, int r46) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r10 = -1
            r12 = 0
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r18 = -1
            r19 = -1082130432(0xffffffffbf800000, float:-1.0)
            r20 = 0
            r21 = -1
            r22 = 0
            r23 = -1
            r24 = -1
            r25 = -1
            r26 = -1
            r27 = -1
            r28 = 0
            r29 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r2 = r35
            r8 = r36
            r9 = r37
            r6 = r38
            r7 = r39
            r5 = r40
            r15 = r41
            r16 = r42
            r17 = r43
            r11 = r44
            r3 = r45
            r4 = r46
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createVideoSampleFormat(java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, int r19, int r20, int r21, float r22, java.util.List<byte[]> r23, int r24, float r25, com.google.android.exoplayer2.drm.DrmInitData r26) {
            r12 = -1
            r13 = 0
            r11 = 0
            r0 = r15
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            r10 = r25
            r14 = r26
            com.google.android.exoplayer2.Format r15 = createVideoSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r15
    }

    public static com.google.android.exoplayer2.Format createVideoSampleFormat(java.lang.String r34, java.lang.String r35, java.lang.String r36, int r37, int r38, int r39, int r40, float r41, java.util.List<byte[]> r42, int r43, float r44, byte[] r45, int r46, com.google.android.exoplayer2.video.ColorInfo r47, com.google.android.exoplayer2.drm.DrmInitData r48) {
            com.google.android.exoplayer2.Format r0 = new com.google.android.exoplayer2.Format
            r32 = 0
            r33 = 2143289344(0x7fc00000, float:NaN)
            r2 = 0
            r3 = 0
            r4 = 0
            r7 = 0
            r8 = 0
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r23 = -1
            r24 = -1
            r25 = -1
            r26 = -1
            r27 = -1
            r28 = 0
            r29 = -1
            r30 = 0
            r31 = 0
            r1 = r34
            r9 = r35
            r6 = r36
            r5 = r37
            r10 = r38
            r15 = r39
            r16 = r40
            r17 = r41
            r11 = r42
            r18 = r43
            r19 = r44
            r20 = r45
            r21 = r46
            r22 = r47
            r12 = r48
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public static com.google.android.exoplayer2.Format createVideoSampleFormat(java.lang.String r12, java.lang.String r13, java.lang.String r14, int r15, int r16, int r17, int r18, float r19, java.util.List<byte[]> r20, com.google.android.exoplayer2.drm.DrmInitData r21) {
            r9 = -1
            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r11 = r21
            com.google.android.exoplayer2.Format r12 = createVideoSampleFormat(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    public static java.lang.String toLogString(com.google.android.exoplayer2.Format r4) {
            if (r4 != 0) goto L5
            java.lang.String r4 = "null"
            return r4
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "id="
            r0.<init>(r1)
            java.lang.String r1 = r4.f52480id
            r0.append(r1)
            java.lang.String r1 = ", mimeType="
            r0.append(r1)
            java.lang.String r1 = r4.sampleMimeType
            r0.append(r1)
            int r1 = r4.bitrate
            r2 = -1
            if (r1 == r2) goto L2a
            java.lang.String r1 = ", bitrate="
            r0.append(r1)
            int r1 = r4.bitrate
            r0.append(r1)
        L2a:
            java.lang.String r1 = r4.codecs
            if (r1 == 0) goto L38
            java.lang.String r1 = ", codecs="
            r0.append(r1)
            java.lang.String r1 = r4.codecs
            r0.append(r1)
        L38:
            int r1 = r4.width
            if (r1 == r2) goto L54
            int r1 = r4.height
            if (r1 == r2) goto L54
            java.lang.String r1 = ", res="
            r0.append(r1)
            int r1 = r4.width
            r0.append(r1)
            java.lang.String r1 = "x"
            r0.append(r1)
            int r1 = r4.height
            r0.append(r1)
        L54:
            float r1 = r4.frameRate
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L66
            java.lang.String r1 = ", fps="
            r0.append(r1)
            float r1 = r4.frameRate
            r0.append(r1)
        L66:
            int r1 = r4.channelCount
            if (r1 == r2) goto L74
            java.lang.String r1 = ", channels="
            r0.append(r1)
            int r1 = r4.channelCount
            r0.append(r1)
        L74:
            int r1 = r4.sampleRate
            if (r1 == r2) goto L82
            java.lang.String r1 = ", sample_rate="
            r0.append(r1)
            int r1 = r4.sampleRate
            r0.append(r1)
        L82:
            java.lang.String r1 = r4.language
            if (r1 == 0) goto L90
            java.lang.String r1 = ", language="
            r0.append(r1)
            java.lang.String r1 = r4.language
            r0.append(r1)
        L90:
            java.lang.String r1 = r4.label
            if (r1 == 0) goto L9e
            java.lang.String r1 = ", label="
            r0.append(r1)
            java.lang.String r4 = r4.label
            r0.append(r4)
        L9e:
            java.lang.String r4 = r0.toString()
            return r4
    }

    public com.google.android.exoplayer2.Format copyWithAdjustments(com.google.android.exoplayer2.drm.DrmInitData r37, com.google.android.exoplayer2.metadata.Metadata r38) {
            r36 = this;
            r0 = r36
            com.google.android.exoplayer2.drm.DrmInitData r1 = r0.drmInitData
            r14 = r37
            if (r14 != r1) goto Lf
            com.google.android.exoplayer2.metadata.Metadata r1 = r0.metadata
            r9 = r38
            if (r9 != r1) goto L11
            return r0
        Lf:
            r9 = r38
        L11:
            com.google.android.exoplayer2.Format r2 = new com.google.android.exoplayer2.Format
            java.lang.String r3 = r0.f52480id
            java.lang.String r4 = r0.label
            int r5 = r0.selectionFlags
            int r6 = r0.roleFlags
            int r7 = r0.bitrate
            java.lang.String r8 = r0.codecs
            java.lang.String r10 = r0.containerMimeType
            java.lang.String r11 = r0.sampleMimeType
            int r12 = r0.maxInputSize
            java.util.List<byte[]> r13 = r0.initializationData
            r15 = r2
            long r1 = r0.subsampleOffsetUs
            r16 = r1
            int r1 = r0.width
            int r2 = r0.height
            r18 = r1
            float r1 = r0.frameRate
            r19 = r1
            int r1 = r0.rotationDegrees
            r20 = r1
            float r1 = r0.pixelWidthHeightRatio
            r21 = r1
            byte[] r1 = r0.projectionData
            r22 = r1
            int r1 = r0.stereoMode
            r23 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r24 = r1
            int r1 = r0.channelCount
            r25 = r1
            int r1 = r0.sampleRate
            r26 = r1
            int r1 = r0.pcmEncoding
            r27 = r1
            int r1 = r0.encoderDelay
            r28 = r1
            int r1 = r0.encoderPadding
            r29 = r1
            java.lang.String r1 = r0.language
            r30 = r1
            int r1 = r0.accessibilityChannel
            r31 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r32 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r33 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r34 = r18
            r18 = r2
            r2 = r15
            r15 = r16
            r17 = r34
            r35 = r0
            r34 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            r15 = r2
            return r15
    }

    public com.google.android.exoplayer2.Format copyWithBitrate(int r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            java.lang.String r6 = r0.codecs
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            java.lang.String r8 = r0.containerMimeType
            java.lang.String r9 = r0.sampleMimeType
            int r10 = r0.maxInputSize
            java.util.List<byte[]> r11 = r0.initializationData
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            long r13 = r0.subsampleOffsetUs
            int r15 = r0.width
            r16 = r1
            int r1 = r0.height
            r17 = r1
            float r1 = r0.frameRate
            r18 = r1
            int r1 = r0.rotationDegrees
            r19 = r1
            float r1 = r0.pixelWidthHeightRatio
            r20 = r1
            byte[] r1 = r0.projectionData
            r21 = r1
            int r1 = r0.stereoMode
            r22 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r23 = r1
            int r1 = r0.channelCount
            r24 = r1
            int r1 = r0.sampleRate
            r25 = r1
            int r1 = r0.pcmEncoding
            r26 = r1
            int r1 = r0.encoderDelay
            r27 = r1
            int r1 = r0.encoderPadding
            r28 = r1
            java.lang.String r1 = r0.language
            r29 = r1
            int r1 = r0.accessibilityChannel
            r30 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r31 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r32 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r32
            r32 = r1
            r1 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r23
            r23 = r24
            r24 = r25
            r25 = r26
            r26 = r27
            r27 = r28
            r28 = r29
            r29 = r30
            r30 = r31
            r31 = r33
            r33 = r0
            r0 = r5
            r5 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithChannelCount(int r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            r11 = r10
            int r10 = r0.maxInputSize
            r12 = r11
            java.util.List<byte[]> r11 = r0.initializationData
            r13 = r12
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            r15 = r13
            long r13 = r0.subsampleOffsetUs
            r16 = r15
            int r15 = r0.width
            r17 = r1
            int r1 = r0.height
            r18 = r1
            float r1 = r0.frameRate
            r19 = r1
            int r1 = r0.rotationDegrees
            r20 = r1
            float r1 = r0.pixelWidthHeightRatio
            r21 = r1
            byte[] r1 = r0.projectionData
            r22 = r1
            int r1 = r0.stereoMode
            r23 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r24 = r1
            int r1 = r0.sampleRate
            r25 = r1
            int r1 = r0.pcmEncoding
            r26 = r1
            int r1 = r0.encoderDelay
            r27 = r1
            int r1 = r0.encoderPadding
            r28 = r1
            java.lang.String r1 = r0.language
            r29 = r1
            int r1 = r0.accessibilityChannel
            r30 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r31 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r32 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r0
            r0 = r16
            r16 = r18
            r18 = r20
            r20 = r22
            r22 = r24
            r24 = r25
            r25 = r26
            r26 = r27
            r27 = r28
            r28 = r29
            r29 = r30
            r30 = r31
            r31 = r32
            r32 = r1
            r1 = r17
            r17 = r19
            r19 = r21
            r21 = r23
            r23 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithContainerInfo(java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, com.google.android.exoplayer2.metadata.Metadata r41, int r42, int r43, int r44, int r45, int r46, java.lang.String r47) {
            r36 = this;
            r0 = r36
            com.google.android.exoplayer2.metadata.Metadata r1 = r0.metadata
            r2 = r41
            if (r1 == 0) goto Le
            com.google.android.exoplayer2.metadata.Metadata r1 = r1.copyWithAppendedEntriesFrom(r2)
            r9 = r1
            goto Lf
        Le:
            r9 = r2
        Lf:
            com.google.android.exoplayer2.Format r2 = new com.google.android.exoplayer2.Format
            int r6 = r0.roleFlags
            java.lang.String r10 = r0.containerMimeType
            int r12 = r0.maxInputSize
            java.util.List<byte[]> r13 = r0.initializationData
            com.google.android.exoplayer2.drm.DrmInitData r14 = r0.drmInitData
            long r3 = r0.subsampleOffsetUs
            float r1 = r0.frameRate
            int r5 = r0.rotationDegrees
            float r7 = r0.pixelWidthHeightRatio
            byte[] r8 = r0.projectionData
            int r11 = r0.stereoMode
            com.google.android.exoplayer2.video.ColorInfo r15 = r0.colorInfo
            r19 = r1
            int r1 = r0.sampleRate
            r26 = r1
            int r1 = r0.pcmEncoding
            r27 = r1
            int r1 = r0.encoderDelay
            r28 = r1
            int r1 = r0.encoderPadding
            r29 = r1
            int r1 = r0.accessibilityChannel
            r31 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r32 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r33 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r17 = r43
            r18 = r44
            r25 = r45
            r30 = r47
            r35 = r0
            r34 = r1
            r20 = r5
            r21 = r7
            r22 = r8
            r23 = r11
            r24 = r15
            r11 = r39
            r8 = r40
            r7 = r42
            r5 = r46
            r15 = r3
            r3 = r37
            r4 = r38
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            return r2
    }

    public com.google.android.exoplayer2.Format copyWithDrmInitData(com.google.android.exoplayer2.drm.DrmInitData r2) {
            r1 = this;
            com.google.android.exoplayer2.metadata.Metadata r0 = r1.metadata
            com.google.android.exoplayer2.Format r1 = r1.copyWithAdjustments(r2, r0)
            return r1
    }

    public com.google.android.exoplayer2.Format copyWithExoMediaCryptoType(java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            r11 = r10
            int r10 = r0.maxInputSize
            r12 = r11
            java.util.List<byte[]> r11 = r0.initializationData
            r13 = r12
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            r15 = r13
            long r13 = r0.subsampleOffsetUs
            r16 = r15
            int r15 = r0.width
            r17 = r1
            int r1 = r0.height
            r18 = r1
            float r1 = r0.frameRate
            r19 = r1
            int r1 = r0.rotationDegrees
            r20 = r1
            float r1 = r0.pixelWidthHeightRatio
            r21 = r1
            byte[] r1 = r0.projectionData
            r22 = r1
            int r1 = r0.stereoMode
            r23 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r24 = r1
            int r1 = r0.channelCount
            r25 = r1
            int r1 = r0.sampleRate
            r26 = r1
            int r1 = r0.pcmEncoding
            r27 = r1
            int r1 = r0.encoderDelay
            r28 = r1
            int r1 = r0.encoderPadding
            r29 = r1
            java.lang.String r1 = r0.language
            r30 = r1
            int r1 = r0.accessibilityChannel
            r31 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r32 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r32
            r32 = r1
            r1 = r17
            r17 = r19
            r19 = r21
            r21 = r23
            r23 = r25
            r25 = r27
            r27 = r29
            r29 = r31
            r31 = r33
            r33 = r0
            r0 = r16
            r16 = r18
            r18 = r20
            r20 = r22
            r22 = r24
            r24 = r26
            r26 = r28
            r28 = r30
            r30 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithFrameRate(float r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            r11 = r10
            int r10 = r0.maxInputSize
            r12 = r11
            java.util.List<byte[]> r11 = r0.initializationData
            r13 = r12
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            r15 = r13
            long r13 = r0.subsampleOffsetUs
            r16 = r15
            int r15 = r0.width
            r17 = r1
            int r1 = r0.height
            r18 = r1
            int r1 = r0.rotationDegrees
            r19 = r1
            float r1 = r0.pixelWidthHeightRatio
            r20 = r1
            byte[] r1 = r0.projectionData
            r21 = r1
            int r1 = r0.stereoMode
            r22 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r23 = r1
            int r1 = r0.channelCount
            r24 = r1
            int r1 = r0.sampleRate
            r25 = r1
            int r1 = r0.pcmEncoding
            r26 = r1
            int r1 = r0.encoderDelay
            r27 = r1
            int r1 = r0.encoderPadding
            r28 = r1
            java.lang.String r1 = r0.language
            r29 = r1
            int r1 = r0.accessibilityChannel
            r30 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r31 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r32 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r0
            r0 = r16
            r16 = r18
            r18 = r19
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r23
            r23 = r24
            r24 = r25
            r25 = r26
            r26 = r27
            r27 = r28
            r28 = r29
            r29 = r30
            r30 = r31
            r31 = r32
            r32 = r1
            r1 = r17
            r17 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithGaplessInfo(int r35, int r36) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            r11 = r10
            int r10 = r0.maxInputSize
            r12 = r11
            java.util.List<byte[]> r11 = r0.initializationData
            r13 = r12
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            r15 = r13
            long r13 = r0.subsampleOffsetUs
            r16 = r15
            int r15 = r0.width
            r17 = r1
            int r1 = r0.height
            r18 = r1
            float r1 = r0.frameRate
            r19 = r1
            int r1 = r0.rotationDegrees
            r20 = r1
            float r1 = r0.pixelWidthHeightRatio
            r21 = r1
            byte[] r1 = r0.projectionData
            r22 = r1
            int r1 = r0.stereoMode
            r23 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r24 = r1
            int r1 = r0.channelCount
            r25 = r1
            int r1 = r0.sampleRate
            r26 = r1
            int r1 = r0.pcmEncoding
            r27 = r1
            java.lang.String r1 = r0.language
            r28 = r1
            int r1 = r0.accessibilityChannel
            r29 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r30 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r31 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r0
            r32 = r1
            r0 = r16
            r1 = r17
            r16 = r18
            r17 = r19
            r18 = r20
            r19 = r21
            r20 = r22
            r21 = r23
            r22 = r24
            r23 = r25
            r24 = r26
            r25 = r27
            r26 = r35
            r27 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithLabel(java.lang.String r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            int r3 = r0.selectionFlags
            int r4 = r0.roleFlags
            int r5 = r0.bitrate
            java.lang.String r6 = r0.codecs
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            java.lang.String r8 = r0.containerMimeType
            java.lang.String r9 = r0.sampleMimeType
            int r10 = r0.maxInputSize
            java.util.List<byte[]> r11 = r0.initializationData
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            long r13 = r0.subsampleOffsetUs
            int r15 = r0.width
            r16 = r1
            int r1 = r0.height
            r17 = r1
            float r1 = r0.frameRate
            r18 = r1
            int r1 = r0.rotationDegrees
            r19 = r1
            float r1 = r0.pixelWidthHeightRatio
            r20 = r1
            byte[] r1 = r0.projectionData
            r21 = r1
            int r1 = r0.stereoMode
            r22 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r23 = r1
            int r1 = r0.channelCount
            r24 = r1
            int r1 = r0.sampleRate
            r25 = r1
            int r1 = r0.pcmEncoding
            r26 = r1
            int r1 = r0.encoderDelay
            r27 = r1
            int r1 = r0.encoderPadding
            r28 = r1
            java.lang.String r1 = r0.language
            r29 = r1
            int r1 = r0.accessibilityChannel
            r30 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r31 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r32 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r32
            r32 = r1
            r1 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r23
            r23 = r24
            r24 = r25
            r25 = r26
            r26 = r27
            r27 = r28
            r28 = r29
            r29 = r30
            r30 = r31
            r31 = r33
            r33 = r0
            r0 = r2
            r2 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithLoudness(float r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            r11 = r10
            int r10 = r0.maxInputSize
            r12 = r11
            java.util.List<byte[]> r11 = r0.initializationData
            r13 = r12
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            r15 = r13
            long r13 = r0.subsampleOffsetUs
            r16 = r15
            int r15 = r0.width
            r17 = r1
            int r1 = r0.height
            r18 = r1
            float r1 = r0.frameRate
            r19 = r1
            int r1 = r0.rotationDegrees
            r20 = r1
            float r1 = r0.pixelWidthHeightRatio
            r21 = r1
            byte[] r1 = r0.projectionData
            r22 = r1
            int r1 = r0.stereoMode
            r23 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r24 = r1
            int r1 = r0.channelCount
            r25 = r1
            int r1 = r0.sampleRate
            r26 = r1
            int r1 = r0.pcmEncoding
            r27 = r1
            int r1 = r0.encoderDelay
            r28 = r1
            int r1 = r0.encoderPadding
            r29 = r1
            java.lang.String r1 = r0.language
            r30 = r1
            int r1 = r0.accessibilityChannel
            r31 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r32 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            int r0 = r0.bitDepth
            r33 = r32
            r32 = r0
            r0 = r16
            r16 = r18
            r18 = r20
            r20 = r22
            r22 = r24
            r24 = r26
            r26 = r28
            r28 = r30
            r30 = r33
            r33 = r31
            r31 = r1
            r1 = r17
            r17 = r19
            r19 = r21
            r21 = r23
            r23 = r25
            r25 = r27
            r27 = r29
            r29 = r33
            r33 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithManifestFormatInfo(com.google.android.exoplayer2.Format r38) {
            r37 = this;
            r0 = r37
            r1 = r38
            if (r0 != r1) goto L7
            return r0
        L7:
            java.lang.String r2 = r0.sampleMimeType
            int r2 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r2)
            java.lang.String r4 = r1.f52480id
            java.lang.String r3 = r1.label
            if (r3 == 0) goto L15
        L13:
            r5 = r3
            goto L18
        L15:
            java.lang.String r3 = r0.label
            goto L13
        L18:
            java.lang.String r3 = r0.language
            r6 = 3
            r7 = 1
            if (r2 == r6) goto L20
            if (r2 != r7) goto L27
        L20:
            java.lang.String r6 = r1.language
            if (r6 == 0) goto L27
            r31 = r6
            goto L29
        L27:
            r31 = r3
        L29:
            int r3 = r0.bitrate
            r6 = -1
            if (r3 != r6) goto L30
            int r3 = r1.bitrate
        L30:
            r8 = r3
            java.lang.String r3 = r0.codecs
            if (r3 != 0) goto L44
            java.lang.String r6 = r1.codecs
            java.lang.String r6 = com.google.android.exoplayer2.util.Util.getCodecsOfType(r6, r2)
            java.lang.String[] r9 = com.google.android.exoplayer2.util.Util.splitCodecs(r6)
            int r9 = r9.length
            if (r9 != r7) goto L44
            r9 = r6
            goto L45
        L44:
            r9 = r3
        L45:
            com.google.android.exoplayer2.metadata.Metadata r3 = r0.metadata
            if (r3 != 0) goto L4d
            com.google.android.exoplayer2.metadata.Metadata r3 = r1.metadata
        L4b:
            r10 = r3
            goto L54
        L4d:
            com.google.android.exoplayer2.metadata.Metadata r6 = r1.metadata
            com.google.android.exoplayer2.metadata.Metadata r3 = r3.copyWithAppendedEntriesFrom(r6)
            goto L4b
        L54:
            float r3 = r0.frameRate
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 != 0) goto L61
            r6 = 2
            if (r2 != r6) goto L61
            float r3 = r1.frameRate
        L61:
            r20 = r3
            int r2 = r0.selectionFlags
            int r3 = r1.selectionFlags
            r6 = r2 | r3
            int r2 = r0.roleFlags
            int r3 = r1.roleFlags
            r7 = r2 | r3
            com.google.android.exoplayer2.drm.DrmInitData r1 = r1.drmInitData
            com.google.android.exoplayer2.drm.DrmInitData r2 = r0.drmInitData
            com.google.android.exoplayer2.drm.DrmInitData r15 = com.google.android.exoplayer2.drm.DrmInitData.createSessionCreationData(r1, r2)
            com.google.android.exoplayer2.Format r3 = new com.google.android.exoplayer2.Format
            java.lang.String r11 = r0.containerMimeType
            java.lang.String r12 = r0.sampleMimeType
            int r13 = r0.maxInputSize
            java.util.List<byte[]> r14 = r0.initializationData
            long r1 = r0.subsampleOffsetUs
            r16 = r1
            int r1 = r0.width
            int r2 = r0.height
            r18 = r1
            int r1 = r0.rotationDegrees
            r21 = r1
            float r1 = r0.pixelWidthHeightRatio
            r22 = r1
            byte[] r1 = r0.projectionData
            r23 = r1
            int r1 = r0.stereoMode
            r24 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r25 = r1
            int r1 = r0.channelCount
            r26 = r1
            int r1 = r0.sampleRate
            r27 = r1
            int r1 = r0.pcmEncoding
            r28 = r1
            int r1 = r0.encoderDelay
            r29 = r1
            int r1 = r0.encoderPadding
            r30 = r1
            int r1 = r0.accessibilityChannel
            r32 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r33 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r34 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r36 = r0
            r35 = r1
            r19 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            return r3
    }

    public com.google.android.exoplayer2.Format copyWithMaxInputSize(int r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            java.util.List<byte[]> r11 = r0.initializationData
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            long r13 = r0.subsampleOffsetUs
            int r15 = r0.width
            r16 = r1
            int r1 = r0.height
            r17 = r1
            float r1 = r0.frameRate
            r18 = r1
            int r1 = r0.rotationDegrees
            r19 = r1
            float r1 = r0.pixelWidthHeightRatio
            r20 = r1
            byte[] r1 = r0.projectionData
            r21 = r1
            int r1 = r0.stereoMode
            r22 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r23 = r1
            int r1 = r0.channelCount
            r24 = r1
            int r1 = r0.sampleRate
            r25 = r1
            int r1 = r0.pcmEncoding
            r26 = r1
            int r1 = r0.encoderDelay
            r27 = r1
            int r1 = r0.encoderPadding
            r28 = r1
            java.lang.String r1 = r0.language
            r29 = r1
            int r1 = r0.accessibilityChannel
            r30 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r31 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r32 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r32
            r32 = r1
            r1 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r23
            r23 = r24
            r24 = r25
            r25 = r26
            r26 = r27
            r27 = r28
            r28 = r29
            r29 = r30
            r30 = r31
            r31 = r33
            r33 = r0
            r0 = r10
            r10 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithMetadata(com.google.android.exoplayer2.metadata.Metadata r2) {
            r1 = this;
            com.google.android.exoplayer2.drm.DrmInitData r0 = r1.drmInitData
            com.google.android.exoplayer2.Format r1 = r1.copyWithAdjustments(r0, r2)
            return r1
    }

    public com.google.android.exoplayer2.Format copyWithMimeTypeAndCodec(java.lang.String r13, java.lang.String r14) {
            r12 = this;
            java.lang.String r1 = r12.f52480id
            java.lang.String r2 = r12.label
            com.google.android.exoplayer2.metadata.Metadata r5 = r12.metadata
            int r6 = r12.bitrate
            int r7 = r12.width
            int r8 = r12.height
            int r9 = r12.channelCount
            int r10 = r12.selectionFlags
            java.lang.String r11 = r12.language
            r0 = r12
            r3 = r13
            r4 = r14
            com.google.android.exoplayer2.Format r12 = r0.copyWithContainerInfo(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    public com.google.android.exoplayer2.Format copyWithRoleFlags(int r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            int r5 = r0.bitrate
            java.lang.String r6 = r0.codecs
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            java.lang.String r8 = r0.containerMimeType
            java.lang.String r9 = r0.sampleMimeType
            int r10 = r0.maxInputSize
            java.util.List<byte[]> r11 = r0.initializationData
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            long r13 = r0.subsampleOffsetUs
            int r15 = r0.width
            r16 = r1
            int r1 = r0.height
            r17 = r1
            float r1 = r0.frameRate
            r18 = r1
            int r1 = r0.rotationDegrees
            r19 = r1
            float r1 = r0.pixelWidthHeightRatio
            r20 = r1
            byte[] r1 = r0.projectionData
            r21 = r1
            int r1 = r0.stereoMode
            r22 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r23 = r1
            int r1 = r0.channelCount
            r24 = r1
            int r1 = r0.sampleRate
            r25 = r1
            int r1 = r0.pcmEncoding
            r26 = r1
            int r1 = r0.encoderDelay
            r27 = r1
            int r1 = r0.encoderPadding
            r28 = r1
            java.lang.String r1 = r0.language
            r29 = r1
            int r1 = r0.accessibilityChannel
            r30 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r31 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r32 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r32
            r32 = r1
            r1 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r23
            r23 = r24
            r24 = r25
            r25 = r26
            r26 = r27
            r27 = r28
            r28 = r29
            r29 = r30
            r30 = r31
            r31 = r33
            r33 = r0
            r0 = r4
            r4 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithRotationDegrees(int r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            r11 = r10
            int r10 = r0.maxInputSize
            r12 = r11
            java.util.List<byte[]> r11 = r0.initializationData
            r13 = r12
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            r15 = r13
            long r13 = r0.subsampleOffsetUs
            r16 = r15
            int r15 = r0.width
            r17 = r1
            int r1 = r0.height
            r18 = r1
            float r1 = r0.frameRate
            r19 = r1
            float r1 = r0.pixelWidthHeightRatio
            r20 = r1
            byte[] r1 = r0.projectionData
            r21 = r1
            int r1 = r0.stereoMode
            r22 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r23 = r1
            int r1 = r0.channelCount
            r24 = r1
            int r1 = r0.sampleRate
            r25 = r1
            int r1 = r0.pcmEncoding
            r26 = r1
            int r1 = r0.encoderDelay
            r27 = r1
            int r1 = r0.encoderPadding
            r28 = r1
            java.lang.String r1 = r0.language
            r29 = r1
            int r1 = r0.accessibilityChannel
            r30 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r31 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r32 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r32
            r32 = r1
            r1 = r17
            r17 = r19
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r23
            r23 = r24
            r24 = r25
            r25 = r26
            r26 = r27
            r27 = r28
            r28 = r29
            r29 = r30
            r30 = r31
            r31 = r33
            r33 = r0
            r0 = r16
            r16 = r18
            r18 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithSampleRate(int r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            r11 = r10
            int r10 = r0.maxInputSize
            r12 = r11
            java.util.List<byte[]> r11 = r0.initializationData
            r13 = r12
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            r15 = r13
            long r13 = r0.subsampleOffsetUs
            r16 = r15
            int r15 = r0.width
            r17 = r1
            int r1 = r0.height
            r18 = r1
            float r1 = r0.frameRate
            r19 = r1
            int r1 = r0.rotationDegrees
            r20 = r1
            float r1 = r0.pixelWidthHeightRatio
            r21 = r1
            byte[] r1 = r0.projectionData
            r22 = r1
            int r1 = r0.stereoMode
            r23 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r24 = r1
            int r1 = r0.channelCount
            r25 = r1
            int r1 = r0.pcmEncoding
            r26 = r1
            int r1 = r0.encoderDelay
            r27 = r1
            int r1 = r0.encoderPadding
            r28 = r1
            java.lang.String r1 = r0.language
            r29 = r1
            int r1 = r0.accessibilityChannel
            r30 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r31 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r32 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r32
            r32 = r1
            r1 = r17
            r17 = r19
            r19 = r21
            r21 = r23
            r23 = r25
            r25 = r26
            r26 = r27
            r27 = r28
            r28 = r29
            r29 = r30
            r30 = r31
            r31 = r33
            r33 = r0
            r0 = r16
            r16 = r18
            r18 = r20
            r20 = r22
            r22 = r24
            r24 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithSubsampleOffsetUs(long r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            r11 = r10
            int r10 = r0.maxInputSize
            r12 = r11
            java.util.List<byte[]> r11 = r0.initializationData
            r13 = r12
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            int r15 = r0.width
            int r14 = r0.height
            r16 = r1
            float r1 = r0.frameRate
            r17 = r1
            int r1 = r0.rotationDegrees
            r18 = r1
            float r1 = r0.pixelWidthHeightRatio
            r19 = r1
            byte[] r1 = r0.projectionData
            r20 = r1
            int r1 = r0.stereoMode
            r21 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r22 = r1
            int r1 = r0.channelCount
            r23 = r1
            int r1 = r0.sampleRate
            r24 = r1
            int r1 = r0.pcmEncoding
            r25 = r1
            int r1 = r0.encoderDelay
            r26 = r1
            int r1 = r0.encoderPadding
            r27 = r1
            java.lang.String r1 = r0.language
            r28 = r1
            int r1 = r0.accessibilityChannel
            r29 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r30 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r31 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r0
            r32 = r1
            r0 = r13
            r1 = r16
            r16 = r14
            r13 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithVideoSize(int r35, int r36) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            r11 = r10
            int r10 = r0.maxInputSize
            r12 = r11
            java.util.List<byte[]> r11 = r0.initializationData
            r13 = r12
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            r15 = r13
            long r13 = r0.subsampleOffsetUs
            r16 = r1
            float r1 = r0.frameRate
            r17 = r1
            int r1 = r0.rotationDegrees
            r18 = r1
            float r1 = r0.pixelWidthHeightRatio
            r19 = r1
            byte[] r1 = r0.projectionData
            r20 = r1
            int r1 = r0.stereoMode
            r21 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r22 = r1
            int r1 = r0.channelCount
            r23 = r1
            int r1 = r0.sampleRate
            r24 = r1
            int r1 = r0.pcmEncoding
            r25 = r1
            int r1 = r0.encoderDelay
            r26 = r1
            int r1 = r0.encoderPadding
            r27 = r1
            java.lang.String r1 = r0.language
            r28 = r1
            int r1 = r0.accessibilityChannel
            r29 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r30 = r1
            boolean r1 = r0.iTunesEncryptionScheme
            r31 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r0
            r32 = r1
            r0 = r15
            r1 = r16
            r15 = r35
            r16 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
    }

    public com.google.android.exoplayer2.Format copyWithiTunesEncryption(boolean r35) {
            r34 = this;
            r0 = r34
            com.google.android.exoplayer2.Format r1 = new com.google.android.exoplayer2.Format
            r2 = r1
            java.lang.String r1 = r0.f52480id
            r3 = r2
            java.lang.String r2 = r0.label
            r4 = r3
            int r3 = r0.selectionFlags
            r5 = r4
            int r4 = r0.roleFlags
            r6 = r5
            int r5 = r0.bitrate
            r7 = r6
            java.lang.String r6 = r0.codecs
            r8 = r7
            com.google.android.exoplayer2.metadata.Metadata r7 = r0.metadata
            r9 = r8
            java.lang.String r8 = r0.containerMimeType
            r10 = r9
            java.lang.String r9 = r0.sampleMimeType
            r11 = r10
            int r10 = r0.maxInputSize
            r12 = r11
            java.util.List<byte[]> r11 = r0.initializationData
            r13 = r12
            com.google.android.exoplayer2.drm.DrmInitData r12 = r0.drmInitData
            r15 = r13
            long r13 = r0.subsampleOffsetUs
            r16 = r15
            int r15 = r0.width
            r17 = r1
            int r1 = r0.height
            r18 = r1
            float r1 = r0.frameRate
            r19 = r1
            int r1 = r0.rotationDegrees
            r20 = r1
            float r1 = r0.pixelWidthHeightRatio
            r21 = r1
            byte[] r1 = r0.projectionData
            r22 = r1
            int r1 = r0.stereoMode
            r23 = r1
            com.google.android.exoplayer2.video.ColorInfo r1 = r0.colorInfo
            r24 = r1
            int r1 = r0.channelCount
            r25 = r1
            int r1 = r0.sampleRate
            r26 = r1
            int r1 = r0.pcmEncoding
            r27 = r1
            int r1 = r0.encoderDelay
            r28 = r1
            int r1 = r0.encoderPadding
            r29 = r1
            java.lang.String r1 = r0.language
            r30 = r1
            int r1 = r0.accessibilityChannel
            r31 = r1
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r1 = r0.exoMediaCryptoType
            r32 = r1
            int r1 = r0.bitDepth
            float r0 = r0.loudness
            r33 = r0
            r0 = r16
            r16 = r18
            r18 = r20
            r20 = r22
            r22 = r24
            r24 = r26
            r26 = r28
            r28 = r30
            r30 = r32
            r32 = r1
            r1 = r17
            r17 = r19
            r19 = r21
            r21 = r23
            r23 = r25
            r25 = r27
            r27 = r29
            r29 = r31
            r31 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            return r0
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
            if (r7 == 0) goto L119
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<com.google.android.exoplayer2.Format> r3 = com.google.android.exoplayer2.Format.class
            if (r3 == r2) goto L11
            goto L119
        L11:
            com.google.android.exoplayer2.Format r7 = (com.google.android.exoplayer2.Format) r7
            int r2 = r6.hashCode
            if (r2 == 0) goto L1e
            int r3 = r7.hashCode
            if (r3 == 0) goto L1e
            if (r2 == r3) goto L1e
            return r1
        L1e:
            int r2 = r6.selectionFlags
            int r3 = r7.selectionFlags
            if (r2 != r3) goto L119
            int r2 = r6.roleFlags
            int r3 = r7.roleFlags
            if (r2 != r3) goto L119
            int r2 = r6.bitrate
            int r3 = r7.bitrate
            if (r2 != r3) goto L119
            int r2 = r6.maxInputSize
            int r3 = r7.maxInputSize
            if (r2 != r3) goto L119
            long r2 = r6.subsampleOffsetUs
            long r4 = r7.subsampleOffsetUs
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L119
            int r2 = r6.width
            int r3 = r7.width
            if (r2 != r3) goto L119
            int r2 = r6.height
            int r3 = r7.height
            if (r2 != r3) goto L119
            int r2 = r6.rotationDegrees
            int r3 = r7.rotationDegrees
            if (r2 != r3) goto L119
            int r2 = r6.stereoMode
            int r3 = r7.stereoMode
            if (r2 != r3) goto L119
            int r2 = r6.channelCount
            int r3 = r7.channelCount
            if (r2 != r3) goto L119
            int r2 = r6.sampleRate
            int r3 = r7.sampleRate
            if (r2 != r3) goto L119
            int r2 = r6.pcmEncoding
            int r3 = r7.pcmEncoding
            if (r2 != r3) goto L119
            int r2 = r6.encoderDelay
            int r3 = r7.encoderDelay
            if (r2 != r3) goto L119
            int r2 = r6.encoderPadding
            int r3 = r7.encoderPadding
            if (r2 != r3) goto L119
            int r2 = r6.accessibilityChannel
            int r3 = r7.accessibilityChannel
            if (r2 != r3) goto L119
            float r2 = r6.frameRate
            float r3 = r7.frameRate
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 != 0) goto L119
            float r2 = r6.pixelWidthHeightRatio
            float r3 = r7.pixelWidthHeightRatio
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 != 0) goto L119
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r2 = r6.exoMediaCryptoType
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r3 = r7.exoMediaCryptoType
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L119
            java.lang.String r2 = r6.f52480id
            java.lang.String r3 = r7.f52480id
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L119
            java.lang.String r2 = r6.label
            java.lang.String r3 = r7.label
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L119
            java.lang.String r2 = r6.codecs
            java.lang.String r3 = r7.codecs
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L119
            java.lang.String r2 = r6.containerMimeType
            java.lang.String r3 = r7.containerMimeType
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L119
            java.lang.String r2 = r6.sampleMimeType
            java.lang.String r3 = r7.sampleMimeType
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L119
            java.lang.String r2 = r6.language
            java.lang.String r3 = r7.language
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L119
            byte[] r2 = r6.projectionData
            byte[] r3 = r7.projectionData
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L119
            com.google.android.exoplayer2.metadata.Metadata r2 = r6.metadata
            com.google.android.exoplayer2.metadata.Metadata r3 = r7.metadata
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L119
            com.google.android.exoplayer2.video.ColorInfo r2 = r6.colorInfo
            com.google.android.exoplayer2.video.ColorInfo r3 = r7.colorInfo
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L119
            com.google.android.exoplayer2.drm.DrmInitData r2 = r6.drmInitData
            com.google.android.exoplayer2.drm.DrmInitData r3 = r7.drmInitData
            boolean r2 = com.google.android.exoplayer2.util.Util.areEqual(r2, r3)
            if (r2 == 0) goto L119
            boolean r2 = r6.initializationDataEquals(r7)
            if (r2 == 0) goto L119
            boolean r2 = r6.iTunesEncryptionScheme
            boolean r3 = r7.iTunesEncryptionScheme
            if (r2 != r3) goto L119
            int r2 = r6.bitDepth
            int r3 = r7.bitDepth
            if (r2 != r3) goto L119
            float r6 = r6.loudness
            float r7 = r7.loudness
            int r6 = java.lang.Float.compare(r6, r7)
            if (r6 != 0) goto L119
            return r0
        L119:
            return r1
    }

    public int getPixelCount() {
            r2 = this;
            int r0 = r2.width
            r1 = -1
            if (r0 == r1) goto Lc
            int r2 = r2.height
            if (r2 != r1) goto La
            goto Lc
        La:
            int r0 = r0 * r2
            return r0
        Lc:
            return r1
    }

    public int hashCode() {
            r5 = this;
            int r0 = r5.hashCode
            if (r0 != 0) goto Ldf
            java.lang.String r0 = r5.f52480id
            r1 = 0
            if (r0 != 0) goto Lb
            r0 = r1
            goto Lf
        Lb:
            int r0 = r0.hashCode()
        Lf:
            r2 = 527(0x20f, float:7.38E-43)
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.String r0 = r5.label
            if (r0 == 0) goto L1d
            int r0 = r0.hashCode()
            goto L1e
        L1d:
            r0 = r1
        L1e:
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.selectionFlags
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.roleFlags
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.bitrate
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.String r0 = r5.codecs
            if (r0 != 0) goto L36
            r0 = r1
            goto L3a
        L36:
            int r0 = r0.hashCode()
        L3a:
            int r2 = r2 + r0
            int r2 = r2 * 31
            com.google.android.exoplayer2.metadata.Metadata r0 = r5.metadata
            if (r0 != 0) goto L43
            r0 = r1
            goto L47
        L43:
            int r0 = r0.hashCode()
        L47:
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.String r0 = r5.containerMimeType
            if (r0 != 0) goto L50
            r0 = r1
            goto L54
        L50:
            int r0 = r0.hashCode()
        L54:
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.String r0 = r5.sampleMimeType
            if (r0 != 0) goto L5d
            r0 = r1
            goto L61
        L5d:
            int r0 = r0.hashCode()
        L61:
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.maxInputSize
            int r2 = r2 + r0
            int r2 = r2 * 31
            long r3 = r5.subsampleOffsetUs
            int r0 = (int) r3
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.width
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.height
            int r2 = r2 + r0
            int r2 = r2 * 31
            float r0 = r5.frameRate
            int r0 = java.lang.Float.floatToIntBits(r0)
            int r0 = r0 + r2
            int r0 = r0 * 31
            int r2 = r5.rotationDegrees
            int r0 = r0 + r2
            int r0 = r0 * 31
            float r2 = r5.pixelWidthHeightRatio
            int r2 = java.lang.Float.floatToIntBits(r2)
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.stereoMode
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.channelCount
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.sampleRate
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.pcmEncoding
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.encoderDelay
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.encoderPadding
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.String r0 = r5.language
            if (r0 != 0) goto Lb4
            r0 = r1
            goto Lb8
        Lb4:
            int r0 = r0.hashCode()
        Lb8:
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.accessibilityChannel
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.Class<? extends com.google.android.exoplayer2.drm.ExoMediaCrypto> r0 = r5.exoMediaCryptoType
            if (r0 != 0) goto Lc5
            goto Lc9
        Lc5:
            int r1 = r0.hashCode()
        Lc9:
            int r2 = r2 + r1
            int r2 = r2 * 31
            boolean r0 = r5.iTunesEncryptionScheme
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r5.bitDepth
            int r2 = r2 + r0
            int r2 = r2 * 31
            float r0 = r5.loudness
            int r0 = java.lang.Float.floatToIntBits(r0)
            int r0 = r0 + r2
            r5.hashCode = r0
        Ldf:
            int r5 = r5.hashCode
            return r5
    }

    public boolean initializationDataEquals(com.google.android.exoplayer2.Format r5) {
            r4 = this;
            java.util.List<byte[]> r0 = r4.initializationData
            int r0 = r0.size()
            java.util.List<byte[]> r1 = r5.initializationData
            int r1 = r1.size()
            r2 = 0
            if (r0 == r1) goto L10
            return r2
        L10:
            r0 = r2
        L11:
            java.util.List<byte[]> r1 = r4.initializationData
            int r1 = r1.size()
            if (r0 >= r1) goto L33
            java.util.List<byte[]> r1 = r4.initializationData
            java.lang.Object r1 = r1.get(r0)
            byte[] r1 = (byte[]) r1
            java.util.List<byte[]> r3 = r5.initializationData
            java.lang.Object r3 = r3.get(r0)
            byte[] r3 = (byte[]) r3
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            int r0 = r0 + 1
            goto L11
        L33:
            r4 = 1
            return r4
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Format("
            r0.<init>(r1)
            java.lang.String r1 = r3.f52480id
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            java.lang.String r2 = r3.label
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r3.containerMimeType
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r3.sampleMimeType
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r3.codecs
            r0.append(r2)
            r0.append(r1)
            int r2 = r3.bitrate
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r3.language
            r0.append(r2)
            java.lang.String r2 = ", ["
            r0.append(r2)
            int r2 = r3.width
            r0.append(r2)
            r0.append(r1)
            int r2 = r3.height
            r0.append(r2)
            r0.append(r1)
            float r2 = r3.frameRate
            r0.append(r2)
            java.lang.String r2 = "], ["
            r0.append(r2)
            int r2 = r3.channelCount
            r0.append(r2)
            r0.append(r1)
            int r1 = r3.sampleRate
            r0.append(r1)
            java.lang.String r1 = "], bitDepth: "
            r0.append(r1)
            int r3 = r3.bitDepth
            java.lang.String r1 = ")"
            java.lang.String r3 = G8.m.b(r3, r1, r0)
            return r3
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            java.lang.String r0 = r4.f52480id
            r5.writeString(r0)
            java.lang.String r0 = r4.label
            r5.writeString(r0)
            int r0 = r4.selectionFlags
            r5.writeInt(r0)
            int r0 = r4.roleFlags
            r5.writeInt(r0)
            int r0 = r4.bitrate
            r5.writeInt(r0)
            java.lang.String r0 = r4.codecs
            r5.writeString(r0)
            com.google.android.exoplayer2.metadata.Metadata r0 = r4.metadata
            r1 = 0
            r5.writeParcelable(r0, r1)
            java.lang.String r0 = r4.containerMimeType
            r5.writeString(r0)
            java.lang.String r0 = r4.sampleMimeType
            r5.writeString(r0)
            int r0 = r4.maxInputSize
            r5.writeInt(r0)
            java.util.List<byte[]> r0 = r4.initializationData
            int r0 = r0.size()
            r5.writeInt(r0)
            r2 = r1
        L3d:
            if (r2 >= r0) goto L4d
            java.util.List<byte[]> r3 = r4.initializationData
            java.lang.Object r3 = r3.get(r2)
            byte[] r3 = (byte[]) r3
            r5.writeByteArray(r3)
            int r2 = r2 + 1
            goto L3d
        L4d:
            com.google.android.exoplayer2.drm.DrmInitData r0 = r4.drmInitData
            r5.writeParcelable(r0, r1)
            long r2 = r4.subsampleOffsetUs
            r5.writeLong(r2)
            int r0 = r4.width
            r5.writeInt(r0)
            int r0 = r4.height
            r5.writeInt(r0)
            float r0 = r4.frameRate
            r5.writeFloat(r0)
            int r0 = r4.rotationDegrees
            r5.writeInt(r0)
            float r0 = r4.pixelWidthHeightRatio
            r5.writeFloat(r0)
            byte[] r0 = r4.projectionData
            if (r0 == 0) goto L75
            r1 = 1
        L75:
            com.google.android.exoplayer2.util.Util.writeBoolean(r5, r1)
            byte[] r0 = r4.projectionData
            if (r0 == 0) goto L7f
            r5.writeByteArray(r0)
        L7f:
            int r0 = r4.stereoMode
            r5.writeInt(r0)
            com.google.android.exoplayer2.video.ColorInfo r0 = r4.colorInfo
            r5.writeParcelable(r0, r6)
            int r6 = r4.channelCount
            r5.writeInt(r6)
            int r6 = r4.sampleRate
            r5.writeInt(r6)
            int r6 = r4.pcmEncoding
            r5.writeInt(r6)
            int r6 = r4.encoderDelay
            r5.writeInt(r6)
            int r6 = r4.encoderPadding
            r5.writeInt(r6)
            java.lang.String r6 = r4.language
            r5.writeString(r6)
            int r6 = r4.accessibilityChannel
            r5.writeInt(r6)
            boolean r6 = r4.iTunesEncryptionScheme
            com.google.android.exoplayer2.util.Util.writeBoolean(r5, r6)
            int r6 = r4.bitDepth
            r5.writeInt(r6)
            float r4 = r4.loudness
            r5.writeFloat(r4)
            return
    }
}
