package com.google.android.exoplayer2.text.dvb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class DvbParser {
    private static final int DATA_TYPE_24_TABLE_DATA = 32;
    private static final int DATA_TYPE_28_TABLE_DATA = 33;
    private static final int DATA_TYPE_2BP_CODE_STRING = 16;
    private static final int DATA_TYPE_48_TABLE_DATA = 34;
    private static final int DATA_TYPE_4BP_CODE_STRING = 17;
    private static final int DATA_TYPE_8BP_CODE_STRING = 18;
    private static final int DATA_TYPE_END_LINE = 240;
    private static final int OBJECT_CODING_PIXELS = 0;
    private static final int OBJECT_CODING_STRING = 1;
    private static final int PAGE_STATE_NORMAL = 0;
    private static final int REGION_DEPTH_4_BIT = 2;
    private static final int REGION_DEPTH_8_BIT = 3;
    private static final int SEGMENT_TYPE_CLUT_DEFINITION = 18;
    private static final int SEGMENT_TYPE_DISPLAY_DEFINITION = 20;
    private static final int SEGMENT_TYPE_OBJECT_DATA = 19;
    private static final int SEGMENT_TYPE_PAGE_COMPOSITION = 16;
    private static final int SEGMENT_TYPE_REGION_COMPOSITION = 17;
    private static final java.lang.String TAG = "DvbParser";
    private static final byte[] defaultMap2To4 = null;
    private static final byte[] defaultMap2To8 = null;
    private static final byte[] defaultMap4To8 = null;
    private android.graphics.Bitmap bitmap;
    private final android.graphics.Canvas canvas;
    private final com.google.android.exoplayer2.text.dvb.DvbParser.ClutDefinition defaultClutDefinition;
    private final com.google.android.exoplayer2.text.dvb.DvbParser.DisplayDefinition defaultDisplayDefinition;
    private final android.graphics.Paint defaultPaint;
    private final android.graphics.Paint fillRegionPaint;
    private final com.google.android.exoplayer2.text.dvb.DvbParser.SubtitleService subtitleService;

    /* JADX INFO: compiled from: MusicApp */
    public static final class ClutDefinition {
        public final int[] clutEntries2Bit;
        public final int[] clutEntries4Bit;
        public final int[] clutEntries8Bit;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final int f52579id;

        public ClutDefinition(int r1, int[] r2, int[] r3, int[] r4) {
                r0 = this;
                r0.<init>()
                r0.f52579id = r1
                r0.clutEntries2Bit = r2
                r0.clutEntries4Bit = r3
                r0.clutEntries8Bit = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DisplayDefinition {
        public final int height;
        public final int horizontalPositionMaximum;
        public final int horizontalPositionMinimum;
        public final int verticalPositionMaximum;
        public final int verticalPositionMinimum;
        public final int width;

        public DisplayDefinition(int r1, int r2, int r3, int r4, int r5, int r6) {
                r0 = this;
                r0.<init>()
                r0.width = r1
                r0.height = r2
                r0.horizontalPositionMinimum = r3
                r0.horizontalPositionMaximum = r4
                r0.verticalPositionMinimum = r5
                r0.verticalPositionMaximum = r6
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class ObjectData {
        public final byte[] bottomFieldData;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final int f52580id;
        public final boolean nonModifyingColorFlag;
        public final byte[] topFieldData;

        public ObjectData(int r1, boolean r2, byte[] r3, byte[] r4) {
                r0 = this;
                r0.<init>()
                r0.f52580id = r1
                r0.nonModifyingColorFlag = r2
                r0.topFieldData = r3
                r0.bottomFieldData = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PageComposition {
        public final android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser.PageRegion> regions;
        public final int state;
        public final int timeOutSecs;
        public final int version;

        public PageComposition(int r1, int r2, int r3, android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser.PageRegion> r4) {
                r0 = this;
                r0.<init>()
                r0.timeOutSecs = r1
                r0.version = r2
                r0.state = r3
                r0.regions = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PageRegion {
        public final int horizontalAddress;
        public final int verticalAddress;

        public PageRegion(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.horizontalAddress = r1
                r0.verticalAddress = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class RegionComposition {
        public final int clutId;
        public final int depth;
        public final boolean fillFlag;
        public final int height;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final int f52581id;
        public final int levelOfCompatibility;
        public final int pixelCode2Bit;
        public final int pixelCode4Bit;
        public final int pixelCode8Bit;
        public final android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser.RegionObject> regionObjects;
        public final int width;

        public RegionComposition(int r1, boolean r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser.RegionObject> r11) {
                r0 = this;
                r0.<init>()
                r0.f52581id = r1
                r0.fillFlag = r2
                r0.width = r3
                r0.height = r4
                r0.levelOfCompatibility = r5
                r0.depth = r6
                r0.clutId = r7
                r0.pixelCode8Bit = r8
                r0.pixelCode4Bit = r9
                r0.pixelCode2Bit = r10
                r0.regionObjects = r11
                return
        }

        public void mergeFrom(com.google.android.exoplayer2.text.dvb.DvbParser.RegionComposition r5) {
                r4 = this;
                android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$RegionObject> r5 = r5.regionObjects
                r0 = 0
            L3:
                int r1 = r5.size()
                if (r0 >= r1) goto L1b
                android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$RegionObject> r1 = r4.regionObjects
                int r2 = r5.keyAt(r0)
                java.lang.Object r3 = r5.valueAt(r0)
                com.google.android.exoplayer2.text.dvb.DvbParser$RegionObject r3 = (com.google.android.exoplayer2.text.dvb.DvbParser.RegionObject) r3
                r1.put(r2, r3)
                int r0 = r0 + 1
                goto L3
            L1b:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class RegionObject {
        public final int backgroundPixelCode;
        public final int foregroundPixelCode;
        public final int horizontalPosition;
        public final int provider;
        public final int type;
        public final int verticalPosition;

        public RegionObject(int r1, int r2, int r3, int r4, int r5, int r6) {
                r0 = this;
                r0.<init>()
                r0.type = r1
                r0.provider = r2
                r0.horizontalPosition = r3
                r0.verticalPosition = r4
                r0.foregroundPixelCode = r5
                r0.backgroundPixelCode = r6
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SubtitleService {
        public final android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser.ClutDefinition> ancillaryCluts;
        public final android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser.ObjectData> ancillaryObjects;
        public final int ancillaryPageId;
        public final android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser.ClutDefinition> cluts;
        public com.google.android.exoplayer2.text.dvb.DvbParser.DisplayDefinition displayDefinition;
        public final android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser.ObjectData> objects;
        public com.google.android.exoplayer2.text.dvb.DvbParser.PageComposition pageComposition;
        public final android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser.RegionComposition> regions;
        public final int subtitlePageId;

        public SubtitleService(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.subtitlePageId = r1
                r0.ancillaryPageId = r2
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>()
                r0.regions = r1
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>()
                r0.cluts = r1
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>()
                r0.objects = r1
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>()
                r0.ancillaryCluts = r1
                android.util.SparseArray r1 = new android.util.SparseArray
                r1.<init>()
                r0.ancillaryObjects = r1
                return
        }

        public void reset() {
                r1 = this;
                android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$RegionComposition> r0 = r1.regions
                r0.clear()
                android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition> r0 = r1.cluts
                r0.clear()
                android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData> r0 = r1.objects
                r0.clear()
                android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition> r0 = r1.ancillaryCluts
                r0.clear()
                android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData> r0 = r1.ancillaryObjects
                r0.clear()
                r0 = 0
                r1.displayDefinition = r0
                r1.pageComposition = r0
                return
        }
    }

    static {
            r0 = 4
            byte[] r1 = new byte[r0]
            r1 = {x001a: FILL_ARRAY_DATA , data: [0, 7, 8, 15} // fill-array
            com.google.android.exoplayer2.text.dvb.DvbParser.defaultMap2To4 = r1
            byte[] r0 = new byte[r0]
            r0 = {x0020: FILL_ARRAY_DATA , data: [0, 119, -120, -1} // fill-array
            com.google.android.exoplayer2.text.dvb.DvbParser.defaultMap2To8 = r0
            r0 = 16
            byte[] r0 = new byte[r0]
            r0 = {x0026: FILL_ARRAY_DATA , data: [0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1} // fill-array
            com.google.android.exoplayer2.text.dvb.DvbParser.defaultMap4To8 = r0
            return
    }

    public DvbParser(int r9, int r10) {
            r8 = this;
            r8.<init>()
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r8.defaultPaint = r0
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL_AND_STROKE
            r0.setStyle(r1)
            android.graphics.PorterDuffXfermode r1 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC
            r1.<init>(r2)
            r0.setXfermode(r1)
            r1 = 0
            r0.setPathEffect(r1)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r8.fillRegionPaint = r0
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
            r0.setStyle(r2)
            android.graphics.PorterDuffXfermode r2 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.DST_OVER
            r2.<init>(r3)
            r0.setXfermode(r2)
            r0.setPathEffect(r1)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>()
            r8.canvas = r0
            com.google.android.exoplayer2.text.dvb.DvbParser$DisplayDefinition r1 = new com.google.android.exoplayer2.text.dvb.DvbParser$DisplayDefinition
            r6 = 0
            r7 = 575(0x23f, float:8.06E-43)
            r2 = 719(0x2cf, float:1.008E-42)
            r3 = 575(0x23f, float:8.06E-43)
            r4 = 0
            r5 = 719(0x2cf, float:1.008E-42)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.defaultDisplayDefinition = r1
            com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition r0 = new com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition
            int[] r1 = generateDefault2BitClutEntries()
            int[] r2 = generateDefault4BitClutEntries()
            int[] r3 = generateDefault8BitClutEntries()
            r0.<init>(r4, r1, r2, r3)
            r8.defaultClutDefinition = r0
            com.google.android.exoplayer2.text.dvb.DvbParser$SubtitleService r0 = new com.google.android.exoplayer2.text.dvb.DvbParser$SubtitleService
            r0.<init>(r9, r10)
            r8.subtitleService = r0
            return
    }

    private static byte[] buildClutMapTable(int r3, int r4, com.google.android.exoplayer2.util.ParsableBitArray r5) {
            byte[] r0 = new byte[r3]
            r1 = 0
        L3:
            if (r1 >= r3) goto Lf
            int r2 = r5.readBits(r4)
            byte r2 = (byte) r2
            r0[r1] = r2
            int r1 = r1 + 1
            goto L3
        Lf:
            return r0
    }

    private static int[] generateDefault2BitClutEntries() {
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = -8421505(0xffffffffff7f7f7f, float:-3.3961514E38)
            r2 = 0
            r3 = -1
            int[] r0 = new int[]{r2, r3, r0, r1}
            return r0
    }

    private static int[] generateDefault4BitClutEntries() {
            r0 = 16
            int[] r1 = new int[r0]
            r2 = 0
            r1[r2] = r2
            r3 = 1
        L8:
            if (r3 >= r0) goto L4b
            r4 = 8
            r5 = 255(0xff, float:3.57E-43)
            if (r3 >= r4) goto L2c
            r4 = r3 & 1
            if (r4 == 0) goto L16
            r4 = r5
            goto L17
        L16:
            r4 = r2
        L17:
            r6 = r3 & 2
            if (r6 == 0) goto L1d
            r6 = r5
            goto L1e
        L1d:
            r6 = r2
        L1e:
            r7 = r3 & 4
            if (r7 == 0) goto L24
            r7 = r5
            goto L25
        L24:
            r7 = r2
        L25:
            int r4 = getColor(r5, r4, r6, r7)
            r1[r3] = r4
            goto L48
        L2c:
            r4 = r3 & 1
            r6 = 127(0x7f, float:1.78E-43)
            if (r4 == 0) goto L34
            r4 = r6
            goto L35
        L34:
            r4 = r2
        L35:
            r7 = r3 & 2
            if (r7 == 0) goto L3b
            r7 = r6
            goto L3c
        L3b:
            r7 = r2
        L3c:
            r8 = r3 & 4
            if (r8 == 0) goto L41
            goto L42
        L41:
            r6 = r2
        L42:
            int r4 = getColor(r5, r4, r7, r6)
            r1[r3] = r4
        L48:
            int r3 = r3 + 1
            goto L8
        L4b:
            return r1
    }

    private static int[] generateDefault8BitClutEntries() {
            r0 = 256(0x100, float:3.59E-43)
            int[] r1 = new int[r0]
            r2 = 0
            r1[r2] = r2
            r3 = r2
        L8:
            if (r3 >= r0) goto L116
            r4 = 8
            r5 = 255(0xff, float:3.57E-43)
            if (r3 >= r4) goto L2e
            r4 = r3 & 1
            if (r4 == 0) goto L16
            r4 = r5
            goto L17
        L16:
            r4 = r2
        L17:
            r6 = r3 & 2
            if (r6 == 0) goto L1d
            r6 = r5
            goto L1e
        L1d:
            r6 = r2
        L1e:
            r7 = r3 & 4
            if (r7 == 0) goto L23
            goto L24
        L23:
            r5 = r2
        L24:
            r7 = 63
            int r4 = getColor(r7, r4, r6, r5)
            r1[r3] = r4
            goto L112
        L2e:
            r6 = r3 & 136(0x88, float:1.9E-43)
            r7 = 170(0xaa, float:2.38E-43)
            r8 = 85
            if (r6 == 0) goto Le1
            r9 = 127(0x7f, float:1.78E-43)
            if (r6 == r4) goto Laf
            r4 = 128(0x80, float:1.8E-43)
            r7 = 43
            if (r6 == r4) goto L79
            r4 = 136(0x88, float:1.9E-43)
            if (r6 == r4) goto L46
            goto L112
        L46:
            r4 = r3 & 1
            if (r4 == 0) goto L4c
            r4 = r7
            goto L4d
        L4c:
            r4 = r2
        L4d:
            r6 = r3 & 16
            if (r6 == 0) goto L53
            r6 = r8
            goto L54
        L53:
            r6 = r2
        L54:
            int r4 = r4 + r6
            r6 = r3 & 2
            if (r6 == 0) goto L5b
            r6 = r7
            goto L5c
        L5b:
            r6 = r2
        L5c:
            r9 = r3 & 32
            if (r9 == 0) goto L62
            r9 = r8
            goto L63
        L62:
            r9 = r2
        L63:
            int r6 = r6 + r9
            r9 = r3 & 4
            if (r9 == 0) goto L69
            goto L6a
        L69:
            r7 = r2
        L6a:
            r9 = r3 & 64
            if (r9 == 0) goto L6f
            goto L70
        L6f:
            r8 = r2
        L70:
            int r7 = r7 + r8
            int r4 = getColor(r5, r4, r6, r7)
            r1[r3] = r4
            goto L112
        L79:
            r4 = r3 & 1
            if (r4 == 0) goto L7f
            r4 = r7
            goto L80
        L7f:
            r4 = r2
        L80:
            int r4 = r4 + r9
            r6 = r3 & 16
            if (r6 == 0) goto L87
            r6 = r8
            goto L88
        L87:
            r6 = r2
        L88:
            int r4 = r4 + r6
            r6 = r3 & 2
            if (r6 == 0) goto L8f
            r6 = r7
            goto L90
        L8f:
            r6 = r2
        L90:
            int r6 = r6 + r9
            r10 = r3 & 32
            if (r10 == 0) goto L97
            r10 = r8
            goto L98
        L97:
            r10 = r2
        L98:
            int r6 = r6 + r10
            r10 = r3 & 4
            if (r10 == 0) goto L9e
            goto L9f
        L9e:
            r7 = r2
        L9f:
            int r7 = r7 + r9
            r9 = r3 & 64
            if (r9 == 0) goto La5
            goto La6
        La5:
            r8 = r2
        La6:
            int r7 = r7 + r8
            int r4 = getColor(r5, r4, r6, r7)
            r1[r3] = r4
            goto L112
        Laf:
            r4 = r3 & 1
            if (r4 == 0) goto Lb5
            r4 = r8
            goto Lb6
        Lb5:
            r4 = r2
        Lb6:
            r5 = r3 & 16
            if (r5 == 0) goto Lbc
            r5 = r7
            goto Lbd
        Lbc:
            r5 = r2
        Lbd:
            int r4 = r4 + r5
            r5 = r3 & 2
            if (r5 == 0) goto Lc4
            r5 = r8
            goto Lc5
        Lc4:
            r5 = r2
        Lc5:
            r6 = r3 & 32
            if (r6 == 0) goto Lcb
            r6 = r7
            goto Lcc
        Lcb:
            r6 = r2
        Lcc:
            int r5 = r5 + r6
            r6 = r3 & 4
            if (r6 == 0) goto Ld2
            goto Ld3
        Ld2:
            r8 = r2
        Ld3:
            r6 = r3 & 64
            if (r6 == 0) goto Ld8
            goto Ld9
        Ld8:
            r7 = r2
        Ld9:
            int r8 = r8 + r7
            int r4 = getColor(r9, r4, r5, r8)
            r1[r3] = r4
            goto L112
        Le1:
            r4 = r3 & 1
            if (r4 == 0) goto Le7
            r4 = r8
            goto Le8
        Le7:
            r4 = r2
        Le8:
            r6 = r3 & 16
            if (r6 == 0) goto Lee
            r6 = r7
            goto Lef
        Lee:
            r6 = r2
        Lef:
            int r4 = r4 + r6
            r6 = r3 & 2
            if (r6 == 0) goto Lf6
            r6 = r8
            goto Lf7
        Lf6:
            r6 = r2
        Lf7:
            r9 = r3 & 32
            if (r9 == 0) goto Lfd
            r9 = r7
            goto Lfe
        Lfd:
            r9 = r2
        Lfe:
            int r6 = r6 + r9
            r9 = r3 & 4
            if (r9 == 0) goto L104
            goto L105
        L104:
            r8 = r2
        L105:
            r9 = r3 & 64
            if (r9 == 0) goto L10a
            goto L10b
        L10a:
            r7 = r2
        L10b:
            int r8 = r8 + r7
            int r4 = getColor(r5, r4, r6, r8)
            r1[r3] = r4
        L112:
            int r3 = r3 + 1
            goto L8
        L116:
            return r1
    }

    private static int getColor(int r0, int r1, int r2, int r3) {
            int r0 = r0 << 24
            int r1 = r1 << 16
            r0 = r0 | r1
            int r1 = r2 << 8
            r0 = r0 | r1
            r0 = r0 | r3
            return r0
    }

    private static int paint2BitPixelCodeString(com.google.android.exoplayer2.util.ParsableBitArray r9, int[] r10, byte[] r11, int r12, int r13, android.graphics.Paint r14, android.graphics.Canvas r15) {
            r6 = 0
            r0 = r6
        L2:
            r1 = 2
            int r2 = r9.readBits(r1)
            r3 = 1
            if (r2 == 0) goto Ld
            r7 = r0
            r8 = r3
            goto L59
        Ld:
            boolean r2 = r9.readBit()
            r4 = 3
            if (r2 == 0) goto L21
            int r2 = r9.readBits(r4)
            int r2 = r2 + r4
            int r1 = r9.readBits(r1)
        L1d:
            r7 = r0
            r8 = r2
            r2 = r1
            goto L59
        L21:
            boolean r2 = r9.readBit()
            if (r2 == 0) goto L2b
            r7 = r0
            r8 = r3
        L29:
            r2 = r6
            goto L59
        L2b:
            int r2 = r9.readBits(r1)
            if (r2 == 0) goto L57
            if (r2 == r3) goto L54
            if (r2 == r1) goto L48
            if (r2 == r4) goto L3b
            r7 = r0
        L38:
            r2 = r6
            r8 = r2
            goto L59
        L3b:
            r2 = 8
            int r2 = r9.readBits(r2)
            int r2 = r2 + 29
            int r1 = r9.readBits(r1)
            goto L1d
        L48:
            r2 = 4
            int r2 = r9.readBits(r2)
            int r2 = r2 + 12
            int r1 = r9.readBits(r1)
            goto L1d
        L54:
            r7 = r0
            r8 = r1
            goto L29
        L57:
            r7 = r3
            goto L38
        L59:
            if (r8 == 0) goto L73
            if (r14 == 0) goto L73
            if (r11 == 0) goto L61
            r2 = r11[r2]
        L61:
            r0 = r10[r2]
            r14.setColor(r0)
            float r1 = (float) r12
            float r2 = (float) r13
            int r0 = r12 + r8
            float r0 = (float) r0
            int r3 = r3 + r13
            float r4 = (float) r3
            r5 = r14
            r3 = r0
            r0 = r15
            r0.drawRect(r1, r2, r3, r4, r5)
        L73:
            int r12 = r12 + r8
            if (r7 == 0) goto L77
            return r12
        L77:
            r0 = r7
            goto L2
    }

    private static int paint4BitPixelCodeString(com.google.android.exoplayer2.util.ParsableBitArray r9, int[] r10, byte[] r11, int r12, int r13, android.graphics.Paint r14, android.graphics.Canvas r15) {
            r6 = 0
            r0 = r6
        L2:
            r1 = 4
            int r2 = r9.readBits(r1)
            r3 = 1
            if (r2 == 0) goto Le
            r7 = r0
            r8 = r3
            goto L66
        Le:
            boolean r2 = r9.readBit()
            r4 = 3
            if (r2 != 0) goto L25
            int r1 = r9.readBits(r4)
            if (r1 == 0) goto L21
            int r1 = r1 + 2
            r7 = r0
            r8 = r1
        L1f:
            r2 = r6
            goto L66
        L21:
            r7 = r3
        L22:
            r2 = r6
            r8 = r2
            goto L66
        L25:
            boolean r2 = r9.readBit()
            r7 = 2
            if (r2 != 0) goto L39
            int r2 = r9.readBits(r7)
            int r2 = r2 + r1
            int r1 = r9.readBits(r1)
        L35:
            r7 = r0
            r8 = r2
            r2 = r1
            goto L66
        L39:
            int r2 = r9.readBits(r7)
            if (r2 == 0) goto L63
            if (r2 == r3) goto L5f
            if (r2 == r7) goto L54
            if (r2 == r4) goto L47
            r7 = r0
            goto L22
        L47:
            r2 = 8
            int r2 = r9.readBits(r2)
            int r2 = r2 + 25
            int r1 = r9.readBits(r1)
            goto L35
        L54:
            int r2 = r9.readBits(r1)
            int r2 = r2 + 9
            int r1 = r9.readBits(r1)
            goto L35
        L5f:
            r2 = r6
            r8 = r7
            r7 = r0
            goto L66
        L63:
            r7 = r0
            r8 = r3
            goto L1f
        L66:
            if (r8 == 0) goto L80
            if (r14 == 0) goto L80
            if (r11 == 0) goto L6e
            r2 = r11[r2]
        L6e:
            r0 = r10[r2]
            r14.setColor(r0)
            float r1 = (float) r12
            float r2 = (float) r13
            int r0 = r12 + r8
            float r0 = (float) r0
            int r3 = r3 + r13
            float r4 = (float) r3
            r5 = r14
            r3 = r0
            r0 = r15
            r0.drawRect(r1, r2, r3, r4, r5)
        L80:
            int r12 = r12 + r8
            if (r7 == 0) goto L84
            return r12
        L84:
            r0 = r7
            goto L2
    }

    private static int paint8BitPixelCodeString(com.google.android.exoplayer2.util.ParsableBitArray r9, int[] r10, byte[] r11, int r12, int r13, android.graphics.Paint r14, android.graphics.Canvas r15) {
            r6 = 0
            r0 = r6
        L2:
            r1 = 8
            int r2 = r9.readBits(r1)
            r3 = 1
            if (r2 == 0) goto Le
            r7 = r0
            r8 = r3
            goto L2e
        Le:
            boolean r2 = r9.readBit()
            r4 = 7
            if (r2 != 0) goto L23
            int r1 = r9.readBits(r4)
            if (r1 == 0) goto L1f
            r7 = r0
            r8 = r1
            r2 = r6
            goto L2e
        L1f:
            r7 = r3
            r2 = r6
            r8 = r2
            goto L2e
        L23:
            int r2 = r9.readBits(r4)
            int r1 = r9.readBits(r1)
            r7 = r0
            r8 = r2
            r2 = r1
        L2e:
            if (r8 == 0) goto L48
            if (r14 == 0) goto L48
            if (r11 == 0) goto L36
            r2 = r11[r2]
        L36:
            r0 = r10[r2]
            r14.setColor(r0)
            float r1 = (float) r12
            float r2 = (float) r13
            int r0 = r12 + r8
            float r0 = (float) r0
            int r3 = r3 + r13
            float r4 = (float) r3
            r5 = r14
            r3 = r0
            r0 = r15
            r0.drawRect(r1, r2, r3, r4, r5)
        L48:
            int r12 = r12 + r8
            if (r7 == 0) goto L4c
            return r12
        L4c:
            r0 = r7
            goto L2
    }

    private static void paintPixelDataSubBlock(byte[] r9, int[] r10, int r11, int r12, int r13, android.graphics.Paint r14, android.graphics.Canvas r15) {
            com.google.android.exoplayer2.util.ParsableBitArray r0 = new com.google.android.exoplayer2.util.ParsableBitArray
            r0.<init>(r9)
            r9 = 0
            r7 = r9
            r8 = r7
            r3 = r12
            r4 = r13
            r13 = r8
        Lb:
            int r1 = r0.bitsLeft()
            if (r1 == 0) goto L88
            r1 = 8
            int r2 = r0.readBits(r1)
            r5 = 240(0xf0, float:3.36E-43)
            if (r2 == r5) goto L7e
            r5 = 3
            switch(r2) {
                case 16: goto L5c;
                case 17: goto L43;
                case 18: goto L39;
                default: goto L1f;
            }
        L1f:
            r5 = 4
            switch(r2) {
                case 32: goto L34;
                case 33: goto L2f;
                case 34: goto L28;
                default: goto L23;
            }
        L23:
            r1 = r10
            r5 = r14
            r6 = r15
            goto L84
        L28:
            r2 = 16
            byte[] r7 = buildClutMapTable(r2, r1, r0)
            goto L23
        L2f:
            byte[] r13 = buildClutMapTable(r5, r1, r0)
            goto L23
        L34:
            byte[] r8 = buildClutMapTable(r5, r5, r0)
            goto L23
        L39:
            r2 = 0
            r1 = r10
            r5 = r14
            r6 = r15
            int r3 = paint8BitPixelCodeString(r0, r1, r2, r3, r4, r5, r6)
            goto L84
        L43:
            r1 = r10
            r10 = r14
            r6 = r15
            if (r11 != r5) goto L51
            if (r7 != 0) goto L4d
            byte[] r14 = com.google.android.exoplayer2.text.dvb.DvbParser.defaultMap4To8
            goto L4e
        L4d:
            r14 = r7
        L4e:
            r2 = r14
        L4f:
            r5 = r10
            goto L53
        L51:
            r2 = r9
            goto L4f
        L53:
            int r3 = paint4BitPixelCodeString(r0, r1, r2, r3, r4, r5, r6)
            r10 = r5
            r0.byteAlign()
            goto L84
        L5c:
            r1 = r10
            r10 = r14
            r6 = r15
            if (r11 != r5) goto L6a
            if (r13 != 0) goto L66
            byte[] r14 = com.google.android.exoplayer2.text.dvb.DvbParser.defaultMap2To8
            goto L67
        L66:
            r14 = r13
        L67:
            r5 = r10
            r2 = r14
            goto L76
        L6a:
            r14 = 2
            if (r11 != r14) goto L74
            if (r8 != 0) goto L72
            byte[] r14 = com.google.android.exoplayer2.text.dvb.DvbParser.defaultMap2To4
            goto L67
        L72:
            r14 = r8
            goto L67
        L74:
            r2 = r9
            r5 = r10
        L76:
            int r3 = paint2BitPixelCodeString(r0, r1, r2, r3, r4, r5, r6)
            r0.byteAlign()
            goto L84
        L7e:
            r1 = r10
            r5 = r14
            r6 = r15
            int r4 = r4 + 2
            r3 = r12
        L84:
            r10 = r1
            r14 = r5
            r15 = r6
            goto Lb
        L88:
            return
    }

    private static void paintPixelDataSubBlocks(com.google.android.exoplayer2.text.dvb.DvbParser.ObjectData r7, com.google.android.exoplayer2.text.dvb.DvbParser.ClutDefinition r8, int r9, int r10, int r11, android.graphics.Paint r12, android.graphics.Canvas r13) {
            r0 = 3
            if (r9 != r0) goto L7
            int[] r8 = r8.clutEntries8Bit
        L5:
            r1 = r8
            goto L10
        L7:
            r0 = 2
            if (r9 != r0) goto Ld
            int[] r8 = r8.clutEntries4Bit
            goto L5
        Ld:
            int[] r8 = r8.clutEntries2Bit
            goto L5
        L10:
            byte[] r0 = r7.topFieldData
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            paintPixelDataSubBlock(r0, r1, r2, r3, r4, r5, r6)
            byte[] r0 = r7.bottomFieldData
            int r4 = r4 + 1
            paintPixelDataSubBlock(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    private static com.google.android.exoplayer2.text.dvb.DvbParser.ClutDefinition parseClutDefinition(com.google.android.exoplayer2.util.ParsableBitArray r24, int r25) {
            r0 = r24
            r1 = 8
            int r2 = r0.readBits(r1)
            r0.skipBits(r1)
            r3 = 2
            int r4 = r25 + (-2)
            int[] r5 = generateDefault2BitClutEntries()
            int[] r6 = generateDefault4BitClutEntries()
            int[] r7 = generateDefault8BitClutEntries()
        L1a:
            if (r4 <= 0) goto Lc3
            int r8 = r0.readBits(r1)
            int r9 = r0.readBits(r1)
            r10 = r9 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L2a
            r10 = r5
            goto L31
        L2a:
            r10 = r9 & 64
            if (r10 == 0) goto L30
            r10 = r6
            goto L31
        L30:
            r10 = r7
        L31:
            r9 = r9 & 1
            if (r9 == 0) goto L48
            int r9 = r0.readBits(r1)
            int r11 = r0.readBits(r1)
            int r12 = r0.readBits(r1)
            int r13 = r0.readBits(r1)
            int r4 = r4 + (-6)
            goto L68
        L48:
            r9 = 6
            int r11 = r0.readBits(r9)
            int r11 = r11 << r3
            r12 = 4
            int r13 = r0.readBits(r12)
            int r13 = r13 << r12
            int r14 = r0.readBits(r12)
            int r12 = r14 << 4
            int r14 = r0.readBits(r3)
            int r9 = r14 << 6
            int r4 = r4 + (-4)
            r23 = r13
            r13 = r9
            r9 = r11
            r11 = r23
        L68:
            r15 = 255(0xff, float:3.57E-43)
            if (r9 != 0) goto L6f
            r13 = r15
            r11 = 0
            r12 = 0
        L6f:
            r13 = r13 & r15
            int r13 = 255 - r13
            byte r13 = (byte) r13
            r25 = r4
            double r3 = (double) r9
            int r11 = r11 + (-128)
            r16 = r2
            double r1 = (double) r11
            r17 = 4608992865850220347(0x3ff66e978d4fdf3b, double:1.402)
            double r17 = r17 * r1
            r11 = r10
            double r9 = r17 + r3
            int r9 = (int) r9
            int r12 = r12 + (-128)
            double r14 = (double) r12
            r19 = 4599871095020959050(0x3fd60663c74fb54a, double:0.34414)
            double r19 = r19 * r14
            double r19 = r3 - r19
            r21 = 4604607620821057148(0x3fe6da3c21187e7c, double:0.71414)
            double r1 = r1 * r21
            double r1 = r19 - r1
            int r1 = (int) r1
            r19 = 4610659197712347431(0x3ffc5a1cac083127, double:1.772)
            double r14 = r14 * r19
            double r14 = r14 + r3
            int r2 = (int) r14
            r3 = 255(0xff, float:3.57E-43)
            r10 = 0
            int r4 = com.google.android.exoplayer2.util.Util.constrainValue(r9, r10, r3)
            int r1 = com.google.android.exoplayer2.util.Util.constrainValue(r1, r10, r3)
            int r2 = com.google.android.exoplayer2.util.Util.constrainValue(r2, r10, r3)
            int r1 = getColor(r13, r4, r1, r2)
            r11[r8] = r1
            r4 = r25
            r2 = r16
            r1 = 8
            r3 = 2
            goto L1a
        Lc3:
            r16 = r2
            com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition r0 = new com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition
            r1 = r16
            r0.<init>(r1, r5, r6, r7)
            return r0
    }

    private static com.google.android.exoplayer2.text.dvb.DvbParser.DisplayDefinition parseDisplayDefinition(com.google.android.exoplayer2.util.ParsableBitArray r9) {
            r0 = 4
            r9.skipBits(r0)
            boolean r0 = r9.readBit()
            r1 = 3
            r9.skipBits(r1)
            r1 = 16
            int r3 = r9.readBits(r1)
            int r4 = r9.readBits(r1)
            if (r0 == 0) goto L2d
            int r0 = r9.readBits(r1)
            int r2 = r9.readBits(r1)
            int r5 = r9.readBits(r1)
            int r9 = r9.readBits(r1)
            r8 = r9
            r6 = r2
            r7 = r5
            r5 = r0
            goto L32
        L2d:
            r0 = 0
            r5 = r0
            r7 = r5
            r6 = r3
            r8 = r4
        L32:
            com.google.android.exoplayer2.text.dvb.DvbParser$DisplayDefinition r2 = new com.google.android.exoplayer2.text.dvb.DvbParser$DisplayDefinition
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    private static com.google.android.exoplayer2.text.dvb.DvbParser.ObjectData parseObjectData(com.google.android.exoplayer2.util.ParsableBitArray r6) {
            r0 = 16
            int r1 = r6.readBits(r0)
            r2 = 4
            r6.skipBits(r2)
            r2 = 2
            int r2 = r6.readBits(r2)
            boolean r3 = r6.readBit()
            r4 = 1
            r6.skipBits(r4)
            r5 = 0
            if (r2 != r4) goto L25
            r2 = 8
            int r2 = r6.readBits(r2)
            int r2 = r2 * r0
            r6.skipBits(r2)
            goto L3f
        L25:
            if (r2 != 0) goto L3f
            int r2 = r6.readBits(r0)
            int r0 = r6.readBits(r0)
            r4 = 0
            if (r2 <= 0) goto L37
            byte[] r5 = new byte[r2]
            r6.readBytes(r5, r4, r2)
        L37:
            if (r0 <= 0) goto L3f
            byte[] r2 = new byte[r0]
            r6.readBytes(r2, r4, r0)
            goto L40
        L3f:
            r2 = r5
        L40:
            com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData r6 = new com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData
            r6.<init>(r1, r3, r5, r2)
            return r6
    }

    private static com.google.android.exoplayer2.text.dvb.DvbParser.PageComposition parsePageComposition(com.google.android.exoplayer2.util.ParsableBitArray r9, int r10) {
            r0 = 8
            int r1 = r9.readBits(r0)
            r2 = 4
            int r2 = r9.readBits(r2)
            r3 = 2
            int r4 = r9.readBits(r3)
            r9.skipBits(r3)
            int r10 = r10 - r3
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>()
        L19:
            if (r10 <= 0) goto L37
            int r5 = r9.readBits(r0)
            r9.skipBits(r0)
            r6 = 16
            int r7 = r9.readBits(r6)
            int r6 = r9.readBits(r6)
            int r10 = r10 + (-6)
            com.google.android.exoplayer2.text.dvb.DvbParser$PageRegion r8 = new com.google.android.exoplayer2.text.dvb.DvbParser$PageRegion
            r8.<init>(r7, r6)
            r3.put(r5, r8)
            goto L19
        L37:
            com.google.android.exoplayer2.text.dvb.DvbParser$PageComposition r9 = new com.google.android.exoplayer2.text.dvb.DvbParser$PageComposition
            r9.<init>(r1, r2, r4, r3)
            return r9
    }

    private static com.google.android.exoplayer2.text.dvb.DvbParser.RegionComposition parseRegionComposition(com.google.android.exoplayer2.util.ParsableBitArray r25, int r26) {
            r0 = r25
            r1 = 8
            int r3 = r0.readBits(r1)
            r2 = 4
            r0.skipBits(r2)
            boolean r4 = r0.readBit()
            r5 = 3
            r0.skipBits(r5)
            r6 = 16
            int r7 = r0.readBits(r6)
            int r8 = r0.readBits(r6)
            r9 = r7
            int r7 = r0.readBits(r5)
            int r5 = r0.readBits(r5)
            r10 = 2
            r0.skipBits(r10)
            r11 = r8
            r8 = r5
            r5 = r9
            int r9 = r0.readBits(r1)
            int r12 = r0.readBits(r1)
            r13 = r11
            int r11 = r0.readBits(r2)
            r14 = r12
            int r12 = r0.readBits(r10)
            r0.skipBits(r10)
            int r15 = r26 + (-10)
            r16 = r13
            android.util.SparseArray r13 = new android.util.SparseArray
            r13.<init>()
        L4c:
            if (r15 <= 0) goto L9d
            int r1 = r0.readBits(r6)
            int r6 = r0.readBits(r10)
            int r20 = r0.readBits(r10)
            r10 = 12
            int r21 = r0.readBits(r10)
            r0.skipBits(r2)
            int r22 = r0.readBits(r10)
            int r10 = r15 + (-6)
            r2 = 1
            if (r6 == r2) goto L7b
            r2 = 2
            if (r6 != r2) goto L72
        L6f:
            r10 = 8
            goto L7d
        L72:
            r15 = 0
            r23 = r15
            r24 = r23
            r15 = r10
            r10 = 8
            goto L8b
        L7b:
            r2 = 2
            goto L6f
        L7d:
            int r17 = r0.readBits(r10)
            int r18 = r0.readBits(r10)
            int r15 = r15 + (-8)
            r23 = r17
            r24 = r18
        L8b:
            com.google.android.exoplayer2.text.dvb.DvbParser$RegionObject r18 = new com.google.android.exoplayer2.text.dvb.DvbParser$RegionObject
            r19 = r6
            r18.<init>(r19, r20, r21, r22, r23, r24)
            r6 = r18
            r13.put(r1, r6)
            r1 = r10
            r6 = 16
            r10 = r2
            r2 = 4
            goto L4c
        L9d:
            com.google.android.exoplayer2.text.dvb.DvbParser$RegionComposition r2 = new com.google.android.exoplayer2.text.dvb.DvbParser$RegionComposition
            r10 = r14
            r6 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r2
    }

    private static void parseSubtitlingSegment(com.google.android.exoplayer2.util.ParsableBitArray r6, com.google.android.exoplayer2.text.dvb.DvbParser.SubtitleService r7) {
            r0 = 8
            int r0 = r6.readBits(r0)
            r1 = 16
            int r2 = r6.readBits(r1)
            int r1 = r6.readBits(r1)
            int r3 = r6.getBytePosition()
            int r3 = r3 + r1
            int r4 = r1 * 8
            int r5 = r6.bitsLeft()
            if (r4 <= r5) goto L2c
            java.lang.String r7 = "DvbParser"
            java.lang.String r0 = "Data field length exceeds limit"
            com.google.android.exoplayer2.util.Log.w(r7, r0)
            int r7 = r6.bitsLeft()
            r6.skipBits(r7)
            return
        L2c:
            switch(r0) {
                case 16: goto La6;
                case 17: goto L7f;
                case 18: goto L5f;
                case 19: goto L3d;
                case 20: goto L31;
                default: goto L2f;
            }
        L2f:
            goto Ld0
        L31:
            int r0 = r7.subtitlePageId
            if (r2 != r0) goto Ld0
            com.google.android.exoplayer2.text.dvb.DvbParser$DisplayDefinition r0 = parseDisplayDefinition(r6)
            r7.displayDefinition = r0
            goto Ld0
        L3d:
            int r0 = r7.subtitlePageId
            if (r2 != r0) goto L4e
            com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData r0 = parseObjectData(r6)
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData> r7 = r7.objects
            int r1 = r0.f52580id
            r7.put(r1, r0)
            goto Ld0
        L4e:
            int r0 = r7.ancillaryPageId
            if (r2 != r0) goto Ld0
            com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData r0 = parseObjectData(r6)
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData> r7 = r7.ancillaryObjects
            int r1 = r0.f52580id
            r7.put(r1, r0)
            goto Ld0
        L5f:
            int r0 = r7.subtitlePageId
            if (r2 != r0) goto L6f
            com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition r0 = parseClutDefinition(r6, r1)
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition> r7 = r7.cluts
            int r1 = r0.f52579id
            r7.put(r1, r0)
            goto Ld0
        L6f:
            int r0 = r7.ancillaryPageId
            if (r2 != r0) goto Ld0
            com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition r0 = parseClutDefinition(r6, r1)
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition> r7 = r7.ancillaryCluts
            int r1 = r0.f52579id
            r7.put(r1, r0)
            goto Ld0
        L7f:
            com.google.android.exoplayer2.text.dvb.DvbParser$PageComposition r0 = r7.pageComposition
            int r4 = r7.subtitlePageId
            if (r2 != r4) goto Ld0
            if (r0 == 0) goto Ld0
            com.google.android.exoplayer2.text.dvb.DvbParser$RegionComposition r1 = parseRegionComposition(r6, r1)
            int r0 = r0.state
            if (r0 != 0) goto L9e
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$RegionComposition> r0 = r7.regions
            int r2 = r1.f52581id
            java.lang.Object r0 = r0.get(r2)
            com.google.android.exoplayer2.text.dvb.DvbParser$RegionComposition r0 = (com.google.android.exoplayer2.text.dvb.DvbParser.RegionComposition) r0
            if (r0 == 0) goto L9e
            r1.mergeFrom(r0)
        L9e:
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$RegionComposition> r7 = r7.regions
            int r0 = r1.f52581id
            r7.put(r0, r1)
            goto Ld0
        La6:
            int r0 = r7.subtitlePageId
            if (r2 != r0) goto Ld0
            com.google.android.exoplayer2.text.dvb.DvbParser$PageComposition r0 = r7.pageComposition
            com.google.android.exoplayer2.text.dvb.DvbParser$PageComposition r1 = parsePageComposition(r6, r1)
            int r2 = r1.state
            if (r2 == 0) goto Lc6
            r7.pageComposition = r1
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$RegionComposition> r0 = r7.regions
            r0.clear()
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition> r0 = r7.cluts
            r0.clear()
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData> r7 = r7.objects
            r7.clear()
            goto Ld0
        Lc6:
            if (r0 == 0) goto Ld0
            int r0 = r0.version
            int r2 = r1.version
            if (r0 == r2) goto Ld0
            r7.pageComposition = r1
        Ld0:
            int r7 = r6.getBytePosition()
            int r3 = r3 - r7
            r6.skipBytes(r3)
            return
    }

    public java.util.List<com.google.android.exoplayer2.text.Cue> decode(byte[] r19, int r20) {
            r18 = this;
            r0 = r18
            com.google.android.exoplayer2.util.ParsableBitArray r1 = new com.google.android.exoplayer2.util.ParsableBitArray
            r2 = r19
            r3 = r20
            r1.<init>(r2, r3)
        Lb:
            int r2 = r1.bitsLeft()
            r3 = 48
            if (r2 < r3) goto L23
            r2 = 8
            int r2 = r1.readBits(r2)
            r3 = 15
            if (r2 != r3) goto L23
            com.google.android.exoplayer2.text.dvb.DvbParser$SubtitleService r2 = r0.subtitleService
            parseSubtitlingSegment(r1, r2)
            goto Lb
        L23:
            com.google.android.exoplayer2.text.dvb.DvbParser$SubtitleService r1 = r0.subtitleService
            com.google.android.exoplayer2.text.dvb.DvbParser$PageComposition r2 = r1.pageComposition
            if (r2 != 0) goto L2c
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
        L2c:
            com.google.android.exoplayer2.text.dvb.DvbParser$DisplayDefinition r1 = r1.displayDefinition
            if (r1 == 0) goto L31
            goto L33
        L31:
            com.google.android.exoplayer2.text.dvb.DvbParser$DisplayDefinition r1 = r0.defaultDisplayDefinition
        L33:
            android.graphics.Bitmap r3 = r0.bitmap
            if (r3 == 0) goto L4d
            int r4 = r1.width
            int r4 = r4 + 1
            int r3 = r3.getWidth()
            if (r4 != r3) goto L4d
            int r3 = r1.height
            int r3 = r3 + 1
            android.graphics.Bitmap r4 = r0.bitmap
            int r4 = r4.getHeight()
            if (r3 == r4) goto L62
        L4d:
            int r3 = r1.width
            int r3 = r3 + 1
            int r4 = r1.height
            int r4 = r4 + 1
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r4, r5)
            r0.bitmap = r3
            android.graphics.Canvas r4 = r0.canvas
            r4.setBitmap(r3)
        L62:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$PageRegion> r2 = r2.regions
            r5 = 0
        L6a:
            int r6 = r2.size()
            if (r5 >= r6) goto L197
            android.graphics.Canvas r6 = r0.canvas
            r6.save()
            java.lang.Object r6 = r2.valueAt(r5)
            com.google.android.exoplayer2.text.dvb.DvbParser$PageRegion r6 = (com.google.android.exoplayer2.text.dvb.DvbParser.PageRegion) r6
            int r7 = r2.keyAt(r5)
            com.google.android.exoplayer2.text.dvb.DvbParser$SubtitleService r8 = r0.subtitleService
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$RegionComposition> r8 = r8.regions
            java.lang.Object r7 = r8.get(r7)
            com.google.android.exoplayer2.text.dvb.DvbParser$RegionComposition r7 = (com.google.android.exoplayer2.text.dvb.DvbParser.RegionComposition) r7
            int r8 = r6.horizontalAddress
            int r9 = r1.horizontalPositionMinimum
            int r8 = r8 + r9
            int r6 = r6.verticalAddress
            int r9 = r1.verticalPositionMinimum
            int r6 = r6 + r9
            int r9 = r7.width
            int r9 = r9 + r8
            int r10 = r1.horizontalPositionMaximum
            int r9 = java.lang.Math.min(r9, r10)
            int r10 = r7.height
            int r10 = r10 + r6
            int r11 = r1.verticalPositionMaximum
            int r10 = java.lang.Math.min(r10, r11)
            android.graphics.Canvas r11 = r0.canvas
            r11.clipRect(r8, r6, r9, r10)
            com.google.android.exoplayer2.text.dvb.DvbParser$SubtitleService r9 = r0.subtitleService
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition> r9 = r9.cluts
            int r10 = r7.clutId
            java.lang.Object r9 = r9.get(r10)
            com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition r9 = (com.google.android.exoplayer2.text.dvb.DvbParser.ClutDefinition) r9
            if (r9 != 0) goto Lc8
            com.google.android.exoplayer2.text.dvb.DvbParser$SubtitleService r9 = r0.subtitleService
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition> r9 = r9.ancillaryCluts
            int r10 = r7.clutId
            java.lang.Object r9 = r9.get(r10)
            com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition r9 = (com.google.android.exoplayer2.text.dvb.DvbParser.ClutDefinition) r9
            if (r9 != 0) goto Lc8
            com.google.android.exoplayer2.text.dvb.DvbParser$ClutDefinition r9 = r0.defaultClutDefinition
        Lc8:
            r11 = r9
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$RegionObject> r9 = r7.regionObjects
            r10 = 0
        Lcc:
            int r12 = r9.size()
            if (r10 >= r12) goto L120
            int r12 = r9.keyAt(r10)
            java.lang.Object r13 = r9.valueAt(r10)
            com.google.android.exoplayer2.text.dvb.DvbParser$RegionObject r13 = (com.google.android.exoplayer2.text.dvb.DvbParser.RegionObject) r13
            com.google.android.exoplayer2.text.dvb.DvbParser$SubtitleService r14 = r0.subtitleService
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData> r14 = r14.objects
            java.lang.Object r14 = r14.get(r12)
            com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData r14 = (com.google.android.exoplayer2.text.dvb.DvbParser.ObjectData) r14
            if (r14 != 0) goto Lf3
            com.google.android.exoplayer2.text.dvb.DvbParser$SubtitleService r14 = r0.subtitleService
            android.util.SparseArray<com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData> r14 = r14.ancillaryObjects
            java.lang.Object r12 = r14.get(r12)
            r14 = r12
            com.google.android.exoplayer2.text.dvb.DvbParser$ObjectData r14 = (com.google.android.exoplayer2.text.dvb.DvbParser.ObjectData) r14
        Lf3:
            if (r14 == 0) goto L118
            boolean r12 = r14.nonModifyingColorFlag
            if (r12 == 0) goto Lfc
            r12 = 0
        Lfa:
            r15 = r12
            goto Lff
        Lfc:
            android.graphics.Paint r12 = r0.defaultPaint
            goto Lfa
        Lff:
            int r12 = r7.depth
            int r4 = r13.horizontalPosition
            int r4 = r4 + r8
            int r13 = r13.verticalPosition
            int r13 = r13 + r6
            r20 = r2
            android.graphics.Canvas r2 = r0.canvas
            r16 = r13
            r13 = r4
            r4 = r10
            r10 = r14
            r14 = r16
            r16 = r2
            paintPixelDataSubBlocks(r10, r11, r12, r13, r14, r15, r16)
            goto L11b
        L118:
            r20 = r2
            r4 = r10
        L11b:
            int r10 = r4 + 1
            r2 = r20
            goto Lcc
        L120:
            r20 = r2
            boolean r2 = r7.fillFlag
            if (r2 == 0) goto L158
            int r2 = r7.depth
            r4 = 3
            if (r2 != r4) goto L132
            int[] r2 = r11.clutEntries8Bit
            int r4 = r7.pixelCode8Bit
            r2 = r2[r4]
            goto L142
        L132:
            r4 = 2
            if (r2 != r4) goto L13c
            int[] r2 = r11.clutEntries4Bit
            int r4 = r7.pixelCode4Bit
            r2 = r2[r4]
            goto L142
        L13c:
            int[] r2 = r11.clutEntries2Bit
            int r4 = r7.pixelCode2Bit
            r2 = r2[r4]
        L142:
            android.graphics.Paint r4 = r0.fillRegionPaint
            r4.setColor(r2)
            android.graphics.Canvas r9 = r0.canvas
            float r10 = (float) r8
            float r11 = (float) r6
            int r2 = r7.width
            int r2 = r2 + r8
            float r12 = (float) r2
            int r2 = r7.height
            int r2 = r2 + r6
            float r13 = (float) r2
            android.graphics.Paint r14 = r0.fillRegionPaint
            r9.drawRect(r10, r11, r12, r13, r14)
        L158:
            android.graphics.Bitmap r2 = r0.bitmap
            int r4 = r7.width
            int r9 = r7.height
            android.graphics.Bitmap r11 = android.graphics.Bitmap.createBitmap(r2, r8, r6, r4, r9)
            com.google.android.exoplayer2.text.Cue r10 = new com.google.android.exoplayer2.text.Cue
            float r2 = (float) r8
            int r4 = r1.width
            float r8 = (float) r4
            float r12 = r2 / r8
            float r2 = (float) r6
            int r6 = r1.height
            float r8 = (float) r6
            float r14 = r2 / r8
            int r2 = r7.width
            float r2 = (float) r2
            float r4 = (float) r4
            float r16 = r2 / r4
            int r2 = r7.height
            float r2 = (float) r2
            float r4 = (float) r6
            float r17 = r2 / r4
            r13 = 0
            r15 = 0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            r3.add(r10)
            android.graphics.Canvas r2 = r0.canvas
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.CLEAR
            r6 = 0
            r2.drawColor(r6, r4)
            android.graphics.Canvas r2 = r0.canvas
            r2.restore()
            int r5 = r5 + 1
            r2 = r20
            goto L6a
        L197:
            java.util.List r0 = java.util.Collections.unmodifiableList(r3)
            return r0
    }

    public void reset() {
            r0 = this;
            com.google.android.exoplayer2.text.dvb.DvbParser$SubtitleService r0 = r0.subtitleService
            r0.reset()
            return
    }
}
