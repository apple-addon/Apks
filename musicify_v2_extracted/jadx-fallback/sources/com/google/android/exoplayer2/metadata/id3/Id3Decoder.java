package com.google.android.exoplayer2.metadata.id3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Id3Decoder implements com.google.android.exoplayer2.metadata.MetadataDecoder {
    private static final int FRAME_FLAG_V3_HAS_GROUP_IDENTIFIER = 32;
    private static final int FRAME_FLAG_V3_IS_COMPRESSED = 128;
    private static final int FRAME_FLAG_V3_IS_ENCRYPTED = 64;
    private static final int FRAME_FLAG_V4_HAS_DATA_LENGTH = 1;
    private static final int FRAME_FLAG_V4_HAS_GROUP_IDENTIFIER = 64;
    private static final int FRAME_FLAG_V4_IS_COMPRESSED = 8;
    private static final int FRAME_FLAG_V4_IS_ENCRYPTED = 4;
    private static final int FRAME_FLAG_V4_IS_UNSYNCHRONIZED = 2;
    public static final int ID3_HEADER_LENGTH = 10;
    public static final int ID3_TAG = 4801587;
    private static final int ID3_TEXT_ENCODING_ISO_8859_1 = 0;
    private static final int ID3_TEXT_ENCODING_UTF_16 = 1;
    private static final int ID3_TEXT_ENCODING_UTF_16BE = 2;
    private static final int ID3_TEXT_ENCODING_UTF_8 = 3;
    public static final com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate NO_FRAMES_PREDICATE = null;
    private static final java.lang.String TAG = "Id3Decoder";
    private final com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate framePredicate;

    /* JADX INFO: compiled from: MusicApp */
    public interface FramePredicate {
        boolean evaluate(int r1, int r2, int r3, int r4, int r5);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Id3Header {
        private final int framesSize;
        private final boolean isUnsynchronized;
        private final int majorVersion;

        public Id3Header(int r1, boolean r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.majorVersion = r1
                r0.isUnsynchronized = r2
                r0.framesSize = r3
                return
        }

        public static /* synthetic */ int access$000(com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header r0) {
                int r0 = r0.majorVersion
                return r0
        }

        public static /* synthetic */ int access$100(com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header r0) {
                int r0 = r0.framesSize
                return r0
        }

        public static /* synthetic */ boolean access$200(com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header r0) {
                boolean r0 = r0.isUnsynchronized
                return r0
        }
    }

    static {
            A.b r0 = new A.b
            r0.<init>()
            com.google.android.exoplayer2.metadata.id3.Id3Decoder.NO_FRAMES_PREDICATE = r0
            return
    }

    public Id3Decoder() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public Id3Decoder(com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate r1) {
            r0 = this;
            r0.<init>()
            r0.framePredicate = r1
            return
    }

    public static /* synthetic */ boolean a(int r0, int r1, int r2, int r3, int r4) {
            boolean r0 = lambda$static$0(r0, r1, r2, r3, r4)
            return r0
    }

    private static byte[] copyOfRangeIfValid(byte[] r0, int r1, int r2) {
            if (r2 > r1) goto L5
            byte[] r0 = com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY
            return r0
        L5:
            byte[] r0 = java.util.Arrays.copyOfRange(r0, r1, r2)
            return r0
    }

    private static com.google.android.exoplayer2.metadata.id3.ApicFrame decodeApicFrame(com.google.android.exoplayer2.util.ParsableByteArray r7, int r8, int r9) throws java.io.UnsupportedEncodingException {
            int r0 = r7.readUnsignedByte()
            java.lang.String r1 = getCharsetName(r0)
            int r8 = r8 + (-1)
            byte[] r2 = new byte[r8]
            r3 = 0
            r7.readBytes(r2, r3, r8)
            java.lang.String r7 = "ISO-8859-1"
            java.lang.String r4 = "image/"
            r5 = 2
            if (r9 != r5) goto L39
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r4)
            java.lang.String r4 = new java.lang.String
            r6 = 3
            r4.<init>(r2, r3, r6, r7)
            java.lang.String r7 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r4)
            r9.append(r7)
            java.lang.String r7 = r9.toString()
            java.lang.String r9 = "image/jpg"
            boolean r9 = r9.equals(r7)
            if (r9 == 0) goto L37
            java.lang.String r7 = "image/jpeg"
        L37:
            r9 = r5
            goto L53
        L39:
            int r9 = indexOfZeroByte(r2, r3)
            java.lang.String r6 = new java.lang.String
            r6.<init>(r2, r3, r9, r7)
            java.lang.String r7 = com.google.android.exoplayer2.util.Util.toLowerInvariant(r6)
            r3 = 47
            int r3 = r7.indexOf(r3)
            r6 = -1
            if (r3 != r6) goto L53
            java.lang.String r7 = r4.concat(r7)
        L53:
            int r3 = r9 + 1
            r3 = r2[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r9 = r9 + r5
            int r4 = indexOfEos(r2, r9, r0)
            java.lang.String r5 = new java.lang.String
            int r6 = r4 - r9
            r5.<init>(r2, r9, r6, r1)
            int r9 = delimiterLength(r0)
            int r4 = r4 + r9
            byte[] r8 = copyOfRangeIfValid(r2, r4, r8)
            com.google.android.exoplayer2.metadata.id3.ApicFrame r9 = new com.google.android.exoplayer2.metadata.id3.ApicFrame
            r9.<init>(r7, r5, r3, r8)
            return r9
    }

    private static com.google.android.exoplayer2.metadata.id3.BinaryFrame decodeBinaryFrame(com.google.android.exoplayer2.util.ParsableByteArray r2, int r3, java.lang.String r4) {
            byte[] r0 = new byte[r3]
            r1 = 0
            r2.readBytes(r0, r1, r3)
            com.google.android.exoplayer2.metadata.id3.BinaryFrame r2 = new com.google.android.exoplayer2.metadata.id3.BinaryFrame
            r2.<init>(r4, r0)
            return r2
    }

    private static com.google.android.exoplayer2.metadata.id3.ChapterFrame decodeChapterFrame(com.google.android.exoplayer2.util.ParsableByteArray r14, int r15, int r16, boolean r17, int r18, com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate r19) throws java.io.UnsupportedEncodingException {
            int r0 = r14.getPosition()
            byte[] r1 = r14.data
            int r1 = indexOfZeroByte(r1, r0)
            java.lang.String r3 = new java.lang.String
            byte[] r2 = r14.data
            int r4 = r1 - r0
            java.lang.String r5 = "ISO-8859-1"
            r3.<init>(r2, r0, r4, r5)
            int r1 = r1 + 1
            r14.setPosition(r1)
            int r4 = r14.readInt()
            int r5 = r14.readInt()
            long r1 = r14.readUnsignedInt()
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r8 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            r9 = -1
            if (r8 != 0) goto L32
            r1 = r9
        L32:
            long r11 = r14.readUnsignedInt()
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 != 0) goto L3c
            r8 = r9
            goto L3d
        L3c:
            r8 = r11
        L3d:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            int r0 = r0 + r15
        L43:
            int r7 = r14.getPosition()
            if (r7 >= r0) goto L5b
            r7 = r16
            r10 = r17
            r11 = r18
            r12 = r19
            com.google.android.exoplayer2.metadata.id3.Id3Frame r13 = decodeFrame(r7, r14, r10, r11, r12)
            if (r13 == 0) goto L43
            r6.add(r13)
            goto L43
        L5b:
            int r14 = r6.size()
            com.google.android.exoplayer2.metadata.id3.Id3Frame[] r10 = new com.google.android.exoplayer2.metadata.id3.Id3Frame[r14]
            r6.toArray(r10)
            r6 = r1
            com.google.android.exoplayer2.metadata.id3.ChapterFrame r2 = new com.google.android.exoplayer2.metadata.id3.ChapterFrame
            r2.<init>(r3, r4, r5, r6, r8, r10)
            return r2
    }

    private static com.google.android.exoplayer2.metadata.id3.ChapterTocFrame decodeChapterTOCFrame(com.google.android.exoplayer2.util.ParsableByteArray r14, int r15, int r16, boolean r17, int r18, com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate r19) throws java.io.UnsupportedEncodingException {
            int r0 = r14.getPosition()
            byte[] r1 = r14.data
            int r1 = indexOfZeroByte(r1, r0)
            java.lang.String r2 = new java.lang.String
            byte[] r3 = r14.data
            int r4 = r1 - r0
            java.lang.String r5 = "ISO-8859-1"
            r2.<init>(r3, r0, r4, r5)
            r3 = 1
            int r1 = r1 + r3
            r14.setPosition(r1)
            int r1 = r14.readUnsignedByte()
            r4 = r1 & 2
            r6 = 0
            if (r4 == 0) goto L25
            r4 = r3
            goto L26
        L25:
            r4 = r6
        L26:
            r1 = r1 & r3
            if (r1 == 0) goto L2b
            r1 = r3
            goto L2c
        L2b:
            r1 = r6
        L2c:
            int r7 = r14.readUnsignedByte()
            java.lang.String[] r8 = new java.lang.String[r7]
        L32:
            if (r6 >= r7) goto L50
            int r9 = r14.getPosition()
            byte[] r10 = r14.data
            int r10 = indexOfZeroByte(r10, r9)
            java.lang.String r11 = new java.lang.String
            byte[] r12 = r14.data
            int r13 = r10 - r9
            r11.<init>(r12, r9, r13, r5)
            r8[r6] = r11
            int r10 = r10 + r3
            r14.setPosition(r10)
            int r6 = r6 + 1
            goto L32
        L50:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r0 = r0 + r15
        L56:
            int r5 = r14.getPosition()
            if (r5 >= r0) goto L6e
            r5 = r16
            r6 = r17
            r7 = r18
            r9 = r19
            com.google.android.exoplayer2.metadata.id3.Id3Frame r10 = decodeFrame(r5, r14, r6, r7, r9)
            if (r10 == 0) goto L56
            r3.add(r10)
            goto L56
        L6e:
            int r14 = r3.size()
            com.google.android.exoplayer2.metadata.id3.Id3Frame[] r14 = new com.google.android.exoplayer2.metadata.id3.Id3Frame[r14]
            r3.toArray(r14)
            com.google.android.exoplayer2.metadata.id3.ChapterTocFrame r0 = new com.google.android.exoplayer2.metadata.id3.ChapterTocFrame
            r19 = r14
            r14 = r0
            r17 = r1
            r15 = r2
            r16 = r4
            r18 = r8
            r14.<init>(r15, r16, r17, r18, r19)
            return r14
    }

    private static com.google.android.exoplayer2.metadata.id3.CommentFrame decodeCommentFrame(com.google.android.exoplayer2.util.ParsableByteArray r7, int r8) throws java.io.UnsupportedEncodingException {
            r0 = 4
            if (r8 >= r0) goto L5
            r7 = 0
            return r7
        L5:
            int r1 = r7.readUnsignedByte()
            java.lang.String r2 = getCharsetName(r1)
            r3 = 3
            byte[] r4 = new byte[r3]
            r5 = 0
            r7.readBytes(r4, r5, r3)
            java.lang.String r6 = new java.lang.String
            r6.<init>(r4, r5, r3)
            int r8 = r8 - r0
            byte[] r0 = new byte[r8]
            r7.readBytes(r0, r5, r8)
            int r7 = indexOfEos(r0, r5, r1)
            java.lang.String r8 = new java.lang.String
            r8.<init>(r0, r5, r7, r2)
            int r3 = delimiterLength(r1)
            int r7 = r7 + r3
            int r1 = indexOfEos(r0, r7, r1)
            java.lang.String r7 = decodeStringIfValid(r0, r7, r1, r2)
            com.google.android.exoplayer2.metadata.id3.CommentFrame r0 = new com.google.android.exoplayer2.metadata.id3.CommentFrame
            r0.<init>(r6, r8, r7)
            return r0
    }

    private static com.google.android.exoplayer2.metadata.id3.Id3Frame decodeFrame(int r19, com.google.android.exoplayer2.util.ParsableByteArray r20, boolean r21, int r22, com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate r23) {
            r3 = r19
            r6 = r20
            java.lang.String r7 = "Failed to decode frame: id="
            int r2 = r6.readUnsignedByte()
            int r0 = r6.readUnsignedByte()
            int r4 = r6.readUnsignedByte()
            r8 = 0
            r9 = 3
            if (r3 < r9) goto L1c
            int r1 = r6.readUnsignedByte()
            r5 = r1
            goto L1d
        L1c:
            r5 = r8
        L1d:
            r10 = 4
            if (r3 != r10) goto L3f
            int r1 = r6.readUnsignedIntToInt()
            if (r21 != 0) goto L3d
            r11 = r1 & 255(0xff, float:3.57E-43)
            int r12 = r1 >> 8
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 7
            r11 = r11 | r12
            int r12 = r1 >> 16
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r12 = r12 << 14
            r11 = r11 | r12
            int r1 = r1 >> 24
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 21
            r1 = r1 | r11
        L3d:
            r11 = r1
            goto L4b
        L3f:
            if (r3 != r9) goto L46
            int r1 = r6.readUnsignedIntToInt()
            goto L3d
        L46:
            int r1 = r6.readUnsignedInt24()
            goto L3d
        L4b:
            if (r3 < r9) goto L53
            int r1 = r6.readUnsignedShort()
            r12 = r1
            goto L54
        L53:
            r12 = r8
        L54:
            r13 = 0
            if (r2 != 0) goto L69
            if (r0 != 0) goto L69
            if (r4 != 0) goto L69
            if (r5 != 0) goto L69
            if (r11 != 0) goto L69
            if (r12 != 0) goto L69
            int r0 = r6.limit()
            r6.setPosition(r0)
            return r13
        L69:
            int r1 = r6.getPosition()
            int r14 = r1 + r11
            int r1 = r6.limit()
            java.lang.String r15 = "Id3Decoder"
            if (r14 <= r1) goto L84
            java.lang.String r0 = "Frame size exceeds remaining tag data"
            com.google.android.exoplayer2.util.Log.w(r15, r0)
            int r0 = r6.limit()
            r6.setPosition(r0)
            return r13
        L84:
            if (r23 == 0) goto L9a
            r1 = r3
            r3 = r0
            r0 = r23
            boolean r16 = r0.evaluate(r1, r2, r3, r4, r5)
            r0 = r3
            r3 = r1
            r1 = r0
            r0 = r2
            r2 = r4
            r4 = r5
            if (r16 != 0) goto L9e
            r6.setPosition(r14)
            return r13
        L9a:
            r1 = r0
            r0 = r2
            r2 = r4
            r4 = r5
        L9e:
            r5 = 1
            if (r3 != r9) goto Lbc
            r9 = r12 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto La7
            r9 = r5
            goto La8
        La7:
            r9 = r8
        La8:
            r16 = r12 & 64
            if (r16 == 0) goto Laf
            r16 = r5
            goto Lb1
        Laf:
            r16 = r8
        Lb1:
            r12 = r12 & 32
            if (r12 == 0) goto Lb7
            r12 = r5
            goto Lb8
        Lb7:
            r12 = r8
        Lb8:
            r18 = r8
            r8 = r9
            goto Lf1
        Lbc:
            if (r3 != r10) goto Leb
            r9 = r12 & 64
            if (r9 == 0) goto Lc4
            r9 = r5
            goto Lc5
        Lc4:
            r9 = r8
        Lc5:
            r16 = r12 & 8
            if (r16 == 0) goto Lcc
            r16 = r5
            goto Lce
        Lcc:
            r16 = r8
        Lce:
            r17 = r12 & 4
            if (r17 == 0) goto Ld5
            r17 = r5
            goto Ld7
        Ld5:
            r17 = r8
        Ld7:
            r18 = r12 & 2
            if (r18 == 0) goto Lde
            r18 = r5
            goto Le0
        Lde:
            r18 = r8
        Le0:
            r12 = r12 & r5
            if (r12 == 0) goto Le4
            r8 = r5
        Le4:
            r12 = r9
            r9 = r8
            r8 = r16
            r16 = r17
            goto Lf1
        Leb:
            r9 = r8
            r12 = r9
            r16 = r12
            r18 = r16
        Lf1:
            if (r8 != 0) goto Lf5
            if (r16 == 0) goto Lfa
        Lf5:
            r1 = r6
            r16 = r13
            goto L251
        Lfa:
            if (r12 == 0) goto L101
            int r11 = r11 + (-1)
            r6.skipBytes(r5)
        L101:
            if (r9 == 0) goto L108
            int r11 = r11 + (-4)
            r6.skipBytes(r10)
        L108:
            if (r18 == 0) goto L10e
            int r11 = removeUnsynchronization(r6, r11)
        L10e:
            r5 = 2
            r8 = 84
            r9 = 88
            if (r0 != r8) goto L134
            if (r1 != r9) goto L134
            if (r2 != r9) goto L134
            if (r3 == r5) goto L11d
            if (r4 != r9) goto L134
        L11d:
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r5 = decodeTxxxFrame(r6, r11)     // Catch: java.lang.Throwable -> L12b java.io.UnsupportedEncodingException -> L12f
        L121:
            r10 = r11
            r11 = r2
            r2 = r10
            r10 = r1
            r12 = r4
            r1 = r6
            r16 = r13
            goto L223
        L12b:
            r0 = move-exception
            r1 = r6
            goto L24d
        L12f:
            r1 = r6
            r16 = r13
            goto L244
        L134:
            if (r0 != r8) goto L13f
            java.lang.String r5 = getFrameId(r3, r0, r1, r2, r4)     // Catch: java.lang.Throwable -> L12b java.io.UnsupportedEncodingException -> L12f
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r5 = decodeTextInformationFrame(r6, r11, r5)     // Catch: java.lang.Throwable -> L12b java.io.UnsupportedEncodingException -> L12f
            goto L121
        L13f:
            r10 = 87
            if (r0 != r10) goto L150
            if (r1 != r9) goto L150
            if (r2 != r9) goto L150
            if (r3 == r5) goto L14b
            if (r4 != r9) goto L150
        L14b:
            com.google.android.exoplayer2.metadata.id3.UrlLinkFrame r5 = decodeWxxxFrame(r6, r11)     // Catch: java.lang.Throwable -> L12b java.io.UnsupportedEncodingException -> L12f
            goto L121
        L150:
            if (r0 != r10) goto L15b
            java.lang.String r5 = getFrameId(r3, r0, r1, r2, r4)     // Catch: java.lang.Throwable -> L12b java.io.UnsupportedEncodingException -> L12f
            com.google.android.exoplayer2.metadata.id3.UrlLinkFrame r5 = decodeUrlLinkFrame(r6, r11, r5)     // Catch: java.lang.Throwable -> L12b java.io.UnsupportedEncodingException -> L12f
            goto L121
        L15b:
            r9 = 73
            r10 = 80
            if (r0 != r10) goto L170
            r12 = 82
            if (r1 != r12) goto L170
            if (r2 != r9) goto L170
            r12 = 86
            if (r4 != r12) goto L170
            com.google.android.exoplayer2.metadata.id3.PrivFrame r5 = decodePrivFrame(r6, r11)     // Catch: java.lang.Throwable -> L12b java.io.UnsupportedEncodingException -> L12f
            goto L121
        L170:
            r12 = 71
            r16 = r13
            r13 = 79
            if (r0 != r12) goto L193
            r12 = 69
            if (r1 != r12) goto L193
            if (r2 != r13) goto L193
            r12 = 66
            if (r4 == r12) goto L184
            if (r3 != r5) goto L193
        L184:
            com.google.android.exoplayer2.metadata.id3.GeobFrame r5 = decodeGeobFrame(r6, r11)     // Catch: java.lang.Throwable -> L12b java.io.UnsupportedEncodingException -> L190
        L188:
            r10 = r11
            r11 = r2
            r2 = r10
            r10 = r1
            r12 = r4
            r1 = r6
            goto L223
        L190:
            r1 = r6
            goto L244
        L193:
            r12 = 65
            r8 = 67
            if (r3 != r5) goto L1a0
            if (r0 != r10) goto L1ad
            if (r1 != r9) goto L1ad
            if (r2 != r8) goto L1ad
            goto L1a8
        L1a0:
            if (r0 != r12) goto L1ad
            if (r1 != r10) goto L1ad
            if (r2 != r9) goto L1ad
            if (r4 != r8) goto L1ad
        L1a8:
            com.google.android.exoplayer2.metadata.id3.ApicFrame r5 = decodeApicFrame(r6, r11, r3)     // Catch: java.lang.Throwable -> L12b java.io.UnsupportedEncodingException -> L190
            goto L188
        L1ad:
            r9 = 77
            if (r0 != r8) goto L1be
            if (r1 != r13) goto L1be
            if (r2 != r9) goto L1be
            if (r4 == r9) goto L1b9
            if (r3 != r5) goto L1be
        L1b9:
            com.google.android.exoplayer2.metadata.id3.CommentFrame r5 = decodeCommentFrame(r6, r11)     // Catch: java.lang.Throwable -> L12b java.io.UnsupportedEncodingException -> L190
            goto L188
        L1be:
            if (r0 != r8) goto L1e6
            r5 = 72
            if (r1 != r5) goto L1e6
            if (r2 != r12) goto L1e6
            if (r4 != r10) goto L1e6
            r5 = r11
            r11 = r2
            r2 = r5
            r5 = r22
            r10 = r1
            r12 = r4
            r1 = r6
            r4 = r21
            r6 = r23
            com.google.android.exoplayer2.metadata.id3.ChapterFrame r5 = decodeChapterFrame(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L1dd java.io.UnsupportedEncodingException -> L1e2
            r3 = r19
            r1 = r20
            goto L223
        L1dd:
            r0 = move-exception
            r1 = r20
            goto L24d
        L1e2:
            r1 = r20
            goto L244
        L1e6:
            r10 = r11
            r11 = r2
            r2 = r10
            r10 = r1
            r12 = r4
            if (r0 != r8) goto L206
            r1 = 84
            if (r10 != r1) goto L206
            if (r11 != r13) goto L206
            if (r12 != r8) goto L206
            r3 = r19
            r1 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            com.google.android.exoplayer2.metadata.id3.ChapterTocFrame r5 = decodeChapterTOCFrame(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
            goto L223
        L204:
            r0 = move-exception
            goto L24d
        L206:
            r3 = r19
            r1 = r20
            if (r0 != r9) goto L21b
            r4 = 76
            if (r10 != r4) goto L21b
            if (r11 != r4) goto L21b
            r4 = 84
            if (r12 != r4) goto L21b
            com.google.android.exoplayer2.metadata.id3.MlltFrame r5 = decodeMlltFrame(r1, r2)     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
            goto L223
        L21b:
            java.lang.String r4 = getFrameId(r3, r0, r10, r11, r12)     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
            com.google.android.exoplayer2.metadata.id3.BinaryFrame r5 = decodeBinaryFrame(r1, r2, r4)     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
        L223:
            if (r5 != 0) goto L240
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
            java.lang.String r0 = getFrameId(r3, r0, r10, r11, r12)     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
            r4.append(r0)     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
            java.lang.String r0 = ", frameSize="
            r4.append(r0)     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
            r4.append(r2)     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
            com.google.android.exoplayer2.util.Log.w(r15, r0)     // Catch: java.lang.Throwable -> L204 java.io.UnsupportedEncodingException -> L244
        L240:
            r1.setPosition(r14)
            return r5
        L244:
            java.lang.String r0 = "Unsupported character encoding"
            com.google.android.exoplayer2.util.Log.w(r15, r0)     // Catch: java.lang.Throwable -> L204
            r1.setPosition(r14)
            return r16
        L24d:
            r1.setPosition(r14)
            throw r0
        L251:
            java.lang.String r0 = "Skipping unsupported compressed or encrypted frame"
            com.google.android.exoplayer2.util.Log.w(r15, r0)
            r1.setPosition(r14)
            return r16
    }

    private static com.google.android.exoplayer2.metadata.id3.GeobFrame decodeGeobFrame(com.google.android.exoplayer2.util.ParsableByteArray r6, int r7) throws java.io.UnsupportedEncodingException {
            int r0 = r6.readUnsignedByte()
            java.lang.String r1 = getCharsetName(r0)
            int r7 = r7 + (-1)
            byte[] r2 = new byte[r7]
            r3 = 0
            r6.readBytes(r2, r3, r7)
            int r6 = indexOfZeroByte(r2, r3)
            java.lang.String r4 = new java.lang.String
            java.lang.String r5 = "ISO-8859-1"
            r4.<init>(r2, r3, r6, r5)
            int r6 = r6 + 1
            int r3 = indexOfEos(r2, r6, r0)
            java.lang.String r6 = decodeStringIfValid(r2, r6, r3, r1)
            int r5 = delimiterLength(r0)
            int r3 = r3 + r5
            int r5 = indexOfEos(r2, r3, r0)
            java.lang.String r1 = decodeStringIfValid(r2, r3, r5, r1)
            int r0 = delimiterLength(r0)
            int r5 = r5 + r0
            byte[] r7 = copyOfRangeIfValid(r2, r5, r7)
            com.google.android.exoplayer2.metadata.id3.GeobFrame r0 = new com.google.android.exoplayer2.metadata.id3.GeobFrame
            r0.<init>(r4, r6, r1, r7)
            return r0
    }

    private static com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header decodeHeader(com.google.android.exoplayer2.util.ParsableByteArray r8) {
            int r0 = r8.bytesLeft()
            r1 = 10
            r2 = 0
            java.lang.String r3 = "Id3Decoder"
            if (r0 >= r1) goto L11
            java.lang.String r8 = "Data too short to be an ID3 tag"
            com.google.android.exoplayer2.util.Log.w(r3, r8)
            return r2
        L11:
            int r0 = r8.readUnsignedInt24()
            r1 = 4801587(0x494433, float:6.728456E-39)
            if (r0 == r1) goto L32
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r0 = "%06X"
            java.lang.String r8 = java.lang.String.format(r0, r8)
            java.lang.String r0 = "Unexpected first three bytes of ID3 tag header: 0x"
            java.lang.String r8 = r0.concat(r8)
            com.google.android.exoplayer2.util.Log.w(r3, r8)
            return r2
        L32:
            int r0 = r8.readUnsignedByte()
            r1 = 1
            r8.skipBytes(r1)
            int r4 = r8.readUnsignedByte()
            int r5 = r8.readSynchSafeInt()
            r6 = 2
            r7 = 4
            if (r0 != r6) goto L50
            r8 = r4 & 64
            if (r8 == 0) goto L77
            java.lang.String r8 = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme"
            com.google.android.exoplayer2.util.Log.w(r3, r8)
            return r2
        L50:
            r6 = 3
            if (r0 != r6) goto L61
            r2 = r4 & 64
            if (r2 == 0) goto L77
            int r2 = r8.readInt()
            r8.skipBytes(r2)
            int r2 = r2 + r7
            int r5 = r5 - r2
            goto L77
        L61:
            if (r0 != r7) goto L85
            r2 = r4 & 64
            if (r2 == 0) goto L71
            int r2 = r8.readSynchSafeInt()
            int r3 = r2 + (-4)
            r8.skipBytes(r3)
            int r5 = r5 - r2
        L71:
            r8 = r4 & 16
            if (r8 == 0) goto L77
            int r5 = r5 + (-10)
        L77:
            if (r0 >= r7) goto L7e
            r8 = r4 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L7e
            goto L7f
        L7e:
            r1 = 0
        L7f:
            com.google.android.exoplayer2.metadata.id3.Id3Decoder$Id3Header r8 = new com.google.android.exoplayer2.metadata.id3.Id3Decoder$Id3Header
            r8.<init>(r0, r1, r5)
            return r8
        L85:
            java.lang.String r8 = "Skipped ID3 tag with unsupported majorVersion="
            J3.C1344j.g(r0, r8, r3)
            return r2
    }

    private static com.google.android.exoplayer2.metadata.id3.MlltFrame decodeMlltFrame(com.google.android.exoplayer2.util.ParsableByteArray r10, int r11) {
            int r1 = r10.readUnsignedShort()
            int r2 = r10.readUnsignedInt24()
            int r3 = r10.readUnsignedInt24()
            int r0 = r10.readUnsignedByte()
            int r4 = r10.readUnsignedByte()
            com.google.android.exoplayer2.util.ParsableBitArray r5 = new com.google.android.exoplayer2.util.ParsableBitArray
            r5.<init>()
            r5.reset(r10)
            int r11 = r11 + (-10)
            int r11 = r11 * 8
            int r10 = r0 + r4
            int r11 = r11 / r10
            r10 = r4
            int[] r4 = new int[r11]
            r6 = r5
            int[] r5 = new int[r11]
            r7 = 0
        L2a:
            if (r7 >= r11) goto L3b
            int r8 = r6.readBits(r0)
            int r9 = r6.readBits(r10)
            r4[r7] = r8
            r5[r7] = r9
            int r7 = r7 + 1
            goto L2a
        L3b:
            com.google.android.exoplayer2.metadata.id3.MlltFrame r0 = new com.google.android.exoplayer2.metadata.id3.MlltFrame
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    private static com.google.android.exoplayer2.metadata.id3.PrivFrame decodePrivFrame(com.google.android.exoplayer2.util.ParsableByteArray r4, int r5) throws java.io.UnsupportedEncodingException {
            byte[] r0 = new byte[r5]
            r1 = 0
            r4.readBytes(r0, r1, r5)
            int r4 = indexOfZeroByte(r0, r1)
            java.lang.String r2 = new java.lang.String
            java.lang.String r3 = "ISO-8859-1"
            r2.<init>(r0, r1, r4, r3)
            int r4 = r4 + 1
            byte[] r4 = copyOfRangeIfValid(r0, r4, r5)
            com.google.android.exoplayer2.metadata.id3.PrivFrame r5 = new com.google.android.exoplayer2.metadata.id3.PrivFrame
            r5.<init>(r2, r4)
            return r5
    }

    private static java.lang.String decodeStringIfValid(byte[] r1, int r2, int r3, java.lang.String r4) throws java.io.UnsupportedEncodingException {
            if (r3 <= r2) goto Ld
            int r0 = r1.length
            if (r3 <= r0) goto L6
            goto Ld
        L6:
            java.lang.String r0 = new java.lang.String
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3, r4)
            return r0
        Ld:
            java.lang.String r1 = ""
            return r1
    }

    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame decodeTextInformationFrame(com.google.android.exoplayer2.util.ParsableByteArray r5, int r6, java.lang.String r7) throws java.io.UnsupportedEncodingException {
            r0 = 0
            r1 = 1
            if (r6 >= r1) goto L5
            return r0
        L5:
            int r2 = r5.readUnsignedByte()
            java.lang.String r3 = getCharsetName(r2)
            int r6 = r6 - r1
            byte[] r1 = new byte[r6]
            r4 = 0
            r5.readBytes(r1, r4, r6)
            int r5 = indexOfEos(r1, r4, r2)
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r4, r5, r3)
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r5 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            r5.<init>(r7, r0, r6)
            return r5
    }

    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame decodeTxxxFrame(com.google.android.exoplayer2.util.ParsableByteArray r4, int r5) throws java.io.UnsupportedEncodingException {
            r0 = 1
            if (r5 >= r0) goto L5
            r4 = 0
            return r4
        L5:
            int r1 = r4.readUnsignedByte()
            java.lang.String r2 = getCharsetName(r1)
            int r5 = r5 - r0
            byte[] r0 = new byte[r5]
            r3 = 0
            r4.readBytes(r0, r3, r5)
            int r4 = indexOfEos(r0, r3, r1)
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r3, r4, r2)
            int r3 = delimiterLength(r1)
            int r4 = r4 + r3
            int r1 = indexOfEos(r0, r4, r1)
            java.lang.String r4 = decodeStringIfValid(r0, r4, r1, r2)
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r1 = "TXXX"
            r0.<init>(r1, r5, r4)
            return r0
    }

    private static com.google.android.exoplayer2.metadata.id3.UrlLinkFrame decodeUrlLinkFrame(com.google.android.exoplayer2.util.ParsableByteArray r3, int r4, java.lang.String r5) throws java.io.UnsupportedEncodingException {
            byte[] r0 = new byte[r4]
            r1 = 0
            r3.readBytes(r0, r1, r4)
            int r3 = indexOfZeroByte(r0, r1)
            java.lang.String r4 = new java.lang.String
            java.lang.String r2 = "ISO-8859-1"
            r4.<init>(r0, r1, r3, r2)
            com.google.android.exoplayer2.metadata.id3.UrlLinkFrame r3 = new com.google.android.exoplayer2.metadata.id3.UrlLinkFrame
            r0 = 0
            r3.<init>(r5, r0, r4)
            return r3
    }

    private static com.google.android.exoplayer2.metadata.id3.UrlLinkFrame decodeWxxxFrame(com.google.android.exoplayer2.util.ParsableByteArray r4, int r5) throws java.io.UnsupportedEncodingException {
            r0 = 1
            if (r5 >= r0) goto L5
            r4 = 0
            return r4
        L5:
            int r1 = r4.readUnsignedByte()
            java.lang.String r2 = getCharsetName(r1)
            int r5 = r5 - r0
            byte[] r0 = new byte[r5]
            r3 = 0
            r4.readBytes(r0, r3, r5)
            int r4 = indexOfEos(r0, r3, r1)
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r3, r4, r2)
            int r1 = delimiterLength(r1)
            int r4 = r4 + r1
            int r1 = indexOfZeroByte(r0, r4)
            java.lang.String r2 = "ISO-8859-1"
            java.lang.String r4 = decodeStringIfValid(r0, r4, r1, r2)
            com.google.android.exoplayer2.metadata.id3.UrlLinkFrame r0 = new com.google.android.exoplayer2.metadata.id3.UrlLinkFrame
            java.lang.String r1 = "WXXX"
            r0.<init>(r1, r5, r4)
            return r0
    }

    private static int delimiterLength(int r1) {
            if (r1 == 0) goto L8
            r0 = 3
            if (r1 != r0) goto L6
            goto L8
        L6:
            r1 = 2
            return r1
        L8:
            r1 = 1
            return r1
    }

    private static java.lang.String getCharsetName(int r1) {
            r0 = 1
            if (r1 == r0) goto L12
            r0 = 2
            if (r1 == r0) goto Lf
            r0 = 3
            if (r1 == r0) goto Lc
            java.lang.String r1 = "ISO-8859-1"
            return r1
        Lc:
            java.lang.String r1 = "UTF-8"
            return r1
        Lf:
            java.lang.String r1 = "UTF-16BE"
            return r1
        L12:
            java.lang.String r1 = "UTF-16"
            return r1
    }

    private static java.lang.String getFrameId(int r1, int r2, int r3, int r4, int r5) {
            r0 = 2
            if (r1 != r0) goto L1c
            java.util.Locale r1 = java.util.Locale.US
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4}
            java.lang.String r3 = "%c%c%c"
            java.lang.String r1 = java.lang.String.format(r1, r3, r2)
            return r1
        L1c:
            java.util.Locale r1 = java.util.Locale.US
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4, r5}
            java.lang.String r3 = "%c%c%c%c"
            java.lang.String r1 = java.lang.String.format(r1, r3, r2)
            return r1
    }

    private static int indexOfEos(byte[] r1, int r2, int r3) {
            int r2 = indexOfZeroByte(r1, r2)
            if (r3 == 0) goto L23
            r0 = 3
            if (r3 != r0) goto La
            goto L23
        La:
            int r3 = r1.length
            int r3 = r3 + (-1)
            if (r2 >= r3) goto L21
            int r3 = r2 % 2
            if (r3 != 0) goto L1a
            int r3 = r2 + 1
            r3 = r1[r3]
            if (r3 != 0) goto L1a
            return r2
        L1a:
            int r2 = r2 + 1
            int r2 = indexOfZeroByte(r1, r2)
            goto La
        L21:
            int r1 = r1.length
            return r1
        L23:
            return r2
    }

    private static int indexOfZeroByte(byte[] r1, int r2) {
        L0:
            int r0 = r1.length
            if (r2 >= r0) goto Lb
            r0 = r1[r2]
            if (r0 != 0) goto L8
            return r2
        L8:
            int r2 = r2 + 1
            goto L0
        Lb:
            int r1 = r1.length
            return r1
    }

    private static /* synthetic */ boolean lambda$static$0(int r0, int r1, int r2, int r3, int r4) {
            r0 = 0
            return r0
    }

    private static int removeUnsynchronization(com.google.android.exoplayer2.util.ParsableByteArray r5, int r6) {
            byte[] r0 = r5.data
            int r5 = r5.getPosition()
            r1 = r5
        L7:
            int r2 = r1 + 1
            int r3 = r5 + r6
            if (r2 >= r3) goto L27
            r3 = r0[r1]
            r4 = 255(0xff, float:3.57E-43)
            r3 = r3 & r4
            if (r3 != r4) goto L25
            r3 = r0[r2]
            if (r3 != 0) goto L25
            int r3 = r1 - r5
            int r1 = r1 + 2
            int r3 = r6 - r3
            int r3 = r3 + (-2)
            java.lang.System.arraycopy(r0, r1, r0, r2, r3)
            int r6 = r6 + (-1)
        L25:
            r1 = r2
            goto L7
        L27:
            return r6
    }

    private static boolean validateFrames(com.google.android.exoplayer2.util.ParsableByteArray r18, int r19, int r20, boolean r21) {
            r1 = r18
            r0 = r19
            int r2 = r1.getPosition()
        L8:
            int r3 = r1.bytesLeft()     // Catch: java.lang.Throwable -> L22
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L25
            int r7 = r1.readInt()     // Catch: java.lang.Throwable -> L22
            long r8 = r1.readUnsignedInt()     // Catch: java.lang.Throwable -> L22
            int r10 = r1.readUnsignedShort()     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r0 = move-exception
            goto Lb2
        L25:
            int r7 = r1.readUnsignedInt24()     // Catch: java.lang.Throwable -> L22
            int r8 = r1.readUnsignedInt24()     // Catch: java.lang.Throwable -> L22
            long r8 = (long) r8
            r10 = r6
        L2f:
            r11 = 0
            if (r7 != 0) goto L3d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3d
            if (r10 != 0) goto L3d
            r1.setPosition(r2)
            return r4
        L3d:
            r7 = 4
            if (r0 != r7) goto L6e
            if (r21 != 0) goto L6e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4e
            r1.setPosition(r2)
            return r6
        L4e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6e:
            if (r0 != r7) goto L7e
            r3 = r10 & 64
            if (r3 == 0) goto L76
            r3 = r4
            goto L77
        L76:
            r3 = r6
        L77:
            r7 = r10 & 1
            if (r7 == 0) goto L7c
            goto L8e
        L7c:
            r4 = r6
            goto L8e
        L7e:
            if (r0 != r3) goto L8c
            r3 = r10 & 32
            if (r3 == 0) goto L86
            r3 = r4
            goto L87
        L86:
            r3 = r6
        L87:
            r7 = r10 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L7c
            goto L8e
        L8c:
            r3 = r6
            r4 = r3
        L8e:
            if (r4 == 0) goto L92
            int r3 = r3 + 4
        L92:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L9b
            r1.setPosition(r2)
            return r6
        L9b:
            int r3 = r1.bytesLeft()     // Catch: java.lang.Throwable -> L22
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La8
            r1.setPosition(r2)
            return r6
        La8:
            int r3 = (int) r8
            r1.skipBytes(r3)     // Catch: java.lang.Throwable -> L22
            goto L8
        Lae:
            r1.setPosition(r2)
            return r4
        Lb2:
            r1.setPosition(r2)
            throw r0
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    public com.google.android.exoplayer2.metadata.Metadata decode(com.google.android.exoplayer2.metadata.MetadataInputBuffer r2) {
            r1 = this;
            java.nio.ByteBuffer r2 = r2.data
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            byte[] r0 = r2.array()
            int r2 = r2.limit()
            com.google.android.exoplayer2.metadata.Metadata r1 = r1.decode(r0, r2)
            return r1
    }

    public com.google.android.exoplayer2.metadata.Metadata decode(byte[] r7, int r8) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1.<init>(r7, r8)
            com.google.android.exoplayer2.metadata.id3.Id3Decoder$Id3Header r7 = decodeHeader(r1)
            r8 = 0
            if (r7 != 0) goto L12
            return r8
        L12:
            int r2 = r1.getPosition()
            int r3 = com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header.access$000(r7)
            r4 = 2
            if (r3 != r4) goto L1f
            r3 = 6
            goto L21
        L1f:
            r3 = 10
        L21:
            int r4 = com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header.access$100(r7)
            boolean r5 = com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header.access$200(r7)
            if (r5 == 0) goto L33
            int r4 = com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header.access$100(r7)
            int r4 = removeUnsynchronization(r1, r4)
        L33:
            int r2 = r2 + r4
            r1.setLimit(r2)
            int r2 = com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header.access$000(r7)
            r4 = 0
            boolean r2 = validateFrames(r1, r2, r3, r4)
            if (r2 != 0) goto L6a
            int r2 = com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header.access$000(r7)
            r4 = 4
            if (r2 != r4) goto L52
            r2 = 1
            boolean r4 = validateFrames(r1, r4, r3, r2)
            if (r4 == 0) goto L52
            r4 = r2
            goto L6a
        L52:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Failed to validate ID3 tag with majorVersion="
            r6.<init>(r0)
            int r7 = com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header.access$000(r7)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "Id3Decoder"
            com.google.android.exoplayer2.util.Log.w(r7, r6)
            return r8
        L6a:
            int r8 = r1.bytesLeft()
            if (r8 < r3) goto L80
            int r8 = com.google.android.exoplayer2.metadata.id3.Id3Decoder.Id3Header.access$000(r7)
            com.google.android.exoplayer2.metadata.id3.Id3Decoder$FramePredicate r2 = r6.framePredicate
            com.google.android.exoplayer2.metadata.id3.Id3Frame r8 = decodeFrame(r8, r1, r4, r3, r2)
            if (r8 == 0) goto L6a
            r0.add(r8)
            goto L6a
        L80:
            com.google.android.exoplayer2.metadata.Metadata r6 = new com.google.android.exoplayer2.metadata.Metadata
            r6.<init>(r0)
            return r6
    }
}
