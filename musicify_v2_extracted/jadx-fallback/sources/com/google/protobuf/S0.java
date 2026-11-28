package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.protobuf.S0.b f55818a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(byte r2, byte r3, byte r4, byte r5, char[] r6, int r7) throws com.google.protobuf.L {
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
                com.google.protobuf.L r2 = com.google.protobuf.L.c()
                throw r2
        }

        public static void b(byte r1, byte r2, char[] r3, int r4) throws com.google.protobuf.L {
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
                com.google.protobuf.L r1 = com.google.protobuf.L.c()
                throw r1
        }

        public static void c(byte r2, byte r3, byte r4, char[] r5, int r6) throws com.google.protobuf.L {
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
                com.google.protobuf.L r2 = com.google.protobuf.L.c()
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
        public static java.lang.String b(java.nio.ByteBuffer r7, int r8, int r9) throws com.google.protobuf.L {
                r0 = r8 | r9
                int r1 = r7.limit()
                int r1 = r1 - r8
                int r1 = r1 - r9
                r0 = r0 | r1
                if (r0 < 0) goto La7
                int r0 = r8 + r9
                char[] r5 = new char[r9]
                r9 = 0
                r1 = r9
            L11:
                if (r8 >= r0) goto L22
                byte r2 = r7.get(r8)
                if (r2 < 0) goto L22
                int r8 = r8 + 1
                int r3 = r1 + 1
                char r2 = (char) r2
                r5[r1] = r2
                r1 = r3
                goto L11
            L22:
                r6 = r1
            L23:
                if (r8 >= r0) goto La1
                int r1 = r8 + 1
                r2 = r1
                byte r1 = r7.get(r8)
                if (r1 < 0) goto L48
                int r8 = r6 + 1
                char r1 = (char) r1
                r5[r6] = r1
                r1 = r2
            L34:
                if (r1 >= r0) goto L45
                byte r2 = r7.get(r1)
                if (r2 < 0) goto L45
                int r1 = r1 + 1
                int r3 = r8 + 1
                char r2 = (char) r2
                r5[r8] = r2
                r8 = r3
                goto L34
            L45:
                r6 = r8
                r8 = r1
                goto L23
            L48:
                r3 = -32
                if (r1 >= r3) goto L60
                if (r2 >= r0) goto L5b
                int r8 = r8 + 2
                byte r2 = r7.get(r2)
                int r3 = r6 + 1
                com.google.protobuf.S0.a.b(r1, r2, r5, r6)
                r6 = r3
                goto L23
            L5b:
                com.google.protobuf.L r7 = com.google.protobuf.L.c()
                throw r7
            L60:
                r3 = -16
                if (r1 >= r3) goto L80
                int r3 = r0 + (-1)
                if (r2 >= r3) goto L7b
                int r3 = r8 + 2
                byte r2 = r7.get(r2)
                int r8 = r8 + 3
                byte r3 = r7.get(r3)
                int r4 = r6 + 1
                com.google.protobuf.S0.a.c(r1, r2, r3, r5, r6)
                r6 = r4
                goto L23
            L7b:
                com.google.protobuf.L r7 = com.google.protobuf.L.c()
                throw r7
            L80:
                int r3 = r0 + (-2)
                if (r2 >= r3) goto L9c
                int r3 = r8 + 2
                byte r2 = r7.get(r2)
                int r4 = r8 + 3
                byte r3 = r7.get(r3)
                int r8 = r8 + 4
                byte r4 = r7.get(r4)
                com.google.protobuf.S0.a.a(r1, r2, r3, r4, r5, r6)
                int r6 = r6 + 2
                goto L23
            L9c:
                com.google.protobuf.L r7 = com.google.protobuf.L.c()
                throw r7
            La1:
                java.lang.String r7 = new java.lang.String
                r7.<init>(r5, r9, r6)
                return r7
            La7:
                java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
                int r7 = r7.limit()
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
                java.lang.Object[] r7 = new java.lang.Object[]{r7, r8, r9}
                java.lang.String r8 = "buffer limit=%d, index=%d, limit=%d"
                java.lang.String r7 = java.lang.String.format(r8, r7)
                r0.<init>(r7)
                throw r0
        }

        public abstract java.lang.String a(byte[] r1, int r2, int r3) throws com.google.protobuf.L;

        public abstract java.lang.String c(java.nio.ByteBuffer r1, int r2, int r3) throws com.google.protobuf.L;

        public abstract int d(java.lang.String r1, byte[] r2, int r3, int r4);

        public final boolean e(byte[] r2, int r3, int r4) {
                r1 = this;
                r0 = 0
                int r1 = r1.f(r0, r3, r4, r2)
                if (r1 != 0) goto L9
                r1 = 1
                return r1
            L9:
                return r0
        }

        public abstract int f(int r1, int r2, int r3, byte[] r4);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.google.protobuf.S0.b {
        @Override // com.google.protobuf.S0.b
        public final java.lang.String a(byte[] r7, int r8, int r9) throws com.google.protobuf.L {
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
                com.google.protobuf.S0.a.b(r0, r1, r4, r5)
                r5 = r2
                goto L1e
            L50:
                com.google.protobuf.L r6 = com.google.protobuf.L.c()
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
                com.google.protobuf.S0.a.c(r0, r1, r2, r4, r5)
                r5 = r3
                goto L1e
            L6c:
                com.google.protobuf.L r6 = com.google.protobuf.L.c()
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
                com.google.protobuf.S0.a.a(r0, r1, r2, r3, r4, r5)
                int r5 = r5 + 2
                goto L1e
            L87:
                com.google.protobuf.L r6 = com.google.protobuf.L.c()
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

        @Override // com.google.protobuf.S0.b
        public final java.lang.String c(java.nio.ByteBuffer r1, int r2, int r3) throws com.google.protobuf.L {
                r0 = this;
                java.lang.String r0 = com.google.protobuf.S0.b.b(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.S0.b
        public final int d(java.lang.String r7, byte[] r8, int r9, int r10) {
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
                com.google.protobuf.S0$d r7 = new com.google.protobuf.S0$d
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
                com.google.protobuf.S0$d r7 = new com.google.protobuf.S0$d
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

        @Override // com.google.protobuf.S0.b
        public final int f(int r11, int r12, int r13, byte[] r14) {
                r10 = this;
                r10 = 0
                r0 = -19
                r1 = -16
                r2 = -62
                r3 = -96
                r4 = -32
                r5 = -1
                r6 = -65
                if (r11 == 0) goto L85
                if (r12 < r13) goto L13
                return r11
            L13:
                byte r7 = (byte) r11
                if (r7 >= r4) goto L23
                if (r7 < r2) goto L22
                int r11 = r12 + 1
                r12 = r14[r12]
                if (r12 <= r6) goto L1f
                goto L22
            L1f:
                r12 = r11
                goto L85
            L22:
                return r5
            L23:
                if (r7 >= r1) goto L4a
                int r11 = r11 >> 8
                int r11 = ~r11
                byte r11 = (byte) r11
                if (r11 != 0) goto L39
                int r11 = r12 + 1
                r12 = r14[r12]
                if (r11 < r13) goto L36
                int r10 = com.google.protobuf.S0.d(r7, r12)
                return r10
            L36:
                r9 = r12
                r12 = r11
                r11 = r9
            L39:
                if (r11 > r6) goto L49
                if (r7 != r4) goto L3f
                if (r11 < r3) goto L49
            L3f:
                if (r7 != r0) goto L43
                if (r11 >= r3) goto L49
            L43:
                int r11 = r12 + 1
                r12 = r14[r12]
                if (r12 <= r6) goto L1f
            L49:
                return r5
            L4a:
                int r8 = r11 >> 8
                int r8 = ~r8
                byte r8 = (byte) r8
                if (r8 != 0) goto L5e
                int r11 = r12 + 1
                r8 = r14[r12]
                if (r11 < r13) goto L5b
                int r10 = com.google.protobuf.S0.d(r7, r8)
                return r10
            L5b:
                r12 = r11
                r11 = r10
                goto L61
            L5e:
                int r11 = r11 >> 16
                byte r11 = (byte) r11
            L61:
                if (r11 != 0) goto L71
                int r11 = r12 + 1
                r12 = r14[r12]
                if (r11 < r13) goto L6e
                int r10 = com.google.protobuf.S0.e(r7, r8, r12)
                return r10
            L6e:
                r9 = r12
                r12 = r11
                r11 = r9
            L71:
                if (r8 > r6) goto L84
                int r7 = r7 << 28
                int r8 = r8 + 112
                int r8 = r8 + r7
                int r7 = r8 >> 30
                if (r7 != 0) goto L84
                if (r11 > r6) goto L84
                int r11 = r12 + 1
                r12 = r14[r12]
                if (r12 <= r6) goto L1f
            L84:
                return r5
            L85:
                if (r12 >= r13) goto L8e
                r11 = r14[r12]
                if (r11 < 0) goto L8e
                int r12 = r12 + 1
                goto L85
            L8e:
                if (r12 < r13) goto L91
                goto L93
            L91:
                if (r12 < r13) goto L94
            L93:
                return r10
            L94:
                int r11 = r12 + 1
                r7 = r14[r12]
                if (r7 >= 0) goto Led
                if (r7 >= r4) goto La8
                if (r11 < r13) goto L9f
                return r7
            L9f:
                if (r7 < r2) goto Lec
                int r12 = r12 + 2
                r11 = r14[r11]
                if (r11 <= r6) goto L91
                goto Lec
            La8:
                if (r7 >= r1) goto Lc8
                int r8 = r13 + (-1)
                if (r11 < r8) goto Lb3
                int r10 = com.google.protobuf.S0.a(r14, r11, r13)
                return r10
            Lb3:
                int r8 = r12 + 2
                r11 = r14[r11]
                if (r11 > r6) goto Lec
                if (r7 != r4) goto Lbd
                if (r11 < r3) goto Lec
            Lbd:
                if (r7 != r0) goto Lc1
                if (r11 >= r3) goto Lec
            Lc1:
                int r12 = r12 + 3
                r11 = r14[r8]
                if (r11 <= r6) goto L91
                goto Lec
            Lc8:
                int r8 = r13 + (-2)
                if (r11 < r8) goto Ld1
                int r10 = com.google.protobuf.S0.a(r14, r11, r13)
                return r10
            Ld1:
                int r8 = r12 + 2
                r11 = r14[r11]
                if (r11 > r6) goto Lec
                int r7 = r7 << 28
                int r11 = r11 + 112
                int r11 = r11 + r7
                int r11 = r11 >> 30
                if (r11 != 0) goto Lec
                int r11 = r12 + 3
                r7 = r14[r8]
                if (r7 > r6) goto Lec
                int r12 = r12 + 4
                r11 = r14[r11]
                if (r11 <= r6) goto L91
            Lec:
                return r5
            Led:
                r12 = r11
                goto L91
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
    public static final class e extends com.google.protobuf.S0.b {
        public static int g(long r2, byte[] r4, int r5, int r6) {
                if (r6 == 0) goto L27
                r0 = 1
                if (r6 == r0) goto L1e
                r0 = 2
                if (r6 != r0) goto L18
                byte r6 = com.google.protobuf.R0.g(r4, r2)
                r0 = 1
                long r2 = r2 + r0
                byte r2 = com.google.protobuf.R0.g(r4, r2)
                int r2 = com.google.protobuf.S0.e(r5, r6, r2)
                return r2
            L18:
                java.lang.AssertionError r2 = new java.lang.AssertionError
                r2.<init>()
                throw r2
            L1e:
                byte r2 = com.google.protobuf.R0.g(r4, r2)
                int r2 = com.google.protobuf.S0.d(r5, r2)
                return r2
            L27:
                com.google.protobuf.S0$b r2 = com.google.protobuf.S0.f55818a
                r2 = -12
                if (r5 <= r2) goto L2f
                r2 = -1
                return r2
            L2f:
                return r5
        }

        @Override // com.google.protobuf.S0.b
        public final java.lang.String a(byte[] r3, int r4, int r5) throws com.google.protobuf.L {
                r2 = this;
                java.lang.String r2 = new java.lang.String
                java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
                r2.<init>(r3, r4, r5, r0)
                java.lang.String r1 = "�"
                boolean r1 = r2.contains(r1)
                if (r1 != 0) goto L10
                goto L1f
            L10:
                byte[] r0 = r2.getBytes(r0)
                int r5 = r5 + r4
                byte[] r3 = java.util.Arrays.copyOfRange(r3, r4, r5)
                boolean r3 = java.util.Arrays.equals(r0, r3)
                if (r3 == 0) goto L20
            L1f:
                return r2
            L20:
                com.google.protobuf.L r2 = com.google.protobuf.L.c()
                throw r2
        }

        @Override // com.google.protobuf.S0.b
        public final java.lang.String c(java.nio.ByteBuffer r23, int r24, int r25) throws com.google.protobuf.L {
                r22 = this;
                r0 = r24
                r1 = r25
                r2 = r0 | r1
                int r3 = r23.limit()
                int r3 = r3 - r0
                int r3 = r3 - r1
                r2 = r2 | r3
                if (r2 < 0) goto Lde
                com.google.protobuf.R0$e r2 = com.google.protobuf.R0.f55808c
                long r3 = com.google.protobuf.R0.f55812g
                r5 = r23
                long r2 = r2.j(r3, r5)
                long r4 = (long) r0
                long r2 = r2 + r4
                long r4 = (long) r1
                long r4 = r4 + r2
                char[] r10 = new char[r1]
                r0 = 0
                r1 = r0
            L21:
                int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                r12 = 1
                if (r6 >= 0) goto L37
                com.google.protobuf.R0$e r6 = com.google.protobuf.R0.f55808c
                byte r6 = r6.e(r2)
                if (r6 < 0) goto L37
                long r2 = r2 + r12
                int r7 = r1 + 1
                char r6 = (char) r6
                r10[r1] = r6
                r1 = r7
                goto L21
            L37:
                r11 = r1
            L38:
                int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r1 >= 0) goto Ld8
                long r6 = r2 + r12
                com.google.protobuf.R0$e r1 = com.google.protobuf.R0.f55808c
                byte r8 = r1.e(r2)
                if (r8 < 0) goto L63
                int r1 = r11 + 1
                char r2 = (char) r8
                r10[r11] = r2
            L4b:
                int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r2 >= 0) goto L5f
                com.google.protobuf.R0$e r2 = com.google.protobuf.R0.f55808c
                byte r2 = r2.e(r6)
                if (r2 < 0) goto L5f
                long r6 = r6 + r12
                int r3 = r1 + 1
                char r2 = (char) r2
                r10[r1] = r2
                r1 = r3
                goto L4b
            L5f:
                r11 = r1
                r2 = r6
                goto Lcf
            L63:
                r9 = -32
                r14 = 1
                if (r8 >= r9) goto L6a
                r9 = r14
                goto L6b
            L6a:
                r9 = r0
            L6b:
                r15 = 2
                if (r9 == 0) goto L84
                int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r9 >= 0) goto L7f
                long r2 = r2 + r15
                byte r1 = r1.e(r6)
                int r6 = r11 + 1
                com.google.protobuf.S0.a.b(r8, r1, r10, r11)
                r11 = r6
                goto Lcf
            L7f:
                com.google.protobuf.L r0 = com.google.protobuf.L.c()
                throw r0
            L84:
                r9 = -16
                if (r8 >= r9) goto L89
                goto L8a
            L89:
                r14 = r0
            L8a:
                r17 = 3
                if (r14 == 0) goto Lac
                long r19 = r4 - r12
                int r9 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
                if (r9 >= 0) goto La7
                long r14 = r2 + r15
                byte r6 = r1.e(r6)
                long r2 = r2 + r17
                byte r1 = r1.e(r14)
                int r7 = r11 + 1
                com.google.protobuf.S0.a.c(r8, r6, r1, r10, r11)
                r11 = r7
                goto Lcf
            La7:
                com.google.protobuf.L r0 = com.google.protobuf.L.c()
                throw r0
            Lac:
                long r19 = r4 - r15
                int r9 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
                if (r9 >= 0) goto Ld3
                long r14 = r2 + r15
                byte r7 = r1.e(r6)
                long r12 = r2 + r17
                byte r6 = r1.e(r14)
                r14 = 4
                long r2 = r2 + r14
                byte r9 = r1.e(r12)
                r21 = r8
                r8 = r6
                r6 = r21
                com.google.protobuf.S0.a.a(r6, r7, r8, r9, r10, r11)
                int r11 = r11 + 2
            Lcf:
                r12 = 1
                goto L38
            Ld3:
                com.google.protobuf.L r0 = com.google.protobuf.L.c()
                throw r0
            Ld8:
                java.lang.String r1 = new java.lang.String
                r1.<init>(r10, r0, r11)
                return r1
            Lde:
                r5 = r23
                java.lang.ArrayIndexOutOfBoundsException r2 = new java.lang.ArrayIndexOutOfBoundsException
                int r3 = r5.limit()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object[] r0 = new java.lang.Object[]{r3, r0, r1}
                java.lang.String r1 = "buffer limit=%d, index=%d, limit=%d"
                java.lang.String r0 = java.lang.String.format(r1, r0)
                r2.<init>(r0)
                throw r2
        }

        @Override // com.google.protobuf.S0.b
        public final int d(java.lang.String r24, byte[] r25, int r26, int r27) {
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
                com.google.protobuf.R0.k(r1, r4, r3)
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
                com.google.protobuf.R0.k(r1, r4, r13)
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
                com.google.protobuf.R0.k(r1, r4, r14)
                long r4 = r4 + r15
                r13 = r13 & 63
                r13 = r13 | r3
                byte r13 = (byte) r13
                com.google.protobuf.R0.k(r1, r11, r13)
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
                com.google.protobuf.R0.k(r1, r4, r14)
                long r14 = r4 + r15
                int r16 = r13 >>> 6
                r19 = r6
                r6 = r16 & 63
                r6 = r6 | r3
                byte r6 = (byte) r6
                com.google.protobuf.R0.k(r1, r11, r6)
                long r4 = r4 + r17
                r6 = r13 & 63
                r6 = r6 | r3
                byte r6 = (byte) r6
                com.google.protobuf.R0.k(r1, r14, r6)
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
                com.google.protobuf.R0.k(r1, r4, r14)
                long r14 = r4 + r15
                int r16 = r2 >>> 12
                r21 = r6
                r6 = r16 & 63
                r6 = r6 | r3
                byte r6 = (byte) r6
                com.google.protobuf.R0.k(r1, r12, r6)
                long r6 = r4 + r17
                int r12 = r2 >>> 6
                r12 = r12 & 63
                r12 = r12 | r3
                byte r12 = (byte) r12
                com.google.protobuf.R0.k(r1, r14, r12)
                long r4 = r4 + r21
                r2 = r2 & 63
                r2 = r2 | r3
                byte r2 = (byte) r2
                com.google.protobuf.R0.k(r1, r6, r2)
                r2 = r11
            Lef:
                int r2 = r2 + 1
                r11 = r26
                r6 = r19
                goto L33
            Lf7:
                r2 = r11
            Lf8:
                com.google.protobuf.S0$d r0 = new com.google.protobuf.S0$d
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
                com.google.protobuf.S0$d r0 = new com.google.protobuf.S0$d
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

        @Override // com.google.protobuf.S0.b
        public final int f(int r22, int r23, int r24, byte[] r25) {
                r21 = this;
                r0 = r22
                r1 = r23
                r2 = r24
                r3 = r25
                r4 = r1 | r2
                int r5 = r3.length
                int r5 = r5 - r2
                r4 = r4 | r5
                if (r4 < 0) goto L1a0
                long r4 = (long) r1
                long r1 = (long) r2
                r6 = 16
                r8 = -19
                r9 = -16
                r10 = -62
                r11 = -96
                r12 = -32
                r13 = -1
                r14 = -65
                r15 = 1
                if (r0 == 0) goto Lb3
                int r17 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r17 < 0) goto L29
                return r0
            L29:
                r21 = 0
                byte r7 = (byte) r0
                if (r7 >= r12) goto L40
                if (r7 < r10) goto L3f
                long r17 = r4 + r15
                byte r0 = com.google.protobuf.R0.g(r3, r4)
                if (r0 <= r14) goto L39
                goto L3f
            L39:
                r23 = r13
            L3b:
                r4 = r17
                goto Lb7
            L3f:
                return r13
            L40:
                if (r7 >= r9) goto L6c
                int r0 = r0 >> 8
                int r0 = ~r0
                byte r0 = (byte) r0
                if (r0 != 0) goto L59
                long r17 = r4 + r15
                byte r0 = com.google.protobuf.R0.g(r3, r4)
                int r4 = (r17 > r1 ? 1 : (r17 == r1 ? 0 : -1))
                if (r4 < 0) goto L57
                int r0 = com.google.protobuf.S0.d(r7, r0)
                return r0
            L57:
                r4 = r17
            L59:
                if (r0 > r14) goto L6b
                if (r7 != r12) goto L5f
                if (r0 < r11) goto L6b
            L5f:
                if (r7 != r8) goto L63
                if (r0 >= r11) goto L6b
            L63:
                long r17 = r4 + r15
                byte r0 = com.google.protobuf.R0.g(r3, r4)
                if (r0 <= r14) goto L39
            L6b:
                return r13
            L6c:
                r23 = r13
                int r13 = r0 >> 8
                int r13 = ~r13
                byte r13 = (byte) r13
                if (r13 != 0) goto L88
                long r17 = r4 + r15
                byte r13 = com.google.protobuf.R0.g(r3, r4)
                int r0 = (r17 > r1 ? 1 : (r17 == r1 ? 0 : -1))
                if (r0 < 0) goto L83
                int r0 = com.google.protobuf.S0.d(r7, r13)
                return r0
            L83:
                r0 = r21
                r4 = r17
                goto L8a
            L88:
                int r0 = r0 >> r6
                byte r0 = (byte) r0
            L8a:
                if (r0 != 0) goto L9d
                long r17 = r4 + r15
                byte r0 = com.google.protobuf.R0.g(r3, r4)
                int r4 = (r17 > r1 ? 1 : (r17 == r1 ? 0 : -1))
                if (r4 < 0) goto L9b
                int r0 = com.google.protobuf.S0.e(r7, r13, r0)
                return r0
            L9b:
                r4 = r17
            L9d:
                if (r13 > r14) goto Lb2
                int r7 = r7 << 28
                int r13 = r13 + 112
                int r13 = r13 + r7
                int r7 = r13 >> 30
                if (r7 != 0) goto Lb2
                if (r0 > r14) goto Lb2
                long r17 = r4 + r15
                byte r0 = com.google.protobuf.R0.g(r3, r4)
                if (r0 <= r14) goto L3b
            Lb2:
                return r23
            Lb3:
                r23 = r13
                r21 = 0
            Lb7:
                long r1 = r1 - r4
                int r0 = (int) r1
                if (r0 >= r6) goto Lbe
                r2 = r21
                goto L10b
            Lbe:
                int r1 = (int) r4
                r1 = r1 & 7
                int r1 = 8 - r1
                r2 = r21
                r6 = r4
            Lc6:
                if (r2 >= r1) goto Ld6
                long r17 = r6 + r15
                byte r6 = com.google.protobuf.R0.g(r3, r6)
                if (r6 >= 0) goto Ld1
                goto L10b
            Ld1:
                int r2 = r2 + 1
                r6 = r17
                goto Lc6
            Ld6:
                int r1 = r2 + 8
                if (r1 > r0) goto Lfb
                long r17 = com.google.protobuf.R0.f55811f
                long r8 = r17 + r6
                com.google.protobuf.R0$e r13 = com.google.protobuf.R0.f55808c
                long r8 = r13.j(r8, r3)
                r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r8 = r8 & r17
                r17 = 0
                int r8 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
                if (r8 == 0) goto Lf2
                goto Lfb
            Lf2:
                r8 = 8
                long r6 = r6 + r8
                r2 = r1
                r8 = -19
                r9 = -16
                goto Ld6
            Lfb:
                if (r2 >= r0) goto L10a
                long r8 = r6 + r15
                byte r1 = com.google.protobuf.R0.g(r3, r6)
                if (r1 >= 0) goto L106
                goto L10b
            L106:
                int r2 = r2 + 1
                r6 = r8
                goto Lfb
            L10a:
                r2 = r0
            L10b:
                int r0 = r0 - r2
                long r1 = (long) r2
                long r4 = r4 + r1
            L10e:
                r1 = r21
            L110:
                if (r0 <= 0) goto L127
                long r1 = r4 + r15
                byte r4 = com.google.protobuf.R0.g(r3, r4)
                if (r4 < 0) goto L122
                int r0 = r0 + (-1)
                r19 = r1
                r1 = r4
                r4 = r19
                goto L110
            L122:
                r19 = r1
                r1 = r4
                r4 = r19
            L127:
                if (r0 != 0) goto L12a
                return r21
            L12a:
                int r2 = r0 + (-1)
                if (r1 >= r12) goto L144
                if (r2 != 0) goto L131
                return r1
            L131:
                int r0 = r0 + (-2)
                if (r1 < r10) goto L19f
                long r1 = r4 + r15
                byte r4 = com.google.protobuf.R0.g(r3, r4)
                if (r4 <= r14) goto L13e
                goto L19f
            L13e:
                r4 = r1
                r6 = -19
                r13 = -16
                goto L10e
            L144:
                r13 = -16
                if (r1 >= r13) goto L16f
                r8 = 2
                if (r2 >= r8) goto L150
                int r0 = g(r4, r3, r1, r2)
                return r0
            L150:
                int r0 = r0 + (-3)
                long r8 = r4 + r15
                byte r2 = com.google.protobuf.R0.g(r3, r4)
                if (r2 > r14) goto L19f
                if (r1 != r12) goto L15e
                if (r2 < r11) goto L19f
            L15e:
                r6 = -19
                r17 = 2
                if (r1 != r6) goto L166
                if (r2 >= r11) goto L19f
            L166:
                long r4 = r4 + r17
                byte r1 = com.google.protobuf.R0.g(r3, r8)
                if (r1 <= r14) goto L10e
                goto L19f
            L16f:
                r6 = -19
                r17 = 2
                r7 = 3
                if (r2 >= r7) goto L17b
                int r0 = g(r4, r3, r1, r2)
                return r0
            L17b:
                int r0 = r0 + (-4)
                long r7 = r4 + r15
                byte r2 = com.google.protobuf.R0.g(r3, r4)
                if (r2 > r14) goto L19f
                int r1 = r1 << 28
                int r2 = r2 + 112
                int r2 = r2 + r1
                int r1 = r2 >> 30
                if (r1 != 0) goto L19f
                long r1 = r4 + r17
                byte r7 = com.google.protobuf.R0.g(r3, r7)
                if (r7 > r14) goto L19f
                r7 = 3
                long r4 = r4 + r7
                byte r1 = com.google.protobuf.R0.g(r3, r1)
                if (r1 <= r14) goto L10e
            L19f:
                return r23
            L1a0:
                java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
                int r3 = r3.length
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object[] r1 = new java.lang.Object[]{r3, r1, r2}
                java.lang.String r2 = "Array length=%d, index=%d, limit=%d"
                java.lang.String r1 = java.lang.String.format(r2, r1)
                r0.<init>(r1)
                throw r0
        }
    }

    static {
            boolean r0 = com.google.protobuf.R0.f55810e
            if (r0 == 0) goto L14
            boolean r0 = com.google.protobuf.R0.f55809d
            if (r0 == 0) goto L14
            boolean r0 = com.google.protobuf.C4884e.a()
            if (r0 != 0) goto L14
            com.google.protobuf.S0$e r0 = new com.google.protobuf.S0$e
            r0.<init>()
            goto L19
        L14:
            com.google.protobuf.S0$c r0 = new com.google.protobuf.S0$c
            r0.<init>()
        L19:
            com.google.protobuf.S0.f55818a = r0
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
            int r3 = e(r0, r5, r3)
            return r3
        L17:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            r3.<init>()
            throw r3
        L1d:
            r3 = r3[r4]
            int r3 = d(r0, r3)
            return r3
        L24:
            r3 = -12
            if (r0 <= r3) goto L2a
            r3 = -1
            return r3
        L2a:
            return r0
    }

    public static java.lang.String b(java.nio.ByteBuffer r2, int r3, int r4) throws com.google.protobuf.L {
            com.google.protobuf.S0$b r0 = com.google.protobuf.S0.f55818a
            r0.getClass()
            boolean r1 = r2.hasArray()
            if (r1 == 0) goto L19
            int r1 = r2.arrayOffset()
            byte[] r2 = r2.array()
            int r1 = r1 + r3
            java.lang.String r2 = r0.a(r2, r1, r4)
            return r2
        L19:
            boolean r1 = r2.isDirect()
            if (r1 == 0) goto L24
            java.lang.String r2 = r0.c(r2, r3, r4)
            return r2
        L24:
            java.lang.String r2 = com.google.protobuf.S0.b.b(r2, r3, r4)
            return r2
    }

    public static int c(java.lang.String r8) {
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
            com.google.protobuf.S0$d r8 = new com.google.protobuf.S0$d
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

    public static int d(int r1, int r2) {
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

    public static int e(int r1, int r2, int r3) {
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
