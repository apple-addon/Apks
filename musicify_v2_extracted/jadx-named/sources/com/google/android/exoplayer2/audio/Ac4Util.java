package com.google.android.exoplayer2.audio;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.AudioVariantThreshold;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Ac4Util {
    public static final int AC40_SYNCWORD = 44096;
    public static final int AC41_SYNCWORD = 44097;
    private static final int CHANNEL_COUNT_2 = 2;
    public static final int HEADER_SIZE_FOR_PARSER = 16;
    private static final int[] SAMPLE_COUNT = {2002, 2000, ReplayShareViewModel.SHARE_ASSET_HEIGHT, 1601, 1600, 1001, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 960, 800, 800, 480, C13449BR.sidePadding, C13449BR.sidePadding, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY};
    public static final int SAMPLE_HEADER_SIZE = 7;

    /* JADX INFO: compiled from: MusicApp */
    public static final class SyncFrameInfo {
        public final int bitstreamVersion;
        public final int channelCount;
        public final int frameSize;
        public final int sampleCount;
        public final int sampleRate;

        private SyncFrameInfo(int i10, int i11, int i12, int i13, int i14) {
            this.bitstreamVersion = i10;
            this.channelCount = i11;
            this.sampleRate = i12;
            this.frameSize = i13;
            this.sampleCount = i14;
        }
    }

    private Ac4Util() {
    }

    public static void getAc4SampleHeader(int i10, ParsableByteArray parsableByteArray) {
        parsableByteArray.reset(7);
        byte[] bArr = parsableByteArray.data;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i10 >> 16) & 255);
        bArr[5] = (byte) ((i10 >> 8) & 255);
        bArr[6] = (byte) (i10 & 255);
    }

    public static Format parseAc4AnnexEFormat(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        parsableByteArray.skipBytes(1);
        return Format.createAudioSampleFormat(str, MimeTypes.AUDIO_AC4, null, -1, -1, 2, ((parsableByteArray.readUnsignedByte() & 32) >> 5) == 1 ? AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS : AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_LOSSLESS, null, drmInitData, 0, str2);
    }

    public static int parseAc4SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return parseAc4SyncframeInfo(new ParsableBitArray(bArr)).sampleCount;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    public static SyncFrameInfo parseAc4SyncframeInfo(ParsableBitArray parsableBitArray) {
        int i10;
        int i11;
        int i12;
        int bits = parsableBitArray.readBits(16);
        int bits2 = parsableBitArray.readBits(16);
        if (bits2 == 65535) {
            bits2 = parsableBitArray.readBits(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i13 = bits2 + i10;
        if (bits == 44097) {
            i13 += 2;
        }
        int i14 = i13;
        int bits3 = parsableBitArray.readBits(2);
        if (bits3 == 3) {
            bits3 += readVariableBits(parsableBitArray, 2);
        }
        int i15 = bits3;
        int bits4 = parsableBitArray.readBits(10);
        if (parsableBitArray.readBit() && parsableBitArray.readBits(3) > 0) {
            parsableBitArray.skipBits(2);
        }
        boolean bit = parsableBitArray.readBit();
        int i16 = AudioVariantThreshold.TRACK_SAMPLE_THRESHOLD_HI_RES_LOSSLESS;
        if (!bit) {
            i16 = 44100;
        }
        int bits5 = parsableBitArray.readBits(4);
        if (i16 != 44100 || bits5 != 13) {
            if (i16 == 48000) {
                int[] iArr = SAMPLE_COUNT;
                if (bits5 < iArr.length) {
                    int i17 = iArr[bits5];
                    int i18 = bits4 % 5;
                    if (i18 == 1) {
                        if (bits5 != 3 || bits5 == 8) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (i18 != 2) {
                        if (i18 == 3) {
                            if (bits5 != 3) {
                            }
                            i11 = i17 + 1;
                        } else if (i18 == 4 && (bits5 == 3 || bits5 == 8 || bits5 == 11)) {
                            i11 = i17 + 1;
                        } else {
                            i12 = i17;
                        }
                    } else if (bits5 == 8 || bits5 == 11) {
                        i11 = i17 + 1;
                    } else {
                        i12 = i17;
                    }
                } else {
                    i11 = 0;
                }
            } else {
                i11 = 0;
            }
            return new SyncFrameInfo(i15, 2, i16, i14, i12);
        }
        i11 = SAMPLE_COUNT[bits5];
        i12 = i11;
        return new SyncFrameInfo(i15, 2, i16, i14, i12);
    }

    public static int parseAc4SyncframeSize(byte[] bArr, int i10) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i12 == 65535) {
            i12 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    private static int readVariableBits(ParsableBitArray parsableBitArray, int i10) {
        int i11 = 0;
        while (true) {
            int bits = parsableBitArray.readBits(i10) + i11;
            if (!parsableBitArray.readBit()) {
                return bits;
            }
            i11 = (bits + 1) << i10;
        }
    }
}
