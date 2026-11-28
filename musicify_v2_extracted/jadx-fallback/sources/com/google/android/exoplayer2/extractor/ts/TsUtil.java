package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class TsUtil {
    private TsUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int findSyncBytePosition(byte[] r2, int r3, int r4) {
        L0:
            if (r3 >= r4) goto Lb
            r0 = r2[r3]
            r1 = 71
            if (r0 == r1) goto Lb
            int r3 = r3 + 1
            goto L0
        Lb:
            return r3
    }

    public static long readPcrFromPacket(com.google.android.exoplayer2.util.ParsableByteArray r3, int r4, int r5) {
            r3.setPosition(r4)
            int r4 = r3.bytesLeft()
            r0 = 5
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r0) goto L10
            return r1
        L10:
            int r4 = r3.readInt()
            r0 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r4
            if (r0 == 0) goto L1a
            return r1
        L1a:
            r0 = 2096896(0x1fff00, float:2.938377E-39)
            r0 = r0 & r4
            int r0 = r0 >> 8
            if (r0 == r5) goto L23
            return r1
        L23:
            r4 = r4 & 32
            if (r4 == 0) goto L49
            int r4 = r3.readUnsignedByte()
            r5 = 7
            if (r4 < r5) goto L49
            int r4 = r3.bytesLeft()
            if (r4 < r5) goto L49
            int r4 = r3.readUnsignedByte()
            r5 = 16
            r4 = r4 & r5
            if (r4 != r5) goto L49
            r4 = 6
            byte[] r5 = new byte[r4]
            r0 = 0
            r3.readBytes(r5, r0, r4)
            long r3 = readPcrValueFromPcrBytes(r5)
            return r3
        L49:
            return r1
    }

    private static long readPcrValueFromPcrBytes(byte[] r8) {
            r0 = 0
            r0 = r8[r0]
            long r0 = (long) r0
            r2 = 255(0xff, double:1.26E-321)
            long r0 = r0 & r2
            r4 = 25
            long r0 = r0 << r4
            r4 = 1
            r5 = r8[r4]
            long r5 = (long) r5
            long r5 = r5 & r2
            r7 = 17
            long r5 = r5 << r7
            long r0 = r0 | r5
            r5 = 2
            r5 = r8[r5]
            long r5 = (long) r5
            long r5 = r5 & r2
            r7 = 9
            long r5 = r5 << r7
            long r0 = r0 | r5
            r5 = 3
            r5 = r8[r5]
            long r5 = (long) r5
            long r5 = r5 & r2
            long r4 = r5 << r4
            long r0 = r0 | r4
            r4 = 4
            r8 = r8[r4]
            long r4 = (long) r8
            long r2 = r2 & r4
            r8 = 7
            long r2 = r2 >> r8
            long r0 = r0 | r2
            return r0
    }
}
