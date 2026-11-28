package com.google.android.exoplayer2.text.cea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Cea708Decoder extends com.google.android.exoplayer2.text.cea.CeaDecoder {
    private static final int CC_VALID_FLAG = 4;
    private static final int CHARACTER_BIG_CARONS = 42;
    private static final int CHARACTER_BIG_OE = 44;
    private static final int CHARACTER_BOLD_BULLET = 53;
    private static final int CHARACTER_CLOSE_DOUBLE_QUOTE = 52;
    private static final int CHARACTER_CLOSE_SINGLE_QUOTE = 50;
    private static final int CHARACTER_DIAERESIS_Y = 63;
    private static final int CHARACTER_ELLIPSIS = 37;
    private static final int CHARACTER_FIVE_EIGHTHS = 120;
    private static final int CHARACTER_HORIZONTAL_BORDER = 125;
    private static final int CHARACTER_LOWER_LEFT_BORDER = 124;
    private static final int CHARACTER_LOWER_RIGHT_BORDER = 126;
    private static final int CHARACTER_MN = 127;
    private static final int CHARACTER_NBTSP = 33;
    private static final int CHARACTER_ONE_EIGHTH = 118;
    private static final int CHARACTER_OPEN_DOUBLE_QUOTE = 51;
    private static final int CHARACTER_OPEN_SINGLE_QUOTE = 49;
    private static final int CHARACTER_SEVEN_EIGHTHS = 121;
    private static final int CHARACTER_SM = 61;
    private static final int CHARACTER_SMALL_CARONS = 58;
    private static final int CHARACTER_SMALL_OE = 60;
    private static final int CHARACTER_SOLID_BLOCK = 48;
    private static final int CHARACTER_THREE_EIGHTHS = 119;
    private static final int CHARACTER_TM = 57;
    private static final int CHARACTER_TSP = 32;
    private static final int CHARACTER_UPPER_LEFT_BORDER = 127;
    private static final int CHARACTER_UPPER_RIGHT_BORDER = 123;
    private static final int CHARACTER_VERTICAL_BORDER = 122;
    private static final int COMMAND_BS = 8;
    private static final int COMMAND_CLW = 136;
    private static final int COMMAND_CR = 13;
    private static final int COMMAND_CW0 = 128;
    private static final int COMMAND_CW1 = 129;
    private static final int COMMAND_CW2 = 130;
    private static final int COMMAND_CW3 = 131;
    private static final int COMMAND_CW4 = 132;
    private static final int COMMAND_CW5 = 133;
    private static final int COMMAND_CW6 = 134;
    private static final int COMMAND_CW7 = 135;
    private static final int COMMAND_DF0 = 152;
    private static final int COMMAND_DF1 = 153;
    private static final int COMMAND_DF2 = 154;
    private static final int COMMAND_DF3 = 155;
    private static final int COMMAND_DF4 = 156;
    private static final int COMMAND_DF5 = 157;
    private static final int COMMAND_DF6 = 158;
    private static final int COMMAND_DF7 = 159;
    private static final int COMMAND_DLC = 142;
    private static final int COMMAND_DLW = 140;
    private static final int COMMAND_DLY = 141;
    private static final int COMMAND_DSW = 137;
    private static final int COMMAND_ETX = 3;
    private static final int COMMAND_EXT1 = 16;
    private static final int COMMAND_EXT1_END = 23;
    private static final int COMMAND_EXT1_START = 17;
    private static final int COMMAND_FF = 12;
    private static final int COMMAND_HCR = 14;
    private static final int COMMAND_HDW = 138;
    private static final int COMMAND_NUL = 0;
    private static final int COMMAND_P16_END = 31;
    private static final int COMMAND_P16_START = 24;
    private static final int COMMAND_RST = 143;
    private static final int COMMAND_SPA = 144;
    private static final int COMMAND_SPC = 145;
    private static final int COMMAND_SPL = 146;
    private static final int COMMAND_SWA = 151;
    private static final int COMMAND_TGW = 139;
    private static final int DTVCC_PACKET_DATA = 2;
    private static final int DTVCC_PACKET_START = 3;
    private static final int GROUP_C0_END = 31;
    private static final int GROUP_C1_END = 159;
    private static final int GROUP_C2_END = 31;
    private static final int GROUP_C3_END = 159;
    private static final int GROUP_G0_END = 127;
    private static final int GROUP_G1_END = 255;
    private static final int GROUP_G2_END = 127;
    private static final int GROUP_G3_END = 255;
    private static final int NUM_WINDOWS = 8;
    private static final java.lang.String TAG = "Cea708Decoder";
    private final com.google.android.exoplayer2.util.ParsableByteArray ccData;
    private final com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder[] cueBuilders;
    private java.util.List<com.google.android.exoplayer2.text.Cue> cues;
    private com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder currentCueBuilder;
    private com.google.android.exoplayer2.text.cea.Cea708Decoder.DtvCcPacket currentDtvCcPacket;
    private int currentWindow;
    private java.util.List<com.google.android.exoplayer2.text.Cue> lastCues;
    private final int selectedServiceNumber;
    private final com.google.android.exoplayer2.util.ParsableBitArray serviceBlockPacket;

    /* JADX INFO: compiled from: MusicApp */
    public static final class CueBuilder {
        private static final int BORDER_AND_EDGE_TYPE_NONE = 0;
        private static final int BORDER_AND_EDGE_TYPE_UNIFORM = 3;
        public static final int COLOR_SOLID_BLACK = 0;
        public static final int COLOR_SOLID_WHITE = 0;
        public static final int COLOR_TRANSPARENT = 0;
        private static final int DEFAULT_PRIORITY = 4;
        private static final int DIRECTION_BOTTOM_TO_TOP = 3;
        private static final int DIRECTION_LEFT_TO_RIGHT = 0;
        private static final int DIRECTION_RIGHT_TO_LEFT = 1;
        private static final int DIRECTION_TOP_TO_BOTTOM = 2;
        private static final int HORIZONTAL_SIZE = 209;
        private static final int JUSTIFICATION_CENTER = 2;
        private static final int JUSTIFICATION_FULL = 3;
        private static final int JUSTIFICATION_LEFT = 0;
        private static final int JUSTIFICATION_RIGHT = 1;
        private static final int MAXIMUM_ROW_COUNT = 15;
        private static final int PEN_FONT_STYLE_DEFAULT = 0;
        private static final int PEN_FONT_STYLE_MONOSPACED_WITHOUT_SERIFS = 3;
        private static final int PEN_FONT_STYLE_MONOSPACED_WITH_SERIFS = 1;
        private static final int PEN_FONT_STYLE_PROPORTIONALLY_SPACED_WITHOUT_SERIFS = 4;
        private static final int PEN_FONT_STYLE_PROPORTIONALLY_SPACED_WITH_SERIFS = 2;
        private static final int PEN_OFFSET_NORMAL = 1;
        private static final int PEN_SIZE_STANDARD = 1;
        private static final int[] PEN_STYLE_BACKGROUND = null;
        private static final int[] PEN_STYLE_EDGE_TYPE = null;
        private static final int[] PEN_STYLE_FONT_STYLE = null;
        private static final int RELATIVE_CUE_SIZE = 99;
        private static final int VERTICAL_SIZE = 74;
        private static final int[] WINDOW_STYLE_FILL = null;
        private static final int[] WINDOW_STYLE_JUSTIFICATION = null;
        private static final int[] WINDOW_STYLE_PRINT_DIRECTION = null;
        private static final int[] WINDOW_STYLE_SCROLL_DIRECTION = null;
        private static final boolean[] WINDOW_STYLE_WORD_WRAP = null;
        private int anchorId;
        private int backgroundColor;
        private int backgroundColorStartPosition;
        private final android.text.SpannableStringBuilder captionStringBuilder;
        private boolean defined;
        private int foregroundColor;
        private int foregroundColorStartPosition;
        private int horizontalAnchor;
        private int italicsStartPosition;
        private int justification;
        private int penStyleId;
        private int priority;
        private boolean relativePositioning;
        private final java.util.List<android.text.SpannableString> rolledUpCaptions;
        private int row;
        private int rowCount;
        private boolean rowLock;
        private int underlineStartPosition;
        private int verticalAnchor;
        private boolean visible;
        private int windowFillColor;
        private int windowStyleId;

        static {
                r0 = 2
                r1 = 0
                int r0 = getArgbColorFromCeaColor(r0, r0, r0, r1)
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_SOLID_WHITE = r0
                int r2 = getArgbColorFromCeaColor(r1, r1, r1, r1)
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_SOLID_BLACK = r2
                r0 = 3
                int r3 = getArgbColorFromCeaColor(r1, r1, r1, r0)
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_TRANSPARENT = r3
                r0 = 7
                int[] r1 = new int[r0]
                r1 = {x0056: FILL_ARRAY_DATA , data: [0, 0, 0, 0, 0, 2, 0} // fill-array
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.WINDOW_STYLE_JUSTIFICATION = r1
                int[] r1 = new int[r0]
                r1 = {x0068: FILL_ARRAY_DATA , data: [0, 0, 0, 0, 0, 0, 2} // fill-array
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.WINDOW_STYLE_PRINT_DIRECTION = r1
                int[] r1 = new int[r0]
                r1 = {x007a: FILL_ARRAY_DATA , data: [3, 3, 3, 3, 3, 3, 1} // fill-array
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.WINDOW_STYLE_SCROLL_DIRECTION = r1
                boolean[] r1 = new boolean[r0]
                r1 = {x008c: FILL_ARRAY_DATA , data: [0, 0, 0, 1, 1, 1, 0} // fill-array
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.WINDOW_STYLE_WORD_WRAP = r1
                r4 = r2
                r5 = r2
                r6 = r3
                r7 = r2
                r8 = r2
                int[] r1 = new int[]{r2, r3, r4, r5, r6, r7, r8}
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.WINDOW_STYLE_FILL = r1
                int[] r1 = new int[r0]
                r1 = {x0094: FILL_ARRAY_DATA , data: [0, 1, 2, 3, 4, 3, 4} // fill-array
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.PEN_STYLE_FONT_STYLE = r1
                int[] r0 = new int[r0]
                r0 = {x00a6: FILL_ARRAY_DATA , data: [0, 0, 0, 0, 0, 3, 3} // fill-array
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.PEN_STYLE_EDGE_TYPE = r0
                r7 = r3
                r3 = r2
                r6 = r2
                r8 = r7
                int[] r0 = new int[]{r2, r3, r4, r5, r6, r7, r8}
                com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.PEN_STYLE_BACKGROUND = r0
                return
        }

        public CueBuilder() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.rolledUpCaptions = r0
                android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
                r0.<init>()
                r1.captionStringBuilder = r0
                r1.reset()
                return
        }

        public static int getArgbColorFromCeaColor(int r1, int r2, int r3) {
                r0 = 0
                int r1 = getArgbColorFromCeaColor(r1, r2, r3, r0)
                return r1
        }

        public static int getArgbColorFromCeaColor(int r4, int r5, int r6, int r7) {
                r0 = 0
                r1 = 4
                com.google.android.exoplayer2.util.Assertions.checkIndex(r4, r0, r1)
                com.google.android.exoplayer2.util.Assertions.checkIndex(r5, r0, r1)
                com.google.android.exoplayer2.util.Assertions.checkIndex(r6, r0, r1)
                com.google.android.exoplayer2.util.Assertions.checkIndex(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L1b
                if (r7 == r1) goto L1b
                r3 = 2
                if (r7 == r3) goto L1f
                r3 = 3
                if (r7 == r3) goto L1d
            L1b:
                r7 = r2
                goto L21
            L1d:
                r7 = r0
                goto L21
            L1f:
                r7 = 127(0x7f, float:1.78E-43)
            L21:
                if (r4 <= r1) goto L25
                r4 = r2
                goto L26
            L25:
                r4 = r0
            L26:
                if (r5 <= r1) goto L2a
                r5 = r2
                goto L2b
            L2a:
                r5 = r0
            L2b:
                if (r6 <= r1) goto L2e
                r0 = r2
            L2e:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
        }

        public void append(char r3) {
                r2 = this;
                r0 = 10
                if (r3 != r0) goto L4b
                java.util.List<android.text.SpannableString> r3 = r2.rolledUpCaptions
                android.text.SpannableString r0 = r2.buildSpannableString()
                r3.add(r0)
                android.text.SpannableStringBuilder r3 = r2.captionStringBuilder
                r3.clear()
                int r3 = r2.italicsStartPosition
                r0 = -1
                r1 = 0
                if (r3 == r0) goto L1a
                r2.italicsStartPosition = r1
            L1a:
                int r3 = r2.underlineStartPosition
                if (r3 == r0) goto L20
                r2.underlineStartPosition = r1
            L20:
                int r3 = r2.foregroundColorStartPosition
                if (r3 == r0) goto L26
                r2.foregroundColorStartPosition = r1
            L26:
                int r3 = r2.backgroundColorStartPosition
                if (r3 == r0) goto L2c
                r2.backgroundColorStartPosition = r1
            L2c:
                boolean r3 = r2.rowLock
                if (r3 == 0) goto L3a
                java.util.List<android.text.SpannableString> r3 = r2.rolledUpCaptions
                int r3 = r3.size()
                int r0 = r2.rowCount
                if (r3 >= r0) goto L44
            L3a:
                java.util.List<android.text.SpannableString> r3 = r2.rolledUpCaptions
                int r3 = r3.size()
                r0 = 15
                if (r3 < r0) goto L4a
            L44:
                java.util.List<android.text.SpannableString> r3 = r2.rolledUpCaptions
                r3.remove(r1)
                goto L2c
            L4a:
                return
            L4b:
                android.text.SpannableStringBuilder r2 = r2.captionStringBuilder
                r2.append(r3)
                return
        }

        public void backspace() {
                r2 = this;
                android.text.SpannableStringBuilder r0 = r2.captionStringBuilder
                int r0 = r0.length()
                if (r0 <= 0) goto Lf
                android.text.SpannableStringBuilder r2 = r2.captionStringBuilder
                int r1 = r0 + (-1)
                r2.delete(r1, r0)
            Lf:
                return
        }

        public com.google.android.exoplayer2.text.cea.Cea708Cue build() {
                r12 = this;
                boolean r0 = r12.isEmpty()
                if (r0 == 0) goto L8
                r12 = 0
                return r12
            L8:
                android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
                r1.<init>()
                r0 = 0
                r2 = r0
            Lf:
                java.util.List<android.text.SpannableString> r3 = r12.rolledUpCaptions
                int r3 = r3.size()
                if (r2 >= r3) goto L2a
                java.util.List<android.text.SpannableString> r3 = r12.rolledUpCaptions
                java.lang.Object r3 = r3.get(r2)
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                r1.append(r3)
                r3 = 10
                r1.append(r3)
                int r2 = r2 + 1
                goto Lf
            L2a:
                android.text.SpannableString r2 = r12.buildSpannableString()
                r1.append(r2)
                int r2 = r12.justification
                r3 = 2
                r4 = 3
                r5 = 1
                if (r2 == 0) goto L5b
                if (r2 == r5) goto L58
                if (r2 == r3) goto L55
                if (r2 != r4) goto L3f
                goto L5b
            L3f:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Unexpected justification value: "
                r1.<init>(r2)
                int r12 = r12.justification
                r1.append(r12)
                java.lang.String r12 = r1.toString()
                r0.<init>(r12)
                throw r0
            L55:
                android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_CENTER
                goto L5d
            L58:
                android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_OPPOSITE
                goto L5d
            L5b:
                android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            L5d:
                boolean r6 = r12.relativePositioning
                if (r6 == 0) goto L6c
                int r6 = r12.horizontalAnchor
                float r6 = (float) r6
                r7 = 1120272384(0x42c60000, float:99.0)
                float r6 = r6 / r7
                int r8 = r12.verticalAnchor
                float r8 = (float) r8
                float r8 = r8 / r7
                goto L79
            L6c:
                int r6 = r12.horizontalAnchor
                float r6 = (float) r6
                r7 = 1129381888(0x43510000, float:209.0)
                float r6 = r6 / r7
                int r7 = r12.verticalAnchor
                float r7 = (float) r7
                r8 = 1116995584(0x42940000, float:74.0)
                float r8 = r7 / r8
            L79:
                r7 = 1063675494(0x3f666666, float:0.9)
                float r6 = r6 * r7
                r9 = 1028443341(0x3d4ccccd, float:0.05)
                float r6 = r6 + r9
                float r8 = r8 * r7
                float r8 = r8 + r9
                int r7 = r12.anchorId
                int r9 = r7 % 3
                if (r9 != 0) goto L8c
                r9 = r5
                r5 = r0
                goto L94
            L8c:
                int r9 = r7 % 3
                if (r9 != r5) goto L92
                r9 = r5
                goto L94
            L92:
                r9 = r5
                r5 = r3
            L94:
                int r10 = r7 / 3
                if (r10 != 0) goto L9a
                r7 = r0
                goto La0
            L9a:
                int r7 = r7 / r4
                if (r7 != r9) goto L9f
                r7 = r9
                goto La0
            L9f:
                r7 = r3
            La0:
                int r3 = r12.windowFillColor
                int r4 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_SOLID_BLACK
                if (r3 == r4) goto La7
                goto La8
            La7:
                r9 = r0
            La8:
                com.google.android.exoplayer2.text.cea.Cea708Cue r0 = new com.google.android.exoplayer2.text.cea.Cea708Cue
                int r10 = r12.windowFillColor
                int r11 = r12.priority
                r4 = 0
                r3 = r8
                r8 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                return r0
        }

        public android.text.SpannableString buildSpannableString() {
                r6 = this;
                android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
                android.text.SpannableStringBuilder r1 = r6.captionStringBuilder
                r0.<init>(r1)
                int r1 = r0.length()
                if (r1 <= 0) goto L4d
                int r2 = r6.italicsStartPosition
                r3 = 33
                r4 = -1
                if (r2 == r4) goto L1f
                android.text.style.StyleSpan r2 = new android.text.style.StyleSpan
                r5 = 2
                r2.<init>(r5)
                int r5 = r6.italicsStartPosition
                r0.setSpan(r2, r5, r1, r3)
            L1f:
                int r2 = r6.underlineStartPosition
                if (r2 == r4) goto L2d
                android.text.style.UnderlineSpan r2 = new android.text.style.UnderlineSpan
                r2.<init>()
                int r5 = r6.underlineStartPosition
                r0.setSpan(r2, r5, r1, r3)
            L2d:
                int r2 = r6.foregroundColorStartPosition
                if (r2 == r4) goto L3d
                android.text.style.ForegroundColorSpan r2 = new android.text.style.ForegroundColorSpan
                int r5 = r6.foregroundColor
                r2.<init>(r5)
                int r5 = r6.foregroundColorStartPosition
                r0.setSpan(r2, r5, r1, r3)
            L3d:
                int r2 = r6.backgroundColorStartPosition
                if (r2 == r4) goto L4d
                android.text.style.BackgroundColorSpan r2 = new android.text.style.BackgroundColorSpan
                int r4 = r6.backgroundColor
                r2.<init>(r4)
                int r6 = r6.backgroundColorStartPosition
                r0.setSpan(r2, r6, r1, r3)
            L4d:
                android.text.SpannableString r6 = new android.text.SpannableString
                r6.<init>(r0)
                return r6
        }

        public void clear() {
                r1 = this;
                java.util.List<android.text.SpannableString> r0 = r1.rolledUpCaptions
                r0.clear()
                android.text.SpannableStringBuilder r0 = r1.captionStringBuilder
                r0.clear()
                r0 = -1
                r1.italicsStartPosition = r0
                r1.underlineStartPosition = r0
                r1.foregroundColorStartPosition = r0
                r1.backgroundColorStartPosition = r0
                r0 = 0
                r1.row = r0
                return
        }

        public void defineWindow(boolean r10, boolean r11, boolean r12, int r13, boolean r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21) {
                r9 = this;
                r1 = r20
                r2 = r21
                r3 = 1
                r9.defined = r3
                r9.visible = r10
                r9.rowLock = r11
                r9.priority = r13
                r9.relativePositioning = r14
                r4 = r15
                r9.verticalAnchor = r4
                r4 = r16
                r9.horizontalAnchor = r4
                r4 = r19
                r9.anchorId = r4
                int r4 = r9.rowCount
                int r5 = r17 + 1
                if (r4 == r5) goto L3f
                r9.rowCount = r5
            L22:
                if (r11 == 0) goto L2e
                java.util.List<android.text.SpannableString> r4 = r9.rolledUpCaptions
                int r4 = r4.size()
                int r5 = r9.rowCount
                if (r4 >= r5) goto L38
            L2e:
                java.util.List<android.text.SpannableString> r4 = r9.rolledUpCaptions
                int r4 = r4.size()
                r5 = 15
                if (r4 < r5) goto L3f
            L38:
                java.util.List<android.text.SpannableString> r4 = r9.rolledUpCaptions
                r5 = 0
                r4.remove(r5)
                goto L22
            L3f:
                if (r1 == 0) goto L6d
                int r0 = r9.windowStyleId
                if (r0 == r1) goto L6d
                r9.windowStyleId = r1
                int r0 = r1 + (-1)
                int[] r1 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.WINDOW_STYLE_FILL
                r1 = r1[r0]
                int r4 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_TRANSPARENT
                boolean[] r5 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.WINDOW_STYLE_WORD_WRAP
                boolean r5 = r5[r0]
                int[] r6 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.WINDOW_STYLE_PRINT_DIRECTION
                r6 = r6[r0]
                int[] r7 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.WINDOW_STYLE_SCROLL_DIRECTION
                r7 = r7[r0]
                int[] r8 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.WINDOW_STYLE_JUSTIFICATION
                r0 = r8[r0]
                r8 = 0
                r10 = r9
                r17 = r0
                r11 = r1
                r12 = r4
                r13 = r5
                r15 = r6
                r16 = r7
                r14 = r8
                r10.setWindowAttributes(r11, r12, r13, r14, r15, r16, r17)
            L6d:
                if (r2 == 0) goto L9c
                int r0 = r9.penStyleId
                if (r0 == r2) goto L9c
                r9.penStyleId = r2
                int r0 = r2 + (-1)
                int[] r1 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.PEN_STYLE_EDGE_TYPE
                r1 = r1[r0]
                int[] r2 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.PEN_STYLE_FONT_STYLE
                r2 = r2[r0]
                r3 = 0
                r4 = 1
                r5 = 1
                r6 = 0
                r7 = 0
                r10 = r9
                r16 = r1
                r17 = r2
                r11 = r3
                r12 = r4
                r13 = r5
                r14 = r6
                r15 = r7
                r10.setPenAttributes(r11, r12, r13, r14, r15, r16, r17)
                int r1 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_SOLID_WHITE
                int[] r2 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.PEN_STYLE_BACKGROUND
                r0 = r2[r0]
                int r2 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_SOLID_BLACK
                r9.setPenColor(r1, r0, r2)
            L9c:
                return
        }

        public boolean isDefined() {
                r0 = this;
                boolean r0 = r0.defined
                return r0
        }

        public boolean isEmpty() {
                r1 = this;
                boolean r0 = r1.isDefined()
                if (r0 == 0) goto L19
                java.util.List<android.text.SpannableString> r0 = r1.rolledUpCaptions
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L17
                android.text.SpannableStringBuilder r1 = r1.captionStringBuilder
                int r1 = r1.length()
                if (r1 != 0) goto L17
                goto L19
            L17:
                r1 = 0
                return r1
            L19:
                r1 = 1
                return r1
        }

        public boolean isVisible() {
                r0 = this;
                boolean r0 = r0.visible
                return r0
        }

        public void reset() {
                r2 = this;
                r2.clear()
                r0 = 0
                r2.defined = r0
                r2.visible = r0
                r1 = 4
                r2.priority = r1
                r2.relativePositioning = r0
                r2.verticalAnchor = r0
                r2.horizontalAnchor = r0
                r2.anchorId = r0
                r1 = 15
                r2.rowCount = r1
                r1 = 1
                r2.rowLock = r1
                r2.justification = r0
                r2.windowStyleId = r0
                r2.penStyleId = r0
                int r0 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_SOLID_BLACK
                r2.windowFillColor = r0
                int r1 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_SOLID_WHITE
                r2.foregroundColor = r1
                r2.backgroundColor = r0
                return
        }

        public void setPenAttributes(int r1, int r2, int r3, boolean r4, boolean r5, int r6, int r7) {
                r0 = this;
                int r1 = r0.italicsStartPosition
                r2 = 33
                r3 = -1
                if (r1 == r3) goto L1f
                if (r4 != 0) goto L29
                android.text.SpannableStringBuilder r1 = r0.captionStringBuilder
                android.text.style.StyleSpan r4 = new android.text.style.StyleSpan
                r6 = 2
                r4.<init>(r6)
                int r6 = r0.italicsStartPosition
                android.text.SpannableStringBuilder r7 = r0.captionStringBuilder
                int r7 = r7.length()
                r1.setSpan(r4, r6, r7, r2)
                r0.italicsStartPosition = r3
                goto L29
            L1f:
                if (r4 == 0) goto L29
                android.text.SpannableStringBuilder r1 = r0.captionStringBuilder
                int r1 = r1.length()
                r0.italicsStartPosition = r1
            L29:
                int r1 = r0.underlineStartPosition
                if (r1 == r3) goto L44
                if (r5 != 0) goto L4e
                android.text.SpannableStringBuilder r1 = r0.captionStringBuilder
                android.text.style.UnderlineSpan r4 = new android.text.style.UnderlineSpan
                r4.<init>()
                int r5 = r0.underlineStartPosition
                android.text.SpannableStringBuilder r6 = r0.captionStringBuilder
                int r6 = r6.length()
                r1.setSpan(r4, r5, r6, r2)
                r0.underlineStartPosition = r3
                return
            L44:
                if (r5 == 0) goto L4e
                android.text.SpannableStringBuilder r1 = r0.captionStringBuilder
                int r1 = r1.length()
                r0.underlineStartPosition = r1
            L4e:
                return
        }

        public void setPenColor(int r6, int r7, int r8) {
                r5 = this;
                int r8 = r5.foregroundColorStartPosition
                r0 = 33
                r1 = -1
                if (r8 == r1) goto L1f
                int r8 = r5.foregroundColor
                if (r8 == r6) goto L1f
                android.text.SpannableStringBuilder r8 = r5.captionStringBuilder
                android.text.style.ForegroundColorSpan r2 = new android.text.style.ForegroundColorSpan
                int r3 = r5.foregroundColor
                r2.<init>(r3)
                int r3 = r5.foregroundColorStartPosition
                android.text.SpannableStringBuilder r4 = r5.captionStringBuilder
                int r4 = r4.length()
                r8.setSpan(r2, r3, r4, r0)
            L1f:
                int r8 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_SOLID_WHITE
                if (r6 == r8) goto L2d
                android.text.SpannableStringBuilder r8 = r5.captionStringBuilder
                int r8 = r8.length()
                r5.foregroundColorStartPosition = r8
                r5.foregroundColor = r6
            L2d:
                int r6 = r5.backgroundColorStartPosition
                if (r6 == r1) goto L49
                int r6 = r5.backgroundColor
                if (r6 == r7) goto L49
                android.text.SpannableStringBuilder r6 = r5.captionStringBuilder
                android.text.style.BackgroundColorSpan r8 = new android.text.style.BackgroundColorSpan
                int r1 = r5.backgroundColor
                r8.<init>(r1)
                int r1 = r5.backgroundColorStartPosition
                android.text.SpannableStringBuilder r2 = r5.captionStringBuilder
                int r2 = r2.length()
                r6.setSpan(r8, r1, r2, r0)
            L49:
                int r6 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.COLOR_SOLID_BLACK
                if (r7 == r6) goto L57
                android.text.SpannableStringBuilder r6 = r5.captionStringBuilder
                int r6 = r6.length()
                r5.backgroundColorStartPosition = r6
                r5.backgroundColor = r7
            L57:
                return
        }

        public void setPenLocation(int r1, int r2) {
                r0 = this;
                int r2 = r0.row
                if (r2 == r1) goto L9
                r2 = 10
                r0.append(r2)
            L9:
                r0.row = r1
                return
        }

        public void setVisibility(boolean r1) {
                r0 = this;
                r0.visible = r1
                return
        }

        public void setWindowAttributes(int r1, int r2, boolean r3, int r4, int r5, int r6, int r7) {
                r0 = this;
                r0.windowFillColor = r1
                r0.justification = r7
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DtvCcPacket {
        int currentIndex;
        public final byte[] packetData;
        public final int packetSize;
        public final int sequenceNumber;

        public DtvCcPacket(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.sequenceNumber = r1
                r0.packetSize = r2
                int r2 = r2 * 2
                int r2 = r2 + (-1)
                byte[] r1 = new byte[r2]
                r0.packetData = r1
                r1 = 0
                r0.currentIndex = r1
                return
        }
    }

    public Cea708Decoder(int r4, java.util.List<byte[]> r5) {
            r3 = this;
            r3.<init>()
            com.google.android.exoplayer2.util.ParsableByteArray r5 = new com.google.android.exoplayer2.util.ParsableByteArray
            r5.<init>()
            r3.ccData = r5
            com.google.android.exoplayer2.util.ParsableBitArray r5 = new com.google.android.exoplayer2.util.ParsableBitArray
            r5.<init>()
            r3.serviceBlockPacket = r5
            r5 = -1
            if (r4 != r5) goto L15
            r4 = 1
        L15:
            r3.selectedServiceNumber = r4
            r4 = 8
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r5 = new com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder[r4]
            r3.cueBuilders = r5
            r5 = 0
            r0 = r5
        L1f:
            if (r0 >= r4) goto L2d
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r1 = r3.cueBuilders
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r2 = new com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder
            r2.<init>()
            r1[r0] = r2
            int r0 = r0 + 1
            goto L1f
        L2d:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r4 = r3.cueBuilders
            r4 = r4[r5]
            r3.currentCueBuilder = r4
            r3.resetCueBuilders()
            return
    }

    private void finalizeCurrentPacket() {
            r1 = this;
            com.google.android.exoplayer2.text.cea.Cea708Decoder$DtvCcPacket r0 = r1.currentDtvCcPacket
            if (r0 != 0) goto L5
            return
        L5:
            r1.processCurrentPacket()
            r0 = 0
            r1.currentDtvCcPacket = r0
            return
    }

    private java.util.List<com.google.android.exoplayer2.text.Cue> getDisplayCues() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L6:
            r2 = 8
            if (r1 >= r2) goto L2c
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r2 = r3.cueBuilders
            r2 = r2[r1]
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L29
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r2 = r3.cueBuilders
            r2 = r2[r1]
            boolean r2 = r2.isVisible()
            if (r2 == 0) goto L29
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r2 = r3.cueBuilders
            r2 = r2[r1]
            com.google.android.exoplayer2.text.cea.Cea708Cue r2 = r2.build()
            r0.add(r2)
        L29:
            int r1 = r1 + 1
            goto L6
        L2c:
            java.util.Collections.sort(r0)
            java.util.List r3 = java.util.Collections.unmodifiableList(r0)
            return r3
    }

    private void handleC0Command(int r4) {
            r3 = this;
            if (r4 == 0) goto L54
            r0 = 3
            if (r4 == r0) goto L4e
            r0 = 8
            if (r4 == r0) goto L48
            switch(r4) {
                case 12: goto L44;
                case 13: goto L3c;
                case 14: goto L54;
                default: goto Lc;
            }
        Lc:
            r1 = 17
            java.lang.String r2 = "Cea708Decoder"
            if (r4 < r1) goto L21
            r1 = 23
            if (r4 > r1) goto L21
            java.lang.String r1 = "Currently unsupported COMMAND_EXT1 Command: "
            J3.C1344j.g(r4, r1, r2)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r3.serviceBlockPacket
            r3.skipBits(r0)
            return
        L21:
            r0 = 24
            if (r4 < r0) goto L36
            r0 = 31
            if (r4 > r0) goto L36
            java.lang.String r0 = "Currently unsupported COMMAND_P16 Command: "
            J3.C1344j.g(r4, r0, r2)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r3.serviceBlockPacket
            r4 = 16
            r3.skipBits(r4)
            return
        L36:
            java.lang.String r3 = "Invalid C0 command: "
            J3.C1344j.g(r4, r3, r2)
            return
        L3c:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r3 = r3.currentCueBuilder
            r4 = 10
            r3.append(r4)
            return
        L44:
            r3.resetCueBuilders()
            return
        L48:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r3 = r3.currentCueBuilder
            r3.backspace()
            return
        L4e:
            java.util.List r4 = r3.getDisplayCues()
            r3.cues = r4
        L54:
            return
    }

    private void handleC1Command(int r5) {
            r4 = this;
            r0 = 16
            r1 = 8
            r2 = 1
            switch(r5) {
                case 128: goto Lee;
                case 129: goto Lee;
                case 130: goto Lee;
                case 131: goto Lee;
                case 132: goto Lee;
                case 133: goto Lee;
                case 134: goto Lee;
                case 135: goto Lee;
                case 136: goto Ld8;
                case 137: goto Lc1;
                case 138: goto Laa;
                case 139: goto L8e;
                case 140: goto L78;
                case 141: goto L72;
                case 142: goto Lfc;
                case 143: goto L6e;
                case 144: goto L5c;
                case 145: goto L48;
                case 146: goto L36;
                case 147: goto L8;
                case 148: goto L8;
                case 149: goto L8;
                case 150: goto L8;
                case 151: goto L22;
                case 152: goto L10;
                case 153: goto L10;
                case 154: goto L10;
                case 155: goto L10;
                case 156: goto L10;
                case 157: goto L10;
                case 158: goto L10;
                case 159: goto L10;
                default: goto L8;
            }
        L8:
            java.lang.String r4 = "Invalid C1 command: "
            java.lang.String r0 = "Cea708Decoder"
            J3.C1344j.g(r5, r4, r0)
            return
        L10:
            int r5 = r5 + (-152)
            r4.handleDefineWindow(r5)
            int r0 = r4.currentWindow
            if (r0 == r5) goto Lfc
            r4.currentWindow = r5
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r0 = r4.cueBuilders
            r5 = r0[r5]
            r4.currentCueBuilder = r5
            return
        L22:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r5 = r4.currentCueBuilder
            boolean r5 = r5.isDefined()
            if (r5 != 0) goto L32
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r4.serviceBlockPacket
            r5 = 32
            r4.skipBits(r5)
            return
        L32:
            r4.handleSetWindowAttributes()
            return
        L36:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r5 = r4.currentCueBuilder
            boolean r5 = r5.isDefined()
            if (r5 != 0) goto L44
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r4.serviceBlockPacket
            r4.skipBits(r0)
            return
        L44:
            r4.handleSetPenLocation()
            return
        L48:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r5 = r4.currentCueBuilder
            boolean r5 = r5.isDefined()
            if (r5 != 0) goto L58
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r4.serviceBlockPacket
            r5 = 24
            r4.skipBits(r5)
            return
        L58:
            r4.handleSetPenColor()
            return
        L5c:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r5 = r4.currentCueBuilder
            boolean r5 = r5.isDefined()
            if (r5 != 0) goto L6a
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r4.serviceBlockPacket
            r4.skipBits(r0)
            return
        L6a:
            r4.handleSetPenAttributes()
            return
        L6e:
            r4.resetCueBuilders()
            return
        L72:
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r4.serviceBlockPacket
            r4.skipBits(r1)
            return
        L78:
            if (r2 > r1) goto Lfc
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r4.serviceBlockPacket
            boolean r5 = r5.readBit()
            if (r5 == 0) goto L8b
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r5 = r4.cueBuilders
            int r0 = 8 - r2
            r5 = r5[r0]
            r5.reset()
        L8b:
            int r2 = r2 + 1
            goto L78
        L8e:
            r5 = r2
        L8f:
            if (r5 > r1) goto Lfc
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r4.serviceBlockPacket
            boolean r0 = r0.readBit()
            if (r0 == 0) goto La7
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r0 = r4.cueBuilders
            int r3 = 8 - r5
            r0 = r0[r3]
            boolean r3 = r0.isVisible()
            r3 = r3 ^ r2
            r0.setVisibility(r3)
        La7:
            int r5 = r5 + 1
            goto L8f
        Laa:
            if (r2 > r1) goto Lfc
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r4.serviceBlockPacket
            boolean r5 = r5.readBit()
            if (r5 == 0) goto Lbe
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r5 = r4.cueBuilders
            int r0 = 8 - r2
            r5 = r5[r0]
            r0 = 0
            r5.setVisibility(r0)
        Lbe:
            int r2 = r2 + 1
            goto Laa
        Lc1:
            r5 = r2
        Lc2:
            if (r5 > r1) goto Lfc
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r4.serviceBlockPacket
            boolean r0 = r0.readBit()
            if (r0 == 0) goto Ld5
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r0 = r4.cueBuilders
            int r3 = 8 - r5
            r0 = r0[r3]
            r0.setVisibility(r2)
        Ld5:
            int r5 = r5 + 1
            goto Lc2
        Ld8:
            if (r2 > r1) goto Lfc
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r4.serviceBlockPacket
            boolean r5 = r5.readBit()
            if (r5 == 0) goto Leb
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r5 = r4.cueBuilders
            int r0 = 8 - r2
            r5 = r5[r0]
            r5.clear()
        Leb:
            int r2 = r2 + 1
            goto Ld8
        Lee:
            int r5 = r5 + (-128)
            int r0 = r4.currentWindow
            if (r0 == r5) goto Lfc
            r4.currentWindow = r5
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r0 = r4.cueBuilders
            r5 = r0[r5]
            r4.currentCueBuilder = r5
        Lfc:
            return
    }

    private void handleC2Command(int r2) {
            r1 = this;
            r0 = 7
            if (r2 > r0) goto L4
            goto L27
        L4:
            r0 = 15
            if (r2 > r0) goto L10
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r1.serviceBlockPacket
            r2 = 8
            r1.skipBits(r2)
            return
        L10:
            r0 = 23
            if (r2 > r0) goto L1c
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r1.serviceBlockPacket
            r2 = 16
            r1.skipBits(r2)
            return
        L1c:
            r0 = 31
            if (r2 > r0) goto L27
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r1.serviceBlockPacket
            r2 = 24
            r1.skipBits(r2)
        L27:
            return
    }

    private void handleC3Command(int r2) {
            r1 = this;
            r0 = 135(0x87, float:1.89E-43)
            if (r2 > r0) goto Lc
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r1.serviceBlockPacket
            r2 = 32
            r1.skipBits(r2)
            return
        Lc:
            r0 = 143(0x8f, float:2.0E-43)
            if (r2 > r0) goto L18
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r1.serviceBlockPacket
            r2 = 40
            r1.skipBits(r2)
            return
        L18:
            r0 = 159(0x9f, float:2.23E-43)
            if (r2 > r0) goto L30
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r1.serviceBlockPacket
            r0 = 2
            r2.skipBits(r0)
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r1.serviceBlockPacket
            r0 = 6
            int r2 = r2.readBits(r0)
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r1.serviceBlockPacket
            int r2 = r2 * 8
            r1.skipBits(r2)
        L30:
            return
    }

    private void handleDefineWindow(int r15) {
            r14 = this;
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r0 = r14.cueBuilders
            r1 = r0[r15]
            com.google.android.exoplayer2.util.ParsableBitArray r15 = r14.serviceBlockPacket
            r0 = 2
            r15.skipBits(r0)
            com.google.android.exoplayer2.util.ParsableBitArray r15 = r14.serviceBlockPacket
            boolean r2 = r15.readBit()
            com.google.android.exoplayer2.util.ParsableBitArray r15 = r14.serviceBlockPacket
            boolean r3 = r15.readBit()
            com.google.android.exoplayer2.util.ParsableBitArray r15 = r14.serviceBlockPacket
            boolean r4 = r15.readBit()
            com.google.android.exoplayer2.util.ParsableBitArray r15 = r14.serviceBlockPacket
            r5 = 3
            int r15 = r15.readBits(r5)
            com.google.android.exoplayer2.util.ParsableBitArray r6 = r14.serviceBlockPacket
            boolean r6 = r6.readBit()
            com.google.android.exoplayer2.util.ParsableBitArray r7 = r14.serviceBlockPacket
            r8 = 7
            int r7 = r7.readBits(r8)
            com.google.android.exoplayer2.util.ParsableBitArray r8 = r14.serviceBlockPacket
            r9 = 8
            int r8 = r8.readBits(r9)
            com.google.android.exoplayer2.util.ParsableBitArray r9 = r14.serviceBlockPacket
            r10 = 4
            int r11 = r9.readBits(r10)
            com.google.android.exoplayer2.util.ParsableBitArray r9 = r14.serviceBlockPacket
            int r9 = r9.readBits(r10)
            com.google.android.exoplayer2.util.ParsableBitArray r10 = r14.serviceBlockPacket
            r10.skipBits(r0)
            com.google.android.exoplayer2.util.ParsableBitArray r10 = r14.serviceBlockPacket
            r12 = 6
            int r10 = r10.readBits(r12)
            com.google.android.exoplayer2.util.ParsableBitArray r12 = r14.serviceBlockPacket
            r12.skipBits(r0)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r14.serviceBlockPacket
            int r12 = r0.readBits(r5)
            com.google.android.exoplayer2.util.ParsableBitArray r14 = r14.serviceBlockPacket
            int r13 = r14.readBits(r5)
            r5 = r15
            r1.defineWindow(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    private void handleG0Character(int r2) {
            r1 = this;
            r0 = 127(0x7f, float:1.78E-43)
            if (r2 != r0) goto Lc
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 9835(0x266b, float:1.3782E-41)
            r1.append(r2)
            return
        Lc:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = r2 & 255(0xff, float:3.57E-43)
            char r2 = (char) r2
            r1.append(r2)
            return
    }

    private void handleG1Character(int r1) {
            r0 = this;
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r0 = r0.currentCueBuilder
            r1 = r1 & 255(0xff, float:3.57E-43)
            char r1 = (char) r1
            r0.append(r1)
            return
    }

    private void handleG2Character(int r2) {
            r1 = this;
            r0 = 32
            if (r2 == r0) goto Lfe
            r0 = 33
            if (r2 == r0) goto Lf6
            r0 = 37
            if (r2 == r0) goto Lee
            r0 = 42
            if (r2 == r0) goto Le6
            r0 = 44
            if (r2 == r0) goto Lde
            r0 = 63
            if (r2 == r0) goto Ld6
            r0 = 57
            if (r2 == r0) goto Lce
            r0 = 58
            if (r2 == r0) goto Lc6
            r0 = 60
            if (r2 == r0) goto Lbe
            r0 = 61
            if (r2 == r0) goto Lb6
            switch(r2) {
                case 48: goto Lae;
                case 49: goto La6;
                case 50: goto L9e;
                case 51: goto L96;
                case 52: goto L8e;
                case 53: goto L86;
                default: goto L2b;
            }
        L2b:
            switch(r2) {
                case 118: goto L7e;
                case 119: goto L76;
                case 120: goto L6e;
                case 121: goto L66;
                case 122: goto L5e;
                case 123: goto L56;
                case 124: goto L4e;
                case 125: goto L46;
                case 126: goto L3e;
                case 127: goto L36;
                default: goto L2e;
            }
        L2e:
            java.lang.String r1 = "Invalid G2 character: "
            java.lang.String r0 = "Cea708Decoder"
            J3.C1344j.g(r2, r1, r0)
            return
        L36:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 9484(0x250c, float:1.329E-41)
            r1.append(r2)
            return
        L3e:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 9496(0x2518, float:1.3307E-41)
            r1.append(r2)
            return
        L46:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 9472(0x2500, float:1.3273E-41)
            r1.append(r2)
            return
        L4e:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 9492(0x2514, float:1.3301E-41)
            r1.append(r2)
            return
        L56:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 9488(0x2510, float:1.3296E-41)
            r1.append(r2)
            return
        L5e:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 9474(0x2502, float:1.3276E-41)
            r1.append(r2)
            return
        L66:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8542(0x215e, float:1.197E-41)
            r1.append(r2)
            return
        L6e:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8541(0x215d, float:1.1968E-41)
            r1.append(r2)
            return
        L76:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8540(0x215c, float:1.1967E-41)
            r1.append(r2)
            return
        L7e:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8539(0x215b, float:1.1966E-41)
            r1.append(r2)
            return
        L86:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8226(0x2022, float:1.1527E-41)
            r1.append(r2)
            return
        L8e:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8221(0x201d, float:1.152E-41)
            r1.append(r2)
            return
        L96:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8220(0x201c, float:1.1519E-41)
            r1.append(r2)
            return
        L9e:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8217(0x2019, float:1.1514E-41)
            r1.append(r2)
            return
        La6:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8216(0x2018, float:1.1513E-41)
            r1.append(r2)
            return
        Lae:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 9608(0x2588, float:1.3464E-41)
            r1.append(r2)
            return
        Lb6:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8480(0x2120, float:1.1883E-41)
            r1.append(r2)
            return
        Lbe:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 339(0x153, float:4.75E-43)
            r1.append(r2)
            return
        Lc6:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 353(0x161, float:4.95E-43)
            r1.append(r2)
            return
        Lce:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8482(0x2122, float:1.1886E-41)
            r1.append(r2)
            return
        Ld6:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 376(0x178, float:5.27E-43)
            r1.append(r2)
            return
        Lde:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 338(0x152, float:4.74E-43)
            r1.append(r2)
            return
        Le6:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 352(0x160, float:4.93E-43)
            r1.append(r2)
            return
        Lee:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 8230(0x2026, float:1.1533E-41)
            r1.append(r2)
            return
        Lf6:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r2 = 160(0xa0, float:2.24E-43)
            r1.append(r2)
            return
        Lfe:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r1 = r1.currentCueBuilder
            r1.append(r0)
            return
    }

    private void handleG3Character(int r3) {
            r2 = this;
            r0 = 160(0xa0, float:2.24E-43)
            if (r3 != r0) goto Lc
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r2 = r2.currentCueBuilder
            r3 = 13252(0x33c4, float:1.857E-41)
            r2.append(r3)
            return
        Lc:
            java.lang.String r0 = "Invalid G3 character: "
            java.lang.String r1 = "Cea708Decoder"
            J3.C1344j.g(r3, r0, r1)
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r2 = r2.currentCueBuilder
            r3 = 95
            r2.append(r3)
            return
    }

    private void handleSetPenAttributes() {
            r10 = this;
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.serviceBlockPacket
            r1 = 4
            int r3 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.serviceBlockPacket
            r1 = 2
            int r4 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.serviceBlockPacket
            int r5 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.serviceBlockPacket
            boolean r6 = r0.readBit()
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.serviceBlockPacket
            boolean r7 = r0.readBit()
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.serviceBlockPacket
            r1 = 3
            int r8 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.serviceBlockPacket
            int r9 = r0.readBits(r1)
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r2 = r10.currentCueBuilder
            r2.setPenAttributes(r3, r4, r5, r6, r7, r8, r9)
            return
    }

    private void handleSetPenColor() {
            r6 = this;
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r6.serviceBlockPacket
            r1 = 2
            int r0 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r6.serviceBlockPacket
            int r2 = r2.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r6.serviceBlockPacket
            int r3 = r3.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r6.serviceBlockPacket
            int r4 = r4.readBits(r1)
            int r0 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.getArgbColorFromCeaColor(r2, r3, r4, r0)
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r6.serviceBlockPacket
            int r2 = r2.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r6.serviceBlockPacket
            int r3 = r3.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r6.serviceBlockPacket
            int r4 = r4.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r6.serviceBlockPacket
            int r5 = r5.readBits(r1)
            int r2 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.getArgbColorFromCeaColor(r3, r4, r5, r2)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r6.serviceBlockPacket
            r3.skipBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r6.serviceBlockPacket
            int r3 = r3.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r6.serviceBlockPacket
            int r4 = r4.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r5 = r6.serviceBlockPacket
            int r1 = r5.readBits(r1)
            int r1 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.getArgbColorFromCeaColor(r3, r4, r1)
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r6 = r6.currentCueBuilder
            r6.setPenColor(r0, r2, r1)
            return
    }

    private void handleSetPenLocation() {
            r3 = this;
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r3.serviceBlockPacket
            r1 = 4
            r0.skipBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r3.serviceBlockPacket
            int r0 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r3.serviceBlockPacket
            r2 = 2
            r1.skipBits(r2)
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r3.serviceBlockPacket
            r2 = 6
            int r1 = r1.readBits(r2)
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r3 = r3.currentCueBuilder
            r3.setPenLocation(r0, r1)
            return
    }

    private void handleSetWindowAttributes() {
            r13 = this;
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r13.serviceBlockPacket
            r1 = 2
            int r0 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r13.serviceBlockPacket
            int r2 = r2.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r13.serviceBlockPacket
            int r3 = r3.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r13.serviceBlockPacket
            int r4 = r4.readBits(r1)
            int r6 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.getArgbColorFromCeaColor(r2, r3, r4, r0)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r13.serviceBlockPacket
            int r0 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r13.serviceBlockPacket
            int r2 = r2.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r13.serviceBlockPacket
            int r3 = r3.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r13.serviceBlockPacket
            int r4 = r4.readBits(r1)
            int r7 = com.google.android.exoplayer2.text.cea.Cea708Decoder.CueBuilder.getArgbColorFromCeaColor(r2, r3, r4)
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r13.serviceBlockPacket
            boolean r2 = r2.readBit()
            if (r2 == 0) goto L43
            r0 = r0 | 4
        L43:
            r9 = r0
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r13.serviceBlockPacket
            boolean r8 = r0.readBit()
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r13.serviceBlockPacket
            int r10 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r13.serviceBlockPacket
            int r11 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r13.serviceBlockPacket
            int r12 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r13.serviceBlockPacket
            r1 = 8
            r0.skipBits(r1)
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder r5 = r13.currentCueBuilder
            r5.setWindowAttributes(r6, r7, r8, r9, r10, r11, r12)
            return
    }

    private void processCurrentPacket() {
            r10 = this;
            com.google.android.exoplayer2.text.cea.Cea708Decoder$DtvCcPacket r0 = r10.currentDtvCcPacket
            int r1 = r0.currentIndex
            int r2 = r0.packetSize
            r3 = 2
            int r2 = r2 * r3
            r4 = 1
            int r2 = r2 - r4
            java.lang.String r5 = "Cea708Decoder"
            if (r1 == r2) goto L43
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DtvCcPacket ended prematurely; size is "
            r0.<init>(r1)
            com.google.android.exoplayer2.text.cea.Cea708Decoder$DtvCcPacket r1 = r10.currentDtvCcPacket
            int r1 = r1.packetSize
            int r1 = r1 * r3
            int r1 = r1 - r4
            r0.append(r1)
            java.lang.String r1 = ", but current index is "
            r0.append(r1)
            com.google.android.exoplayer2.text.cea.Cea708Decoder$DtvCcPacket r1 = r10.currentDtvCcPacket
            int r1 = r1.currentIndex
            r0.append(r1)
            java.lang.String r1 = " (sequence number "
            r0.append(r1)
            com.google.android.exoplayer2.text.cea.Cea708Decoder$DtvCcPacket r10 = r10.currentDtvCcPacket
            int r10 = r10.sequenceNumber
            r0.append(r10)
            java.lang.String r10 = "); ignoring packet"
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            com.google.android.exoplayer2.util.Log.w(r5, r10)
            return
        L43:
            com.google.android.exoplayer2.util.ParsableBitArray r2 = r10.serviceBlockPacket
            byte[] r0 = r0.packetData
            r2.reset(r0, r1)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.serviceBlockPacket
            r1 = 3
            int r0 = r0.readBits(r1)
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r10.serviceBlockPacket
            r2 = 5
            int r1 = r1.readBits(r2)
            r2 = 7
            if (r0 != r2) goto L6e
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.serviceBlockPacket
            r0.skipBits(r3)
            com.google.android.exoplayer2.util.ParsableBitArray r0 = r10.serviceBlockPacket
            r3 = 6
            int r0 = r0.readBits(r3)
            if (r0 >= r2) goto L6e
            java.lang.String r2 = "Invalid extended service number: "
            J3.C1344j.g(r0, r2, r5)
        L6e:
            if (r1 != 0) goto L89
            if (r0 == 0) goto Lf7
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r1 = "serviceNumber is non-zero ("
            r10.<init>(r1)
            r10.append(r0)
            java.lang.String r0 = ") when blockSize is 0"
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            com.google.android.exoplayer2.util.Log.w(r5, r10)
            return
        L89:
            int r1 = r10.selectedServiceNumber
            if (r0 == r1) goto L8f
            goto Lf7
        L8f:
            r0 = 0
        L90:
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r10.serviceBlockPacket
            int r1 = r1.bitsLeft()
            if (r1 <= 0) goto Lef
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r10.serviceBlockPacket
            r2 = 8
            int r1 = r1.readBits(r2)
            r3 = 16
            r6 = 255(0xff, float:3.57E-43)
            r7 = 159(0x9f, float:2.23E-43)
            r8 = 127(0x7f, float:1.78E-43)
            r9 = 31
            if (r1 == r3) goto Lcb
            if (r1 > r9) goto Lb2
            r10.handleC0Command(r1)
            goto L90
        Lb2:
            if (r1 > r8) goto Lb9
            r10.handleG0Character(r1)
        Lb7:
            r0 = r4
            goto L90
        Lb9:
            if (r1 > r7) goto Lbf
            r10.handleC1Command(r1)
            goto Lb7
        Lbf:
            if (r1 > r6) goto Lc5
            r10.handleG1Character(r1)
            goto Lb7
        Lc5:
            java.lang.String r2 = "Invalid base command: "
            J3.C1344j.g(r1, r2, r5)
            goto L90
        Lcb:
            com.google.android.exoplayer2.util.ParsableBitArray r1 = r10.serviceBlockPacket
            int r1 = r1.readBits(r2)
            if (r1 > r9) goto Ld7
            r10.handleC2Command(r1)
            goto L90
        Ld7:
            if (r1 > r8) goto Ldd
            r10.handleG2Character(r1)
            goto Lb7
        Ldd:
            if (r1 > r7) goto Le3
            r10.handleC3Command(r1)
            goto L90
        Le3:
            if (r1 > r6) goto Le9
            r10.handleG3Character(r1)
            goto Lb7
        Le9:
            java.lang.String r2 = "Invalid extended command: "
            J3.C1344j.g(r1, r2, r5)
            goto L90
        Lef:
            if (r0 == 0) goto Lf7
            java.util.List r0 = r10.getDisplayCues()
            r10.cues = r0
        Lf7:
            return
    }

    private void resetCueBuilders() {
            r2 = this;
            r0 = 0
        L1:
            r1 = 8
            if (r0 >= r1) goto Lf
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r1 = r2.cueBuilders
            r1 = r1[r0]
            r1.reset()
            int r0 = r0 + 1
            goto L1
        Lf:
            return
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    public com.google.android.exoplayer2.text.Subtitle createSubtitle() {
            r1 = this;
            java.util.List<com.google.android.exoplayer2.text.Cue> r0 = r1.cues
            r1.lastCues = r0
            com.google.android.exoplayer2.text.cea.CeaSubtitle r1 = new com.google.android.exoplayer2.text.cea.CeaSubtitle
            r1.<init>(r0)
            return r1
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    public void decode(com.google.android.exoplayer2.text.SubtitleInputBuffer r8) {
            r7 = this;
            java.nio.ByteBuffer r0 = r8.data
            byte[] r0 = r0.array()
            com.google.android.exoplayer2.util.ParsableByteArray r1 = r7.ccData
            java.nio.ByteBuffer r8 = r8.data
            int r8 = r8.limit()
            r1.reset(r0, r8)
        L11:
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r7.ccData
            int r8 = r8.bytesLeft()
            r0 = 3
            if (r8 < r0) goto L93
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r7.ccData
            int r8 = r8.readUnsignedByte()
            r1 = r8 & 3
            r2 = 4
            r8 = r8 & r2
            r3 = 0
            r4 = 1
            if (r8 != r2) goto L2a
            r8 = r4
            goto L2b
        L2a:
            r8 = r3
        L2b:
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r7.ccData
            int r2 = r2.readUnsignedByte()
            byte r2 = (byte) r2
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r7.ccData
            int r5 = r5.readUnsignedByte()
            byte r5 = (byte) r5
            r6 = 2
            if (r1 == r6) goto L3f
            if (r1 == r0) goto L3f
            goto L11
        L3f:
            if (r8 != 0) goto L42
            goto L11
        L42:
            if (r1 != r0) goto L63
            r7.finalizeCurrentPacket()
            r8 = r2 & 192(0xc0, float:2.69E-43)
            int r8 = r8 >> 6
            r0 = r2 & 63
            if (r0 != 0) goto L51
            r0 = 64
        L51:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$DtvCcPacket r1 = new com.google.android.exoplayer2.text.cea.Cea708Decoder$DtvCcPacket
            r1.<init>(r8, r0)
            r7.currentDtvCcPacket = r1
            byte[] r8 = r1.packetData
            int r0 = r1.currentIndex
            int r2 = r0 + 1
            r1.currentIndex = r2
            r8[r0] = r5
            goto L84
        L63:
            if (r1 != r6) goto L66
            r3 = r4
        L66:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r3)
            com.google.android.exoplayer2.text.cea.Cea708Decoder$DtvCcPacket r8 = r7.currentDtvCcPacket
            if (r8 != 0) goto L75
            java.lang.String r8 = "Cea708Decoder"
            java.lang.String r0 = "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START"
            com.google.android.exoplayer2.util.Log.e(r8, r0)
            goto L11
        L75:
            byte[] r0 = r8.packetData
            int r1 = r8.currentIndex
            int r3 = r1 + 1
            r8.currentIndex = r3
            r0[r1] = r2
            int r1 = r1 + r6
            r8.currentIndex = r1
            r0[r3] = r5
        L84:
            com.google.android.exoplayer2.text.cea.Cea708Decoder$DtvCcPacket r8 = r7.currentDtvCcPacket
            int r0 = r8.currentIndex
            int r8 = r8.packetSize
            int r8 = r8 * r6
            int r8 = r8 - r4
            if (r0 != r8) goto L11
            r7.finalizeCurrentPacket()
            goto L11
        L93:
            return
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.text.SubtitleInputBuffer dequeueInputBuffer() throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r0 = this;
            com.google.android.exoplayer2.text.SubtitleInputBuffer r0 = super.dequeueInputBuffer()
            return r0
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.text.SubtitleOutputBuffer dequeueOutputBuffer() throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r0 = this;
            com.google.android.exoplayer2.text.SubtitleOutputBuffer r0 = super.dequeueOutputBuffer()
            return r0
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
            r3 = this;
            super.flush()
            r0 = 0
            r3.cues = r0
            r3.lastCues = r0
            r1 = 0
            r3.currentWindow = r1
            com.google.android.exoplayer2.text.cea.Cea708Decoder$CueBuilder[] r2 = r3.cueBuilders
            r1 = r2[r1]
            r3.currentCueBuilder = r1
            r3.resetCueBuilders()
            r3.currentDtvCcPacket = r0
            return
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = "Cea708Decoder"
            return r0
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    public boolean isNewSubtitleDataAvailable() {
            r1 = this;
            java.util.List<com.google.android.exoplayer2.text.Cue> r0 = r1.cues
            java.util.List<com.google.android.exoplayer2.text.Cue> r1 = r1.lastCues
            if (r0 == r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    public /* bridge */ /* synthetic */ void queueInputBuffer(com.google.android.exoplayer2.text.SubtitleInputBuffer r1) throws com.google.android.exoplayer2.text.SubtitleDecoderException {
            r0 = this;
            super.queueInputBuffer(r1)
            return
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ void release() {
            r0 = this;
            super.release()
            return
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.text.SubtitleDecoder
    public /* bridge */ /* synthetic */ void setPositionUs(long r1) {
            r0 = this;
            super.setPositionUs(r1)
            return
    }
}
