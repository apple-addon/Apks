package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ParsableByteArray {
    public byte[] data;
    private int limit;
    private int position;

    public ParsableByteArray() {
            r1 = this;
            r1.<init>()
            byte[] r0 = com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY
            r1.data = r0
            return
    }

    public ParsableByteArray(int r2) {
            r1 = this;
            r1.<init>()
            byte[] r0 = new byte[r2]
            r1.data = r0
            r1.limit = r2
            return
    }

    public ParsableByteArray(byte[] r1) {
            r0 = this;
            r0.<init>()
            r0.data = r1
            int r1 = r1.length
            r0.limit = r1
            return
    }

    public ParsableByteArray(byte[] r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.data = r1
            r0.limit = r2
            return
    }

    public int bytesLeft() {
            r1 = this;
            int r0 = r1.limit
            int r1 = r1.position
            int r0 = r0 - r1
            return r0
    }

    public int capacity() {
            r0 = this;
            byte[] r0 = r0.data
            int r0 = r0.length
            return r0
    }

    public int getPosition() {
            r0 = this;
            int r0 = r0.position
            return r0
    }

    public int limit() {
            r0 = this;
            int r0 = r0.limit
            return r0
    }

    public char peekChar() {
            r2 = this;
            byte[] r0 = r2.data
            int r2 = r2.position
            r1 = r0[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            int r2 = r2 + 1
            r2 = r0[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r2 = r2 | r1
            char r2 = (char) r2
            return r2
    }

    public int peekUnsignedByte() {
            r1 = this;
            byte[] r0 = r1.data
            int r1 = r1.position
            r1 = r0[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            return r1
    }

    public void readBytes(com.google.android.exoplayer2.util.ParsableBitArray r3, int r4) {
            r2 = this;
            byte[] r0 = r3.data
            r1 = 0
            r2.readBytes(r0, r1, r4)
            r3.setPosition(r1)
            return
    }

    public void readBytes(java.nio.ByteBuffer r3, int r4) {
            r2 = this;
            byte[] r0 = r2.data
            int r1 = r2.position
            r3.put(r0, r1, r4)
            int r3 = r2.position
            int r3 = r3 + r4
            r2.position = r3
            return
    }

    public void readBytes(byte[] r3, int r4, int r5) {
            r2 = this;
            byte[] r0 = r2.data
            int r1 = r2.position
            java.lang.System.arraycopy(r0, r1, r3, r4, r5)
            int r3 = r2.position
            int r3 = r3 + r5
            r2.position = r3
            return
    }

    public double readDouble() {
            r2 = this;
            long r0 = r2.readLong()
            double r0 = java.lang.Double.longBitsToDouble(r0)
            return r0
    }

    public float readFloat() {
            r0 = this;
            int r0 = r0.readInt()
            float r0 = java.lang.Float.intBitsToFloat(r0)
            return r0
    }

    public int readInt() {
            r5 = this;
            byte[] r0 = r5.data
            int r1 = r5.position
            int r2 = r1 + 1
            r5.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            int r4 = r1 + 2
            r5.position = r4
            r2 = r0[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 16
            r2 = r2 | r3
            int r3 = r1 + 3
            r5.position = r3
            r4 = r0[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            r2 = r2 | r4
            int r1 = r1 + 4
            r5.position = r1
            r5 = r0[r3]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r5 = r5 | r2
            return r5
    }

    public int readInt24() {
            r5 = this;
            byte[] r0 = r5.data
            int r1 = r5.position
            int r2 = r1 + 1
            r5.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 24
            int r3 = r3 >> 8
            int r4 = r1 + 2
            r5.position = r4
            r2 = r0[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            int r1 = r1 + 3
            r5.position = r1
            r5 = r0[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r5 = r5 | r2
            return r5
    }

    public java.lang.String readLine() {
            r6 = this;
            int r0 = r6.bytesLeft()
            if (r0 != 0) goto L8
            r6 = 0
            return r6
        L8:
            int r0 = r6.position
        La:
            int r1 = r6.limit
            if (r0 >= r1) goto L1b
            byte[] r1 = r6.data
            r1 = r1[r0]
            boolean r1 = com.google.android.exoplayer2.util.Util.isLinebreak(r1)
            if (r1 != 0) goto L1b
            int r0 = r0 + 1
            goto La
        L1b:
            int r1 = r6.position
            int r2 = r0 - r1
            r3 = 3
            if (r2 < r3) goto L3d
            byte[] r2 = r6.data
            r4 = r2[r1]
            r5 = -17
            if (r4 != r5) goto L3d
            int r4 = r1 + 1
            r4 = r2[r4]
            r5 = -69
            if (r4 != r5) goto L3d
            int r4 = r1 + 2
            r2 = r2[r4]
            r4 = -65
            if (r2 != r4) goto L3d
            int r1 = r1 + r3
            r6.position = r1
        L3d:
            byte[] r1 = r6.data
            int r2 = r6.position
            int r3 = r0 - r2
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.fromUtf8Bytes(r1, r2, r3)
            r6.position = r0
            int r2 = r6.limit
            if (r0 != r2) goto L4e
            goto L69
        L4e:
            byte[] r3 = r6.data
            r4 = r3[r0]
            r5 = 13
            if (r4 != r5) goto L5d
            int r0 = r0 + 1
            r6.position = r0
            if (r0 != r2) goto L5d
            goto L69
        L5d:
            int r0 = r6.position
            r2 = r3[r0]
            r3 = 10
            if (r2 != r3) goto L69
            int r0 = r0 + 1
            r6.position = r0
        L69:
            return r1
    }

    public int readLittleEndianInt() {
            r5 = this;
            byte[] r0 = r5.data
            int r1 = r5.position
            int r2 = r1 + 1
            r5.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r4 = r1 + 2
            r5.position = r4
            r2 = r0[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            int r3 = r1 + 3
            r5.position = r3
            r4 = r0[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 16
            r2 = r2 | r4
            int r1 = r1 + 4
            r5.position = r1
            r5 = r0[r3]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 24
            r5 = r5 | r2
            return r5
    }

    public int readLittleEndianInt24() {
            r5 = this;
            byte[] r0 = r5.data
            int r1 = r5.position
            int r2 = r1 + 1
            r5.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r4 = r1 + 2
            r5.position = r4
            r2 = r0[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            int r1 = r1 + 3
            r5.position = r1
            r5 = r0[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 16
            r5 = r5 | r2
            return r5
    }

    public long readLittleEndianLong() {
            r11 = this;
            byte[] r0 = r11.data
            int r1 = r11.position
            int r2 = r1 + 1
            r11.position = r2
            r3 = r0[r1]
            long r3 = (long) r3
            r5 = 255(0xff, double:1.26E-321)
            long r3 = r3 & r5
            int r7 = r1 + 2
            r11.position = r7
            r2 = r0[r2]
            long r8 = (long) r2
            long r8 = r8 & r5
            r2 = 8
            long r8 = r8 << r2
            long r3 = r3 | r8
            int r8 = r1 + 3
            r11.position = r8
            r7 = r0[r7]
            long r9 = (long) r7
            long r9 = r9 & r5
            r7 = 16
            long r9 = r9 << r7
            long r3 = r3 | r9
            int r7 = r1 + 4
            r11.position = r7
            r8 = r0[r8]
            long r8 = (long) r8
            long r8 = r8 & r5
            r10 = 24
            long r8 = r8 << r10
            long r3 = r3 | r8
            int r8 = r1 + 5
            r11.position = r8
            r7 = r0[r7]
            long r9 = (long) r7
            long r9 = r9 & r5
            r7 = 32
            long r9 = r9 << r7
            long r3 = r3 | r9
            int r7 = r1 + 6
            r11.position = r7
            r8 = r0[r8]
            long r8 = (long) r8
            long r8 = r8 & r5
            r10 = 40
            long r8 = r8 << r10
            long r3 = r3 | r8
            int r8 = r1 + 7
            r11.position = r8
            r7 = r0[r7]
            long r9 = (long) r7
            long r9 = r9 & r5
            r7 = 48
            long r9 = r9 << r7
            long r3 = r3 | r9
            int r1 = r1 + r2
            r11.position = r1
            r11 = r0[r8]
            long r0 = (long) r11
            long r0 = r0 & r5
            r11 = 56
            long r0 = r0 << r11
            long r0 = r0 | r3
            return r0
    }

    public short readLittleEndianShort() {
            r4 = this;
            byte[] r0 = r4.data
            int r1 = r4.position
            int r2 = r1 + 1
            r4.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r1 = r1 + 2
            r4.position = r1
            r4 = r0[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            r4 = r4 | r3
            short r4 = (short) r4
            return r4
    }

    public long readLittleEndianUnsignedInt() {
            r10 = this;
            byte[] r0 = r10.data
            int r1 = r10.position
            int r2 = r1 + 1
            r10.position = r2
            r3 = r0[r1]
            long r3 = (long) r3
            r5 = 255(0xff, double:1.26E-321)
            long r3 = r3 & r5
            int r7 = r1 + 2
            r10.position = r7
            r2 = r0[r2]
            long r8 = (long) r2
            long r8 = r8 & r5
            r2 = 8
            long r8 = r8 << r2
            long r2 = r3 | r8
            int r4 = r1 + 3
            r10.position = r4
            r7 = r0[r7]
            long r7 = (long) r7
            long r7 = r7 & r5
            r9 = 16
            long r7 = r7 << r9
            long r2 = r2 | r7
            int r1 = r1 + 4
            r10.position = r1
            r10 = r0[r4]
            long r0 = (long) r10
            long r0 = r0 & r5
            r10 = 24
            long r0 = r0 << r10
            long r0 = r0 | r2
            return r0
    }

    public int readLittleEndianUnsignedInt24() {
            r5 = this;
            byte[] r0 = r5.data
            int r1 = r5.position
            int r2 = r1 + 1
            r5.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r4 = r1 + 2
            r5.position = r4
            r2 = r0[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            int r1 = r1 + 3
            r5.position = r1
            r5 = r0[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 16
            r5 = r5 | r2
            return r5
    }

    public int readLittleEndianUnsignedIntToInt() {
            r2 = this;
            int r2 = r2.readLittleEndianInt()
            if (r2 < 0) goto L7
            return r2
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Top bit not zero: "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
    }

    public int readLittleEndianUnsignedShort() {
            r4 = this;
            byte[] r0 = r4.data
            int r1 = r4.position
            int r2 = r1 + 1
            r4.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r1 = r1 + 2
            r4.position = r1
            r4 = r0[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            r4 = r4 | r3
            return r4
    }

    public long readLong() {
            r10 = this;
            byte[] r0 = r10.data
            int r1 = r10.position
            int r2 = r1 + 1
            r10.position = r2
            r3 = r0[r1]
            long r3 = (long) r3
            r5 = 255(0xff, double:1.26E-321)
            long r3 = r3 & r5
            r7 = 56
            long r3 = r3 << r7
            int r7 = r1 + 2
            r10.position = r7
            r2 = r0[r2]
            long r8 = (long) r2
            long r8 = r8 & r5
            r2 = 48
            long r8 = r8 << r2
            long r2 = r3 | r8
            int r4 = r1 + 3
            r10.position = r4
            r7 = r0[r7]
            long r7 = (long) r7
            long r7 = r7 & r5
            r9 = 40
            long r7 = r7 << r9
            long r2 = r2 | r7
            int r7 = r1 + 4
            r10.position = r7
            r4 = r0[r4]
            long r8 = (long) r4
            long r8 = r8 & r5
            r4 = 32
            long r8 = r8 << r4
            long r2 = r2 | r8
            int r4 = r1 + 5
            r10.position = r4
            r7 = r0[r7]
            long r7 = (long) r7
            long r7 = r7 & r5
            r9 = 24
            long r7 = r7 << r9
            long r2 = r2 | r7
            int r7 = r1 + 6
            r10.position = r7
            r4 = r0[r4]
            long r8 = (long) r4
            long r8 = r8 & r5
            r4 = 16
            long r8 = r8 << r4
            long r2 = r2 | r8
            int r4 = r1 + 7
            r10.position = r4
            r7 = r0[r7]
            long r7 = (long) r7
            long r7 = r7 & r5
            r9 = 8
            long r7 = r7 << r9
            long r2 = r2 | r7
            int r1 = r1 + r9
            r10.position = r1
            r10 = r0[r4]
            long r0 = (long) r10
            long r0 = r0 & r5
            long r0 = r0 | r2
            return r0
    }

    public java.lang.String readNullTerminatedString() {
            r4 = this;
            int r0 = r4.bytesLeft()
            if (r0 != 0) goto L8
            r4 = 0
            return r4
        L8:
            int r0 = r4.position
        La:
            int r1 = r4.limit
            if (r0 >= r1) goto L17
            byte[] r1 = r4.data
            r1 = r1[r0]
            if (r1 == 0) goto L17
            int r0 = r0 + 1
            goto La
        L17:
            byte[] r1 = r4.data
            int r2 = r4.position
            int r3 = r0 - r2
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.fromUtf8Bytes(r1, r2, r3)
            r4.position = r0
            int r2 = r4.limit
            if (r0 >= r2) goto L2b
            int r0 = r0 + 1
            r4.position = r0
        L2b:
            return r1
    }

    public java.lang.String readNullTerminatedString(int r4) {
            r3 = this;
            if (r4 != 0) goto L5
            java.lang.String r3 = ""
            return r3
        L5:
            int r0 = r3.position
            int r1 = r0 + r4
            int r1 = r1 + (-1)
            int r2 = r3.limit
            if (r1 >= r2) goto L18
            byte[] r2 = r3.data
            r1 = r2[r1]
            if (r1 != 0) goto L18
            int r1 = r4 + (-1)
            goto L19
        L18:
            r1 = r4
        L19:
            byte[] r2 = r3.data
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.fromUtf8Bytes(r2, r0, r1)
            int r1 = r3.position
            int r1 = r1 + r4
            r3.position = r1
            return r0
    }

    public short readShort() {
            r4 = this;
            byte[] r0 = r4.data
            int r1 = r4.position
            int r2 = r1 + 1
            r4.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 8
            int r1 = r1 + 2
            r4.position = r1
            r4 = r0[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r4 = r4 | r3
            short r4 = (short) r4
            return r4
    }

    public java.lang.String readString(int r2) {
            r1 = this;
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            java.lang.String r1 = r1.readString(r2, r0)
            return r1
    }

    public java.lang.String readString(int r4, java.nio.charset.Charset r5) {
            r3 = this;
            java.lang.String r0 = new java.lang.String
            byte[] r1 = r3.data
            int r2 = r3.position
            r0.<init>(r1, r2, r4, r5)
            int r5 = r3.position
            int r5 = r5 + r4
            r3.position = r5
            return r0
    }

    public int readSynchSafeInt() {
            r3 = this;
            int r0 = r3.readUnsignedByte()
            int r1 = r3.readUnsignedByte()
            int r2 = r3.readUnsignedByte()
            int r3 = r3.readUnsignedByte()
            int r0 = r0 << 21
            int r1 = r1 << 14
            r0 = r0 | r1
            int r1 = r2 << 7
            r0 = r0 | r1
            r3 = r3 | r0
            return r3
    }

    public int readUnsignedByte() {
            r3 = this;
            byte[] r0 = r3.data
            int r1 = r3.position
            int r2 = r1 + 1
            r3.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            return r3
    }

    public int readUnsignedFixedPoint1616() {
            r5 = this;
            byte[] r0 = r5.data
            int r1 = r5.position
            int r2 = r1 + 1
            r5.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 8
            int r4 = r1 + 2
            r5.position = r4
            r0 = r0[r2]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r0 = r0 | r3
            int r1 = r1 + 4
            r5.position = r1
            return r0
    }

    public long readUnsignedInt() {
            r10 = this;
            byte[] r0 = r10.data
            int r1 = r10.position
            int r2 = r1 + 1
            r10.position = r2
            r3 = r0[r1]
            long r3 = (long) r3
            r5 = 255(0xff, double:1.26E-321)
            long r3 = r3 & r5
            r7 = 24
            long r3 = r3 << r7
            int r7 = r1 + 2
            r10.position = r7
            r2 = r0[r2]
            long r8 = (long) r2
            long r8 = r8 & r5
            r2 = 16
            long r8 = r8 << r2
            long r2 = r3 | r8
            int r4 = r1 + 3
            r10.position = r4
            r7 = r0[r7]
            long r7 = (long) r7
            long r7 = r7 & r5
            r9 = 8
            long r7 = r7 << r9
            long r2 = r2 | r7
            int r1 = r1 + 4
            r10.position = r1
            r10 = r0[r4]
            long r0 = (long) r10
            long r0 = r0 & r5
            long r0 = r0 | r2
            return r0
    }

    public int readUnsignedInt24() {
            r5 = this;
            byte[] r0 = r5.data
            int r1 = r5.position
            int r2 = r1 + 1
            r5.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 16
            int r4 = r1 + 2
            r5.position = r4
            r2 = r0[r2]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 8
            r2 = r2 | r3
            int r1 = r1 + 3
            r5.position = r1
            r5 = r0[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            r5 = r5 | r2
            return r5
    }

    public int readUnsignedIntToInt() {
            r2 = this;
            int r2 = r2.readInt()
            if (r2 < 0) goto L7
            return r2
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Top bit not zero: "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
    }

    public long readUnsignedLongToLong() {
            r4 = this;
            long r0 = r4.readLong()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto Lb
            return r0
        Lb:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r2 = "Top bit not zero: "
            java.lang.String r0 = C3.J.b(r0, r2)
            r4.<init>(r0)
            throw r4
    }

    public int readUnsignedShort() {
            r4 = this;
            byte[] r0 = r4.data
            int r1 = r4.position
            int r2 = r1 + 1
            r4.position = r2
            r3 = r0[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 << 8
            int r1 = r1 + 2
            r4.position = r1
            r4 = r0[r2]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r4 = r4 | r3
            return r4
    }

    public long readUtf8EncodedLong() {
            r11 = this;
            byte[] r0 = r11.data
            int r1 = r11.position
            r0 = r0[r1]
            long r0 = (long) r0
            r2 = 7
            r3 = r2
        L9:
            r4 = 6
            r5 = 1
            if (r3 < 0) goto L25
            int r6 = r5 << r3
            long r7 = (long) r6
            long r7 = r7 & r0
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L22
            if (r3 >= r4) goto L1e
            int r6 = r6 - r5
            long r6 = (long) r6
            long r0 = r0 & r6
            int r2 = r2 - r3
            goto L26
        L1e:
            if (r3 != r2) goto L25
            r2 = r5
            goto L26
        L22:
            int r3 = r3 + (-1)
            goto L9
        L25:
            r2 = 0
        L26:
            if (r2 == 0) goto L51
        L28:
            if (r5 >= r2) goto L4b
            byte[] r3 = r11.data
            int r6 = r11.position
            int r6 = r6 + r5
            r3 = r3[r6]
            r6 = r3 & 192(0xc0, float:2.69E-43)
            r7 = 128(0x80, float:1.8E-43)
            if (r6 != r7) goto L3f
            long r0 = r0 << r4
            r3 = r3 & 63
            long r6 = (long) r3
            long r0 = r0 | r6
            int r5 = r5 + 1
            goto L28
        L3f:
            java.lang.NumberFormatException r11 = new java.lang.NumberFormatException
            java.lang.String r2 = "Invalid UTF-8 sequence continuation byte: "
            java.lang.String r0 = C3.J.b(r0, r2)
            r11.<init>(r0)
            throw r11
        L4b:
            int r3 = r11.position
            int r3 = r3 + r2
            r11.position = r3
            return r0
        L51:
            java.lang.NumberFormatException r11 = new java.lang.NumberFormatException
            java.lang.String r2 = "Invalid UTF-8 sequence first byte: "
            java.lang.String r0 = C3.J.b(r0, r2)
            r11.<init>(r0)
            throw r11
    }

    public void reset() {
            r1 = this;
            r0 = 0
            r1.position = r0
            r1.limit = r0
            return
    }

    public void reset(int r2) {
            r1 = this;
            int r0 = r1.capacity()
            if (r0 >= r2) goto L9
            byte[] r0 = new byte[r2]
            goto Lb
        L9:
            byte[] r0 = r1.data
        Lb:
            r1.reset(r0, r2)
            return
    }

    public void reset(byte[] r2) {
            r1 = this;
            int r0 = r2.length
            r1.reset(r2, r0)
            return
    }

    public void reset(byte[] r1, int r2) {
            r0 = this;
            r0.data = r1
            r0.limit = r2
            r1 = 0
            r0.position = r1
            return
    }

    public void setLimit(int r2) {
            r1 = this;
            if (r2 < 0) goto L9
            byte[] r0 = r1.data
            int r0 = r0.length
            if (r2 > r0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r1.limit = r2
            return
    }

    public void setPosition(int r2) {
            r1 = this;
            if (r2 < 0) goto L8
            int r0 = r1.limit
            if (r2 > r0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r1.position = r2
            return
    }

    public void skipBytes(int r2) {
            r1 = this;
            int r0 = r1.position
            int r0 = r0 + r2
            r1.setPosition(r0)
            return
    }
}
