package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.q0.b f55518a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(byte r2, byte r3, byte r4, byte r5, char[] r6, int r7) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                boolean r0 = d(r3)
                if (r0 != 0) goto L41
                int r0 = r2 << 28
                int r1 = r3 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L41
                boolean r0 = d(r4)
                if (r0 != 0) goto L41
                boolean r0 = d(r5)
                if (r0 != 0) goto L41
                r2 = r2 & 7
                int r2 = r2 << 18
                r3 = r3 & 63
                int r3 = r3 << 12
                r2 = r2 | r3
                r3 = r4 & 63
                int r3 = r3 << 6
                r2 = r2 | r3
                r3 = r5 & 63
                r2 = r2 | r3
                int r3 = r2 >>> 10
                r4 = 55232(0xd7c0, float:7.7397E-41)
                int r3 = r3 + r4
                char r3 = (char) r3
                r6[r7] = r3
                int r7 = r7 + 1
                r2 = r2 & 1023(0x3ff, float:1.434E-42)
                r3 = 56320(0xdc00, float:7.8921E-41)
                int r2 = r2 + r3
                char r2 = (char) r2
                r6[r7] = r2
                return
            L41:
                com.google.crypto.tink.shaded.protobuf.z r2 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
                throw r2
        }

        public static void b(byte r1, byte r2, char[] r3, int r4) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r0 = -62
                if (r1 < r0) goto L15
                boolean r0 = d(r2)
                if (r0 != 0) goto L15
                r1 = r1 & 31
                int r1 = r1 << 6
                r2 = r2 & 63
                r1 = r1 | r2
                char r1 = (char) r1
                r3[r4] = r1
                return
            L15:
                com.google.crypto.tink.shaded.protobuf.z r1 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
                throw r1
        }

        public static void c(byte r2, byte r3, byte r4, char[] r5, int r6) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                boolean r0 = d(r3)
                if (r0 != 0) goto L2a
                r0 = -32
                r1 = -96
                if (r2 != r0) goto Le
                if (r3 < r1) goto L2a
            Le:
                r0 = -19
                if (r2 != r0) goto L14
                if (r3 >= r1) goto L2a
            L14:
                boolean r0 = d(r4)
                if (r0 != 0) goto L2a
                r2 = r2 & 15
                int r2 = r2 << 12
                r3 = r3 & 63
                int r3 = r3 << 6
                r2 = r2 | r3
                r3 = r4 & 63
                r2 = r2 | r3
                char r2 = (char) r2
                r5[r6] = r2
                return
            L2a:
                com.google.crypto.tink.shaded.protobuf.z r2 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
                throw r2
        }

        public static boolean d(byte r1) {
                r0 = -65
                if (r1 <= r0) goto L6
                r1 = 1
                return r1
            L6:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        public abstract java.lang.String a(byte[] r1, int r2, int r3) throws com.google.crypto.tink.shaded.protobuf.C4874z;

        public abstract int b(java.lang.String r1, byte[] r2, int r3, int r4);

        public final boolean c(byte[] r1, int r2, int r3) {
                r0 = this;
                int r0 = r0.d(r1, r2, r3)
                if (r0 != 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        public abstract int d(byte[] r1, int r2, int r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.google.crypto.tink.shaded.protobuf.q0.b {
        @Override // com.google.crypto.tink.shaded.protobuf.q0.b
        public final java.lang.String a(byte[] r7, int r8, int r9) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r6 = this;
                r6 = r8 | r9
                int r0 = r7.length
                int r0 = r0 - r8
                int r0 = r0 - r9
                r6 = r6 | r0
                if (r6 < 0) goto L92
                int r6 = r8 + r9
                char[] r4 = new char[r9]
                r9 = 0
                r0 = r9
            Le:
                if (r8 >= r6) goto L1d
                r1 = r7[r8]
                if (r1 < 0) goto L1d
                int r8 = r8 + 1
                int r2 = r0 + 1
                char r1 = (char) r1
                r4[r0] = r1
                r0 = r2
                goto Le
            L1d:
                r5 = r0
            L1e:
                if (r8 >= r6) goto L8c
                int r0 = r8 + 1
                r1 = r0
                r0 = r7[r8]
                if (r0 < 0) goto L3f
                int r8 = r5 + 1
                char r0 = (char) r0
                r4[r5] = r0
                r0 = r1
            L2d:
                if (r0 >= r6) goto L3c
                r1 = r7[r0]
                if (r1 < 0) goto L3c
                int r0 = r0 + 1
                int r2 = r8 + 1
                char r1 = (char) r1
                r4[r8] = r1
                r8 = r2
                goto L2d
            L3c:
                r5 = r8
                r8 = r0
                goto L1e
            L3f:
                r2 = -32
                if (r0 >= r2) goto L55
                if (r1 >= r6) goto L50
                int r8 = r8 + 2
                r1 = r7[r1]
                int r2 = r5 + 1
                com.google.crypto.tink.shaded.protobuf.q0.a.b(r0, r1, r4, r5)
                r5 = r2
                goto L1e
            L50:
                com.google.crypto.tink.shaded.protobuf.z r6 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
                throw r6
            L55:
                r2 = -16
                if (r0 >= r2) goto L71
                int r2 = r6 + (-1)
                if (r1 >= r2) goto L6c
                int r2 = r8 + 2
                r1 = r7[r1]
                int r8 = r8 + 3
                r2 = r7[r2]
                int r3 = r5 + 1
                com.google.crypto.tink.shaded.protobuf.q0.a.c(r0, r1, r2, r4, r5)
                r5 = r3
                goto L1e
            L6c:
                com.google.crypto.tink.shaded.protobuf.z r6 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
                throw r6
            L71:
                int r2 = r6 + (-2)
                if (r1 >= r2) goto L87
                int r2 = r8 + 2
                r1 = r7[r1]
                int r3 = r8 + 3
                r2 = r7[r2]
                int r8 = r8 + 4
                r3 = r7[r3]
                com.google.crypto.tink.shaded.protobuf.q0.a.a(r0, r1, r2, r3, r4, r5)
                int r5 = r5 + 2
                goto L1e
            L87:
                com.google.crypto.tink.shaded.protobuf.z r6 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
                throw r6
            L8c:
                java.lang.String r6 = new java.lang.String
                r6.<init>(r4, r9, r5)
                return r6
            L92:
                java.lang.ArrayIndexOutOfBoundsException r6 = new java.lang.ArrayIndexOutOfBoundsException
                int r7 = r7.length
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
                java.lang.Object[] r7 = new java.lang.Object[]{r7, r8, r9}
                java.lang.String r8 = "buffer length=%d, index=%d, size=%d"
                java.lang.String r7 = java.lang.String.format(r8, r7)
                r6.<init>(r7)
                throw r6
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0.b
        public final int b(java.lang.String r7, byte[] r8, int r9, int r10) {
                r6 = this;
                int r6 = r7.length()
                int r10 = r10 + r9
                r0 = 0
            L6:
                r1 = 128(0x80, float:1.8E-43)
                if (r0 >= r6) goto L1a
                int r2 = r0 + r9
                if (r2 >= r10) goto L1a
                char r3 = r7.charAt(r0)
                if (r3 >= r1) goto L1a
                byte r1 = (byte) r3
                r8[r2] = r1
                int r0 = r0 + 1
                goto L6
            L1a:
                if (r0 != r6) goto L1e
                int r9 = r9 + r6
                return r9
            L1e:
                int r9 = r9 + r0
            L1f:
                if (r0 >= r6) goto Lfa
                char r2 = r7.charAt(r0)
                if (r2 >= r1) goto L31
                if (r9 >= r10) goto L31
                int r3 = r9 + 1
                byte r2 = (byte) r2
                r8[r9] = r2
                r9 = r3
                goto Lb5
            L31:
                r3 = 2048(0x800, float:2.87E-42)
                if (r2 >= r3) goto L4b
                int r3 = r10 + (-2)
                if (r9 > r3) goto L4b
                int r3 = r9 + 1
                int r4 = r2 >>> 6
                r4 = r4 | 960(0x3c0, float:1.345E-42)
                byte r4 = (byte) r4
                r8[r9] = r4
                int r9 = r9 + 2
                r2 = r2 & 63
                r2 = r2 | r1
                byte r2 = (byte) r2
                r8[r3] = r2
                goto Lb5
            L4b:
                r3 = 57343(0xdfff, float:8.0355E-41)
                r4 = 55296(0xd800, float:7.7486E-41)
                if (r2 < r4) goto L55
                if (r3 >= r2) goto L75
            L55:
                int r5 = r10 + (-3)
                if (r9 > r5) goto L75
                int r3 = r9 + 1
                int r4 = r2 >>> 12
                r4 = r4 | 480(0x1e0, float:6.73E-43)
                byte r4 = (byte) r4
                r8[r9] = r4
                int r4 = r9 + 2
                int r5 = r2 >>> 6
                r5 = r5 & 63
                r5 = r5 | r1
                byte r5 = (byte) r5
                r8[r3] = r5
                int r9 = r9 + 3
                r2 = r2 & 63
                r2 = r2 | r1
                byte r2 = (byte) r2
                r8[r4] = r2
                goto Lb5
            L75:
                int r5 = r10 + (-4)
                if (r9 > r5) goto Lc2
                int r3 = r0 + 1
                int r4 = r7.length()
                if (r3 == r4) goto Lba
                char r0 = r7.charAt(r3)
                boolean r4 = java.lang.Character.isSurrogatePair(r2, r0)
                if (r4 == 0) goto Lb9
                int r0 = java.lang.Character.toCodePoint(r2, r0)
                int r2 = r9 + 1
                int r4 = r0 >>> 18
                r4 = r4 | 240(0xf0, float:3.36E-43)
                byte r4 = (byte) r4
                r8[r9] = r4
                int r4 = r9 + 2
                int r5 = r0 >>> 12
                r5 = r5 & 63
                r5 = r5 | r1
                byte r5 = (byte) r5
                r8[r2] = r5
                int r2 = r9 + 3
                int r5 = r0 >>> 6
                r5 = r5 & 63
                r5 = r5 | r1
                byte r5 = (byte) r5
                r8[r4] = r5
                int r9 = r9 + 4
                r0 = r0 & 63
                r0 = r0 | r1
                byte r0 = (byte) r0
                r8[r2] = r0
                r0 = r3
            Lb5:
                int r0 = r0 + 1
                goto L1f
            Lb9:
                r0 = r3
            Lba:
                com.google.crypto.tink.shaded.protobuf.q0$d r7 = new com.google.crypto.tink.shaded.protobuf.q0$d
                int r0 = r0 + (-1)
                r7.<init>(r0, r6)
                throw r7
            Lc2:
                if (r4 > r2) goto Lde
                if (r2 > r3) goto Lde
                int r8 = r0 + 1
                int r10 = r7.length()
                if (r8 == r10) goto Ld8
                char r7 = r7.charAt(r8)
                boolean r7 = java.lang.Character.isSurrogatePair(r2, r7)
                if (r7 != 0) goto Lde
            Ld8:
                com.google.crypto.tink.shaded.protobuf.q0$d r7 = new com.google.crypto.tink.shaded.protobuf.q0$d
                r7.<init>(r0, r6)
                throw r7
            Lde:
                java.lang.ArrayIndexOutOfBoundsException r6 = new java.lang.ArrayIndexOutOfBoundsException
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r8 = "Failed writing "
                r7.<init>(r8)
                r7.append(r2)
                java.lang.String r8 = " at index "
                r7.append(r8)
                r7.append(r9)
                java.lang.String r7 = r7.toString()
                r6.<init>(r7)
                throw r6
            Lfa:
                return r9
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0.b
        public final int d(byte[] r6, int r7, int r8) {
                r5 = this;
            L0:
                if (r7 >= r8) goto L9
                r5 = r6[r7]
                if (r5 < 0) goto L9
                int r7 = r7 + 1
                goto L0
            L9:
                if (r7 < r8) goto Lc
                goto Le
            Lc:
                if (r7 < r8) goto L10
            Le:
                r5 = 0
                return r5
            L10:
                int r5 = r7 + 1
                r0 = r6[r7]
                if (r0 >= 0) goto L76
                r1 = -32
                r2 = -65
                if (r0 >= r1) goto L2a
                if (r5 < r8) goto L1f
                return r0
            L1f:
                r1 = -62
                if (r0 < r1) goto L74
                int r7 = r7 + 2
                r5 = r6[r5]
                if (r5 <= r2) goto Lc
                goto L74
            L2a:
                r3 = -16
                if (r0 >= r3) goto L50
                int r3 = r8 + (-1)
                if (r5 < r3) goto L37
                int r5 = com.google.crypto.tink.shaded.protobuf.q0.a(r6, r5, r8)
                return r5
            L37:
                int r3 = r7 + 2
                r5 = r6[r5]
                if (r5 > r2) goto L74
                r4 = -96
                if (r0 != r1) goto L43
                if (r5 < r4) goto L74
            L43:
                r1 = -19
                if (r0 != r1) goto L49
                if (r5 >= r4) goto L74
            L49:
                int r7 = r7 + 3
                r5 = r6[r3]
                if (r5 <= r2) goto Lc
                goto L74
            L50:
                int r1 = r8 + (-2)
                if (r5 < r1) goto L59
                int r5 = com.google.crypto.tink.shaded.protobuf.q0.a(r6, r5, r8)
                return r5
            L59:
                int r1 = r7 + 2
                r5 = r6[r5]
                if (r5 > r2) goto L74
                int r0 = r0 << 28
                int r5 = r5 + 112
                int r5 = r5 + r0
                int r5 = r5 >> 30
                if (r5 != 0) goto L74
                int r5 = r7 + 3
                r0 = r6[r1]
                if (r0 > r2) goto L74
                int r7 = r7 + 4
                r5 = r6[r5]
                if (r5 <= r2) goto Lc
            L74:
                r5 = -1
                return r5
            L76:
                r7 = r5
                goto Lc
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends java.lang.IllegalArgumentException {
        public d(int r3, int r4) {
                r2 = this;
                java.lang.String r0 = "Unpaired surrogate at index "
                java.lang.String r1 = " of "
                java.lang.String r3 = J3.r.d(r3, r4, r0, r1)
                r2.<init>(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends com.google.crypto.tink.shaded.protobuf.q0.b {
        public static int e(long r2, byte[] r4, int r5, int r6) {
                if (r6 == 0) goto L27
                r0 = 1
                if (r6 == r0) goto L1e
                r0 = 2
                if (r6 != r0) goto L18
                byte r6 = com.google.crypto.tink.shaded.protobuf.p0.f(r4, r2)
                r0 = 1
                long r2 = r2 + r0
                byte r2 = com.google.crypto.tink.shaded.protobuf.p0.f(r4, r2)
                int r2 = com.google.crypto.tink.shaded.protobuf.q0.d(r5, r6, r2)
                return r2
            L18:
                java.lang.AssertionError r2 = new java.lang.AssertionError
                r2.<init>()
                throw r2
            L1e:
                byte r2 = com.google.crypto.tink.shaded.protobuf.p0.f(r4, r2)
                int r2 = com.google.crypto.tink.shaded.protobuf.q0.c(r5, r2)
                return r2
            L27:
                com.google.crypto.tink.shaded.protobuf.q0$b r2 = com.google.crypto.tink.shaded.protobuf.q0.f55518a
                r2 = -12
                if (r5 <= r2) goto L2f
                r2 = -1
                return r2
            L2f:
                return r5
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0.b
        public final java.lang.String a(byte[] r10, int r11, int r12) throws com.google.crypto.tink.shaded.protobuf.C4874z {
                r9 = this;
                r9 = r11 | r12
                int r0 = r10.length
                int r0 = r0 - r11
                int r0 = r0 - r12
                r9 = r9 | r0
                if (r9 < 0) goto Laf
                int r9 = r11 + r12
                char[] r4 = new char[r12]
                r12 = 0
                r0 = r12
            Le:
                if (r11 >= r9) goto L20
                long r1 = (long) r11
                byte r1 = com.google.crypto.tink.shaded.protobuf.p0.f(r10, r1)
                if (r1 < 0) goto L20
                int r11 = r11 + 1
                int r2 = r0 + 1
                char r1 = (char) r1
                r4[r0] = r1
                r0 = r2
                goto Le
            L20:
                r5 = r0
            L21:
                if (r11 >= r9) goto La9
                int r0 = r11 + 1
                long r1 = (long) r11
                byte r1 = com.google.crypto.tink.shaded.protobuf.p0.f(r10, r1)
                if (r1 < 0) goto L46
                int r11 = r5 + 1
                char r1 = (char) r1
                r4[r5] = r1
            L31:
                if (r0 >= r9) goto L43
                long r1 = (long) r0
                byte r1 = com.google.crypto.tink.shaded.protobuf.p0.f(r10, r1)
                if (r1 < 0) goto L43
                int r0 = r0 + 1
                int r2 = r11 + 1
                char r1 = (char) r1
                r4[r11] = r1
                r11 = r2
                goto L31
            L43:
                r5 = r11
                r11 = r0
                goto L21
            L46:
                r2 = -32
                if (r1 >= r2) goto L5f
                if (r0 >= r9) goto L5a
                int r11 = r11 + 2
                long r2 = (long) r0
                byte r0 = com.google.crypto.tink.shaded.protobuf.p0.f(r10, r2)
                int r2 = r5 + 1
                com.google.crypto.tink.shaded.protobuf.q0.a.b(r1, r0, r4, r5)
                r5 = r2
                goto L21
            L5a:
                com.google.crypto.tink.shaded.protobuf.z r9 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
                throw r9
            L5f:
                r2 = -16
                if (r1 >= r2) goto L81
                int r2 = r9 + (-1)
                if (r0 >= r2) goto L7c
                int r2 = r11 + 2
                long r6 = (long) r0
                byte r0 = com.google.crypto.tink.shaded.protobuf.p0.f(r10, r6)
                int r11 = r11 + 3
                long r2 = (long) r2
                byte r2 = com.google.crypto.tink.shaded.protobuf.p0.f(r10, r2)
                int r3 = r5 + 1
                com.google.crypto.tink.shaded.protobuf.q0.a.c(r1, r0, r2, r4, r5)
                r5 = r3
                goto L21
            L7c:
                com.google.crypto.tink.shaded.protobuf.z r9 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
                throw r9
            L81:
                int r2 = r9 + (-2)
                if (r0 >= r2) goto La4
                int r2 = r11 + 2
                long r6 = (long) r0
                byte r0 = com.google.crypto.tink.shaded.protobuf.p0.f(r10, r6)
                int r3 = r11 + 3
                long r6 = (long) r2
                byte r2 = com.google.crypto.tink.shaded.protobuf.p0.f(r10, r6)
                int r11 = r11 + 4
                long r6 = (long) r3
                byte r3 = com.google.crypto.tink.shaded.protobuf.p0.f(r10, r6)
                r8 = r1
                r1 = r0
                r0 = r8
                com.google.crypto.tink.shaded.protobuf.q0.a.a(r0, r1, r2, r3, r4, r5)
                int r5 = r5 + 2
                goto L21
            La4:
                com.google.crypto.tink.shaded.protobuf.z r9 = com.google.crypto.tink.shaded.protobuf.C4874z.a()
                throw r9
            La9:
                java.lang.String r9 = new java.lang.String
                r9.<init>(r4, r12, r5)
                return r9
            Laf:
                java.lang.ArrayIndexOutOfBoundsException r9 = new java.lang.ArrayIndexOutOfBoundsException
                int r10 = r10.length
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
                java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
                java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
                java.lang.Object[] r10 = new java.lang.Object[]{r10, r11, r12}
                java.lang.String r11 = "buffer length=%d, index=%d, size=%d"
                java.lang.String r10 = java.lang.String.format(r11, r10)
                r9.<init>(r10)
                throw r9
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0.b
        public final int b(java.lang.String r24, byte[] r25, int r26, int r27) {
                r23 = this;
                r0 = r24
                r1 = r25
                r2 = r26
                r3 = r27
                long r4 = (long) r2
                long r6 = (long) r3
                long r6 = r6 + r4
                int r8 = r0.length()
                java.lang.String r9 = " at index "
                java.lang.String r10 = "Failed writing "
                if (r8 > r3) goto L132
                int r11 = r1.length
                int r11 = r11 - r3
                if (r11 < r2) goto L132
                r2 = 0
            L1a:
                r11 = 1
                r3 = 128(0x80, float:1.8E-43)
                if (r2 >= r8) goto L2f
                char r13 = r0.charAt(r2)
                if (r13 >= r3) goto L2f
                long r11 = r11 + r4
                byte r3 = (byte) r13
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r4, r3)
                int r2 = r2 + 1
                r4 = r11
                goto L1a
            L2f:
                if (r2 != r8) goto L33
                int r0 = (int) r4
                return r0
            L33:
                if (r2 >= r8) goto L130
                char r13 = r0.charAt(r2)
                if (r13 >= r3) goto L4c
                int r14 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r14 >= 0) goto L4c
                long r14 = r4 + r11
                byte r13 = (byte) r13
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r4, r13)
                r19 = r6
                r26 = r11
                r4 = r14
                goto Lef
            L4c:
                r14 = 2048(0x800, float:2.87E-42)
                r15 = 2
                if (r13 >= r14) goto L70
                long r17 = r6 - r15
                int r14 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
                if (r14 > 0) goto L70
                r26 = r11
                long r11 = r4 + r26
                int r14 = r13 >>> 6
                r14 = r14 | 960(0x3c0, float:1.345E-42)
                byte r14 = (byte) r14
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r4, r14)
                long r4 = r4 + r15
                r13 = r13 & 63
                r13 = r13 | r3
                byte r13 = (byte) r13
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r11, r13)
                r19 = r6
                goto Lef
            L70:
                r26 = r11
                r11 = 57343(0xdfff, float:8.0355E-41)
                r12 = 55296(0xd800, float:7.7486E-41)
                r17 = 3
                if (r13 < r12) goto L82
                if (r11 >= r13) goto L7f
                goto L82
            L7f:
                r19 = r6
                goto La9
            L82:
                long r19 = r6 - r17
                int r14 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
                if (r14 > 0) goto L7f
                long r11 = r4 + r26
                int r14 = r13 >>> 12
                r14 = r14 | 480(0x1e0, float:6.73E-43)
                byte r14 = (byte) r14
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r4, r14)
                long r14 = r4 + r15
                int r16 = r13 >>> 6
                r19 = r6
                r6 = r16 & 63
                r6 = r6 | r3
                byte r6 = (byte) r6
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r11, r6)
                long r4 = r4 + r17
                r6 = r13 & 63
                r6 = r6 | r3
                byte r6 = (byte) r6
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r14, r6)
                goto Lef
            La9:
                r6 = 4
                long r21 = r19 - r6
                int r14 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
                if (r14 > 0) goto L100
                int r11 = r2 + 1
                if (r11 == r8) goto Lf8
                char r2 = r0.charAt(r11)
                boolean r12 = java.lang.Character.isSurrogatePair(r13, r2)
                if (r12 == 0) goto Lf7
                int r2 = java.lang.Character.toCodePoint(r13, r2)
                long r12 = r4 + r26
                int r14 = r2 >>> 18
                r14 = r14 | 240(0xf0, float:3.36E-43)
                byte r14 = (byte) r14
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r4, r14)
                long r14 = r4 + r15
                int r16 = r2 >>> 12
                r21 = r6
                r6 = r16 & 63
                r6 = r6 | r3
                byte r6 = (byte) r6
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r12, r6)
                long r6 = r4 + r17
                int r12 = r2 >>> 6
                r12 = r12 & 63
                r12 = r12 | r3
                byte r12 = (byte) r12
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r14, r12)
                long r4 = r4 + r21
                r2 = r2 & 63
                r2 = r2 | r3
                byte r2 = (byte) r2
                com.google.crypto.tink.shaded.protobuf.p0.j(r1, r6, r2)
                r2 = r11
            Lef:
                int r2 = r2 + 1
                r11 = r26
                r6 = r19
                goto L33
            Lf7:
                r2 = r11
            Lf8:
                com.google.crypto.tink.shaded.protobuf.q0$d r0 = new com.google.crypto.tink.shaded.protobuf.q0$d
                int r2 = r2 + (-1)
                r0.<init>(r2, r8)
                throw r0
            L100:
                if (r12 > r13) goto L118
                if (r13 > r11) goto L118
                int r1 = r2 + 1
                if (r1 == r8) goto L112
                char r0 = r0.charAt(r1)
                boolean r0 = java.lang.Character.isSurrogatePair(r13, r0)
                if (r0 != 0) goto L118
            L112:
                com.google.crypto.tink.shaded.protobuf.q0$d r0 = new com.google.crypto.tink.shaded.protobuf.q0$d
                r0.<init>(r2, r8)
                throw r0
            L118:
                java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r10)
                r1.append(r13)
                r1.append(r9)
                r1.append(r4)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L130:
                int r0 = (int) r4
                return r0
            L132:
                java.lang.ArrayIndexOutOfBoundsException r1 = new java.lang.ArrayIndexOutOfBoundsException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>(r10)
                int r8 = r8 + (-1)
                char r0 = r0.charAt(r8)
                r4.append(r0)
                r4.append(r9)
                int r0 = r2 + r3
                r4.append(r0)
                java.lang.String r0 = r4.toString()
                r1.<init>(r0)
                throw r1
        }

        @Override // com.google.crypto.tink.shaded.protobuf.q0.b
        public final int d(byte[] r13, int r14, int r15) {
                r12 = this;
                r12 = r14 | r15
                int r0 = r13.length
                int r0 = r0 - r15
                r12 = r12 | r0
                if (r12 < 0) goto Lb1
                long r0 = (long) r14
                long r14 = (long) r15
                long r14 = r14 - r0
                int r12 = (int) r14
                r14 = 16
                r15 = 0
                r2 = 1
                if (r12 >= r14) goto L14
                r14 = r15
                goto L26
            L14:
                r14 = r15
                r4 = r0
            L16:
                if (r14 >= r12) goto L25
                long r6 = r4 + r2
                byte r4 = com.google.crypto.tink.shaded.protobuf.p0.f(r13, r4)
                if (r4 >= 0) goto L21
                goto L26
            L21:
                int r14 = r14 + 1
                r4 = r6
                goto L16
            L25:
                r14 = r12
            L26:
                int r12 = r12 - r14
                long r4 = (long) r14
                long r0 = r0 + r4
            L29:
                r14 = r15
            L2a:
                if (r12 <= 0) goto L39
                long r4 = r0 + r2
                byte r14 = com.google.crypto.tink.shaded.protobuf.p0.f(r13, r0)
                if (r14 < 0) goto L38
                int r12 = r12 + (-1)
                r0 = r4
                goto L2a
            L38:
                r0 = r4
            L39:
                if (r12 != 0) goto L3c
                return r15
            L3c:
                int r4 = r12 + (-1)
                r5 = -32
                r6 = -65
                if (r14 >= r5) goto L58
                if (r4 != 0) goto L47
                return r14
            L47:
                int r12 = r12 + (-2)
                r4 = -62
                if (r14 < r4) goto Laf
                long r4 = r0 + r2
                byte r14 = com.google.crypto.tink.shaded.protobuf.p0.f(r13, r0)
                if (r14 <= r6) goto L56
                goto Laf
            L56:
                r0 = r4
                goto L29
            L58:
                r7 = -16
                r8 = 2
                if (r14 >= r7) goto L84
                r7 = 2
                if (r4 >= r7) goto L66
                int r12 = e(r0, r13, r14, r4)
                return r12
            L66:
                int r12 = r12 + (-3)
                long r10 = r0 + r2
                byte r4 = com.google.crypto.tink.shaded.protobuf.p0.f(r13, r0)
                if (r4 > r6) goto Laf
                r7 = -96
                if (r14 != r5) goto L76
                if (r4 < r7) goto Laf
            L76:
                r5 = -19
                if (r14 != r5) goto L7c
                if (r4 >= r7) goto Laf
            L7c:
                long r0 = r0 + r8
                byte r14 = com.google.crypto.tink.shaded.protobuf.p0.f(r13, r10)
                if (r14 <= r6) goto L29
                goto Laf
            L84:
                r5 = 3
                if (r4 >= r5) goto L8c
                int r12 = e(r0, r13, r14, r4)
                return r12
            L8c:
                int r12 = r12 + (-4)
                long r4 = r0 + r2
                byte r7 = com.google.crypto.tink.shaded.protobuf.p0.f(r13, r0)
                if (r7 > r6) goto Laf
                int r14 = r14 << 28
                int r7 = r7 + 112
                int r7 = r7 + r14
                int r14 = r7 >> 30
                if (r14 != 0) goto Laf
                long r8 = r8 + r0
                byte r14 = com.google.crypto.tink.shaded.protobuf.p0.f(r13, r4)
                if (r14 > r6) goto Laf
                r4 = 3
                long r0 = r0 + r4
                byte r14 = com.google.crypto.tink.shaded.protobuf.p0.f(r13, r8)
                if (r14 <= r6) goto L29
            Laf:
                r12 = -1
                return r12
            Lb1:
                java.lang.ArrayIndexOutOfBoundsException r12 = new java.lang.ArrayIndexOutOfBoundsException
                int r13 = r13.length
                java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
                java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
                java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
                java.lang.Object[] r13 = new java.lang.Object[]{r13, r14, r15}
                java.lang.String r14 = "Array length=%d, index=%d, limit=%d"
                java.lang.String r13 = java.lang.String.format(r14, r13)
                r12.<init>(r13)
                throw r12
        }
    }

    static {
            boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55513f
            if (r0 == 0) goto L14
            boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55512e
            if (r0 == 0) goto L14
            boolean r0 = com.google.crypto.tink.shaded.protobuf.C4853d.a()
            if (r0 != 0) goto L14
            com.google.crypto.tink.shaded.protobuf.q0$e r0 = new com.google.crypto.tink.shaded.protobuf.q0$e
            r0.<init>()
            goto L19
        L14:
            com.google.crypto.tink.shaded.protobuf.q0$c r0 = new com.google.crypto.tink.shaded.protobuf.q0$c
            r0.<init>()
        L19:
            com.google.crypto.tink.shaded.protobuf.q0.f55518a = r0
            return
    }

    public static int a(byte[] r3, int r4, int r5) {
            int r0 = r4 + (-1)
            r0 = r3[r0]
            int r5 = r5 - r4
            if (r5 == 0) goto L24
            r1 = 1
            if (r5 == r1) goto L1d
            r2 = 2
            if (r5 != r2) goto L17
            r5 = r3[r4]
            int r4 = r4 + r1
            r3 = r3[r4]
            int r3 = d(r0, r5, r3)
            return r3
        L17:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>()
            throw r3
        L1d:
            r3 = r3[r4]
            int r3 = c(r0, r3)
            return r3
        L24:
            r3 = -12
            if (r0 <= r3) goto L2a
            r3 = -1
            return r3
        L2a:
            return r0
    }

    public static int b(java.lang.String r8) {
            int r0 = r8.length()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L13
            char r3 = r8.charAt(r2)
            r4 = 128(0x80, float:1.8E-43)
            if (r3 >= r4) goto L13
            int r2 = r2 + 1
            goto L6
        L13:
            r3 = r0
        L14:
            if (r2 >= r0) goto L59
            char r4 = r8.charAt(r2)
            r5 = 2048(0x800, float:2.87E-42)
            if (r4 >= r5) goto L26
            int r4 = 127 - r4
            int r4 = r4 >>> 31
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L14
        L26:
            int r4 = r8.length()
        L2a:
            if (r2 >= r4) goto L58
            char r6 = r8.charAt(r2)
            if (r6 >= r5) goto L38
            int r6 = 127 - r6
            int r6 = r6 >>> 31
            int r1 = r1 + r6
            goto L55
        L38:
            int r1 = r1 + 2
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r7 > r6) goto L55
            r7 = 57343(0xdfff, float:8.0355E-41)
            if (r6 > r7) goto L55
            int r6 = java.lang.Character.codePointAt(r8, r2)
            r7 = 65536(0x10000, float:9.1835E-41)
            if (r6 < r7) goto L4f
            int r2 = r2 + 1
            goto L55
        L4f:
            com.google.crypto.tink.shaded.protobuf.q0$d r8 = new com.google.crypto.tink.shaded.protobuf.q0$d
            r8.<init>(r2, r4)
            throw r8
        L55:
            int r2 = r2 + 1
            goto L2a
        L58:
            int r3 = r3 + r1
        L59:
            if (r3 < r0) goto L5c
            return r3
        L5c:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UTF-8 length does not fit in int: "
            r0.<init>(r1)
            long r1 = (long) r3
            r3 = 4294967296(0x100000000, double:2.121995791E-314)
            long r1 = r1 + r3
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
    }

    public static int c(int r1, int r2) {
            r0 = -12
            if (r1 > r0) goto Ld
            r0 = -65
            if (r2 <= r0) goto L9
            goto Ld
        L9:
            int r2 = r2 << 8
            r1 = r1 ^ r2
            return r1
        Ld:
            r1 = -1
            return r1
    }

    public static int d(int r1, int r2, int r3) {
            r0 = -12
            if (r1 > r0) goto L12
            r0 = -65
            if (r2 > r0) goto L12
            if (r3 <= r0) goto Lb
            goto L12
        Lb:
            int r2 = r2 << 8
            r1 = r1 ^ r2
            int r2 = r3 << 16
            r1 = r1 ^ r2
            return r1
        L12:
            r1 = -1
            return r1
    }
}
