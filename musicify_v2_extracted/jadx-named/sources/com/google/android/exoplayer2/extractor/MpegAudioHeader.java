package com.google.android.exoplayer2.extractor;

import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.google.android.exoplayer2.util.MimeTypes;
import p195J3.C2454F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class MpegAudioHeader {
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    private static final int SAMPLES_PER_FRAME_L1 = 384;
    private static final int SAMPLES_PER_FRAME_L2 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V1 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V2 = 576;
    public int bitrate;
    public int channels;
    public int frameSize;
    public String mimeType;
    public int sampleRate;
    public int samplesPerFrame;
    public int version;
    private static final String[] MIME_TYPE_BY_LAYER = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] SAMPLING_RATE_V1 = {AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 32000};
    private static final int[] BITRATE_V1_L1 = {32000, 64000, 96000, 128000, 160000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY, 288000, 320000, 352000, 384000, 416000, 448000};
    private static final int[] BITRATE_V2_L1 = {32000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY};
    private static final int[] BITRATE_V1_L2 = {32000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY, 320000, 384000};
    private static final int[] BITRATE_V1_L3 = {32000, 40000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, AudioVariantThreshold.TRACK_BITRATE_THRESHOLD_HIGH_QUALITY, 320000};
    private static final int[] BITRATE_V2 = {8000, 16000, 24000, 32000, 40000, AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static int getFrameSampleCount(int i10) {
        int i11;
        int i12;
        if (!isMagicPresent(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return getFrameSizeInSamples(i11, i12);
    }

    public static int getFrameSize(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!isMagicPresent(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = SAMPLING_RATE_V1[i14];
        if (i11 == 2) {
            i16 /= 2;
        } else if (i11 == 0) {
            i16 /= 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? BITRATE_V1_L1[i13 - 1] : BITRATE_V2_L1[i13 - 1]) * 12) / i16) + i17) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? BITRATE_V1_L2[i13 - 1] : BITRATE_V1_L3[i13 - 1];
        } else {
            i15 = BITRATE_V2[i13 - 1];
        }
        if (i11 == 3) {
            return C2454F.m3863a(i15, 144, i16, i17);
        }
        return C2454F.m3863a(i12 == 1 ? 72 : 144, i15, i16, i17);
    }

    private static int getFrameSizeInSamples(int i10, int i11) {
        if (i11 == 1) {
            if (i10 == 3) {
                return 1152;
            }
            return SAMPLES_PER_FRAME_L3_V2;
        }
        if (i11 == 2) {
            return 1152;
        }
        if (i11 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    private static boolean isMagicPresent(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    public static boolean populateHeader(int i10, MpegAudioHeader mpegAudioHeader) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int iM3863a;
        int i16;
        int i17;
        if (!isMagicPresent(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return false;
        }
        int i18 = SAMPLING_RATE_V1[i14];
        if (i11 == 2) {
            i18 /= 2;
        } else if (i11 == 0) {
            i18 /= 4;
        }
        int i19 = i18;
        int i20 = (i10 >>> 9) & 1;
        int frameSizeInSamples = getFrameSizeInSamples(i11, i12);
        if (i12 == 3) {
            i15 = i11 == 3 ? BITRATE_V1_L1[i13 - 1] : BITRATE_V2_L1[i13 - 1];
            iM3863a = (((i15 * 12) / i19) + i20) * 4;
        } else if (i11 == 3) {
            i15 = i12 == 2 ? BITRATE_V1_L2[i13 - 1] : BITRATE_V1_L3[i13 - 1];
            iM3863a = C2454F.m3863a(i15, 144, i19, i20);
        } else {
            i15 = BITRATE_V2[i13 - 1];
            iM3863a = C2454F.m3863a(i12 == 1 ? 72 : 144, i15, i19, i20);
        }
        int i21 = i15;
        String str = MIME_TYPE_BY_LAYER[3 - i12];
        if (((i10 >> 6) & 3) == 3) {
            i17 = iM3863a;
            i16 = 1;
        } else {
            int i22 = iM3863a;
            i16 = 2;
            i17 = i22;
        }
        mpegAudioHeader.setValues(i11, str, i17, i19, i16, i21, frameSizeInSamples);
        return true;
    }

    private void setValues(int i10, String str, int i11, int i12, int i13, int i14, int i15) {
        this.version = i10;
        this.mimeType = str;
        this.frameSize = i11;
        this.sampleRate = i12;
        this.channels = i13;
        this.bitrate = i14;
        this.samplesPerFrame = i15;
    }
}
