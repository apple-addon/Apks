package com.google.android.exoplayer2.extractor.mp4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class Sniffer {
    private static final int[] COMPATIBLE_BRANDS = null;
    private static final int SEARCH_LENGTH = 4096;

    static {
            r0 = 26
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153} // fill-array
            com.google.android.exoplayer2.extractor.mp4.Sniffer.COMPATIBLE_BRANDS = r0
            return
    }

    private Sniffer() {
            r0 = this;
            r0.<init>()
            return
    }

    private static boolean isCompatibleBrand(int r6) {
            int r0 = r6 >>> 8
            r1 = 3368816(0x336770, float:4.720717E-39)
            r2 = 1
            if (r0 != r1) goto L9
            return r2
        L9:
            int[] r0 = com.google.android.exoplayer2.extractor.mp4.Sniffer.COMPATIBLE_BRANDS
            int r1 = r0.length
            r3 = 0
            r4 = r3
        Le:
            if (r4 >= r1) goto L18
            r5 = r0[r4]
            if (r5 != r6) goto L15
            return r2
        L15:
            int r4 = r4 + 1
            goto Le
        L18:
            return r3
    }

    public static boolean sniffFragmented(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException {
            r0 = 1
            boolean r1 = sniffInternal(r1, r0)
            return r1
    }

    private static boolean sniffInternal(com.google.android.exoplayer2.extractor.ExtractorInput r21, boolean r22) throws java.io.IOException, java.lang.InterruptedException {
            r0 = r21
            long r1 = r0.getLength()
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r6 = 4096(0x1000, double:2.0237E-320)
            if (r5 == 0) goto L14
            int r8 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r8 <= 0) goto L13
            goto L14
        L13:
            r6 = r1
        L14:
            int r6 = (int) r6
            com.google.android.exoplayer2.util.ParsableByteArray r7 = new com.google.android.exoplayer2.util.ParsableByteArray
            r8 = 64
            r7.<init>(r8)
            r8 = 0
            r9 = r8
            r10 = r9
        L1f:
            if (r9 >= r6) goto Le4
            r12 = 8
            r7.reset(r12)
            byte[] r13 = r7.data
            r0.peekFully(r13, r8, r12)
            long r13 = r7.readUnsignedInt()
            int r15 = r7.readInt()
            r16 = 1
            int r16 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r16 != 0) goto L4e
            byte[] r13 = r7.data
            r0.peekFully(r13, r12, r12)
            r13 = 16
            r7.setLimit(r13)
            long r16 = r7.readLong()
            r4 = r8
            r18 = r9
            r3 = r13
            r13 = r16
            goto L69
        L4e:
            r16 = 0
            int r16 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r16 != 0) goto L65
            long r16 = r0.getLength()
            int r18 = (r16 > r3 ? 1 : (r16 == r3 ? 0 : -1))
            if (r18 == 0) goto L65
            long r13 = r0.getPeekPosition()
            long r16 = r16 - r13
            long r13 = (long) r12
            long r13 = r16 + r13
        L65:
            r4 = r8
            r18 = r9
            r3 = r12
        L69:
            long r8 = (long) r3
            int r19 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r19 >= 0) goto L6f
            return r4
        L6f:
            int r3 = r18 + r3
            r18 = r4
            r4 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r15 != r4) goto L88
            int r4 = (int) r13
            int r6 = r6 + r4
            if (r5 == 0) goto L82
            long r8 = (long) r6
            int r4 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r4 <= 0) goto L82
            int r6 = (int) r1
        L82:
            r9 = r3
            r8 = r18
            r3 = -1
            goto L1f
        L88:
            r4 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r15 == r4) goto Le2
            r4 = 1836475768(0x6d766578, float:4.7659988E27)
            if (r15 != r4) goto L93
            goto Le2
        L93:
            long r11 = (long) r3
            long r11 = r11 + r13
            long r11 = r11 - r8
            r20 = r5
            long r4 = (long) r6
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 < 0) goto L9e
            goto Le4
        L9e:
            long r13 = r13 - r8
            int r5 = (int) r13
            int r9 = r3 + r5
            r3 = 1718909296(0x66747970, float:2.8862439E23)
            if (r15 != r3) goto Ld6
            r4 = 8
            if (r5 >= r4) goto Lac
            return r18
        Lac:
            r7.reset(r5)
            byte[] r3 = r7.data
            r4 = r18
            r0.peekFully(r3, r4, r5)
            int r5 = r5 / 4
            r3 = 0
        Lb9:
            if (r3 >= r5) goto Ld2
            r8 = 1
            if (r3 != r8) goto Lc3
            r8 = 4
            r7.skipBytes(r8)
            goto Lcf
        Lc3:
            int r8 = r7.readInt()
            boolean r8 = isCompatibleBrand(r8)
            if (r8 == 0) goto Lcf
            r10 = 1
            goto Ld2
        Lcf:
            int r3 = r3 + 1
            goto Lb9
        Ld2:
            if (r10 != 0) goto Ldb
            r4 = 0
            return r4
        Ld6:
            if (r5 == 0) goto Ldb
            r0.advancePeekPosition(r5)
        Ldb:
            r5 = r20
            r3 = -1
            r8 = 0
            goto L1f
        Le2:
            r0 = 1
            goto Le5
        Le4:
            r0 = 0
        Le5:
            if (r10 == 0) goto Lee
            r1 = r22
            if (r1 != r0) goto Lee
            r19 = 1
            return r19
        Lee:
            r4 = 0
            return r4
    }

    public static boolean sniffUnfragmented(com.google.android.exoplayer2.extractor.ExtractorInput r1) throws java.io.IOException, java.lang.InterruptedException {
            r0 = 0
            boolean r1 = sniffInternal(r1, r0)
            return r1
    }
}
