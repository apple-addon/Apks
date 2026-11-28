package p736kd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.C16297a;
import com.fasterxml.jackson.core.InterfaceC16309m;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import p035Bd.C0357f;
import p684i2.C19084a;
import p715jd.C19497a;
import p715jd.C19500d;
import p715jd.C19501e;
import p780nd.C20797a;
import p780nd.C20799c;
import p798od.C21198p;

/* JADX INFO: renamed from: kd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19918d extends AbstractC19916b {

    /* JADX INFO: renamed from: W */
    public static final byte[] f64450W = (byte[]) C19497a.f62682b.clone();

    /* JADX INFO: renamed from: X */
    public static final byte[] f64451X = {110, 117, 108, 108};

    /* JADX INFO: renamed from: Y */
    public static final byte[] f64452Y = {116, 114, 117, 101};

    /* JADX INFO: renamed from: Z */
    public static final byte[] f64453Z = {102, 97, 108, 115, 101};

    /* JADX INFO: renamed from: H */
    public byte[] f64454H;

    /* JADX INFO: renamed from: L */
    public int f64455L;

    /* JADX INFO: renamed from: M */
    public final int f64456M;

    /* JADX INFO: renamed from: Q */
    public final int f64457Q;

    /* JADX INFO: renamed from: T */
    public char[] f64458T;

    /* JADX INFO: renamed from: U */
    public final int f64459U;

    /* JADX INFO: renamed from: V */
    public final boolean f64460V;

    /* JADX INFO: renamed from: x */
    public final C20799c f64461x;

    /* JADX INFO: renamed from: y */
    public final byte f64462y;

    public C19918d(C19084a c19084a, int i10, C21198p c21198p, C20799c c20799c) {
        super(c19084a, i10, c21198p);
        this.f64462y = (byte) 34;
        this.f64461x = c20799c;
        this.f64460V = true;
        if (((byte[]) c19084a.f61115b) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        C20797a c20797a = (C20797a) c19084a.f61114a;
        byte[] bArrM27376a = c20797a.m27376a(1);
        c19084a.f61115b = bArrM27376a;
        this.f64454H = bArrM27376a;
        int length = bArrM27376a.length;
        this.f64456M = length;
        this.f64457Q = length >> 3;
        if (((char[]) c19084a.f61117d) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        int i11 = C20797a.f67513d[1];
        i11 = i11 <= 0 ? 0 : i11;
        char[][] cArr = c20797a.f67515b;
        char[] cArr2 = cArr[1];
        if (cArr2 == null || cArr2.length < i11) {
            cArr2 = new char[i11];
        } else {
            cArr[1] = null;
        }
        c19084a.f61117d = cArr2;
        this.f64458T = cArr2;
        this.f64459U = cArr2.length;
        if (m25380M0(AbstractC16302f.b.ESCAPE_NON_ASCII)) {
            this.f64441h = 127;
        }
    }

    /* JADX INFO: renamed from: T0 */
    public static int m26362T0(C0357f c0357f, byte[] bArr, int i10, int i11, int i12) throws IOException {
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
            if (i15 == 0 || (i13 = c0357f.read(bArr, i14, i15)) < 0) {
                return i14;
            }
            i14 += i13;
        } while (i14 < 3);
        return i14;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: C */
    public final void mo620C(short s10) throws IOException {
        mo25379L0("write a number");
        int i10 = this.f64455L + 6;
        int i11 = this.f64456M;
        if (i10 >= i11) {
            m26363Q0();
        }
        if (!this.f61348c) {
            this.f64455L = C19500d.m25865g(this.f64454H, s10, this.f64455L);
            return;
        }
        if (this.f64455L + 8 >= i11) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i12 = this.f64455L;
        int i13 = i12 + 1;
        this.f64455L = i13;
        byte b10 = this.f64462y;
        bArr[i12] = b10;
        int iM25865g = C19500d.m25865g(bArr, s10, i13);
        byte[] bArr2 = this.f64454H;
        this.f64455L = iM25865g + 1;
        bArr2[iM25865g] = b10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: G */
    public final void mo621G(char c10) throws IOException {
        if (this.f64455L + 3 >= this.f64456M) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        if (c10 <= 127) {
            int i10 = this.f64455L;
            this.f64455L = i10 + 1;
            bArr[i10] = (byte) c10;
        } else {
            if (c10 >= 2048) {
                m26365S0(c10, 0, 0, null);
                return;
            }
            int i11 = this.f64455L;
            int i12 = i11 + 1;
            this.f64455L = i12;
            bArr[i11] = (byte) ((c10 >> 6) | 192);
            this.f64455L = i11 + 2;
            bArr[i12] = (byte) ((c10 & '?') | 128);
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: L */
    public final void mo622L(String str) throws IOException {
        char c10;
        char c11;
        int length = str.length();
        char[] cArr = this.f64458T;
        if (length <= cArr.length) {
            str.getChars(0, length, cArr, 0);
            mo625c0(cArr, length);
            return;
        }
        int length2 = cArr.length;
        if (length <= length2) {
            str.getChars(0, length, cArr, 0);
            mo625c0(cArr, length);
            return;
        }
        int i10 = this.f64456M;
        int iMin = Math.min(length2, (i10 >> 2) + (i10 >> 4));
        int i11 = iMin * 3;
        int i12 = 0;
        while (length > 0) {
            int iMin2 = Math.min(iMin, length);
            str.getChars(i12, i12 + iMin2, cArr, 0);
            if (this.f64455L + i11 > i10) {
                m26363Q0();
            }
            if (iMin2 > 1 && (c11 = cArr[iMin2 - 1]) >= 55296 && c11 <= 56319) {
                iMin2--;
            }
            int iM26365S0 = 0;
            while (iM26365S0 < iMin2) {
                while (true) {
                    c10 = cArr[iM26365S0];
                    if (c10 > 127) {
                        break;
                    }
                    byte[] bArr = this.f64454H;
                    int i13 = this.f64455L;
                    this.f64455L = i13 + 1;
                    bArr[i13] = (byte) c10;
                    iM26365S0++;
                    if (iM26365S0 >= iMin2) {
                        break;
                    }
                }
                iM26365S0++;
                if (c10 < 2048) {
                    byte[] bArr2 = this.f64454H;
                    int i14 = this.f64455L;
                    int i15 = i14 + 1;
                    this.f64455L = i15;
                    bArr2[i14] = (byte) ((c10 >> 6) | 192);
                    this.f64455L = i14 + 2;
                    bArr2[i15] = (byte) ((c10 & '?') | 128);
                } else {
                    iM26365S0 = m26365S0(c10, iM26365S0, iMin2, cArr);
                }
            }
            i12 += iMin2;
            length -= iMin2;
        }
    }

    @Override // id.AbstractC19141a
    /* JADX INFO: renamed from: L0 */
    public final void mo25379L0(String str) throws IOException {
        byte b10;
        int iM26361e = this.f61349d.m26361e();
        if (this.f53887a != null) {
            m26357O0(iM26361e, str);
            return;
        }
        if (iM26361e == 1) {
            b10 = 44;
        } else {
            if (iM26361e != 2) {
                if (iM26361e != 3) {
                    if (iM26361e != 5) {
                        return;
                    }
                    m26356N0(str);
                    throw null;
                }
                C19501e c19501e = this.f64442j;
                if (c19501e != null) {
                    byte[] bArrM25872d = c19501e.m25872d();
                    if (bArrM25872d.length > 0) {
                        m26368W0(bArrM25872d);
                        return;
                    }
                    return;
                }
                return;
            }
            b10 = 58;
        }
        if (this.f64455L >= this.f64456M) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i10 = this.f64455L;
        this.f64455L = i10 + 1;
        bArr[i10] = b10;
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m26363Q0() throws IOException {
        int i10 = this.f64455L;
        if (i10 > 0) {
            this.f64455L = 0;
            this.f64461x.write(this.f64454H, 0, i10);
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final int m26364R0(int i10, int i11) throws IOException {
        byte[] bArr = this.f64454H;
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
        byte[] bArr2 = f64450W;
        bArr[i11 + 2] = bArr2[(i10 >> 12) & 15];
        bArr[i11 + 3] = bArr2[(i10 >> 8) & 15];
        int i14 = i11 + 5;
        bArr[i11 + 4] = bArr2[(i10 >> 4) & 15];
        int i15 = i11 + 6;
        bArr[i14] = bArr2[i10 & 15];
        return i15;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: S */
    public final void mo623S(C19501e c19501e) throws IOException {
        byte[] bArrM25872d = c19501e.m25872d();
        if (bArrM25872d.length > 0) {
            m26368W0(bArrM25872d);
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final int m26365S0(int i10, int i11, int i12, char[] cArr) throws IOException {
        if (i10 < 55296 || i10 > 57343) {
            byte[] bArr = this.f64454H;
            int i13 = this.f64455L;
            int i14 = i13 + 1;
            this.f64455L = i14;
            bArr[i13] = (byte) ((i10 >> 12) | 224);
            int i15 = i13 + 2;
            this.f64455L = i15;
            bArr[i14] = (byte) (((i10 >> 6) & 63) | 128);
            this.f64455L = i13 + 3;
            bArr[i15] = (byte) ((i10 & 63) | 128);
            return i11;
        }
        if (i11 >= i12 || cArr == null) {
            m20138a(String.format("Split surrogate on writeRaw() input (last character): first character 0x%4x", Integer.valueOf(i10)));
            throw null;
        }
        char c10 = cArr[i11];
        if (c10 < 56320 || c10 > 57343) {
            m20138a("Incomplete surrogate pair: first char 0x" + Integer.toHexString(i10) + ", second 0x" + Integer.toHexString(c10));
            throw null;
        }
        int i16 = (c10 - 56320) + ((i10 - 55296) << 10) + C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (this.f64455L + 4 > this.f64456M) {
            m26363Q0();
        }
        byte[] bArr2 = this.f64454H;
        int i17 = this.f64455L;
        int i18 = i17 + 1;
        this.f64455L = i18;
        bArr2[i17] = (byte) ((i16 >> 18) | 240);
        int i19 = i17 + 2;
        this.f64455L = i19;
        bArr2[i18] = (byte) (((i16 >> 12) & 63) | 128);
        int i20 = i17 + 3;
        this.f64455L = i20;
        bArr2[i19] = (byte) (((i16 >> 6) & 63) | 128);
        this.f64455L = i17 + 4;
        bArr2[i20] = (byte) ((i16 & 63) | 128);
        return i11 + 1;
    }

    /* JADX INFO: renamed from: U0 */
    public final int m26366U0(C16297a c16297a, C0357f c0357f, byte[] bArr) throws IOException {
        int i10 = this.f64456M - 6;
        int i11 = 2;
        int i12 = c16297a.f53874g >> 2;
        int i13 = -3;
        int i14 = 0;
        int iM26362T0 = 0;
        int i15 = 0;
        while (true) {
            if (i14 > i13) {
                iM26362T0 = m26362T0(c0357f, bArr, i14, iM26362T0, bArr.length);
                if (iM26362T0 < 3) {
                    break;
                }
                i13 = iM26362T0 - 3;
                i14 = 0;
            }
            if (this.f64455L > i10) {
                m26363Q0();
            }
            int i16 = i14 + 2;
            int i17 = ((bArr[i14 + 1] & 255) | (bArr[i14] << 8)) << 8;
            i14 += 3;
            i15 += 3;
            int iM20127a = c16297a.m20127a(this.f64454H, (bArr[i16] & 255) | i17, this.f64455L);
            this.f64455L = iM20127a;
            i12--;
            if (i12 <= 0) {
                byte[] bArr2 = this.f64454H;
                int i18 = iM20127a + 1;
                this.f64455L = i18;
                bArr2[iM20127a] = 92;
                this.f64455L = iM20127a + 2;
                bArr2[i18] = 110;
                i12 = c16297a.f53874g >> 2;
            }
        }
        if (iM26362T0 <= 0) {
            return i15;
        }
        if (this.f64455L > i10) {
            m26363Q0();
        }
        int i19 = bArr[0] << 16;
        if (1 < iM26362T0) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i11 = 1;
        }
        int i20 = i15 + i11;
        this.f64455L = c16297a.m20129c(i19, i11, this.f64455L, this.f64454H);
        return i20;
    }

    /* JADX INFO: renamed from: V0 */
    public final int m26367V0(C16297a c16297a, C0357f c0357f, byte[] bArr, int i10) throws IOException {
        int iM26362T0;
        int i11 = this.f64456M - 6;
        int i12 = 2;
        int i13 = c16297a.f53874g >> 2;
        int i14 = -3;
        int i15 = 0;
        int iM26362T1 = 0;
        while (i10 > 2) {
            if (i15 > i14) {
                iM26362T1 = m26362T0(c0357f, bArr, i15, iM26362T1, i10);
                if (iM26362T1 < 3) {
                    i15 = 0;
                    break;
                }
                i14 = iM26362T1 - 3;
                i15 = 0;
            }
            if (this.f64455L > i11) {
                m26363Q0();
            }
            int i16 = i15 + 2;
            int i17 = ((bArr[i15 + 1] & 255) | (bArr[i15] << 8)) << 8;
            i15 += 3;
            i10 -= 3;
            int iM20127a = c16297a.m20127a(this.f64454H, (bArr[i16] & 255) | i17, this.f64455L);
            this.f64455L = iM20127a;
            i13--;
            if (i13 <= 0) {
                byte[] bArr2 = this.f64454H;
                int i18 = iM20127a + 1;
                this.f64455L = i18;
                bArr2[iM20127a] = 92;
                this.f64455L = iM20127a + 2;
                bArr2[i18] = 110;
                i13 = c16297a.f53874g >> 2;
            }
        }
        if (i10 <= 0 || (iM26362T0 = m26362T0(c0357f, bArr, i15, iM26362T1, i10)) <= 0) {
            return i10;
        }
        if (this.f64455L > i11) {
            m26363Q0();
        }
        int i19 = bArr[0] << 16;
        if (1 < iM26362T0) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i12 = 1;
        }
        this.f64455L = c16297a.m20129c(i19, i12, this.f64455L, this.f64454H);
        return i10 - i12;
    }

    /* JADX INFO: renamed from: W0 */
    public final void m26368W0(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.f64455L + length > this.f64456M) {
            m26363Q0();
            if (length > 512) {
                this.f64461x.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this.f64454H, this.f64455L, length);
        this.f64455L += length;
    }

    /* JADX INFO: renamed from: X0 */
    public final int m26369X0(int i10, int i11) throws IOException {
        int i12;
        byte[] bArr = this.f64454H;
        bArr[i11] = 92;
        int i13 = i11 + 2;
        bArr[i11 + 1] = 117;
        byte[] bArr2 = f64450W;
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

    /* JADX INFO: renamed from: Y0 */
    public final void m26370Y0() throws IOException {
        if (this.f64455L + 4 >= this.f64456M) {
            m26363Q0();
        }
        System.arraycopy(f64451X, 0, this.f64454H, this.f64455L, 4);
        this.f64455L += 4;
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m26371Z0(String str) throws IOException {
        int i10 = this.f64455L;
        int i11 = this.f64456M;
        if (i10 >= i11) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i12 = this.f64455L;
        this.f64455L = i12 + 1;
        byte b10 = this.f64462y;
        bArr[i12] = b10;
        mo622L(str);
        if (this.f64455L >= i11) {
            m26363Q0();
        }
        byte[] bArr2 = this.f64454H;
        int i13 = this.f64455L;
        this.f64455L = i13 + 1;
        bArr2[i13] = b10;
    }

    /* JADX INFO: renamed from: a1 */
    public final void m26372a1(int i10, int i11, String str) throws IOException {
        char cCharAt;
        int i12 = i11 + i10;
        int i13 = this.f64455L;
        byte[] bArr = this.f64454H;
        int[] iArr = this.f64440g;
        while (i10 < i12 && (cCharAt = str.charAt(i10)) <= 127 && iArr[cCharAt] == 0) {
            bArr[i13] = (byte) cCharAt;
            i10++;
            i13++;
        }
        this.f64455L = i13;
        if (i10 < i12) {
            int i14 = this.f64441h;
            int i15 = this.f64456M;
            if (i14 == 0) {
                if (((i12 - i10) * 6) + i13 > i15) {
                    m26363Q0();
                }
                int iM26364R0 = this.f64455L;
                byte[] bArr2 = this.f64454H;
                int[] iArr2 = this.f64440g;
                while (i10 < i12) {
                    i10++;
                    char cCharAt2 = str.charAt(i10);
                    if (cCharAt2 <= 127) {
                        int i16 = iArr2[cCharAt2];
                        if (i16 == 0) {
                            bArr2[iM26364R0] = (byte) cCharAt2;
                            iM26364R0++;
                        } else if (i16 > 0) {
                            int i17 = iM26364R0 + 1;
                            bArr2[iM26364R0] = 92;
                            iM26364R0 += 2;
                            bArr2[i17] = (byte) i16;
                        } else {
                            iM26364R0 = m26369X0(cCharAt2, iM26364R0);
                        }
                    } else if (cCharAt2 <= 2047) {
                        int i18 = iM26364R0 + 1;
                        bArr2[iM26364R0] = (byte) ((cCharAt2 >> 6) | 192);
                        iM26364R0 += 2;
                        bArr2[i18] = (byte) ((cCharAt2 & '?') | 128);
                    } else {
                        iM26364R0 = m26364R0(cCharAt2, iM26364R0);
                    }
                }
                this.f64455L = iM26364R0;
                return;
            }
            if (((i12 - i10) * 6) + i13 > i15) {
                m26363Q0();
            }
            int iM26364R1 = this.f64455L;
            byte[] bArr3 = this.f64454H;
            int[] iArr3 = this.f64440g;
            int i19 = this.f64441h;
            while (i10 < i12) {
                i10++;
                char cCharAt3 = str.charAt(i10);
                if (cCharAt3 <= 127) {
                    int i20 = iArr3[cCharAt3];
                    if (i20 == 0) {
                        bArr3[iM26364R1] = (byte) cCharAt3;
                        iM26364R1++;
                    } else if (i20 > 0) {
                        int i21 = iM26364R1 + 1;
                        bArr3[iM26364R1] = 92;
                        iM26364R1 += 2;
                        bArr3[i21] = (byte) i20;
                    } else {
                        iM26364R1 = m26369X0(cCharAt3, iM26364R1);
                    }
                } else if (cCharAt3 > i19) {
                    iM26364R1 = m26369X0(cCharAt3, iM26364R1);
                } else if (cCharAt3 <= 2047) {
                    int i22 = iM26364R1 + 1;
                    bArr3[iM26364R1] = (byte) ((cCharAt3 >> 6) | 192);
                    iM26364R1 += 2;
                    bArr3[i22] = (byte) ((cCharAt3 & '?') | 128);
                } else {
                    iM26364R1 = m26364R0(cCharAt3, iM26364R1);
                }
            }
            this.f64455L = iM26364R1;
        }
    }

    /* JADX INFO: renamed from: b1 */
    public final void m26373b1(char[] cArr, int i10, int i11) throws IOException {
        char c10;
        int i12 = i11 + i10;
        int i13 = this.f64455L;
        byte[] bArr = this.f64454H;
        int[] iArr = this.f64440g;
        while (i10 < i12 && (c10 = cArr[i10]) <= 127 && iArr[c10] == 0) {
            bArr[i13] = (byte) c10;
            i10++;
            i13++;
        }
        this.f64455L = i13;
        if (i10 < i12) {
            int i14 = this.f64441h;
            int i15 = this.f64456M;
            if (i14 == 0) {
                if (((i12 - i10) * 6) + i13 > i15) {
                    m26363Q0();
                }
                int iM26364R0 = this.f64455L;
                byte[] bArr2 = this.f64454H;
                int[] iArr2 = this.f64440g;
                while (i10 < i12) {
                    i10++;
                    char c11 = cArr[i10];
                    if (c11 <= 127) {
                        int i16 = iArr2[c11];
                        if (i16 == 0) {
                            bArr2[iM26364R0] = (byte) c11;
                            iM26364R0++;
                        } else if (i16 > 0) {
                            int i17 = iM26364R0 + 1;
                            bArr2[iM26364R0] = 92;
                            iM26364R0 += 2;
                            bArr2[i17] = (byte) i16;
                        } else {
                            iM26364R0 = m26369X0(c11, iM26364R0);
                        }
                    } else if (c11 <= 2047) {
                        int i18 = iM26364R0 + 1;
                        bArr2[iM26364R0] = (byte) ((c11 >> 6) | 192);
                        iM26364R0 += 2;
                        bArr2[i18] = (byte) ((c11 & '?') | 128);
                    } else {
                        iM26364R0 = m26364R0(c11, iM26364R0);
                    }
                }
                this.f64455L = iM26364R0;
                return;
            }
            if (((i12 - i10) * 6) + i13 > i15) {
                m26363Q0();
            }
            int iM26364R1 = this.f64455L;
            byte[] bArr3 = this.f64454H;
            int[] iArr3 = this.f64440g;
            int i19 = this.f64441h;
            while (i10 < i12) {
                i10++;
                char c12 = cArr[i10];
                if (c12 <= 127) {
                    int i20 = iArr3[c12];
                    if (i20 == 0) {
                        bArr3[iM26364R1] = (byte) c12;
                        iM26364R1++;
                    } else if (i20 > 0) {
                        int i21 = iM26364R1 + 1;
                        bArr3[iM26364R1] = 92;
                        iM26364R1 += 2;
                        bArr3[i21] = (byte) i20;
                    } else {
                        iM26364R1 = m26369X0(c12, iM26364R1);
                    }
                } else if (c12 > i19) {
                    iM26364R1 = m26369X0(c12, iM26364R1);
                } else if (c12 <= 2047) {
                    int i22 = iM26364R1 + 1;
                    bArr3[iM26364R1] = (byte) ((c12 >> 6) | 192);
                    iM26364R1 += 2;
                    bArr3[i22] = (byte) ((c12 & '?') | 128);
                } else {
                    iM26364R1 = m26364R0(c12, iM26364R1);
                }
            }
            this.f64455L = iM26364R1;
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: c0 */
    public final void mo625c0(char[] cArr, int i10) throws IOException {
        int i11 = i10 + i10 + i10;
        int i12 = this.f64455L + i11;
        int iM26365S0 = 0;
        int i13 = this.f64456M;
        if (i12 > i13) {
            if (i13 < i11) {
                byte[] bArr = this.f64454H;
                while (iM26365S0 < i10) {
                    do {
                        char c10 = cArr[iM26365S0];
                        if (c10 >= 128) {
                            if (this.f64455L + 3 >= i13) {
                                m26363Q0();
                            }
                            int iM26365S1 = iM26365S0 + 1;
                            char c11 = cArr[iM26365S0];
                            if (c11 < 2048) {
                                int i14 = this.f64455L;
                                int i15 = i14 + 1;
                                this.f64455L = i15;
                                bArr[i14] = (byte) ((c11 >> 6) | 192);
                                this.f64455L = i14 + 2;
                                bArr[i15] = (byte) ((c11 & '?') | 128);
                            } else {
                                iM26365S1 = m26365S0(c11, iM26365S1, i10, cArr);
                            }
                            iM26365S0 = iM26365S1;
                        } else {
                            if (this.f64455L >= i13) {
                                m26363Q0();
                            }
                            int i16 = this.f64455L;
                            this.f64455L = i16 + 1;
                            bArr[i16] = (byte) c10;
                            iM26365S0++;
                        }
                    } while (iM26365S0 < i10);
                    return;
                }
                return;
            }
            m26363Q0();
        }
        while (iM26365S0 < i10) {
            do {
                char c12 = cArr[iM26365S0];
                if (c12 > 127) {
                    iM26365S0++;
                    if (c12 < 2048) {
                        byte[] bArr2 = this.f64454H;
                        int i17 = this.f64455L;
                        int i18 = i17 + 1;
                        this.f64455L = i18;
                        bArr2[i17] = (byte) ((c12 >> 6) | 192);
                        this.f64455L = i17 + 2;
                        bArr2[i18] = (byte) ((c12 & '?') | 128);
                    } else {
                        iM26365S0 = m26365S0(c12, iM26365S0, i10, cArr);
                    }
                } else {
                    byte[] bArr3 = this.f64454H;
                    int i19 = this.f64455L;
                    this.f64455L = i19 + 1;
                    bArr3[i19] = (byte) c12;
                    iM26365S0++;
                }
            } while (iM26365S0 < i10);
            return;
        }
    }

    /* JADX INFO: renamed from: c1 */
    public final void m26374c1(String str, boolean z10) throws IOException {
        byte b10 = this.f64462y;
        int i10 = this.f64456M;
        if (z10) {
            if (this.f64455L >= i10) {
                m26363Q0();
            }
            byte[] bArr = this.f64454H;
            int i11 = this.f64455L;
            this.f64455L = i11 + 1;
            bArr[i11] = b10;
        }
        int length = str.length();
        int i12 = 0;
        while (length > 0) {
            int iMin = Math.min(this.f64457Q, length);
            if (this.f64455L + iMin > i10) {
                m26363Q0();
            }
            m26372a1(i12, iMin, str);
            i12 += iMin;
            length -= iMin;
        }
        if (z10) {
            if (this.f64455L >= i10) {
                m26363Q0();
            }
            byte[] bArr2 = this.f64454H;
            int i13 = this.f64455L;
            this.f64455L = i13 + 1;
            bArr2[i13] = b10;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f64454H != null && m25380M0(AbstractC16302f.b.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                int i10 = this.f61349d.f53891a;
                if (i10 != 1) {
                    if (i10 != 2) {
                        break;
                    } else {
                        mo634m();
                    }
                } else {
                    mo632l();
                }
            }
        }
        m26363Q0();
        this.f64455L = 0;
        C20799c c20799c = this.f64461x;
        C19084a c19084a = this.f64439f;
        if (c20799c != null) {
            c19084a.getClass();
            if (!m25380M0(AbstractC16302f.b.AUTO_CLOSE_TARGET)) {
                m25380M0(AbstractC16302f.b.FLUSH_PASSED_TO_STREAM);
            }
        }
        byte[] bArr = this.f64454H;
        if (bArr != null && this.f64460V) {
            this.f64454H = null;
            byte[] bArr2 = (byte[]) c19084a.f61115b;
            if (bArr != bArr2 && bArr.length < bArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            c19084a.f61115b = null;
            ((C20797a) c19084a.f61114a).f67514a[1] = bArr;
        }
        char[] cArr = this.f64458T;
        if (cArr != null) {
            this.f64458T = null;
            char[] cArr2 = (char[]) c19084a.f61117d;
            if (cArr != cArr2 && cArr.length < cArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            c19084a.f61117d = null;
            ((C20797a) c19084a.f61114a).f67515b[1] = cArr;
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final void m26375d1(char[] cArr, int i10, int i11) throws IOException {
        do {
            int iMin = Math.min(this.f64457Q, i11);
            if (this.f64455L + iMin > this.f64456M) {
                m26363Q0();
            }
            m26373b1(cArr, i10, iMin);
            i10 += iMin;
            i11 -= iMin;
        } while (i11 > 0);
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: e0 */
    public final void mo627e0() throws IOException {
        mo25379L0("start an array");
        C19917c c19917c = this.f61349d;
        C19917c c19917c2 = c19917c.f64446e;
        if (c19917c2 == null) {
            C19915a c19915a = c19917c.f64445d;
            c19917c2 = new C19917c(1, c19917c, c19915a != null ? new C19915a(c19915a.f64434a) : null);
            c19917c.f64446e = c19917c2;
        } else {
            c19917c2.f53891a = 1;
            c19917c2.f53892b = -1;
            c19917c2.f64447f = null;
            c19917c2.f64449h = false;
            c19917c2.f64448g = null;
            C19915a c19915a2 = c19917c2.f64445d;
            if (c19915a2 != null) {
                c19915a2.f64435b = null;
                c19915a2.f64436c = null;
                c19915a2.f64437d = null;
            }
        }
        this.f61349d = c19917c2;
        InterfaceC16309m interfaceC16309m = this.f53887a;
        if (interfaceC16309m != null) {
            interfaceC16309m.mo20154i(this);
            return;
        }
        if (this.f64455L >= this.f64456M) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i10 = this.f64455L;
        this.f64455L = i10 + 1;
        bArr[i10] = 91;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: f0 */
    public final void mo628f0() throws IOException {
        mo25379L0("start an object");
        this.f61349d = this.f61349d.m26359c();
        InterfaceC16309m interfaceC16309m = this.f53887a;
        if (interfaceC16309m != null) {
            interfaceC16309m.mo20149d(this);
            return;
        }
        if (this.f64455L >= this.f64456M) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i10 = this.f64455L;
        this.f64455L = i10 + 1;
        bArr[i10] = 123;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        m26363Q0();
        if (this.f64461x != null) {
            m25380M0(AbstractC16302f.b.FLUSH_PASSED_TO_STREAM);
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: i */
    public final int mo629i(C16297a c16297a, C0357f c0357f, int i10) throws IOException {
        mo25379L0("write a binary value");
        int i11 = this.f64455L;
        int i12 = this.f64456M;
        if (i11 >= i12) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i13 = this.f64455L;
        this.f64455L = i13 + 1;
        byte b10 = this.f64462y;
        bArr[i13] = b10;
        C19084a c19084a = this.f64439f;
        if (((byte[]) c19084a.f61116c) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        byte[] bArrM27376a = ((C20797a) c19084a.f61114a).m27376a(3);
        c19084a.f61116c = bArrM27376a;
        try {
            if (i10 < 0) {
                i10 = m26366U0(c16297a, c0357f, bArrM27376a);
            } else {
                int iM26367V0 = m26367V0(c16297a, c0357f, bArrM27376a, i10);
                if (iM26367V0 > 0) {
                    m20138a("Too few bytes available: missing " + iM26367V0 + " bytes (out of " + i10 + ")");
                    throw null;
                }
            }
            c19084a.m25301b(bArrM27376a);
            if (this.f64455L >= i12) {
                m26363Q0();
            }
            byte[] bArr2 = this.f64454H;
            int i14 = this.f64455L;
            this.f64455L = i14 + 1;
            bArr2[i14] = b10;
            return i10;
        } catch (Throwable th2) {
            c19084a.m25301b(bArrM27376a);
            throw th2;
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: j */
    public final void mo630j(C16297a c16297a, byte[] bArr, int i10, int i11) throws IOException {
        int iM20127a;
        mo25379L0("write a binary value");
        int i12 = this.f64455L;
        int i13 = this.f64456M;
        if (i12 >= i13) {
            m26363Q0();
        }
        byte[] bArr2 = this.f64454H;
        int i14 = this.f64455L;
        this.f64455L = i14 + 1;
        byte b10 = this.f64462y;
        bArr2[i14] = b10;
        int i15 = i11 + i10;
        int i16 = i15 - 3;
        int i17 = i13 - 6;
        int i18 = c16297a.f53874g;
        loop0: while (true) {
            int i19 = i18 >> 2;
            do {
                if (i10 > i16) {
                    break loop0;
                }
                if (this.f64455L > i17) {
                    m26363Q0();
                }
                int i20 = i10 + 2;
                int i21 = ((bArr[i10 + 1] & 255) | (bArr[i10] << 8)) << 8;
                i10 += 3;
                iM20127a = c16297a.m20127a(this.f64454H, i21 | (bArr[i20] & 255), this.f64455L);
                this.f64455L = iM20127a;
                i19--;
            } while (i19 > 0);
            byte[] bArr3 = this.f64454H;
            int i22 = iM20127a + 1;
            this.f64455L = i22;
            bArr3[iM20127a] = 92;
            this.f64455L = iM20127a + 2;
            bArr3[i22] = 110;
            i18 = c16297a.f53874g;
        }
        int i23 = i15 - i10;
        if (i23 > 0) {
            if (this.f64455L > i17) {
                m26363Q0();
            }
            int i24 = i10 + 1;
            int i25 = bArr[i10] << 16;
            if (i23 == 2) {
                i25 |= (bArr[i24] & 255) << 8;
            }
            this.f64455L = c16297a.m20129c(i25, i23, this.f64455L, this.f64454H);
        }
        if (this.f64455L >= i13) {
            m26363Q0();
        }
        byte[] bArr4 = this.f64454H;
        int i26 = this.f64455L;
        this.f64455L = i26 + 1;
        bArr4[i26] = b10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: k */
    public final void mo631k(boolean z10) throws IOException {
        mo25379L0("write a boolean value");
        if (this.f64455L + 5 >= this.f64456M) {
            m26363Q0();
        }
        byte[] bArr = z10 ? f64452Y : f64453Z;
        int length = bArr.length;
        System.arraycopy(bArr, 0, this.f64454H, this.f64455L, length);
        this.f64455L += length;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: l */
    public final void mo632l() throws IOException {
        C19917c c19917c = this.f61349d;
        if (!(c19917c.f53891a == 1)) {
            m20138a("Current context not Array but ".concat(c19917c.m20145b()));
            throw null;
        }
        InterfaceC16309m interfaceC16309m = this.f53887a;
        if (interfaceC16309m != null) {
            interfaceC16309m.mo20153h(this, c19917c.f53892b + 1);
        } else {
            if (this.f64455L >= this.f64456M) {
                m26363Q0();
            }
            byte[] bArr = this.f64454H;
            int i10 = this.f64455L;
            this.f64455L = i10 + 1;
            bArr[i10] = 93;
        }
        C19917c c19917c2 = this.f61349d;
        c19917c2.f64448g = null;
        this.f61349d = c19917c2.f64444c;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: l0 */
    public final void mo633l0(Object obj) throws IOException {
        mo25379L0("start an object");
        C19917c c19917cM26359c = this.f61349d.m26359c();
        this.f61349d = c19917cM26359c;
        if (obj != null) {
            c19917cM26359c.f64448g = obj;
        }
        InterfaceC16309m interfaceC16309m = this.f53887a;
        if (interfaceC16309m != null) {
            interfaceC16309m.mo20149d(this);
            return;
        }
        if (this.f64455L >= this.f64456M) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i10 = this.f64455L;
        this.f64455L = i10 + 1;
        bArr[i10] = 123;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: m */
    public final void mo634m() throws IOException {
        C19917c c19917c = this.f61349d;
        if (!(c19917c.f53891a == 2)) {
            m20138a("Current context not Object but ".concat(c19917c.m20145b()));
            throw null;
        }
        InterfaceC16309m interfaceC16309m = this.f53887a;
        if (interfaceC16309m != null) {
            interfaceC16309m.mo20151f(this, c19917c.f53892b + 1);
        } else {
            if (this.f64455L >= this.f64456M) {
                m26363Q0();
            }
            byte[] bArr = this.f64454H;
            int i10 = this.f64455L;
            this.f64455L = i10 + 1;
            bArr[i10] = 125;
        }
        C19917c c19917c2 = this.f61349d;
        c19917c2.f64448g = null;
        this.f61349d = c19917c2.f64444c;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: n */
    public final void mo635n(String str) throws IOException {
        InterfaceC16309m interfaceC16309m = this.f53887a;
        byte b10 = this.f64462y;
        int i10 = this.f64459U;
        int i11 = this.f64457Q;
        int i12 = 0;
        int i13 = this.f64456M;
        if (interfaceC16309m != null) {
            int iM26360d = this.f61349d.m26360d(str);
            if (iM26360d == 4) {
                m20138a("Can not write a field name, expecting a value");
                throw null;
            }
            if (iM26360d == 1) {
                this.f53887a.mo20150e(this);
            } else {
                this.f53887a.mo20148c(this);
            }
            if (this.f64443k) {
                m26374c1(str, false);
                return;
            }
            int length = str.length();
            if (length > i10) {
                m26374c1(str, true);
                return;
            }
            if (this.f64455L >= i13) {
                m26363Q0();
            }
            byte[] bArr = this.f64454H;
            int i14 = this.f64455L;
            this.f64455L = i14 + 1;
            bArr[i14] = b10;
            str.getChars(0, length, this.f64458T, 0);
            if (length <= i11) {
                if (this.f64455L + length > i13) {
                    m26363Q0();
                }
                m26373b1(this.f64458T, 0, length);
            } else {
                m26375d1(this.f64458T, 0, length);
            }
            if (this.f64455L >= i13) {
                m26363Q0();
            }
            byte[] bArr2 = this.f64454H;
            int i15 = this.f64455L;
            this.f64455L = i15 + 1;
            bArr2[i15] = b10;
            return;
        }
        int iM26360d2 = this.f61349d.m26360d(str);
        if (iM26360d2 == 4) {
            m20138a("Can not write a field name, expecting a value");
            throw null;
        }
        if (iM26360d2 == 1) {
            if (this.f64455L >= i13) {
                m26363Q0();
            }
            byte[] bArr3 = this.f64454H;
            int i16 = this.f64455L;
            this.f64455L = i16 + 1;
            bArr3[i16] = 44;
        }
        if (this.f64443k) {
            m26374c1(str, false);
            return;
        }
        int length2 = str.length();
        if (length2 > i10) {
            m26374c1(str, true);
            return;
        }
        if (this.f64455L >= i13) {
            m26363Q0();
        }
        byte[] bArr4 = this.f64454H;
        int i17 = this.f64455L;
        int i18 = i17 + 1;
        this.f64455L = i18;
        bArr4[i17] = b10;
        if (length2 <= i11) {
            if (i18 + length2 > i13) {
                m26363Q0();
            }
            m26372a1(0, length2, str);
        } else {
            do {
                int iMin = Math.min(i11, length2);
                if (this.f64455L + iMin > i13) {
                    m26363Q0();
                }
                m26372a1(i12, iMin, str);
                i12 += iMin;
                length2 -= iMin;
            } while (length2 > 0);
        }
        if (this.f64455L >= i13) {
            m26363Q0();
        }
        byte[] bArr5 = this.f64454H;
        int i19 = this.f64455L;
        this.f64455L = i19 + 1;
        bArr5[i19] = b10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: o */
    public final void mo636o(C19501e c19501e) throws IOException {
        InterfaceC16309m interfaceC16309m = this.f53887a;
        byte b10 = this.f64462y;
        int i10 = this.f64456M;
        if (interfaceC16309m != null) {
            int iM26360d = this.f61349d.m26360d(c19501e.m25873e());
            if (iM26360d == 4) {
                m20138a("Can not write a field name, expecting a value");
                throw null;
            }
            if (iM26360d == 1) {
                this.f53887a.mo20150e(this);
            } else {
                this.f53887a.mo20148c(this);
            }
            boolean z10 = this.f64443k;
            if (!z10) {
                if (this.f64455L >= i10) {
                    m26363Q0();
                }
                byte[] bArr = this.f64454H;
                int i11 = this.f64455L;
                this.f64455L = i11 + 1;
                bArr[i11] = b10;
            }
            m26368W0(c19501e.m25871c());
            if (z10) {
                return;
            }
            if (this.f64455L >= i10) {
                m26363Q0();
            }
            byte[] bArr2 = this.f64454H;
            int i12 = this.f64455L;
            this.f64455L = i12 + 1;
            bArr2[i12] = b10;
            return;
        }
        int iM26360d2 = this.f61349d.m26360d(c19501e.m25873e());
        if (iM26360d2 == 4) {
            m20138a("Can not write a field name, expecting a value");
            throw null;
        }
        if (iM26360d2 == 1) {
            if (this.f64455L >= i10) {
                m26363Q0();
            }
            byte[] bArr3 = this.f64454H;
            int i13 = this.f64455L;
            this.f64455L = i13 + 1;
            bArr3[i13] = 44;
        }
        if (this.f64443k) {
            int iM25869a = c19501e.m25869a(this.f64455L, this.f64454H);
            if (iM25869a < 0) {
                m26368W0(c19501e.m25871c());
                return;
            } else {
                this.f64455L += iM25869a;
                return;
            }
        }
        if (this.f64455L >= i10) {
            m26363Q0();
        }
        byte[] bArr4 = this.f64454H;
        int i14 = this.f64455L;
        int i15 = i14 + 1;
        this.f64455L = i15;
        bArr4[i14] = b10;
        int iM25869a2 = c19501e.m25869a(i15, bArr4);
        if (iM25869a2 < 0) {
            m26368W0(c19501e.m25871c());
        } else {
            this.f64455L += iM25869a2;
        }
        if (this.f64455L >= i10) {
            m26363Q0();
        }
        byte[] bArr5 = this.f64454H;
        int i16 = this.f64455L;
        this.f64455L = i16 + 1;
        bArr5[i16] = b10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: o0 */
    public final void mo637o0(String str) throws IOException {
        mo25379L0("write a string");
        if (str == null) {
            m26370Y0();
            return;
        }
        int length = str.length();
        if (length > this.f64457Q) {
            m26374c1(str, true);
            return;
        }
        int i10 = this.f64455L + length;
        int i11 = this.f64456M;
        if (i10 >= i11) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i12 = this.f64455L;
        this.f64455L = i12 + 1;
        byte b10 = this.f64462y;
        bArr[i12] = b10;
        m26372a1(0, length, str);
        if (this.f64455L >= i11) {
            m26363Q0();
        }
        byte[] bArr2 = this.f64454H;
        int i13 = this.f64455L;
        this.f64455L = i13 + 1;
        bArr2[i13] = b10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: p */
    public final void mo638p() throws IOException {
        mo25379L0("write a null");
        m26370Y0();
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: r */
    public final void mo639r(double d10) throws IOException {
        if (this.f61348c || ((Double.isNaN(d10) || Double.isInfinite(d10)) && AbstractC16302f.b.QUOTE_NON_NUMERIC_NUMBERS.m20141e(this.f61347b))) {
            mo637o0(String.valueOf(d10));
        } else {
            mo25379L0("write a number");
            mo622L(String.valueOf(d10));
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: t */
    public final void mo640t(float f10) throws IOException {
        if (this.f61348c || ((Float.isNaN(f10) || Float.isInfinite(f10)) && AbstractC16302f.b.QUOTE_NON_NUMERIC_NUMBERS.m20141e(this.f61347b))) {
            mo637o0(String.valueOf(f10));
        } else {
            mo25379L0("write a number");
            mo622L(String.valueOf(f10));
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: u */
    public final void mo641u(int i10) throws IOException {
        mo25379L0("write a number");
        int i11 = this.f64455L + 11;
        int i12 = this.f64456M;
        if (i11 >= i12) {
            m26363Q0();
        }
        if (!this.f61348c) {
            this.f64455L = C19500d.m25865g(this.f64454H, i10, this.f64455L);
            return;
        }
        if (this.f64455L + 13 >= i12) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i13 = this.f64455L;
        int i14 = i13 + 1;
        this.f64455L = i14;
        byte b10 = this.f64462y;
        bArr[i13] = b10;
        int iM25865g = C19500d.m25865g(bArr, i10, i14);
        byte[] bArr2 = this.f64454H;
        this.f64455L = iM25865g + 1;
        bArr2[iM25865g] = b10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: v */
    public final void mo642v(long j10) throws IOException {
        mo25379L0("write a number");
        boolean z10 = this.f61348c;
        int i10 = this.f64456M;
        if (!z10) {
            if (this.f64455L + 21 >= i10) {
                m26363Q0();
            }
            this.f64455L = C19500d.m25867i(j10, this.f64454H, this.f64455L);
            return;
        }
        if (this.f64455L + 23 >= i10) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i11 = this.f64455L;
        int i12 = i11 + 1;
        this.f64455L = i12;
        byte b10 = this.f64462y;
        bArr[i11] = b10;
        int iM25867i = C19500d.m25867i(j10, bArr, i12);
        byte[] bArr2 = this.f64454H;
        this.f64455L = iM25867i + 1;
        bArr2[iM25867i] = b10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: v0 */
    public final void mo643v0(C19501e c19501e) throws IOException {
        mo25379L0("write a string");
        int i10 = this.f64455L;
        int i11 = this.f64456M;
        if (i10 >= i11) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i12 = this.f64455L;
        int i13 = i12 + 1;
        this.f64455L = i13;
        byte b10 = this.f64462y;
        bArr[i12] = b10;
        int iM25869a = c19501e.m25869a(i13, bArr);
        if (iM25869a < 0) {
            m26368W0(c19501e.m25871c());
        } else {
            this.f64455L += iM25869a;
        }
        if (this.f64455L >= i11) {
            m26363Q0();
        }
        byte[] bArr2 = this.f64454H;
        int i14 = this.f64455L;
        this.f64455L = i14 + 1;
        bArr2[i14] = b10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: w */
    public final void mo644w(String str) throws IOException {
        mo25379L0("write a number");
        if (this.f61348c) {
            m26371Z0(str);
        } else {
            mo622L(str);
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: x */
    public final void mo645x(BigDecimal bigDecimal) throws IOException {
        mo25379L0("write a number");
        if (bigDecimal == null) {
            m26370Y0();
        } else if (this.f61348c) {
            m26371Z0(m25378D0(bigDecimal));
        } else {
            mo622L(m25378D0(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: z */
    public final void mo646z(BigInteger bigInteger) throws IOException {
        mo25379L0("write a number");
        if (bigInteger == null) {
            m26370Y0();
        } else if (this.f61348c) {
            m26371Z0(bigInteger.toString());
        } else {
            mo622L(bigInteger.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: z0 */
    public final void mo647z0(char[] cArr, int i10, int i11) throws IOException {
        mo25379L0("write a string");
        int i12 = this.f64455L;
        int i13 = this.f64456M;
        if (i12 >= i13) {
            m26363Q0();
        }
        byte[] bArr = this.f64454H;
        int i14 = this.f64455L;
        int i15 = i14 + 1;
        this.f64455L = i15;
        byte b10 = this.f64462y;
        bArr[i14] = b10;
        if (i11 <= this.f64457Q) {
            if (i15 + i11 > i13) {
                m26363Q0();
            }
            m26373b1(cArr, i10, i11);
        } else {
            m26375d1(cArr, i10, i11);
        }
        if (this.f64455L >= i13) {
            m26363Q0();
        }
        byte[] bArr2 = this.f64454H;
        int i16 = this.f64455L;
        this.f64455L = i16 + 1;
        bArr2[i16] = b10;
    }
}
