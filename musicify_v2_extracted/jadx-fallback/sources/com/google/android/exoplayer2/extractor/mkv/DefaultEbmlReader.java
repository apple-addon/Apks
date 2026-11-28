package com.google.android.exoplayer2.extractor.mkv;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class DefaultEbmlReader implements com.google.android.exoplayer2.extractor.mkv.EbmlReader {
    private static final int ELEMENT_STATE_READ_CONTENT = 2;
    private static final int ELEMENT_STATE_READ_CONTENT_SIZE = 1;
    private static final int ELEMENT_STATE_READ_ID = 0;
    private static final int MAX_ID_BYTES = 4;
    private static final int MAX_INTEGER_ELEMENT_SIZE_BYTES = 8;
    private static final int MAX_LENGTH_BYTES = 8;
    private static final int VALID_FLOAT32_ELEMENT_SIZE_BYTES = 4;
    private static final int VALID_FLOAT64_ELEMENT_SIZE_BYTES = 8;
    private long elementContentSize;
    private int elementId;
    private int elementState;
    private final java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader.MasterElement> masterElementsStack;
    private com.google.android.exoplayer2.extractor.mkv.EbmlProcessor processor;
    private final byte[] scratch;
    private final com.google.android.exoplayer2.extractor.mkv.VarintReader varintReader;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class MasterElement {
        private final long elementEndPosition;
        private final int elementId;

        private MasterElement(int r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.elementId = r1
                r0.elementEndPosition = r2
                return
        }

        public /* synthetic */ MasterElement(int r1, long r2, com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader.AnonymousClass1 r4) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static /* synthetic */ long access$000(com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader.MasterElement r2) {
                long r0 = r2.elementEndPosition
                return r0
        }

        public static /* synthetic */ int access$100(com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader.MasterElement r0) {
                int r0 = r0.elementId
                return r0
        }
    }

    public DefaultEbmlReader() {
            r1 = this;
            r1.<init>()
            r0 = 8
            byte[] r0 = new byte[r0]
            r1.scratch = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r1.masterElementsStack = r0
            com.google.android.exoplayer2.extractor.mkv.VarintReader r0 = new com.google.android.exoplayer2.extractor.mkv.VarintReader
            r0.<init>()
            r1.varintReader = r0
            return
    }

    private long maybeResyncToNextLevel1Element(com.google.android.exoplayer2.extractor.ExtractorInput r5) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            r5.resetPeekPosition()
        L3:
            byte[] r0 = r4.scratch
            r1 = 0
            r2 = 4
            r5.peekFully(r0, r1, r2)
            byte[] r0 = r4.scratch
            r0 = r0[r1]
            int r0 = com.google.android.exoplayer2.extractor.mkv.VarintReader.parseUnsignedVarintLength(r0)
            r3 = -1
            if (r0 == r3) goto L2b
            if (r0 > r2) goto L2b
            byte[] r2 = r4.scratch
            long r1 = com.google.android.exoplayer2.extractor.mkv.VarintReader.assembleVarint(r2, r0, r1)
            int r1 = (int) r1
            com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r2 = r4.processor
            boolean r2 = r2.isLevel1Element(r1)
            if (r2 == 0) goto L2b
            r5.skipFully(r0)
            long r4 = (long) r1
            return r4
        L2b:
            r0 = 1
            r5.skipFully(r0)
            goto L3
    }

    private double readFloat(com.google.android.exoplayer2.extractor.ExtractorInput r2, int r3) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
            long r1 = r1.readInteger(r2, r3)
            r0 = 4
            if (r3 != r0) goto Le
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            double r1 = (double) r1
            return r1
        Le:
            double r1 = java.lang.Double.longBitsToDouble(r1)
            return r1
    }

    private long readInteger(com.google.android.exoplayer2.extractor.ExtractorInput r7, int r8) throws java.io.IOException, java.lang.InterruptedException {
            r6 = this;
            byte[] r0 = r6.scratch
            r1 = 0
            r7.readFully(r0, r1, r8)
            r2 = 0
        L8:
            if (r1 >= r8) goto L18
            r7 = 8
            long r2 = r2 << r7
            byte[] r7 = r6.scratch
            r7 = r7[r1]
            r7 = r7 & 255(0xff, float:3.57E-43)
            long r4 = (long) r7
            long r2 = r2 | r4
            int r1 = r1 + 1
            goto L8
        L18:
            return r2
    }

    private java.lang.String readString(com.google.android.exoplayer2.extractor.ExtractorInput r2, int r3) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
            if (r3 != 0) goto L5
            java.lang.String r1 = ""
            return r1
        L5:
            byte[] r1 = new byte[r3]
            r0 = 0
            r2.readFully(r1, r0, r3)
        Lb:
            if (r3 <= 0) goto L16
            int r2 = r3 + (-1)
            r2 = r1[r2]
            if (r2 != 0) goto L16
            int r3 = r3 + (-1)
            goto Lb
        L16:
            java.lang.String r2 = new java.lang.String
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    public void init(com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r1) {
            r0 = this;
            r0.processor = r1
            return
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    public boolean read(com.google.android.exoplayer2.extractor.ExtractorInput r12) throws java.io.IOException, java.lang.InterruptedException {
            r11 = this;
            com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r0 = r11.processor
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
        L5:
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader$MasterElement> r0 = r11.masterElementsStack
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 != 0) goto L34
            long r2 = r12.getPosition()
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader$MasterElement> r0 = r11.masterElementsStack
            java.lang.Object r0 = r0.peek()
            com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader$MasterElement r0 = (com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader.MasterElement) r0
            long r4 = com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader.MasterElement.access$000(r0)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L34
            com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r12 = r11.processor
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader$MasterElement> r11 = r11.masterElementsStack
            java.lang.Object r11 = r11.pop()
            com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader$MasterElement r11 = (com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader.MasterElement) r11
            int r11 = com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader.MasterElement.access$100(r11)
            r12.endMasterElement(r11)
            return r1
        L34:
            int r0 = r11.elementState
            r2 = 4
            r3 = 0
            if (r0 != 0) goto L56
            com.google.android.exoplayer2.extractor.mkv.VarintReader r0 = r11.varintReader
            long r4 = r0.readUnsignedVarint(r12, r1, r3, r2)
            r6 = -2
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L4a
            long r4 = r11.maybeResyncToNextLevel1Element(r12)
        L4a:
            r6 = -1
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L51
            return r3
        L51:
            int r0 = (int) r4
            r11.elementId = r0
            r11.elementState = r1
        L56:
            int r0 = r11.elementState
            r4 = 2
            if (r0 != r1) goto L67
            com.google.android.exoplayer2.extractor.mkv.VarintReader r0 = r11.varintReader
            r5 = 8
            long r5 = r0.readUnsignedVarint(r12, r3, r1, r5)
            r11.elementContentSize = r5
            r11.elementState = r4
        L67:
            com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r0 = r11.processor
            int r5 = r11.elementId
            int r0 = r0.getElementType(r5)
            if (r0 == 0) goto L143
            if (r0 == r1) goto L123
            r5 = 8
            if (r0 == r4) goto Lf8
            r4 = 3
            if (r0 == r4) goto Lca
            if (r0 == r2) goto Lbd
            r2 = 5
            if (r0 != r2) goto Lb1
            long r7 = r11.elementContentSize
            r9 = 4
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto La2
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 != 0) goto L8c
            goto La2
        L8c:
            com.google.android.exoplayer2.ParserException r12 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid float size: "
            r0.<init>(r1)
            long r1 = r11.elementContentSize
            r0.append(r1)
            java.lang.String r11 = r0.toString()
            r12.<init>(r11)
            throw r12
        La2:
            com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r0 = r11.processor
            int r2 = r11.elementId
            int r4 = (int) r7
            double r4 = r11.readFloat(r12, r4)
            r0.floatElement(r2, r4)
            r11.elementState = r3
            return r1
        Lb1:
            com.google.android.exoplayer2.ParserException r11 = new com.google.android.exoplayer2.ParserException
            java.lang.String r12 = "Invalid element type "
            java.lang.String r12 = F9.c.a(r0, r12)
            r11.<init>(r12)
            throw r11
        Lbd:
            com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r0 = r11.processor
            int r2 = r11.elementId
            long r4 = r11.elementContentSize
            int r4 = (int) r4
            r0.binaryElement(r2, r4, r12)
            r11.elementState = r3
            return r1
        Lca:
            long r4 = r11.elementContentSize
            r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 > 0) goto Le2
            com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r0 = r11.processor
            int r2 = r11.elementId
            int r4 = (int) r4
            java.lang.String r12 = r11.readString(r12, r4)
            r0.stringElement(r2, r12)
            r11.elementState = r3
            return r1
        Le2:
            com.google.android.exoplayer2.ParserException r12 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "String element size: "
            r0.<init>(r1)
            long r1 = r11.elementContentSize
            r0.append(r1)
            java.lang.String r11 = r0.toString()
            r12.<init>(r11)
            throw r12
        Lf8:
            long r7 = r11.elementContentSize
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 > 0) goto L10d
            com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r0 = r11.processor
            int r2 = r11.elementId
            int r4 = (int) r7
            long r4 = r11.readInteger(r12, r4)
            r0.integerElement(r2, r4)
            r11.elementState = r3
            return r1
        L10d:
            com.google.android.exoplayer2.ParserException r12 = new com.google.android.exoplayer2.ParserException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid integer size: "
            r0.<init>(r1)
            long r1 = r11.elementContentSize
            r0.append(r1)
            java.lang.String r11 = r0.toString()
            r12.<init>(r11)
            throw r12
        L123:
            long r6 = r12.getPosition()
            long r4 = r11.elementContentSize
            long r4 = r4 + r6
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader$MasterElement> r12 = r11.masterElementsStack
            com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader$MasterElement r0 = new com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader$MasterElement
            int r2 = r11.elementId
            r8 = 0
            r0.<init>(r2, r4, r8)
            r12.push(r0)
            com.google.android.exoplayer2.extractor.mkv.EbmlProcessor r4 = r11.processor
            int r5 = r11.elementId
            long r8 = r11.elementContentSize
            r4.startMasterElement(r5, r6, r8)
            r11.elementState = r3
            return r1
        L143:
            long r0 = r11.elementContentSize
            int r0 = (int) r0
            r12.skipFully(r0)
            r11.elementState = r3
            goto L5
    }

    @Override // com.google.android.exoplayer2.extractor.mkv.EbmlReader
    public void reset() {
            r1 = this;
            r0 = 0
            r1.elementState = r0
            java.util.ArrayDeque<com.google.android.exoplayer2.extractor.mkv.DefaultEbmlReader$MasterElement> r0 = r1.masterElementsStack
            r0.clear()
            com.google.android.exoplayer2.extractor.mkv.VarintReader r1 = r1.varintReader
            r1.reset()
            return
    }
}
