package com.google.android.exoplayer2.extractor.mp4;

import android.text.TextUtils;
import android.util.Pair;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p000A.C0004e;
import p174I3.C2212d;
import p195J3.C2505j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = Util.getUtf8Bytes("OpusHead");

    /* JADX INFO: compiled from: MusicApp */
    public static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z10) {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z10;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            Assertions.checkState(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            int i10 = this.index + 1;
            this.index = i10;
            if (i10 == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i11 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i11;
                this.nextSamplesPerChunkChangeIndex = i11 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class LudtData {
        LoudnessInfo[] trackLoudnessInfo = new LoudnessInfo[1];
        LoudnessInfo[] albumLoudnessInfo = new LoudnessInfo[1];

        /* JADX INFO: compiled from: MusicApp */
        public static final class LoudnessInfo {
            private float loudness;
            private int loudnessType;
            private float samplePeak;
            private float truePeak;

            public LoudnessInfo(int i10, float f10, float f11, float f12) {
                this.loudnessType = i10;
                this.loudness = f10;
                this.truePeak = f11;
                this.samplePeak = f12;
            }
        }

        public float getTrackLoudness() {
            LoudnessInfo[] loudnessInfoArr = this.trackLoudnessInfo;
            if (loudnessInfoArr == null || loudnessInfoArr.length == 0) {
                return Float.NaN;
            }
            return loudnessInfoArr[0].loudness;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface SampleSizeBox {
        int getSampleCount();

        boolean isFixedSampleSize();

        int readNextSampleSize();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i10) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fixedSampleSize = parsableByteArray.readUnsignedIntToInt();
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return this.fixedSampleSize != 0;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i10 = this.fixedSampleSize;
            return i10 == 0 ? this.data.readUnsignedIntToInt() : i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return false;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i10 = this.fieldSize;
            if (i10 == 8) {
                return this.data.readUnsignedByte();
            }
            if (i10 == 16) {
                return this.data.readUnsignedShort();
            }
            int i11 = this.sampleIndex;
            this.sampleIndex = i11 + 1;
            if (i11 % 2 != 0) {
                return this.currentByte & 15;
            }
            int unsignedByte = this.data.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class TkhdData {
        private final long duration;

        /* JADX INFO: renamed from: id */
        private final int f53932id;
        private final int rotationDegrees;

        public TkhdData(int i10, long j10, int i11) {
            this.f53932id = i10;
            this.duration = j10;
            this.rotationDegrees = i11;
        }
    }

    private AtomParsers() {
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    private static int findEsdsPosition(ParsableByteArray parsableByteArray, int i10, int i11) {
        int position = parsableByteArray.getPosition();
        while (position - i10 < i11) {
            parsableByteArray.setPosition(position);
            int i12 = parsableByteArray.readInt();
            Assertions.checkArgument(i12 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == 1702061171) {
                return position;
            }
            position += i12;
        }
        return -1;
    }

    private static float fixedPointFromBits(int i10, int i11, int i12) {
        int i13 = 1 << i12;
        int i14 = i13 - 1;
        return (((((1 << i11) - 1) - i14) & i10) >> i12) + ((i10 & i14) / i13);
    }

    private static int getTrackTypeForHdlr(int i10) {
        if (i10 == TYPE_soun) {
            return 1;
        }
        if (i10 == TYPE_vide) {
            return 2;
        }
        if (i10 == TYPE_text || i10 == TYPE_sbtl || i10 == TYPE_subt || i10 == TYPE_clcp) {
            return 3;
        }
        return i10 == 1835365473 ? 4 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016c  */
    /* JADX WARN: Code duplicated, block: B:103:0x018c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0191  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:117:0x0219  */
    /* JADX WARN: Code duplicated, block: B:119:0x021e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0243  */
    /* JADX WARN: Code duplicated, block: B:122:0x0248  */
    /* JADX WARN: Code duplicated, block: B:125:0x0286  */
    /* JADX WARN: Code duplicated, block: B:127:0x028e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0291  */
    /* JADX WARN: Code duplicated, block: B:131:0x0298  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:88:0x0135  */
    /* JADX WARN: Code duplicated, block: B:90:0x013e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0140  */
    /* JADX WARN: Code duplicated, block: B:94:0x014f  */
    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i10, int i11, int i12, int i13, String str, boolean z10, DrmInitData drmInitData, StsdData stsdData, int i14) throws ParserException {
        int unsignedShort;
        int unsignedFixedPoint1616;
        int unsignedIntToInt;
        String str2;
        String str3;
        int i15;
        int i16;
        byte[] bArr;
        int i17;
        int iIntValue;
        int iIntValue2;
        int i18;
        boolean z11;
        int i19;
        char c10;
        boolean z12;
        char c11;
        byte b10;
        int iIntValue3;
        int i20;
        int iFindEsdsPosition;
        String str4;
        int i21;
        int iIntValue4 = i10;
        int i22 = i11;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i22 + 16);
        if (z10) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        boolean z13 = true;
        if (unsignedShort == 0 || unsignedShort == 1) {
            int unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            unsignedIntToInt = unsignedShort2;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            unsignedFixedPoint1616 = (int) Math.round(parsableByteArray.readDouble());
            unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(20);
        }
        int position = parsableByteArray.getPosition();
        if (iIntValue4 == 1701733217 || iIntValue4 == 1685220723) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i22, i12);
            if (sampleEntryEncryptionData != null) {
                iIntValue4 = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i14] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData2 = drmInitDataCopyWithSchemeType;
        char c12 = 24931;
        if (iIntValue4 == 1633889587) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue4 == 1700998451) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue4 == 1633889588) {
            str2 = MimeTypes.AUDIO_AC4;
        } else if (iIntValue4 == 1685353315) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue4 == 1685353320 || iIntValue4 == 1685353324) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue4 == 1685353317) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue4 == 1935764850) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else {
            if (iIntValue4 != 1935767394) {
                str3 = MimeTypes.AUDIO_RAW;
                if (iIntValue4 == 1819304813 || iIntValue4 == 1936684916) {
                    i15 = 2;
                } else if (iIntValue4 == 1953984371) {
                    i15 = 268435456;
                } else if (iIntValue4 == 778924083) {
                    str2 = MimeTypes.AUDIO_MPEG;
                } else if (iIntValue4 == 1634492771) {
                    str2 = MimeTypes.AUDIO_ALAC;
                } else if (iIntValue4 == 1634492791) {
                    str2 = MimeTypes.AUDIO_ALAW;
                } else if (iIntValue4 == 1970037111) {
                    str2 = MimeTypes.AUDIO_MLAW;
                } else if (iIntValue4 == 1332770163) {
                    str2 = MimeTypes.AUDIO_OPUS;
                } else if (iIntValue4 == 1716281667) {
                    str2 = MimeTypes.AUDIO_FLAC;
                } else {
                    i15 = -1;
                    str3 = null;
                }
                i16 = position;
                bArr = null;
                i17 = unsignedFixedPoint1616;
                iIntValue = unsignedIntToInt;
                iIntValue2 = 0;
                while (i16 - i22 < i12) {
                    parsableByteArray.setPosition(i16);
                    i18 = parsableByteArray.readInt();
                    if (i18 > 0) {
                        z11 = z13;
                    } else {
                        z11 = false;
                    }
                    Assertions.checkArgument(z11, "childAtomSize should be positive");
                    i19 = parsableByteArray.readInt();
                    if (i19 != 1702061171) {
                        if (z10 || i19 != 2002876005) {
                            if (i19 == 1684103987) {
                                parsableByteArray.setPosition(i16 + 8);
                                stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i13), str, drmInitData2);
                            } else if (i19 == 1684366131) {
                                parsableByteArray.setPosition(i16 + 8);
                                stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i13), str, drmInitData2);
                            } else if (i19 == 1684103988) {
                                parsableByteArray.setPosition(i16 + 8);
                                stsdData.format = Ac4Util.parseAc4AnnexEFormat(parsableByteArray, Integer.toString(i13), str, drmInitData2);
                            } else {
                                if (i19 == 1684305011) {
                                    i15 = i15;
                                    i16 = i16;
                                    i21 = iIntValue2;
                                    i20 = i18;
                                    c11 = 2;
                                    z12 = true;
                                    int i23 = iIntValue;
                                    iIntValue = i23;
                                    iIntValue3 = i17;
                                    stsdData.format = Format.createAudioSampleFormat(Integer.toString(i13), str3, null, -1, -1, i23, i17, null, drmInitData2, 0, str);
                                    c10 = 24931;
                                } else {
                                    i15 = i15;
                                    i16 = i16;
                                    i20 = i18;
                                    i21 = iIntValue2;
                                    iIntValue3 = i17;
                                    c11 = 2;
                                    z12 = true;
                                    if (i19 == 1682927731) {
                                        int i24 = i20 - 8;
                                        byte[] bArr2 = opusMagic;
                                        byte[] bArr3 = new byte[bArr2.length + i24];
                                        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                                        parsableByteArray.setPosition(i16 + 8);
                                        parsableByteArray.readBytes(bArr3, bArr2.length, i24);
                                        bArr = bArr3;
                                    } else if (i19 == 1684425825) {
                                        byte[] bArr4 = new byte[i20 - 8];
                                        bArr4[0] = 102;
                                        bArr4[1] = 76;
                                        bArr4[2] = 97;
                                        bArr4[3] = 67;
                                        parsableByteArray.setPosition(i16 + 12);
                                        parsableByteArray.readBytes(bArr4, 4, i20 - 12);
                                        bArr = bArr4;
                                    } else {
                                        c10 = 24931;
                                        if (i19 == 1634492771) {
                                            int i25 = i20 - 12;
                                            byte[] bArr5 = new byte[i25];
                                            parsableByteArray.setPosition(i16 + 12);
                                            parsableByteArray.readBytes(bArr5, 0, i25);
                                            Pair<Integer, Pair<Integer, Integer>> alacAudioSpecificConfig = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr5);
                                            int iIntValue5 = ((Integer) alacAudioSpecificConfig.first).intValue();
                                            int iIntValue6 = ((Integer) ((Pair) alacAudioSpecificConfig.second).first).intValue();
                                            iIntValue2 = ((Integer) ((Pair) alacAudioSpecificConfig.second).second).intValue();
                                            iIntValue3 = iIntValue5;
                                            bArr = bArr5;
                                            iIntValue = iIntValue6;
                                        }
                                        b10 = -1;
                                    }
                                    iIntValue2 = i21;
                                    c10 = 24931;
                                    b10 = -1;
                                }
                                iIntValue2 = i21;
                                b10 = -1;
                            }
                            i15 = i15;
                            i16 = i16;
                            i20 = i18;
                            i21 = iIntValue2;
                            iIntValue3 = i17;
                            c10 = 24931;
                            c11 = 2;
                            z12 = true;
                            iIntValue2 = i21;
                            b10 = -1;
                        } else {
                            c10 = 24931;
                        }
                        int i26 = i16 + i20;
                        i22 = i11;
                        c12 = c10;
                        i17 = iIntValue3;
                        z13 = z12;
                        i16 = i26;
                        i15 = i15;
                    } else {
                        c10 = c12;
                    }
                    i20 = i18;
                    int i27 = iIntValue2;
                    iIntValue3 = i17;
                    c11 = 2;
                    z12 = true;
                    if (i19 == 1702061171) {
                        iFindEsdsPosition = i16;
                    } else {
                        iFindEsdsPosition = findEsdsPosition(parsableByteArray, i16, i20);
                    }
                    b10 = -1;
                    if (iFindEsdsPosition != -1) {
                        Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                        str4 = (String) esdsFromParent.first;
                        bArr = (byte[]) esdsFromParent.second;
                        if (MimeTypes.AUDIO_AAC.equals(str4)) {
                            Pair<Integer, Integer> aacAudioSpecificConfig = CodecSpecificDataUtil.parseAacAudioSpecificConfig(bArr);
                            iIntValue3 = ((Integer) aacAudioSpecificConfig.first).intValue();
                            iIntValue = ((Integer) aacAudioSpecificConfig.second).intValue();
                        }
                        str3 = str4;
                    }
                    iIntValue2 = i27;
                    int i28 = i16 + i20;
                    i22 = i11;
                    c12 = c10;
                    i17 = iIntValue3;
                    z13 = z12;
                    i16 = i28;
                    i15 = i15;
                }
                int i29 = i15;
                int i30 = iIntValue2;
                int i31 = i17;
                if (stsdData.format == null || str3 == null) {
                }
                Format formatCreateAudioSampleFormat = Format.createAudioSampleFormat(Integer.toString(i13), str3, null, -1, -1, iIntValue, i31, i29, bArr != null ? Collections.singletonList(bArr) : null, drmInitData2, 0, str);
                stsdData.format = formatCreateAudioSampleFormat;
                formatCreateAudioSampleFormat.bitDepth = i30;
                return;
            }
            str2 = MimeTypes.AUDIO_AMR_WB;
        }
        str3 = str2;
        i15 = -1;
        i16 = position;
        bArr = null;
        i17 = unsignedFixedPoint1616;
        iIntValue = unsignedIntToInt;
        iIntValue2 = 0;
        while (i16 - i22 < i12) {
            parsableByteArray.setPosition(i16);
            i18 = parsableByteArray.readInt();
            if (i18 > 0) {
                z11 = z13;
            } else {
                z11 = false;
            }
            Assertions.checkArgument(z11, "childAtomSize should be positive");
            i19 = parsableByteArray.readInt();
            if (i19 != 1702061171) {
                if (z10) {
                }
                if (i19 == 1684103987) {
                    parsableByteArray.setPosition(i16 + 8);
                    stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i13), str, drmInitData2);
                } else if (i19 == 1684366131) {
                    parsableByteArray.setPosition(i16 + 8);
                    stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i13), str, drmInitData2);
                } else {
                    if (i19 == 1684103988) {
                        parsableByteArray.setPosition(i16 + 8);
                        stsdData.format = Ac4Util.parseAc4AnnexEFormat(parsableByteArray, Integer.toString(i13), str, drmInitData2);
                    } else {
                        if (i19 == 1684305011) {
                            i15 = i15;
                            i16 = i16;
                            i21 = iIntValue2;
                            i20 = i18;
                            c11 = 2;
                            z12 = true;
                            int i210 = iIntValue;
                            iIntValue = i210;
                            iIntValue3 = i17;
                            stsdData.format = Format.createAudioSampleFormat(Integer.toString(i13), str3, null, -1, -1, i210, i17, null, drmInitData2, 0, str);
                            c10 = 24931;
                        } else {
                            i15 = i15;
                            i16 = i16;
                            i20 = i18;
                            i21 = iIntValue2;
                            iIntValue3 = i17;
                            c11 = 2;
                            z12 = true;
                            if (i19 == 1682927731) {
                                int i211 = i20 - 8;
                                byte[] bArr6 = opusMagic;
                                byte[] bArr7 = new byte[bArr6.length + i211];
                                System.arraycopy(bArr6, 0, bArr7, 0, bArr6.length);
                                parsableByteArray.setPosition(i16 + 8);
                                parsableByteArray.readBytes(bArr7, bArr6.length, i211);
                                bArr = bArr7;
                            } else if (i19 == 1684425825) {
                                byte[] bArr8 = new byte[i20 - 8];
                                bArr8[0] = 102;
                                bArr8[1] = 76;
                                bArr8[2] = 97;
                                bArr8[3] = 67;
                                parsableByteArray.setPosition(i16 + 12);
                                parsableByteArray.readBytes(bArr8, 4, i20 - 12);
                                bArr = bArr8;
                            } else {
                                c10 = 24931;
                                if (i19 == 1634492771) {
                                    int i212 = i20 - 12;
                                    byte[] bArr9 = new byte[i212];
                                    parsableByteArray.setPosition(i16 + 12);
                                    parsableByteArray.readBytes(bArr9, 0, i212);
                                    Pair<Integer, Pair<Integer, Integer>> alacAudioSpecificConfig2 = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr9);
                                    int iIntValue7 = ((Integer) alacAudioSpecificConfig2.first).intValue();
                                    int iIntValue8 = ((Integer) ((Pair) alacAudioSpecificConfig2.second).first).intValue();
                                    iIntValue2 = ((Integer) ((Pair) alacAudioSpecificConfig2.second).second).intValue();
                                    iIntValue3 = iIntValue7;
                                    bArr = bArr9;
                                    iIntValue = iIntValue8;
                                }
                                b10 = -1;
                            }
                            iIntValue2 = i21;
                            c10 = 24931;
                            b10 = -1;
                        }
                        iIntValue2 = i21;
                        b10 = -1;
                    }
                    int i213 = i16 + i20;
                    i22 = i11;
                    c12 = c10;
                    i17 = iIntValue3;
                    z13 = z12;
                    i16 = i213;
                    i15 = i15;
                }
                i15 = i15;
                i16 = i16;
                i20 = i18;
                i21 = iIntValue2;
                iIntValue3 = i17;
                c10 = 24931;
                c11 = 2;
                z12 = true;
                iIntValue2 = i21;
                b10 = -1;
                int i214 = i16 + i20;
                i22 = i11;
                c12 = c10;
                i17 = iIntValue3;
                z13 = z12;
                i16 = i214;
                i15 = i15;
            } else {
                c10 = c12;
            }
            i20 = i18;
            int i215 = iIntValue2;
            iIntValue3 = i17;
            c11 = 2;
            z12 = true;
            if (i19 == 1702061171) {
                iFindEsdsPosition = i16;
            } else {
                iFindEsdsPosition = findEsdsPosition(parsableByteArray, i16, i20);
            }
            b10 = -1;
            if (iFindEsdsPosition != -1) {
                Pair<String, byte[]> esdsFromParent2 = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                str4 = (String) esdsFromParent2.first;
                bArr = (byte[]) esdsFromParent2.second;
                if (MimeTypes.AUDIO_AAC.equals(str4)) {
                    Pair<Integer, Integer> aacAudioSpecificConfig2 = CodecSpecificDataUtil.parseAacAudioSpecificConfig(bArr);
                    iIntValue3 = ((Integer) aacAudioSpecificConfig2.first).intValue();
                    iIntValue = ((Integer) aacAudioSpecificConfig2.second).intValue();
                }
                str3 = str4;
            }
            iIntValue2 = i215;
            int i216 = i16 + i20;
            i22 = i11;
            c12 = c10;
            i17 = iIntValue3;
            z13 = z12;
            i16 = i216;
            i15 = i15;
        }
        int i217 = i15;
        int i32 = iIntValue2;
        int i33 = i17;
        if (stsdData.format == null) {
        }
    }

    public static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i10, int i11) {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            parsableByteArray.setPosition(i12);
            int i15 = parsableByteArray.readInt();
            int i16 = parsableByteArray.readInt();
            if (i16 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i16 == 1935894637) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i16 == 1935894633) {
                i13 = i12;
                i14 = i15;
            }
            i12 += i15;
        }
        if (!C16311C.CENC_TYPE_cenc.equals(string) && !C16311C.CENC_TYPE_cbc1.equals(string) && !C16311C.CENC_TYPE_cens.equals(string) && !C16311C.CENC_TYPE_cbcs.equals(string)) {
            if (C16311C.CENC_TYPE_itun.equals(string)) {
                return Pair.create(numValueOf, new TrackEncryptionBox(true, string, 0, new byte[0], 0, 0, new byte[0]));
            }
            return null;
        }
        Assertions.checkArgument(numValueOf != null, "frma atom is mandatory");
        Assertions.checkArgument(i13 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i13, i14, string);
        Assertions.checkArgument(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, schiFromParent);
    }

    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType;
        if (containerAtom == null || (leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_elst)) == null) {
            return Pair.create(null, null);
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i10 = 0; i10 < unsignedIntToInt; i10++) {
            jArr[i10] = fullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i10] = fullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static String parseElng(Atom.LeafAtom leafAtom) {
        if (leafAtom == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(4);
        return parsableByteArray.readNullTerminatedString();
    }

    private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray parsableByteArray, int i10) {
        parsableByteArray.setPosition(i10 + 12);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return Pair.create(mimeTypeFromMp4ObjectType, null);
        }
        parsableByteArray.skipBytes(12);
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        return Pair.create(mimeTypeFromMp4ObjectType, bArr);
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i10 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i10 = (i10 << 7) | (unsignedByte & 127);
        }
        return i10;
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        return parsableByteArray.readInt();
    }

    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i10) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i10) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static LudtData.LoudnessInfo parseLoudnessInfo(ParsableByteArray parsableByteArray) {
        int i10 = parsableByteArray.readInt();
        Atom.getAtomTypeString(i10);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedByte = (fullAtomVersion < 2 && fullAtomVersion == 1) ? parsableByteArray.readUnsignedByte() & 63 : 1;
        LudtData.LoudnessInfo loudnessInfo = null;
        for (int i11 = 1; i11 <= unsignedByte; i11++) {
            if (fullAtomVersion >= 1) {
                parsableByteArray.skipBytes(1);
            }
            parsableByteArray.skipBytes(2);
            int unsignedInt24 = parsableByteArray.readUnsignedInt24();
            int i12 = (16773120 & unsignedInt24) >> 12;
            int i13 = unsignedInt24 & 4095;
            float fFixedPointFromBits = i12 == 0 ? Float.NaN : 20.0f - fixedPointFromBits(i12, 12, 5);
            float fFixedPointFromBits2 = i13 != 0 ? 20.0f - fixedPointFromBits(i13, 12, 5) : Float.NaN;
            parsableByteArray.skipBytes(1);
            int unsignedByte2 = parsableByteArray.readUnsignedByte();
            for (int i14 = 1; i14 <= unsignedByte2; i14++) {
                int unsignedByte3 = parsableByteArray.readUnsignedByte();
                float loudnessMethodValue = parseLoudnessMethodValue(unsignedByte3, parsableByteArray.readUnsignedByte());
                int unsignedByte4 = parsableByteArray.readUnsignedByte() & 15;
                if (unsignedByte3 == 1 && unsignedByte4 == 3) {
                    loudnessInfo = new LudtData.LoudnessInfo(i10, loudnessMethodValue, fFixedPointFromBits, fFixedPointFromBits2);
                }
            }
        }
        return loudnessInfo;
    }

    private static float parseLoudnessMethodValue(int i10, int i11) {
        if (i10 >= 1 && i10 <= 5) {
            return fixedPointFromBits(i11, 8, 2) - 57.75f;
        }
        if (i10 == 6) {
            return parseLoudnessRange(i11);
        }
        if (i10 == 7) {
            return (i11 + 80) & 31;
        }
        if (i10 == 8) {
            return i11 & 3;
        }
        if (i10 == 9) {
            return fixedPointFromBits(i11, 8, 1) - 116.0f;
        }
        C2505j.m4000g(i10, "parseLoudnessMethodValue() Unexpected methodDefinition: ", TAG);
        return 0.0f;
    }

    private static float parseLoudnessRange(int i10) {
        return 0.0f;
    }

    private static LudtData parseLudt(ParsableByteArray parsableByteArray) {
        parsableByteArray.skipBytes(8);
        LudtData ludtData = null;
        while (parsableByteArray.getPosition() < parsableByteArray.limit()) {
            int position = parsableByteArray.getPosition();
            int i10 = parsableByteArray.readInt();
            if (i10 < 8) {
                break;
            }
            int i11 = position + i10;
            LudtData.LoudnessInfo loudnessInfo = parseLoudnessInfo(parsableByteArray);
            if (loudnessInfo != null) {
                if (ludtData == null) {
                    ludtData = new LudtData();
                }
                if (loudnessInfo.loudnessType == 1953263477) {
                    ludtData.trackLoudnessInfo[0] = loudnessInfo;
                } else if (loudnessInfo.loudnessType == 1634496373) {
                    ludtData.albumLoudnessInfo[0] = loudnessInfo;
                }
            }
            parsableByteArray.setPosition(i11);
        }
        return ludtData;
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    public static Metadata parseMdtaFromMeta(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_hdlr);
        Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_keys);
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_ilst);
        if (leafAtomOfType == null || leafAtomOfType2 == null || leafAtomOfType3 == null || parseHdlr(leafAtomOfType.data) != TYPE_mdta) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType2.data;
        parsableByteArray.setPosition(12);
        int i10 = parsableByteArray.readInt();
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            strArr[i11] = parsableByteArray.readString(i12 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomOfType3.data;
        parsableByteArray2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.bytesLeft() > 8) {
            int position = parsableByteArray2.getPosition();
            int i13 = parsableByteArray2.readInt();
            int i14 = parsableByteArray2.readInt() - 1;
            if (i14 < 0 || i14 >= i10) {
                C2505j.m4000g(i14, "Skipped metadata with unknown key index: ", TAG);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryFromIlst = MetadataUtil.parseMdtaMetadataEntryFromIlst(parsableByteArray2, position + i13, strArr[i14]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            }
            parsableByteArray2.setPosition(position + i13);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readUnsignedInt();
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i10) {
        parsableByteArray.setPosition(i10 + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            parsableByteArray.setPosition(i12);
            int i13 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.data, i12, i13 + i12);
            }
            i12 += i13;
        }
        return null;
    }

    private static int parseRoleFlagsFromTagc(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        String[] strArrSplit = Util.split(str, ",");
        int i10 = Util.contains(strArrSplit, "public.accessibility.describes-video") ? 512 : 0;
        if (Util.contains(strArrSplit, "public.accessibility.transcribes-spoken-dialog")) {
            i10 |= 4096;
        }
        if (Util.contains(strArrSplit, "public.accessibility.describes-music-and-sound")) {
            i10 |= 1024;
        }
        return Util.contains(strArrSplit, "public.easy-to-read") ? i10 | C16311C.ROLE_FLAG_EASY_TO_READ : i10;
    }

    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i10, int i11) {
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i10 < i11) {
            parsableByteArray.setPosition(position);
            int i12 = parsableByteArray.readInt();
            Assertions.checkArgument(i12 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == 1936289382 && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i12)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i12;
        }
        return null;
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            parsableByteArray.setPosition(i14);
            int i15 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1952804451) {
                int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullAtomVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i12 = unsignedByte & 15;
                    i13 = (unsignedByte & 240) >> 4;
                }
                boolean z10 = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z10 && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z10, str, unsignedByte2, bArr2, i13, i12, bArr);
            }
            i14 += i15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x021c  */
    /* JADX WARN: Code duplicated, block: B:106:0x022c A[LOOP:9: B:104:0x0226->B:106:0x022c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x026b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0279  */
    /* JADX WARN: Code duplicated, block: B:114:0x0281  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:122:0x02da  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:134:0x031a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0354  */
    /* JADX WARN: Code duplicated, block: B:145:0x0356  */
    /* JADX WARN: Code duplicated, block: B:149:0x0368  */
    /* JADX WARN: Code duplicated, block: B:151:0x0376  */
    /* JADX WARN: Code duplicated, block: B:154:0x039d  */
    /* JADX WARN: Code duplicated, block: B:159:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:166:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:167:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:171:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:174:0x03df  */
    /* JADX WARN: Code duplicated, block: B:176:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:177:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:179:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:184:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:186:0x0407  */
    /* JADX WARN: Code duplicated, block: B:188:0x0414  */
    /* JADX WARN: Code duplicated, block: B:190:0x0439  */
    /* JADX WARN: Code duplicated, block: B:199:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0129 A[EDGE_INSN: B:204:0x0129->B:55:0x0129 BREAK  A[LOOP:1: B:51:0x010c->B:54:0x0114], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x03c2 A[EDGE_INSN: B:210:0x03c2->B:164:0x03c2 BREAK  A[LOOP:5: B:147:0x0363->B:163:0x03b8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x03a7 A[ADDED_TO_REGION, EDGE_INSN: B:213:0x03a7->B:157:0x03a7 BREAK  A[LOOP:6: B:152:0x0397->B:156:0x03a2], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x043f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x010e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114 A[LOOP:1: B:51:0x010c->B:54:0x0114, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0151 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x0177  */
    /* JADX WARN: Code duplicated, block: B:73:0x017d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0183  */
    /* JADX WARN: Code duplicated, block: B:78:0x0191 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c9 A[LOOP:3: B:84:0x01be->B:88:0x01c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:98:0x0207  */
    /* JADX WARN: Code duplicated, block: B:99:0x020a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v9, types: [int] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [int] */
    /* JADX WARN: Type inference failed for: r11v13, types: [int] */
    /* JADX WARN: Type inference failed for: r11v14, types: [int] */
    /* JADX WARN: Type inference failed for: r11v38 */
    public static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z10;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        boolean z11;
        boolean z12;
        int i10;
        long[] jArr;
        int[] iArr;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        int i11;
        long[] jArr2;
        long j10;
        int[] iArr2;
        int[] iArr3;
        long jScaleLargeTimestamp;
        long[] jArr3;
        int i12;
        long[] jArr4;
        int i13;
        int i14;
        long[] jArr5;
        boolean z13;
        int[] iArr4;
        int[] iArr5;
        int i15;
        int i16;
        int i17;
        int i18;
        long[] jArr6;
        int[] iArr6;
        int i19;
        int[] iArr7;
        boolean z14;
        boolean z15;
        boolean z16;
        long[] jArr7;
        int[] iArr8;
        int i20;
        int[] iArr9;
        long[] jArr8;
        ?? r11;
        long j11;
        ?? r10;
        long j12;
        int i21;
        int i22;
        int[] iArr10;
        int i23;
        long j13;
        boolean z17;
        int i24;
        int i25;
        int i26;
        long j14;
        long jScaleLargeTimestamp2;
        boolean zCanApplyEditWithGaplessInfo;
        long jScaleLargeTimestamp3;
        long jScaleLargeTimestamp4;
        long[] jArrCopyOf2;
        ParsableByteArray parsableByteArray;
        int[] iArrCopyOf2;
        SampleSizeBox sampleSizeBox;
        int unsignedIntToInt3;
        ParsableByteArray parsableByteArray2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        long j15;
        long j16;
        int i32;
        int i33;
        int i34;
        boolean z18;
        String str;
        long j17;
        int i35;
        boolean zMoveNext;
        int i36;
        int nextSampleSize;
        int i37;
        int unsignedIntToInt4;
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_stsz);
        if (leafAtomOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomOfType);
        } else {
            Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                throw new ParserException("Track has no sample table size information");
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], C16311C.TIME_UNSET);
        }
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stco);
        if (leafAtomOfType3 == null) {
            leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_co64);
            z10 = true;
        } else {
            z10 = false;
        }
        ParsableByteArray parsableByteArray3 = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray4 = containerAtom.getLeafAtomOfType(Atom.TYPE_stsc).data;
        ParsableByteArray parsableByteArray5 = containerAtom.getLeafAtomOfType(Atom.TYPE_stts).data;
        Atom.LeafAtom leafAtomOfType4 = containerAtom.getLeafAtomOfType(Atom.TYPE_stss);
        ParsableByteArray parsableByteArray6 = null;
        ParsableByteArray parsableByteArray7 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        Atom.LeafAtom leafAtomOfType5 = containerAtom.getLeafAtomOfType(Atom.TYPE_ctts);
        ParsableByteArray parsableByteArray8 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray4, parsableByteArray3, z10);
        parsableByteArray5.setPosition(12);
        int unsignedIntToInt5 = parsableByteArray5.readUnsignedIntToInt() - 1;
        int unsignedIntToInt6 = parsableByteArray5.readUnsignedIntToInt();
        int unsignedIntToInt7 = parsableByteArray5.readUnsignedIntToInt();
        if (parsableByteArray8 != null) {
            parsableByteArray8.setPosition(12);
            unsignedIntToInt = parsableByteArray8.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        int unsignedIntToInt8 = -1;
        if (parsableByteArray7 != null) {
            parsableByteArray7.setPosition(12);
            unsignedIntToInt2 = parsableByteArray7.readUnsignedIntToInt();
            unsignedIntToInt8 = unsignedIntToInt2 > 0 ? parsableByteArray7.readUnsignedIntToInt() - 1 : -1;
            if (stz2SampleSizeBox.isFixedSampleSize()) {
                z11 = false;
                if (!MimeTypes.AUDIO_RAW.equals(track.format.sampleMimeType) && unsignedIntToInt5 == 0 && unsignedIntToInt == 0 && unsignedIntToInt2 == 0) {
                    z12 = true;
                }
                if (z12) {
                    i10 = 1;
                    int i38 = chunkIterator.length;
                    jArr = new long[i38];
                    iArr = new int[i38];
                    while (chunkIterator.moveNext()) {
                        int i39 = chunkIterator.index;
                        jArr[i39] = chunkIterator.offset;
                        iArr[i39] = chunkIterator.numSamples;
                    }
                    Format format = track.format;
                    FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format.pcmEncoding, format.channelCount), jArr, iArr, unsignedIntToInt7);
                    jArrCopyOf = resultsRechunk.offsets;
                    iArrCopyOf = resultsRechunk.sizes;
                    i11 = resultsRechunk.maximumSize;
                    long[] jArr9 = resultsRechunk.timestamps;
                    int[] iArr11 = resultsRechunk.flags;
                    jArr2 = jArr9;
                    j10 = resultsRechunk.duration;
                    iArr2 = iArr11;
                    sampleCount = sampleCount;
                } else {
                    jArrCopyOf = new long[sampleCount];
                    iArrCopyOf = new int[sampleCount];
                    i10 = 1;
                    jArrCopyOf2 = new long[sampleCount];
                    parsableByteArray = parsableByteArray8;
                    iArrCopyOf2 = new int[sampleCount];
                    int i40 = unsignedIntToInt8;
                    sampleSizeBox = stz2SampleSizeBox;
                    unsignedIntToInt3 = i40;
                    parsableByteArray2 = parsableByteArray6;
                    i27 = unsignedIntToInt;
                    i28 = z11 ? 1 : 0;
                    i29 = i28;
                    i11 = i29 == true ? 1 : 0;
                    i30 = i11 == true ? 1 : 0;
                    i31 = i30;
                    j15 = 0;
                    j16 = 0;
                    while (true) {
                        if (i28 < sampleCount) {
                            boolean z19 = sampleCount == true ? 1 : 0;
                            i32 = unsignedIntToInt5;
                            i33 = unsignedIntToInt6;
                            i34 = i30;
                            break;
                        }
                        j17 = j16;
                        i35 = i30;
                        zMoveNext = true;
                        while (i35 == 0) {
                            zMoveNext = chunkIterator.moveNext();
                            if (zMoveNext) {
                                break;
                            }
                            int i41 = unsignedIntToInt5;
                            long j18 = chunkIterator.offset;
                            i35 = chunkIterator.numSamples;
                            j17 = j18;
                            unsignedIntToInt5 = i41;
                            unsignedIntToInt6 = unsignedIntToInt6;
                            sampleCount = sampleCount == true ? 1 : 0;
                        }
                        i36 = sampleCount;
                        i32 = unsignedIntToInt5;
                        i33 = unsignedIntToInt6;
                        if (!zMoveNext) {
                            Log.m20256w(TAG, "Unexpected end of chunk data");
                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                            sampleCount = i28;
                            i34 = i35;
                            break;
                        }
                        if (parsableByteArray != null) {
                            unsignedIntToInt4 = i31 == true ? 1 : 0;
                            while (unsignedIntToInt4 == 0 && i27 > 0) {
                                unsignedIntToInt4 = parsableByteArray.readUnsignedIntToInt();
                                i29 = parsableByteArray.readInt();
                                i27--;
                            }
                            i31 = unsignedIntToInt4 - 1;
                        }
                        jArrCopyOf[i28] = j17;
                        nextSampleSize = sampleSizeBox.readNextSampleSize();
                        iArrCopyOf[i28] = nextSampleSize;
                        if (nextSampleSize > i11) {
                            i11 = nextSampleSize;
                        }
                        jArrCopyOf2[i28] = j15 + ((long) i29);
                        if (parsableByteArray2 == null) {
                            i37 = 1;
                        } else {
                            i37 = z11 ? 1 : 0;
                        }
                        iArrCopyOf2[i28] = i37;
                        if (i28 == unsignedIntToInt3) {
                            iArrCopyOf2[i28] = 1;
                            unsignedIntToInt2--;
                            if (unsignedIntToInt2 > 0) {
                                unsignedIntToInt3 = parsableByteArray2.readUnsignedIntToInt() - 1;
                            }
                        }
                        j15 += (long) unsignedIntToInt7;
                        unsignedIntToInt6 = i33 - 1;
                        if (unsignedIntToInt6 == 0 || i32 <= 0) {
                            unsignedIntToInt5 = i32;
                        } else {
                            unsignedIntToInt5 = i32 - 1;
                            unsignedIntToInt6 = parsableByteArray5.readUnsignedIntToInt();
                            unsignedIntToInt7 = parsableByteArray5.readInt();
                        }
                        long j19 = j17 + ((long) iArrCopyOf[i28]);
                        i30 = i35 - 1;
                        i28++;
                        j16 = j19;
                        unsignedIntToInt3 = unsignedIntToInt3;
                        sampleCount = i36 == true ? 1 : 0;
                    }
                    long j20 = j15 + ((long) i29);
                    while (true) {
                        if (i27 > 0) {
                            z18 = true;
                            break;
                        }
                        if (parsableByteArray.readUnsignedIntToInt() != 0) {
                            z18 = z11 ? 1 : 0;
                            break;
                        }
                        parsableByteArray.readInt();
                        i27--;
                    }
                    if (unsignedIntToInt2 == 0 || i33 != 0 || i34 != 0 || i32 != 0 || i31 != 0 || !z18) {
                        StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                        C2212d.m3579f(sb2, track.f53933id, ": remainingSynchronizationSamples ", unsignedIntToInt2, ", remainingSamplesAtTimestampDelta ");
                        C2212d.m3579f(sb2, i33, ", remainingSamplesInChunk ", i34, ", remainingTimestampDeltaChanges ");
                        sb2.append(i32);
                        sb2.append(", remainingSamplesAtTimestampOffset ");
                        sb2.append(i31 == true ? 1 : 0 ? 1 : 0);
                        if (z18) {
                            str = "";
                        } else {
                            str = ", ctts invalid";
                        }
                        sb2.append(str);
                        Log.m20256w(TAG, sb2.toString());
                    }
                    iArr2 = iArrCopyOf2;
                    jArr2 = jArrCopyOf2;
                    j10 = j20;
                }
                iArr3 = iArrCopyOf;
                jScaleLargeTimestamp = Util.scaleLargeTimestamp(j10, 1000000L, track.timescale);
                jArr3 = track.editListDurations;
                if (jArr3 == null) {
                    Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
                    return new TrackSampleTable(track, jArrCopyOf, iArr3, i11 == true ? 1 : 0, jArr2, iArr2, jScaleLargeTimestamp);
                }
                i12 = sampleCount;
                jArr4 = jArrCopyOf;
                i13 = i11;
                i14 = i10;
                if (jArr3.length == i14 && track.type == i14 && jArr2.length >= 2) {
                    j14 = track.editListMediaTimes[z11 ? 1 : 0];
                    jScaleLargeTimestamp2 = j14 + Util.scaleLargeTimestamp(jArr3[z11 ? 1 : 0], track.timescale, track.movieTimescale);
                    long j21 = j10;
                    long[] jArr10 = jArr2;
                    zCanApplyEditWithGaplessInfo = canApplyEditWithGaplessInfo(jArr10, j21, j14, jScaleLargeTimestamp2);
                    jArr2 = jArr10;
                    j10 = j21;
                    if (zCanApplyEditWithGaplessInfo) {
                        jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j14 - jArr2[z11 ? 1 : 0], track.format.sampleRate, track.timescale);
                        jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j10 - jScaleLargeTimestamp2, track.format.sampleRate, track.timescale);
                        if ((jScaleLargeTimestamp3 == 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                            gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                            gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                            Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
                            return new TrackSampleTable(track, jArr4, iArr3, i13 == true ? 1 : 0, jArr2, iArr2, Util.scaleLargeTimestamp(track.editListDurations[z11 ? 1 : 0], 1000000L, track.movieTimescale));
                        }
                    }
                    jArr4 = jArr4;
                    iArr3 = iArr3;
                }
                jArr5 = track.editListDurations;
                if (jArr5.length != 1 && jArr5[z11 ? 1 : 0] == 0) {
                    long j22 = track.editListMediaTimes[z11 ? 1 : 0];
                    for (int i42 = z11 ? 1 : 0; i42 < jArr2.length; i42++) {
                        jArr2[i42] = Util.scaleLargeTimestamp(jArr2[i42] - j22, 1000000L, track.timescale);
                    }
                    return new TrackSampleTable(track, jArr4, iArr3, i13 == true ? 1 : 0, jArr2, iArr2, Util.scaleLargeTimestamp(j10 - j22, 1000000L, track.timescale));
                }
                if (track.type == 1) {
                    z13 = true;
                } else {
                    z13 = z11 ? 1 : 0;
                }
                iArr4 = new int[jArr5.length];
                iArr5 = new int[jArr5.length];
                i15 = z11 ? 1 : 0;
                i16 = i15;
                i17 = i16 == true ? 1 : 0;
                i18 = i17;
                while (true) {
                    jArr6 = track.editListDurations;
                    if (i15 < jArr6.length) {
                        break;
                    }
                    iArr10 = iArr4;
                    i23 = i15;
                    j13 = track.editListMediaTimes[i23 == true ? 1 : 0];
                    if (j13 != -1) {
                        long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(jArr6[i23 == true ? 1 : 0], track.timescale, track.movieTimescale);
                        iArr10[i23 == true ? 1 : 0] = Util.binarySearchCeil(jArr2, j13, true, true);
                        long j23 = j13 + jScaleLargeTimestamp5;
                        z17 = z11;
                        iArr5[i23 == true ? 1 : 0] = Util.binarySearchCeil(jArr2, j23, z13, z17);
                        while (true) {
                            i24 = iArr10[i23 == true ? 1 : 0];
                            i25 = iArr5[i23 == true ? 1 : 0];
                            if (i24 >= i25 || (iArr2[i24] & 1) != 0) {
                                break;
                            }
                            iArr10[i23 == true ? 1 : 0] = i24 + 1;
                        }
                        i17 += i25 - i24;
                        if (i18 != i24) {
                            i26 = 1;
                        } else {
                            i26 = z17 ? 1 : 0;
                        }
                        i16 = (i16 == true ? 1 : 0) | i26;
                        i18 = i25;
                    } else {
                        z17 = z11;
                    }
                    i15 = (i23 == true ? 1 : 0) + 1;
                    i13 = i13;
                    z11 = z17;
                    iArr3 = iArr3;
                    iArr4 = iArr10;
                }
                iArr6 = iArr3;
                i19 = i13;
                iArr7 = iArr4;
                z14 = z11;
                if (i17 != i12) {
                    z15 = true;
                } else {
                    z15 = z14 ? 1 : 0;
                }
                z16 = (i16 == true ? 1 : 0) | z15;
                if (z16 != 0) {
                    jArr7 = new long[i17];
                } else {
                    jArr7 = jArr4;
                }
                if (z16 != 0) {
                    iArr8 = new int[i17];
                } else {
                    iArr8 = iArr6;
                }
                if (z16 != 0) {
                    i20 = z14 ? 1 : 0;
                } else {
                    i20 = i19 == true ? 1 : 0;
                }
                if (z16 != 0) {
                    iArr9 = new int[i17];
                } else {
                    iArr9 = iArr2;
                }
                jArr8 = new long[i17];
                boolean z20 = z14;
                r11 = z20;
                j11 = 0;
                r10 = z20;
                while (r10 < track.editListDurations.length) {
                    j12 = track.editListMediaTimes[r10];
                    i21 = iArr7[r10];
                    i22 = iArr5[r10];
                    int[] iArr12 = iArr5;
                    if (z16 != 0) {
                        int i43 = i22 - i21;
                        System.arraycopy(jArr4, i21, jArr7, r11, i43);
                        System.arraycopy(iArr6, i21, iArr8, r11, i43);
                        System.arraycopy(iArr2, i21, iArr9, r11, i43);
                    }
                    while (i21 < i22) {
                        long[] jArr11 = jArr4;
                        int[] iArr13 = iArr8;
                        jArr8[r11] = Util.scaleLargeTimestamp(j11, 1000000L, track.movieTimescale) + Util.scaleLargeTimestamp(jArr2[i21] - j12, 1000000L, track.timescale);
                        if (z16 == 0 && iArr13[r11] > i20) {
                            i20 = iArr6[i21];
                        }
                        r11++;
                        i21++;
                        jArr4 = jArr11;
                        iArr8 = iArr13;
                    }
                    j11 += track.editListDurations[r10];
                    jArr4 = jArr4;
                    iArr8 = iArr8;
                    iArr5 = iArr12;
                    r10++;
                    r11 = r11;
                }
                return new TrackSampleTable(track, jArr7, iArr8, i20 == true ? 1 : 0, jArr8, iArr9, Util.scaleLargeTimestamp(j11, 1000000L, track.movieTimescale));
            }
            z11 = false;
            z12 = z11 ? 1 : 0;
            if (z12) {
                jArrCopyOf = new long[sampleCount];
                iArrCopyOf = new int[sampleCount];
                i10 = 1;
                jArrCopyOf2 = new long[sampleCount];
                parsableByteArray = parsableByteArray8;
                iArrCopyOf2 = new int[sampleCount];
                int i44 = unsignedIntToInt8;
                sampleSizeBox = stz2SampleSizeBox;
                unsignedIntToInt3 = i44;
                parsableByteArray2 = parsableByteArray6;
                i27 = unsignedIntToInt;
                i28 = z11 ? 1 : 0;
                i29 = i28;
                i11 = i29 == true ? 1 : 0;
                i30 = i11 == true ? 1 : 0;
                i31 = i30;
                j15 = 0;
                j16 = 0;
                while (true) {
                    if (i28 < sampleCount) {
                        boolean z110 = sampleCount == true ? 1 : 0;
                        i32 = unsignedIntToInt5;
                        i33 = unsignedIntToInt6;
                        i34 = i30;
                        break;
                    }
                    j17 = j16;
                    i35 = i30;
                    zMoveNext = true;
                    while (i35 == 0) {
                        zMoveNext = chunkIterator.moveNext();
                        if (zMoveNext) {
                            break;
                            break;
                        }
                        int i45 = unsignedIntToInt5;
                        long j110 = chunkIterator.offset;
                        i35 = chunkIterator.numSamples;
                        j17 = j110;
                        unsignedIntToInt5 = i45;
                        unsignedIntToInt6 = unsignedIntToInt6;
                        sampleCount = sampleCount == true ? 1 : 0;
                    }
                    i36 = sampleCount;
                    i32 = unsignedIntToInt5;
                    i33 = unsignedIntToInt6;
                    if (!zMoveNext) {
                        Log.m20256w(TAG, "Unexpected end of chunk data");
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                        sampleCount = i28;
                        i34 = i35;
                        break;
                    }
                    if (parsableByteArray != null) {
                        unsignedIntToInt4 = i31 == true ? 1 : 0;
                        while (unsignedIntToInt4 == 0) {
                            unsignedIntToInt4 = parsableByteArray.readUnsignedIntToInt();
                            i29 = parsableByteArray.readInt();
                            i27--;
                        }
                        i31 = unsignedIntToInt4 - 1;
                    }
                    jArrCopyOf[i28] = j17;
                    nextSampleSize = sampleSizeBox.readNextSampleSize();
                    iArrCopyOf[i28] = nextSampleSize;
                    if (nextSampleSize > i11) {
                        i11 = nextSampleSize;
                    }
                    jArrCopyOf2[i28] = j15 + ((long) i29);
                    if (parsableByteArray2 == null) {
                        i37 = 1;
                    } else {
                        i37 = z11 ? 1 : 0;
                    }
                    iArrCopyOf2[i28] = i37;
                    if (i28 == unsignedIntToInt3) {
                        iArrCopyOf2[i28] = 1;
                        unsignedIntToInt2--;
                        if (unsignedIntToInt2 > 0) {
                            unsignedIntToInt3 = parsableByteArray2.readUnsignedIntToInt() - 1;
                        }
                    }
                    j15 += (long) unsignedIntToInt7;
                    unsignedIntToInt6 = i33 - 1;
                    if (unsignedIntToInt6 == 0) {
                        unsignedIntToInt5 = i32;
                    } else {
                        unsignedIntToInt5 = i32;
                    }
                    long j111 = j17 + ((long) iArrCopyOf[i28]);
                    i30 = i35 - 1;
                    i28++;
                    j16 = j111;
                    unsignedIntToInt3 = unsignedIntToInt3;
                    sampleCount = i36 == true ? 1 : 0;
                }
                long j24 = j15 + ((long) i29);
                while (true) {
                    if (i27 > 0) {
                        z18 = true;
                        break;
                    }
                    if (parsableByteArray.readUnsignedIntToInt() != 0) {
                        z18 = z11 ? 1 : 0;
                        break;
                    }
                    parsableByteArray.readInt();
                    i27--;
                }
                if (unsignedIntToInt2 == 0) {
                    StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                    C2212d.m3579f(sb3, track.f53933id, ": remainingSynchronizationSamples ", unsignedIntToInt2, ", remainingSamplesAtTimestampDelta ");
                    C2212d.m3579f(sb3, i33, ", remainingSamplesInChunk ", i34, ", remainingTimestampDeltaChanges ");
                    sb3.append(i32);
                    sb3.append(", remainingSamplesAtTimestampOffset ");
                    sb3.append(i31 == true ? 1 : 0 ? 1 : 0);
                    if (z18) {
                        str = ", ctts invalid";
                    } else {
                        str = "";
                    }
                    sb3.append(str);
                    Log.m20256w(TAG, sb3.toString());
                } else {
                    StringBuilder sb4 = new StringBuilder("Inconsistent stbl box for track ");
                    C2212d.m3579f(sb4, track.f53933id, ": remainingSynchronizationSamples ", unsignedIntToInt2, ", remainingSamplesAtTimestampDelta ");
                    C2212d.m3579f(sb4, i33, ", remainingSamplesInChunk ", i34, ", remainingTimestampDeltaChanges ");
                    sb4.append(i32);
                    sb4.append(", remainingSamplesAtTimestampOffset ");
                    sb4.append(i31 == true ? 1 : 0 ? 1 : 0);
                    if (z18) {
                        str = ", ctts invalid";
                    } else {
                        str = "";
                    }
                    sb4.append(str);
                    Log.m20256w(TAG, sb4.toString());
                }
                iArr2 = iArrCopyOf2;
                jArr2 = jArrCopyOf2;
                j10 = j24;
            } else {
                i10 = 1;
                int i310 = chunkIterator.length;
                jArr = new long[i310];
                iArr = new int[i310];
                while (chunkIterator.moveNext()) {
                    int i311 = chunkIterator.index;
                    jArr[i311] = chunkIterator.offset;
                    iArr[i311] = chunkIterator.numSamples;
                }
                Format format2 = track.format;
                FixedSampleSizeRechunker.Results resultsRechunk2 = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format2.pcmEncoding, format2.channelCount), jArr, iArr, unsignedIntToInt7);
                jArrCopyOf = resultsRechunk2.offsets;
                iArrCopyOf = resultsRechunk2.sizes;
                i11 = resultsRechunk2.maximumSize;
                long[] jArr12 = resultsRechunk2.timestamps;
                int[] iArr14 = resultsRechunk2.flags;
                jArr2 = jArr12;
                j10 = resultsRechunk2.duration;
                iArr2 = iArr14;
                sampleCount = sampleCount;
            }
            iArr3 = iArrCopyOf;
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j10, 1000000L, track.timescale);
            jArr3 = track.editListDurations;
            if (jArr3 == null) {
                Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
                return new TrackSampleTable(track, jArrCopyOf, iArr3, i11 == true ? 1 : 0, jArr2, iArr2, jScaleLargeTimestamp);
            }
            i12 = sampleCount;
            jArr4 = jArrCopyOf;
            i13 = i11;
            i14 = i10;
            if (jArr3.length == i14) {
                j14 = track.editListMediaTimes[z11 ? 1 : 0];
                jScaleLargeTimestamp2 = j14 + Util.scaleLargeTimestamp(jArr3[z11 ? 1 : 0], track.timescale, track.movieTimescale);
                long j25 = j10;
                long[] jArr13 = jArr2;
                zCanApplyEditWithGaplessInfo = canApplyEditWithGaplessInfo(jArr13, j25, j14, jScaleLargeTimestamp2);
                jArr2 = jArr13;
                j10 = j25;
                if (zCanApplyEditWithGaplessInfo) {
                    jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j14 - jArr2[z11 ? 1 : 0], track.format.sampleRate, track.timescale);
                    jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j10 - jScaleLargeTimestamp2, track.format.sampleRate, track.timescale);
                    if (jScaleLargeTimestamp3 == 0) {
                        gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                        gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                        Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
                        return new TrackSampleTable(track, jArr4, iArr3, i13 == true ? 1 : 0, jArr2, iArr2, Util.scaleLargeTimestamp(track.editListDurations[z11 ? 1 : 0], 1000000L, track.movieTimescale));
                    }
                    gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                    gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                    Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
                    return new TrackSampleTable(track, jArr4, iArr3, i13 == true ? 1 : 0, jArr2, iArr2, Util.scaleLargeTimestamp(track.editListDurations[z11 ? 1 : 0], 1000000L, track.movieTimescale));
                }
                jArr4 = jArr4;
                iArr3 = iArr3;
            }
            jArr5 = track.editListDurations;
            if (jArr5.length != 1) {
            }
            if (track.type == 1) {
                z13 = true;
            } else {
                z13 = z11 ? 1 : 0;
            }
            iArr4 = new int[jArr5.length];
            iArr5 = new int[jArr5.length];
            i15 = z11 ? 1 : 0;
            i16 = i15;
            i17 = i16 == true ? 1 : 0;
            i18 = i17;
            while (true) {
                jArr6 = track.editListDurations;
                if (i15 < jArr6.length) {
                    break;
                    break;
                }
                iArr10 = iArr4;
                i23 = i15;
                j13 = track.editListMediaTimes[i23 == true ? 1 : 0];
                if (j13 != -1) {
                    long jScaleLargeTimestamp6 = Util.scaleLargeTimestamp(jArr6[i23 == true ? 1 : 0], track.timescale, track.movieTimescale);
                    iArr10[i23 == true ? 1 : 0] = Util.binarySearchCeil(jArr2, j13, true, true);
                    long j26 = j13 + jScaleLargeTimestamp6;
                    z17 = z11;
                    iArr5[i23 == true ? 1 : 0] = Util.binarySearchCeil(jArr2, j26, z13, z17);
                    while (true) {
                        i24 = iArr10[i23 == true ? 1 : 0];
                        i25 = iArr5[i23 == true ? 1 : 0];
                        if (i24 >= i25) {
                            break;
                        }
                        break;
                        break;
                        iArr10[i23 == true ? 1 : 0] = i24 + 1;
                    }
                    i17 += i25 - i24;
                    if (i18 != i24) {
                        i26 = 1;
                    } else {
                        i26 = z17 ? 1 : 0;
                    }
                    i16 = (i16 == true ? 1 : 0) | i26;
                    i18 = i25;
                } else {
                    z17 = z11;
                }
                i15 = (i23 == true ? 1 : 0) + 1;
                i13 = i13;
                z11 = z17;
                iArr3 = iArr3;
                iArr4 = iArr10;
            }
            iArr6 = iArr3;
            i19 = i13;
            iArr7 = iArr4;
            z14 = z11;
            if (i17 != i12) {
                z15 = true;
            } else {
                z15 = z14 ? 1 : 0;
            }
            z16 = (i16 == true ? 1 : 0) | z15;
            if (z16 != 0) {
                jArr7 = new long[i17];
            } else {
                jArr7 = jArr4;
            }
            if (z16 != 0) {
                iArr8 = new int[i17];
            } else {
                iArr8 = iArr6;
            }
            if (z16 != 0) {
                i20 = z14 ? 1 : 0;
            } else {
                i20 = i19 == true ? 1 : 0;
            }
            if (z16 != 0) {
                iArr9 = new int[i17];
            } else {
                iArr9 = iArr2;
            }
            jArr8 = new long[i17];
            boolean z21 = z14;
            r11 = z21;
            j11 = 0;
            r10 = z21;
            while (r10 < track.editListDurations.length) {
                j12 = track.editListMediaTimes[r10];
                i21 = iArr7[r10];
                i22 = iArr5[r10];
                int[] iArr15 = iArr5;
                if (z16 != 0) {
                    int i46 = i22 - i21;
                    System.arraycopy(jArr4, i21, jArr7, r11, i46);
                    System.arraycopy(iArr6, i21, iArr8, r11, i46);
                    System.arraycopy(iArr2, i21, iArr9, r11, i46);
                }
                while (i21 < i22) {
                    long[] jArr14 = jArr4;
                    int[] iArr16 = iArr8;
                    jArr8[r11] = Util.scaleLargeTimestamp(j11, 1000000L, track.movieTimescale) + Util.scaleLargeTimestamp(jArr2[i21] - j12, 1000000L, track.timescale);
                    if (z16 == 0) {
                    }
                    r11++;
                    i21++;
                    jArr4 = jArr14;
                    iArr8 = iArr16;
                }
                j11 += track.editListDurations[r10];
                jArr4 = jArr4;
                iArr8 = iArr8;
                iArr5 = iArr15;
                r10++;
                r11 = r11;
            }
            return new TrackSampleTable(track, jArr7, iArr8, i20 == true ? 1 : 0, jArr8, iArr9, Util.scaleLargeTimestamp(j11, 1000000L, track.movieTimescale));
        }
        unsignedIntToInt2 = 0;
        parsableByteArray6 = parsableByteArray7;
        if (stz2SampleSizeBox.isFixedSampleSize()) {
            z11 = false;
            if (!MimeTypes.AUDIO_RAW.equals(track.format.sampleMimeType)) {
            }
            if (z12) {
                jArrCopyOf = new long[sampleCount];
                iArrCopyOf = new int[sampleCount];
                i10 = 1;
                jArrCopyOf2 = new long[sampleCount];
                parsableByteArray = parsableByteArray8;
                iArrCopyOf2 = new int[sampleCount];
                int i47 = unsignedIntToInt8;
                sampleSizeBox = stz2SampleSizeBox;
                unsignedIntToInt3 = i47;
                parsableByteArray2 = parsableByteArray6;
                i27 = unsignedIntToInt;
                i28 = z11 ? 1 : 0;
                i29 = i28;
                i11 = i29 == true ? 1 : 0;
                i30 = i11 == true ? 1 : 0;
                i31 = i30;
                j15 = 0;
                j16 = 0;
                while (true) {
                    if (i28 < sampleCount) {
                        boolean z111 = sampleCount == true ? 1 : 0;
                        i32 = unsignedIntToInt5;
                        i33 = unsignedIntToInt6;
                        i34 = i30;
                        break;
                    }
                    j17 = j16;
                    i35 = i30;
                    zMoveNext = true;
                    while (i35 == 0) {
                        zMoveNext = chunkIterator.moveNext();
                        if (zMoveNext) {
                            break;
                            break;
                        }
                        int i48 = unsignedIntToInt5;
                        long j112 = chunkIterator.offset;
                        i35 = chunkIterator.numSamples;
                        j17 = j112;
                        unsignedIntToInt5 = i48;
                        unsignedIntToInt6 = unsignedIntToInt6;
                        sampleCount = sampleCount == true ? 1 : 0;
                    }
                    i36 = sampleCount;
                    i32 = unsignedIntToInt5;
                    i33 = unsignedIntToInt6;
                    if (!zMoveNext) {
                        Log.m20256w(TAG, "Unexpected end of chunk data");
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                        sampleCount = i28;
                        i34 = i35;
                        break;
                    }
                    if (parsableByteArray != null) {
                        unsignedIntToInt4 = i31 == true ? 1 : 0;
                        while (unsignedIntToInt4 == 0) {
                            unsignedIntToInt4 = parsableByteArray.readUnsignedIntToInt();
                            i29 = parsableByteArray.readInt();
                            i27--;
                        }
                        i31 = unsignedIntToInt4 - 1;
                    }
                    jArrCopyOf[i28] = j17;
                    nextSampleSize = sampleSizeBox.readNextSampleSize();
                    iArrCopyOf[i28] = nextSampleSize;
                    if (nextSampleSize > i11) {
                        i11 = nextSampleSize;
                    }
                    jArrCopyOf2[i28] = j15 + ((long) i29);
                    if (parsableByteArray2 == null) {
                        i37 = 1;
                    } else {
                        i37 = z11 ? 1 : 0;
                    }
                    iArrCopyOf2[i28] = i37;
                    if (i28 == unsignedIntToInt3) {
                        iArrCopyOf2[i28] = 1;
                        unsignedIntToInt2--;
                        if (unsignedIntToInt2 > 0) {
                            unsignedIntToInt3 = parsableByteArray2.readUnsignedIntToInt() - 1;
                        }
                    }
                    j15 += (long) unsignedIntToInt7;
                    unsignedIntToInt6 = i33 - 1;
                    if (unsignedIntToInt6 == 0) {
                        unsignedIntToInt5 = i32;
                    } else {
                        unsignedIntToInt5 = i32;
                    }
                    long j113 = j17 + ((long) iArrCopyOf[i28]);
                    i30 = i35 - 1;
                    i28++;
                    j16 = j113;
                    unsignedIntToInt3 = unsignedIntToInt3;
                    sampleCount = i36 == true ? 1 : 0;
                }
                long j27 = j15 + ((long) i29);
                while (true) {
                    if (i27 > 0) {
                        z18 = true;
                        break;
                    }
                    if (parsableByteArray.readUnsignedIntToInt() != 0) {
                        z18 = z11 ? 1 : 0;
                        break;
                    }
                    parsableByteArray.readInt();
                    i27--;
                }
                if (unsignedIntToInt2 == 0) {
                    StringBuilder sb5 = new StringBuilder("Inconsistent stbl box for track ");
                    C2212d.m3579f(sb5, track.f53933id, ": remainingSynchronizationSamples ", unsignedIntToInt2, ", remainingSamplesAtTimestampDelta ");
                    C2212d.m3579f(sb5, i33, ", remainingSamplesInChunk ", i34, ", remainingTimestampDeltaChanges ");
                    sb5.append(i32);
                    sb5.append(", remainingSamplesAtTimestampOffset ");
                    sb5.append(i31 == true ? 1 : 0 ? 1 : 0);
                    if (z18) {
                        str = ", ctts invalid";
                    } else {
                        str = "";
                    }
                    sb5.append(str);
                    Log.m20256w(TAG, sb5.toString());
                } else {
                    StringBuilder sb6 = new StringBuilder("Inconsistent stbl box for track ");
                    C2212d.m3579f(sb6, track.f53933id, ": remainingSynchronizationSamples ", unsignedIntToInt2, ", remainingSamplesAtTimestampDelta ");
                    C2212d.m3579f(sb6, i33, ", remainingSamplesInChunk ", i34, ", remainingTimestampDeltaChanges ");
                    sb6.append(i32);
                    sb6.append(", remainingSamplesAtTimestampOffset ");
                    sb6.append(i31 == true ? 1 : 0 ? 1 : 0);
                    if (z18) {
                        str = ", ctts invalid";
                    } else {
                        str = "";
                    }
                    sb6.append(str);
                    Log.m20256w(TAG, sb6.toString());
                }
                iArr2 = iArrCopyOf2;
                jArr2 = jArrCopyOf2;
                j10 = j27;
            } else {
                i10 = 1;
                int i312 = chunkIterator.length;
                jArr = new long[i312];
                iArr = new int[i312];
                while (chunkIterator.moveNext()) {
                    int i313 = chunkIterator.index;
                    jArr[i313] = chunkIterator.offset;
                    iArr[i313] = chunkIterator.numSamples;
                }
                Format format3 = track.format;
                FixedSampleSizeRechunker.Results resultsRechunk3 = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format3.pcmEncoding, format3.channelCount), jArr, iArr, unsignedIntToInt7);
                jArrCopyOf = resultsRechunk3.offsets;
                iArrCopyOf = resultsRechunk3.sizes;
                i11 = resultsRechunk3.maximumSize;
                long[] jArr15 = resultsRechunk3.timestamps;
                int[] iArr17 = resultsRechunk3.flags;
                jArr2 = jArr15;
                j10 = resultsRechunk3.duration;
                iArr2 = iArr17;
                sampleCount = sampleCount;
            }
            iArr3 = iArrCopyOf;
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j10, 1000000L, track.timescale);
            jArr3 = track.editListDurations;
            if (jArr3 == null) {
                Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
                return new TrackSampleTable(track, jArrCopyOf, iArr3, i11 == true ? 1 : 0, jArr2, iArr2, jScaleLargeTimestamp);
            }
            i12 = sampleCount;
            jArr4 = jArrCopyOf;
            i13 = i11;
            i14 = i10;
            if (jArr3.length == i14) {
                j14 = track.editListMediaTimes[z11 ? 1 : 0];
                jScaleLargeTimestamp2 = j14 + Util.scaleLargeTimestamp(jArr3[z11 ? 1 : 0], track.timescale, track.movieTimescale);
                long j28 = j10;
                long[] jArr16 = jArr2;
                zCanApplyEditWithGaplessInfo = canApplyEditWithGaplessInfo(jArr16, j28, j14, jScaleLargeTimestamp2);
                jArr2 = jArr16;
                j10 = j28;
                if (zCanApplyEditWithGaplessInfo) {
                    jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j14 - jArr2[z11 ? 1 : 0], track.format.sampleRate, track.timescale);
                    jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j10 - jScaleLargeTimestamp2, track.format.sampleRate, track.timescale);
                    if (jScaleLargeTimestamp3 == 0) {
                        gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                        gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                        Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
                        return new TrackSampleTable(track, jArr4, iArr3, i13 == true ? 1 : 0, jArr2, iArr2, Util.scaleLargeTimestamp(track.editListDurations[z11 ? 1 : 0], 1000000L, track.movieTimescale));
                    }
                    gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                    gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                    Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
                    return new TrackSampleTable(track, jArr4, iArr3, i13 == true ? 1 : 0, jArr2, iArr2, Util.scaleLargeTimestamp(track.editListDurations[z11 ? 1 : 0], 1000000L, track.movieTimescale));
                }
                jArr4 = jArr4;
                iArr3 = iArr3;
            }
            jArr5 = track.editListDurations;
            if (jArr5.length != 1) {
            }
            if (track.type == 1) {
                z13 = true;
            } else {
                z13 = z11 ? 1 : 0;
            }
            iArr4 = new int[jArr5.length];
            iArr5 = new int[jArr5.length];
            i15 = z11 ? 1 : 0;
            i16 = i15;
            i17 = i16 == true ? 1 : 0;
            i18 = i17;
            while (true) {
                jArr6 = track.editListDurations;
                if (i15 < jArr6.length) {
                    break;
                    break;
                }
                iArr10 = iArr4;
                i23 = i15;
                j13 = track.editListMediaTimes[i23 == true ? 1 : 0];
                if (j13 != -1) {
                    long jScaleLargeTimestamp7 = Util.scaleLargeTimestamp(jArr6[i23 == true ? 1 : 0], track.timescale, track.movieTimescale);
                    iArr10[i23 == true ? 1 : 0] = Util.binarySearchCeil(jArr2, j13, true, true);
                    long j29 = j13 + jScaleLargeTimestamp7;
                    z17 = z11;
                    iArr5[i23 == true ? 1 : 0] = Util.binarySearchCeil(jArr2, j29, z13, z17);
                    while (true) {
                        i24 = iArr10[i23 == true ? 1 : 0];
                        i25 = iArr5[i23 == true ? 1 : 0];
                        if (i24 >= i25) {
                            break;
                            break;
                        }
                        break;
                        break;
                        iArr10[i23 == true ? 1 : 0] = i24 + 1;
                    }
                    i17 += i25 - i24;
                    if (i18 != i24) {
                        i26 = 1;
                    } else {
                        i26 = z17 ? 1 : 0;
                    }
                    i16 = (i16 == true ? 1 : 0) | i26;
                    i18 = i25;
                } else {
                    z17 = z11;
                }
                i15 = (i23 == true ? 1 : 0) + 1;
                i13 = i13;
                z11 = z17;
                iArr3 = iArr3;
                iArr4 = iArr10;
            }
            iArr6 = iArr3;
            i19 = i13;
            iArr7 = iArr4;
            z14 = z11;
            if (i17 != i12) {
                z15 = true;
            } else {
                z15 = z14 ? 1 : 0;
            }
            z16 = (i16 == true ? 1 : 0) | z15;
            if (z16 != 0) {
                jArr7 = new long[i17];
            } else {
                jArr7 = jArr4;
            }
            if (z16 != 0) {
                iArr8 = new int[i17];
            } else {
                iArr8 = iArr6;
            }
            if (z16 != 0) {
                i20 = z14 ? 1 : 0;
            } else {
                i20 = i19 == true ? 1 : 0;
            }
            if (z16 != 0) {
                iArr9 = new int[i17];
            } else {
                iArr9 = iArr2;
            }
            jArr8 = new long[i17];
            boolean z22 = z14;
            r11 = z22;
            j11 = 0;
            r10 = z22;
            while (r10 < track.editListDurations.length) {
                j12 = track.editListMediaTimes[r10];
                i21 = iArr7[r10];
                i22 = iArr5[r10];
                int[] iArr18 = iArr5;
                if (z16 != 0) {
                    int i49 = i22 - i21;
                    System.arraycopy(jArr4, i21, jArr7, r11, i49);
                    System.arraycopy(iArr6, i21, iArr8, r11, i49);
                    System.arraycopy(iArr2, i21, iArr9, r11, i49);
                }
                while (i21 < i22) {
                    long[] jArr17 = jArr4;
                    int[] iArr19 = iArr8;
                    jArr8[r11] = Util.scaleLargeTimestamp(j11, 1000000L, track.movieTimescale) + Util.scaleLargeTimestamp(jArr2[i21] - j12, 1000000L, track.timescale);
                    if (z16 == 0) {
                    }
                    r11++;
                    i21++;
                    jArr4 = jArr17;
                    iArr8 = iArr19;
                }
                j11 += track.editListDurations[r10];
                jArr4 = jArr4;
                iArr8 = iArr8;
                iArr5 = iArr18;
                r10++;
                r11 = r11;
            }
            return new TrackSampleTable(track, jArr7, iArr8, i20 == true ? 1 : 0, jArr8, iArr9, Util.scaleLargeTimestamp(j11, 1000000L, track.movieTimescale));
        }
        z11 = false;
        z12 = z11 ? 1 : 0;
        if (z12) {
            jArrCopyOf = new long[sampleCount];
            iArrCopyOf = new int[sampleCount];
            i10 = 1;
            jArrCopyOf2 = new long[sampleCount];
            parsableByteArray = parsableByteArray8;
            iArrCopyOf2 = new int[sampleCount];
            int i410 = unsignedIntToInt8;
            sampleSizeBox = stz2SampleSizeBox;
            unsignedIntToInt3 = i410;
            parsableByteArray2 = parsableByteArray6;
            i27 = unsignedIntToInt;
            i28 = z11 ? 1 : 0;
            i29 = i28;
            i11 = i29 == true ? 1 : 0;
            i30 = i11 == true ? 1 : 0;
            i31 = i30;
            j15 = 0;
            j16 = 0;
            while (true) {
                if (i28 < sampleCount) {
                    boolean z112 = sampleCount == true ? 1 : 0;
                    i32 = unsignedIntToInt5;
                    i33 = unsignedIntToInt6;
                    i34 = i30;
                    break;
                }
                j17 = j16;
                i35 = i30;
                zMoveNext = true;
                while (i35 == 0) {
                    zMoveNext = chunkIterator.moveNext();
                    if (zMoveNext) {
                        break;
                        break;
                    }
                    int i411 = unsignedIntToInt5;
                    long j114 = chunkIterator.offset;
                    i35 = chunkIterator.numSamples;
                    j17 = j114;
                    unsignedIntToInt5 = i411;
                    unsignedIntToInt6 = unsignedIntToInt6;
                    sampleCount = sampleCount == true ? 1 : 0;
                }
                i36 = sampleCount;
                i32 = unsignedIntToInt5;
                i33 = unsignedIntToInt6;
                if (!zMoveNext) {
                    Log.m20256w(TAG, "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i28);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i28);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i28);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i28);
                    sampleCount = i28;
                    i34 = i35;
                    break;
                }
                if (parsableByteArray != null) {
                    unsignedIntToInt4 = i31 == true ? 1 : 0;
                    while (unsignedIntToInt4 == 0) {
                        unsignedIntToInt4 = parsableByteArray.readUnsignedIntToInt();
                        i29 = parsableByteArray.readInt();
                        i27--;
                    }
                    i31 = unsignedIntToInt4 - 1;
                }
                jArrCopyOf[i28] = j17;
                nextSampleSize = sampleSizeBox.readNextSampleSize();
                iArrCopyOf[i28] = nextSampleSize;
                if (nextSampleSize > i11) {
                    i11 = nextSampleSize;
                }
                jArrCopyOf2[i28] = j15 + ((long) i29);
                if (parsableByteArray2 == null) {
                    i37 = 1;
                } else {
                    i37 = z11 ? 1 : 0;
                }
                iArrCopyOf2[i28] = i37;
                if (i28 == unsignedIntToInt3) {
                    iArrCopyOf2[i28] = 1;
                    unsignedIntToInt2--;
                    if (unsignedIntToInt2 > 0) {
                        unsignedIntToInt3 = parsableByteArray2.readUnsignedIntToInt() - 1;
                    }
                }
                j15 += (long) unsignedIntToInt7;
                unsignedIntToInt6 = i33 - 1;
                if (unsignedIntToInt6 == 0) {
                    unsignedIntToInt5 = i32;
                } else {
                    unsignedIntToInt5 = i32;
                }
                long j115 = j17 + ((long) iArrCopyOf[i28]);
                i30 = i35 - 1;
                i28++;
                j16 = j115;
                unsignedIntToInt3 = unsignedIntToInt3;
                sampleCount = i36 == true ? 1 : 0;
            }
            long j210 = j15 + ((long) i29);
            while (true) {
                if (i27 > 0) {
                    z18 = true;
                    break;
                }
                if (parsableByteArray.readUnsignedIntToInt() != 0) {
                    z18 = z11 ? 1 : 0;
                    break;
                }
                parsableByteArray.readInt();
                i27--;
            }
            if (unsignedIntToInt2 == 0) {
                StringBuilder sb7 = new StringBuilder("Inconsistent stbl box for track ");
                C2212d.m3579f(sb7, track.f53933id, ": remainingSynchronizationSamples ", unsignedIntToInt2, ", remainingSamplesAtTimestampDelta ");
                C2212d.m3579f(sb7, i33, ", remainingSamplesInChunk ", i34, ", remainingTimestampDeltaChanges ");
                sb7.append(i32);
                sb7.append(", remainingSamplesAtTimestampOffset ");
                sb7.append(i31 == true ? 1 : 0 ? 1 : 0);
                if (z18) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb7.append(str);
                Log.m20256w(TAG, sb7.toString());
            } else {
                StringBuilder sb8 = new StringBuilder("Inconsistent stbl box for track ");
                C2212d.m3579f(sb8, track.f53933id, ": remainingSynchronizationSamples ", unsignedIntToInt2, ", remainingSamplesAtTimestampDelta ");
                C2212d.m3579f(sb8, i33, ", remainingSamplesInChunk ", i34, ", remainingTimestampDeltaChanges ");
                sb8.append(i32);
                sb8.append(", remainingSamplesAtTimestampOffset ");
                sb8.append(i31 == true ? 1 : 0 ? 1 : 0);
                if (z18) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb8.append(str);
                Log.m20256w(TAG, sb8.toString());
            }
            iArr2 = iArrCopyOf2;
            jArr2 = jArrCopyOf2;
            j10 = j210;
        } else {
            i10 = 1;
            int i314 = chunkIterator.length;
            jArr = new long[i314];
            iArr = new int[i314];
            while (chunkIterator.moveNext()) {
                int i315 = chunkIterator.index;
                jArr[i315] = chunkIterator.offset;
                iArr[i315] = chunkIterator.numSamples;
            }
            Format format4 = track.format;
            FixedSampleSizeRechunker.Results resultsRechunk4 = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format4.pcmEncoding, format4.channelCount), jArr, iArr, unsignedIntToInt7);
            jArrCopyOf = resultsRechunk4.offsets;
            iArrCopyOf = resultsRechunk4.sizes;
            i11 = resultsRechunk4.maximumSize;
            long[] jArr18 = resultsRechunk4.timestamps;
            int[] iArr110 = resultsRechunk4.flags;
            jArr2 = jArr18;
            j10 = resultsRechunk4.duration;
            iArr2 = iArr110;
            sampleCount = sampleCount;
        }
        iArr3 = iArrCopyOf;
        jScaleLargeTimestamp = Util.scaleLargeTimestamp(j10, 1000000L, track.timescale);
        jArr3 = track.editListDurations;
        if (jArr3 == null) {
            Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
            return new TrackSampleTable(track, jArrCopyOf, iArr3, i11 == true ? 1 : 0, jArr2, iArr2, jScaleLargeTimestamp);
        }
        i12 = sampleCount;
        jArr4 = jArrCopyOf;
        i13 = i11;
        i14 = i10;
        if (jArr3.length == i14) {
            j14 = track.editListMediaTimes[z11 ? 1 : 0];
            jScaleLargeTimestamp2 = j14 + Util.scaleLargeTimestamp(jArr3[z11 ? 1 : 0], track.timescale, track.movieTimescale);
            long j211 = j10;
            long[] jArr19 = jArr2;
            zCanApplyEditWithGaplessInfo = canApplyEditWithGaplessInfo(jArr19, j211, j14, jScaleLargeTimestamp2);
            jArr2 = jArr19;
            j10 = j211;
            if (zCanApplyEditWithGaplessInfo) {
                jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j14 - jArr2[z11 ? 1 : 0], track.format.sampleRate, track.timescale);
                jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j10 - jScaleLargeTimestamp2, track.format.sampleRate, track.timescale);
                if (jScaleLargeTimestamp3 == 0) {
                    gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                    gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                    Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
                    return new TrackSampleTable(track, jArr4, iArr3, i13 == true ? 1 : 0, jArr2, iArr2, Util.scaleLargeTimestamp(track.editListDurations[z11 ? 1 : 0], 1000000L, track.movieTimescale));
                }
                gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track.timescale);
                return new TrackSampleTable(track, jArr4, iArr3, i13 == true ? 1 : 0, jArr2, iArr2, Util.scaleLargeTimestamp(track.editListDurations[z11 ? 1 : 0], 1000000L, track.movieTimescale));
            }
            jArr4 = jArr4;
            iArr3 = iArr3;
        }
        jArr5 = track.editListDurations;
        if (jArr5.length != 1) {
        }
        if (track.type == 1) {
            z13 = true;
        } else {
            z13 = z11 ? 1 : 0;
        }
        iArr4 = new int[jArr5.length];
        iArr5 = new int[jArr5.length];
        i15 = z11 ? 1 : 0;
        i16 = i15;
        i17 = i16 == true ? 1 : 0;
        i18 = i17;
        while (true) {
            jArr6 = track.editListDurations;
            if (i15 < jArr6.length) {
                break;
                break;
            }
            iArr10 = iArr4;
            i23 = i15;
            j13 = track.editListMediaTimes[i23 == true ? 1 : 0];
            if (j13 != -1) {
                long jScaleLargeTimestamp8 = Util.scaleLargeTimestamp(jArr6[i23 == true ? 1 : 0], track.timescale, track.movieTimescale);
                iArr10[i23 == true ? 1 : 0] = Util.binarySearchCeil(jArr2, j13, true, true);
                long j212 = j13 + jScaleLargeTimestamp8;
                z17 = z11;
                iArr5[i23 == true ? 1 : 0] = Util.binarySearchCeil(jArr2, j212, z13, z17);
                while (true) {
                    i24 = iArr10[i23 == true ? 1 : 0];
                    i25 = iArr5[i23 == true ? 1 : 0];
                    if (i24 >= i25) {
                        break;
                        break;
                    }
                    break;
                    break;
                    iArr10[i23 == true ? 1 : 0] = i24 + 1;
                }
                i17 += i25 - i24;
                if (i18 != i24) {
                    i26 = 1;
                } else {
                    i26 = z17 ? 1 : 0;
                }
                i16 = (i16 == true ? 1 : 0) | i26;
                i18 = i25;
            } else {
                z17 = z11;
            }
            i15 = (i23 == true ? 1 : 0) + 1;
            i13 = i13;
            z11 = z17;
            iArr3 = iArr3;
            iArr4 = iArr10;
        }
        iArr6 = iArr3;
        i19 = i13;
        iArr7 = iArr4;
        z14 = z11;
        if (i17 != i12) {
            z15 = true;
        } else {
            z15 = z14 ? 1 : 0;
        }
        z16 = (i16 == true ? 1 : 0) | z15;
        if (z16 != 0) {
            jArr7 = new long[i17];
        } else {
            jArr7 = jArr4;
        }
        if (z16 != 0) {
            iArr8 = new int[i17];
        } else {
            iArr8 = iArr6;
        }
        if (z16 != 0) {
            i20 = z14 ? 1 : 0;
        } else {
            i20 = i19 == true ? 1 : 0;
        }
        if (z16 != 0) {
            iArr9 = new int[i17];
        } else {
            iArr9 = iArr2;
        }
        jArr8 = new long[i17];
        boolean z23 = z14;
        r11 = z23;
        j11 = 0;
        r10 = z23;
        while (r10 < track.editListDurations.length) {
            j12 = track.editListMediaTimes[r10];
            i21 = iArr7[r10];
            i22 = iArr5[r10];
            int[] iArr111 = iArr5;
            if (z16 != 0) {
                int i412 = i22 - i21;
                System.arraycopy(jArr4, i21, jArr7, r11, i412);
                System.arraycopy(iArr6, i21, iArr8, r11, i412);
                System.arraycopy(iArr2, i21, iArr9, r11, i412);
            }
            while (i21 < i22) {
                long[] jArr110 = jArr4;
                int[] iArr112 = iArr8;
                jArr8[r11] = Util.scaleLargeTimestamp(j11, 1000000L, track.movieTimescale) + Util.scaleLargeTimestamp(jArr2[i21] - j12, 1000000L, track.timescale);
                if (z16 == 0) {
                }
                r11++;
                i21++;
                jArr4 = jArr110;
                iArr8 = iArr112;
            }
            j11 += track.editListDurations[r10];
            jArr4 = jArr4;
            iArr8 = iArr8;
            iArr5 = iArr111;
            r10++;
            r11 = r11;
        }
        return new TrackSampleTable(track, jArr7, iArr8, i20 == true ? 1 : 0, jArr8, iArr9, Util.scaleLargeTimestamp(j11, 1000000L, track.movieTimescale));
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i10, int i11, String str, DrmInitData drmInitData, boolean z10) throws ParserException {
        parsableByteArray.setPosition(12);
        int i12 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i12);
        int i13 = 0;
        while (i13 < i12) {
            int position = parsableByteArray.getPosition();
            int i14 = parsableByteArray.readInt();
            Assertions.checkArgument(i14 > 0, "childAtomSize should be positive");
            int i15 = parsableByteArray.readInt();
            if (i15 == 1635148593 || i15 == 1635148595 || i15 == 1701733238 || i15 == 1836070006 || i15 == 1752589105 || i15 == 1751479857 || i15 == 1932670515 || i15 == 1987063864 || i15 == 1987063865 || i15 == 1635135537 || i15 == 1685479798 || i15 == 1685479729 || i15 == 1685481573 || i15 == 1685481521 || i15 == 1685220713) {
                StsdData stsdData2 = stsdData;
                int i16 = i13;
                parseVideoSampleEntry(parsableByteArray, i15, position, i14, i10, i11, drmInitData, stsdData2, i16);
                stsdData = stsdData2;
                i13 = i16;
            } else if (i15 == 1836069985 || i15 == 1701733217 || i15 == 1633889587 || i15 == 1700998451 || i15 == 1633889588 || i15 == 1685353315 || i15 == 1685353317 || i15 == 1685353320 || i15 == 1685353324 || i15 == 1935764850 || i15 == 1935767394 || i15 == 1819304813 || i15 == 1936684916 || i15 == 1953984371 || i15 == 778924083 || i15 == 1634492771 || i15 == 1634492791 || i15 == 1970037111 || i15 == 1332770163 || i15 == 1716281667 || i15 == 1685220723) {
                StsdData stsdData3 = stsdData;
                parseAudioSampleEntry(parsableByteArray, i15, position, i14, i10, str, z10, drmInitData, stsdData3, i13);
                stsdData = stsdData3;
            } else if (i15 == 1414810956 || i15 == 1954034535 || i15 == 2004251764 || i15 == 1937010800 || i15 == 1664495672 || i15 == 1882599480 || i15 == 1685220724 || i15 == 1937142900) {
                parseTextSampleEntry(parsableByteArray, i15, position, i14, i10, str, stsdData);
            } else if (i15 == 1667329389) {
                stsdData.format = Format.createSampleFormat(Integer.toString(i10), MimeTypes.APPLICATION_CAMERA_MOTION, null, -1, null);
            }
            parsableByteArray.setPosition(position + i14);
            i13++;
        }
        return stsdData;
    }

    private static String parseTagc(ParsableByteArray parsableByteArray, int i10) {
        int i11 = i10 - 8;
        if (i11 > 0) {
            return parsableByteArray.readNullTerminatedString(i11);
        }
        return null;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i10, int i11, int i12, int i13, String str, StsdData stsdData) throws ParserException {
        parsableByteArray.setPosition(i11 + 16);
        String str2 = MimeTypes.APPLICATION_TTML;
        List listSingletonList = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535 || i10 == 1685220724) {
                int i14 = i12 - 16;
                byte[] bArr = new byte[i14];
                parsableByteArray.readBytes(bArr, 0, i14);
                listSingletonList = Collections.singletonList(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i10 == 2004251764 || i10 == 1937142900) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else {
                if (i10 != 1664495672 && i10 != 1882599480) {
                    throw new IllegalStateException();
                }
                stsdData.requiredSampleTransformation = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        stsdData.format = Format.createTextSampleFormat(Integer.toString(i13), str2, null, -1, 0, str, -1, null, j10, listSingletonList);
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        long j10;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i10 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i11 = fullAtomVersion == 0 ? 4 : 8;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            j10 = C16311C.TIME_UNSET;
            if (i13 >= i11) {
                parsableByteArray.skipBytes(i11);
                break;
            }
            if (parsableByteArray.data[position + i13] != -1) {
                long unsignedInt = fullAtomVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt == 0) {
                    break;
                }
                j10 = unsignedInt;
                break;
            }
            i13++;
        }
        parsableByteArray.skipBytes(16);
        int i14 = parsableByteArray.readInt();
        int i15 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i16 = parsableByteArray.readInt();
        int i17 = parsableByteArray.readInt();
        if (i14 == 0 && i15 == 65536 && i16 == -65536 && i17 == 0) {
            i12 = 90;
        } else if (i14 == 0 && i15 == -65536 && i16 == 65536 && i17 == 0) {
            i12 = C13449BR.likeEnabled;
        } else if (i14 == -65536 && i15 == 0 && i16 == 0 && i17 == -65536) {
            i12 = C13449BR.horizontalMargin;
        }
        return new TkhdData(i10, j10, i12);
    }

    public static Track parseTrak(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j10, DrmInitData drmInitData, boolean z10, boolean z11) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Track track;
        Format format;
        Format format2;
        Atom.ContainerAtom containerAtomOfType = containerAtom.getContainerAtomOfType(Atom.TYPE_mdia);
        int trackTypeForHdlr = getTrackTypeForHdlr(parseHdlr(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_hdlr).data));
        Track track2 = null;
        if (trackTypeForHdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(containerAtom.getLeafAtomOfType(Atom.TYPE_tkhd).data);
        long jScaleLargeTimestamp = C16311C.TIME_UNSET;
        long j11 = j10 == C16311C.TIME_UNSET ? tkhd.duration : j10;
        long mvhd = parseMvhd(leafAtom.data);
        if (j11 != C16311C.TIME_UNSET) {
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j11, 1000000L, mvhd);
        }
        long j12 = jScaleLargeTimestamp;
        Atom.ContainerAtom containerAtomOfType2 = containerAtomOfType.getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl);
        Pair<Long, String> mdhd = parseMdhd(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_mdhd).data);
        String elng = parseElng(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_elng));
        if (elng == null) {
            elng = (String) mdhd.second;
        }
        StsdData stsd = parseStsd(containerAtomOfType2.getLeafAtomOfType(Atom.TYPE_stsd).data, tkhd.f53932id, tkhd.rotationDegrees, elng, drmInitData, z11);
        if (z10) {
            jArr = null;
            jArr2 = null;
        } else {
            Pair<long[], long[]> edts = parseEdts(containerAtom.getContainerAtomOfType(Atom.TYPE_edts));
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_udta);
        if (leafAtomOfType != null) {
            ParsableByteArray parsableByteArray = leafAtomOfType.data;
            parsableByteArray.setPosition(8);
            StringBuilder sb2 = new StringBuilder();
            float trackLoudness = Float.NaN;
            for (int i10 = 8; parsableByteArray.bytesLeft() >= i10; i10 = 8) {
                int position = parsableByteArray.getPosition();
                int i11 = parsableByteArray.readInt();
                Track track3 = track2;
                int i12 = parsableByteArray.readInt();
                if (i12 == 1819632756) {
                    parsableByteArray.setPosition(position);
                    LudtData ludt = parseLudt(parsableByteArray);
                    if (ludt != null) {
                        trackLoudness = ludt.getTrackLoudness();
                    }
                } else if (i12 == 1952540515) {
                    sb2.append(parseTagc(parsableByteArray, i11));
                    sb2.append(",");
                }
                parsableByteArray.setPosition(position + i11);
                track2 = track3;
            }
            track = track2;
            if (!Float.isNaN(trackLoudness) && (format2 = stsd.format) != null) {
                stsd.format = format2.copyWithLoudness(trackLoudness);
            }
            int roleFlagsFromTagc = parseRoleFlagsFromTagc(sb2.toString());
            StringBuilder sbM31d = C0004e.m31d("parseTrak() preRoleFlags: ", stsd.format.roleFlags, " roleFlags: ", roleFlagsFromTagc, " tagc: ");
            sbM31d.append((Object) sb2);
            Log.m20250d(TAG, sbM31d.toString());
            if (roleFlagsFromTagc != 0 && (format = stsd.format) != null) {
                stsd.format = format.copyWithRoleFlags(roleFlagsFromTagc);
            }
        } else {
            track = null;
        }
        return stsd.format == null ? track : new Track(tkhd.f53932id, trackTypeForHdlr, ((Long) mdhd.first).longValue(), mvhd, j12, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2, parseTref(containerAtom.getContainerAtomOfType(Atom.TYPE_tref)));
    }

    private static int[] parseTref(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType;
        if (containerAtom == null || (leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_chap)) == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int iBytesLeft = parsableByteArray.bytesLeft() / 4;
        if (iBytesLeft == 0) {
            return null;
        }
        int[] iArr = new int[iBytesLeft];
        for (int i10 = 0; i10 < iBytesLeft; i10++) {
            iArr[i10] = parsableByteArray.readInt();
        }
        return iArr;
    }

    public static Metadata parseUdta(Atom.LeafAtom leafAtom, boolean z10) {
        if (z10) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i10 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1835365473) {
                parsableByteArray.setPosition(position);
                return parseUdtaMeta(parsableByteArray, position + i10);
            }
            parsableByteArray.setPosition(position + i10);
        }
        return null;
    }

    private static Metadata parseUdtaMeta(ParsableByteArray parsableByteArray, int i10) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i10) {
            int position = parsableByteArray.getPosition();
            int i11 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1768715124) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i11);
            }
            parsableByteArray.setPosition(position + i11);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160 A[PHI: r11
      0x0160: PHI (r11v5 int) = (r11v4 int), (r11v6 int) binds: [B:84:0x0155, B:86:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i10, int i11, int i12, int i13, int i14, DrmInitData drmInitData, StsdData stsdData, int i15) throws ParserException {
        List<byte[]> list;
        String str;
        int iIntValue = i10;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i11 + 16);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        String str2 = null;
        if (iIntValue == 1701733238 || iIntValue == 1685220713) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i11, i12);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i15] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData2 = drmInitDataCopyWithSchemeType;
        float paspFromParent = 1.0f;
        String str3 = null;
        List<byte[]> listSingletonList = null;
        byte[] projFromParent = null;
        int i16 = -1;
        boolean z10 = false;
        while (position - i11 < i12) {
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            int i17 = parsableByteArray.readInt();
            if (i17 == 0 && parsableByteArray.getPosition() - i11 == i12) {
                break;
            }
            Assertions.checkArgument(i17 > 0, "childAtomSize should be positive");
            int i18 = parsableByteArray.readInt();
            if (i18 == 1635148611 || i18 == 1685220713) {
                Assertions.checkState(str3 == null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                list = avcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z10) {
                    paspFromParent = avcConfig.pixelWidthAspectRatio;
                }
                str = MimeTypes.VIDEO_H264;
            } else {
                if (i18 == 1752589123) {
                    Assertions.checkState(str3 == null);
                    parsableByteArray.setPosition(position2 + 8);
                    HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                    list = hevcConfig.initializationData;
                    stsdData.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                    str = MimeTypes.VIDEO_H265;
                } else if (i18 == 1685480259 || i18 == 1685485123) {
                    DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(parsableByteArray);
                    if (dolbyVisionConfig != null) {
                        str2 = dolbyVisionConfig.codecs;
                        str3 = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                } else {
                    if (i18 == 1987076931) {
                        Assertions.checkState(str3 == null);
                        str = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                    } else if (i18 == 1635135811) {
                        Assertions.checkState(str3 == null);
                        str = MimeTypes.VIDEO_AV1;
                    } else if (i18 == 1681012275) {
                        Assertions.checkState(str3 == null);
                        str = MimeTypes.VIDEO_H263;
                    } else if (i18 == 1702061171) {
                        Assertions.checkState(str3 == null);
                        Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                        str3 = (String) esdsFromParent.first;
                        listSingletonList = Collections.singletonList((byte[]) esdsFromParent.second);
                    } else if (i18 == 1885434736) {
                        paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                        z10 = true;
                    } else if (i18 == 1937126244) {
                        projFromParent = parseProjFromParent(parsableByteArray, position2, i17);
                    } else if (i18 == 1936995172) {
                        int unsignedByte = parsableByteArray.readUnsignedByte();
                        parsableByteArray.skipBytes(3);
                        if (unsignedByte == 0) {
                            int unsignedByte2 = parsableByteArray.readUnsignedByte();
                            if (unsignedByte2 != 0) {
                                int i19 = 1;
                                if (unsignedByte2 != 1) {
                                    i19 = 2;
                                    if (unsignedByte2 == 2) {
                                        i16 = i19;
                                    } else if (unsignedByte2 == 3) {
                                        i16 = 3;
                                    }
                                } else {
                                    i16 = i19;
                                }
                            } else {
                                i16 = 0;
                            }
                        }
                    }
                    str3 = str;
                }
                position += i17;
            }
            listSingletonList = list;
            str3 = str;
            position += i17;
        }
        if (str3 == null) {
            return;
        }
        stsdData.format = Format.createVideoSampleFormat(Integer.toString(i13), str3, str2, -1, -1, unsignedShort, unsignedShort2, -1.0f, listSingletonList, i14, paspFromParent, projFromParent, i16, null, drmInitData2);
    }
}
