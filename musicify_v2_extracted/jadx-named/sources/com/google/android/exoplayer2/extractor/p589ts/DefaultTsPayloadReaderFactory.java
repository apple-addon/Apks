package com.google.android.exoplayer2.extractor.p589ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.text.cea.Cea708InitializationData;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.Factory {
    private static final int DESCRIPTOR_TAG_CAPTION_SERVICE = 134;
    public static final int FLAG_ALLOW_NON_IDR_KEYFRAMES = 1;
    public static final int FLAG_DETECT_ACCESS_UNITS = 8;
    public static final int FLAG_ENABLE_HDMV_DTS_AUDIO_STREAMS = 64;
    public static final int FLAG_IGNORE_AAC_STREAM = 2;
    public static final int FLAG_IGNORE_H264_STREAM = 4;
    public static final int FLAG_IGNORE_SPLICE_INFO_STREAM = 16;
    public static final int FLAG_OVERRIDE_CAPTION_DESCRIPTORS = 32;
    private final List<Format> closedCaptionFormats;
    private final int flags;

    /* JADX INFO: compiled from: MusicApp */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public DefaultTsPayloadReaderFactory() {
        this(0);
    }

    private SeiReader buildSeiReader(TsPayloadReader.EsInfo esInfo) {
        return new SeiReader(getClosedCaptionFormats(esInfo));
    }

    private UserDataReader buildUserDataReader(TsPayloadReader.EsInfo esInfo) {
        return new UserDataReader(getClosedCaptionFormats(esInfo));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    private List<Format> getClosedCaptionFormats(TsPayloadReader.EsInfo esInfo) {
        String str;
        int i10;
        if (isSet(32)) {
            return this.closedCaptionFormats;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(esInfo.descriptorBytes);
        ArrayList arrayList = this.closedCaptionFormats;
        while (parsableByteArray.bytesLeft() > 0) {
            int unsignedByte = parsableByteArray.readUnsignedByte();
            int position = parsableByteArray.getPosition() + parsableByteArray.readUnsignedByte();
            if (unsignedByte == 134) {
                arrayList = new ArrayList();
                int unsignedByte2 = parsableByteArray.readUnsignedByte() & 31;
                for (int i11 = 0; i11 < unsignedByte2; i11++) {
                    String string = parsableByteArray.readString(3);
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    boolean z10 = (unsignedByte3 & 128) != 0;
                    if (z10) {
                        str = MimeTypes.APPLICATION_CEA708;
                        i10 = unsignedByte3 & 63;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i10 = 1;
                    }
                    byte unsignedByte4 = (byte) parsableByteArray.readUnsignedByte();
                    parsableByteArray.skipBytes(1);
                    arrayList.add(Format.createTextSampleFormat(null, str, null, -1, 0, string, i10, null, Long.MAX_VALUE, z10 ? Cea708InitializationData.buildData((unsignedByte4 & 64) != 0) : null));
                }
            }
            parsableByteArray.setPosition(position);
            arrayList = arrayList;
        }
        return arrayList;
    }

    private boolean isSet(int i10) {
        return (this.flags & i10) != 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory
    public SparseArray<TsPayloadReader> createInitialPayloadReaders() {
        return new SparseArray<>();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.TsPayloadReader.Factory
    public TsPayloadReader createPayloadReader(int i10, TsPayloadReader.EsInfo esInfo) {
        if (i10 == 2) {
            return new PesReader(new H262Reader(buildUserDataReader(esInfo)));
        }
        if (i10 == 3 || i10 == 4) {
            return new PesReader(new MpegAudioReader(esInfo.language));
        }
        if (i10 != 15) {
            if (i10 == 17) {
                if (isSet(2)) {
                    return null;
                }
                return new PesReader(new LatmReader(esInfo.language));
            }
            if (i10 == 21) {
                return new PesReader(new Id3Reader());
            }
            if (i10 != 27) {
                if (i10 == 36) {
                    return new PesReader(new H265Reader(buildSeiReader(esInfo)));
                }
                if (i10 == 89) {
                    return new PesReader(new DvbSubtitleReader(esInfo.dvbSubtitleInfos));
                }
                if (i10 != 138) {
                    if (i10 == 172) {
                        return new PesReader(new Ac4Reader(esInfo.language));
                    }
                    if (i10 != 207) {
                        if (i10 != 219) {
                            if (i10 != 129) {
                                if (i10 != 130) {
                                    if (i10 == 134) {
                                        if (isSet(16)) {
                                            return null;
                                        }
                                        return new SectionReader(new SpliceInfoSectionReader());
                                    }
                                    if (i10 != 135) {
                                        return null;
                                    }
                                } else if (!isSet(64)) {
                                    return null;
                                }
                            }
                            return new PesReader(new Ac3Reader(esInfo.language));
                        }
                    }
                }
                return new PesReader(new DtsReader(esInfo.language));
            }
            if (isSet(4)) {
                return null;
            }
            return new PesReader(new H264Reader(buildSeiReader(esInfo), isSet(1), isSet(8)));
        }
        if (isSet(2)) {
            return null;
        }
        return new PesReader(new AdtsReader(false, esInfo.language));
    }

    public DefaultTsPayloadReaderFactory(int i10) {
        this(i10, Collections.singletonList(Format.createTextSampleFormat(null, MimeTypes.APPLICATION_CEA608, 0, null)));
    }

    public DefaultTsPayloadReaderFactory(int i10, List<Format> list) {
        this.flags = i10;
        this.closedCaptionFormats = list;
    }
}
