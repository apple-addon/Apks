package com.google.crypto.tink.shaded.protobuf;

import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17765q0 {

    /* JADX INFO: renamed from: a */
    public static final b f56992a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m22975a(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws C17777z {
            if (!m22978d(b11)) {
                if ((((b11 + 112) + (b10 << 28)) >> 30) == 0 && !m22978d(b12) && !m22978d(b13)) {
                    int i11 = ((b10 & 7) << 18) | ((b11 & 63) << 12) | ((b12 & 63) << 6) | (b13 & 63);
                    cArr[i10] = (char) ((i11 >>> 10) + 55232);
                    cArr[i10 + 1] = (char) ((i11 & 1023) + 56320);
                    return;
                }
            }
            throw C17777z.m23016a();
        }

        /* JADX INFO: renamed from: b */
        public static void m22976b(byte b10, byte b11, char[] cArr, int i10) throws C17777z {
            if (b10 < -62 || m22978d(b11)) {
                throw C17777z.m23016a();
            }
            cArr[i10] = (char) (((b10 & 31) << 6) | (b11 & 63));
        }

        /* JADX INFO: renamed from: c */
        public static void m22977c(byte b10, byte b11, byte b12, char[] cArr, int i10) throws C17777z {
            if (m22978d(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || m22978d(b12)))) {
                throw C17777z.m23016a();
            }
            cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
        }

        /* JADX INFO: renamed from: d */
        public static boolean m22978d(byte b10) {
            return b10 > -65;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract String mo22979a(byte[] bArr, int i10, int i11) throws C17777z;

        /* JADX INFO: renamed from: b */
        public abstract int mo22980b(String str, byte[] bArr, int i10, int i11);

        /* JADX INFO: renamed from: c */
        public final boolean m22981c(byte[] bArr, int i10, int i11) {
            return mo22982d(bArr, i10, i11) == 0;
        }

        /* JADX INFO: renamed from: d */
        public abstract int mo22982d(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends b {
        @Override // com.google.crypto.tink.shaded.protobuf.C17765q0.b
        /* JADX INFO: renamed from: a */
        public final String mo22979a(byte[] bArr, int i10, int i11) throws C17777z {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte b10 = bArr[i10];
                if (b10 < 0) {
                    break;
                }
                i10++;
                cArr[i13] = (char) b10;
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte b11 = bArr[i10];
                if (b11 >= 0) {
                    int i16 = i14 + 1;
                    cArr[i14] = (char) b11;
                    int i17 = i15;
                    while (i17 < i12) {
                        byte b12 = bArr[i17];
                        if (b12 < 0) {
                            break;
                        }
                        i17++;
                        cArr[i16] = (char) b12;
                        i16++;
                    }
                    i14 = i16;
                    i10 = i17;
                } else if (b11 < -32) {
                    if (i15 >= i12) {
                        throw C17777z.m23016a();
                    }
                    i10 += 2;
                    a.m22976b(b11, bArr[i15], cArr, i14);
                    i14++;
                } else if (b11 < -16) {
                    if (i15 >= i12 - 1) {
                        throw C17777z.m23016a();
                    }
                    int i18 = i10 + 2;
                    i10 += 3;
                    a.m22977c(b11, bArr[i15], bArr[i18], cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw C17777z.m23016a();
                    }
                    byte b13 = bArr[i15];
                    int i19 = i10 + 3;
                    byte b14 = bArr[i10 + 2];
                    i10 += 4;
                    a.m22975a(b11, b13, b14, bArr[i19], cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17765q0.b
        /* JADX INFO: renamed from: b */
        public final int mo22980b(String str, byte[] bArr, int i10, int i11) {
            int i12;
            int i13;
            char cCharAt;
            int length = str.length();
            int i14 = i11 + i10;
            int i15 = 0;
            while (i15 < length && (i13 = i15 + i10) < i14 && (cCharAt = str.charAt(i15)) < 128) {
                bArr[i13] = (byte) cCharAt;
                i15++;
            }
            if (i15 == length) {
                return i10 + length;
            }
            int i16 = i10 + i15;
            while (i15 < length) {
                char cCharAt2 = str.charAt(i15);
                if (cCharAt2 < 128 && i16 < i14) {
                    bArr[i16] = (byte) cCharAt2;
                    i16++;
                } else if (cCharAt2 < 2048 && i16 <= i14 - 2) {
                    int i17 = i16 + 1;
                    bArr[i16] = (byte) ((cCharAt2 >>> 6) | 960);
                    i16 += 2;
                    bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i16 > i14 - 3) {
                        if (i16 > i14 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i12 = i15 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i12)))) {
                                throw new d(i15, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i16);
                        }
                        int i18 = i15 + 1;
                        if (i18 != str.length()) {
                            char cCharAt3 = str.charAt(i18);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i16] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i16 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i19 = i16 + 3;
                                bArr[i16 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i16 += 4;
                                bArr[i19] = (byte) ((codePoint & 63) | 128);
                                i15 = i18;
                            } else {
                                i15 = i18;
                            }
                        }
                        throw new d(i15 - 1, length);
                    }
                    bArr[i16] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i20 = i16 + 2;
                    bArr[i16 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i16 += 3;
                    bArr[i20] = (byte) ((cCharAt2 & '?') | 128);
                }
                i15++;
            }
            return i16;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17765q0.b
        /* JADX INFO: renamed from: d */
        public final int mo22982d(byte[] bArr, int i10, int i11) {
            while (i10 < i11 && bArr[i10] >= 0) {
                i10++;
            }
            if (i10 >= i11) {
                return 0;
            }
            while (i10 < i11) {
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    i10 = i12;
                } else if (b10 < -32) {
                    if (i12 >= i11) {
                        return b10;
                    }
                    if (b10 < -62) {
                        return -1;
                    }
                    i10 += 2;
                    if (bArr[i12] > -65) {
                        return -1;
                    }
                } else if (b10 < -16) {
                    if (i12 >= i11 - 1) {
                        return C17765q0.m22971a(bArr, i12, i11);
                    }
                    int i13 = i10 + 2;
                    byte b11 = bArr[i12];
                    if (b11 > -65) {
                        return -1;
                    }
                    if (b10 == -32 && b11 < -96) {
                        return -1;
                    }
                    if (b10 == -19 && b11 >= -96) {
                        return -1;
                    }
                    i10 += 3;
                    if (bArr[i13] > -65) {
                        return -1;
                    }
                } else {
                    if (i12 >= i11 - 2) {
                        return C17765q0.m22971a(bArr, i12, i11);
                    }
                    int i14 = i10 + 2;
                    byte b12 = bArr[i12];
                    if (b12 > -65) {
                        return -1;
                    }
                    if ((((b12 + 112) + (b10 << 28)) >> 30) != 0) {
                        return -1;
                    }
                    int i15 = i10 + 3;
                    if (bArr[i14] > -65) {
                        return -1;
                    }
                    i10 += 4;
                    if (bArr[i15] > -65) {
                        return -1;
                    }
                }
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends IllegalArgumentException {
        public d(int i10, int i11) {
            super(C2521r.m4025d(i10, i11, "Unpaired surrogate at index ", " of "));
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends b {
        /* JADX INFO: renamed from: e */
        public static int m22983e(long j10, byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                b bVar = C17765q0.f56992a;
                if (i10 > -12) {
                    return -1;
                }
                return i10;
            }
            if (i11 == 1) {
                return C17765q0.m22973c(i10, C17763p0.m22943f(bArr, j10));
            }
            if (i11 == 2) {
                return C17765q0.m22974d(i10, C17763p0.m22943f(bArr, j10), C17763p0.m22943f(bArr, j10 + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17765q0.b
        /* JADX INFO: renamed from: a */
        public final String mo22979a(byte[] bArr, int i10, int i11) throws C17777z {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte bM22943f = C17763p0.m22943f(bArr, i10);
                if (bM22943f < 0) {
                    break;
                }
                i10++;
                cArr[i13] = (char) bM22943f;
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte bM22943f2 = C17763p0.m22943f(bArr, i10);
                if (bM22943f2 >= 0) {
                    int i16 = i14 + 1;
                    cArr[i14] = (char) bM22943f2;
                    while (i15 < i12) {
                        byte bM22943f3 = C17763p0.m22943f(bArr, i15);
                        if (bM22943f3 < 0) {
                            break;
                        }
                        i15++;
                        cArr[i16] = (char) bM22943f3;
                        i16++;
                    }
                    i14 = i16;
                    i10 = i15;
                } else if (bM22943f2 < -32) {
                    if (i15 >= i12) {
                        throw C17777z.m23016a();
                    }
                    i10 += 2;
                    a.m22976b(bM22943f2, C17763p0.m22943f(bArr, i15), cArr, i14);
                    i14++;
                } else if (bM22943f2 < -16) {
                    if (i15 >= i12 - 1) {
                        throw C17777z.m23016a();
                    }
                    int i17 = i10 + 2;
                    i10 += 3;
                    a.m22977c(bM22943f2, C17763p0.m22943f(bArr, i15), C17763p0.m22943f(bArr, i17), cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw C17777z.m23016a();
                    }
                    byte bM22943f4 = C17763p0.m22943f(bArr, i15);
                    int i18 = i10 + 3;
                    byte bM22943f5 = C17763p0.m22943f(bArr, i10 + 2);
                    i10 += 4;
                    a.m22975a(bM22943f2, bM22943f4, bM22943f5, C17763p0.m22943f(bArr, i18), cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17765q0.b
        /* JADX INFO: renamed from: b */
        public final int mo22980b(String str, byte[] bArr, int i10, int i11) {
            long j10;
            long j11;
            long j12;
            int i12;
            char cCharAt;
            long j13 = i10;
            long j14 = ((long) i11) + j13;
            int length = str.length();
            if (length > i11 || bArr.length - i11 < i10) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length - 1) + " at index " + (i10 + i11));
            }
            int i13 = 0;
            while (true) {
                j10 = 1;
                if (i13 >= length || (cCharAt = str.charAt(i13)) >= 128) {
                    break;
                }
                C17763p0.m22947j(bArr, j13, (byte) cCharAt);
                i13++;
                j13 = 1 + j13;
            }
            if (i13 == length) {
                return (int) j13;
            }
            while (i13 < length) {
                char cCharAt2 = str.charAt(i13);
                if (cCharAt2 < 128 && j13 < j14) {
                    C17763p0.m22947j(bArr, j13, (byte) cCharAt2);
                    j12 = j14;
                    j11 = j10;
                    j13 += j10;
                } else if (cCharAt2 >= 2048 || j13 > j14 - 2) {
                    j11 = j10;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j13 > j14 - 3) {
                        j12 = j14;
                        if (j13 > j12 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i12 = i13 + 1) == length || !Character.isSurrogatePair(cCharAt2, str.charAt(i12)))) {
                                throw new d(i13, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j13);
                        }
                        int i14 = i13 + 1;
                        if (i14 != length) {
                            char cCharAt3 = str.charAt(i14);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                C17763p0.m22947j(bArr, j13, (byte) ((codePoint >>> 18) | 240));
                                C17763p0.m22947j(bArr, j13 + j11, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j15 = j13 + 3;
                                C17763p0.m22947j(bArr, j13 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j13 += 4;
                                C17763p0.m22947j(bArr, j15, (byte) ((codePoint & 63) | 128));
                                i13 = i14;
                            } else {
                                i13 = i14;
                            }
                        }
                        throw new d(i13 - 1, length);
                    }
                    C17763p0.m22947j(bArr, j13, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j16 = j13 + 2;
                    j12 = j14;
                    C17763p0.m22947j(bArr, j13 + j11, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j13 += 3;
                    C17763p0.m22947j(bArr, j16, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j11 = j10;
                    long j17 = j13 + j11;
                    C17763p0.m22947j(bArr, j13, (byte) ((cCharAt2 >>> 6) | 960));
                    j13 += 2;
                    C17763p0.m22947j(bArr, j17, (byte) ((cCharAt2 & '?') | 128));
                    j12 = j14;
                }
                i13++;
                j10 = j11;
                j14 = j12;
            }
            return (int) j13;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17765q0.b
        /* JADX INFO: renamed from: d */
        public final int mo22982d(byte[] bArr, int i10, int i11) {
            int i12;
            if ((i10 | i11 | (bArr.length - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            long j10 = i10;
            int i13 = (int) (((long) i11) - j10);
            if (i13 >= 16) {
                i12 = 0;
                long j11 = j10;
                while (true) {
                    if (i12 >= i13) {
                        i12 = i13;
                        break;
                    }
                    long j12 = j11 + 1;
                    if (C17763p0.m22943f(bArr, j11) < 0) {
                        break;
                    }
                    i12++;
                    j11 = j12;
                }
            } else {
                i12 = 0;
            }
            int i14 = i13 - i12;
            long j13 = j10 + ((long) i12);
            while (true) {
                byte bM22943f = 0;
                while (i14 > 0) {
                    long j14 = j13 + 1;
                    bM22943f = C17763p0.m22943f(bArr, j13);
                    if (bM22943f < 0) {
                        j13 = j14;
                        break;
                    }
                    i14--;
                    j13 = j14;
                }
                if (i14 == 0) {
                    return 0;
                }
                int i15 = i14 - 1;
                if (bM22943f < -32) {
                    if (i15 == 0) {
                        return bM22943f;
                    }
                    i14 -= 2;
                    if (bM22943f < -62) {
                        return -1;
                    }
                    long j15 = j13 + 1;
                    if (C17763p0.m22943f(bArr, j13) > -65) {
                        return -1;
                    }
                    j13 = j15;
                } else if (bM22943f < -16) {
                    if (i15 < 2) {
                        return m22983e(j13, bArr, bM22943f, i15);
                    }
                    i14 -= 3;
                    long j16 = j13 + 1;
                    byte bM22943f2 = C17763p0.m22943f(bArr, j13);
                    if (bM22943f2 > -65) {
                        return -1;
                    }
                    if (bM22943f == -32 && bM22943f2 < -96) {
                        return -1;
                    }
                    if (bM22943f == -19 && bM22943f2 >= -96) {
                        return -1;
                    }
                    j13 += 2;
                    if (C17763p0.m22943f(bArr, j16) > -65) {
                        return -1;
                    }
                } else {
                    if (i15 < 3) {
                        return m22983e(j13, bArr, bM22943f, i15);
                    }
                    i14 -= 4;
                    long j17 = j13 + 1;
                    byte bM22943f3 = C17763p0.m22943f(bArr, j13);
                    if (bM22943f3 > -65) {
                        return -1;
                    }
                    if ((((bM22943f3 + 112) + (bM22943f << 28)) >> 30) != 0) {
                        return -1;
                    }
                    long j18 = 2 + j13;
                    if (C17763p0.m22943f(bArr, j17) > -65) {
                        return -1;
                    }
                    j13 += 3;
                    if (C17763p0.m22943f(bArr, j18) > -65) {
                        return -1;
                    }
                }
            }
        }
    }

    static {
        f56992a = (C17763p0.f56987f && C17763p0.f56986e && !C17738d.m22692a()) ? new e() : new c();
    }

    /* JADX INFO: renamed from: a */
    public static int m22971a(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            if (b10 > -12) {
                return -1;
            }
            return b10;
        }
        if (i12 == 1) {
            return m22973c(b10, bArr[i10]);
        }
        if (i12 == 2) {
            return m22974d(b10, bArr[i10], bArr[i10 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: b */
    public static int m22972b(String str) {
        int length = str.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length && str.charAt(i11) < 128) {
            i11++;
        }
        int i12 = length;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i11 < length2) {
                    char cCharAt2 = str.charAt(i11);
                    if (cCharAt2 < 2048) {
                        i10 += (127 - cCharAt2) >>> 31;
                    } else {
                        i10 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i11) < 65536) {
                                throw new d(i11, length2);
                            }
                            i11++;
                        }
                    }
                    i11++;
                }
                i12 += i10;
                break;
            }
            i12 += (127 - cCharAt) >>> 31;
            i11++;
        }
        if (i12 >= length) {
            return i12;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i12) + 4294967296L));
    }

    /* JADX INFO: renamed from: c */
    public static int m22973c(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    /* JADX INFO: renamed from: d */
    public static int m22974d(int i10, int i11, int i12) {
        if (i10 > -12 || i11 > -65 || i12 > -65) {
            return -1;
        }
        return (i10 ^ (i11 << 8)) ^ (i12 << 16);
    }
}
