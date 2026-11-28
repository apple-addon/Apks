package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.protobuf.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17965S0 {

    /* JADX INFO: renamed from: a */
    public static final b f57296a;

    /* JADX INFO: renamed from: com.google.protobuf.S0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m23388a(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws C17951L {
            if (!m23391d(b11)) {
                if ((((b11 + 112) + (b10 << 28)) >> 30) == 0 && !m23391d(b12) && !m23391d(b13)) {
                    int i11 = ((b10 & 7) << 18) | ((b11 & 63) << 12) | ((b12 & 63) << 6) | (b13 & 63);
                    cArr[i10] = (char) ((i11 >>> 10) + 55232);
                    cArr[i10 + 1] = (char) ((i11 & 1023) + 56320);
                    return;
                }
            }
            throw C17951L.m23285c();
        }

        /* JADX INFO: renamed from: b */
        public static void m23389b(byte b10, byte b11, char[] cArr, int i10) throws C17951L {
            if (b10 < -62 || m23391d(b11)) {
                throw C17951L.m23285c();
            }
            cArr[i10] = (char) (((b10 & 31) << 6) | (b11 & 63));
        }

        /* JADX INFO: renamed from: c */
        public static void m23390c(byte b10, byte b11, byte b12, char[] cArr, int i10) throws C17951L {
            if (m23391d(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || m23391d(b12)))) {
                throw C17951L.m23285c();
            }
            cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
        }

        /* JADX INFO: renamed from: d */
        public static boolean m23391d(byte b10) {
            return b10 > -65;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.S0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        /* JADX INFO: renamed from: b */
        public static String m23392b(ByteBuffer byteBuffer, int i10, int i11) throws C17951L {
            if ((i10 | i11 | ((byteBuffer.limit() - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte b10 = byteBuffer.get(i10);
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
                byte b11 = byteBuffer.get(i10);
                if (b11 >= 0) {
                    int i16 = i14 + 1;
                    cArr[i14] = (char) b11;
                    int i17 = i15;
                    while (i17 < i12) {
                        byte b12 = byteBuffer.get(i17);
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
                        throw C17951L.m23285c();
                    }
                    i10 += 2;
                    a.m23389b(b11, byteBuffer.get(i15), cArr, i14);
                    i14++;
                } else if (b11 < -16) {
                    if (i15 >= i12 - 1) {
                        throw C17951L.m23285c();
                    }
                    int i18 = i10 + 2;
                    i10 += 3;
                    a.m23390c(b11, byteBuffer.get(i15), byteBuffer.get(i18), cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw C17951L.m23285c();
                    }
                    byte b13 = byteBuffer.get(i15);
                    int i19 = i10 + 3;
                    byte b14 = byteBuffer.get(i10 + 2);
                    i10 += 4;
                    a.m23388a(b11, b13, b14, byteBuffer.get(i19), cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        /* JADX INFO: renamed from: a */
        public abstract String mo23393a(byte[] bArr, int i10, int i11) throws C17951L;

        /* JADX INFO: renamed from: c */
        public abstract String mo23394c(ByteBuffer byteBuffer, int i10, int i11) throws C17951L;

        /* JADX INFO: renamed from: d */
        public abstract int mo23395d(String str, byte[] bArr, int i10, int i11);

        /* JADX INFO: renamed from: e */
        public final boolean m23396e(byte[] bArr, int i10, int i11) {
            return mo23397f(0, i10, i11, bArr) == 0;
        }

        /* JADX INFO: renamed from: f */
        public abstract int mo23397f(int i10, int i11, int i12, byte[] bArr);
    }

    /* JADX INFO: renamed from: com.google.protobuf.S0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends b {
        @Override // com.google.protobuf.C17965S0.b
        /* JADX INFO: renamed from: a */
        public final String mo23393a(byte[] bArr, int i10, int i11) throws C17951L {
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
                        throw C17951L.m23285c();
                    }
                    i10 += 2;
                    a.m23389b(b11, bArr[i15], cArr, i14);
                    i14++;
                } else if (b11 < -16) {
                    if (i15 >= i12 - 1) {
                        throw C17951L.m23285c();
                    }
                    int i18 = i10 + 2;
                    i10 += 3;
                    a.m23390c(b11, bArr[i15], bArr[i18], cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw C17951L.m23285c();
                    }
                    byte b13 = bArr[i15];
                    int i19 = i10 + 3;
                    byte b14 = bArr[i10 + 2];
                    i10 += 4;
                    a.m23388a(b11, b13, b14, bArr[i19], cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        @Override // com.google.protobuf.C17965S0.b
        /* JADX INFO: renamed from: c */
        public final String mo23394c(ByteBuffer byteBuffer, int i10, int i11) throws C17951L {
            return b.m23392b(byteBuffer, i10, i11);
        }

        @Override // com.google.protobuf.C17965S0.b
        /* JADX INFO: renamed from: d */
        public final int mo23395d(String str, byte[] bArr, int i10, int i11) {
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

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        
            if (r14[r12] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
        
            if (r14[r12] > (-65)) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0082, code lost:
        
            if (r14[r12] > (-65)) goto L50;
         */
        @Override // com.google.protobuf.C17965S0.b
        /* JADX INFO: renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int mo23397f(int i10, int i11, int i12, byte[] bArr) {
            byte b10;
            int i13;
            if (i10 != 0) {
                if (i11 >= i12) {
                    return i10;
                }
                byte b11 = (byte) i10;
                if (b11 < -32) {
                    if (b11 >= -62) {
                        i13 = i11 + 1;
                    }
                    return -1;
                }
                if (b11 < -16) {
                    byte b12 = (byte) (~(i10 >> 8));
                    if (b12 == 0) {
                        int i14 = i11 + 1;
                        byte b13 = bArr[i11];
                        if (i14 >= i12) {
                            return C17965S0.m23386d(b11, b13);
                        }
                        i11 = i14;
                        b12 = b13;
                    }
                    if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                        i13 = i11 + 1;
                    }
                    return -1;
                }
                byte b14 = (byte) (~(i10 >> 8));
                if (b14 == 0) {
                    int i15 = i11 + 1;
                    b14 = bArr[i11];
                    if (i15 >= i12) {
                        return C17965S0.m23386d(b11, b14);
                    }
                    i11 = i15;
                    b10 = 0;
                } else {
                    b10 = (byte) (i10 >> 16);
                }
                if (b10 == 0) {
                    int i16 = i11 + 1;
                    byte b15 = bArr[i11];
                    if (i16 >= i12) {
                        return C17965S0.m23387e(b11, b14, b15);
                    }
                    i11 = i16;
                    b10 = b15;
                }
                if (b14 <= -65) {
                    if ((((b14 + 112) + (b11 << 28)) >> 30) == 0 && b10 <= -65) {
                        i13 = i11 + 1;
                    }
                }
                return -1;
                i11 = i13;
            }
            while (i11 < i12 && bArr[i11] >= 0) {
                i11++;
            }
            if (i11 < i12) {
                while (i11 < i12) {
                    int i17 = i11 + 1;
                    byte b16 = bArr[i11];
                    if (b16 < 0) {
                        if (b16 < -32) {
                            if (i17 >= i12) {
                                return b16;
                            }
                            if (b16 >= -62) {
                                i11 += 2;
                                if (bArr[i17] > -65) {
                                }
                            }
                            return -1;
                        }
                        if (b16 < -16) {
                            if (i17 >= i12 - 1) {
                                return C17965S0.m23383a(bArr, i17, i12);
                            }
                            int i18 = i11 + 2;
                            byte b17 = bArr[i17];
                            if (b17 <= -65 && ((b16 != -32 || b17 >= -96) && (b16 != -19 || b17 < -96))) {
                                i11 += 3;
                                if (bArr[i18] > -65) {
                                }
                            }
                            return -1;
                        }
                        if (i17 >= i12 - 2) {
                            return C17965S0.m23383a(bArr, i17, i12);
                        }
                        int i19 = i11 + 2;
                        byte b18 = bArr[i17];
                        if (b18 <= -65) {
                            if ((((b18 + 112) + (b16 << 28)) >> 30) == 0) {
                                int i20 = i11 + 3;
                                if (bArr[i19] <= -65) {
                                    i11 += 4;
                                    if (bArr[i20] > -65) {
                                    }
                                }
                            }
                        }
                        return -1;
                    }
                    i11 = i17;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.S0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends IllegalArgumentException {
        public d(int i10, int i11) {
            super(C2521r.m4025d(i10, i11, "Unpaired surrogate at index ", " of "));
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.S0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends b {
        /* JADX INFO: renamed from: g */
        public static int m23398g(long j10, byte[] bArr, int i10, int i11) {
            if (i11 == 0) {
                b bVar = C17965S0.f57296a;
                if (i10 > -12) {
                    return -1;
                }
                return i10;
            }
            if (i11 == 1) {
                return C17965S0.m23386d(i10, C17963R0.m23346g(bArr, j10));
            }
            if (i11 == 2) {
                return C17965S0.m23387e(i10, C17963R0.m23346g(bArr, j10), C17963R0.m23346g(bArr, j10 + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.protobuf.C17965S0.b
        /* JADX INFO: renamed from: a */
        public final String mo23393a(byte[] bArr, int i10, int i11) throws C17951L {
            Charset charset = C17949K.f57250a;
            String str = new String(bArr, i10, i11, charset);
            if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i10, i11 + i10))) {
                throw C17951L.m23285c();
            }
            return str;
        }

        @Override // com.google.protobuf.C17965S0.b
        /* JADX INFO: renamed from: c */
        public final String mo23394c(ByteBuffer byteBuffer, int i10, int i11) throws C17951L {
            long j10;
            byte bMo23359e;
            byte bMo23359e2;
            if ((i10 | i11 | ((byteBuffer.limit() - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            long jM23373j = C17963R0.f57286c.m23373j(C17963R0.f57290g, byteBuffer) + ((long) i10);
            long j11 = ((long) i11) + jM23373j;
            char[] cArr = new char[i11];
            int i12 = 0;
            while (true) {
                j10 = 1;
                if (jM23373j >= j11 || (bMo23359e2 = C17963R0.f57286c.mo23359e(jM23373j)) < 0) {
                    break;
                }
                jM23373j++;
                cArr[i12] = (char) bMo23359e2;
                i12++;
            }
            int i13 = i12;
            while (jM23373j < j11) {
                long j12 = jM23373j + j10;
                C17963R0.e eVar = C17963R0.f57286c;
                byte bMo23359e3 = eVar.mo23359e(jM23373j);
                if (bMo23359e3 >= 0) {
                    int i14 = i13 + 1;
                    cArr[i13] = (char) bMo23359e3;
                    while (j12 < j11 && (bMo23359e = C17963R0.f57286c.mo23359e(j12)) >= 0) {
                        j12 += j10;
                        cArr[i14] = (char) bMo23359e;
                        i14++;
                    }
                    i13 = i14;
                    jM23373j = j12;
                } else {
                    if (!(bMo23359e3 < -32)) {
                        if (bMo23359e3 < -16) {
                            if (j12 >= j11 - j10) {
                                throw C17951L.m23285c();
                            }
                            long j13 = jM23373j + 2;
                            jM23373j += 3;
                            a.m23390c(bMo23359e3, eVar.mo23359e(j12), eVar.mo23359e(j13), cArr, i13);
                            i13++;
                        } else {
                            if (j12 >= j11 - 2) {
                                throw C17951L.m23285c();
                            }
                            byte bMo23359e4 = eVar.mo23359e(j12);
                            long j14 = jM23373j + 3;
                            byte bMo23359e5 = eVar.mo23359e(jM23373j + 2);
                            jM23373j += 4;
                            a.m23388a(bMo23359e3, bMo23359e4, bMo23359e5, eVar.mo23359e(j14), cArr, i13);
                            i13 += 2;
                        }
                    } else {
                        if (j12 >= j11) {
                            throw C17951L.m23285c();
                        }
                        jM23373j += 2;
                        a.m23389b(bMo23359e3, eVar.mo23359e(j12), cArr, i13);
                        i13++;
                    }
                }
                j10 = 1;
            }
            return new String(cArr, 0, i13);
        }

        @Override // com.google.protobuf.C17965S0.b
        /* JADX INFO: renamed from: d */
        public final int mo23395d(String str, byte[] bArr, int i10, int i11) {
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
                C17963R0.m23350k(bArr, j13, (byte) cCharAt);
                i13++;
                j13 = 1 + j13;
            }
            if (i13 == length) {
                return (int) j13;
            }
            while (i13 < length) {
                char cCharAt2 = str.charAt(i13);
                if (cCharAt2 < 128 && j13 < j14) {
                    C17963R0.m23350k(bArr, j13, (byte) cCharAt2);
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
                                C17963R0.m23350k(bArr, j13, (byte) ((codePoint >>> 18) | 240));
                                C17963R0.m23350k(bArr, j13 + j11, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j15 = j13 + 3;
                                C17963R0.m23350k(bArr, j13 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j13 += 4;
                                C17963R0.m23350k(bArr, j15, (byte) ((codePoint & 63) | 128));
                                i13 = i14;
                            } else {
                                i13 = i14;
                            }
                        }
                        throw new d(i13 - 1, length);
                    }
                    C17963R0.m23350k(bArr, j13, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j16 = j13 + 2;
                    j12 = j14;
                    C17963R0.m23350k(bArr, j13 + j11, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j13 += 3;
                    C17963R0.m23350k(bArr, j16, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j11 = j10;
                    long j17 = j13 + j11;
                    C17963R0.m23350k(bArr, j13, (byte) ((cCharAt2 >>> 6) | 960));
                    j13 += 2;
                    C17963R0.m23350k(bArr, j17, (byte) ((cCharAt2 & '?') | 128));
                    j12 = j14;
                }
                i13++;
                j10 = j11;
                j14 = j12;
            }
            return (int) j13;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
        
            if (com.google.protobuf.C17963R0.m23346g(r25, r4) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
        
            if (com.google.protobuf.C17963R0.m23346g(r25, r4) > (-65)) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00b0, code lost:
        
            if (com.google.protobuf.C17963R0.m23346g(r25, r4) > (-65)) goto L54;
         */
        @Override // com.google.protobuf.C17965S0.b
        /* JADX INFO: renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int mo23397f(int i10, int i11, int i12, byte[] bArr) {
            int i13;
            byte b10;
            int i14;
            byte bM23346g;
            long j10;
            if ((i11 | i12 | (bArr.length - i12)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            long j11 = i11;
            long j12 = i12;
            if (i10 == 0) {
                i13 = -1;
                b10 = 0;
            } else {
                if (j11 >= j12) {
                    return i10;
                }
                b10 = 0;
                byte b11 = (byte) i10;
                if (b11 < -32) {
                    if (b11 >= -62) {
                        j10 = j11 + 1;
                    }
                    return -1;
                }
                if (b11 < -16) {
                    byte bM23346g2 = (byte) (~(i10 >> 8));
                    if (bM23346g2 == 0) {
                        long j13 = j11 + 1;
                        bM23346g2 = C17963R0.m23346g(bArr, j11);
                        if (j13 >= j12) {
                            return C17965S0.m23386d(b11, bM23346g2);
                        }
                        j11 = j13;
                    }
                    if (bM23346g2 <= -65 && ((b11 != -32 || bM23346g2 >= -96) && (b11 != -19 || bM23346g2 < -96))) {
                        j10 = j11 + 1;
                    }
                    return -1;
                }
                i13 = -1;
                byte bM23346g3 = (byte) (~(i10 >> 8));
                if (bM23346g3 == 0) {
                    long j14 = j11 + 1;
                    bM23346g3 = C17963R0.m23346g(bArr, j11);
                    if (j14 >= j12) {
                        return C17965S0.m23386d(b11, bM23346g3);
                    }
                    bM23346g = 0;
                    j11 = j14;
                } else {
                    bM23346g = (byte) (i10 >> 16);
                }
                if (bM23346g == 0) {
                    long j15 = j11 + 1;
                    bM23346g = C17963R0.m23346g(bArr, j11);
                    if (j15 >= j12) {
                        return C17965S0.m23387e(b11, bM23346g3, bM23346g);
                    }
                    j11 = j15;
                }
                if (bM23346g3 <= -65) {
                    if ((((bM23346g3 + 112) + (b11 << 28)) >> 30) == 0 && bM23346g <= -65) {
                        j10 = j11 + 1;
                    }
                }
                return -1;
                j11 = j10;
                i13 = -1;
                j11 = j10;
            }
            int i15 = (int) (j12 - j11);
            if (i15 >= 16) {
                int i16 = 8 - (((int) j11) & 7);
                i14 = b10;
                long j16 = j11;
                while (true) {
                    if (i14 >= i16) {
                        while (true) {
                            int i17 = i14 + 8;
                            if (i17 > i15) {
                                break;
                            }
                            if ((C17963R0.f57286c.m23373j(C17963R0.f57289f + j16, bArr) & (-9187201950435737472L)) != 0) {
                                break;
                            }
                            j16 += 8;
                            i14 = i17;
                        }
                        while (true) {
                            if (i14 >= i15) {
                                i14 = i15;
                                break;
                            }
                            long j17 = j16 + 1;
                            if (C17963R0.m23346g(bArr, j16) < 0) {
                                break;
                            }
                            i14++;
                            j16 = j17;
                        }
                    } else {
                        long j18 = j16 + 1;
                        if (C17963R0.m23346g(bArr, j16) < 0) {
                            break;
                        }
                        i14++;
                        j16 = j18;
                    }
                }
            } else {
                i14 = b10;
            }
            int i18 = i15 - i14;
            long j19 = j11 + ((long) i14);
            while (true) {
                byte b12 = b10;
                while (i18 > 0) {
                    long j20 = j19 + 1;
                    byte bM23346g4 = C17963R0.m23346g(bArr, j19);
                    if (bM23346g4 < 0) {
                        b12 = bM23346g4;
                        j19 = j20;
                        break;
                    }
                    i18--;
                    b12 = bM23346g4;
                    j19 = j20;
                }
                if (i18 == 0) {
                    return b10;
                }
                int i19 = i18 - 1;
                if (b12 < -32) {
                    if (i19 == 0) {
                        return b12;
                    }
                    i18 -= 2;
                    if (b12 >= -62) {
                        long j21 = j19 + 1;
                        if (C17963R0.m23346g(bArr, j19) <= -65) {
                            j19 = j21;
                        }
                    }
                    return i13;
                }
                if (b12 < -16) {
                    if (i19 < 2) {
                        return m23398g(j19, bArr, b12, i19);
                    }
                    i18 -= 3;
                    long j22 = j19 + 1;
                    byte bM23346g5 = C17963R0.m23346g(bArr, j19);
                    if (bM23346g5 <= -65 && ((b12 != -32 || bM23346g5 >= -96) && (b12 != -19 || bM23346g5 < -96))) {
                        j19 += 2;
                        if (C17963R0.m23346g(bArr, j22) > -65) {
                        }
                    }
                    return i13;
                }
                if (i19 < 3) {
                    return m23398g(j19, bArr, b12, i19);
                }
                i18 -= 4;
                long j23 = j19 + 1;
                byte bM23346g6 = C17963R0.m23346g(bArr, j19);
                if (bM23346g6 <= -65) {
                    if ((((bM23346g6 + 112) + (b12 << 28)) >> 30) == 0) {
                        long j24 = j19 + 2;
                        if (C17963R0.m23346g(bArr, j23) <= -65) {
                            j19 += 3;
                            if (C17963R0.m23346g(bArr, j24) > -65) {
                            }
                        }
                    }
                }
                return i13;
            }
        }
    }

    static {
        f57296a = (C17963R0.f57288e && C17963R0.f57287d && !C17983e.m23430a()) ? new e() : new c();
    }

    /* JADX INFO: renamed from: a */
    public static int m23383a(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            if (b10 > -12) {
                return -1;
            }
            return b10;
        }
        if (i12 == 1) {
            return m23386d(b10, bArr[i10]);
        }
        if (i12 == 2) {
            return m23387e(b10, bArr[i10], bArr[i10 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: b */
    public static String m23384b(ByteBuffer byteBuffer, int i10, int i11) throws C17951L {
        b bVar = f57296a;
        bVar.getClass();
        if (byteBuffer.hasArray()) {
            return bVar.mo23393a(byteBuffer.array(), byteBuffer.arrayOffset() + i10, i11);
        }
        return byteBuffer.isDirect() ? bVar.mo23394c(byteBuffer, i10, i11) : b.m23392b(byteBuffer, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static int m23385c(String str) {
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

    /* JADX INFO: renamed from: d */
    public static int m23386d(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    /* JADX INFO: renamed from: e */
    public static int m23387e(int i10, int i11, int i12) {
        if (i10 > -12 || i11 > -65 || i12 > -65) {
            return -1;
        }
        return (i10 ^ (i11 << 8)) ^ (i12 << 16);
    }
}
