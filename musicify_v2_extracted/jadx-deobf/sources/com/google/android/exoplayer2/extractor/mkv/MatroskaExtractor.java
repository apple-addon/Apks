package com.google.android.exoplayer2.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.HevcConfig;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import p118F9.C1357c;
import p118F9.C1364j;
import p134G4.C1513I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MatroskaExtractor implements Extractor {
    private static final int BLOCK_ADDITIONAL_ID_VP9_ITU_T_35 = 4;
    private static final int BLOCK_STATE_DATA = 2;
    private static final int BLOCK_STATE_HEADER = 1;
    private static final int BLOCK_STATE_START = 0;
    private static final String CODEC_ID_AAC = "A_AAC";
    private static final String CODEC_ID_AC3 = "A_AC3";
    private static final String CODEC_ID_ACM = "A_MS/ACM";
    private static final String CODEC_ID_ASS = "S_TEXT/ASS";
    private static final String CODEC_ID_AV1 = "V_AV1";
    private static final String CODEC_ID_DTS = "A_DTS";
    private static final String CODEC_ID_DTS_EXPRESS = "A_DTS/EXPRESS";
    private static final String CODEC_ID_DTS_LOSSLESS = "A_DTS/LOSSLESS";
    private static final String CODEC_ID_DVBSUB = "S_DVBSUB";
    private static final String CODEC_ID_E_AC3 = "A_EAC3";
    private static final String CODEC_ID_FLAC = "A_FLAC";
    private static final String CODEC_ID_FOURCC = "V_MS/VFW/FOURCC";
    private static final String CODEC_ID_H264 = "V_MPEG4/ISO/AVC";
    private static final String CODEC_ID_H265 = "V_MPEGH/ISO/HEVC";
    private static final String CODEC_ID_MP2 = "A_MPEG/L2";
    private static final String CODEC_ID_MP3 = "A_MPEG/L3";
    private static final String CODEC_ID_MPEG2 = "V_MPEG2";
    private static final String CODEC_ID_MPEG4_AP = "V_MPEG4/ISO/AP";
    private static final String CODEC_ID_MPEG4_ASP = "V_MPEG4/ISO/ASP";
    private static final String CODEC_ID_MPEG4_SP = "V_MPEG4/ISO/SP";
    private static final String CODEC_ID_OPUS = "A_OPUS";
    private static final String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
    private static final String CODEC_ID_PGS = "S_HDMV/PGS";
    private static final String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
    private static final String CODEC_ID_THEORA = "V_THEORA";
    private static final String CODEC_ID_TRUEHD = "A_TRUEHD";
    private static final String CODEC_ID_VOBSUB = "S_VOBSUB";
    private static final String CODEC_ID_VORBIS = "A_VORBIS";
    private static final String CODEC_ID_VP8 = "V_VP8";
    private static final String CODEC_ID_VP9 = "V_VP9";
    private static final String DOC_TYPE_MATROSKA = "matroska";
    private static final String DOC_TYPE_WEBM = "webm";
    private static final int ENCRYPTION_IV_SIZE = 8;
    public static final int FLAG_DISABLE_SEEK_FOR_CUES = 1;
    private static final int FOURCC_COMPRESSION_DIVX = 1482049860;
    private static final int FOURCC_COMPRESSION_H263 = 859189832;
    private static final int FOURCC_COMPRESSION_VC1 = 826496599;
    private static final int ID_AUDIO = 225;
    private static final int ID_AUDIO_BIT_DEPTH = 25188;
    private static final int ID_BLOCK = 161;
    private static final int ID_BLOCK_ADDITIONAL = 165;
    private static final int ID_BLOCK_ADDITIONS = 30113;
    private static final int ID_BLOCK_ADD_ID = 238;
    private static final int ID_BLOCK_DURATION = 155;
    private static final int ID_BLOCK_GROUP = 160;
    private static final int ID_BLOCK_MORE = 166;
    private static final int ID_CHANNELS = 159;
    private static final int ID_CLUSTER = 524531317;
    private static final int ID_CODEC_DELAY = 22186;
    private static final int ID_CODEC_ID = 134;
    private static final int ID_CODEC_PRIVATE = 25506;
    private static final int ID_COLOUR = 21936;
    private static final int ID_COLOUR_PRIMARIES = 21947;
    private static final int ID_COLOUR_RANGE = 21945;
    private static final int ID_COLOUR_TRANSFER = 21946;
    private static final int ID_CONTENT_COMPRESSION = 20532;
    private static final int ID_CONTENT_COMPRESSION_ALGORITHM = 16980;
    private static final int ID_CONTENT_COMPRESSION_SETTINGS = 16981;
    private static final int ID_CONTENT_ENCODING = 25152;
    private static final int ID_CONTENT_ENCODINGS = 28032;
    private static final int ID_CONTENT_ENCODING_ORDER = 20529;
    private static final int ID_CONTENT_ENCODING_SCOPE = 20530;
    private static final int ID_CONTENT_ENCRYPTION = 20533;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS = 18407;
    private static final int ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE = 18408;
    private static final int ID_CONTENT_ENCRYPTION_ALGORITHM = 18401;
    private static final int ID_CONTENT_ENCRYPTION_KEY_ID = 18402;
    private static final int ID_CUES = 475249515;
    private static final int ID_CUE_CLUSTER_POSITION = 241;
    private static final int ID_CUE_POINT = 187;
    private static final int ID_CUE_TIME = 179;
    private static final int ID_CUE_TRACK_POSITIONS = 183;
    private static final int ID_DEFAULT_DURATION = 2352003;
    private static final int ID_DISPLAY_HEIGHT = 21690;
    private static final int ID_DISPLAY_UNIT = 21682;
    private static final int ID_DISPLAY_WIDTH = 21680;
    private static final int ID_DOC_TYPE = 17026;
    private static final int ID_DOC_TYPE_READ_VERSION = 17029;
    private static final int ID_DURATION = 17545;
    private static final int ID_EBML = 440786851;
    private static final int ID_EBML_READ_VERSION = 17143;
    private static final int ID_FLAG_DEFAULT = 136;
    private static final int ID_FLAG_FORCED = 21930;
    private static final int ID_INFO = 357149030;
    private static final int ID_LANGUAGE = 2274716;
    private static final int ID_LUMNINANCE_MAX = 21977;
    private static final int ID_LUMNINANCE_MIN = 21978;
    private static final int ID_MASTERING_METADATA = 21968;
    private static final int ID_MAX_BLOCK_ADDITION_ID = 21998;
    private static final int ID_MAX_CLL = 21948;
    private static final int ID_MAX_FALL = 21949;
    private static final int ID_NAME = 21358;
    private static final int ID_PIXEL_HEIGHT = 186;
    private static final int ID_PIXEL_WIDTH = 176;
    private static final int ID_PRIMARY_B_CHROMATICITY_X = 21973;
    private static final int ID_PRIMARY_B_CHROMATICITY_Y = 21974;
    private static final int ID_PRIMARY_G_CHROMATICITY_X = 21971;
    private static final int ID_PRIMARY_G_CHROMATICITY_Y = 21972;
    private static final int ID_PRIMARY_R_CHROMATICITY_X = 21969;
    private static final int ID_PRIMARY_R_CHROMATICITY_Y = 21970;
    private static final int ID_PROJECTION = 30320;
    private static final int ID_PROJECTION_POSE_PITCH = 30324;
    private static final int ID_PROJECTION_POSE_ROLL = 30325;
    private static final int ID_PROJECTION_POSE_YAW = 30323;
    private static final int ID_PROJECTION_PRIVATE = 30322;
    private static final int ID_PROJECTION_TYPE = 30321;
    private static final int ID_REFERENCE_BLOCK = 251;
    private static final int ID_SAMPLING_FREQUENCY = 181;
    private static final int ID_SEEK = 19899;
    private static final int ID_SEEK_HEAD = 290298740;
    private static final int ID_SEEK_ID = 21419;
    private static final int ID_SEEK_POSITION = 21420;
    private static final int ID_SEEK_PRE_ROLL = 22203;
    private static final int ID_SEGMENT = 408125543;
    private static final int ID_SEGMENT_INFO = 357149030;
    private static final int ID_SIMPLE_BLOCK = 163;
    private static final int ID_STEREO_MODE = 21432;
    private static final int ID_TIMECODE_SCALE = 2807729;
    private static final int ID_TIME_CODE = 231;
    private static final int ID_TRACKS = 374648427;
    private static final int ID_TRACK_ENTRY = 174;
    private static final int ID_TRACK_NUMBER = 215;
    private static final int ID_TRACK_TYPE = 131;
    private static final int ID_VIDEO = 224;
    private static final int ID_WHITE_POINT_CHROMATICITY_X = 21975;
    private static final int ID_WHITE_POINT_CHROMATICITY_Y = 21976;
    private static final int LACING_EBML = 3;
    private static final int LACING_FIXED_SIZE = 2;
    private static final int LACING_NONE = 0;
    private static final int LACING_XIPH = 1;
    private static final int OPUS_MAX_INPUT_SIZE = 5760;
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000;
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final String TAG = "MatroskaExtractor";
    private static final int TRACK_TYPE_AUDIO = 2;
    private static final int UNSET_ENTRY_ID = -1;
    private static final int VORBIS_MAX_INPUT_SIZE = 8192;
    private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
    private static final int WAVE_FORMAT_PCM = 1;
    private static final int WAVE_FORMAT_SIZE = 18;
    private final ParsableByteArray blockAdditionalData;
    private int blockAdditionalId;
    private long blockDurationUs;
    private int blockFlags;
    private boolean blockHasReferenceBlock;
    private int blockSampleCount;
    private int blockSampleIndex;
    private int[] blockSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs;
    private LongArray cueClusterPositions;
    private LongArray cueTimesUs;
    private long cuesContentPosition;
    private Track currentTrack;
    private long durationTimecode;
    private long durationUs;
    private final ParsableByteArray encryptionInitializationVector;
    private final ParsableByteArray encryptionSubsampleData;
    private ByteBuffer encryptionSubsampleDataBuffer;
    private ExtractorOutput extractorOutput;
    private boolean haveOutputSample;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private final EbmlReader reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final ParsableByteArray sampleStrippedBytes;
    private final ParsableByteArray scratch;
    private int seekEntryId;
    private final ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition;
    private long segmentContentSize;
    private boolean sentSeekMap;
    private final ParsableByteArray subtitleSample;
    private long timecodeScale;
    private final SparseArray<Track> tracks;
    private final VarintReader varintReader;
    private final ParsableByteArray vorbisNumPageSamples;
    public static final ExtractorsFactory FACTORY = new C1513I(5);
    private static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] SSA_DIALOGUE_FORMAT = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] SSA_PREFIX = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final UUID WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: compiled from: MusicApp */
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class InnerEbmlProcessor implements EbmlProcessor {
        private InnerEbmlProcessor() {
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void binaryElement(int i10, int i11, ExtractorInput extractorInput) throws InterruptedException, IOException {
            MatroskaExtractor.this.binaryElement(i10, i11, extractorInput);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void endMasterElement(int i10) throws ParserException {
            MatroskaExtractor.this.endMasterElement(i10);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void floatElement(int i10, double d10) throws ParserException {
            MatroskaExtractor.this.floatElement(i10, d10);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public int getElementType(int i10) {
            return MatroskaExtractor.this.getElementType(i10);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void integerElement(int i10, long j10) throws ParserException {
            MatroskaExtractor.this.integerElement(i10, j10);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public boolean isLevel1Element(int i10) {
            return MatroskaExtractor.this.isLevel1Element(i10);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void startMasterElement(int i10, long j10, long j11) throws ParserException {
            MatroskaExtractor.this.startMasterElement(i10, j10, j11);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void stringElement(int i10, String str) throws ParserException {
            MatroskaExtractor.this.stringElement(i10, str);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Track {
        private static final int DEFAULT_MAX_CLL = 1000;
        private static final int DEFAULT_MAX_FALL = 200;
        private static final int DISPLAY_UNIT_PIXELS = 0;
        private static final int MAX_CHROMATICITY = 50000;
        public int audioBitDepth;
        public int channelCount;
        public long codecDelayNs;
        public String codecId;
        public byte[] codecPrivate;
        public int colorRange;
        public int colorSpace;
        public int colorTransfer;
        public TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public int displayHeight;
        public int displayUnit;
        public int displayWidth;
        public DrmInitData drmInitData;
        public boolean flagDefault;
        public boolean flagForced;
        public boolean hasColorInfo;
        public boolean hasContentEncryption;
        public int height;
        private String language;
        public int maxBlockAdditionId;
        public int maxContentLuminance;
        public int maxFrameAverageLuminance;
        public float maxMasteringLuminance;
        public float minMasteringLuminance;
        public int nalUnitLengthFieldLength;
        public String name;
        public int number;
        public TrackOutput output;
        public float primaryBChromaticityX;
        public float primaryBChromaticityY;
        public float primaryGChromaticityX;
        public float primaryGChromaticityY;
        public float primaryRChromaticityX;
        public float primaryRChromaticityY;
        public byte[] projectionData;
        public float projectionPosePitch;
        public float projectionPoseRoll;
        public float projectionPoseYaw;
        public int projectionType;
        public int sampleRate;
        public byte[] sampleStrippedBytes;
        public long seekPreRollNs;
        public int stereoMode;
        public TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public float whitePointChromaticityX;
        public float whitePointChromaticityY;
        public int width;

        private Track() {
            this.width = -1;
            this.height = -1;
            this.displayWidth = -1;
            this.displayHeight = -1;
            this.displayUnit = 0;
            this.projectionType = -1;
            this.projectionPoseYaw = 0.0f;
            this.projectionPosePitch = 0.0f;
            this.projectionPoseRoll = 0.0f;
            this.projectionData = null;
            this.stereoMode = -1;
            this.hasColorInfo = false;
            this.colorSpace = -1;
            this.colorTransfer = -1;
            this.colorRange = -1;
            this.maxContentLuminance = 1000;
            this.maxFrameAverageLuminance = 200;
            this.primaryRChromaticityX = -1.0f;
            this.primaryRChromaticityY = -1.0f;
            this.primaryGChromaticityX = -1.0f;
            this.primaryGChromaticityY = -1.0f;
            this.primaryBChromaticityX = -1.0f;
            this.primaryBChromaticityY = -1.0f;
            this.whitePointChromaticityX = -1.0f;
            this.whitePointChromaticityY = -1.0f;
            this.maxMasteringLuminance = -1.0f;
            this.minMasteringLuminance = -1.0f;
            this.channelCount = 1;
            this.audioBitDepth = -1;
            this.sampleRate = 8000;
            this.codecDelayNs = 0L;
            this.seekPreRollNs = 0L;
            this.flagDefault = true;
            this.language = "eng";
        }

        private byte[] getHdrStaticInfo() {
            if (this.primaryRChromaticityX == -1.0f || this.primaryRChromaticityY == -1.0f || this.primaryGChromaticityX == -1.0f || this.primaryGChromaticityY == -1.0f || this.primaryBChromaticityX == -1.0f || this.primaryBChromaticityY == -1.0f || this.whitePointChromaticityX == -1.0f || this.whitePointChromaticityY == -1.0f || this.maxMasteringLuminance == -1.0f || this.minMasteringLuminance == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.primaryRChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryRChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryGChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryGChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryBChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.primaryBChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.whitePointChromaticityX * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.whitePointChromaticityY * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.maxMasteringLuminance + 0.5f));
            byteBufferOrder.putShort((short) (this.minMasteringLuminance + 0.5f));
            byteBufferOrder.putShort((short) this.maxContentLuminance);
            byteBufferOrder.putShort((short) this.maxFrameAverageLuminance);
            return bArr;
        }

        private static Pair<String, List<byte[]>> parseFourCcPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.skipBytes(16);
                long littleEndianUnsignedInt = parsableByteArray.readLittleEndianUnsignedInt();
                if (littleEndianUnsignedInt == 1482049860) {
                    return new Pair<>(MimeTypes.VIDEO_DIVX, null);
                }
                if (littleEndianUnsignedInt == 859189832) {
                    return new Pair<>(MimeTypes.VIDEO_H263, null);
                }
                if (littleEndianUnsignedInt != 826496599) {
                    Log.m20256w(MatroskaExtractor.TAG, "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
                }
                byte[] bArr = parsableByteArray.data;
                for (int position = parsableByteArray.getPosition() + 20; position < bArr.length - 4; position++) {
                    if (bArr[position] == 0 && bArr[position + 1] == 0 && bArr[position + 2] == 1 && bArr[position + 3] == 15) {
                        return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr, position, bArr.length)));
                    }
                }
                throw new ParserException("Failed to find FourCC VC1 initialization data");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing FourCC private data");
            }
        }

        private static boolean parseMsAcmCodecPrivate(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int littleEndianUnsignedShort = parsableByteArray.readLittleEndianUnsignedShort();
                if (littleEndianUnsignedShort == 1) {
                    return true;
                }
                if (littleEndianUnsignedShort == 65534) {
                    parsableByteArray.setPosition(24);
                    if (parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getMostSignificantBits() && parsableByteArray.readLong() == MatroskaExtractor.WAVE_SUBFORMAT_PCM.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }

        private static List<byte[]> parseVorbisCodecPrivate(byte[] bArr) throws ParserException {
            int i10;
            int i11;
            try {
                if (bArr[0] != 2) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                int i12 = 0;
                int i13 = 1;
                while (true) {
                    i10 = bArr[i13];
                    if (i10 != -1) {
                        break;
                    }
                    i12 += 255;
                    i13++;
                }
                int i14 = i13 + 1;
                int i15 = i12 + i10;
                int i16 = 0;
                while (true) {
                    i11 = bArr[i14];
                    if (i11 != -1) {
                        break;
                    }
                    i16 += 255;
                    i14++;
                }
                int i17 = i14 + 1;
                int i18 = i16 + i11;
                if (bArr[i17] != 1) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i17, bArr2, 0, i15);
                int i19 = i17 + i15;
                if (bArr[i19] != 3) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                int i20 = i19 + i18;
                if (bArr[i20] != 5) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i20];
                System.arraycopy(bArr, i20, bArr3, 0, bArr.length - i20);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new ParserException("Error parsing vorbis codec private");
            }
        }

        /* JADX WARN: Code duplicated, block: B:123:0x01fb A[PHI: r20
          0x01fb: PHI (r20v30 int) = 
          (r20v1 int)
          (r20v2 int)
          (r20v3 int)
          (r20v4 int)
          (r20v5 int)
          (r20v6 int)
          (r20v7 int)
          (r20v8 int)
          (r20v9 int)
          (r20v10 int)
          (r20v11 int)
          (r20v12 int)
          (r20v13 int)
          (r20v14 int)
          (r20v15 int)
          (r20v16 int)
          (r20v17 int)
          (r20v18 int)
          (r20v19 int)
          (r20v20 int)
          (r20v21 int)
          (r20v22 int)
          (r20v23 int)
          (r20v24 int)
          (r20v25 int)
          (r20v26 int)
          (r20v27 int)
          (r20v28 int)
          (r20v29 int)
          (r20v31 int)
         binds: [B:122:0x01f9, B:118:0x01eb, B:114:0x01dd, B:110:0x01d0, B:106:0x01c3, B:102:0x01b6, B:98:0x01a9, B:94:0x019a, B:90:0x018a, B:86:0x017a, B:82:0x016a, B:78:0x015a, B:74:0x014a, B:70:0x013a, B:66:0x012a, B:62:0x011a, B:58:0x010a, B:54:0x00fa, B:50:0x00ea, B:46:0x00da, B:42:0x00ca, B:38:0x00ba, B:34:0x00aa, B:30:0x009a, B:26:0x008a, B:22:0x007a, B:18:0x006a, B:14:0x005a, B:10:0x004a, B:6:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:179:0x03a6  */
        /* JADX WARN: Code duplicated, block: B:180:0x03a9  */
        /* JADX WARN: Code duplicated, block: B:183:0x03b3  */
        /* JADX WARN: Code duplicated, block: B:184:0x03d7  */
        /* JADX WARN: Code duplicated, block: B:186:0x03df  */
        /* JADX WARN: Code duplicated, block: B:188:0x03e3  */
        /* JADX WARN: Code duplicated, block: B:190:0x03e7  */
        /* JADX WARN: Code duplicated, block: B:193:0x03ef  */
        /* JADX WARN: Code duplicated, block: B:197:0x03f7  */
        /* JADX WARN: Code duplicated, block: B:201:0x0407  */
        /* JADX WARN: Code duplicated, block: B:204:0x040e  */
        /* JADX WARN: Code duplicated, block: B:205:0x0420  */
        /* JADX WARN: Code duplicated, block: B:208:0x0432  */
        /* JADX WARN: Code duplicated, block: B:209:0x0435  */
        /* JADX WARN: Code duplicated, block: B:211:0x043f  */
        /* JADX WARN: Code duplicated, block: B:212:0x0441  */
        /* JADX WARN: Code duplicated, block: B:214:0x044b  */
        /* JADX WARN: Code duplicated, block: B:215:0x044d  */
        /* JADX WARN: Code duplicated, block: B:217:0x0457  */
        /* JADX WARN: Code duplicated, block: B:220:0x045c  */
        /* JADX WARN: Code duplicated, block: B:240:0x04ac  */
        /* JADX WARN: Code duplicated, block: B:242:0x04d7  */
        /* JADX WARN: Code duplicated, block: B:244:0x04df  */
        /* JADX WARN: Code duplicated, block: B:246:0x04ee  */
        /* JADX WARN: Code duplicated, block: B:248:0x04f4  */
        /* JADX WARN: Code duplicated, block: B:249:0x0529  */
        /* JADX WARN: Code duplicated, block: B:251:0x0531  */
        public void initializeOutput(ExtractorOutput extractorOutput, int i10) throws ParserException {
            int i11;
            byte b10;
            List<byte[]> listSingletonList;
            String str;
            int pcmEncoding;
            int i12;
            String str2;
            int i13;
            String str3;
            List listSingletonList2;
            int i14;
            List<byte[]> list;
            List<byte[]> list2;
            int i15;
            int i16;
            String str4;
            Format formatCreateImageSampleFormat;
            int i17;
            int i18;
            float f10;
            ColorInfo colorInfo;
            int i19;
            int i20;
            int i21;
            int i22;
            List list3;
            List list4;
            String str5 = this.codecId;
            str5.getClass();
            String str6 = MimeTypes.AUDIO_RAW;
            int i23 = -1;
            switch (str5.hashCode()) {
                case -2095576542:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_MPEG4_AP)) {
                        b10 = -1;
                    } else {
                        b10 = 0;
                    }
                    break;
                case -2095575984:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_MPEG4_SP)) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case -1985379776:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_ACM)) {
                        b10 = -1;
                    } else {
                        b10 = 2;
                    }
                    break;
                case -1784763192:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_TRUEHD)) {
                        b10 = -1;
                    } else {
                        b10 = 3;
                    }
                    break;
                case -1730367663:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_VORBIS)) {
                        b10 = -1;
                    } else {
                        b10 = 4;
                    }
                    break;
                case -1482641358:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_MP2)) {
                        b10 = -1;
                    } else {
                        b10 = 5;
                    }
                    break;
                case -1482641357:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_MP3)) {
                        b10 = -1;
                    } else {
                        b10 = 6;
                    }
                    break;
                case -1373388978:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_FOURCC)) {
                        b10 = -1;
                    } else {
                        b10 = 7;
                    }
                    break;
                case -933872740:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_DVBSUB)) {
                        b10 = -1;
                    } else {
                        b10 = 8;
                    }
                    break;
                case -538363189:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_MPEG4_ASP)) {
                        b10 = -1;
                    } else {
                        b10 = 9;
                    }
                    break;
                case -538363109:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_H264)) {
                        b10 = -1;
                    } else {
                        b10 = 10;
                    }
                    break;
                case -425012669:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_VOBSUB)) {
                        b10 = -1;
                    } else {
                        b10 = 11;
                    }
                    break;
                case -356037306:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_DTS_LOSSLESS)) {
                        b10 = -1;
                    } else {
                        b10 = 12;
                    }
                    break;
                case 62923557:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_AAC)) {
                        b10 = -1;
                    } else {
                        b10 = 13;
                    }
                    break;
                case 62923603:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_AC3)) {
                        b10 = -1;
                    } else {
                        b10 = 14;
                    }
                    break;
                case 62927045:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_DTS)) {
                        b10 = -1;
                    } else {
                        b10 = 15;
                    }
                    break;
                case 82318131:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_AV1)) {
                        b10 = -1;
                    } else {
                        b10 = 16;
                    }
                    break;
                case 82338133:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_VP8)) {
                        b10 = -1;
                    } else {
                        b10 = 17;
                    }
                    break;
                case 82338134:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_VP9)) {
                        b10 = -1;
                    } else {
                        b10 = 18;
                    }
                    break;
                case 99146302:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_PGS)) {
                        b10 = -1;
                    } else {
                        b10 = 19;
                    }
                    break;
                case 444813526:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_THEORA)) {
                        b10 = -1;
                    } else {
                        b10 = 20;
                    }
                    break;
                case 542569478:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_DTS_EXPRESS)) {
                        b10 = -1;
                    } else {
                        b10 = 21;
                    }
                    break;
                case 725957860:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_PCM_INT_LIT)) {
                        b10 = -1;
                    } else {
                        b10 = 22;
                    }
                    break;
                case 738597099:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_ASS)) {
                        b10 = -1;
                    } else {
                        b10 = 23;
                    }
                    break;
                case 855502857:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_H265)) {
                        b10 = -1;
                    } else {
                        b10 = 24;
                    }
                    break;
                case 1422270023:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_SUBRIP)) {
                        b10 = -1;
                    } else {
                        b10 = 25;
                    }
                    break;
                case 1809237540:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_MPEG2)) {
                        b10 = -1;
                    } else {
                        b10 = 26;
                    }
                    break;
                case 1950749482:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_E_AC3)) {
                        b10 = -1;
                    } else {
                        b10 = 27;
                    }
                    break;
                case 1950789798:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_FLAC)) {
                        b10 = -1;
                    } else {
                        b10 = 28;
                    }
                    break;
                case 1951062397:
                    i11 = 2;
                    if (!str5.equals(MatroskaExtractor.CODEC_ID_OPUS)) {
                        b10 = -1;
                    } else {
                        b10 = 29;
                    }
                    break;
                default:
                    b10 = -1;
                    i11 = 2;
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                case 9:
                    byte[] bArr = this.codecPrivate;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str = MimeTypes.VIDEO_MP4V;
                    list2 = listSingletonList;
                    i13 = -1;
                    i14 = -1;
                    list3 = list2;
                    str3 = str;
                    listSingletonList2 = list3;
                    boolean z10 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z10 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    } else if (MimeTypes.isVideo(str3)) {
                        if (this.displayUnit == 0) {
                            i21 = this.displayWidth;
                            if (i21 == -1) {
                                i21 = this.width;
                            }
                            this.displayWidth = i21;
                            i22 = this.displayHeight;
                            if (i22 == -1) {
                                i22 = this.height;
                            }
                            this.displayHeight = i22;
                        }
                        i18 = this.displayWidth;
                        if (i18 != -1 || (i20 = this.displayHeight) == -1) {
                            f10 = -1.0f;
                        } else {
                            f10 = (this.height * i18) / (this.width * i20);
                        }
                        float f11 = f10;
                        if (this.hasColorInfo) {
                            colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                        } else {
                            colorInfo = null;
                        }
                        if ("htc_video_rotA-000".equals(this.name)) {
                            i23 = 0;
                        } else if ("htc_video_rotA-090".equals(this.name)) {
                            i23 = 90;
                        } else if ("htc_video_rotA-180".equals(this.name)) {
                            i23 = 180;
                        } else if ("htc_video_rotA-270".equals(this.name)) {
                            i23 = 270;
                        }
                        if (this.projectionType == 0 || Float.compare(this.projectionPoseYaw, 0.0f) != 0 || Float.compare(this.projectionPosePitch, 0.0f) != 0) {
                            i19 = i23;
                        } else if (Float.compare(this.projectionPoseRoll, 0.0f) == 0) {
                            i19 = 0;
                        } else if (Float.compare(this.projectionPosePitch, 90.0f) == 0) {
                            i19 = 90;
                        } else if (Float.compare(this.projectionPosePitch, -180.0f) == 0 || Float.compare(this.projectionPosePitch, 180.0f) == 0) {
                            i19 = 180;
                        } else if (Float.compare(this.projectionPosePitch, -90.0f) == 0) {
                            i19 = 270;
                        } else {
                            i19 = i23;
                        }
                        formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f11, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                        i17 = i11;
                    } else {
                        str4 = str3;
                        if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                            formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                        } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                            ArrayList arrayList = new ArrayList(i11);
                            arrayList.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                            arrayList.add(this.codecPrivate);
                            formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList);
                        } else {
                            if (MimeTypes.APPLICATION_VOBSUB.equals(str4) && !MimeTypes.APPLICATION_PGS.equals(str4) && !MimeTypes.APPLICATION_DVBSUBS.equals(str4)) {
                                throw new ParserException("Unexpected MIME type.");
                            }
                            formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                        }
                        i17 = 3;
                    }
                    TrackOutput trackOutputTrack = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack;
                    trackOutputTrack.format(formatCreateImageSampleFormat);
                    return;
                case 2:
                    if (parseMsAcmCodecPrivate(new ParsableByteArray(this.codecPrivate))) {
                        pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                        if (pcmEncoding == 0) {
                            Log.m20256w(MatroskaExtractor.TAG, "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                        }
                        i13 = pcmEncoding;
                        i14 = -1;
                        str3 = str6;
                        listSingletonList2 = null;
                        boolean z11 = this.flagDefault;
                        if (this.flagForced) {
                            i15 = i11;
                        } else {
                            i15 = 0;
                        }
                        i16 = (z11 ? 1 : 0) | i15;
                        if (MimeTypes.isAudio(str3)) {
                            if (MimeTypes.isVideo(str3)) {
                                if (this.displayUnit == 0) {
                                    i21 = this.displayWidth;
                                    if (i21 == -1) {
                                        i21 = this.width;
                                    }
                                    this.displayWidth = i21;
                                    i22 = this.displayHeight;
                                    if (i22 == -1) {
                                        i22 = this.height;
                                    }
                                    this.displayHeight = i22;
                                }
                                i18 = this.displayWidth;
                                if (i18 != -1) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                float f12 = f10;
                                if (this.hasColorInfo) {
                                    colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                                } else {
                                    colorInfo = null;
                                }
                                if ("htc_video_rotA-000".equals(this.name)) {
                                    i23 = 0;
                                } else if ("htc_video_rotA-090".equals(this.name)) {
                                    i23 = 90;
                                } else if ("htc_video_rotA-180".equals(this.name)) {
                                    i23 = 180;
                                } else if ("htc_video_rotA-270".equals(this.name)) {
                                    i23 = 270;
                                }
                                if (this.projectionType == 0) {
                                    i19 = i23;
                                } else {
                                    i19 = i23;
                                }
                                formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f12, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                                i17 = i11;
                            } else {
                                str4 = str3;
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                    formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                                } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                    ArrayList arrayList2 = new ArrayList(i11);
                                    arrayList2.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                    arrayList2.add(this.codecPrivate);
                                    formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList2);
                                } else {
                                    if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                    }
                                    formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                                }
                                i17 = 3;
                            }
                            break;
                        } else {
                            formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                            i17 = 1;
                        }
                        TrackOutput trackOutputTrack2 = extractorOutput.track(this.number, i17);
                        this.output = trackOutputTrack2;
                        trackOutputTrack2.format(formatCreateImageSampleFormat);
                        return;
                    }
                    Log.m20256w(MatroskaExtractor.TAG, "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    i13 = -1;
                    i14 = -1;
                    str3 = MimeTypes.AUDIO_UNKNOWN;
                    listSingletonList2 = null;
                    boolean z12 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z12 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f13 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f13, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList3 = new ArrayList(i11);
                                arrayList3.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList3.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList3);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack3 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack3;
                    trackOutputTrack3.format(formatCreateImageSampleFormat);
                    return;
                case 3:
                    this.trueHdSampleRechunker = new TrueHdSampleRechunker();
                    str6 = MimeTypes.AUDIO_TRUEHD;
                    i13 = -1;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z13 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z13 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f14 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f14, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList4 = new ArrayList(i11);
                                arrayList4.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList4.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList4);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack4 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack4;
                    trackOutputTrack4.format(formatCreateImageSampleFormat);
                    return;
                case 4:
                    List<byte[]> vorbisCodecPrivate = parseVorbisCodecPrivate(this.codecPrivate);
                    str = MimeTypes.AUDIO_VORBIS;
                    i12 = 8192;
                    list4 = vorbisCodecPrivate;
                    list3 = list4;
                    i14 = i12;
                    i13 = -1;
                    str3 = str;
                    listSingletonList2 = list3;
                    boolean z14 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z14 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f15 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f15, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList5 = new ArrayList(i11);
                                arrayList5.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList5.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList5);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack5 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack5;
                    trackOutputTrack5.format(formatCreateImageSampleFormat);
                    return;
                case 5:
                    str2 = MimeTypes.AUDIO_MPEG_L2;
                    i13 = -1;
                    str3 = str2;
                    listSingletonList2 = null;
                    i14 = 4096;
                    boolean z15 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z15 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f16 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f16, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList6 = new ArrayList(i11);
                                arrayList6.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList6.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList6);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack6 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack6;
                    trackOutputTrack6.format(formatCreateImageSampleFormat);
                    return;
                case 6:
                    str2 = MimeTypes.AUDIO_MPEG;
                    i13 = -1;
                    str3 = str2;
                    listSingletonList2 = null;
                    i14 = 4096;
                    boolean z16 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z16 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f17 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f17, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList7 = new ArrayList(i11);
                                arrayList7.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList7.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList7);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack7 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack7;
                    trackOutputTrack7.format(formatCreateImageSampleFormat);
                    return;
                case 7:
                    Pair<String, List<byte[]>> fourCcPrivate = parseFourCcPrivate(new ParsableByteArray(this.codecPrivate));
                    str = (String) fourCcPrivate.first;
                    listSingletonList = (List) fourCcPrivate.second;
                    list2 = listSingletonList;
                    i13 = -1;
                    i14 = -1;
                    list3 = list2;
                    str3 = str;
                    listSingletonList2 = list3;
                    boolean z17 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z17 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f18 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f18, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList8 = new ArrayList(i11);
                                arrayList8.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList8.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList8);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack8 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack8;
                    trackOutputTrack8.format(formatCreateImageSampleFormat);
                    return;
                case 8:
                    byte[] bArr2 = this.codecPrivate;
                    byte b11 = bArr2[0];
                    byte b12 = bArr2[1];
                    byte b13 = bArr2[i11];
                    byte b14 = bArr2[3];
                    byte[] bArr3 = new byte[4];
                    bArr3[0] = b11;
                    bArr3[1] = b12;
                    bArr3[i11] = b13;
                    bArr3[3] = b14;
                    listSingletonList2 = Collections.singletonList(bArr3);
                    i13 = -1;
                    i14 = -1;
                    str3 = MimeTypes.APPLICATION_DVBSUBS;
                    boolean z18 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z18 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f19 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f19, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList9 = new ArrayList(i11);
                                arrayList9.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList9.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList9);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack9 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack9;
                    trackOutputTrack9.format(formatCreateImageSampleFormat);
                    return;
                case 10:
                    AvcConfig avcConfig = AvcConfig.parse(new ParsableByteArray(this.codecPrivate));
                    list = avcConfig.initializationData;
                    this.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                    str = MimeTypes.VIDEO_H264;
                    list2 = list;
                    i13 = -1;
                    i14 = -1;
                    list3 = list2;
                    str3 = str;
                    listSingletonList2 = list3;
                    boolean z19 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z19 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f110 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f110, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList10 = new ArrayList(i11);
                                arrayList10.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList10.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList10);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack10 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack10;
                    trackOutputTrack10.format(formatCreateImageSampleFormat);
                    return;
                case 11:
                    listSingletonList2 = Collections.singletonList(this.codecPrivate);
                    i13 = -1;
                    i14 = -1;
                    str3 = MimeTypes.APPLICATION_VOBSUB;
                    boolean z110 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z110 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f111 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f111, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList11 = new ArrayList(i11);
                                arrayList11.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList11.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList11);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack11 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack11;
                    trackOutputTrack11.format(formatCreateImageSampleFormat);
                    return;
                case 12:
                    str6 = MimeTypes.AUDIO_DTS_HD;
                    i13 = -1;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z111 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z111 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f112 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f112, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList12 = new ArrayList(i11);
                                arrayList12.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList12.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList12);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack12 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack12;
                    trackOutputTrack12.format(formatCreateImageSampleFormat);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(this.codecPrivate);
                    str = MimeTypes.AUDIO_AAC;
                    list2 = listSingletonList;
                    i13 = -1;
                    i14 = -1;
                    list3 = list2;
                    str3 = str;
                    listSingletonList2 = list3;
                    boolean z112 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z112 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f113 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f113, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList13 = new ArrayList(i11);
                                arrayList13.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList13.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList13);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack13 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack13;
                    trackOutputTrack13.format(formatCreateImageSampleFormat);
                    return;
                case 14:
                    str6 = MimeTypes.AUDIO_AC3;
                    i13 = -1;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z113 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z113 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f114 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f114, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList14 = new ArrayList(i11);
                                arrayList14.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList14.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList14);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack14 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack14;
                    trackOutputTrack14.format(formatCreateImageSampleFormat);
                    return;
                case 15:
                case 21:
                    str6 = MimeTypes.AUDIO_DTS;
                    i13 = -1;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z114 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z114 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f115 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f115, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList15 = new ArrayList(i11);
                                arrayList15.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList15.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList15);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack15 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack15;
                    trackOutputTrack15.format(formatCreateImageSampleFormat);
                    return;
                case 16:
                    str6 = MimeTypes.VIDEO_AV1;
                    i13 = -1;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z115 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z115 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f116 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f116, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList16 = new ArrayList(i11);
                                arrayList16.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList16.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList16);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack16 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack16;
                    trackOutputTrack16.format(formatCreateImageSampleFormat);
                    return;
                case 17:
                    str6 = MimeTypes.VIDEO_VP8;
                    i13 = -1;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z116 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z116 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f117 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f117, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList17 = new ArrayList(i11);
                                arrayList17.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList17.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList17);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack17 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack17;
                    trackOutputTrack17.format(formatCreateImageSampleFormat);
                    return;
                case 18:
                    str6 = MimeTypes.VIDEO_VP9;
                    i13 = -1;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z117 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z117 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f118 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f118, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList18 = new ArrayList(i11);
                                arrayList18.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList18.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList18);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack18 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack18;
                    trackOutputTrack18.format(formatCreateImageSampleFormat);
                    return;
                case 19:
                    i13 = -1;
                    i14 = -1;
                    str3 = MimeTypes.APPLICATION_PGS;
                    listSingletonList2 = null;
                    boolean z118 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z118 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f119 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f119, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList19 = new ArrayList(i11);
                                arrayList19.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList19.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList19);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack19 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack19;
                    trackOutputTrack19.format(formatCreateImageSampleFormat);
                    return;
                case 20:
                    str6 = MimeTypes.VIDEO_UNKNOWN;
                    i13 = -1;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z119 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z119 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f1110 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f1110, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList110 = new ArrayList(i11);
                                arrayList110.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList110.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList110);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack110 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack110;
                    trackOutputTrack110.format(formatCreateImageSampleFormat);
                    return;
                case 22:
                    pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                    if (pcmEncoding == 0) {
                        Log.m20256w(MatroskaExtractor.TAG, "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                        i13 = -1;
                        i14 = -1;
                        str3 = MimeTypes.AUDIO_UNKNOWN;
                        listSingletonList2 = null;
                        boolean z1110 = this.flagDefault;
                        if (this.flagForced) {
                            i15 = i11;
                        } else {
                            i15 = 0;
                        }
                        i16 = (z1110 ? 1 : 0) | i15;
                        if (MimeTypes.isAudio(str3)) {
                            if (MimeTypes.isVideo(str3)) {
                                if (this.displayUnit == 0) {
                                    i21 = this.displayWidth;
                                    if (i21 == -1) {
                                        i21 = this.width;
                                    }
                                    this.displayWidth = i21;
                                    i22 = this.displayHeight;
                                    if (i22 == -1) {
                                        i22 = this.height;
                                    }
                                    this.displayHeight = i22;
                                }
                                i18 = this.displayWidth;
                                if (i18 != -1) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                float f1111 = f10;
                                if (this.hasColorInfo) {
                                    colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                                } else {
                                    colorInfo = null;
                                }
                                if ("htc_video_rotA-000".equals(this.name)) {
                                    i23 = 0;
                                } else if ("htc_video_rotA-090".equals(this.name)) {
                                    i23 = 90;
                                } else if ("htc_video_rotA-180".equals(this.name)) {
                                    i23 = 180;
                                } else if ("htc_video_rotA-270".equals(this.name)) {
                                    i23 = 270;
                                }
                                if (this.projectionType == 0) {
                                    i19 = i23;
                                } else {
                                    i19 = i23;
                                }
                                formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f1111, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                                i17 = i11;
                            } else {
                                str4 = str3;
                                if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                    formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                                } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                    ArrayList arrayList111 = new ArrayList(i11);
                                    arrayList111.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                    arrayList111.add(this.codecPrivate);
                                    formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList111);
                                } else {
                                    if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                    }
                                    formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                                }
                                i17 = 3;
                            }
                            break;
                        } else {
                            formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                            i17 = 1;
                        }
                        TrackOutput trackOutputTrack111 = extractorOutput.track(this.number, i17);
                        this.output = trackOutputTrack111;
                        trackOutputTrack111.format(formatCreateImageSampleFormat);
                        return;
                    }
                    i13 = pcmEncoding;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z1111 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z1111 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f1112 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f1112, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList112 = new ArrayList(i11);
                                arrayList112.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList112.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList112);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack112 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack112;
                    trackOutputTrack112.format(formatCreateImageSampleFormat);
                    return;
                case 23:
                    i13 = -1;
                    i14 = -1;
                    str3 = MimeTypes.TEXT_SSA;
                    listSingletonList2 = null;
                    boolean z1112 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z1112 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f1113 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f1113, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList113 = new ArrayList(i11);
                                arrayList113.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList113.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList113);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack113 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack113;
                    trackOutputTrack113.format(formatCreateImageSampleFormat);
                    return;
                case 24:
                    HevcConfig hevcConfig = HevcConfig.parse(new ParsableByteArray(this.codecPrivate));
                    list = hevcConfig.initializationData;
                    this.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                    str = MimeTypes.VIDEO_H265;
                    list2 = list;
                    i13 = -1;
                    i14 = -1;
                    list3 = list2;
                    str3 = str;
                    listSingletonList2 = list3;
                    boolean z1113 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z1113 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f1114 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f1114, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList114 = new ArrayList(i11);
                                arrayList114.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList114.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList114);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack114 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack114;
                    trackOutputTrack114.format(formatCreateImageSampleFormat);
                    return;
                case 25:
                    i13 = -1;
                    i14 = -1;
                    str3 = MimeTypes.APPLICATION_SUBRIP;
                    listSingletonList2 = null;
                    boolean z1114 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z1114 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f1115 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f1115, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList115 = new ArrayList(i11);
                                arrayList115.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList115.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList115);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack115 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack115;
                    trackOutputTrack115.format(formatCreateImageSampleFormat);
                    return;
                case 26:
                    str6 = MimeTypes.VIDEO_MPEG2;
                    i13 = -1;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z1115 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z1115 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f1116 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f1116, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList116 = new ArrayList(i11);
                                arrayList116.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList116.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList116);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack116 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack116;
                    trackOutputTrack116.format(formatCreateImageSampleFormat);
                    return;
                case 27:
                    str6 = MimeTypes.AUDIO_E_AC3;
                    i13 = -1;
                    i14 = -1;
                    str3 = str6;
                    listSingletonList2 = null;
                    boolean z1116 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z1116 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f1117 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f1117, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList117 = new ArrayList(i11);
                                arrayList117.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList117.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList117);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack117 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack117;
                    trackOutputTrack117.format(formatCreateImageSampleFormat);
                    return;
                case 28:
                    listSingletonList = Collections.singletonList(this.codecPrivate);
                    str = MimeTypes.AUDIO_FLAC;
                    list2 = listSingletonList;
                    i13 = -1;
                    i14 = -1;
                    list3 = list2;
                    str3 = str;
                    listSingletonList2 = list3;
                    boolean z1117 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z1117 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f1118 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f1118, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList118 = new ArrayList(i11);
                                arrayList118.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList118.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList118);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack118 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack118;
                    trackOutputTrack118.format(formatCreateImageSampleFormat);
                    return;
                case 29:
                    ArrayList arrayList20 = new ArrayList(3);
                    arrayList20.add(this.codecPrivate);
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    arrayList20.add(byteBufferAllocate.order(byteOrder).putLong(this.codecDelayNs).array());
                    arrayList20.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.seekPreRollNs).array());
                    str = MimeTypes.AUDIO_OPUS;
                    i12 = 5760;
                    list4 = arrayList20;
                    list3 = list4;
                    i14 = i12;
                    i13 = -1;
                    str3 = str;
                    listSingletonList2 = list3;
                    boolean z1118 = this.flagDefault;
                    if (this.flagForced) {
                        i15 = i11;
                    } else {
                        i15 = 0;
                    }
                    i16 = (z1118 ? 1 : 0) | i15;
                    if (MimeTypes.isAudio(str3)) {
                        if (MimeTypes.isVideo(str3)) {
                            if (this.displayUnit == 0) {
                                i21 = this.displayWidth;
                                if (i21 == -1) {
                                    i21 = this.width;
                                }
                                this.displayWidth = i21;
                                i22 = this.displayHeight;
                                if (i22 == -1) {
                                    i22 = this.height;
                                }
                                this.displayHeight = i22;
                            }
                            i18 = this.displayWidth;
                            if (i18 != -1) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            float f1119 = f10;
                            if (this.hasColorInfo) {
                                colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                            } else {
                                colorInfo = null;
                            }
                            if ("htc_video_rotA-000".equals(this.name)) {
                                i23 = 0;
                            } else if ("htc_video_rotA-090".equals(this.name)) {
                                i23 = 90;
                            } else if ("htc_video_rotA-180".equals(this.name)) {
                                i23 = 180;
                            } else if ("htc_video_rotA-270".equals(this.name)) {
                                i23 = 270;
                            }
                            if (this.projectionType == 0) {
                                i19 = i23;
                            } else {
                                i19 = i23;
                            }
                            formatCreateImageSampleFormat = Format.createVideoSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.width, this.height, -1.0f, listSingletonList2, i19, f1119, this.projectionData, this.stereoMode, colorInfo, this.drmInitData);
                            i17 = i11;
                        } else {
                            str4 = str3;
                            if (MimeTypes.APPLICATION_SUBRIP.equals(str4)) {
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, i16, this.language, this.drmInitData);
                            } else if (MimeTypes.TEXT_SSA.equals(str4)) {
                                ArrayList arrayList119 = new ArrayList(i11);
                                arrayList119.add(MatroskaExtractor.SSA_DIALOGUE_FORMAT);
                                arrayList119.add(this.codecPrivate);
                                formatCreateImageSampleFormat = Format.createTextSampleFormat(Integer.toString(i10), str4, null, -1, i16, this.language, -1, this.drmInitData, Long.MAX_VALUE, arrayList119);
                            } else {
                                if (MimeTypes.APPLICATION_VOBSUB.equals(str4)) {
                                }
                                formatCreateImageSampleFormat = Format.createImageSampleFormat(Integer.toString(i10), str4, null, -1, i16, listSingletonList2, this.language, this.drmInitData);
                            }
                            i17 = 3;
                        }
                        break;
                    } else {
                        formatCreateImageSampleFormat = Format.createAudioSampleFormat(Integer.toString(i10), str3, null, -1, i14, this.channelCount, this.sampleRate, i13, listSingletonList2, this.drmInitData, i16, this.language);
                        i17 = 1;
                    }
                    TrackOutput trackOutputTrack119 = extractorOutput.track(this.number, i17);
                    this.output = trackOutputTrack119;
                    trackOutputTrack119.format(formatCreateImageSampleFormat);
                    return;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
        }

        public void outputPendingSampleMetadata() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.outputPendingSampleMetadata(this);
            }
        }

        public void reset() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.reset();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class TrueHdSampleRechunker {
        private int chunkFlags;
        private int chunkOffset;
        private int chunkSampleCount;
        private int chunkSize;
        private long chunkTimeUs;
        private boolean foundSyncframe;
        private final byte[] syncframePrefix = new byte[10];

        public void outputPendingSampleMetadata(Track track) {
            if (this.chunkSampleCount > 0) {
                track.output.sampleMetadata(this.chunkTimeUs, this.chunkFlags, this.chunkSize, this.chunkOffset, track.cryptoData);
                this.chunkSampleCount = 0;
            }
        }

        public void reset() {
            this.foundSyncframe = false;
            this.chunkSampleCount = 0;
        }

        public void sampleMetadata(Track track, long j10, int i10, int i11, int i12) {
            if (this.foundSyncframe) {
                int i13 = this.chunkSampleCount;
                int i14 = i13 + 1;
                this.chunkSampleCount = i14;
                if (i13 == 0) {
                    this.chunkTimeUs = j10;
                    this.chunkFlags = i10;
                    this.chunkSize = 0;
                }
                this.chunkSize += i11;
                this.chunkOffset = i12;
                if (i14 >= 16) {
                    outputPendingSampleMetadata(track);
                }
            }
        }

        public void startSample(ExtractorInput extractorInput) throws InterruptedException, IOException {
            if (this.foundSyncframe) {
                return;
            }
            extractorInput.peekFully(this.syncframePrefix, 0, 10);
            extractorInput.resetPeekPosition();
            if (Ac3Util.parseTrueHdSyncframeAudioSampleCount(this.syncframePrefix) == 0) {
                return;
            }
            this.foundSyncframe = true;
        }
    }

    public MatroskaExtractor() {
        this(0);
    }

    private SeekMap buildSeekMap() {
        LongArray longArray;
        LongArray longArray2;
        int i10;
        if (this.segmentContentPosition == -1 || this.durationUs == C16311C.TIME_UNSET || (longArray = this.cueTimesUs) == null || longArray.size() == 0 || (longArray2 = this.cueClusterPositions) == null || longArray2.size() != this.cueTimesUs.size()) {
            this.cueTimesUs = null;
            this.cueClusterPositions = null;
            return new SeekMap.Unseekable(this.durationUs);
        }
        int size = this.cueTimesUs.size();
        int[] iArrCopyOf = new int[size];
        long[] jArrCopyOf = new long[size];
        long[] jArrCopyOf2 = new long[size];
        long[] jArrCopyOf3 = new long[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            jArrCopyOf3[i12] = this.cueTimesUs.get(i12);
            jArrCopyOf[i12] = this.cueClusterPositions.get(i12) + this.segmentContentPosition;
        }
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            int i13 = i11 + 1;
            iArrCopyOf[i11] = (int) (jArrCopyOf[i13] - jArrCopyOf[i11]);
            jArrCopyOf2[i11] = jArrCopyOf3[i13] - jArrCopyOf3[i11];
            i11 = i13;
        }
        iArrCopyOf[i10] = (int) ((this.segmentContentPosition + this.segmentContentSize) - jArrCopyOf[i10]);
        long j10 = this.durationUs - jArrCopyOf3[i10];
        jArrCopyOf2[i10] = j10;
        if (j10 <= 0) {
            Log.m20256w(TAG, "Discarding last cue point with unexpected duration: " + j10);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i10);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i10);
        }
        this.cueTimesUs = null;
        this.cueClusterPositions = null;
        return new ChunkIndex(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private void commitSampleToOutput(Track track, long j10, int i10, int i11, int i12) {
        int iLimit;
        int i13;
        TrueHdSampleRechunker trueHdSampleRechunker = track.trueHdSampleRechunker;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.sampleMetadata(track, j10, i10, i11, i12);
        } else {
            if (CODEC_ID_SUBRIP.equals(track.codecId) || CODEC_ID_ASS.equals(track.codecId)) {
                if (this.blockSampleCount > 1) {
                    Log.m20256w(TAG, "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.blockDurationUs;
                    if (j11 == C16311C.TIME_UNSET) {
                        Log.m20256w(TAG, "Skipping subtitle sample with no duration.");
                    } else {
                        setSubtitleEndTime(track.codecId, j11, this.subtitleSample.data);
                        TrackOutput trackOutput = track.output;
                        ParsableByteArray parsableByteArray = this.subtitleSample;
                        trackOutput.sampleData(parsableByteArray, parsableByteArray.limit());
                        iLimit = this.subtitleSample.limit() + i11;
                    }
                }
                iLimit = i11;
            } else {
                iLimit = i11;
            }
            if ((268435456 & i10) == 0) {
                i13 = i10;
            } else if (this.blockSampleCount > 1) {
                i13 = i10 & (-268435457);
            } else {
                int iLimit2 = this.blockAdditionalData.limit();
                track.output.sampleData(this.blockAdditionalData, iLimit2);
                iLimit += iLimit2;
                i13 = i10;
            }
            track.output.sampleMetadata(j10, i13, iLimit, i12, track.cryptoData);
        }
        this.haveOutputSample = true;
    }

    private static int[] ensureArrayCapacity(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }

    private int finishWriteSampleData() {
        int i10 = this.sampleBytesWritten;
        resetWriteSampleData();
        return i10;
    }

    private static byte[] formatSubtitleTimecode(long j10, String str, long j11) {
        Assertions.checkArgument(j10 != C16311C.TIME_UNSET);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) (i10 * 3600)) * 1000000);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) (i11 * 60)) * 1000000);
        int i12 = (int) (j13 / 1000000);
        return Util.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    private static boolean isCodecSupported(String str) {
        return CODEC_ID_VP8.equals(str) || CODEC_ID_VP9.equals(str) || CODEC_ID_AV1.equals(str) || CODEC_ID_MPEG2.equals(str) || CODEC_ID_MPEG4_SP.equals(str) || CODEC_ID_MPEG4_ASP.equals(str) || CODEC_ID_MPEG4_AP.equals(str) || CODEC_ID_H264.equals(str) || CODEC_ID_H265.equals(str) || CODEC_ID_FOURCC.equals(str) || CODEC_ID_THEORA.equals(str) || CODEC_ID_OPUS.equals(str) || CODEC_ID_VORBIS.equals(str) || CODEC_ID_AAC.equals(str) || CODEC_ID_MP2.equals(str) || CODEC_ID_MP3.equals(str) || CODEC_ID_AC3.equals(str) || CODEC_ID_E_AC3.equals(str) || CODEC_ID_TRUEHD.equals(str) || CODEC_ID_DTS.equals(str) || CODEC_ID_DTS_EXPRESS.equals(str) || CODEC_ID_DTS_LOSSLESS.equals(str) || CODEC_ID_FLAC.equals(str) || CODEC_ID_ACM.equals(str) || CODEC_ID_PCM_INT_LIT.equals(str) || CODEC_ID_SUBRIP.equals(str) || CODEC_ID_ASS.equals(str) || CODEC_ID_VOBSUB.equals(str) || CODEC_ID_PGS.equals(str) || CODEC_ID_DVBSUB.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] lambda$static$0() {
        return new Extractor[]{new MatroskaExtractor()};
    }

    private boolean maybeSeekForCues(PositionHolder positionHolder, long j10) {
        if (this.seekForCues) {
            this.seekPositionAfterBuildingCues = j10;
            positionHolder.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if (this.sentSeekMap) {
            long j11 = this.seekPositionAfterBuildingCues;
            if (j11 != -1) {
                positionHolder.position = j11;
                this.seekPositionAfterBuildingCues = -1L;
                return true;
            }
        }
        return false;
    }

    private void readScratch(ExtractorInput extractorInput, int i10) throws InterruptedException, IOException {
        if (this.scratch.limit() >= i10) {
            return;
        }
        if (this.scratch.capacity() < i10) {
            ParsableByteArray parsableByteArray = this.scratch;
            byte[] bArr = parsableByteArray.data;
            parsableByteArray.reset(Arrays.copyOf(bArr, Math.max(bArr.length * 2, i10)), this.scratch.limit());
        }
        ParsableByteArray parsableByteArray2 = this.scratch;
        extractorInput.readFully(parsableByteArray2.data, parsableByteArray2.limit(), i10 - this.scratch.limit());
        this.scratch.setLimit(i10);
    }

    private void resetWriteSampleData() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = (byte) 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset();
    }

    private long scaleTimecodeToUs(long j10) throws ParserException {
        long j11 = this.timecodeScale;
        if (j11 != C16311C.TIME_UNSET) {
            return Util.scaleLargeTimestamp(j10, j11, 1000L);
        }
        throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
    }

    private static void setSubtitleEndTime(String str, long j10, byte[] bArr) {
        byte[] subtitleTimecode;
        int i10;
        str.getClass();
        if (str.equals(CODEC_ID_ASS)) {
            subtitleTimecode = formatSubtitleTimecode(j10, SSA_TIMECODE_FORMAT, SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR);
            i10 = 21;
        } else {
            if (!str.equals(CODEC_ID_SUBRIP)) {
                throw new IllegalArgumentException();
            }
            subtitleTimecode = formatSubtitleTimecode(j10, SUBRIP_TIMECODE_FORMAT, 1000L);
            i10 = 19;
        }
        System.arraycopy(subtitleTimecode, 0, bArr, i10, subtitleTimecode.length);
    }

    private int writeSampleData(ExtractorInput extractorInput, Track track, int i10) throws InterruptedException, IOException {
        int i11;
        if (CODEC_ID_SUBRIP.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SUBRIP_PREFIX, i10);
            return finishWriteSampleData();
        }
        if (CODEC_ID_ASS.equals(track.codecId)) {
            writeSubtitleSampleData(extractorInput, SSA_PREFIX, i10);
            return finishWriteSampleData();
        }
        TrackOutput trackOutput = track.output;
        if (!this.sampleEncodingHandled) {
            if (track.hasContentEncryption) {
                this.blockFlags &= -1073741825;
                if (!this.sampleSignalByteRead) {
                    extractorInput.readFully(this.scratch.data, 0, 1);
                    this.sampleBytesRead++;
                    byte b10 = this.scratch.data[0];
                    if ((b10 & 128) == 128) {
                        throw new ParserException("Extension bit is set in signal byte");
                    }
                    this.sampleSignalByte = b10;
                    this.sampleSignalByteRead = true;
                }
                byte b11 = this.sampleSignalByte;
                if ((b11 & 1) == 1) {
                    boolean z10 = (b11 & 2) == 2;
                    this.blockFlags |= C16311C.BUFFER_FLAG_ENCRYPTED;
                    if (!this.sampleInitializationVectorRead) {
                        extractorInput.readFully(this.encryptionInitializationVector.data, 0, 8);
                        this.sampleBytesRead += 8;
                        this.sampleInitializationVectorRead = true;
                        ParsableByteArray parsableByteArray = this.scratch;
                        parsableByteArray.data[0] = (byte) ((z10 ? 128 : 0) | 8);
                        parsableByteArray.setPosition(0);
                        trackOutput.sampleData(this.scratch, 1);
                        this.sampleBytesWritten++;
                        this.encryptionInitializationVector.setPosition(0);
                        trackOutput.sampleData(this.encryptionInitializationVector, 8);
                        this.sampleBytesWritten += 8;
                    }
                    if (z10) {
                        if (!this.samplePartitionCountRead) {
                            extractorInput.readFully(this.scratch.data, 0, 1);
                            this.sampleBytesRead++;
                            this.scratch.setPosition(0);
                            this.samplePartitionCount = this.scratch.readUnsignedByte();
                            this.samplePartitionCountRead = true;
                        }
                        int i12 = this.samplePartitionCount * 4;
                        this.scratch.reset(i12);
                        extractorInput.readFully(this.scratch.data, 0, i12);
                        this.sampleBytesRead += i12;
                        short s10 = (short) ((this.samplePartitionCount / 2) + 1);
                        int i13 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i13) {
                            this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i13);
                        }
                        this.encryptionSubsampleDataBuffer.position(0);
                        this.encryptionSubsampleDataBuffer.putShort(s10);
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i11 = this.samplePartitionCount;
                            if (i14 >= i11) {
                                break;
                            }
                            int unsignedIntToInt = this.scratch.readUnsignedIntToInt();
                            if (i14 % 2 == 0) {
                                this.encryptionSubsampleDataBuffer.putShort((short) (unsignedIntToInt - i15));
                            } else {
                                this.encryptionSubsampleDataBuffer.putInt(unsignedIntToInt - i15);
                            }
                            i14++;
                            i15 = unsignedIntToInt;
                        }
                        int i16 = (i10 - this.sampleBytesRead) - i15;
                        if (i11 % 2 == 1) {
                            this.encryptionSubsampleDataBuffer.putInt(i16);
                        } else {
                            this.encryptionSubsampleDataBuffer.putShort((short) i16);
                            this.encryptionSubsampleDataBuffer.putInt(0);
                        }
                        this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), i13);
                        trackOutput.sampleData(this.encryptionSubsampleData, i13);
                        this.sampleBytesWritten += i13;
                    }
                }
            } else {
                byte[] bArr = track.sampleStrippedBytes;
                if (bArr != null) {
                    this.sampleStrippedBytes.reset(bArr, bArr.length);
                }
            }
            if (track.maxBlockAdditionId > 0) {
                this.blockFlags |= 268435456;
                this.blockAdditionalData.reset();
                this.scratch.reset(4);
                ParsableByteArray parsableByteArray2 = this.scratch;
                byte[] bArr2 = parsableByteArray2.data;
                bArr2[0] = (byte) ((i10 >> 24) & 255);
                bArr2[1] = (byte) ((i10 >> 16) & 255);
                bArr2[2] = (byte) ((i10 >> 8) & 255);
                bArr2[3] = (byte) (i10 & 255);
                trackOutput.sampleData(parsableByteArray2, 4);
                this.sampleBytesWritten += 4;
            }
            this.sampleEncodingHandled = true;
        }
        int iLimit = this.sampleStrippedBytes.limit() + i10;
        if (!CODEC_ID_H264.equals(track.codecId) && !CODEC_ID_H265.equals(track.codecId)) {
            if (track.trueHdSampleRechunker != null) {
                Assertions.checkState(this.sampleStrippedBytes.limit() == 0);
                track.trueHdSampleRechunker.startSample(extractorInput);
            }
            while (true) {
                int i17 = this.sampleBytesRead;
                if (i17 >= iLimit) {
                    break;
                }
                int iWriteToOutput = writeToOutput(extractorInput, trackOutput, iLimit - i17);
                this.sampleBytesRead += iWriteToOutput;
                this.sampleBytesWritten += iWriteToOutput;
            }
        } else {
            byte[] bArr3 = this.nalLength.data;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i18 = track.nalUnitLengthFieldLength;
            int i19 = 4 - i18;
            while (this.sampleBytesRead < iLimit) {
                int i20 = this.sampleCurrentNalBytesRemaining;
                if (i20 == 0) {
                    writeToTarget(extractorInput, bArr3, i19, i18);
                    this.sampleBytesRead += i18;
                    this.nalLength.setPosition(0);
                    this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                    this.nalStartCode.setPosition(0);
                    trackOutput.sampleData(this.nalStartCode, 4);
                    this.sampleBytesWritten += 4;
                } else {
                    int iWriteToOutput2 = writeToOutput(extractorInput, trackOutput, i20);
                    this.sampleBytesRead += iWriteToOutput2;
                    this.sampleBytesWritten += iWriteToOutput2;
                    this.sampleCurrentNalBytesRemaining -= iWriteToOutput2;
                }
            }
        }
        if (CODEC_ID_VORBIS.equals(track.codecId)) {
            this.vorbisNumPageSamples.setPosition(0);
            trackOutput.sampleData(this.vorbisNumPageSamples, 4);
            this.sampleBytesWritten += 4;
        }
        return finishWriteSampleData();
    }

    private void writeSubtitleSampleData(ExtractorInput extractorInput, byte[] bArr, int i10) throws InterruptedException, IOException {
        int length = bArr.length + i10;
        if (this.subtitleSample.capacity() < length) {
            this.subtitleSample.data = Arrays.copyOf(bArr, length + i10);
        } else {
            System.arraycopy(bArr, 0, this.subtitleSample.data, 0, bArr.length);
        }
        extractorInput.readFully(this.subtitleSample.data, bArr.length, i10);
        this.subtitleSample.reset(length);
    }

    private int writeToOutput(ExtractorInput extractorInput, TrackOutput trackOutput, int i10) throws InterruptedException, IOException {
        int iBytesLeft = this.sampleStrippedBytes.bytesLeft();
        if (iBytesLeft <= 0) {
            return trackOutput.sampleData(extractorInput, i10, false);
        }
        int iMin = Math.min(i10, iBytesLeft);
        trackOutput.sampleData(this.sampleStrippedBytes, iMin);
        return iMin;
    }

    private void writeToTarget(ExtractorInput extractorInput, byte[] bArr, int i10, int i11) throws InterruptedException, IOException {
        int iMin = Math.min(i11, this.sampleStrippedBytes.bytesLeft());
        extractorInput.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.sampleStrippedBytes.readBytes(bArr, i10, iMin);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x026c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0270  */
    /* JADX WARN: Code duplicated, block: B:108:0x0273  */
    /* JADX WARN: Code duplicated, block: B:95:0x0254  */
    /* JADX WARN: Code duplicated, block: B:96:0x0257  */
    public void binaryElement(int i10, int i11, ExtractorInput extractorInput) throws InterruptedException, IOException {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        long j10;
        int i21;
        int i22;
        int i23;
        byte b10;
        int i24;
        int i25;
        int i26;
        int i27 = 2;
        int i28 = 0;
        int i29 = 1;
        if (i10 != 161 && i10 != 163) {
            if (i10 == 165) {
                if (this.blockState != 2) {
                    return;
                }
                handleBlockAdditionalData(this.tracks.get(this.blockTrackNumber), this.blockAdditionalId, extractorInput, i11);
                return;
            }
            if (i10 == ID_CONTENT_COMPRESSION_SETTINGS) {
                byte[] bArr = new byte[i11];
                this.currentTrack.sampleStrippedBytes = bArr;
                extractorInput.readFully(bArr, 0, i11);
                return;
            }
            if (i10 == ID_CONTENT_ENCRYPTION_KEY_ID) {
                byte[] bArr2 = new byte[i11];
                extractorInput.readFully(bArr2, 0, i11);
                this.currentTrack.cryptoData = new TrackOutput.CryptoData(1, bArr2, 0, 0);
                return;
            }
            if (i10 == ID_SEEK_ID) {
                Arrays.fill(this.seekEntryIdBytes.data, (byte) 0);
                extractorInput.readFully(this.seekEntryIdBytes.data, 4 - i11, i11);
                this.seekEntryIdBytes.setPosition(0);
                this.seekEntryId = (int) this.seekEntryIdBytes.readUnsignedInt();
                return;
            }
            if (i10 == ID_CODEC_PRIVATE) {
                byte[] bArr3 = new byte[i11];
                this.currentTrack.codecPrivate = bArr3;
                extractorInput.readFully(bArr3, 0, i11);
                return;
            } else {
                if (i10 != ID_PROJECTION_PRIVATE) {
                    throw new ParserException(C1357c.m2282a(i10, "Unexpected id: "));
                }
                byte[] bArr4 = new byte[i11];
                this.currentTrack.projectionData = bArr4;
                extractorInput.readFully(bArr4, 0, i11);
                return;
            }
        }
        int i30 = 8;
        if (this.blockState == 0) {
            this.blockTrackNumber = (int) this.varintReader.readUnsignedVarint(extractorInput, false, true, 8);
            this.blockTrackNumberLength = this.varintReader.getLastLength();
            this.blockDurationUs = C16311C.TIME_UNSET;
            this.blockState = 1;
            this.scratch.reset();
        }
        Track track = this.tracks.get(this.blockTrackNumber);
        if (track == null) {
            extractorInput.skipFully(i11 - this.blockTrackNumberLength);
            this.blockState = 0;
            return;
        }
        if (this.blockState == 1) {
            readScratch(extractorInput, 3);
            int i31 = (this.scratch.data[2] & 6) >> 1;
            if (i31 == 0) {
                this.blockSampleCount = 1;
                int[] iArrEnsureArrayCapacity = ensureArrayCapacity(this.blockSampleSizes, 1);
                this.blockSampleSizes = iArrEnsureArrayCapacity;
                iArrEnsureArrayCapacity[0] = (i11 - this.blockTrackNumberLength) - 3;
            } else {
                int i32 = 4;
                readScratch(extractorInput, 4);
                int i33 = (this.scratch.data[3] & 255) + 1;
                this.blockSampleCount = i33;
                int[] iArrEnsureArrayCapacity2 = ensureArrayCapacity(this.blockSampleSizes, i33);
                this.blockSampleSizes = iArrEnsureArrayCapacity2;
                if (i31 == 2) {
                    int i34 = (i11 - this.blockTrackNumberLength) - 4;
                    int i35 = this.blockSampleCount;
                    Arrays.fill(iArrEnsureArrayCapacity2, 0, i35, i34 / i35);
                } else {
                    if (i31 == 1) {
                        int i36 = 0;
                        int i37 = 0;
                        while (true) {
                            i21 = this.blockSampleCount;
                            if (i36 >= i21 - 1) {
                                break;
                            }
                            this.blockSampleSizes[i36] = 0;
                            while (true) {
                                i22 = i32 + 1;
                                readScratch(extractorInput, i22);
                                int i38 = this.scratch.data[i32] & 255;
                                int[] iArr = this.blockSampleSizes;
                                i23 = iArr[i36] + i38;
                                iArr[i36] = i23;
                                if (i38 != 255) {
                                    break;
                                } else {
                                    i32 = i22;
                                }
                            }
                            i37 += i23;
                            i36++;
                            i32 = i22;
                        }
                        this.blockSampleSizes[i21 - 1] = ((i11 - this.blockTrackNumberLength) - i32) - i37;
                    } else {
                        if (i31 != 3) {
                            throw new ParserException(C1357c.m2282a(i31, "Unexpected lacing value: "));
                        }
                        int i39 = 0;
                        int i40 = 0;
                        while (true) {
                            int i41 = this.blockSampleCount;
                            if (i39 >= i41 - 1) {
                                i13 = i27;
                                i14 = i30;
                                i15 = i28;
                                i16 = i29;
                                this.blockSampleSizes[i41 - 1] = ((i11 - this.blockTrackNumberLength) - i32) - i40;
                                break;
                            }
                            this.blockSampleSizes[i39] = i28;
                            int i42 = i32 + 1;
                            readScratch(extractorInput, i42);
                            if (this.scratch.data[i32] == 0) {
                                throw new ParserException("No valid varint length mask found");
                            }
                            int i43 = i28;
                            while (true) {
                                if (i43 >= i30) {
                                    i17 = i27;
                                    i18 = i30;
                                    i19 = i28;
                                    i20 = i29;
                                    j10 = 0;
                                    break;
                                }
                                i20 = i29;
                                int i44 = i20 << (7 - i43);
                                i19 = i28;
                                if ((this.scratch.data[i32] & i44) != 0) {
                                    i42 += i43;
                                    readScratch(extractorInput, i42);
                                    j10 = this.scratch.data[i32] & 255 & (~i44);
                                    int i45 = i32 + 1;
                                    while (i45 < i42) {
                                        j10 = (j10 << i30) | ((long) (this.scratch.data[i45] & 255));
                                        i45++;
                                        i27 = i27;
                                        i30 = i30;
                                    }
                                    i17 = i27;
                                    i18 = i30;
                                    if (i39 <= 0) {
                                        break;
                                    }
                                    j10 -= (1 << ((i43 * 7) + 6)) - 1;
                                    break;
                                }
                                i43++;
                                i28 = i19;
                                i29 = i20;
                            }
                            i32 = i42;
                            if (j10 < -2147483648L || j10 > 2147483647L) {
                                throw new ParserException("EBML lacing sample size out of range.");
                            }
                            int i46 = (int) j10;
                            int[] iArr2 = this.blockSampleSizes;
                            if (i39 != 0) {
                                i46 += iArr2[i39 - 1];
                            }
                            iArr2[i39] = i46;
                            i40 += i46;
                            i39++;
                            i28 = i19;
                            i29 = i20;
                            i27 = i17;
                            i30 = i18;
                        }
                    }
                    byte[] bArr5 = this.scratch.data;
                    this.blockTimeUs = this.clusterTimecodeUs + scaleTimecodeToUs((bArr5[i16] & 255) | (bArr5[i15] << 8));
                    b10 = this.scratch.data[i13];
                    if ((b10 & 8) == i14) {
                        i24 = i16;
                    } else {
                        i24 = i15;
                    }
                    if (track.type != i13 || (i10 == 163 && (b10 & 128) == 128)) {
                        i25 = i16;
                    } else {
                        i25 = i15;
                    }
                    if (i24 != 0) {
                        i26 = Integer.MIN_VALUE;
                    } else {
                        i26 = i15;
                    }
                    this.blockFlags = i25 | i26;
                    this.blockState = 2;
                    this.blockSampleIndex = i15;
                    i12 = 163;
                }
            }
            i13 = 2;
            i14 = 8;
            i15 = 0;
            i16 = 1;
            byte[] bArr6 = this.scratch.data;
            this.blockTimeUs = this.clusterTimecodeUs + scaleTimecodeToUs((bArr6[i16] & 255) | (bArr6[i15] << 8));
            b10 = this.scratch.data[i13];
            if ((b10 & 8) == i14) {
                i24 = i16;
            } else {
                i24 = i15;
            }
            if (track.type != i13) {
                i25 = i16;
            } else {
                i25 = i16;
            }
            if (i24 != 0) {
                i26 = Integer.MIN_VALUE;
            } else {
                i26 = i15;
            }
            this.blockFlags = i25 | i26;
            this.blockState = 2;
            this.blockSampleIndex = i15;
            i12 = 163;
        } else {
            i12 = 163;
        }
        if (i10 == i12) {
            while (true) {
                int i47 = this.blockSampleIndex;
                if (i47 >= this.blockSampleCount) {
                    this.blockState = 0;
                    return;
                }
                int iWriteSampleData = writeSampleData(extractorInput, track, this.blockSampleSizes[i47]);
                Track track2 = track;
                commitSampleToOutput(track2, this.blockTimeUs + ((long) ((this.blockSampleIndex * track.defaultSampleDurationNs) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)), this.blockFlags, iWriteSampleData, 0);
                this.blockSampleIndex++;
                track = track2;
            }
        } else {
            while (true) {
                int i48 = this.blockSampleIndex;
                if (i48 >= this.blockSampleCount) {
                    return;
                }
                int[] iArr3 = this.blockSampleSizes;
                iArr3[i48] = writeSampleData(extractorInput, track, iArr3[i48]);
                this.blockSampleIndex++;
            }
        }
    }

    public void endMasterElement(int i10) throws ParserException {
        if (i10 == 160) {
            if (this.blockState != 2) {
                return;
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.blockSampleCount; i12++) {
                i11 += this.blockSampleSizes[i12];
            }
            Track track = this.tracks.get(this.blockTrackNumber);
            int i13 = 0;
            while (i13 < this.blockSampleCount) {
                long j10 = this.blockTimeUs + ((long) ((track.defaultSampleDurationNs * i13) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
                int i14 = this.blockFlags;
                if (i13 == 0 && !this.blockHasReferenceBlock) {
                    i14 |= 1;
                }
                int i15 = this.blockSampleSizes[i13];
                int i16 = i11 - i15;
                commitSampleToOutput(track, j10, i14, i15, i16);
                i13++;
                i11 = i16;
            }
            this.blockState = 0;
            return;
        }
        if (i10 == 174) {
            if (isCodecSupported(this.currentTrack.codecId)) {
                Track track2 = this.currentTrack;
                track2.initializeOutput(this.extractorOutput, track2.number);
                SparseArray<Track> sparseArray = this.tracks;
                Track track3 = this.currentTrack;
                sparseArray.put(track3.number, track3);
            }
            this.currentTrack = null;
            return;
        }
        if (i10 == ID_SEEK) {
            int i17 = this.seekEntryId;
            if (i17 != -1) {
                long j11 = this.seekEntryPosition;
                if (j11 != -1) {
                    if (i17 == ID_CUES) {
                        this.cuesContentPosition = j11;
                        return;
                    }
                    return;
                }
            }
            throw new ParserException("Mandatory element SeekID or SeekPosition not found");
        }
        if (i10 == ID_CONTENT_ENCODING) {
            Track track4 = this.currentTrack;
            if (track4.hasContentEncryption) {
                if (track4.cryptoData == null) {
                    throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                }
                track4.drmInitData = new DrmInitData(new DrmInitData.SchemeData(C16311C.UUID_NIL, MimeTypes.VIDEO_WEBM, this.currentTrack.cryptoData.encryptionKey));
                return;
            }
            return;
        }
        if (i10 == ID_CONTENT_ENCODINGS) {
            Track track5 = this.currentTrack;
            if (track5.hasContentEncryption && track5.sampleStrippedBytes != null) {
                throw new ParserException("Combining encryption and compression is not supported");
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.timecodeScale == C16311C.TIME_UNSET) {
                this.timecodeScale = 1000000L;
            }
            long j12 = this.durationTimecode;
            if (j12 != C16311C.TIME_UNSET) {
                this.durationUs = scaleTimecodeToUs(j12);
                return;
            }
            return;
        }
        if (i10 == ID_TRACKS) {
            if (this.tracks.size() == 0) {
                throw new ParserException("No valid tracks were found");
            }
            this.extractorOutput.endTracks();
        } else if (i10 == ID_CUES && !this.sentSeekMap) {
            this.extractorOutput.seekMap(buildSeekMap());
            this.sentSeekMap = true;
        }
    }

    public void floatElement(int i10, double d10) throws ParserException {
        if (i10 == 181) {
            this.currentTrack.sampleRate = (int) d10;
            return;
        }
        if (i10 == ID_DURATION) {
            this.durationTimecode = (long) d10;
            return;
        }
        switch (i10) {
            case ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
                this.currentTrack.primaryRChromaticityX = (float) d10;
                break;
            case ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
                this.currentTrack.primaryRChromaticityY = (float) d10;
                break;
            case ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
                this.currentTrack.primaryGChromaticityX = (float) d10;
                break;
            case ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
                this.currentTrack.primaryGChromaticityY = (float) d10;
                break;
            case ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
                this.currentTrack.primaryBChromaticityX = (float) d10;
                break;
            case ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
                this.currentTrack.primaryBChromaticityY = (float) d10;
                break;
            case ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
                this.currentTrack.whitePointChromaticityX = (float) d10;
                break;
            case ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
                this.currentTrack.whitePointChromaticityY = (float) d10;
                break;
            case ID_LUMNINANCE_MAX /* 21977 */:
                this.currentTrack.maxMasteringLuminance = (float) d10;
                break;
            case ID_LUMNINANCE_MIN /* 21978 */:
                this.currentTrack.minMasteringLuminance = (float) d10;
                break;
            default:
                switch (i10) {
                    case ID_PROJECTION_POSE_YAW /* 30323 */:
                        this.currentTrack.projectionPoseYaw = (float) d10;
                        break;
                    case ID_PROJECTION_POSE_PITCH /* 30324 */:
                        this.currentTrack.projectionPosePitch = (float) d10;
                        break;
                    case ID_PROJECTION_POSE_ROLL /* 30325 */:
                        this.currentTrack.projectionPoseRoll = (float) d10;
                        break;
                }
                break;
        }
    }

    public int getElementType(int i10) {
        switch (i10) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
            case ID_DOC_TYPE_READ_VERSION /* 17029 */:
            case ID_EBML_READ_VERSION /* 17143 */:
            case ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
            case ID_CONTENT_ENCODING_ORDER /* 20529 */:
            case ID_CONTENT_ENCODING_SCOPE /* 20530 */:
            case ID_SEEK_POSITION /* 21420 */:
            case ID_STEREO_MODE /* 21432 */:
            case ID_DISPLAY_WIDTH /* 21680 */:
            case ID_DISPLAY_UNIT /* 21682 */:
            case ID_DISPLAY_HEIGHT /* 21690 */:
            case ID_FLAG_FORCED /* 21930 */:
            case ID_COLOUR_RANGE /* 21945 */:
            case ID_COLOUR_TRANSFER /* 21946 */:
            case ID_COLOUR_PRIMARIES /* 21947 */:
            case ID_MAX_CLL /* 21948 */:
            case ID_MAX_FALL /* 21949 */:
            case ID_MAX_BLOCK_ADDITION_ID /* 21998 */:
            case ID_CODEC_DELAY /* 22186 */:
            case ID_SEEK_PRE_ROLL /* 22203 */:
            case ID_AUDIO_BIT_DEPTH /* 25188 */:
            case ID_PROJECTION_TYPE /* 30321 */:
            case ID_DEFAULT_DURATION /* 2352003 */:
            case ID_TIMECODE_SCALE /* 2807729 */:
                return 2;
            case 134:
            case ID_DOC_TYPE /* 17026 */:
            case ID_NAME /* 21358 */:
            case ID_LANGUAGE /* 2274716 */:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS /* 18407 */:
            case ID_SEEK /* 19899 */:
            case ID_CONTENT_COMPRESSION /* 20532 */:
            case ID_CONTENT_ENCRYPTION /* 20533 */:
            case ID_COLOUR /* 21936 */:
            case ID_MASTERING_METADATA /* 21968 */:
            case ID_CONTENT_ENCODING /* 25152 */:
            case ID_CONTENT_ENCODINGS /* 28032 */:
            case ID_BLOCK_ADDITIONS /* 30113 */:
            case ID_PROJECTION /* 30320 */:
            case ID_SEEK_HEAD /* 290298740 */:
            case 357149030:
            case ID_TRACKS /* 374648427 */:
            case ID_SEGMENT /* 408125543 */:
            case ID_EBML /* 440786851 */:
            case ID_CUES /* 475249515 */:
            case ID_CLUSTER /* 524531317 */:
                return 1;
            case 161:
            case 163:
            case 165:
            case ID_CONTENT_COMPRESSION_SETTINGS /* 16981 */:
            case ID_CONTENT_ENCRYPTION_KEY_ID /* 18402 */:
            case ID_SEEK_ID /* 21419 */:
            case ID_CODEC_PRIVATE /* 25506 */:
            case ID_PROJECTION_PRIVATE /* 30322 */:
                return 4;
            case 181:
            case ID_DURATION /* 17545 */:
            case ID_PRIMARY_R_CHROMATICITY_X /* 21969 */:
            case ID_PRIMARY_R_CHROMATICITY_Y /* 21970 */:
            case ID_PRIMARY_G_CHROMATICITY_X /* 21971 */:
            case ID_PRIMARY_G_CHROMATICITY_Y /* 21972 */:
            case ID_PRIMARY_B_CHROMATICITY_X /* 21973 */:
            case ID_PRIMARY_B_CHROMATICITY_Y /* 21974 */:
            case ID_WHITE_POINT_CHROMATICITY_X /* 21975 */:
            case ID_WHITE_POINT_CHROMATICITY_Y /* 21976 */:
            case ID_LUMNINANCE_MAX /* 21977 */:
            case ID_LUMNINANCE_MIN /* 21978 */:
            case ID_PROJECTION_POSE_YAW /* 30323 */:
            case ID_PROJECTION_POSE_PITCH /* 30324 */:
            case ID_PROJECTION_POSE_ROLL /* 30325 */:
                return 5;
            default:
                return 0;
        }
    }

    public void handleBlockAdditionalData(Track track, int i10, ExtractorInput extractorInput, int i11) throws InterruptedException, IOException {
        if (i10 != 4 || !CODEC_ID_VP9.equals(track.codecId)) {
            extractorInput.skipFully(i11);
        } else {
            this.blockAdditionalData.reset(i11);
            extractorInput.readFully(this.blockAdditionalData.data, 0, i11);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = extractorOutput;
    }

    public void integerElement(int i10, long j10) throws ParserException {
        if (i10 == ID_CONTENT_ENCODING_ORDER) {
            if (j10 == 0) {
                return;
            }
            throw new ParserException("ContentEncodingOrder " + j10 + " not supported");
        }
        if (i10 == ID_CONTENT_ENCODING_SCOPE) {
            if (j10 == 1) {
                return;
            }
            throw new ParserException("ContentEncodingScope " + j10 + " not supported");
        }
        switch (i10) {
            case 131:
                this.currentTrack.type = (int) j10;
                return;
            case 136:
                this.currentTrack.flagDefault = j10 == 1;
                return;
            case 155:
                this.blockDurationUs = scaleTimecodeToUs(j10);
                return;
            case 159:
                this.currentTrack.channelCount = (int) j10;
                return;
            case 176:
                this.currentTrack.width = (int) j10;
                return;
            case 179:
                this.cueTimesUs.add(scaleTimecodeToUs(j10));
                return;
            case 186:
                this.currentTrack.height = (int) j10;
                return;
            case 215:
                this.currentTrack.number = (int) j10;
                return;
            case 231:
                this.clusterTimecodeUs = scaleTimecodeToUs(j10);
                return;
            case 238:
                this.blockAdditionalId = (int) j10;
                return;
            case 241:
                if (this.seenClusterPositionForCurrentCuePoint) {
                    return;
                }
                this.cueClusterPositions.add(j10);
                this.seenClusterPositionForCurrentCuePoint = true;
                return;
            case 251:
                this.blockHasReferenceBlock = true;
                return;
            case ID_CONTENT_COMPRESSION_ALGORITHM /* 16980 */:
                if (j10 == 3) {
                    return;
                }
                throw new ParserException("ContentCompAlgo " + j10 + " not supported");
            case ID_DOC_TYPE_READ_VERSION /* 17029 */:
                if (j10 < 1 || j10 > 2) {
                    throw new ParserException("DocTypeReadVersion " + j10 + " not supported");
                }
                return;
            case ID_EBML_READ_VERSION /* 17143 */:
                if (j10 == 1) {
                    return;
                }
                throw new ParserException("EBMLReadVersion " + j10 + " not supported");
            case ID_CONTENT_ENCRYPTION_ALGORITHM /* 18401 */:
                if (j10 == 5) {
                    return;
                }
                throw new ParserException("ContentEncAlgo " + j10 + " not supported");
            case ID_CONTENT_ENCRYPTION_AES_SETTINGS_CIPHER_MODE /* 18408 */:
                if (j10 == 1) {
                    return;
                }
                throw new ParserException("AESSettingsCipherMode " + j10 + " not supported");
            case ID_SEEK_POSITION /* 21420 */:
                this.seekEntryPosition = j10 + this.segmentContentPosition;
                return;
            case ID_STEREO_MODE /* 21432 */:
                int i11 = (int) j10;
                if (i11 == 0) {
                    this.currentTrack.stereoMode = 0;
                    return;
                }
                if (i11 == 1) {
                    this.currentTrack.stereoMode = 2;
                    return;
                } else if (i11 == 3) {
                    this.currentTrack.stereoMode = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.currentTrack.stereoMode = 3;
                    return;
                }
            case ID_DISPLAY_WIDTH /* 21680 */:
                this.currentTrack.displayWidth = (int) j10;
                return;
            case ID_DISPLAY_UNIT /* 21682 */:
                this.currentTrack.displayUnit = (int) j10;
                return;
            case ID_DISPLAY_HEIGHT /* 21690 */:
                this.currentTrack.displayHeight = (int) j10;
                return;
            case ID_FLAG_FORCED /* 21930 */:
                this.currentTrack.flagForced = j10 == 1;
                return;
            case ID_MAX_BLOCK_ADDITION_ID /* 21998 */:
                this.currentTrack.maxBlockAdditionId = (int) j10;
                return;
            case ID_CODEC_DELAY /* 22186 */:
                this.currentTrack.codecDelayNs = j10;
                return;
            case ID_SEEK_PRE_ROLL /* 22203 */:
                this.currentTrack.seekPreRollNs = j10;
                return;
            case ID_AUDIO_BIT_DEPTH /* 25188 */:
                this.currentTrack.audioBitDepth = (int) j10;
                return;
            case ID_PROJECTION_TYPE /* 30321 */:
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.currentTrack.projectionType = 0;
                    return;
                }
                if (i12 == 1) {
                    this.currentTrack.projectionType = 1;
                    return;
                } else if (i12 == 2) {
                    this.currentTrack.projectionType = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.currentTrack.projectionType = 3;
                    return;
                }
            case ID_DEFAULT_DURATION /* 2352003 */:
                this.currentTrack.defaultSampleDurationNs = (int) j10;
                return;
            case ID_TIMECODE_SCALE /* 2807729 */:
                this.timecodeScale = j10;
                return;
            default:
                switch (i10) {
                    case ID_COLOUR_RANGE /* 21945 */:
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.currentTrack.colorRange = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.currentTrack.colorRange = 1;
                            return;
                        }
                    case ID_COLOUR_TRANSFER /* 21946 */:
                        int i14 = (int) j10;
                        if (i14 != 1) {
                            if (i14 == 16) {
                                this.currentTrack.colorTransfer = 6;
                                return;
                            } else if (i14 == 18) {
                                this.currentTrack.colorTransfer = 7;
                                return;
                            } else if (i14 != 6 && i14 != 7) {
                                return;
                            }
                        }
                        this.currentTrack.colorTransfer = 3;
                        return;
                    case ID_COLOUR_PRIMARIES /* 21947 */:
                        Track track = this.currentTrack;
                        track.hasColorInfo = true;
                        int i15 = (int) j10;
                        if (i15 == 1) {
                            track.colorSpace = 1;
                            return;
                        }
                        if (i15 == 9) {
                            track.colorSpace = 6;
                            return;
                        } else {
                            if (i15 == 4 || i15 == 5 || i15 == 6 || i15 == 7) {
                                track.colorSpace = 2;
                                return;
                            }
                            return;
                        }
                    case ID_MAX_CLL /* 21948 */:
                        this.currentTrack.maxContentLuminance = (int) j10;
                        return;
                    case ID_MAX_FALL /* 21949 */:
                        this.currentTrack.maxFrameAverageLuminance = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    public boolean isLevel1Element(int i10) {
        return i10 == 357149030 || i10 == ID_CLUSTER || i10 == ID_CUES || i10 == ID_TRACKS;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws InterruptedException, IOException {
        this.haveOutputSample = false;
        boolean z10 = true;
        while (z10 && !this.haveOutputSample) {
            z10 = this.reader.read(extractorInput);
            if (z10 && maybeSeekForCues(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (z10) {
            return 0;
        }
        for (int i10 = 0; i10 < this.tracks.size(); i10++) {
            this.tracks.valueAt(i10).outputPendingSampleMetadata();
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j10, long j11) {
        this.clusterTimecodeUs = C16311C.TIME_UNSET;
        this.blockState = 0;
        this.reader.reset();
        this.varintReader.reset();
        resetWriteSampleData();
        for (int i10 = 0; i10 < this.tracks.size(); i10++) {
            this.tracks.valueAt(i10).reset();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) throws InterruptedException, IOException {
        return new Sniffer().sniff(extractorInput);
    }

    public void startMasterElement(int i10, long j10, long j11) throws ParserException {
        if (i10 == 160) {
            this.blockHasReferenceBlock = false;
            return;
        }
        if (i10 == 174) {
            this.currentTrack = new Track();
            return;
        }
        if (i10 == 187) {
            this.seenClusterPositionForCurrentCuePoint = false;
            return;
        }
        if (i10 == ID_SEEK) {
            this.seekEntryId = -1;
            this.seekEntryPosition = -1L;
            return;
        }
        if (i10 == ID_CONTENT_ENCRYPTION) {
            this.currentTrack.hasContentEncryption = true;
            return;
        }
        if (i10 == ID_MASTERING_METADATA) {
            this.currentTrack.hasColorInfo = true;
            return;
        }
        if (i10 == ID_SEGMENT) {
            long j12 = this.segmentContentPosition;
            if (j12 != -1 && j12 != j10) {
                throw new ParserException("Multiple Segment elements not supported");
            }
            this.segmentContentPosition = j10;
            this.segmentContentSize = j11;
            return;
        }
        if (i10 == ID_CUES) {
            this.cueTimesUs = new LongArray();
            this.cueClusterPositions = new LongArray();
        } else if (i10 == ID_CLUSTER && !this.sentSeekMap) {
            if (this.seekForCuesEnabled && this.cuesContentPosition != -1) {
                this.seekForCues = true;
            } else {
                this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs));
                this.sentSeekMap = true;
            }
        }
    }

    public void stringElement(int i10, String str) throws ParserException {
        if (i10 == 134) {
            this.currentTrack.codecId = str;
            return;
        }
        if (i10 == ID_DOC_TYPE) {
            if (!DOC_TYPE_WEBM.equals(str) && !DOC_TYPE_MATROSKA.equals(str)) {
                throw new ParserException(C1364j.m2297c("DocType ", str, " not supported"));
            }
        } else if (i10 == ID_NAME) {
            this.currentTrack.name = str;
        } else {
            if (i10 != ID_LANGUAGE) {
                return;
            }
            this.currentTrack.language = str;
        }
    }

    public MatroskaExtractor(int i10) {
        this(new DefaultEbmlReader(), i10);
    }

    public MatroskaExtractor(EbmlReader ebmlReader, int i10) {
        this.segmentContentPosition = -1L;
        this.timecodeScale = C16311C.TIME_UNSET;
        this.durationTimecode = C16311C.TIME_UNSET;
        this.durationUs = C16311C.TIME_UNSET;
        this.cuesContentPosition = -1L;
        this.seekPositionAfterBuildingCues = -1L;
        this.clusterTimecodeUs = C16311C.TIME_UNSET;
        this.reader = ebmlReader;
        ebmlReader.init(new InnerEbmlProcessor());
        this.seekForCuesEnabled = (i10 & 1) == 0;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray<>();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subtitleSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
        this.blockAdditionalData = new ParsableByteArray();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final void release() {
    }
}
