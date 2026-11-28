package com.google.android.exoplayer2.extractor.mkv;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MatroskaExtractor implements com.google.android.exoplayer2.extractor.Extractor {
    private static final int BLOCK_ADDITIONAL_ID_VP9_ITU_T_35 = 4;
    private static final int BLOCK_STATE_DATA = 2;
    private static final int BLOCK_STATE_HEADER = 1;
    private static final int BLOCK_STATE_START = 0;
    private static final java.lang.String CODEC_ID_AAC = "A_AAC";
    private static final java.lang.String CODEC_ID_AC3 = "A_AC3";
    private static final java.lang.String CODEC_ID_ACM = "A_MS/ACM";
    private static final java.lang.String CODEC_ID_ASS = "S_TEXT/ASS";
    private static final java.lang.String CODEC_ID_AV1 = "V_AV1";
    private static final java.lang.String CODEC_ID_DTS = "A_DTS";
    private static final java.lang.String CODEC_ID_DTS_EXPRESS = "A_DTS/EXPRESS";
    private static final java.lang.String CODEC_ID_DTS_LOSSLESS = "A_DTS/LOSSLESS";
    private static final java.lang.String CODEC_ID_DVBSUB = "S_DVBSUB";
    private static final java.lang.String CODEC_ID_E_AC3 = "A_EAC3";
    private static final java.lang.String CODEC_ID_FLAC = "A_FLAC";
    private static final java.lang.String CODEC_ID_FOURCC = "V_MS/VFW/FOURCC";
    private static final java.lang.String CODEC_ID_H264 = "V_MPEG4/ISO/AVC";
    private static final java.lang.String CODEC_ID_H265 = "V_MPEGH/ISO/HEVC";
    private static final java.lang.String CODEC_ID_MP2 = "A_MPEG/L2";
    private static final java.lang.String CODEC_ID_MP3 = "A_MPEG/L3";
    private static final java.lang.String CODEC_ID_MPEG2 = "V_MPEG2";
    private static final java.lang.String CODEC_ID_MPEG4_AP = "V_MPEG4/ISO/AP";
    private static final java.lang.String CODEC_ID_MPEG4_ASP = "V_MPEG4/ISO/ASP";
    private static final java.lang.String CODEC_ID_MPEG4_SP = "V_MPEG4/ISO/SP";
    private static final java.lang.String CODEC_ID_OPUS = "A_OPUS";
    private static final java.lang.String CODEC_ID_PCM_INT_LIT = "A_PCM/INT/LIT";
    private static final java.lang.String CODEC_ID_PGS = "S_HDMV/PGS";
    private static final java.lang.String CODEC_ID_SUBRIP = "S_TEXT/UTF8";
    private static final java.lang.String CODEC_ID_THEORA = "V_THEORA";
    private static final java.lang.String CODEC_ID_TRUEHD = "A_TRUEHD";
    private static final java.lang.String CODEC_ID_VOBSUB = "S_VOBSUB";
    private static final java.lang.String CODEC_ID_VORBIS = "A_VORBIS";
    private static final java.lang.String CODEC_ID_VP8 = "V_VP8";
    private static final java.lang.String CODEC_ID_VP9 = "V_VP9";
    private static final java.lang.String DOC_TYPE_MATROSKA = "matroska";
    private static final java.lang.String DOC_TYPE_WEBM = "webm";
    private static final int ENCRYPTION_IV_SIZE = 8;
    public static final com.google.android.exoplayer2.extractor.ExtractorsFactory FACTORY = null;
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
    private static final byte[] SSA_DIALOGUE_FORMAT = null;
    private static final byte[] SSA_PREFIX = null;
    private static final int SSA_PREFIX_END_TIMECODE_OFFSET = 21;
    private static final java.lang.String SSA_TIMECODE_FORMAT = "%01d:%02d:%02d:%02d";
    private static final long SSA_TIMECODE_LAST_VALUE_SCALING_FACTOR = 10000;
    private static final byte[] SUBRIP_PREFIX = null;
    private static final int SUBRIP_PREFIX_END_TIMECODE_OFFSET = 19;
    private static final java.lang.String SUBRIP_TIMECODE_FORMAT = "%02d:%02d:%02d,%03d";
    private static final long SUBRIP_TIMECODE_LAST_VALUE_SCALING_FACTOR = 1000;
    private static final java.lang.String TAG = "MatroskaExtractor";
    private static final int TRACK_TYPE_AUDIO = 2;
    private static final int UNSET_ENTRY_ID = -1;
    private static final int VORBIS_MAX_INPUT_SIZE = 8192;
    private static final int WAVE_FORMAT_EXTENSIBLE = 65534;
    private static final int WAVE_FORMAT_PCM = 1;
    private static final int WAVE_FORMAT_SIZE = 18;
    private static final java.util.UUID WAVE_SUBFORMAT_PCM = null;
    private final com.google.android.exoplayer2.util.ParsableByteArray blockAdditionalData;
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
    private com.google.android.exoplayer2.util.LongArray cueClusterPositions;
    private com.google.android.exoplayer2.util.LongArray cueTimesUs;
    private long cuesContentPosition;
    private com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track currentTrack;
    private long durationTimecode;
    private long durationUs;
    private final com.google.android.exoplayer2.util.ParsableByteArray encryptionInitializationVector;
    private final com.google.android.exoplayer2.util.ParsableByteArray encryptionSubsampleData;
    private java.nio.ByteBuffer encryptionSubsampleDataBuffer;
    private com.google.android.exoplayer2.extractor.ExtractorOutput extractorOutput;
    private boolean haveOutputSample;
    private final com.google.android.exoplayer2.util.ParsableByteArray nalLength;
    private final com.google.android.exoplayer2.util.ParsableByteArray nalStartCode;
    private final com.google.android.exoplayer2.extractor.mkv.EbmlReader reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final com.google.android.exoplayer2.util.ParsableByteArray sampleStrippedBytes;
    private final com.google.android.exoplayer2.util.ParsableByteArray scratch;
    private int seekEntryId;
    private final com.google.android.exoplayer2.util.ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition;
    private long segmentContentSize;
    private boolean sentSeekMap;
    private final com.google.android.exoplayer2.util.ParsableByteArray subtitleSample;
    private long timecodeScale;
    private final android.util.SparseArray<com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track> tracks;
    private final com.google.android.exoplayer2.extractor.mkv.VarintReader varintReader;
    private final com.google.android.exoplayer2.util.ParsableByteArray vorbisNumPageSamples;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class InnerEbmlProcessor implements com.google.android.exoplayer2.extractor.mkv.EbmlProcessor {
        final /* synthetic */ com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor this$0;

        private InnerEbmlProcessor(com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ InnerEbmlProcessor(com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r1, com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.AnonymousClass1 r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void binaryElement(int r1, int r2, com.google.android.exoplayer2.extractor.ExtractorInput r3) throws java.io.IOException, java.lang.InterruptedException {
                r0 = this;
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r0 = r0.this$0
                r0.binaryElement(r1, r2, r3)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void endMasterElement(int r1) throws com.google.android.exoplayer2.ParserException {
                r0 = this;
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r0 = r0.this$0
                r0.endMasterElement(r1)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void floatElement(int r1, double r2) throws com.google.android.exoplayer2.ParserException {
                r0 = this;
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r0 = r0.this$0
                r0.floatElement(r1, r2)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public int getElementType(int r1) {
                r0 = this;
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r0 = r0.this$0
                int r0 = r0.getElementType(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void integerElement(int r1, long r2) throws com.google.android.exoplayer2.ParserException {
                r0 = this;
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r0 = r0.this$0
                r0.integerElement(r1, r2)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public boolean isLevel1Element(int r1) {
                r0 = this;
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r0 = r0.this$0
                boolean r0 = r0.isLevel1Element(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void startMasterElement(int r1, long r2, long r4) throws com.google.android.exoplayer2.ParserException {
                r0 = this;
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r0 = r0.this$0
                r0.startMasterElement(r1, r2, r4)
                return
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.EbmlProcessor
        public void stringElement(int r1, java.lang.String r2) throws com.google.android.exoplayer2.ParserException {
                r0 = this;
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r0 = r0.this$0
                r0.stringElement(r1, r2)
                return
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
        public java.lang.String codecId;
        public byte[] codecPrivate;
        public int colorRange;
        public int colorSpace;
        public int colorTransfer;
        public com.google.android.exoplayer2.extractor.TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public int displayHeight;
        public int displayUnit;
        public int displayWidth;
        public com.google.android.exoplayer2.drm.DrmInitData drmInitData;
        public boolean flagDefault;
        public boolean flagForced;
        public boolean hasColorInfo;
        public boolean hasContentEncryption;
        public int height;
        private java.lang.String language;
        public int maxBlockAdditionId;
        public int maxContentLuminance;
        public int maxFrameAverageLuminance;
        public float maxMasteringLuminance;
        public float minMasteringLuminance;
        public int nalUnitLengthFieldLength;
        public java.lang.String name;
        public int number;
        public com.google.android.exoplayer2.extractor.TrackOutput output;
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
        public com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public float whitePointChromaticityX;
        public float whitePointChromaticityY;
        public int width;

        private Track() {
                r4 = this;
                r4.<init>()
                r0 = -1
                r4.width = r0
                r4.height = r0
                r4.displayWidth = r0
                r4.displayHeight = r0
                r1 = 0
                r4.displayUnit = r1
                r4.projectionType = r0
                r2 = 0
                r4.projectionPoseYaw = r2
                r4.projectionPosePitch = r2
                r4.projectionPoseRoll = r2
                r2 = 0
                r4.projectionData = r2
                r4.stereoMode = r0
                r4.hasColorInfo = r1
                r4.colorSpace = r0
                r4.colorTransfer = r0
                r4.colorRange = r0
                r1 = 1000(0x3e8, float:1.401E-42)
                r4.maxContentLuminance = r1
                r1 = 200(0xc8, float:2.8E-43)
                r4.maxFrameAverageLuminance = r1
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                r4.primaryRChromaticityX = r1
                r4.primaryRChromaticityY = r1
                r4.primaryGChromaticityX = r1
                r4.primaryGChromaticityY = r1
                r4.primaryBChromaticityX = r1
                r4.primaryBChromaticityY = r1
                r4.whitePointChromaticityX = r1
                r4.whitePointChromaticityY = r1
                r4.maxMasteringLuminance = r1
                r4.minMasteringLuminance = r1
                r1 = 1
                r4.channelCount = r1
                r4.audioBitDepth = r0
                r0 = 8000(0x1f40, float:1.121E-41)
                r4.sampleRate = r0
                r2 = 0
                r4.codecDelayNs = r2
                r4.seekPreRollNs = r2
                r4.flagDefault = r1
                java.lang.String r0 = "eng"
                r4.language = r0
                return
        }

        public /* synthetic */ Track(com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ java.lang.String access$202(com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track r0, java.lang.String r1) {
                r0.language = r1
                return r1
        }

        private byte[] getHdrStaticInfo() {
                r5 = this;
                float r0 = r5.primaryRChromaticityX
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Lbb
                float r0 = r5.primaryRChromaticityY
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Lbb
                float r0 = r5.primaryGChromaticityX
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Lbb
                float r0 = r5.primaryGChromaticityY
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Lbb
                float r0 = r5.primaryBChromaticityX
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Lbb
                float r0 = r5.primaryBChromaticityY
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Lbb
                float r0 = r5.whitePointChromaticityX
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Lbb
                float r0 = r5.whitePointChromaticityY
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Lbb
                float r0 = r5.maxMasteringLuminance
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Lbb
                float r0 = r5.minMasteringLuminance
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L3f
                goto Lbb
            L3f:
                r0 = 25
                byte[] r0 = new byte[r0]
                java.nio.ByteBuffer r1 = java.nio.ByteBuffer.wrap(r0)
                java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
                java.nio.ByteBuffer r1 = r1.order(r2)
                r2 = 0
                r1.put(r2)
                float r2 = r5.primaryRChromaticityX
                r3 = 1195593728(0x47435000, float:50000.0)
                float r2 = r2 * r3
                r4 = 1056964608(0x3f000000, float:0.5)
                float r2 = r2 + r4
                int r2 = (int) r2
                short r2 = (short) r2
                r1.putShort(r2)
                float r2 = r5.primaryRChromaticityY
                float r2 = r2 * r3
                float r2 = r2 + r4
                int r2 = (int) r2
                short r2 = (short) r2
                r1.putShort(r2)
                float r2 = r5.primaryGChromaticityX
                float r2 = r2 * r3
                float r2 = r2 + r4
                int r2 = (int) r2
                short r2 = (short) r2
                r1.putShort(r2)
                float r2 = r5.primaryGChromaticityY
                float r2 = r2 * r3
                float r2 = r2 + r4
                int r2 = (int) r2
                short r2 = (short) r2
                r1.putShort(r2)
                float r2 = r5.primaryBChromaticityX
                float r2 = r2 * r3
                float r2 = r2 + r4
                int r2 = (int) r2
                short r2 = (short) r2
                r1.putShort(r2)
                float r2 = r5.primaryBChromaticityY
                float r2 = r2 * r3
                float r2 = r2 + r4
                int r2 = (int) r2
                short r2 = (short) r2
                r1.putShort(r2)
                float r2 = r5.whitePointChromaticityX
                float r2 = r2 * r3
                float r2 = r2 + r4
                int r2 = (int) r2
                short r2 = (short) r2
                r1.putShort(r2)
                float r2 = r5.whitePointChromaticityY
                float r2 = r2 * r3
                float r2 = r2 + r4
                int r2 = (int) r2
                short r2 = (short) r2
                r1.putShort(r2)
                float r2 = r5.maxMasteringLuminance
                float r2 = r2 + r4
                int r2 = (int) r2
                short r2 = (short) r2
                r1.putShort(r2)
                float r2 = r5.minMasteringLuminance
                float r2 = r2 + r4
                int r2 = (int) r2
                short r2 = (short) r2
                r1.putShort(r2)
                int r2 = r5.maxContentLuminance
                short r2 = (short) r2
                r1.putShort(r2)
                int r5 = r5.maxFrameAverageLuminance
                short r5 = (short) r5
                r1.putShort(r5)
                return r0
            Lbb:
                r5 = 0
                return r5
        }

        private static android.util.Pair<java.lang.String, java.util.List<byte[]>> parseFourCcPrivate(com.google.android.exoplayer2.util.ParsableByteArray r6) throws com.google.android.exoplayer2.ParserException {
                r0 = 16
                r6.skipBytes(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                long r0 = r6.readLittleEndianUnsignedInt()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                r2 = 1482049860(0x58564944, double:7.322299212E-315)
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r3 = 0
                if (r2 != 0) goto L19
                android.util.Pair r6 = new android.util.Pair     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                java.lang.String r0 = "video/divx"
                r6.<init>(r0, r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                return r6
            L19:
                r4 = 859189832(0x33363248, double:4.244961792E-315)
                int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r2 != 0) goto L28
                android.util.Pair r6 = new android.util.Pair     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                java.lang.String r0 = "video/3gpp"
                r6.<init>(r0, r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                return r6
            L28:
                r4 = 826496599(0x31435657, double:4.08343576E-315)
                int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r0 != 0) goto L71
                int r0 = r6.getPosition()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                int r0 = r0 + 20
                byte[] r6 = r6.data     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
            L37:
                int r1 = r6.length     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                int r1 = r1 + (-4)
                if (r0 >= r1) goto L69
                r1 = r6[r0]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                if (r1 != 0) goto L66
                int r1 = r0 + 1
                r1 = r6[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                if (r1 != 0) goto L66
                int r1 = r0 + 2
                r1 = r6[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                r2 = 1
                if (r1 != r2) goto L66
                int r1 = r0 + 3
                r1 = r6[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                r2 = 15
                if (r1 != r2) goto L66
                int r1 = r6.length     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                byte[] r6 = java.util.Arrays.copyOfRange(r6, r0, r1)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                android.util.Pair r0 = new android.util.Pair     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                java.lang.String r1 = "video/wvc1"
                java.util.List r6 = java.util.Collections.singletonList(r6)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                r0.<init>(r1, r6)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                return r0
            L66:
                int r0 = r0 + 1
                goto L37
            L69:
                com.google.android.exoplayer2.ParserException r6 = new com.google.android.exoplayer2.ParserException     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                java.lang.String r0 = "Failed to find FourCC VC1 initialization data"
                r6.<init>(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
                throw r6     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L80
            L71:
                java.lang.String r6 = "MatroskaExtractor"
                java.lang.String r0 = "Unknown FourCC. Setting mimeType to video/x-unknown"
                com.google.android.exoplayer2.util.Log.w(r6, r0)
                android.util.Pair r6 = new android.util.Pair
                java.lang.String r0 = "video/x-unknown"
                r6.<init>(r0, r3)
                return r6
            L80:
                com.google.android.exoplayer2.ParserException r6 = new com.google.android.exoplayer2.ParserException
                java.lang.String r0 = "Error parsing FourCC private data"
                r6.<init>(r0)
                throw r6
        }

        private static boolean parseMsAcmCodecPrivate(com.google.android.exoplayer2.util.ParsableByteArray r8) throws com.google.android.exoplayer2.ParserException {
                int r0 = r8.readLittleEndianUnsignedShort()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L35
                r1 = 1
                if (r0 != r1) goto L8
                return r1
            L8:
                r2 = 65534(0xfffe, float:9.1833E-41)
                r3 = 0
                if (r0 != r2) goto L34
                r0 = 24
                r8.setPosition(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L35
                long r4 = r8.readLong()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L35
                java.util.UUID r0 = com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.access$400()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L35
                long r6 = r0.getMostSignificantBits()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L35
                int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r0 != 0) goto L34
                long r4 = r8.readLong()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L35
                java.util.UUID r8 = com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.access$400()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L35
                long r6 = r8.getLeastSignificantBits()     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L35
                int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r8 != 0) goto L34
                return r1
            L34:
                return r3
            L35:
                com.google.android.exoplayer2.ParserException r8 = new com.google.android.exoplayer2.ParserException
                java.lang.String r0 = "Error parsing MS/ACM codec private"
                r8.<init>(r0)
                throw r8
        }

        private static java.util.List<byte[]> parseVorbisCodecPrivate(byte[] r9) throws com.google.android.exoplayer2.ParserException {
                java.lang.String r0 = "Error parsing vorbis codec private"
                r1 = 0
                r2 = r9[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r3 = 2
                if (r2 != r3) goto L5f
                r2 = 1
                r5 = r1
                r4 = r2
            Lb:
                r6 = r9[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r7 = -1
                if (r6 != r7) goto L15
                int r5 = r5 + 255
                int r4 = r4 + 1
                goto Lb
            L15:
                int r4 = r4 + r2
                int r5 = r5 + r6
                r6 = r1
            L18:
                r8 = r9[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                if (r8 != r7) goto L21
                int r6 = r6 + 255
                int r4 = r4 + 1
                goto L18
            L21:
                int r4 = r4 + r2
                int r6 = r6 + r8
                r7 = r9[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                if (r7 != r2) goto L59
                byte[] r2 = new byte[r5]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                java.lang.System.arraycopy(r9, r4, r2, r1, r5)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                int r4 = r4 + r5
                r5 = r9[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r7 = 3
                if (r5 != r7) goto L53
                int r4 = r4 + r6
                r5 = r9[r4]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r6 = 5
                if (r5 != r6) goto L4d
                int r5 = r9.length     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                int r5 = r5 - r4
                byte[] r5 = new byte[r5]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                int r6 = r9.length     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                int r6 = r6 - r4
                java.lang.System.arraycopy(r9, r4, r5, r1, r6)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r9.<init>(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r9.add(r2)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r9.add(r5)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                return r9
            L4d:
                com.google.android.exoplayer2.ParserException r9 = new com.google.android.exoplayer2.ParserException     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r9.<init>(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                throw r9     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
            L53:
                com.google.android.exoplayer2.ParserException r9 = new com.google.android.exoplayer2.ParserException     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r9.<init>(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                throw r9     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
            L59:
                com.google.android.exoplayer2.ParserException r9 = new com.google.android.exoplayer2.ParserException     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r9.<init>(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                throw r9     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
            L5f:
                com.google.android.exoplayer2.ParserException r9 = new com.google.android.exoplayer2.ParserException     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                r9.<init>(r0)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
                throw r9     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L65
            L65:
                com.google.android.exoplayer2.ParserException r9 = new com.google.android.exoplayer2.ParserException
                r9.<init>(r0)
                throw r9
        }

        public void initializeOutput(com.google.android.exoplayer2.extractor.ExtractorOutput r46, int r47) throws com.google.android.exoplayer2.ParserException {
                r45 = this;
                r0 = r45
                r2 = 4
                java.lang.String r3 = r0.codecId
                r3.getClass()
                java.lang.String r6 = "application/dvbsubs"
                java.lang.String r7 = "application/vobsub"
                java.lang.String r8 = "application/pgs"
                java.lang.String r9 = ". Setting mimeType to audio/x-unknown"
                java.lang.String r10 = "Unsupported PCM bit depth: "
                java.lang.String r11 = "audio/raw"
                java.lang.String r12 = "text/x-ssa"
                java.lang.String r13 = "application/x-subrip"
                java.lang.String r14 = "MatroskaExtractor"
                java.lang.String r15 = "audio/x-unknown"
                r16 = 8
                r17 = 0
                r4 = 3
                r18 = 1
                r5 = -1
                r19 = 0
                int r20 = r3.hashCode()
                switch(r20) {
                    case -2095576542: goto L1f1;
                    case -2095575984: goto L1e3;
                    case -1985379776: goto L1d5;
                    case -1784763192: goto L1c8;
                    case -1730367663: goto L1bb;
                    case -1482641358: goto L1ae;
                    case -1482641357: goto L1a1;
                    case -1373388978: goto L192;
                    case -933872740: goto L182;
                    case -538363189: goto L172;
                    case -538363109: goto L162;
                    case -425012669: goto L152;
                    case -356037306: goto L142;
                    case 62923557: goto L132;
                    case 62923603: goto L122;
                    case 62927045: goto L112;
                    case 82318131: goto L102;
                    case 82338133: goto Lf2;
                    case 82338134: goto Le2;
                    case 99146302: goto Ld2;
                    case 444813526: goto Lc2;
                    case 542569478: goto Lb2;
                    case 725957860: goto La2;
                    case 738597099: goto L92;
                    case 855502857: goto L82;
                    case 1422270023: goto L72;
                    case 1809237540: goto L62;
                    case 1950749482: goto L52;
                    case 1950789798: goto L42;
                    case 1951062397: goto L32;
                    default: goto L2d;
                }
            L2d:
                r1 = r5
                r20 = 2
                goto L1ff
            L32:
                r20 = 2
                java.lang.String r1 = "A_OPUS"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L3e
                goto L1fb
            L3e:
                r1 = 29
                goto L1ff
            L42:
                r20 = 2
                java.lang.String r1 = "A_FLAC"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L4e
                goto L1fb
            L4e:
                r1 = 28
                goto L1ff
            L52:
                r20 = 2
                java.lang.String r1 = "A_EAC3"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L5e
                goto L1fb
            L5e:
                r1 = 27
                goto L1ff
            L62:
                r20 = 2
                java.lang.String r1 = "V_MPEG2"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L6e
                goto L1fb
            L6e:
                r1 = 26
                goto L1ff
            L72:
                r20 = 2
                java.lang.String r1 = "S_TEXT/UTF8"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L7e
                goto L1fb
            L7e:
                r1 = 25
                goto L1ff
            L82:
                r20 = 2
                java.lang.String r1 = "V_MPEGH/ISO/HEVC"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L8e
                goto L1fb
            L8e:
                r1 = 24
                goto L1ff
            L92:
                r20 = 2
                java.lang.String r1 = "S_TEXT/ASS"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L9e
                goto L1fb
            L9e:
                r1 = 23
                goto L1ff
            La2:
                r20 = 2
                java.lang.String r1 = "A_PCM/INT/LIT"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto Lae
                goto L1fb
            Lae:
                r1 = 22
                goto L1ff
            Lb2:
                r20 = 2
                java.lang.String r1 = "A_DTS/EXPRESS"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto Lbe
                goto L1fb
            Lbe:
                r1 = 21
                goto L1ff
            Lc2:
                r20 = 2
                java.lang.String r1 = "V_THEORA"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto Lce
                goto L1fb
            Lce:
                r1 = 20
                goto L1ff
            Ld2:
                r20 = 2
                java.lang.String r1 = "S_HDMV/PGS"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto Lde
                goto L1fb
            Lde:
                r1 = 19
                goto L1ff
            Le2:
                r20 = 2
                java.lang.String r1 = "V_VP9"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto Lee
                goto L1fb
            Lee:
                r1 = 18
                goto L1ff
            Lf2:
                r20 = 2
                java.lang.String r1 = "V_VP8"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto Lfe
                goto L1fb
            Lfe:
                r1 = 17
                goto L1ff
            L102:
                r20 = 2
                java.lang.String r1 = "V_AV1"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L10e
                goto L1fb
            L10e:
                r1 = 16
                goto L1ff
            L112:
                r20 = 2
                java.lang.String r1 = "A_DTS"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L11e
                goto L1fb
            L11e:
                r1 = 15
                goto L1ff
            L122:
                r20 = 2
                java.lang.String r1 = "A_AC3"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L12e
                goto L1fb
            L12e:
                r1 = 14
                goto L1ff
            L132:
                r20 = 2
                java.lang.String r1 = "A_AAC"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L13e
                goto L1fb
            L13e:
                r1 = 13
                goto L1ff
            L142:
                r20 = 2
                java.lang.String r1 = "A_DTS/LOSSLESS"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L14e
                goto L1fb
            L14e:
                r1 = 12
                goto L1ff
            L152:
                r20 = 2
                java.lang.String r1 = "S_VOBSUB"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L15e
                goto L1fb
            L15e:
                r1 = 11
                goto L1ff
            L162:
                r20 = 2
                java.lang.String r1 = "V_MPEG4/ISO/AVC"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L16e
                goto L1fb
            L16e:
                r1 = 10
                goto L1ff
            L172:
                r20 = 2
                java.lang.String r1 = "V_MPEG4/ISO/ASP"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L17e
                goto L1fb
            L17e:
                r1 = 9
                goto L1ff
            L182:
                r20 = 2
                java.lang.String r1 = "S_DVBSUB"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L18e
                goto L1fb
            L18e:
                r1 = r16
                goto L1ff
            L192:
                r20 = 2
                java.lang.String r1 = "V_MS/VFW/FOURCC"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L19e
                goto L1fb
            L19e:
                r1 = 7
                goto L1ff
            L1a1:
                r20 = 2
                java.lang.String r1 = "A_MPEG/L3"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L1ac
                goto L1fb
            L1ac:
                r1 = 6
                goto L1ff
            L1ae:
                r20 = 2
                java.lang.String r1 = "A_MPEG/L2"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L1b9
                goto L1fb
            L1b9:
                r1 = 5
                goto L1ff
            L1bb:
                r20 = 2
                java.lang.String r1 = "A_VORBIS"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L1c6
                goto L1fb
            L1c6:
                r1 = r2
                goto L1ff
            L1c8:
                r20 = 2
                java.lang.String r1 = "A_TRUEHD"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L1d3
                goto L1fb
            L1d3:
                r1 = r4
                goto L1ff
            L1d5:
                r20 = 2
                java.lang.String r1 = "A_MS/ACM"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L1e0
                goto L1fb
            L1e0:
                r1 = r20
                goto L1ff
            L1e3:
                r20 = 2
                java.lang.String r1 = "V_MPEG4/ISO/SP"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L1ee
                goto L1fb
            L1ee:
                r1 = r18
                goto L1ff
            L1f1:
                r20 = 2
                java.lang.String r1 = "V_MPEG4/ISO/AP"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L1fd
            L1fb:
                r1 = r5
                goto L1ff
            L1fd:
                r1 = r17
            L1ff:
                switch(r1) {
                    case 0: goto L391;
                    case 1: goto L391;
                    case 2: goto L35f;
                    case 3: goto L354;
                    case 4: goto L348;
                    case 5: goto L345;
                    case 6: goto L33a;
                    case 7: goto L324;
                    case 8: goto L302;
                    case 9: goto L391;
                    case 10: goto L2ee;
                    case 11: goto L2de;
                    case 12: goto L2db;
                    case 13: goto L2d1;
                    case 14: goto L2ce;
                    case 15: goto L2cb;
                    case 16: goto L2c8;
                    case 17: goto L2c5;
                    case 18: goto L2c2;
                    case 19: goto L2bb;
                    case 20: goto L2b8;
                    case 21: goto L2cb;
                    case 22: goto L290;
                    case 23: goto L289;
                    case 24: goto L273;
                    case 25: goto L26c;
                    case 26: goto L269;
                    case 27: goto L25d;
                    case 28: goto L24e;
                    case 29: goto L20a;
                    default: goto L202;
                }
            L202:
                com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
                java.lang.String r1 = "Unrecognized codec identifier."
                r0.<init>(r1)
                throw r0
            L20a:
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r4)
                byte[] r2 = r0.codecPrivate
                r1.add(r2)
                java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r16)
                java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
                java.nio.ByteBuffer r2 = r2.order(r3)
                long r9 = r0.codecDelayNs
                java.nio.ByteBuffer r2 = r2.putLong(r9)
                byte[] r2 = r2.array()
                r1.add(r2)
                java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r16)
                java.nio.ByteBuffer r2 = r2.order(r3)
                long r9 = r0.seekPreRollNs
                java.nio.ByteBuffer r2 = r2.putLong(r9)
                byte[] r2 = r2.array()
                r1.add(r2)
                java.lang.String r11 = "audio/opus"
                r2 = 5760(0x1680, float:8.071E-42)
            L244:
                r29 = r1
                r33 = r2
                r28 = r5
            L24a:
                r30 = r11
                goto L3a0
            L24e:
                byte[] r1 = r0.codecPrivate
                java.util.List r1 = java.util.Collections.singletonList(r1)
                java.lang.String r11 = "audio/flac"
            L256:
                r29 = r1
            L258:
                r28 = r5
                r33 = r28
                goto L24a
            L25d:
                java.lang.String r11 = "audio/eac3"
            L25f:
                r28 = r5
                r33 = r28
            L263:
                r30 = r11
            L265:
                r29 = r19
                goto L3a0
            L269:
                java.lang.String r11 = "video/mpeg2"
                goto L25f
            L26c:
                r28 = r5
                r33 = r28
                r30 = r13
                goto L265
            L273:
                com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
                byte[] r2 = r0.codecPrivate
                r1.<init>(r2)
                com.google.android.exoplayer2.video.HevcConfig r1 = com.google.android.exoplayer2.video.HevcConfig.parse(r1)
                java.util.List<byte[]> r2 = r1.initializationData
                int r1 = r1.nalUnitLengthFieldLength
                r0.nalUnitLengthFieldLength = r1
                java.lang.String r11 = "video/hevc"
            L286:
                r29 = r2
                goto L258
            L289:
                r28 = r5
                r33 = r28
                r30 = r12
                goto L265
            L290:
                int r1 = r0.audioBitDepth
                int r1 = com.google.android.exoplayer2.util.Util.getPcmEncoding(r1)
                if (r1 != 0) goto L2b3
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r10)
                int r2 = r0.audioBitDepth
                r1.append(r2)
                r1.append(r9)
                java.lang.String r1 = r1.toString()
                com.google.android.exoplayer2.util.Log.w(r14, r1)
            L2ac:
                r28 = r5
                r33 = r28
                r30 = r15
                goto L265
            L2b3:
                r28 = r1
                r33 = r5
                goto L263
            L2b8:
                java.lang.String r11 = "video/x-unknown"
                goto L25f
            L2bb:
                r28 = r5
                r33 = r28
                r30 = r8
                goto L265
            L2c2:
                java.lang.String r11 = "video/x-vnd.on2.vp9"
                goto L25f
            L2c5:
                java.lang.String r11 = "video/x-vnd.on2.vp8"
                goto L25f
            L2c8:
                java.lang.String r11 = "video/av01"
                goto L25f
            L2cb:
                java.lang.String r11 = "audio/vnd.dts"
                goto L25f
            L2ce:
                java.lang.String r11 = "audio/ac3"
                goto L25f
            L2d1:
                byte[] r1 = r0.codecPrivate
                java.util.List r1 = java.util.Collections.singletonList(r1)
                java.lang.String r11 = "audio/mp4a-latm"
                goto L256
            L2db:
                java.lang.String r11 = "audio/vnd.dts.hd"
                goto L25f
            L2de:
                byte[] r1 = r0.codecPrivate
                java.util.List r1 = java.util.Collections.singletonList(r1)
                r29 = r1
                r28 = r5
                r33 = r28
                r30 = r7
                goto L3a0
            L2ee:
                com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
                byte[] r2 = r0.codecPrivate
                r1.<init>(r2)
                com.google.android.exoplayer2.video.AvcConfig r1 = com.google.android.exoplayer2.video.AvcConfig.parse(r1)
                java.util.List<byte[]> r2 = r1.initializationData
                int r1 = r1.nalUnitLengthFieldLength
                r0.nalUnitLengthFieldLength = r1
                java.lang.String r11 = "video/avc"
                goto L286
            L302:
                byte[] r1 = r0.codecPrivate
                r3 = r1[r17]
                r9 = r1[r18]
                r10 = r1[r20]
                r1 = r1[r4]
                byte[] r2 = new byte[r2]
                r2[r17] = r3
                r2[r18] = r9
                r2[r20] = r10
                r2[r4] = r1
                java.util.List r1 = java.util.Collections.singletonList(r2)
                r29 = r1
                r28 = r5
                r33 = r28
                r30 = r6
                goto L3a0
            L324:
                com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
                byte[] r2 = r0.codecPrivate
                r1.<init>(r2)
                android.util.Pair r1 = parseFourCcPrivate(r1)
                java.lang.Object r2 = r1.first
                r11 = r2
                java.lang.String r11 = (java.lang.String) r11
                java.lang.Object r1 = r1.second
                java.util.List r1 = (java.util.List) r1
                goto L256
            L33a:
                java.lang.String r11 = "audio/mpeg"
            L33c:
                r28 = r5
                r30 = r11
                r29 = r19
                r33 = 4096(0x1000, float:5.74E-42)
                goto L3a0
            L345:
                java.lang.String r11 = "audio/mpeg-L2"
                goto L33c
            L348:
                byte[] r1 = r0.codecPrivate
                java.util.List r1 = parseVorbisCodecPrivate(r1)
                java.lang.String r11 = "audio/vorbis"
                r2 = 8192(0x2000, float:1.148E-41)
                goto L244
            L354:
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$TrueHdSampleRechunker r1 = new com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$TrueHdSampleRechunker
                r1.<init>()
                r0.trueHdSampleRechunker = r1
                java.lang.String r11 = "audio/true-hd"
                goto L25f
            L35f:
                com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
                byte[] r2 = r0.codecPrivate
                r1.<init>(r2)
                boolean r1 = parseMsAcmCodecPrivate(r1)
                if (r1 == 0) goto L38a
                int r1 = r0.audioBitDepth
                int r1 = com.google.android.exoplayer2.util.Util.getPcmEncoding(r1)
                if (r1 != 0) goto L2b3
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r10)
                int r2 = r0.audioBitDepth
                r1.append(r2)
                r1.append(r9)
                java.lang.String r1 = r1.toString()
                com.google.android.exoplayer2.util.Log.w(r14, r1)
                goto L2ac
            L38a:
                java.lang.String r1 = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown"
                com.google.android.exoplayer2.util.Log.w(r14, r1)
                goto L2ac
            L391:
                byte[] r1 = r0.codecPrivate
                if (r1 != 0) goto L398
                r1 = r19
                goto L39c
            L398:
                java.util.List r1 = java.util.Collections.singletonList(r1)
            L39c:
                java.lang.String r11 = "video/mp4v-es"
                goto L256
            L3a0:
                boolean r1 = r0.flagDefault
                boolean r2 = r0.flagForced
                if (r2 == 0) goto L3a9
                r2 = r20
                goto L3ab
            L3a9:
                r2 = r17
            L3ab:
                r31 = r1 | r2
                boolean r1 = com.google.android.exoplayer2.util.MimeTypes.isAudio(r30)
                if (r1 == 0) goto L3d7
                java.lang.String r21 = java.lang.Integer.toString(r47)
                int r1 = r0.channelCount
                int r2 = r0.sampleRate
                com.google.android.exoplayer2.drm.DrmInitData r3 = r0.drmInitData
                java.lang.String r4 = r0.language
                r23 = 0
                r24 = -1
                r26 = r1
                r27 = r2
                r32 = r4
                r22 = r30
                r25 = r33
                r30 = r3
                com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createAudioSampleFormat(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
                r5 = r18
                goto L563
            L3d7:
                r1 = r31
                boolean r2 = com.google.android.exoplayer2.util.MimeTypes.isVideo(r30)
                if (r2 == 0) goto L4d7
                int r1 = r0.displayUnit
                if (r1 != 0) goto L3f3
                int r1 = r0.displayWidth
                if (r1 != r5) goto L3e9
                int r1 = r0.width
            L3e9:
                r0.displayWidth = r1
                int r1 = r0.displayHeight
                if (r1 != r5) goto L3f1
                int r1 = r0.height
            L3f1:
                r0.displayHeight = r1
            L3f3:
                int r1 = r0.displayWidth
                if (r1 == r5) goto L407
                int r2 = r0.displayHeight
                if (r2 == r5) goto L407
                int r3 = r0.height
                int r3 = r3 * r1
                float r1 = (float) r3
                int r3 = r0.width
                int r3 = r3 * r2
                float r2 = (float) r3
                float r1 = r1 / r2
            L404:
                r39 = r1
                goto L40a
            L407:
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                goto L404
            L40a:
                boolean r1 = r0.hasColorInfo
                if (r1 == 0) goto L420
                byte[] r1 = r0.getHdrStaticInfo()
                com.google.android.exoplayer2.video.ColorInfo r2 = new com.google.android.exoplayer2.video.ColorInfo
                int r3 = r0.colorSpace
                int r4 = r0.colorRange
                int r6 = r0.colorTransfer
                r2.<init>(r3, r4, r6, r1)
                r42 = r2
                goto L422
            L420:
                r42 = r19
            L422:
                java.lang.String r1 = "htc_video_rotA-000"
                java.lang.String r2 = r0.name
                boolean r1 = r1.equals(r2)
                r2 = 270(0x10e, float:3.78E-43)
                r3 = 180(0xb4, float:2.52E-43)
                r4 = 90
                if (r1 == 0) goto L435
                r5 = r17
                goto L458
            L435:
                java.lang.String r1 = "htc_video_rotA-090"
                java.lang.String r6 = r0.name
                boolean r1 = r1.equals(r6)
                if (r1 == 0) goto L441
                r5 = r4
                goto L458
            L441:
                java.lang.String r1 = "htc_video_rotA-180"
                java.lang.String r6 = r0.name
                boolean r1 = r1.equals(r6)
                if (r1 == 0) goto L44d
                r5 = r3
                goto L458
            L44d:
                java.lang.String r1 = "htc_video_rotA-270"
                java.lang.String r6 = r0.name
                boolean r1 = r1.equals(r6)
                if (r1 == 0) goto L458
                r5 = r2
            L458:
                int r1 = r0.projectionType
                if (r1 != 0) goto L4ac
                float r1 = r0.projectionPoseYaw
                r6 = 0
                int r1 = java.lang.Float.compare(r1, r6)
                if (r1 != 0) goto L4ac
                float r1 = r0.projectionPosePitch
                int r1 = java.lang.Float.compare(r1, r6)
                if (r1 != 0) goto L4ac
                float r1 = r0.projectionPoseRoll
                int r1 = java.lang.Float.compare(r1, r6)
                if (r1 != 0) goto L47a
                r38 = r17
            L477:
                r34 = r29
                goto L4af
            L47a:
                float r1 = r0.projectionPosePitch
                r6 = 1119092736(0x42b40000, float:90.0)
                int r1 = java.lang.Float.compare(r1, r6)
                if (r1 != 0) goto L487
                r38 = r4
                goto L477
            L487:
                float r1 = r0.projectionPosePitch
                r4 = -1020002304(0xffffffffc3340000, float:-180.0)
                int r1 = java.lang.Float.compare(r1, r4)
                if (r1 == 0) goto L4a9
                float r1 = r0.projectionPosePitch
                r4 = 1127481344(0x43340000, float:180.0)
                int r1 = java.lang.Float.compare(r1, r4)
                if (r1 != 0) goto L49c
                goto L4a9
            L49c:
                float r1 = r0.projectionPosePitch
                r3 = -1028390912(0xffffffffc2b40000, float:-90.0)
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 != 0) goto L4ac
                r38 = r2
                goto L477
            L4a9:
                r38 = r3
                goto L477
            L4ac:
                r38 = r5
                goto L477
            L4af:
                java.lang.String r29 = java.lang.Integer.toString(r47)
                int r1 = r0.width
                int r2 = r0.height
                byte[] r3 = r0.projectionData
                int r4 = r0.stereoMode
                com.google.android.exoplayer2.drm.DrmInitData r5 = r0.drmInitData
                r31 = 0
                r32 = -1
                r36 = -1082130432(0xffffffffbf800000, float:-1.0)
                r35 = r2
                r40 = r3
                r41 = r4
                r43 = r5
                r37 = r34
                r34 = r1
                com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createVideoSampleFormat(r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43)
                r5 = r20
                goto L563
            L4d7:
                r11 = r30
                boolean r2 = r13.equals(r11)
                if (r2 == 0) goto L4ee
                java.lang.String r2 = java.lang.Integer.toString(r47)
                java.lang.String r3 = r0.language
                com.google.android.exoplayer2.drm.DrmInitData r5 = r0.drmInitData
                com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createTextSampleFormat(r2, r11, r1, r3, r5)
            L4eb:
                r5 = r4
                goto L563
            L4ee:
                boolean r2 = r12.equals(r11)
                if (r2 == 0) goto L529
                java.util.ArrayList r2 = new java.util.ArrayList
                r3 = r20
                r2.<init>(r3)
                byte[] r3 = com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.access$300()
                r2.add(r3)
                byte[] r3 = r0.codecPrivate
                r2.add(r3)
                java.lang.String r34 = java.lang.Integer.toString(r47)
                java.lang.String r3 = r0.language
                com.google.android.exoplayer2.drm.DrmInitData r5 = r0.drmInitData
                r42 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r36 = 0
                r37 = -1
                r40 = -1
                r38 = r1
                r44 = r2
                r39 = r3
                r41 = r5
                r35 = r11
                com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createTextSampleFormat(r34, r35, r36, r37, r38, r39, r40, r41, r42, r44)
                goto L4eb
            L529:
                r31 = r1
                boolean r1 = r7.equals(r11)
                if (r1 != 0) goto L546
                boolean r1 = r8.equals(r11)
                if (r1 != 0) goto L546
                boolean r1 = r6.equals(r11)
                if (r1 == 0) goto L53e
                goto L546
            L53e:
                com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
                java.lang.String r1 = "Unexpected MIME type."
                r0.<init>(r1)
                throw r0
            L546:
                java.lang.String r1 = java.lang.Integer.toString(r47)
                java.lang.String r2 = r0.language
                com.google.android.exoplayer2.drm.DrmInitData r3 = r0.drmInitData
                r33 = r31
                r31 = 0
                r32 = -1
                r35 = r2
                r36 = r3
                r30 = r11
                r34 = r29
                r29 = r1
                com.google.android.exoplayer2.Format r1 = com.google.android.exoplayer2.Format.createImageSampleFormat(r29, r30, r31, r32, r33, r34, r35, r36)
                goto L4eb
            L563:
                int r2 = r0.number
                r3 = r46
                com.google.android.exoplayer2.extractor.TrackOutput r2 = r3.track(r2, r5)
                r0.output = r2
                r2.format(r1)
                return
        }

        public void outputPendingSampleMetadata() {
                r1 = this;
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$TrueHdSampleRechunker r0 = r1.trueHdSampleRechunker
                if (r0 == 0) goto L7
                r0.outputPendingSampleMetadata(r1)
            L7:
                return
        }

        public void reset() {
                r0 = this;
                com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$TrueHdSampleRechunker r0 = r0.trueHdSampleRechunker
                if (r0 == 0) goto L7
                r0.reset()
            L7:
                return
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
        private final byte[] syncframePrefix;

        public TrueHdSampleRechunker() {
                r1 = this;
                r1.<init>()
                r0 = 10
                byte[] r0 = new byte[r0]
                r1.syncframePrefix = r0
                return
        }

        public void outputPendingSampleMetadata(com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track r9) {
                r8 = this;
                int r0 = r8.chunkSampleCount
                if (r0 <= 0) goto L16
                com.google.android.exoplayer2.extractor.TrackOutput r1 = r9.output
                long r2 = r8.chunkTimeUs
                int r4 = r8.chunkFlags
                int r5 = r8.chunkSize
                int r6 = r8.chunkOffset
                com.google.android.exoplayer2.extractor.TrackOutput$CryptoData r7 = r9.cryptoData
                r1.sampleMetadata(r2, r4, r5, r6, r7)
                r9 = 0
                r8.chunkSampleCount = r9
            L16:
                return
        }

        public void reset() {
                r1 = this;
                r0 = 0
                r1.foundSyncframe = r0
                r1.chunkSampleCount = r0
                return
        }

        public void sampleMetadata(com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track r3, long r4, int r6, int r7, int r8) {
                r2 = this;
                boolean r0 = r2.foundSyncframe
                if (r0 != 0) goto L5
                goto L22
            L5:
                int r0 = r2.chunkSampleCount
                int r1 = r0 + 1
                r2.chunkSampleCount = r1
                if (r0 != 0) goto L14
                r2.chunkTimeUs = r4
                r2.chunkFlags = r6
                r4 = 0
                r2.chunkSize = r4
            L14:
                int r4 = r2.chunkSize
                int r4 = r4 + r7
                r2.chunkSize = r4
                r2.chunkOffset = r8
                r4 = 16
                if (r1 < r4) goto L22
                r2.outputPendingSampleMetadata(r3)
            L22:
                return
        }

        public void startSample(com.google.android.exoplayer2.extractor.ExtractorInput r4) throws java.io.IOException, java.lang.InterruptedException {
                r3 = this;
                boolean r0 = r3.foundSyncframe
                if (r0 == 0) goto L5
                goto L18
            L5:
                byte[] r0 = r3.syncframePrefix
                r1 = 0
                r2 = 10
                r4.peekFully(r0, r1, r2)
                r4.resetPeekPosition()
                byte[] r4 = r3.syncframePrefix
                int r4 = com.google.android.exoplayer2.audio.Ac3Util.parseTrueHdSyncframeAudioSampleCount(r4)
                if (r4 != 0) goto L19
            L18:
                return
            L19:
                r4 = 1
                r3.foundSyncframe = r4
                return
        }
    }

    static {
            r0 = 32
            G4.I r1 = new G4.I
            r2 = 5
            r1.<init>(r2)
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.FACTORY = r1
            byte[] r1 = new byte[r0]
            r1 = {x0032: FILL_ARRAY_DATA , data: [49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10} // fill-array
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.SUBRIP_PREFIX = r1
            java.lang.String r1 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text"
            byte[] r1 = com.google.android.exoplayer2.util.Util.getUtf8Bytes(r1)
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.SSA_DIALOGUE_FORMAT = r1
            byte[] r0 = new byte[r0]
            r0 = {x0046: FILL_ARRAY_DATA , data: [68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44} // fill-array
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.SSA_PREFIX = r0
            java.util.UUID r0 = new java.util.UUID
            r1 = 72057594037932032(0x100000000001000, double:7.291122019563029E-304)
            r3 = -9223371306706625679(0x800000aa00389b71, double:-3.607411173533E-312)
            r0.<init>(r1, r3)
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.WAVE_SUBFORMAT_PCM = r0
            return
    }

    public MatroskaExtractor() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public MatroskaExtractor(int r2) {
            r1 = this;
            com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader r0 = new com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader
            r0.<init>()
            r1.<init>(r0, r2)
            return
    }

    public MatroskaExtractor(com.google.android.exoplayer2.extractor.mkv.EbmlReader r5, int r6) {
            r4 = this;
            r4.<init>()
            r0 = -1
            r4.segmentContentPosition = r0
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.timecodeScale = r2
            r4.durationTimecode = r2
            r4.durationUs = r2
            r4.cuesContentPosition = r0
            r4.seekPositionAfterBuildingCues = r0
            r4.clusterTimecodeUs = r2
            r4.reader = r5
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$InnerEbmlProcessor r0 = new com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$InnerEbmlProcessor
            r1 = 0
            r0.<init>(r4, r1)
            r5.init(r0)
            r5 = 1
            r6 = r6 & r5
            if (r6 != 0) goto L28
            goto L29
        L28:
            r5 = 0
        L29:
            r4.seekForCuesEnabled = r5
            com.google.android.exoplayer2.extractor.mkv.VarintReader r5 = new com.google.android.exoplayer2.extractor.mkv.VarintReader
            r5.<init>()
            r4.varintReader = r5
            android.util.SparseArray r5 = new android.util.SparseArray
            r5.<init>()
            r4.tracks = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            r6 = 4
            r5.<init>(r6)
            r4.scratch = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r6)
            r1 = -1
            java.nio.ByteBuffer r0 = r0.putInt(r1)
            byte[] r0 = r0.array()
            r5.<init>(r0)
            r4.vorbisNumPageSamples = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            r5.<init>(r6)
            r4.seekEntryIdBytes = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            byte[] r0 = com.google.android.exoplayer2.util.NalUnitUtil.NAL_START_CODE
            r5.<init>(r0)
            r4.nalStartCode = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            r5.<init>(r6)
            r4.nalLength = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            r5.<init>()
            r4.sampleStrippedBytes = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            r5.<init>()
            r4.subtitleSample = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            r6 = 8
            r5.<init>(r6)
            r4.encryptionInitializationVector = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            r5.<init>()
            r4.encryptionSubsampleData = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            r5.<init>()
            r4.blockAdditionalData = r5
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] a() {
            com.google.android.exoplayer2.extractor.Extractor[] r0 = lambda$static$0()
            return r0
    }

    public static /* synthetic */ byte[] access$300() {
            byte[] r0 = com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.SSA_DIALOGUE_FORMAT
            return r0
    }

    public static /* synthetic */ java.util.UUID access$400() {
            java.util.UUID r0 = com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.WAVE_SUBFORMAT_PCM
            return r0
    }

    private com.google.android.exoplayer2.extractor.SeekMap buildSeekMap() {
            r12 = this;
            long r0 = r12.segmentContentPosition
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto Lb4
            long r2 = r12.durationUs
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lb4
            com.google.android.exoplayer2.util.LongArray r0 = r12.cueTimesUs
            if (r0 == 0) goto Lb4
            int r0 = r0.size()
            if (r0 == 0) goto Lb4
            com.google.android.exoplayer2.util.LongArray r0 = r12.cueClusterPositions
            if (r0 == 0) goto Lb4
            int r0 = r0.size()
            com.google.android.exoplayer2.util.LongArray r2 = r12.cueTimesUs
            int r2 = r2.size()
            if (r0 == r2) goto L30
            goto Lb4
        L30:
            com.google.android.exoplayer2.util.LongArray r0 = r12.cueTimesUs
            int r0 = r0.size()
            int[] r2 = new int[r0]
            long[] r3 = new long[r0]
            long[] r4 = new long[r0]
            long[] r5 = new long[r0]
            r6 = 0
            r7 = r6
        L40:
            if (r7 >= r0) goto L58
            com.google.android.exoplayer2.util.LongArray r8 = r12.cueTimesUs
            long r8 = r8.get(r7)
            r5[r7] = r8
            long r8 = r12.segmentContentPosition
            com.google.android.exoplayer2.util.LongArray r10 = r12.cueClusterPositions
            long r10 = r10.get(r7)
            long r10 = r10 + r8
            r3[r7] = r10
            int r7 = r7 + 1
            goto L40
        L58:
            int r7 = r0 + (-1)
            if (r6 >= r7) goto L6f
            int r7 = r6 + 1
            r8 = r3[r7]
            r10 = r3[r6]
            long r8 = r8 - r10
            int r8 = (int) r8
            r2[r6] = r8
            r8 = r5[r7]
            r10 = r5[r6]
            long r8 = r8 - r10
            r4[r6] = r8
            r6 = r7
            goto L58
        L6f:
            long r8 = r12.segmentContentPosition
            long r10 = r12.segmentContentSize
            long r8 = r8 + r10
            r10 = r3[r7]
            long r8 = r8 - r10
            int r0 = (int) r8
            r2[r7] = r0
            long r8 = r12.durationUs
            r10 = r5[r7]
            long r8 = r8 - r10
            r4[r7] = r8
            r10 = 0
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 > 0) goto Laa
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "Discarding last cue point with unexpected duration: "
            r0.<init>(r6)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r6 = "MatroskaExtractor"
            com.google.android.exoplayer2.util.Log.w(r6, r0)
            int[] r2 = java.util.Arrays.copyOf(r2, r7)
            long[] r3 = java.util.Arrays.copyOf(r3, r7)
            long[] r4 = java.util.Arrays.copyOf(r4, r7)
            long[] r5 = java.util.Arrays.copyOf(r5, r7)
        Laa:
            r12.cueTimesUs = r1
            r12.cueClusterPositions = r1
            com.google.android.exoplayer2.extractor.ChunkIndex r12 = new com.google.android.exoplayer2.extractor.ChunkIndex
            r12.<init>(r2, r3, r4, r5)
            return r12
        Lb4:
            r12.cueTimesUs = r1
            r12.cueClusterPositions = r1
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r0 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            long r1 = r12.durationUs
            r0.<init>(r1)
            return r0
    }

    private void commitSampleToOutput(com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track r9, long r10, int r12, int r13, int r14) {
            r8 = this;
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$TrueHdSampleRechunker r0 = r9.trueHdSampleRechunker
            r7 = 1
            if (r0 == 0) goto Lf
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            r0.sampleMetadata(r1, r2, r4, r5, r6)
            goto L8d
        Lf:
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            java.lang.String r9 = "S_TEXT/UTF8"
            java.lang.String r10 = r1.codecId
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L28
            java.lang.String r9 = "S_TEXT/ASS"
            java.lang.String r10 = r1.codecId
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L44
        L28:
            int r9 = r8.blockSampleCount
            java.lang.String r10 = "MatroskaExtractor"
            if (r9 <= r7) goto L34
            java.lang.String r9 = "Skipping subtitle sample in laced block."
            com.google.android.exoplayer2.util.Log.w(r10, r9)
            goto L44
        L34:
            long r11 = r8.blockDurationUs
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r9 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r9 != 0) goto L46
            java.lang.String r9 = "Skipping subtitle sample with no duration."
            com.google.android.exoplayer2.util.Log.w(r10, r9)
        L44:
            r13 = r5
            goto L62
        L46:
            java.lang.String r9 = r1.codecId
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.subtitleSample
            byte[] r10 = r10.data
            setSubtitleEndTime(r9, r11, r10)
            com.google.android.exoplayer2.extractor.TrackOutput r9 = r1.output
            com.google.android.exoplayer2.util.ParsableByteArray r10 = r8.subtitleSample
            int r11 = r10.limit()
            r9.sampleData(r10, r11)
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r8.subtitleSample
            int r9 = r9.limit()
            int r13 = r9 + r5
        L62:
            r9 = 268435456(0x10000000, float:2.524355E-29)
            r9 = r9 & r4
            if (r9 == 0) goto L80
            int r9 = r8.blockSampleCount
            if (r9 <= r7) goto L72
            r9 = -268435457(0xffffffffefffffff, float:-1.5845632E29)
            r12 = r4 & r9
        L70:
            r4 = r13
            goto L82
        L72:
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r8.blockAdditionalData
            int r9 = r9.limit()
            com.google.android.exoplayer2.extractor.TrackOutput r10 = r1.output
            com.google.android.exoplayer2.util.ParsableByteArray r11 = r8.blockAdditionalData
            r10.sampleData(r11, r9)
            int r13 = r13 + r9
        L80:
            r12 = r4
            goto L70
        L82:
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r1.output
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData r9 = r1.cryptoData
            r1 = r2
            r5 = r6
            r6 = r9
            r3 = r12
            r0.sampleMetadata(r1, r3, r4, r5, r6)
        L8d:
            r8.haveOutputSample = r7
            return
    }

    private static int[] ensureArrayCapacity(int[] r1, int r2) {
            if (r1 != 0) goto L5
            int[] r1 = new int[r2]
            return r1
        L5:
            int r0 = r1.length
            if (r0 < r2) goto L9
            return r1
        L9:
            int r1 = r1.length
            int r1 = r1 * 2
            int r1 = java.lang.Math.max(r1, r2)
            int[] r1 = new int[r1]
            return r1
    }

    private int finishWriteSampleData() {
            r1 = this;
            int r0 = r1.sampleBytesWritten
            r1.resetWriteSampleData()
            return r0
    }

    private static byte[] formatSubtitleTimecode(long r7, java.lang.String r9, long r10) {
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r0 = 3600000000(0xd693a400, double:1.778636325E-314)
            long r0 = r7 / r0
            int r0 = (int) r0
            int r1 = r0 * 3600
            long r1 = (long) r1
            r3 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r1 * r3
            long r7 = r7 - r1
            r1 = 60000000(0x3938700, double:2.96439388E-316)
            long r1 = r7 / r1
            int r1 = (int) r1
            int r2 = r1 * 60
            long r5 = (long) r2
            long r5 = r5 * r3
            long r7 = r7 - r5
            long r5 = r7 / r3
            int r2 = (int) r5
            long r5 = (long) r2
            long r5 = r5 * r3
            long r7 = r7 - r5
            long r7 = r7 / r10
            int r7 = (int) r7
            java.util.Locale r8 = java.util.Locale.US
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r10, r11, r0, r7}
            java.lang.String r7 = java.lang.String.format(r8, r9, r7)
            byte[] r7 = com.google.android.exoplayer2.util.Util.getUtf8Bytes(r7)
            return r7
    }

    private static boolean isCodecSupported(java.lang.String r1) {
            java.lang.String r0 = "V_VP8"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "V_VP9"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "V_AV1"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "V_MPEG2"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "V_MPEG4/ISO/SP"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "V_MPEG4/ISO/ASP"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "V_MPEG4/ISO/AP"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "V_MPEG4/ISO/AVC"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "V_MPEGH/ISO/HEVC"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "V_MS/VFW/FOURCC"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "V_THEORA"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_OPUS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_VORBIS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_AAC"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_MPEG/L2"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_MPEG/L3"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_AC3"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_EAC3"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_TRUEHD"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_DTS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_DTS/EXPRESS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_DTS/LOSSLESS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_FLAC"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_MS/ACM"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "A_PCM/INT/LIT"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "S_TEXT/UTF8"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "S_TEXT/ASS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "S_VOBSUB"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "S_HDMV/PGS"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf3
            java.lang.String r0 = "S_DVBSUB"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto Lf1
            goto Lf3
        Lf1:
            r1 = 0
            return r1
        Lf3:
            r1 = 1
            return r1
    }

    private static /* synthetic */ com.google.android.exoplayer2.extractor.Extractor[] lambda$static$0() {
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor r0 = new com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor
            r0.<init>()
            r1 = 1
            com.google.android.exoplayer2.extractor.Extractor[] r1 = new com.google.android.exoplayer2.extractor.Extractor[r1]
            r2 = 0
            r1[r2] = r0
            return r1
    }

    private boolean maybeSeekForCues(com.google.android.exoplayer2.extractor.PositionHolder r6, long r7) {
            r5 = this;
            boolean r0 = r5.seekForCues
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lf
            r5.seekPositionAfterBuildingCues = r7
            long r7 = r5.cuesContentPosition
            r6.position = r7
            r5.seekForCues = r2
            return r1
        Lf:
            boolean r7 = r5.sentSeekMap
            if (r7 == 0) goto L20
            long r7 = r5.seekPositionAfterBuildingCues
            r3 = -1
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 == 0) goto L20
            r6.position = r7
            r5.seekPositionAfterBuildingCues = r3
            return r1
        L20:
            return r2
    }

    private void readScratch(com.google.android.exoplayer2.extractor.ExtractorInput r4, int r5) throws java.io.IOException, java.lang.InterruptedException {
            r3 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            int r0 = r0.limit()
            if (r0 < r5) goto L9
            return
        L9:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            int r0 = r0.capacity()
            if (r0 >= r5) goto L29
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            byte[] r1 = r0.data
            int r2 = r1.length
            int r2 = r2 * 2
            int r2 = java.lang.Math.max(r2, r5)
            byte[] r1 = java.util.Arrays.copyOf(r1, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r3.scratch
            int r2 = r2.limit()
            r0.reset(r1, r2)
        L29:
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r3.scratch
            byte[] r1 = r0.data
            int r0 = r0.limit()
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r3.scratch
            int r2 = r2.limit()
            int r2 = r5 - r2
            r4.readFully(r1, r0, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r3.scratch
            r3.setLimit(r5)
            return
    }

    private void resetWriteSampleData() {
            r1 = this;
            r0 = 0
            r1.sampleBytesRead = r0
            r1.sampleBytesWritten = r0
            r1.sampleCurrentNalBytesRemaining = r0
            r1.sampleEncodingHandled = r0
            r1.sampleSignalByteRead = r0
            r1.samplePartitionCountRead = r0
            r1.samplePartitionCount = r0
            r1.sampleSignalByte = r0
            r1.sampleInitializationVectorRead = r0
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.sampleStrippedBytes
            r1.reset()
            return
    }

    private long scaleTimecodeToUs(long r7) throws com.google.android.exoplayer2.ParserException {
            r6 = this;
            long r2 = r6.timecodeScale
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 == 0) goto L13
            r4 = 1000(0x3e8, double:4.94E-321)
            r0 = r7
            long r6 = com.google.android.exoplayer2.util.Util.scaleLargeTimestamp(r0, r2, r4)
            return r6
        L13:
            com.google.android.exoplayer2.ParserException r6 = new com.google.android.exoplayer2.ParserException
            java.lang.String r7 = "Can't scale timecode prior to timecodeScale being set."
            r6.<init>(r7)
            throw r6
    }

    private static void setSubtitleEndTime(java.lang.String r2, long r3, byte[] r5) {
            r2.getClass()
            java.lang.String r0 = "S_TEXT/ASS"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L24
            java.lang.String r0 = "S_TEXT/UTF8"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L1e
            java.lang.String r2 = "%02d:%02d:%02d,%03d"
            r0 = 1000(0x3e8, double:4.94E-321)
            byte[] r2 = formatSubtitleTimecode(r3, r2, r0)
            r3 = 19
            goto L2e
        L1e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
        L24:
            java.lang.String r2 = "%01d:%02d:%02d:%02d"
            r0 = 10000(0x2710, double:4.9407E-320)
            byte[] r2 = formatSubtitleTimecode(r3, r2, r0)
            r3 = 21
        L2e:
            int r4 = r2.length
            r0 = 0
            java.lang.System.arraycopy(r2, r0, r5, r3, r4)
            return
    }

    private int writeSampleData(com.google.android.exoplayer2.extractor.ExtractorInput r11, com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track r12, int r13) throws java.io.IOException, java.lang.InterruptedException {
            r10 = this;
            java.lang.String r0 = r12.codecId
            java.lang.String r1 = "S_TEXT/UTF8"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L14
            byte[] r12 = com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.SUBRIP_PREFIX
            r10.writeSubtitleSampleData(r11, r12, r13)
            int r10 = r10.finishWriteSampleData()
            return r10
        L14:
            java.lang.String r0 = "S_TEXT/ASS"
            java.lang.String r1 = r12.codecId
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L28
            byte[] r12 = com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.SSA_PREFIX
            r10.writeSubtitleSampleData(r11, r12, r13)
            int r10 = r10.finishWriteSampleData()
            return r10
        L28:
            com.google.android.exoplayer2.extractor.TrackOutput r0 = r12.output
            boolean r1 = r10.sampleEncodingHandled
            r2 = 2
            r3 = 4
            r4 = 1
            r5 = 0
            if (r1 != 0) goto L1a8
            boolean r1 = r12.hasContentEncryption
            if (r1 == 0) goto L160
            int r1 = r10.blockFlags
            r6 = -1073741825(0xffffffffbfffffff, float:-1.9999999)
            r1 = r1 & r6
            r10.blockFlags = r1
            boolean r1 = r10.sampleSignalByteRead
            r6 = 128(0x80, float:1.8E-43)
            if (r1 != 0) goto L67
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.scratch
            byte[] r1 = r1.data
            r11.readFully(r1, r5, r4)
            int r1 = r10.sampleBytesRead
            int r1 = r1 + r4
            r10.sampleBytesRead = r1
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.scratch
            byte[] r1 = r1.data
            r1 = r1[r5]
            r7 = r1 & 128(0x80, float:1.8E-43)
            if (r7 == r6) goto L5f
            r10.sampleSignalByte = r1
            r10.sampleSignalByteRead = r4
            goto L67
        L5f:
            com.google.android.exoplayer2.ParserException r10 = new com.google.android.exoplayer2.ParserException
            java.lang.String r11 = "Extension bit is set in signal byte"
            r10.<init>(r11)
            throw r10
        L67:
            byte r1 = r10.sampleSignalByte
            r7 = r1 & 1
            if (r7 != r4) goto L16a
            r1 = r1 & r2
            if (r1 != r2) goto L72
            r1 = r4
            goto L73
        L72:
            r1 = r5
        L73:
            int r7 = r10.blockFlags
            r8 = 1073741824(0x40000000, float:2.0)
            r7 = r7 | r8
            r10.blockFlags = r7
            boolean r7 = r10.sampleInitializationVectorRead
            if (r7 != 0) goto Lb6
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r10.encryptionInitializationVector
            byte[] r7 = r7.data
            r8 = 8
            r11.readFully(r7, r5, r8)
            int r7 = r10.sampleBytesRead
            int r7 = r7 + r8
            r10.sampleBytesRead = r7
            r10.sampleInitializationVectorRead = r4
            com.google.android.exoplayer2.util.ParsableByteArray r7 = r10.scratch
            byte[] r9 = r7.data
            if (r1 == 0) goto L95
            goto L96
        L95:
            r6 = r5
        L96:
            r6 = r6 | r8
            byte r6 = (byte) r6
            r9[r5] = r6
            r7.setPosition(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.scratch
            r0.sampleData(r6, r4)
            int r6 = r10.sampleBytesWritten
            int r6 = r6 + r4
            r10.sampleBytesWritten = r6
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.encryptionInitializationVector
            r6.setPosition(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.encryptionInitializationVector
            r0.sampleData(r6, r8)
            int r6 = r10.sampleBytesWritten
            int r6 = r6 + r8
            r10.sampleBytesWritten = r6
        Lb6:
            if (r1 == 0) goto L16a
            boolean r1 = r10.samplePartitionCountRead
            if (r1 != 0) goto Ld7
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.scratch
            byte[] r1 = r1.data
            r11.readFully(r1, r5, r4)
            int r1 = r10.sampleBytesRead
            int r1 = r1 + r4
            r10.sampleBytesRead = r1
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.scratch
            r1.setPosition(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.scratch
            int r1 = r1.readUnsignedByte()
            r10.samplePartitionCount = r1
            r10.samplePartitionCountRead = r4
        Ld7:
            int r1 = r10.samplePartitionCount
            int r1 = r1 * r3
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.scratch
            r6.reset(r1)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.scratch
            byte[] r6 = r6.data
            r11.readFully(r6, r5, r1)
            int r6 = r10.sampleBytesRead
            int r6 = r6 + r1
            r10.sampleBytesRead = r6
            int r1 = r10.samplePartitionCount
            int r1 = r1 / r2
            int r1 = r1 + r4
            short r1 = (short) r1
            int r6 = r1 * 6
            int r6 = r6 + r2
            java.nio.ByteBuffer r7 = r10.encryptionSubsampleDataBuffer
            if (r7 == 0) goto Lfd
            int r7 = r7.capacity()
            if (r7 >= r6) goto L103
        Lfd:
            java.nio.ByteBuffer r7 = java.nio.ByteBuffer.allocate(r6)
            r10.encryptionSubsampleDataBuffer = r7
        L103:
            java.nio.ByteBuffer r7 = r10.encryptionSubsampleDataBuffer
            r7.position(r5)
            java.nio.ByteBuffer r7 = r10.encryptionSubsampleDataBuffer
            r7.putShort(r1)
            r1 = r5
            r7 = r1
        L10f:
            int r8 = r10.samplePartitionCount
            if (r1 >= r8) goto L131
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r10.scratch
            int r8 = r8.readUnsignedIntToInt()
            int r9 = r1 % 2
            if (r9 != 0) goto L126
            java.nio.ByteBuffer r9 = r10.encryptionSubsampleDataBuffer
            int r7 = r8 - r7
            short r7 = (short) r7
            r9.putShort(r7)
            goto L12d
        L126:
            java.nio.ByteBuffer r9 = r10.encryptionSubsampleDataBuffer
            int r7 = r8 - r7
            r9.putInt(r7)
        L12d:
            int r1 = r1 + 1
            r7 = r8
            goto L10f
        L131:
            int r1 = r10.sampleBytesRead
            int r1 = r13 - r1
            int r1 = r1 - r7
            int r8 = r8 % r2
            if (r8 != r4) goto L13f
            java.nio.ByteBuffer r7 = r10.encryptionSubsampleDataBuffer
            r7.putInt(r1)
            goto L14a
        L13f:
            java.nio.ByteBuffer r7 = r10.encryptionSubsampleDataBuffer
            short r1 = (short) r1
            r7.putShort(r1)
            java.nio.ByteBuffer r1 = r10.encryptionSubsampleDataBuffer
            r1.putInt(r5)
        L14a:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.encryptionSubsampleData
            java.nio.ByteBuffer r7 = r10.encryptionSubsampleDataBuffer
            byte[] r7 = r7.array()
            r1.reset(r7, r6)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.encryptionSubsampleData
            r0.sampleData(r1, r6)
            int r1 = r10.sampleBytesWritten
            int r1 = r1 + r6
            r10.sampleBytesWritten = r1
            goto L16a
        L160:
            byte[] r1 = r12.sampleStrippedBytes
            if (r1 == 0) goto L16a
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.sampleStrippedBytes
            int r7 = r1.length
            r6.reset(r1, r7)
        L16a:
            int r1 = r12.maxBlockAdditionId
            if (r1 <= 0) goto L1a6
            int r1 = r10.blockFlags
            r6 = 268435456(0x10000000, float:2.524355E-29)
            r1 = r1 | r6
            r10.blockFlags = r1
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.blockAdditionalData
            r1.reset()
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.scratch
            r1.reset(r3)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.scratch
            byte[] r6 = r1.data
            int r7 = r13 >> 24
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r6[r5] = r7
            int r7 = r13 >> 16
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r6[r4] = r7
            int r7 = r13 >> 8
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r6[r2] = r7
            r7 = r13 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r8 = 3
            r6[r8] = r7
            r0.sampleData(r1, r3)
            int r1 = r10.sampleBytesWritten
            int r1 = r1 + r3
            r10.sampleBytesWritten = r1
        L1a6:
            r10.sampleEncodingHandled = r4
        L1a8:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r10.sampleStrippedBytes
            int r1 = r1.limit()
            int r1 = r1 + r13
            java.lang.String r13 = "V_MPEG4/ISO/AVC"
            java.lang.String r6 = r12.codecId
            boolean r13 = r13.equals(r6)
            if (r13 != 0) goto L1ef
            java.lang.String r13 = "V_MPEGH/ISO/HEVC"
            java.lang.String r6 = r12.codecId
            boolean r13 = r13.equals(r6)
            if (r13 == 0) goto L1c4
            goto L1ef
        L1c4:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$TrueHdSampleRechunker r13 = r12.trueHdSampleRechunker
            if (r13 == 0) goto L1da
            com.google.android.exoplayer2.util.ParsableByteArray r13 = r10.sampleStrippedBytes
            int r13 = r13.limit()
            if (r13 != 0) goto L1d1
            goto L1d2
        L1d1:
            r4 = r5
        L1d2:
            com.google.android.exoplayer2.util.Assertions.checkState(r4)
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$TrueHdSampleRechunker r13 = r12.trueHdSampleRechunker
            r13.startSample(r11)
        L1da:
            int r13 = r10.sampleBytesRead
            if (r13 >= r1) goto L23e
            int r13 = r1 - r13
            int r13 = r10.writeToOutput(r11, r0, r13)
            int r2 = r10.sampleBytesRead
            int r2 = r2 + r13
            r10.sampleBytesRead = r2
            int r2 = r10.sampleBytesWritten
            int r2 = r2 + r13
            r10.sampleBytesWritten = r2
            goto L1da
        L1ef:
            com.google.android.exoplayer2.util.ParsableByteArray r13 = r10.nalLength
            byte[] r13 = r13.data
            r13[r5] = r5
            r13[r4] = r5
            r13[r2] = r5
            int r2 = r12.nalUnitLengthFieldLength
            int r4 = 4 - r2
        L1fd:
            int r6 = r10.sampleBytesRead
            if (r6 >= r1) goto L23e
            int r6 = r10.sampleCurrentNalBytesRemaining
            if (r6 != 0) goto L22a
            r10.writeToTarget(r11, r13, r4, r2)
            int r6 = r10.sampleBytesRead
            int r6 = r6 + r2
            r10.sampleBytesRead = r6
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.nalLength
            r6.setPosition(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.nalLength
            int r6 = r6.readUnsignedIntToInt()
            r10.sampleCurrentNalBytesRemaining = r6
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.nalStartCode
            r6.setPosition(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r10.nalStartCode
            r0.sampleData(r6, r3)
            int r6 = r10.sampleBytesWritten
            int r6 = r6 + r3
            r10.sampleBytesWritten = r6
            goto L1fd
        L22a:
            int r6 = r10.writeToOutput(r11, r0, r6)
            int r7 = r10.sampleBytesRead
            int r7 = r7 + r6
            r10.sampleBytesRead = r7
            int r7 = r10.sampleBytesWritten
            int r7 = r7 + r6
            r10.sampleBytesWritten = r7
            int r7 = r10.sampleCurrentNalBytesRemaining
            int r7 = r7 - r6
            r10.sampleCurrentNalBytesRemaining = r7
            goto L1fd
        L23e:
            java.lang.String r11 = "A_VORBIS"
            java.lang.String r12 = r12.codecId
            boolean r11 = r11.equals(r12)
            if (r11 == 0) goto L257
            com.google.android.exoplayer2.util.ParsableByteArray r11 = r10.vorbisNumPageSamples
            r11.setPosition(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r11 = r10.vorbisNumPageSamples
            r0.sampleData(r11, r3)
            int r11 = r10.sampleBytesWritten
            int r11 = r11 + r3
            r10.sampleBytesWritten = r11
        L257:
            int r10 = r10.finishWriteSampleData()
            return r10
    }

    private void writeSubtitleSampleData(com.google.android.exoplayer2.extractor.ExtractorInput r5, byte[] r6, int r7) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            int r0 = r6.length
            int r0 = r0 + r7
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r4.subtitleSample
            int r1 = r1.capacity()
            if (r1 >= r0) goto L15
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r4.subtitleSample
            int r2 = r0 + r7
            byte[] r2 = java.util.Arrays.copyOf(r6, r2)
            r1.data = r2
            goto L1e
        L15:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r4.subtitleSample
            byte[] r1 = r1.data
            int r2 = r6.length
            r3 = 0
            java.lang.System.arraycopy(r6, r3, r1, r3, r2)
        L1e:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r4.subtitleSample
            byte[] r1 = r1.data
            int r6 = r6.length
            r5.readFully(r1, r6, r7)
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r4.subtitleSample
            r4.reset(r0)
            return
    }

    private int writeToOutput(com.google.android.exoplayer2.extractor.ExtractorInput r2, com.google.android.exoplayer2.extractor.TrackOutput r3, int r4) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r1.sampleStrippedBytes
            int r0 = r0.bytesLeft()
            if (r0 <= 0) goto L12
            int r2 = java.lang.Math.min(r4, r0)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.sampleStrippedBytes
            r3.sampleData(r1, r2)
            return r2
        L12:
            r1 = 0
            int r1 = r3.sampleData(r2, r4, r1)
            return r1
    }

    private void writeToTarget(com.google.android.exoplayer2.extractor.ExtractorInput r3, byte[] r4, int r5, int r6) throws java.io.IOException, java.lang.InterruptedException {
            r2 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r2.sampleStrippedBytes
            int r0 = r0.bytesLeft()
            int r0 = java.lang.Math.min(r6, r0)
            int r1 = r5 + r0
            int r6 = r6 - r0
            r3.readFully(r4, r1, r6)
            if (r0 <= 0) goto L17
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r2.sampleStrippedBytes
            r2.readBytes(r4, r5, r0)
        L17:
            return
    }

    public void binaryElement(int r27, int r28, com.google.android.exoplayer2.extractor.ExtractorInput r29) throws java.io.IOException, java.lang.InterruptedException {
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r28
            r7 = r29
            r3 = 161(0xa1, float:2.26E-43)
            r4 = 163(0xa3, float:2.28E-43)
            r5 = 2
            r8 = 0
            r9 = 1
            if (r1 == r3) goto L99
            if (r1 == r4) goto L99
            r3 = 165(0xa5, float:2.31E-43)
            if (r1 == r3) goto L83
            r3 = 16981(0x4255, float:2.3795E-41)
            if (r1 == r3) goto L79
            r3 = 18402(0x47e2, float:2.5787E-41)
            if (r1 == r3) goto L6a
            r3 = 21419(0x53ab, float:3.0014E-41)
            if (r1 == r3) goto L4b
            r3 = 25506(0x63a2, float:3.5742E-41)
            if (r1 == r3) goto L41
            r3 = 30322(0x7672, float:4.249E-41)
            if (r1 != r3) goto L35
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r0 = r0.currentTrack
            byte[] r1 = new byte[r2]
            r0.projectionData = r1
            r7.readFully(r1, r8, r2)
            return
        L35:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r2 = "Unexpected id: "
            java.lang.String r1 = F9.c.a(r1, r2)
            r0.<init>(r1)
            throw r0
        L41:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r0 = r0.currentTrack
            byte[] r1 = new byte[r2]
            r0.codecPrivate = r1
            r7.readFully(r1, r8, r2)
            return
        L4b:
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r0.seekEntryIdBytes
            byte[] r1 = r1.data
            java.util.Arrays.fill(r1, r8)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r0.seekEntryIdBytes
            byte[] r1 = r1.data
            int r3 = 4 - r2
            r7.readFully(r1, r3, r2)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r0.seekEntryIdBytes
            r1.setPosition(r8)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r0.seekEntryIdBytes
            long r1 = r1.readUnsignedInt()
            int r1 = (int) r1
            r0.seekEntryId = r1
            return
        L6a:
            byte[] r1 = new byte[r2]
            r7.readFully(r1, r8, r2)
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r0 = r0.currentTrack
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData r2 = new com.google.android.exoplayer2.extractor.TrackOutput$CryptoData
            r2.<init>(r9, r1, r8, r8)
            r0.cryptoData = r2
            return
        L79:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r0 = r0.currentTrack
            byte[] r1 = new byte[r2]
            r0.sampleStrippedBytes = r1
            r7.readFully(r1, r8, r2)
            return
        L83:
            int r1 = r0.blockState
            if (r1 == r5) goto L89
            goto L2db
        L89:
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track> r1 = r0.tracks
            int r3 = r0.blockTrackNumber
            java.lang.Object r1 = r1.get(r3)
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = (com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track) r1
            int r3 = r0.blockAdditionalId
            r0.handleBlockAdditionalData(r1, r3, r7, r2)
            return
        L99:
            int r3 = r0.blockState
            r6 = 8
            if (r3 != 0) goto Lbe
            com.google.android.exoplayer2.extractor.mkv.VarintReader r3 = r0.varintReader
            long r10 = r3.readUnsignedVarint(r7, r8, r9, r6)
            int r3 = (int) r10
            r0.blockTrackNumber = r3
            com.google.android.exoplayer2.extractor.mkv.VarintReader r3 = r0.varintReader
            int r3 = r3.getLastLength()
            r0.blockTrackNumberLength = r3
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.blockDurationUs = r10
            r0.blockState = r9
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r0.scratch
            r3.reset()
        Lbe:
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track> r3 = r0.tracks
            int r10 = r0.blockTrackNumber
            java.lang.Object r3 = r3.get(r10)
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r3 = (com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track) r3
            if (r3 != 0) goto Ld4
            int r1 = r0.blockTrackNumberLength
            int r1 = r2 - r1
            r7.skipFully(r1)
            r0.blockState = r8
            return
        Ld4:
            int r10 = r0.blockState
            if (r10 != r9) goto L28e
            r10 = 3
            r0.readScratch(r7, r10)
            com.google.android.exoplayer2.util.ParsableByteArray r11 = r0.scratch
            byte[] r11 = r11.data
            r11 = r11[r5]
            r11 = r11 & 6
            int r11 = r11 >> r9
            r12 = 255(0xff, float:3.57E-43)
            if (r11 != 0) goto L103
            r0.blockSampleCount = r9
            int[] r11 = r0.blockSampleSizes
            int[] r11 = ensureArrayCapacity(r11, r9)
            r0.blockSampleSizes = r11
            int r13 = r0.blockTrackNumberLength
            int r2 = r2 - r13
            int r2 = r2 - r10
            r11[r8] = r2
        Lf9:
            r20 = r5
            r21 = r6
            r16 = r8
            r17 = r9
            goto L232
        L103:
            r13 = 4
            r0.readScratch(r7, r13)
            com.google.android.exoplayer2.util.ParsableByteArray r14 = r0.scratch
            byte[] r14 = r14.data
            r14 = r14[r10]
            r14 = r14 & r12
            int r14 = r14 + r9
            r0.blockSampleCount = r14
            int[] r15 = r0.blockSampleSizes
            int[] r14 = ensureArrayCapacity(r15, r14)
            r0.blockSampleSizes = r14
            if (r11 != r5) goto L126
            int r10 = r0.blockTrackNumberLength
            int r2 = r2 - r10
            int r2 = r2 - r13
            int r10 = r0.blockSampleCount
            int r2 = r2 / r10
            java.util.Arrays.fill(r14, r8, r10, r2)
            goto Lf9
        L126:
            if (r11 != r9) goto L15d
            r10 = r8
            r11 = r10
        L12a:
            int r14 = r0.blockSampleCount
            int r15 = r14 + (-1)
            if (r10 >= r15) goto L152
            int[] r14 = r0.blockSampleSizes
            r14[r10] = r8
        L134:
            int r14 = r13 + 1
            r0.readScratch(r7, r14)
            com.google.android.exoplayer2.util.ParsableByteArray r15 = r0.scratch
            byte[] r15 = r15.data
            r13 = r15[r13]
            r13 = r13 & r12
            int[] r15 = r0.blockSampleSizes
            r16 = r15[r10]
            int r16 = r16 + r13
            r15[r10] = r16
            if (r13 == r12) goto L150
            int r11 = r11 + r16
            int r10 = r10 + 1
            r13 = r14
            goto L12a
        L150:
            r13 = r14
            goto L134
        L152:
            int[] r10 = r0.blockSampleSizes
            int r14 = r14 - r9
            int r15 = r0.blockTrackNumberLength
            int r2 = r2 - r15
            int r2 = r2 - r13
            int r2 = r2 - r11
            r10[r14] = r2
            goto Lf9
        L15d:
            if (r11 != r10) goto L282
            r10 = r8
            r11 = r10
        L161:
            int r14 = r0.blockSampleCount
            int r15 = r14 + (-1)
            if (r10 >= r15) goto L21f
            int[] r14 = r0.blockSampleSizes
            r14[r10] = r8
            int r14 = r13 + 1
            r0.readScratch(r7, r14)
            com.google.android.exoplayer2.util.ParsableByteArray r15 = r0.scratch
            byte[] r15 = r15.data
            r15 = r15[r13]
            if (r15 == 0) goto L217
            r15 = r8
        L179:
            if (r15 >= r6) goto L1da
            int r16 = 7 - r15
            r17 = r9
            int r9 = r17 << r16
            r16 = r8
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r0.scratch
            byte[] r8 = r8.data
            r8 = r8[r13]
            r8 = r8 & r9
            if (r8 == 0) goto L1cd
            int r14 = r14 + r15
            r0.readScratch(r7, r14)
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r0.scratch
            byte[] r8 = r8.data
            int r18 = r13 + 1
            r8 = r8[r13]
            r8 = r8 & r12
            int r9 = ~r9
            r8 = r8 & r9
            long r8 = (long) r8
            r13 = r18
        L19e:
            if (r13 >= r14) goto L1b9
            long r8 = r8 << r6
            com.google.android.exoplayer2.util.ParsableByteArray r4 = r0.scratch
            byte[] r4 = r4.data
            int r19 = r13 + 1
            r4 = r4[r13]
            r4 = r4 & r12
            r20 = r5
            r21 = r6
            long r5 = (long) r4
            long r8 = r8 | r5
            r13 = r19
            r5 = r20
            r6 = r21
            r4 = 163(0xa3, float:2.28E-43)
            goto L19e
        L1b9:
            r20 = r5
            r21 = r6
            if (r10 <= 0) goto L1cb
            int r15 = r15 * 7
            int r15 = r15 + 6
            r4 = 1
            long r22 = r4 << r15
            long r22 = r22 - r4
            long r8 = r8 - r22
        L1cb:
            r13 = r14
            goto L1e5
        L1cd:
            r20 = r5
            r21 = r6
            int r15 = r15 + 1
            r8 = r16
            r9 = r17
            r4 = 163(0xa3, float:2.28E-43)
            goto L179
        L1da:
            r20 = r5
            r21 = r6
            r16 = r8
            r17 = r9
            r8 = 0
            goto L1cb
        L1e5:
            r4 = -2147483648(0xffffffff80000000, double:NaN)
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 < 0) goto L20f
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 > 0) goto L20f
            int r4 = (int) r8
            int[] r5 = r0.blockSampleSizes
            if (r10 != 0) goto L1f9
            goto L1fe
        L1f9:
            int r6 = r10 + (-1)
            r6 = r5[r6]
            int r4 = r4 + r6
        L1fe:
            r5[r10] = r4
            int r11 = r11 + r4
            int r10 = r10 + 1
            r8 = r16
            r9 = r17
            r5 = r20
            r6 = r21
            r4 = 163(0xa3, float:2.28E-43)
            goto L161
        L20f:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "EBML lacing sample size out of range."
            r0.<init>(r1)
            throw r0
        L217:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "No valid varint length mask found"
            r0.<init>(r1)
            throw r0
        L21f:
            r20 = r5
            r21 = r6
            r16 = r8
            r17 = r9
            int[] r4 = r0.blockSampleSizes
            int r14 = r14 + (-1)
            int r5 = r0.blockTrackNumberLength
            int r2 = r2 - r5
            int r2 = r2 - r13
            int r2 = r2 - r11
            r4[r14] = r2
        L232:
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.scratch
            byte[] r2 = r2.data
            r4 = r2[r16]
            int r4 = r4 << 8
            r2 = r2[r17]
            r2 = r2 & r12
            r2 = r2 | r4
            long r4 = r0.clusterTimecodeUs
            long r8 = (long) r2
            long r8 = r0.scaleTimecodeToUs(r8)
            long r4 = r4 + r8
            r0.blockTimeUs = r4
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r0.scratch
            byte[] r2 = r2.data
            r2 = r2[r20]
            r4 = r2 & 8
            r5 = r21
            if (r4 != r5) goto L257
            r4 = r17
            goto L259
        L257:
            r4 = r16
        L259:
            int r5 = r3.type
            r6 = r20
            if (r5 == r6) goto L26c
            r5 = 163(0xa3, float:2.28E-43)
            if (r1 != r5) goto L269
            r5 = 128(0x80, float:1.8E-43)
            r2 = r2 & r5
            if (r2 != r5) goto L269
            goto L26c
        L269:
            r2 = r16
            goto L26e
        L26c:
            r2 = r17
        L26e:
            if (r4 == 0) goto L273
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L275
        L273:
            r4 = r16
        L275:
            r2 = r2 | r4
            r0.blockFlags = r2
            r6 = 2
            r0.blockState = r6
            r2 = r16
            r0.blockSampleIndex = r2
            r5 = 163(0xa3, float:2.28E-43)
            goto L291
        L282:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Unexpected lacing value: "
            java.lang.String r1 = F9.c.a(r11, r1)
            r0.<init>(r1)
            throw r0
        L28e:
            r17 = r9
            r5 = r4
        L291:
            if (r1 != r5) goto L2c3
        L293:
            int r1 = r0.blockSampleIndex
            int r2 = r0.blockSampleCount
            if (r1 >= r2) goto L2bf
            int[] r2 = r0.blockSampleSizes
            r1 = r2[r1]
            int r5 = r0.writeSampleData(r7, r3, r1)
            long r1 = r0.blockTimeUs
            int r4 = r0.blockSampleIndex
            int r6 = r3.defaultSampleDurationNs
            int r4 = r4 * r6
            int r4 = r4 / 1000
            long r8 = (long) r4
            long r1 = r1 + r8
            int r4 = r0.blockFlags
            r6 = 0
            r24 = r1
            r1 = r3
            r2 = r24
            r0.commitSampleToOutput(r1, r2, r4, r5, r6)
            int r2 = r0.blockSampleIndex
            int r2 = r2 + 1
            r0.blockSampleIndex = r2
            r3 = r1
            goto L293
        L2bf:
            r2 = 0
            r0.blockState = r2
            return
        L2c3:
            r1 = r3
        L2c4:
            int r2 = r0.blockSampleIndex
            int r3 = r0.blockSampleCount
            if (r2 >= r3) goto L2db
            int[] r3 = r0.blockSampleSizes
            r4 = r3[r2]
            int r4 = r0.writeSampleData(r7, r1, r4)
            r3[r2] = r4
            int r2 = r0.blockSampleIndex
            int r2 = r2 + 1
            r0.blockSampleIndex = r2
            goto L2c4
        L2db:
            return
    }

    public void endMasterElement(int r10) throws com.google.android.exoplayer2.ParserException {
            r9 = this;
            r0 = 160(0xa0, float:2.24E-43)
            if (r10 == r0) goto Le3
            r0 = 174(0xae, float:2.44E-43)
            if (r10 == r0) goto Lc3
            r0 = 19899(0x4dbb, float:2.7884E-41)
            r1 = 475249515(0x1c53bb6b, float:7.0056276E-22)
            if (r10 == r0) goto La9
            r0 = 25152(0x6240, float:3.5245E-41)
            if (r10 == r0) goto L7c
            r0 = 28032(0x6d80, float:3.9281E-41)
            if (r10 == r0) goto L69
            r0 = 357149030(0x1549a966, float:4.072526E-26)
            if (r10 == r0) goto L4c
            r0 = 374648427(0x1654ae6b, float:1.718026E-25)
            if (r10 == r0) goto L36
            if (r10 == r1) goto L25
            goto Le8
        L25:
            boolean r10 = r9.sentSeekMap
            if (r10 != 0) goto Le8
            com.google.android.exoplayer2.extractor.ExtractorOutput r10 = r9.extractorOutput
            com.google.android.exoplayer2.extractor.SeekMap r0 = r9.buildSeekMap()
            r10.seekMap(r0)
            r10 = 1
            r9.sentSeekMap = r10
            return
        L36:
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track> r10 = r9.tracks
            int r10 = r10.size()
            if (r10 == 0) goto L44
            com.google.android.exoplayer2.extractor.ExtractorOutput r9 = r9.extractorOutput
            r9.endTracks()
            return
        L44:
            com.google.android.exoplayer2.ParserException r9 = new com.google.android.exoplayer2.ParserException
            java.lang.String r10 = "No valid tracks were found"
            r9.<init>(r10)
            throw r9
        L4c:
            long r0 = r9.timecodeScale
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 != 0) goto L5c
            r0 = 1000000(0xf4240, double:4.940656E-318)
            r9.timecodeScale = r0
        L5c:
            long r0 = r9.durationTimecode
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 == 0) goto Le8
            long r0 = r9.scaleTimecodeToUs(r0)
            r9.durationUs = r0
            return
        L69:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r9 = r9.currentTrack
            boolean r10 = r9.hasContentEncryption
            if (r10 == 0) goto Le8
            byte[] r9 = r9.sampleStrippedBytes
            if (r9 != 0) goto L74
            goto Le8
        L74:
            com.google.android.exoplayer2.ParserException r9 = new com.google.android.exoplayer2.ParserException
            java.lang.String r10 = "Combining encryption and compression is not supported"
            r9.<init>(r10)
            throw r9
        L7c:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r10 = r9.currentTrack
            boolean r0 = r10.hasContentEncryption
            if (r0 == 0) goto Le8
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData r0 = r10.cryptoData
            if (r0 == 0) goto La1
            com.google.android.exoplayer2.drm.DrmInitData r0 = new com.google.android.exoplayer2.drm.DrmInitData
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r1 = new com.google.android.exoplayer2.drm.DrmInitData$SchemeData
            java.util.UUID r2 = com.google.android.exoplayer2.C.UUID_NIL
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r9 = r9.currentTrack
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData r9 = r9.cryptoData
            byte[] r9 = r9.encryptionKey
            java.lang.String r3 = "video/webm"
            r1.<init>(r2, r3, r9)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData[] r9 = new com.google.android.exoplayer2.drm.DrmInitData.SchemeData[]{r1}
            r0.<init>(r9)
            r10.drmInitData = r0
            return
        La1:
            com.google.android.exoplayer2.ParserException r9 = new com.google.android.exoplayer2.ParserException
            java.lang.String r10 = "Encrypted Track found but ContentEncKeyID was not found"
            r9.<init>(r10)
            throw r9
        La9:
            int r10 = r9.seekEntryId
            r0 = -1
            if (r10 == r0) goto Lbb
            long r2 = r9.seekEntryPosition
            r4 = -1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lbb
            if (r10 != r1) goto Le8
            r9.cuesContentPosition = r2
            return
        Lbb:
            com.google.android.exoplayer2.ParserException r9 = new com.google.android.exoplayer2.ParserException
            java.lang.String r10 = "Mandatory element SeekID or SeekPosition not found"
            r9.<init>(r10)
            throw r9
        Lc3:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r10 = r9.currentTrack
            java.lang.String r10 = r10.codecId
            boolean r10 = isCodecSupported(r10)
            if (r10 == 0) goto Ldf
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r10 = r9.currentTrack
            com.google.android.exoplayer2.extractor.ExtractorOutput r0 = r9.extractorOutput
            int r1 = r10.number
            r10.initializeOutput(r0, r1)
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track> r10 = r9.tracks
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r0 = r9.currentTrack
            int r1 = r0.number
            r10.put(r1, r0)
        Ldf:
            r10 = 0
            r9.currentTrack = r10
            return
        Le3:
            int r10 = r9.blockState
            r0 = 2
            if (r10 == r0) goto Le9
        Le8:
            return
        Le9:
            r10 = 0
            r0 = r10
            r1 = r0
        Lec:
            int r2 = r9.blockSampleCount
            if (r0 >= r2) goto Lf8
            int[] r2 = r9.blockSampleSizes
            r2 = r2[r0]
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto Lec
        Lf8:
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track> r0 = r9.tracks
            int r2 = r9.blockTrackNumber
            java.lang.Object r0 = r0.get(r2)
            r3 = r0
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r3 = (com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track) r3
            r0 = r10
        L104:
            int r2 = r9.blockSampleCount
            if (r0 >= r2) goto L12a
            long r4 = r9.blockTimeUs
            int r2 = r3.defaultSampleDurationNs
            int r2 = r2 * r0
            int r2 = r2 / 1000
            long r6 = (long) r2
            long r4 = r4 + r6
            int r2 = r9.blockFlags
            if (r0 != 0) goto L11b
            boolean r6 = r9.blockHasReferenceBlock
            if (r6 != 0) goto L11b
            r2 = r2 | 1
        L11b:
            r6 = r2
            int[] r2 = r9.blockSampleSizes
            r7 = r2[r0]
            int r8 = r1 - r7
            r2 = r9
            r2.commitSampleToOutput(r3, r4, r6, r7, r8)
            int r0 = r0 + 1
            r1 = r8
            goto L104
        L12a:
            r2 = r9
            r2.blockState = r10
            return
    }

    public void floatElement(int r2, double r3) throws com.google.android.exoplayer2.ParserException {
            r1 = this;
            r0 = 181(0xb5, float:2.54E-43)
            if (r2 == r0) goto L61
            r0 = 17545(0x4489, float:2.4586E-41)
            if (r2 == r0) goto L5d
            switch(r2) {
                case 21969: goto L57;
                case 21970: goto L51;
                case 21971: goto L4b;
                case 21972: goto L45;
                case 21973: goto L3f;
                case 21974: goto L39;
                case 21975: goto L33;
                case 21976: goto L2d;
                case 21977: goto L27;
                case 21978: goto L21;
                default: goto Lb;
            }
        Lb:
            switch(r2) {
                case 30323: goto L1b;
                case 30324: goto L15;
                case 30325: goto Lf;
                default: goto Le;
            }
        Le:
            return
        Lf:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.projectionPoseRoll = r2
            return
        L15:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.projectionPosePitch = r2
            return
        L1b:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.projectionPoseYaw = r2
            return
        L21:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.minMasteringLuminance = r2
            return
        L27:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.maxMasteringLuminance = r2
            return
        L2d:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.whitePointChromaticityY = r2
            return
        L33:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.whitePointChromaticityX = r2
            return
        L39:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.primaryBChromaticityY = r2
            return
        L3f:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.primaryBChromaticityX = r2
            return
        L45:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.primaryGChromaticityY = r2
            return
        L4b:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.primaryGChromaticityX = r2
            return
        L51:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.primaryRChromaticityY = r2
            return
        L57:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            float r2 = (float) r3
            r1.primaryRChromaticityX = r2
            return
        L5d:
            long r2 = (long) r3
            r1.durationTimecode = r2
            return
        L61:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            int r2 = (int) r3
            r1.sampleRate = r2
            return
    }

    public int getElementType(int r1) {
            r0 = this;
            switch(r1) {
                case 131: goto Ld;
                case 134: goto Lb;
                case 136: goto Ld;
                case 155: goto Ld;
                case 159: goto Ld;
                case 160: goto L9;
                case 161: goto L7;
                case 163: goto L7;
                case 165: goto L7;
                case 166: goto L9;
                case 174: goto L9;
                case 176: goto Ld;
                case 179: goto Ld;
                case 181: goto L5;
                case 183: goto L9;
                case 186: goto Ld;
                case 187: goto L9;
                case 215: goto Ld;
                case 224: goto L9;
                case 225: goto L9;
                case 231: goto Ld;
                case 238: goto Ld;
                case 241: goto Ld;
                case 251: goto Ld;
                case 16980: goto Ld;
                case 16981: goto L7;
                case 17026: goto Lb;
                case 17029: goto Ld;
                case 17143: goto Ld;
                case 17545: goto L5;
                case 18401: goto Ld;
                case 18402: goto L7;
                case 18407: goto L9;
                case 18408: goto Ld;
                case 19899: goto L9;
                case 20529: goto Ld;
                case 20530: goto Ld;
                case 20532: goto L9;
                case 20533: goto L9;
                case 21358: goto Lb;
                case 21419: goto L7;
                case 21420: goto Ld;
                case 21432: goto Ld;
                case 21680: goto Ld;
                case 21682: goto Ld;
                case 21690: goto Ld;
                case 21930: goto Ld;
                case 21936: goto L9;
                case 21945: goto Ld;
                case 21946: goto Ld;
                case 21947: goto Ld;
                case 21948: goto Ld;
                case 21949: goto Ld;
                case 21968: goto L9;
                case 21969: goto L5;
                case 21970: goto L5;
                case 21971: goto L5;
                case 21972: goto L5;
                case 21973: goto L5;
                case 21974: goto L5;
                case 21975: goto L5;
                case 21976: goto L5;
                case 21977: goto L5;
                case 21978: goto L5;
                case 21998: goto Ld;
                case 22186: goto Ld;
                case 22203: goto Ld;
                case 25152: goto L9;
                case 25188: goto Ld;
                case 25506: goto L7;
                case 28032: goto L9;
                case 30113: goto L9;
                case 30320: goto L9;
                case 30321: goto Ld;
                case 30322: goto L7;
                case 30323: goto L5;
                case 30324: goto L5;
                case 30325: goto L5;
                case 2274716: goto Lb;
                case 2352003: goto Ld;
                case 2807729: goto Ld;
                case 290298740: goto L9;
                case 357149030: goto L9;
                case 374648427: goto L9;
                case 408125543: goto L9;
                case 440786851: goto L9;
                case 475249515: goto L9;
                case 524531317: goto L9;
                default: goto L3;
            }
        L3:
            r0 = 0
            return r0
        L5:
            r0 = 5
            return r0
        L7:
            r0 = 4
            return r0
        L9:
            r0 = 1
            return r0
        Lb:
            r0 = 3
            return r0
        Ld:
            r0 = 2
            return r0
    }

    public void handleBlockAdditionalData(com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track r2, int r3, com.google.android.exoplayer2.extractor.ExtractorInput r4, int r5) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
            r0 = 4
            if (r3 != r0) goto L1b
            java.lang.String r3 = "V_VP9"
            java.lang.String r2 = r2.codecId
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L1b
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r1.blockAdditionalData
            r2.reset(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r1.blockAdditionalData
            byte[] r1 = r1.data
            r2 = 0
            r4.readFully(r1, r2, r5)
            return
        L1b:
            r4.skipFully(r5)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final void init(com.google.android.exoplayer2.extractor.ExtractorOutput r1) {
            r0 = this;
            r0.extractorOutput = r1
            return
    }

    public void integerElement(int r8, long r9) throws com.google.android.exoplayer2.ParserException {
            r7 = this;
            r0 = 20529(0x5031, float:2.8767E-41)
            java.lang.String r1 = " not supported"
            if (r8 == r0) goto L202
            r0 = 20530(0x5032, float:2.8769E-41)
            r2 = 1
            if (r8 == r0) goto L1e6
            r0 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r8) {
                case 131: goto L1e0;
                case 136: goto L1d6;
                case 155: goto L1cf;
                case 159: goto L1c9;
                case 176: goto L1c3;
                case 179: goto L1b9;
                case 186: goto L1b3;
                case 215: goto L1ad;
                case 231: goto L1a6;
                case 238: goto L1a2;
                case 241: goto L196;
                case 251: goto L193;
                case 16980: goto L174;
                case 17029: goto L151;
                case 17143: goto L134;
                case 18401: goto L115;
                case 18408: goto Lf8;
                case 21420: goto Lf2;
                case 21432: goto Ld1;
                case 21680: goto Lcb;
                case 21682: goto Lc5;
                case 21690: goto Lbf;
                case 21930: goto Lb5;
                case 21998: goto Laf;
                case 22186: goto Laa;
                case 22203: goto La5;
                case 25188: goto L9f;
                case 30321: goto L80;
                case 2352003: goto L7a;
                case 2807729: goto L77;
                default: goto L13;
            }
        L13:
            r0 = 7
            r1 = 6
            switch(r8) {
                case 21945: goto L66;
                case 21946: goto L46;
                case 21947: goto L26;
                case 21948: goto L20;
                case 21949: goto L1a;
                default: goto L18;
            }
        L18:
            goto L208
        L1a:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.maxFrameAverageLuminance = r8
            return
        L20:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.maxContentLuminance = r8
            return
        L26:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.hasColorInfo = r6
            int r8 = (int) r9
            if (r8 == r6) goto L43
            r9 = 9
            if (r8 == r9) goto L40
            r9 = 4
            if (r8 == r9) goto L3d
            r9 = 5
            if (r8 == r9) goto L3d
            if (r8 == r1) goto L3d
            if (r8 == r0) goto L3d
            goto L208
        L3d:
            r7.colorSpace = r5
            return
        L40:
            r7.colorSpace = r1
            return
        L43:
            r7.colorSpace = r6
            return
        L46:
            int r8 = (int) r9
            if (r8 == r6) goto L61
            r9 = 16
            if (r8 == r9) goto L5c
            r9 = 18
            if (r8 == r9) goto L57
            if (r8 == r1) goto L61
            if (r8 == r0) goto L61
            goto L208
        L57:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.colorTransfer = r0
            return
        L5c:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.colorTransfer = r1
            return
        L61:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.colorTransfer = r4
            return
        L66:
            int r8 = (int) r9
            if (r8 == r6) goto L72
            if (r8 == r5) goto L6d
            goto L208
        L6d:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.colorRange = r6
            return
        L72:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.colorRange = r5
            return
        L77:
            r7.timecodeScale = r9
            return
        L7a:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.defaultSampleDurationNs = r8
            return
        L80:
            int r8 = (int) r9
            if (r8 == 0) goto L9a
            if (r8 == r6) goto L95
            if (r8 == r5) goto L90
            if (r8 == r4) goto L8b
            goto L208
        L8b:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.projectionType = r4
            return
        L90:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.projectionType = r5
            return
        L95:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.projectionType = r6
            return
        L9a:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.projectionType = r0
            return
        L9f:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.audioBitDepth = r8
            return
        La5:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.seekPreRollNs = r9
            return
        Laa:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.codecDelayNs = r9
            return
        Laf:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.maxBlockAdditionId = r8
            return
        Lb5:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r8 != 0) goto Lbc
            r0 = r6
        Lbc:
            r7.flagForced = r0
            return
        Lbf:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.displayHeight = r8
            return
        Lc5:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.displayUnit = r8
            return
        Lcb:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.displayWidth = r8
            return
        Ld1:
            int r8 = (int) r9
            if (r8 == 0) goto Led
            if (r8 == r6) goto Le8
            if (r8 == r4) goto Le3
            r9 = 15
            if (r8 == r9) goto Lde
            goto L208
        Lde:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.stereoMode = r4
            return
        Le3:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.stereoMode = r6
            return
        Le8:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.stereoMode = r5
            return
        Led:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            r7.stereoMode = r0
            return
        Lf2:
            long r0 = r7.segmentContentPosition
            long r9 = r9 + r0
            r7.seekEntryPosition = r9
            return
        Lf8:
            int r7 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r7 != 0) goto Lfe
            goto L208
        Lfe:
            com.google.android.exoplayer2.ParserException r7 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "AESSettingsCipherMode "
            r8.<init>(r0)
            r8.append(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L115:
            r7 = 5
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 != 0) goto L11d
            goto L208
        L11d:
            com.google.android.exoplayer2.ParserException r7 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "ContentEncAlgo "
            r8.<init>(r0)
            r8.append(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L134:
            int r7 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r7 != 0) goto L13a
            goto L208
        L13a:
            com.google.android.exoplayer2.ParserException r7 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "EBMLReadVersion "
            r8.<init>(r0)
            r8.append(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L151:
            int r7 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r7 < 0) goto L15d
            r7 = 2
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 > 0) goto L15d
            goto L208
        L15d:
            com.google.android.exoplayer2.ParserException r7 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "DocTypeReadVersion "
            r8.<init>(r0)
            r8.append(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L174:
            r7 = 3
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 != 0) goto L17c
            goto L208
        L17c:
            com.google.android.exoplayer2.ParserException r7 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "ContentCompAlgo "
            r8.<init>(r0)
            r8.append(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L193:
            r7.blockHasReferenceBlock = r6
            return
        L196:
            boolean r8 = r7.seenClusterPositionForCurrentCuePoint
            if (r8 != 0) goto L208
            com.google.android.exoplayer2.util.LongArray r8 = r7.cueClusterPositions
            r8.add(r9)
            r7.seenClusterPositionForCurrentCuePoint = r6
            return
        L1a2:
            int r8 = (int) r9
            r7.blockAdditionalId = r8
            return
        L1a6:
            long r8 = r7.scaleTimecodeToUs(r9)
            r7.clusterTimecodeUs = r8
            return
        L1ad:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.number = r8
            return
        L1b3:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.height = r8
            return
        L1b9:
            com.google.android.exoplayer2.util.LongArray r8 = r7.cueTimesUs
            long r9 = r7.scaleTimecodeToUs(r9)
            r8.add(r9)
            return
        L1c3:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.width = r8
            return
        L1c9:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.channelCount = r8
            return
        L1cf:
            long r8 = r7.scaleTimecodeToUs(r9)
            r7.blockDurationUs = r8
            return
        L1d6:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r8 != 0) goto L1dd
            r0 = r6
        L1dd:
            r7.flagDefault = r0
            return
        L1e0:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r7 = r7.currentTrack
            int r8 = (int) r9
            r7.type = r8
            return
        L1e6:
            int r7 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r7 != 0) goto L1eb
            goto L208
        L1eb:
            com.google.android.exoplayer2.ParserException r7 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "ContentEncodingScope "
            r8.<init>(r0)
            r8.append(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L202:
            r7 = 0
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 != 0) goto L209
        L208:
            return
        L209:
            com.google.android.exoplayer2.ParserException r7 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "ContentEncodingOrder "
            r8.<init>(r0)
            r8.append(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    public boolean isLevel1Element(int r1) {
            r0 = this;
            r0 = 357149030(0x1549a966, float:4.072526E-26)
            if (r1 == r0) goto L17
            r0 = 524531317(0x1f43b675, float:4.144378E-20)
            if (r1 == r0) goto L17
            r0 = 475249515(0x1c53bb6b, float:7.0056276E-22)
            if (r1 == r0) goto L17
            r0 = 374648427(0x1654ae6b, float:1.718026E-25)
            if (r1 != r0) goto L15
            goto L17
        L15:
            r0 = 0
            return r0
        L17:
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final int read(com.google.android.exoplayer2.extractor.ExtractorInput r6, com.google.android.exoplayer2.extractor.PositionHolder r7) throws java.io.IOException, java.lang.InterruptedException {
            r5 = this;
            r0 = 0
            r5.haveOutputSample = r0
            r1 = 1
            r2 = r1
        L5:
            if (r2 == 0) goto L1e
            boolean r3 = r5.haveOutputSample
            if (r3 != 0) goto L1e
            com.google.android.exoplayer2.extractor.mkv.EbmlReader r2 = r5.reader
            boolean r2 = r2.read(r6)
            if (r2 == 0) goto L5
            long r3 = r6.getPosition()
            boolean r3 = r5.maybeSeekForCues(r7, r3)
            if (r3 == 0) goto L5
            return r1
        L1e:
            if (r2 != 0) goto L38
        L20:
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track> r6 = r5.tracks
            int r6 = r6.size()
            if (r0 >= r6) goto L36
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track> r6 = r5.tracks
            java.lang.Object r6 = r6.valueAt(r0)
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r6 = (com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track) r6
            r6.outputPendingSampleMetadata()
            int r0 = r0 + 1
            goto L20
        L36:
            r5 = -1
            return r5
        L38:
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long r1, long r3) {
            r0 = this;
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.clusterTimecodeUs = r1
            r1 = 0
            r0.blockState = r1
            com.google.android.exoplayer2.extractor.mkv.EbmlReader r2 = r0.reader
            r2.reset()
            com.google.android.exoplayer2.extractor.mkv.VarintReader r2 = r0.varintReader
            r2.reset()
            r0.resetWriteSampleData()
        L17:
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track> r2 = r0.tracks
            int r2 = r2.size()
            if (r1 >= r2) goto L2d
            android.util.SparseArray<com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track> r2 = r0.tracks
            java.lang.Object r2 = r2.valueAt(r1)
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r2 = (com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track) r2
            r2.reset()
            int r1 = r1 + 1
            goto L17
        L2d:
            return
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public final boolean sniff(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException {
            r0 = this;
            com.google.android.exoplayer2.extractor.mkv.Sniffer r0 = new com.google.android.exoplayer2.extractor.mkv.Sniffer
            r0.<init>()
            boolean r0 = r0.sniff(r1)
            return r0
    }

    public void startMasterElement(int r6, long r7, long r9) throws com.google.android.exoplayer2.ParserException {
            r5 = this;
            r0 = 160(0xa0, float:2.24E-43)
            r1 = 0
            if (r6 == r0) goto L8f
            r0 = 174(0xae, float:2.44E-43)
            if (r6 == r0) goto L86
            r0 = 187(0xbb, float:2.62E-43)
            if (r6 == r0) goto L83
            r0 = 19899(0x4dbb, float:2.7884E-41)
            r1 = -1
            if (r6 == r0) goto L7d
            r0 = 20533(0x5035, float:2.8773E-41)
            r3 = 1
            if (r6 == r0) goto L78
            r0 = 21968(0x55d0, float:3.0784E-41)
            if (r6 == r0) goto L73
            r0 = 408125543(0x18538067, float:2.7335937E-24)
            if (r6 == r0) goto L5b
            r7 = 475249515(0x1c53bb6b, float:7.0056276E-22)
            if (r6 == r7) goto L4c
            r7 = 524531317(0x1f43b675, float:4.144378E-20)
            if (r6 == r7) goto L2c
            goto L4b
        L2c:
            boolean r6 = r5.sentSeekMap
            if (r6 != 0) goto L4b
            boolean r6 = r5.seekForCuesEnabled
            if (r6 == 0) goto L3d
            long r6 = r5.cuesContentPosition
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 == 0) goto L3d
            r5.seekForCues = r3
            return
        L3d:
            com.google.android.exoplayer2.extractor.ExtractorOutput r6 = r5.extractorOutput
            com.google.android.exoplayer2.extractor.SeekMap$Unseekable r7 = new com.google.android.exoplayer2.extractor.SeekMap$Unseekable
            long r8 = r5.durationUs
            r7.<init>(r8)
            r6.seekMap(r7)
            r5.sentSeekMap = r3
        L4b:
            return
        L4c:
            com.google.android.exoplayer2.util.LongArray r6 = new com.google.android.exoplayer2.util.LongArray
            r6.<init>()
            r5.cueTimesUs = r6
            com.google.android.exoplayer2.util.LongArray r6 = new com.google.android.exoplayer2.util.LongArray
            r6.<init>()
            r5.cueClusterPositions = r6
            return
        L5b:
            long r3 = r5.segmentContentPosition
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 == 0) goto L6e
            int r6 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r6 != 0) goto L66
            goto L6e
        L66:
            com.google.android.exoplayer2.ParserException r5 = new com.google.android.exoplayer2.ParserException
            java.lang.String r6 = "Multiple Segment elements not supported"
            r5.<init>(r6)
            throw r5
        L6e:
            r5.segmentContentPosition = r7
            r5.segmentContentSize = r9
            return
        L73:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r5 = r5.currentTrack
            r5.hasColorInfo = r3
            return
        L78:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r5 = r5.currentTrack
            r5.hasContentEncryption = r3
            return
        L7d:
            r6 = -1
            r5.seekEntryId = r6
            r5.seekEntryPosition = r1
            return
        L83:
            r5.seenClusterPositionForCurrentCuePoint = r1
            return
        L86:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r6 = new com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track
            r7 = 0
            r6.<init>(r7)
            r5.currentTrack = r6
            return
        L8f:
            r5.blockHasReferenceBlock = r1
            return
    }

    public void stringElement(int r2, java.lang.String r3) throws com.google.android.exoplayer2.ParserException {
            r1 = this;
            r0 = 134(0x86, float:1.88E-43)
            if (r2 == r0) goto L3d
            r0 = 17026(0x4282, float:2.3859E-41)
            if (r2 == r0) goto L1d
            r0 = 21358(0x536e, float:2.9929E-41)
            if (r2 == r0) goto L18
            r0 = 2274716(0x22b59c, float:3.187556E-39)
            if (r2 == r0) goto L12
            goto L3c
        L12:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.Track.access$202(r1, r3)
            return
        L18:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            r1.name = r3
            return
        L1d:
            java.lang.String r1 = "webm"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3c
            java.lang.String r1 = "matroska"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L2e
            goto L3c
        L2e:
            com.google.android.exoplayer2.ParserException r1 = new com.google.android.exoplayer2.ParserException
            java.lang.String r2 = "DocType "
            java.lang.String r0 = " not supported"
            java.lang.String r2 = F9.j.c(r2, r3, r0)
            r1.<init>(r2)
            throw r1
        L3c:
            return
        L3d:
            com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor$Track r1 = r1.currentTrack
            r1.codecId = r3
            return
    }
}
