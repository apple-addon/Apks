package p226kd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.m;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import p205jd.a;
import p205jd.e;
import p282nd.c;
import p303od.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final byte[] f62834W = (byte[]) a.f61093b.clone();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final byte[] f62835X = {110, 117, 108, 108};

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final byte[] f62836Y = {116, 114, 117, 101};

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final byte[] f62837Z = {102, 97, 108, 115, 101};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public byte[] f62838H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f62839L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f62840M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f62841Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public char[] f62842T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f62843U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final boolean f62844V;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f62845x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final byte f62846y;

    public d(p174i2.a aVar, int i10, p pVar, c cVar) {
        super(aVar, i10, pVar);
        this.f62846y = (byte) 34;
        this.f62845x = cVar;
        this.f62844V = true;
        if (((byte[]) aVar.f59552b) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        p282nd.a aVar2 = (p282nd.a) aVar.f59551a;
        byte[] bArrA = aVar2.a(1);
        aVar.f59552b = bArrA;
        this.f62838H = bArrA;
        int length = bArrA.length;
        this.f62840M = length;
        this.f62841Q = length >> 3;
        if (((char[]) aVar.f59554d) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        int i11 = p282nd.a.f65857d[1];
        i11 = i11 <= 0 ? 0 : i11;
        char[][] cArr = aVar2.f65859b;
        char[] cArr2 = cArr[1];
        if (cArr2 == null || cArr2.length < i11) {
            cArr2 = new char[i11];
        } else {
            cArr[1] = null;
        }
        aVar.f59554d = cArr2;
        this.f62842T = cArr2;
        this.f62843U = cArr2.length;
        if (M0(f.b.ESCAPE_NON_ASCII)) {
            this.f62825h = 127;
        }
    }

    public static int T0(Bd.f fVar, byte[] bArr, int i10, int i11, int i12) throws IOException {
        int i13;
        int i14 = 0;
        while (i10 < i11) {
            bArr[i14] = bArr[i10];
            i14++;
            i10++;
        }
        int iMin = Math.min(i12, bArr.length);
        do {
            int i15 = iMin - i14;
            if (i15 == 0 || (i13 = fVar.read(bArr, i14, i15)) < 0) {
                return i14;
            }
            i14 += i13;
        } while (i14 < 3);
        return i14;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void C(short s10) throws IOException {
        L0("write a number");
        int i10 = this.f62839L + 6;
        int i11 = this.f62840M;
        if (i10 >= i11) {
            Q0();
        }
        if (!this.f59780c) {
            this.f62839L = p205jd.d.g(this.f62838H, s10, this.f62839L);
            return;
        }
        if (this.f62839L + 8 >= i11) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i12 = this.f62839L;
        int i13 = i12 + 1;
        this.f62839L = i13;
        byte b10 = this.f62846y;
        bArr[i12] = b10;
        int iG = p205jd.d.g(bArr, s10, i13);
        byte[] bArr2 = this.f62838H;
        this.f62839L = iG + 1;
        bArr2[iG] = b10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void G(char c10) throws IOException {
        if (this.f62839L + 3 >= this.f62840M) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        if (c10 <= 127) {
            int i10 = this.f62839L;
            this.f62839L = i10 + 1;
            bArr[i10] = (byte) c10;
        } else {
            if (c10 >= 2048) {
                S0(c10, 0, 0, null);
                return;
            }
            int i11 = this.f62839L;
            int i12 = i11 + 1;
            this.f62839L = i12;
            bArr[i11] = (byte) ((c10 >> 6) | 192);
            this.f62839L = i11 + 2;
            bArr[i12] = (byte) ((c10 & '?') | 128);
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void L(String str) throws IOException {
        char c10;
        char c11;
        int length = str.length();
        char[] cArr = this.f62842T;
        if (length <= cArr.length) {
            str.getChars(0, length, cArr, 0);
            c0(cArr, length);
            return;
        }
        int length2 = cArr.length;
        if (length <= length2) {
            str.getChars(0, length, cArr, 0);
            c0(cArr, length);
            return;
        }
        int i10 = this.f62840M;
        int iMin = Math.min(length2, (i10 >> 2) + (i10 >> 4));
        int i11 = iMin * 3;
        int i12 = 0;
        while (length > 0) {
            int iMin2 = Math.min(iMin, length);
            str.getChars(i12, i12 + iMin2, cArr, 0);
            if (this.f62839L + i11 > i10) {
                Q0();
            }
            if (iMin2 > 1 && (c11 = cArr[iMin2 - 1]) >= 55296 && c11 <= 56319) {
                iMin2--;
            }
            int iS0 = 0;
            while (iS0 < iMin2) {
                while (true) {
                    c10 = cArr[iS0];
                    if (c10 > 127) {
                        break;
                    }
                    byte[] bArr = this.f62838H;
                    int i13 = this.f62839L;
                    this.f62839L = i13 + 1;
                    bArr[i13] = (byte) c10;
                    iS0++;
                    if (iS0 >= iMin2) {
                        break;
                    }
                }
                iS0++;
                if (c10 < 2048) {
                    byte[] bArr2 = this.f62838H;
                    int i14 = this.f62839L;
                    int i15 = i14 + 1;
                    this.f62839L = i15;
                    bArr2[i14] = (byte) ((c10 >> 6) | 192);
                    this.f62839L = i14 + 2;
                    bArr2[i15] = (byte) ((c10 & '?') | 128);
                } else {
                    iS0 = S0(c10, iS0, iMin2, cArr);
                }
            }
            i12 += iMin2;
            length -= iMin2;
        }
    }

    @Override // p185id.a
    public final void L0(String str) throws IOException {
        byte b10;
        int iE = this.f59781d.e();
        if (this.f52471a != null) {
            O0(iE, str);
            return;
        }
        if (iE == 1) {
            b10 = 44;
        } else {
            if (iE != 2) {
                if (iE != 3) {
                    if (iE != 5) {
                        return;
                    }
                    N0(str);
                    throw null;
                }
                e eVar = this.f62826j;
                if (eVar != null) {
                    byte[] bArrD = eVar.d();
                    if (bArrD.length > 0) {
                        W0(bArrD);
                        return;
                    }
                    return;
                }
                return;
            }
            b10 = 58;
        }
        if (this.f62839L >= this.f62840M) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i10 = this.f62839L;
        this.f62839L = i10 + 1;
        bArr[i10] = b10;
    }

    public final void Q0() throws IOException {
        int i10 = this.f62839L;
        if (i10 > 0) {
            this.f62839L = 0;
            this.f62845x.write(this.f62838H, 0, i10);
        }
    }

    public final int R0(int i10, int i11) throws IOException {
        byte[] bArr = this.f62838H;
        if (i10 < 55296 || i10 > 57343) {
            bArr[i11] = (byte) ((i10 >> 12) | 224);
            int i12 = i11 + 2;
            bArr[i11 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            int i13 = i11 + 3;
            bArr[i12] = (byte) ((i10 & 63) | 128);
            return i13;
        }
        bArr[i11] = 92;
        bArr[i11 + 1] = 117;
        byte[] bArr2 = f62834W;
        bArr[i11 + 2] = bArr2[(i10 >> 12) & 15];
        bArr[i11 + 3] = bArr2[(i10 >> 8) & 15];
        int i14 = i11 + 5;
        bArr[i11 + 4] = bArr2[(i10 >> 4) & 15];
        int i15 = i11 + 6;
        bArr[i14] = bArr2[i10 & 15];
        return i15;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void S(e eVar) throws IOException {
        byte[] bArrD = eVar.d();
        if (bArrD.length > 0) {
            W0(bArrD);
        }
    }

    public final int S0(int i10, int i11, int i12, char[] cArr) throws IOException {
        if (i10 < 55296 || i10 > 57343) {
            byte[] bArr = this.f62838H;
            int i13 = this.f62839L;
            int i14 = i13 + 1;
            this.f62839L = i14;
            bArr[i13] = (byte) ((i10 >> 12) | 224);
            int i15 = i13 + 2;
            this.f62839L = i15;
            bArr[i14] = (byte) (((i10 >> 6) & 63) | 128);
            this.f62839L = i13 + 3;
            bArr[i15] = (byte) ((i10 & 63) | 128);
            return i11;
        }
        if (i11 >= i12 || cArr == null) {
            a(String.format("Split surrogate on writeRaw() input (last character): first character 0x%4x", Integer.valueOf(i10)));
            throw null;
        }
        char c10 = cArr[i11];
        if (c10 < 56320 || c10 > 57343) {
            a("Incomplete surrogate pair: first char 0x" + Integer.toHexString(i10) + ", second 0x" + Integer.toHexString(c10));
            throw null;
        }
        int i16 = (c10 - 56320) + ((i10 - 55296) << 10) + C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (this.f62839L + 4 > this.f62840M) {
            Q0();
        }
        byte[] bArr2 = this.f62838H;
        int i17 = this.f62839L;
        int i18 = i17 + 1;
        this.f62839L = i18;
        bArr2[i17] = (byte) ((i16 >> 18) | 240);
        int i19 = i17 + 2;
        this.f62839L = i19;
        bArr2[i18] = (byte) (((i16 >> 12) & 63) | 128);
        int i20 = i17 + 3;
        this.f62839L = i20;
        bArr2[i19] = (byte) (((i16 >> 6) & 63) | 128);
        this.f62839L = i17 + 4;
        bArr2[i20] = (byte) ((i16 & 63) | 128);
        return i11 + 1;
    }

    public final int U0(com.fasterxml.jackson.core.a aVar, Bd.f fVar, byte[] bArr) throws IOException {
        int i10 = this.f62840M - 6;
        int i11 = 2;
        int i12 = aVar.f52458g >> 2;
        int i13 = -3;
        int i14 = 0;
        int iT0 = 0;
        int i15 = 0;
        while (true) {
            if (i14 > i13) {
                iT0 = T0(fVar, bArr, i14, iT0, bArr.length);
                if (iT0 < 3) {
                    break;
                }
                i13 = iT0 - 3;
                i14 = 0;
            }
            if (this.f62839L > i10) {
                Q0();
            }
            int i16 = i14 + 2;
            int i17 = ((bArr[i14 + 1] & 255) | (bArr[i14] << 8)) << 8;
            i14 += 3;
            i15 += 3;
            int iA = aVar.a(this.f62838H, (bArr[i16] & 255) | i17, this.f62839L);
            this.f62839L = iA;
            i12--;
            if (i12 <= 0) {
                byte[] bArr2 = this.f62838H;
                int i18 = iA + 1;
                this.f62839L = i18;
                bArr2[iA] = 92;
                this.f62839L = iA + 2;
                bArr2[i18] = 110;
                i12 = aVar.f52458g >> 2;
            }
        }
        if (iT0 <= 0) {
            return i15;
        }
        if (this.f62839L > i10) {
            Q0();
        }
        int i19 = bArr[0] << 16;
        if (1 < iT0) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i11 = 1;
        }
        int i20 = i15 + i11;
        this.f62839L = aVar.c(i19, i11, this.f62839L, this.f62838H);
        return i20;
    }

    public final int V0(com.fasterxml.jackson.core.a aVar, Bd.f fVar, byte[] bArr, int i10) throws IOException {
        int iT0;
        int i11 = this.f62840M - 6;
        int i12 = 2;
        int i13 = aVar.f52458g >> 2;
        int i14 = -3;
        int i15 = 0;
        int iT1 = 0;
        while (i10 > 2) {
            if (i15 > i14) {
                iT1 = T0(fVar, bArr, i15, iT1, i10);
                if (iT1 < 3) {
                    i15 = 0;
                    break;
                }
                i14 = iT1 - 3;
                i15 = 0;
            }
            if (this.f62839L > i11) {
                Q0();
            }
            int i16 = i15 + 2;
            int i17 = ((bArr[i15 + 1] & 255) | (bArr[i15] << 8)) << 8;
            i15 += 3;
            i10 -= 3;
            int iA = aVar.a(this.f62838H, (bArr[i16] & 255) | i17, this.f62839L);
            this.f62839L = iA;
            i13--;
            if (i13 <= 0) {
                byte[] bArr2 = this.f62838H;
                int i18 = iA + 1;
                this.f62839L = i18;
                bArr2[iA] = 92;
                this.f62839L = iA + 2;
                bArr2[i18] = 110;
                i13 = aVar.f52458g >> 2;
            }
        }
        if (i10 <= 0 || (iT0 = T0(fVar, bArr, i15, iT1, i10)) <= 0) {
            return i10;
        }
        if (this.f62839L > i11) {
            Q0();
        }
        int i19 = bArr[0] << 16;
        if (1 < iT0) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i12 = 1;
        }
        this.f62839L = aVar.c(i19, i12, this.f62839L, this.f62838H);
        return i10 - i12;
    }

    public final void W0(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.f62839L + length > this.f62840M) {
            Q0();
            if (length > 512) {
                this.f62845x.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this.f62838H, this.f62839L, length);
        this.f62839L += length;
    }

    public final int X0(int i10, int i11) throws IOException {
        int i12;
        byte[] bArr = this.f62838H;
        bArr[i11] = 92;
        int i13 = i11 + 2;
        bArr[i11 + 1] = 117;
        byte[] bArr2 = f62834W;
        if (i10 > 255) {
            int i14 = i10 >> 8;
            int i15 = i11 + 3;
            bArr[i13] = bArr2[(i14 & 255) >> 4];
            i12 = i11 + 4;
            bArr[i15] = bArr2[i14 & 15];
            i10 &= 255;
        } else {
            int i16 = i11 + 3;
            bArr[i13] = 48;
            i12 = i11 + 4;
            bArr[i16] = 48;
        }
        int i17 = i12 + 1;
        bArr[i12] = bArr2[i10 >> 4];
        int i18 = i12 + 2;
        bArr[i17] = bArr2[i10 & 15];
        return i18;
    }

    public final void Y0() throws IOException {
        if (this.f62839L + 4 >= this.f62840M) {
            Q0();
        }
        System.arraycopy(f62835X, 0, this.f62838H, this.f62839L, 4);
        this.f62839L += 4;
    }

    public final void Z0(String str) throws IOException {
        int i10 = this.f62839L;
        int i11 = this.f62840M;
        if (i10 >= i11) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i12 = this.f62839L;
        this.f62839L = i12 + 1;
        byte b10 = this.f62846y;
        bArr[i12] = b10;
        L(str);
        if (this.f62839L >= i11) {
            Q0();
        }
        byte[] bArr2 = this.f62838H;
        int i13 = this.f62839L;
        this.f62839L = i13 + 1;
        bArr2[i13] = b10;
    }

    public final void a1(int i10, int i11, String str) throws IOException {
        char cCharAt;
        int i12 = i11 + i10;
        int i13 = this.f62839L;
        byte[] bArr = this.f62838H;
        int[] iArr = this.f62824g;
        while (i10 < i12 && (cCharAt = str.charAt(i10)) <= 127 && iArr[cCharAt] == 0) {
            bArr[i13] = (byte) cCharAt;
            i10++;
            i13++;
        }
        this.f62839L = i13;
        if (i10 < i12) {
            int i14 = this.f62825h;
            int i15 = this.f62840M;
            if (i14 == 0) {
                if (((i12 - i10) * 6) + i13 > i15) {
                    Q0();
                }
                int iR0 = this.f62839L;
                byte[] bArr2 = this.f62838H;
                int[] iArr2 = this.f62824g;
                while (i10 < i12) {
                    i10++;
                    char cCharAt2 = str.charAt(i10);
                    if (cCharAt2 <= 127) {
                        int i16 = iArr2[cCharAt2];
                        if (i16 == 0) {
                            bArr2[iR0] = (byte) cCharAt2;
                            iR0++;
                        } else if (i16 > 0) {
                            int i17 = iR0 + 1;
                            bArr2[iR0] = 92;
                            iR0 += 2;
                            bArr2[i17] = (byte) i16;
                        } else {
                            iR0 = X0(cCharAt2, iR0);
                        }
                    } else if (cCharAt2 <= 2047) {
                        int i18 = iR0 + 1;
                        bArr2[iR0] = (byte) ((cCharAt2 >> 6) | 192);
                        iR0 += 2;
                        bArr2[i18] = (byte) ((cCharAt2 & '?') | 128);
                    } else {
                        iR0 = R0(cCharAt2, iR0);
                    }
                }
                this.f62839L = iR0;
                return;
            }
            if (((i12 - i10) * 6) + i13 > i15) {
                Q0();
            }
            int iR1 = this.f62839L;
            byte[] bArr3 = this.f62838H;
            int[] iArr3 = this.f62824g;
            int i19 = this.f62825h;
            while (i10 < i12) {
                i10++;
                char cCharAt3 = str.charAt(i10);
                if (cCharAt3 <= 127) {
                    int i20 = iArr3[cCharAt3];
                    if (i20 == 0) {
                        bArr3[iR1] = (byte) cCharAt3;
                        iR1++;
                    } else if (i20 > 0) {
                        int i21 = iR1 + 1;
                        bArr3[iR1] = 92;
                        iR1 += 2;
                        bArr3[i21] = (byte) i20;
                    } else {
                        iR1 = X0(cCharAt3, iR1);
                    }
                } else if (cCharAt3 > i19) {
                    iR1 = X0(cCharAt3, iR1);
                } else if (cCharAt3 <= 2047) {
                    int i22 = iR1 + 1;
                    bArr3[iR1] = (byte) ((cCharAt3 >> 6) | 192);
                    iR1 += 2;
                    bArr3[i22] = (byte) ((cCharAt3 & '?') | 128);
                } else {
                    iR1 = R0(cCharAt3, iR1);
                }
            }
            this.f62839L = iR1;
        }
    }

    public final void b1(char[] cArr, int i10, int i11) throws IOException {
        char c10;
        int i12 = i11 + i10;
        int i13 = this.f62839L;
        byte[] bArr = this.f62838H;
        int[] iArr = this.f62824g;
        while (i10 < i12 && (c10 = cArr[i10]) <= 127 && iArr[c10] == 0) {
            bArr[i13] = (byte) c10;
            i10++;
            i13++;
        }
        this.f62839L = i13;
        if (i10 < i12) {
            int i14 = this.f62825h;
            int i15 = this.f62840M;
            if (i14 == 0) {
                if (((i12 - i10) * 6) + i13 > i15) {
                    Q0();
                }
                int iR0 = this.f62839L;
                byte[] bArr2 = this.f62838H;
                int[] iArr2 = this.f62824g;
                while (i10 < i12) {
                    i10++;
                    char c11 = cArr[i10];
                    if (c11 <= 127) {
                        int i16 = iArr2[c11];
                        if (i16 == 0) {
                            bArr2[iR0] = (byte) c11;
                            iR0++;
                        } else if (i16 > 0) {
                            int i17 = iR0 + 1;
                            bArr2[iR0] = 92;
                            iR0 += 2;
                            bArr2[i17] = (byte) i16;
                        } else {
                            iR0 = X0(c11, iR0);
                        }
                    } else if (c11 <= 2047) {
                        int i18 = iR0 + 1;
                        bArr2[iR0] = (byte) ((c11 >> 6) | 192);
                        iR0 += 2;
                        bArr2[i18] = (byte) ((c11 & '?') | 128);
                    } else {
                        iR0 = R0(c11, iR0);
                    }
                }
                this.f62839L = iR0;
                return;
            }
            if (((i12 - i10) * 6) + i13 > i15) {
                Q0();
            }
            int iR1 = this.f62839L;
            byte[] bArr3 = this.f62838H;
            int[] iArr3 = this.f62824g;
            int i19 = this.f62825h;
            while (i10 < i12) {
                i10++;
                char c12 = cArr[i10];
                if (c12 <= 127) {
                    int i20 = iArr3[c12];
                    if (i20 == 0) {
                        bArr3[iR1] = (byte) c12;
                        iR1++;
                    } else if (i20 > 0) {
                        int i21 = iR1 + 1;
                        bArr3[iR1] = 92;
                        iR1 += 2;
                        bArr3[i21] = (byte) i20;
                    } else {
                        iR1 = X0(c12, iR1);
                    }
                } else if (c12 > i19) {
                    iR1 = X0(c12, iR1);
                } else if (c12 <= 2047) {
                    int i22 = iR1 + 1;
                    bArr3[iR1] = (byte) ((c12 >> 6) | 192);
                    iR1 += 2;
                    bArr3[i22] = (byte) ((c12 & '?') | 128);
                } else {
                    iR1 = R0(c12, iR1);
                }
            }
            this.f62839L = iR1;
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void c0(char[] cArr, int i10) throws IOException {
        int i11 = i10 + i10 + i10;
        int i12 = this.f62839L + i11;
        int iS0 = 0;
        int i13 = this.f62840M;
        if (i12 > i13) {
            if (i13 < i11) {
                byte[] bArr = this.f62838H;
                while (iS0 < i10) {
                    do {
                        char c10 = cArr[iS0];
                        if (c10 >= 128) {
                            if (this.f62839L + 3 >= i13) {
                                Q0();
                            }
                            int iS1 = iS0 + 1;
                            char c11 = cArr[iS0];
                            if (c11 < 2048) {
                                int i14 = this.f62839L;
                                int i15 = i14 + 1;
                                this.f62839L = i15;
                                bArr[i14] = (byte) ((c11 >> 6) | 192);
                                this.f62839L = i14 + 2;
                                bArr[i15] = (byte) ((c11 & '?') | 128);
                            } else {
                                iS1 = S0(c11, iS1, i10, cArr);
                            }
                            iS0 = iS1;
                        } else {
                            if (this.f62839L >= i13) {
                                Q0();
                            }
                            int i16 = this.f62839L;
                            this.f62839L = i16 + 1;
                            bArr[i16] = (byte) c10;
                            iS0++;
                        }
                    } while (iS0 < i10);
                    return;
                }
                return;
            }
            Q0();
        }
        while (iS0 < i10) {
            do {
                char c12 = cArr[iS0];
                if (c12 > 127) {
                    iS0++;
                    if (c12 < 2048) {
                        byte[] bArr2 = this.f62838H;
                        int i17 = this.f62839L;
                        int i18 = i17 + 1;
                        this.f62839L = i18;
                        bArr2[i17] = (byte) ((c12 >> 6) | 192);
                        this.f62839L = i17 + 2;
                        bArr2[i18] = (byte) ((c12 & '?') | 128);
                    } else {
                        iS0 = S0(c12, iS0, i10, cArr);
                    }
                } else {
                    byte[] bArr3 = this.f62838H;
                    int i19 = this.f62839L;
                    this.f62839L = i19 + 1;
                    bArr3[i19] = (byte) c12;
                    iS0++;
                }
            } while (iS0 < i10);
            return;
        }
    }

    public final void c1(String str, boolean z10) throws IOException {
        byte b10 = this.f62846y;
        int i10 = this.f62840M;
        if (z10) {
            if (this.f62839L >= i10) {
                Q0();
            }
            byte[] bArr = this.f62838H;
            int i11 = this.f62839L;
            this.f62839L = i11 + 1;
            bArr[i11] = b10;
        }
        int length = str.length();
        int i12 = 0;
        while (length > 0) {
            int iMin = Math.min(this.f62841Q, length);
            if (this.f62839L + iMin > i10) {
                Q0();
            }
            a1(i12, iMin, str);
            i12 += iMin;
            length -= iMin;
        }
        if (z10) {
            if (this.f62839L >= i10) {
                Q0();
            }
            byte[] bArr2 = this.f62838H;
            int i13 = this.f62839L;
            this.f62839L = i13 + 1;
            bArr2[i13] = b10;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f62838H != null && M0(f.b.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                int i10 = this.f59781d.f52475a;
                if (i10 != 1) {
                    if (i10 != 2) {
                        break;
                    } else {
                        m();
                    }
                } else {
                    l();
                }
            }
        }
        Q0();
        this.f62839L = 0;
        c cVar = this.f62845x;
        p174i2.a aVar = this.f62823f;
        if (cVar != null) {
            aVar.getClass();
            if (!M0(f.b.AUTO_CLOSE_TARGET)) {
                M0(f.b.FLUSH_PASSED_TO_STREAM);
            }
        }
        byte[] bArr = this.f62838H;
        if (bArr != null && this.f62844V) {
            this.f62838H = null;
            byte[] bArr2 = (byte[]) aVar.f59552b;
            if (bArr != bArr2 && bArr.length < bArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            aVar.f59552b = null;
            ((p282nd.a) aVar.f59551a).f65858a[1] = bArr;
        }
        char[] cArr = this.f62842T;
        if (cArr != null) {
            this.f62842T = null;
            char[] cArr2 = (char[]) aVar.f59554d;
            if (cArr != cArr2 && cArr.length < cArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            aVar.f59554d = null;
            ((p282nd.a) aVar.f59551a).f65859b[1] = cArr;
        }
    }

    public final void d1(char[] cArr, int i10, int i11) throws IOException {
        do {
            int iMin = Math.min(this.f62841Q, i11);
            if (this.f62839L + iMin > this.f62840M) {
                Q0();
            }
            b1(cArr, i10, iMin);
            i10 += iMin;
            i11 -= iMin;
        } while (i11 > 0);
    }

    @Override // com.fasterxml.jackson.core.f
    public final void e0() throws IOException {
        L0("start an array");
        c cVar = this.f59781d;
        c cVar2 = cVar.f62830e;
        if (cVar2 == null) {
            a aVar = cVar.f62829d;
            cVar2 = new c(1, cVar, aVar != null ? new a(aVar.f62819a) : null);
            cVar.f62830e = cVar2;
        } else {
            cVar2.f52475a = 1;
            cVar2.f52476b = -1;
            cVar2.f62831f = null;
            cVar2.f62833h = false;
            cVar2.f62832g = null;
            a aVar2 = cVar2.f62829d;
            if (aVar2 != null) {
                aVar2.f62820b = null;
                aVar2.f62821c = null;
                aVar2.f62822d = null;
            }
        }
        this.f59781d = cVar2;
        m mVar = this.f52471a;
        if (mVar != null) {
            mVar.i(this);
            return;
        }
        if (this.f62839L >= this.f62840M) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i10 = this.f62839L;
        this.f62839L = i10 + 1;
        bArr[i10] = 91;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void f0() throws IOException {
        L0("start an object");
        this.f59781d = this.f59781d.c();
        m mVar = this.f52471a;
        if (mVar != null) {
            mVar.d(this);
            return;
        }
        if (this.f62839L >= this.f62840M) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i10 = this.f62839L;
        this.f62839L = i10 + 1;
        bArr[i10] = 123;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        Q0();
        if (this.f62845x != null) {
            M0(f.b.FLUSH_PASSED_TO_STREAM);
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final int i(com.fasterxml.jackson.core.a aVar, Bd.f fVar, int i10) throws IOException {
        L0("write a binary value");
        int i11 = this.f62839L;
        int i12 = this.f62840M;
        if (i11 >= i12) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i13 = this.f62839L;
        this.f62839L = i13 + 1;
        byte b10 = this.f62846y;
        bArr[i13] = b10;
        p174i2.a aVar2 = this.f62823f;
        if (((byte[]) aVar2.f59553c) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        byte[] bArrA = ((p282nd.a) aVar2.f59551a).a(3);
        aVar2.f59553c = bArrA;
        try {
            if (i10 < 0) {
                i10 = U0(aVar, fVar, bArrA);
            } else {
                int iV0 = V0(aVar, fVar, bArrA, i10);
                if (iV0 > 0) {
                    a("Too few bytes available: missing " + iV0 + " bytes (out of " + i10 + ")");
                    throw null;
                }
            }
            aVar2.b(bArrA);
            if (this.f62839L >= i12) {
                Q0();
            }
            byte[] bArr2 = this.f62838H;
            int i14 = this.f62839L;
            this.f62839L = i14 + 1;
            bArr2[i14] = b10;
            return i10;
        } catch (Throwable th2) {
            aVar2.b(bArrA);
            throw th2;
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void j(com.fasterxml.jackson.core.a aVar, byte[] bArr, int i10, int i11) throws IOException {
        int iA;
        L0("write a binary value");
        int i12 = this.f62839L;
        int i13 = this.f62840M;
        if (i12 >= i13) {
            Q0();
        }
        byte[] bArr2 = this.f62838H;
        int i14 = this.f62839L;
        this.f62839L = i14 + 1;
        byte b10 = this.f62846y;
        bArr2[i14] = b10;
        int i15 = i11 + i10;
        int i16 = i15 - 3;
        int i17 = i13 - 6;
        int i18 = aVar.f52458g;
        loop0: while (true) {
            int i19 = i18 >> 2;
            do {
                if (i10 > i16) {
                    break loop0;
                }
                if (this.f62839L > i17) {
                    Q0();
                }
                int i20 = i10 + 2;
                int i21 = ((bArr[i10 + 1] & 255) | (bArr[i10] << 8)) << 8;
                i10 += 3;
                iA = aVar.a(this.f62838H, i21 | (bArr[i20] & 255), this.f62839L);
                this.f62839L = iA;
                i19--;
            } while (i19 > 0);
            byte[] bArr3 = this.f62838H;
            int i22 = iA + 1;
            this.f62839L = i22;
            bArr3[iA] = 92;
            this.f62839L = iA + 2;
            bArr3[i22] = 110;
            i18 = aVar.f52458g;
        }
        int i23 = i15 - i10;
        if (i23 > 0) {
            if (this.f62839L > i17) {
                Q0();
            }
            int i24 = i10 + 1;
            int i25 = bArr[i10] << 16;
            if (i23 == 2) {
                i25 |= (bArr[i24] & 255) << 8;
            }
            this.f62839L = aVar.c(i25, i23, this.f62839L, this.f62838H);
        }
        if (this.f62839L >= i13) {
            Q0();
        }
        byte[] bArr4 = this.f62838H;
        int i26 = this.f62839L;
        this.f62839L = i26 + 1;
        bArr4[i26] = b10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void k(boolean z10) throws IOException {
        L0("write a boolean value");
        if (this.f62839L + 5 >= this.f62840M) {
            Q0();
        }
        byte[] bArr = z10 ? f62836Y : f62837Z;
        int length = bArr.length;
        System.arraycopy(bArr, 0, this.f62838H, this.f62839L, length);
        this.f62839L += length;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void l() throws IOException {
        c cVar = this.f59781d;
        if (!(cVar.f52475a == 1)) {
            a("Current context not Array but ".concat(cVar.b()));
            throw null;
        }
        m mVar = this.f52471a;
        if (mVar != null) {
            mVar.h(this, cVar.f52476b + 1);
        } else {
            if (this.f62839L >= this.f62840M) {
                Q0();
            }
            byte[] bArr = this.f62838H;
            int i10 = this.f62839L;
            this.f62839L = i10 + 1;
            bArr[i10] = 93;
        }
        c cVar2 = this.f59781d;
        cVar2.f62832g = null;
        this.f59781d = cVar2.f62828c;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void l0(Object obj) throws IOException {
        L0("start an object");
        c cVarC = this.f59781d.c();
        this.f59781d = cVarC;
        if (obj != null) {
            cVarC.f62832g = obj;
        }
        m mVar = this.f52471a;
        if (mVar != null) {
            mVar.d(this);
            return;
        }
        if (this.f62839L >= this.f62840M) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i10 = this.f62839L;
        this.f62839L = i10 + 1;
        bArr[i10] = 123;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void m() throws IOException {
        c cVar = this.f59781d;
        if (!(cVar.f52475a == 2)) {
            a("Current context not Object but ".concat(cVar.b()));
            throw null;
        }
        m mVar = this.f52471a;
        if (mVar != null) {
            mVar.f(this, cVar.f52476b + 1);
        } else {
            if (this.f62839L >= this.f62840M) {
                Q0();
            }
            byte[] bArr = this.f62838H;
            int i10 = this.f62839L;
            this.f62839L = i10 + 1;
            bArr[i10] = 125;
        }
        c cVar2 = this.f59781d;
        cVar2.f62832g = null;
        this.f59781d = cVar2.f62828c;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void n(String str) throws IOException {
        m mVar = this.f52471a;
        byte b10 = this.f62846y;
        int i10 = this.f62843U;
        int i11 = this.f62841Q;
        int i12 = 0;
        int i13 = this.f62840M;
        if (mVar != null) {
            int iD = this.f59781d.d(str);
            if (iD == 4) {
                a("Can not write a field name, expecting a value");
                throw null;
            }
            if (iD == 1) {
                this.f52471a.e(this);
            } else {
                this.f52471a.c(this);
            }
            if (this.f62827k) {
                c1(str, false);
                return;
            }
            int length = str.length();
            if (length > i10) {
                c1(str, true);
                return;
            }
            if (this.f62839L >= i13) {
                Q0();
            }
            byte[] bArr = this.f62838H;
            int i14 = this.f62839L;
            this.f62839L = i14 + 1;
            bArr[i14] = b10;
            str.getChars(0, length, this.f62842T, 0);
            if (length <= i11) {
                if (this.f62839L + length > i13) {
                    Q0();
                }
                b1(this.f62842T, 0, length);
            } else {
                d1(this.f62842T, 0, length);
            }
            if (this.f62839L >= i13) {
                Q0();
            }
            byte[] bArr2 = this.f62838H;
            int i15 = this.f62839L;
            this.f62839L = i15 + 1;
            bArr2[i15] = b10;
            return;
        }
        int iD2 = this.f59781d.d(str);
        if (iD2 == 4) {
            a("Can not write a field name, expecting a value");
            throw null;
        }
        if (iD2 == 1) {
            if (this.f62839L >= i13) {
                Q0();
            }
            byte[] bArr3 = this.f62838H;
            int i16 = this.f62839L;
            this.f62839L = i16 + 1;
            bArr3[i16] = 44;
        }
        if (this.f62827k) {
            c1(str, false);
            return;
        }
        int length2 = str.length();
        if (length2 > i10) {
            c1(str, true);
            return;
        }
        if (this.f62839L >= i13) {
            Q0();
        }
        byte[] bArr4 = this.f62838H;
        int i17 = this.f62839L;
        int i18 = i17 + 1;
        this.f62839L = i18;
        bArr4[i17] = b10;
        if (length2 <= i11) {
            if (i18 + length2 > i13) {
                Q0();
            }
            a1(0, length2, str);
        } else {
            do {
                int iMin = Math.min(i11, length2);
                if (this.f62839L + iMin > i13) {
                    Q0();
                }
                a1(i12, iMin, str);
                i12 += iMin;
                length2 -= iMin;
            } while (length2 > 0);
        }
        if (this.f62839L >= i13) {
            Q0();
        }
        byte[] bArr5 = this.f62838H;
        int i19 = this.f62839L;
        this.f62839L = i19 + 1;
        bArr5[i19] = b10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void o(e eVar) throws IOException {
        m mVar = this.f52471a;
        byte b10 = this.f62846y;
        int i10 = this.f62840M;
        if (mVar != null) {
            int iD = this.f59781d.d(eVar.e());
            if (iD == 4) {
                a("Can not write a field name, expecting a value");
                throw null;
            }
            if (iD == 1) {
                this.f52471a.e(this);
            } else {
                this.f52471a.c(this);
            }
            boolean z10 = this.f62827k;
            if (!z10) {
                if (this.f62839L >= i10) {
                    Q0();
                }
                byte[] bArr = this.f62838H;
                int i11 = this.f62839L;
                this.f62839L = i11 + 1;
                bArr[i11] = b10;
            }
            W0(eVar.c());
            if (z10) {
                return;
            }
            if (this.f62839L >= i10) {
                Q0();
            }
            byte[] bArr2 = this.f62838H;
            int i12 = this.f62839L;
            this.f62839L = i12 + 1;
            bArr2[i12] = b10;
            return;
        }
        int iD2 = this.f59781d.d(eVar.e());
        if (iD2 == 4) {
            a("Can not write a field name, expecting a value");
            throw null;
        }
        if (iD2 == 1) {
            if (this.f62839L >= i10) {
                Q0();
            }
            byte[] bArr3 = this.f62838H;
            int i13 = this.f62839L;
            this.f62839L = i13 + 1;
            bArr3[i13] = 44;
        }
        if (this.f62827k) {
            int iA = eVar.a(this.f62839L, this.f62838H);
            if (iA < 0) {
                W0(eVar.c());
                return;
            } else {
                this.f62839L += iA;
                return;
            }
        }
        if (this.f62839L >= i10) {
            Q0();
        }
        byte[] bArr4 = this.f62838H;
        int i14 = this.f62839L;
        int i15 = i14 + 1;
        this.f62839L = i15;
        bArr4[i14] = b10;
        int iA2 = eVar.a(i15, bArr4);
        if (iA2 < 0) {
            W0(eVar.c());
        } else {
            this.f62839L += iA2;
        }
        if (this.f62839L >= i10) {
            Q0();
        }
        byte[] bArr5 = this.f62838H;
        int i16 = this.f62839L;
        this.f62839L = i16 + 1;
        bArr5[i16] = b10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void o0(String str) throws IOException {
        L0("write a string");
        if (str == null) {
            Y0();
            return;
        }
        int length = str.length();
        if (length > this.f62841Q) {
            c1(str, true);
            return;
        }
        int i10 = this.f62839L + length;
        int i11 = this.f62840M;
        if (i10 >= i11) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i12 = this.f62839L;
        this.f62839L = i12 + 1;
        byte b10 = this.f62846y;
        bArr[i12] = b10;
        a1(0, length, str);
        if (this.f62839L >= i11) {
            Q0();
        }
        byte[] bArr2 = this.f62838H;
        int i13 = this.f62839L;
        this.f62839L = i13 + 1;
        bArr2[i13] = b10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void p() throws IOException {
        L0("write a null");
        Y0();
    }

    @Override // com.fasterxml.jackson.core.f
    public final void r(double d10) throws IOException {
        if (this.f59780c || ((Double.isNaN(d10) || Double.isInfinite(d10)) && f.b.QUOTE_NON_NUMERIC_NUMBERS.e(this.f59779b))) {
            o0(String.valueOf(d10));
        } else {
            L0("write a number");
            L(String.valueOf(d10));
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void t(float f10) throws IOException {
        if (this.f59780c || ((Float.isNaN(f10) || Float.isInfinite(f10)) && f.b.QUOTE_NON_NUMERIC_NUMBERS.e(this.f59779b))) {
            o0(String.valueOf(f10));
        } else {
            L0("write a number");
            L(String.valueOf(f10));
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void u(int i10) throws IOException {
        L0("write a number");
        int i11 = this.f62839L + 11;
        int i12 = this.f62840M;
        if (i11 >= i12) {
            Q0();
        }
        if (!this.f59780c) {
            this.f62839L = p205jd.d.g(this.f62838H, i10, this.f62839L);
            return;
        }
        if (this.f62839L + 13 >= i12) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i13 = this.f62839L;
        int i14 = i13 + 1;
        this.f62839L = i14;
        byte b10 = this.f62846y;
        bArr[i13] = b10;
        int iG = p205jd.d.g(bArr, i10, i14);
        byte[] bArr2 = this.f62838H;
        this.f62839L = iG + 1;
        bArr2[iG] = b10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void v(long j10) throws IOException {
        L0("write a number");
        boolean z10 = this.f59780c;
        int i10 = this.f62840M;
        if (!z10) {
            if (this.f62839L + 21 >= i10) {
                Q0();
            }
            this.f62839L = p205jd.d.i(j10, this.f62838H, this.f62839L);
            return;
        }
        if (this.f62839L + 23 >= i10) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i11 = this.f62839L;
        int i12 = i11 + 1;
        this.f62839L = i12;
        byte b10 = this.f62846y;
        bArr[i11] = b10;
        int i13 = p205jd.d.i(j10, bArr, i12);
        byte[] bArr2 = this.f62838H;
        this.f62839L = i13 + 1;
        bArr2[i13] = b10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void v0(e eVar) throws IOException {
        L0("write a string");
        int i10 = this.f62839L;
        int i11 = this.f62840M;
        if (i10 >= i11) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i12 = this.f62839L;
        int i13 = i12 + 1;
        this.f62839L = i13;
        byte b10 = this.f62846y;
        bArr[i12] = b10;
        int iA = eVar.a(i13, bArr);
        if (iA < 0) {
            W0(eVar.c());
        } else {
            this.f62839L += iA;
        }
        if (this.f62839L >= i11) {
            Q0();
        }
        byte[] bArr2 = this.f62838H;
        int i14 = this.f62839L;
        this.f62839L = i14 + 1;
        bArr2[i14] = b10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void w(String str) throws IOException {
        L0("write a number");
        if (this.f59780c) {
            Z0(str);
        } else {
            L(str);
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void x(BigDecimal bigDecimal) throws IOException {
        L0("write a number");
        if (bigDecimal == null) {
            Y0();
        } else if (this.f59780c) {
            Z0(D0(bigDecimal));
        } else {
            L(D0(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void z(BigInteger bigInteger) throws IOException {
        L0("write a number");
        if (bigInteger == null) {
            Y0();
        } else if (this.f59780c) {
            Z0(bigInteger.toString());
        } else {
            L(bigInteger.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void z0(char[] cArr, int i10, int i11) throws IOException {
        L0("write a string");
        int i12 = this.f62839L;
        int i13 = this.f62840M;
        if (i12 >= i13) {
            Q0();
        }
        byte[] bArr = this.f62838H;
        int i14 = this.f62839L;
        int i15 = i14 + 1;
        this.f62839L = i15;
        byte b10 = this.f62846y;
        bArr[i14] = b10;
        if (i11 <= this.f62841Q) {
            if (i15 + i11 > i13) {
                Q0();
            }
            b1(cArr, i10, i11);
        } else {
            d1(cArr, i10, i11);
        }
        if (this.f62839L >= i13) {
            Q0();
        }
        byte[] bArr2 = this.f62838H;
        int i16 = this.f62839L;
        this.f62839L = i16 + 1;
        bArr2[i16] = b10;
    }
}
