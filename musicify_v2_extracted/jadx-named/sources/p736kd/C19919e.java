package p736kd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.C16297a;
import com.fasterxml.jackson.core.InterfaceC16309m;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import p035Bd.C0357f;
import p684i2.C19084a;
import p715jd.C19497a;
import p715jd.C19500d;
import p715jd.C19501e;
import p780nd.C20797a;
import p798od.C21198p;

/* JADX INFO: renamed from: kd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19919e extends AbstractC19916b {

    /* JADX INFO: renamed from: U */
    public static final char[] f64463U = (char[]) C19497a.f62681a.clone();

    /* JADX INFO: renamed from: H */
    public char[] f64464H;

    /* JADX INFO: renamed from: L */
    public int f64465L;

    /* JADX INFO: renamed from: M */
    public int f64466M;

    /* JADX INFO: renamed from: Q */
    public final int f64467Q;

    /* JADX INFO: renamed from: T */
    public char[] f64468T;

    /* JADX INFO: renamed from: x */
    public final Writer f64469x;

    /* JADX INFO: renamed from: y */
    public final char f64470y;

    public C19919e(C19084a c19084a, int i10, C21198p c21198p, Writer writer) {
        super(c19084a, i10, c21198p);
        this.f64470y = '\"';
        this.f64469x = writer;
        if (((char[]) c19084a.f61117d) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        C20797a c20797a = (C20797a) c19084a.f61114a;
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
        this.f64464H = cArr2;
        this.f64467Q = cArr2.length;
    }

    /* JADX INFO: renamed from: V0 */
    public static int m26376V0(C0357f c0357f, byte[] bArr, int i10, int i11, int i12) throws IOException {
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
        boolean z10 = this.f61348c;
        int i10 = this.f64467Q;
        if (!z10) {
            if (this.f64466M + 6 >= i10) {
                m26379S0();
            }
            this.f64466M = C19500d.m25866h(this.f64464H, s10, this.f64466M);
            return;
        }
        if (this.f64466M + 8 >= i10) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i11 = this.f64466M;
        int i12 = i11 + 1;
        this.f64466M = i12;
        char c10 = this.f64470y;
        cArr[i11] = c10;
        int iM25866h = C19500d.m25866h(cArr, s10, i12);
        char[] cArr2 = this.f64464H;
        this.f64466M = iM25866h + 1;
        cArr2[iM25866h] = c10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: G */
    public final void mo621G(char c10) throws IOException {
        if (this.f64466M >= this.f64467Q) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i10 = this.f64466M;
        this.f64466M = i10 + 1;
        cArr[i10] = c10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: L */
    public final void mo622L(String str) throws IOException {
        int length = str.length();
        int i10 = this.f64466M;
        int i11 = this.f64467Q;
        int i12 = i11 - i10;
        if (i12 == 0) {
            m26379S0();
            i12 = i11 - this.f64466M;
        }
        if (i12 >= length) {
            str.getChars(0, length, this.f64464H, this.f64466M);
            this.f64466M += length;
            return;
        }
        int i13 = this.f64466M;
        int i14 = i11 - i13;
        str.getChars(0, i14, this.f64464H, i13);
        this.f64466M += i14;
        m26379S0();
        int length2 = str.length() - i14;
        while (length2 > i11) {
            int i15 = i14 + i11;
            str.getChars(i14, i15, this.f64464H, 0);
            this.f64465L = 0;
            this.f64466M = i11;
            m26379S0();
            length2 -= i11;
            i14 = i15;
        }
        str.getChars(i14, i14 + length2, this.f64464H, 0);
        this.f64465L = 0;
        this.f64466M = length2;
    }

    @Override // id.AbstractC19141a
    /* JADX INFO: renamed from: L0 */
    public final void mo25379L0(String str) throws IOException {
        char c10;
        int iM26361e = this.f61349d.m26361e();
        if (this.f53887a != null) {
            m26357O0(iM26361e, str);
            return;
        }
        if (iM26361e == 1) {
            c10 = ',';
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
                    mo622L(c19501e.f62695a);
                    return;
                }
                return;
            }
            c10 = ':';
        }
        if (this.f64466M >= this.f64467Q) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i10 = this.f64466M;
        this.f64466M = i10 + 1;
        cArr[i10] = c10;
    }

    /* JADX INFO: renamed from: Q0 */
    public final char[] m26377Q0() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u', 0, 0, 0, 0};
        this.f64468T = cArr;
        return cArr;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m26378R0(char c10, int i10) throws IOException {
        int i11;
        int i12 = this.f64467Q;
        if (i10 >= 0) {
            if (this.f64466M + 2 > i12) {
                m26379S0();
            }
            char[] cArr = this.f64464H;
            int i13 = this.f64466M;
            int i14 = i13 + 1;
            this.f64466M = i14;
            cArr[i13] = '\\';
            this.f64466M = i13 + 2;
            cArr[i14] = (char) i10;
            return;
        }
        if (i10 == -2) {
            throw null;
        }
        if (this.f64466M + 5 >= i12) {
            m26379S0();
        }
        int i15 = this.f64466M;
        char[] cArr2 = this.f64464H;
        cArr2[i15] = '\\';
        int i16 = i15 + 2;
        cArr2[i15 + 1] = 'u';
        char[] cArr3 = f64463U;
        if (c10 > 255) {
            int i17 = c10 >> '\b';
            int i18 = i15 + 3;
            cArr2[i16] = cArr3[(i17 & 255) >> 4];
            i11 = i15 + 4;
            cArr2[i18] = cArr3[i17 & 15];
            c10 = (char) (c10 & 255);
        } else {
            int i19 = i15 + 3;
            cArr2[i16] = '0';
            i11 = i15 + 4;
            cArr2[i19] = '0';
        }
        cArr2[i11] = cArr3[c10 >> 4];
        cArr2[i11 + 1] = cArr3[c10 & 15];
        this.f64466M = i11 + 2;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: S */
    public final void mo623S(C19501e c19501e) throws IOException {
        mo622L(c19501e.f62695a);
    }

    /* JADX INFO: renamed from: S0 */
    public final void m26379S0() throws IOException {
        int i10 = this.f64466M;
        int i11 = this.f64465L;
        int i12 = i10 - i11;
        if (i12 > 0) {
            this.f64465L = 0;
            this.f64466M = 0;
            this.f64469x.write(this.f64464H, i11, i12);
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final int m26380T0(char[] cArr, int i10, int i11, char c10, int i12) throws IOException {
        int i13;
        Writer writer = this.f64469x;
        if (i12 >= 0) {
            if (i10 > 1 && i10 < i11) {
                int i14 = i10 - 2;
                cArr[i14] = '\\';
                cArr[i10 - 1] = (char) i12;
                return i14;
            }
            char[] cArrM26377Q0 = this.f64468T;
            if (cArrM26377Q0 == null) {
                cArrM26377Q0 = m26377Q0();
            }
            cArrM26377Q0[1] = (char) i12;
            writer.write(cArrM26377Q0, 0, 2);
            return i10;
        }
        if (i12 == -2) {
            throw null;
        }
        char[] cArr2 = f64463U;
        if (i10 <= 5 || i10 >= i11) {
            char[] cArrM26377Q1 = this.f64468T;
            if (cArrM26377Q1 == null) {
                cArrM26377Q1 = m26377Q0();
            }
            this.f64465L = this.f64466M;
            if (c10 <= 255) {
                cArrM26377Q1[6] = cArr2[c10 >> 4];
                cArrM26377Q1[7] = cArr2[c10 & 15];
                writer.write(cArrM26377Q1, 2, 6);
                return i10;
            }
            int i15 = c10 >> '\b';
            cArrM26377Q1[10] = cArr2[(i15 & 255) >> 4];
            cArrM26377Q1[11] = cArr2[i15 & 15];
            cArrM26377Q1[12] = cArr2[(c10 & 255) >> 4];
            cArrM26377Q1[13] = cArr2[c10 & 15];
            writer.write(cArrM26377Q1, 8, 6);
            return i10;
        }
        cArr[i10 - 6] = '\\';
        int i16 = i10 - 4;
        cArr[i10 - 5] = 'u';
        if (c10 > 255) {
            int i17 = c10 >> '\b';
            int i18 = i10 - 3;
            cArr[i16] = cArr2[(i17 & 255) >> 4];
            i13 = i10 - 2;
            cArr[i18] = cArr2[i17 & 15];
            c10 = (char) (c10 & 255);
        } else {
            int i19 = i10 - 3;
            cArr[i16] = '0';
            i13 = i10 - 2;
            cArr[i19] = '0';
        }
        cArr[i13] = cArr2[c10 >> 4];
        cArr[i13 + 1] = cArr2[c10 & 15];
        return i13 - 4;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m26381U0(char c10, int i10) throws IOException {
        int i11;
        Writer writer = this.f64469x;
        if (i10 >= 0) {
            int i12 = this.f64466M;
            if (i12 >= 2) {
                int i13 = i12 - 2;
                this.f64465L = i13;
                char[] cArr = this.f64464H;
                cArr[i13] = '\\';
                cArr[i12 - 1] = (char) i10;
                return;
            }
            char[] cArrM26377Q0 = this.f64468T;
            if (cArrM26377Q0 == null) {
                cArrM26377Q0 = m26377Q0();
            }
            this.f64465L = this.f64466M;
            cArrM26377Q0[1] = (char) i10;
            writer.write(cArrM26377Q0, 0, 2);
            return;
        }
        if (i10 == -2) {
            throw null;
        }
        int i14 = this.f64466M;
        char[] cArr2 = f64463U;
        if (i14 < 6) {
            char[] cArrM26377Q1 = this.f64468T;
            if (cArrM26377Q1 == null) {
                cArrM26377Q1 = m26377Q0();
            }
            this.f64465L = this.f64466M;
            if (c10 <= 255) {
                cArrM26377Q1[6] = cArr2[c10 >> 4];
                cArrM26377Q1[7] = cArr2[c10 & 15];
                writer.write(cArrM26377Q1, 2, 6);
                return;
            } else {
                int i15 = c10 >> '\b';
                cArrM26377Q1[10] = cArr2[(i15 & 255) >> 4];
                cArrM26377Q1[11] = cArr2[i15 & 15];
                cArrM26377Q1[12] = cArr2[(c10 & 255) >> 4];
                cArrM26377Q1[13] = cArr2[c10 & 15];
                writer.write(cArrM26377Q1, 8, 6);
                return;
            }
        }
        char[] cArr3 = this.f64464H;
        int i16 = i14 - 6;
        this.f64465L = i16;
        cArr3[i16] = '\\';
        cArr3[i14 - 5] = 'u';
        if (c10 > 255) {
            int i17 = c10 >> '\b';
            cArr3[i14 - 4] = cArr2[(i17 & 255) >> 4];
            i11 = i14 - 3;
            cArr3[i11] = cArr2[i17 & 15];
            c10 = (char) (c10 & 255);
        } else {
            cArr3[i14 - 4] = '0';
            i11 = i14 - 3;
            cArr3[i11] = '0';
        }
        cArr3[i11 + 1] = cArr2[c10 >> 4];
        cArr3[i11 + 2] = cArr2[c10 & 15];
    }

    /* JADX INFO: renamed from: W0 */
    public final int m26382W0(C16297a c16297a, C0357f c0357f, byte[] bArr) throws IOException {
        int i10 = this.f64467Q - 6;
        int i11 = 2;
        int i12 = c16297a.f53874g >> 2;
        int i13 = -3;
        int i14 = 0;
        int iM26376V0 = 0;
        int i15 = 0;
        while (true) {
            if (i14 > i13) {
                iM26376V0 = m26376V0(c0357f, bArr, i14, iM26376V0, bArr.length);
                if (iM26376V0 < 3) {
                    break;
                }
                i13 = iM26376V0 - 3;
                i14 = 0;
            }
            if (this.f64466M > i10) {
                m26379S0();
            }
            int i16 = i14 + 2;
            int i17 = ((bArr[i14 + 1] & 255) | (bArr[i14] << 8)) << 8;
            i14 += 3;
            i15 += 3;
            int iM20128b = c16297a.m20128b(this.f64464H, (bArr[i16] & 255) | i17, this.f64466M);
            this.f64466M = iM20128b;
            i12--;
            if (i12 <= 0) {
                char[] cArr = this.f64464H;
                int i18 = iM20128b + 1;
                this.f64466M = i18;
                cArr[iM20128b] = '\\';
                this.f64466M = iM20128b + 2;
                cArr[i18] = 'n';
                i12 = c16297a.f53874g >> 2;
            }
        }
        if (iM26376V0 <= 0) {
            return i15;
        }
        if (this.f64466M > i10) {
            m26379S0();
        }
        int i19 = bArr[0] << 16;
        if (1 < iM26376V0) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i11 = 1;
        }
        int i20 = i15 + i11;
        this.f64466M = c16297a.m20130d(i19, i11, this.f64466M, this.f64464H);
        return i20;
    }

    /* JADX INFO: renamed from: X0 */
    public final int m26383X0(C16297a c16297a, C0357f c0357f, byte[] bArr, int i10) throws IOException {
        int iM26376V0;
        int i11 = this.f64467Q - 6;
        int i12 = 2;
        int i13 = c16297a.f53874g >> 2;
        int i14 = -3;
        int i15 = 0;
        int iM26376V1 = 0;
        while (i10 > 2) {
            if (i15 > i14) {
                iM26376V1 = m26376V0(c0357f, bArr, i15, iM26376V1, i10);
                if (iM26376V1 < 3) {
                    i15 = 0;
                    break;
                }
                i14 = iM26376V1 - 3;
                i15 = 0;
            }
            if (this.f64466M > i11) {
                m26379S0();
            }
            int i16 = i15 + 2;
            int i17 = ((bArr[i15 + 1] & 255) | (bArr[i15] << 8)) << 8;
            i15 += 3;
            i10 -= 3;
            int iM20128b = c16297a.m20128b(this.f64464H, (bArr[i16] & 255) | i17, this.f64466M);
            this.f64466M = iM20128b;
            i13--;
            if (i13 <= 0) {
                char[] cArr = this.f64464H;
                int i18 = iM20128b + 1;
                this.f64466M = i18;
                cArr[iM20128b] = '\\';
                this.f64466M = iM20128b + 2;
                cArr[i18] = 'n';
                i13 = c16297a.f53874g >> 2;
            }
        }
        if (i10 <= 0 || (iM26376V0 = m26376V0(c0357f, bArr, i15, iM26376V1, i10)) <= 0) {
            return i10;
        }
        if (this.f64466M > i11) {
            m26379S0();
        }
        int i19 = bArr[0] << 16;
        if (1 < iM26376V0) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i12 = 1;
        }
        this.f64466M = c16297a.m20130d(i19, i12, this.f64466M, this.f64464H);
        return i10 - i12;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m26384Y0() throws IOException {
        if (this.f64466M + 4 >= this.f64467Q) {
            m26379S0();
        }
        int i10 = this.f64466M;
        char[] cArr = this.f64464H;
        cArr[i10] = 'n';
        cArr[i10 + 1] = 'u';
        cArr[i10 + 2] = 'l';
        cArr[i10 + 3] = 'l';
        this.f64466M = i10 + 4;
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m26385Z0(String str) throws IOException {
        int i10 = this.f64466M;
        int i11 = this.f64467Q;
        if (i10 >= i11) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i12 = this.f64466M;
        this.f64466M = i12 + 1;
        char c10 = this.f64470y;
        cArr[i12] = c10;
        mo622L(str);
        if (this.f64466M >= i11) {
            m26379S0();
        }
        char[] cArr2 = this.f64464H;
        int i13 = this.f64466M;
        this.f64466M = i13 + 1;
        cArr2[i13] = c10;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b A[PHI: r16
      0x004b: PHI (r16v3 int) = (r16v0 int), (r16v4 int) binds: [B:18:0x0046, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0068 A[LOOP:2: B:13:0x0039->B:28:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:90:0x004f A[EDGE_INSN: B:90:0x004f->B:22:0x004f BREAK  A[LOOP:2: B:13:0x0039->B:28:0x0068], SYNTHETIC] */
    /* JADX INFO: renamed from: a1 */
    public final void m26386a1(String str) throws IOException {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        char[] cArr;
        char c10;
        char[] cArr2;
        int i15;
        char c11;
        int length = str.length();
        Writer writer = this.f64469x;
        int i16 = this.f64467Q;
        if (length <= i16) {
            if (this.f64466M + length > i16) {
                m26379S0();
            }
            str.getChars(0, length, this.f64464H, this.f64466M);
            int i17 = this.f64441h;
            if (i17 == 0) {
                int i18 = this.f64466M + length;
                int[] iArr = this.f64440g;
                int length2 = iArr.length;
                while (this.f64466M < i18) {
                    do {
                        char[] cArr3 = this.f64464H;
                        int i19 = this.f64466M;
                        char c12 = cArr3[i19];
                        if (c12 >= length2 || iArr[c12] == 0) {
                            i10 = i19 + 1;
                            this.f64466M = i10;
                        } else {
                            int i20 = this.f64465L;
                            int i21 = i19 - i20;
                            if (i21 > 0) {
                                writer.write(cArr3, i20, i21);
                            }
                            char[] cArr4 = this.f64464H;
                            int i22 = this.f64466M;
                            this.f64466M = i22 + 1;
                            char c13 = cArr4[i22];
                            m26381U0(c13, iArr[c13]);
                        }
                    } while (i10 < i18);
                    return;
                }
                return;
            }
            int i23 = this.f64466M + length;
            int[] iArr2 = this.f64440g;
            int iMin = Math.min(iArr2.length, i17 + 1);
            while (this.f64466M < i23) {
                do {
                    char[] cArr5 = this.f64464H;
                    int i24 = this.f64466M;
                    char c14 = cArr5[i24];
                    if (c14 < iMin) {
                        i11 = iArr2[c14];
                        if (i11 != 0) {
                            i12 = this.f64465L;
                            i13 = i24 - i12;
                            if (i13 > 0) {
                                writer.write(cArr5, i12, i13);
                            }
                            this.f64466M++;
                            m26381U0(c14, i11);
                        }
                        i14 = i24 + 1;
                        this.f64466M = i14;
                    } else {
                        if (c14 > i17) {
                            i11 = -1;
                            i12 = this.f64465L;
                            i13 = i24 - i12;
                            if (i13 > 0) {
                                writer.write(cArr5, i12, i13);
                            }
                            this.f64466M++;
                            m26381U0(c14, i11);
                        }
                        i14 = i24 + 1;
                        this.f64466M = i14;
                    }
                } while (i14 < i23);
                return;
            }
            return;
        }
        m26379S0();
        int length3 = str.length();
        int i25 = 0;
        while (true) {
            int i26 = i25 + i16 > length3 ? length3 - i25 : i16;
            int i27 = i25 + i26;
            str.getChars(i25, i27, this.f64464H, 0);
            int i28 = this.f64441h;
            if (i28 != 0) {
                int[] iArr3 = this.f64440g;
                int iMin2 = Math.min(iArr3.length, i28 + 1);
                int i29 = 0;
                int iM26380T0 = 0;
                int i30 = 0;
                while (i29 < i26) {
                    while (true) {
                        cArr2 = this.f64464H;
                        i15 = i30;
                        c11 = cArr2[i29];
                        if (c11 < iMin2) {
                            i15 = iArr3[c11];
                            if (i15 != 0) {
                                break;
                            }
                            i29++;
                            if (i29 >= i26) {
                                break;
                            } else {
                                i30 = i15;
                            }
                        } else {
                            if (c11 > i28) {
                                i15 = -1;
                                break;
                            }
                            i29++;
                            if (i29 >= i26) {
                                break;
                                break;
                            }
                            i30 = i15;
                        }
                    }
                    int i31 = i29 - iM26380T0;
                    if (i31 > 0) {
                        writer.write(cArr2, iM26380T0, i31);
                        if (i29 >= i26) {
                            break;
                        }
                    }
                    int i32 = i29 + 1;
                    int i33 = i15;
                    iM26380T0 = m26380T0(this.f64464H, i32, i26, c11, i33);
                    i29 = i32;
                    i30 = i33;
                }
            } else {
                int[] iArr4 = this.f64440g;
                int length4 = iArr4.length;
                int i34 = 0;
                int iM26380T1 = 0;
                while (i34 < i26) {
                    do {
                        cArr = this.f64464H;
                        c10 = cArr[i34];
                        if (c10 < length4 && iArr4[c10] != 0) {
                            break;
                        } else {
                            i34++;
                        }
                    } while (i34 < i26);
                    int i35 = i34 - iM26380T1;
                    if (i35 > 0) {
                        writer.write(cArr, iM26380T1, i35);
                        if (i34 >= i26) {
                            break;
                        }
                    }
                    int i36 = i34 + 1;
                    iM26380T1 = m26380T0(this.f64464H, i36, i26, c10, iArr4[c10]);
                    i34 = i36;
                }
            }
            if (i27 >= length3) {
                return;
            } else {
                i25 = i27;
            }
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: c0 */
    public final void mo625c0(char[] cArr, int i10) throws IOException {
        if (i10 >= 32) {
            m26379S0();
            this.f64469x.write(cArr, 0, i10);
        } else {
            if (i10 > this.f64467Q - this.f64466M) {
                m26379S0();
            }
            System.arraycopy(cArr, 0, this.f64464H, this.f64466M, i10);
            this.f64466M += i10;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f64464H != null && m25380M0(AbstractC16302f.b.AUTO_CLOSE_JSON_CONTENT)) {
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
        m26379S0();
        this.f64465L = 0;
        this.f64466M = 0;
        C19084a c19084a = this.f64439f;
        Writer writer = this.f64469x;
        if (writer != null) {
            c19084a.getClass();
            if (m25380M0(AbstractC16302f.b.AUTO_CLOSE_TARGET)) {
                writer.close();
            } else if (m25380M0(AbstractC16302f.b.FLUSH_PASSED_TO_STREAM)) {
                writer.flush();
            }
        }
        char[] cArr = this.f64464H;
        if (cArr != null) {
            this.f64464H = null;
            char[] cArr2 = (char[]) c19084a.f61117d;
            if (cArr != cArr2 && cArr.length < cArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            c19084a.f61117d = null;
            ((C20797a) c19084a.f61114a).f67515b[1] = cArr;
        }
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
        if (this.f64466M >= this.f64467Q) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i10 = this.f64466M;
        this.f64466M = i10 + 1;
        cArr[i10] = '[';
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
        if (this.f64466M >= this.f64467Q) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i10 = this.f64466M;
        this.f64466M = i10 + 1;
        cArr[i10] = '{';
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        m26379S0();
        Writer writer = this.f64469x;
        if (writer == null || !m25380M0(AbstractC16302f.b.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        writer.flush();
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: i */
    public final int mo629i(C16297a c16297a, C0357f c0357f, int i10) throws IOException {
        mo25379L0("write a binary value");
        int i11 = this.f64466M;
        int i12 = this.f64467Q;
        if (i11 >= i12) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i13 = this.f64466M;
        this.f64466M = i13 + 1;
        char c10 = this.f64470y;
        cArr[i13] = c10;
        C19084a c19084a = this.f64439f;
        if (((byte[]) c19084a.f61116c) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        byte[] bArrM27376a = ((C20797a) c19084a.f61114a).m27376a(3);
        c19084a.f61116c = bArrM27376a;
        try {
            if (i10 < 0) {
                i10 = m26382W0(c16297a, c0357f, bArrM27376a);
            } else {
                int iM26383X0 = m26383X0(c16297a, c0357f, bArrM27376a, i10);
                if (iM26383X0 > 0) {
                    m20138a("Too few bytes available: missing " + iM26383X0 + " bytes (out of " + i10 + ")");
                    throw null;
                }
            }
            c19084a.m25301b(bArrM27376a);
            if (this.f64466M >= i12) {
                m26379S0();
            }
            char[] cArr2 = this.f64464H;
            int i14 = this.f64466M;
            this.f64466M = i14 + 1;
            cArr2[i14] = c10;
            return i10;
        } catch (Throwable th2) {
            c19084a.m25301b(bArrM27376a);
            throw th2;
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: j */
    public final void mo630j(C16297a c16297a, byte[] bArr, int i10, int i11) throws IOException {
        int iM20128b;
        mo25379L0("write a binary value");
        int i12 = this.f64466M;
        int i13 = this.f64467Q;
        if (i12 >= i13) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i14 = this.f64466M;
        this.f64466M = i14 + 1;
        char c10 = this.f64470y;
        cArr[i14] = c10;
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
                if (this.f64466M > i17) {
                    m26379S0();
                }
                int i20 = i10 + 2;
                int i21 = ((bArr[i10 + 1] & 255) | (bArr[i10] << 8)) << 8;
                i10 += 3;
                iM20128b = c16297a.m20128b(this.f64464H, i21 | (bArr[i20] & 255), this.f64466M);
                this.f64466M = iM20128b;
                i19--;
            } while (i19 > 0);
            char[] cArr2 = this.f64464H;
            int i22 = iM20128b + 1;
            this.f64466M = i22;
            cArr2[iM20128b] = '\\';
            this.f64466M = iM20128b + 2;
            cArr2[i22] = 'n';
            i18 = c16297a.f53874g;
        }
        int i23 = i15 - i10;
        if (i23 > 0) {
            if (this.f64466M > i17) {
                m26379S0();
            }
            int i24 = i10 + 1;
            int i25 = bArr[i10] << 16;
            if (i23 == 2) {
                i25 |= (bArr[i24] & 255) << 8;
            }
            this.f64466M = c16297a.m20130d(i25, i23, this.f64466M, this.f64464H);
        }
        if (this.f64466M >= i13) {
            m26379S0();
        }
        char[] cArr3 = this.f64464H;
        int i26 = this.f64466M;
        this.f64466M = i26 + 1;
        cArr3[i26] = c10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: k */
    public final void mo631k(boolean z10) throws IOException {
        int i10;
        mo25379L0("write a boolean value");
        if (this.f64466M + 5 >= this.f64467Q) {
            m26379S0();
        }
        int i11 = this.f64466M;
        char[] cArr = this.f64464H;
        if (z10) {
            cArr[i11] = 't';
            cArr[i11 + 1] = 'r';
            cArr[i11 + 2] = 'u';
            i10 = i11 + 3;
            cArr[i10] = 'e';
        } else {
            cArr[i11] = 'f';
            cArr[i11 + 1] = 'a';
            cArr[i11 + 2] = 'l';
            cArr[i11 + 3] = 's';
            i10 = i11 + 4;
            cArr[i10] = 'e';
        }
        this.f64466M = i10 + 1;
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
            if (this.f64466M >= this.f64467Q) {
                m26379S0();
            }
            char[] cArr = this.f64464H;
            int i10 = this.f64466M;
            this.f64466M = i10 + 1;
            cArr[i10] = ']';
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
        if (this.f64466M >= this.f64467Q) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i10 = this.f64466M;
        this.f64466M = i10 + 1;
        cArr[i10] = '{';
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
            if (this.f64466M >= this.f64467Q) {
                m26379S0();
            }
            char[] cArr = this.f64464H;
            int i10 = this.f64466M;
            this.f64466M = i10 + 1;
            cArr[i10] = '}';
        }
        C19917c c19917c2 = this.f61349d;
        c19917c2.f64448g = null;
        this.f61349d = c19917c2.f64444c;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: n */
    public final void mo635n(String str) throws IOException {
        int iM26360d = this.f61349d.m26360d(str);
        if (iM26360d == 4) {
            m20138a("Can not write a field name, expecting a value");
            throw null;
        }
        boolean z10 = iM26360d == 1;
        InterfaceC16309m interfaceC16309m = this.f53887a;
        char c10 = this.f64470y;
        int i10 = this.f64467Q;
        if (interfaceC16309m != null) {
            if (z10) {
                interfaceC16309m.mo20150e(this);
            } else {
                interfaceC16309m.mo20148c(this);
            }
            if (this.f64443k) {
                m26386a1(str);
                return;
            }
            if (this.f64466M >= i10) {
                m26379S0();
            }
            char[] cArr = this.f64464H;
            int i11 = this.f64466M;
            this.f64466M = i11 + 1;
            cArr[i11] = c10;
            m26386a1(str);
            if (this.f64466M >= i10) {
                m26379S0();
            }
            char[] cArr2 = this.f64464H;
            int i12 = this.f64466M;
            this.f64466M = i12 + 1;
            cArr2[i12] = c10;
            return;
        }
        if (this.f64466M + 1 >= i10) {
            m26379S0();
        }
        if (z10) {
            char[] cArr3 = this.f64464H;
            int i13 = this.f64466M;
            this.f64466M = i13 + 1;
            cArr3[i13] = ',';
        }
        if (this.f64443k) {
            m26386a1(str);
            return;
        }
        char[] cArr4 = this.f64464H;
        int i14 = this.f64466M;
        this.f64466M = i14 + 1;
        cArr4[i14] = c10;
        m26386a1(str);
        if (this.f64466M >= i10) {
            m26379S0();
        }
        char[] cArr5 = this.f64464H;
        int i15 = this.f64466M;
        this.f64466M = i15 + 1;
        cArr5[i15] = c10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: o */
    public final void mo636o(C19501e c19501e) throws IOException {
        int iM26360d = this.f61349d.m26360d(c19501e.m25873e());
        if (iM26360d == 4) {
            m20138a("Can not write a field name, expecting a value");
            throw null;
        }
        boolean z10 = iM26360d == 1;
        InterfaceC16309m interfaceC16309m = this.f53887a;
        char c10 = this.f64470y;
        int i10 = this.f64467Q;
        if (interfaceC16309m != null) {
            if (z10) {
                interfaceC16309m.mo20150e(this);
            } else {
                interfaceC16309m.mo20148c(this);
            }
            char[] cArrM25870b = c19501e.m25870b();
            if (this.f64443k) {
                mo625c0(cArrM25870b, cArrM25870b.length);
                return;
            }
            if (this.f64466M >= i10) {
                m26379S0();
            }
            char[] cArr = this.f64464H;
            int i11 = this.f64466M;
            this.f64466M = i11 + 1;
            cArr[i11] = c10;
            mo625c0(cArrM25870b, cArrM25870b.length);
            if (this.f64466M >= i10) {
                m26379S0();
            }
            char[] cArr2 = this.f64464H;
            int i12 = this.f64466M;
            this.f64466M = i12 + 1;
            cArr2[i12] = c10;
            return;
        }
        if (this.f64466M + 1 >= i10) {
            m26379S0();
        }
        if (z10) {
            char[] cArr3 = this.f64464H;
            int i13 = this.f64466M;
            this.f64466M = i13 + 1;
            cArr3[i13] = ',';
        }
        char[] cArrM25870b2 = c19501e.m25870b();
        if (this.f64443k) {
            mo625c0(cArrM25870b2, cArrM25870b2.length);
            return;
        }
        char[] cArr4 = this.f64464H;
        int i14 = this.f64466M;
        int i15 = i14 + 1;
        this.f64466M = i15;
        cArr4[i14] = c10;
        int length = cArrM25870b2.length;
        if (i15 + length + 1 < i10) {
            System.arraycopy(cArrM25870b2, 0, cArr4, i15, length);
            int i16 = this.f64466M + length;
            char[] cArr5 = this.f64464H;
            this.f64466M = i16 + 1;
            cArr5[i16] = c10;
            return;
        }
        mo625c0(cArrM25870b2, length);
        if (this.f64466M >= i10) {
            m26379S0();
        }
        char[] cArr6 = this.f64464H;
        int i17 = this.f64466M;
        this.f64466M = i17 + 1;
        cArr6[i17] = c10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: o0 */
    public final void mo637o0(String str) throws IOException {
        mo25379L0("write a string");
        if (str == null) {
            m26384Y0();
            return;
        }
        int i10 = this.f64466M;
        int i11 = this.f64467Q;
        if (i10 >= i11) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i12 = this.f64466M;
        this.f64466M = i12 + 1;
        char c10 = this.f64470y;
        cArr[i12] = c10;
        m26386a1(str);
        if (this.f64466M >= i11) {
            m26379S0();
        }
        char[] cArr2 = this.f64464H;
        int i13 = this.f64466M;
        this.f64466M = i13 + 1;
        cArr2[i13] = c10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: p */
    public final void mo638p() throws IOException {
        mo25379L0("write a null");
        m26384Y0();
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: r */
    public final void mo639r(double d10) throws IOException {
        if (this.f61348c || (m25380M0(AbstractC16302f.b.QUOTE_NON_NUMERIC_NUMBERS) && (Double.isNaN(d10) || Double.isInfinite(d10)))) {
            mo637o0(String.valueOf(d10));
        } else {
            mo25379L0("write a number");
            mo622L(String.valueOf(d10));
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: t */
    public final void mo640t(float f10) throws IOException {
        if (this.f61348c || (m25380M0(AbstractC16302f.b.QUOTE_NON_NUMERIC_NUMBERS) && (Float.isNaN(f10) || Float.isInfinite(f10)))) {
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
        boolean z10 = this.f61348c;
        int i11 = this.f64467Q;
        if (!z10) {
            if (this.f64466M + 11 >= i11) {
                m26379S0();
            }
            this.f64466M = C19500d.m25866h(this.f64464H, i10, this.f64466M);
            return;
        }
        if (this.f64466M + 13 >= i11) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i12 = this.f64466M;
        int i13 = i12 + 1;
        this.f64466M = i13;
        char c10 = this.f64470y;
        cArr[i12] = c10;
        int iM25866h = C19500d.m25866h(cArr, i10, i13);
        char[] cArr2 = this.f64464H;
        this.f64466M = iM25866h + 1;
        cArr2[iM25866h] = c10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: v */
    public final void mo642v(long j10) throws IOException {
        mo25379L0("write a number");
        boolean z10 = this.f61348c;
        int i10 = this.f64467Q;
        if (!z10) {
            if (this.f64466M + 21 >= i10) {
                m26379S0();
            }
            this.f64466M = C19500d.m25868j(j10, this.f64464H, this.f64466M);
            return;
        }
        if (this.f64466M + 23 >= i10) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i11 = this.f64466M;
        int i12 = i11 + 1;
        this.f64466M = i12;
        char c10 = this.f64470y;
        cArr[i11] = c10;
        int iM25868j = C19500d.m25868j(j10, cArr, i12);
        char[] cArr2 = this.f64464H;
        this.f64466M = iM25868j + 1;
        cArr2[iM25868j] = c10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: v0 */
    public final void mo643v0(C19501e c19501e) throws IOException {
        mo25379L0("write a string");
        int i10 = this.f64466M;
        int i11 = this.f64467Q;
        if (i10 >= i11) {
            m26379S0();
        }
        char[] cArr = this.f64464H;
        int i12 = this.f64466M;
        this.f64466M = i12 + 1;
        char c10 = this.f64470y;
        cArr[i12] = c10;
        char[] cArrM25870b = c19501e.m25870b();
        int length = cArrM25870b.length;
        if (length < 32) {
            if (length > i11 - this.f64466M) {
                m26379S0();
            }
            System.arraycopy(cArrM25870b, 0, this.f64464H, this.f64466M, length);
            this.f64466M += length;
        } else {
            m26379S0();
            this.f64469x.write(cArrM25870b, 0, length);
        }
        if (this.f64466M >= i11) {
            m26379S0();
        }
        char[] cArr2 = this.f64464H;
        int i13 = this.f64466M;
        this.f64466M = i13 + 1;
        cArr2[i13] = c10;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: w */
    public final void mo644w(String str) throws IOException {
        mo25379L0("write a number");
        if (this.f61348c) {
            m26385Z0(str);
        } else {
            mo622L(str);
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: x */
    public final void mo645x(BigDecimal bigDecimal) throws IOException {
        mo25379L0("write a number");
        if (bigDecimal == null) {
            m26384Y0();
        } else if (this.f61348c) {
            m26385Z0(m25378D0(bigDecimal));
        } else {
            mo622L(m25378D0(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: z */
    public final void mo646z(BigInteger bigInteger) throws IOException {
        mo25379L0("write a number");
        if (bigInteger == null) {
            m26384Y0();
        } else if (this.f61348c) {
            m26385Z0(bigInteger.toString());
        } else {
            mo622L(bigInteger.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045 A[PHI: r11
      0x0045: PHI (r11v6 int) = (r11v3 int), (r11v7 int) binds: [B:15:0x0041, B:13:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: z0 */
    public final void mo647z0(char[] cArr, int i10, int i11) throws IOException {
        char c10;
        mo25379L0("write a string");
        int i12 = this.f64466M;
        int i13 = this.f64467Q;
        if (i12 >= i13) {
            m26379S0();
        }
        char[] cArr2 = this.f64464H;
        int i14 = this.f64466M;
        this.f64466M = i14 + 1;
        char c11 = this.f64470y;
        cArr2[i14] = c11;
        int i15 = this.f64441h;
        Writer writer = this.f64469x;
        int i16 = 32;
        if (i15 != 0) {
            int i17 = i11 + i10;
            int[] iArr = this.f64440g;
            int iMin = Math.min(iArr.length, i15 + 1);
            int i18 = 0;
            int i19 = i10;
            while (i19 < i17) {
                int i20 = i19;
                do {
                    c10 = cArr[i20];
                    if (c10 < iMin) {
                        i18 = iArr[c10];
                        if (i18 != 0) {
                            break;
                        } else {
                            i20++;
                        }
                    } else {
                        if (c10 > i15) {
                            i18 = -1;
                            break;
                        }
                        i20++;
                    }
                } while (i20 < i17);
                int i21 = i20 - i19;
                if (i21 < i16) {
                    if (this.f64466M + i21 > i13) {
                        m26379S0();
                    }
                    if (i21 > 0) {
                        System.arraycopy(cArr, i19, this.f64464H, this.f64466M, i21);
                        this.f64466M += i21;
                    }
                } else {
                    m26379S0();
                    writer.write(cArr, i19, i21);
                }
                if (i20 >= i17) {
                    break;
                }
                i19 = i20 + 1;
                m26378R0(c10, i18);
                i16 = 32;
            }
        } else {
            int i22 = i11 + i10;
            int[] iArr2 = this.f64440g;
            int length = iArr2.length;
            int i23 = i10;
            while (i23 < i22) {
                int i24 = i23;
                do {
                    char c12 = cArr[i24];
                    if (c12 < length && iArr2[c12] != 0) {
                        break;
                    } else {
                        i24++;
                    }
                } while (i24 < i22);
                int i25 = i24 - i23;
                if (i25 < 32) {
                    if (this.f64466M + i25 > i13) {
                        m26379S0();
                    }
                    if (i25 > 0) {
                        System.arraycopy(cArr, i23, this.f64464H, this.f64466M, i25);
                        this.f64466M += i25;
                    }
                } else {
                    m26379S0();
                    writer.write(cArr, i23, i25);
                }
                if (i24 >= i22) {
                    break;
                }
                i23 = i24 + 1;
                char c13 = cArr[i24];
                m26378R0(c13, iArr2[c13]);
            }
        }
        if (this.f64466M >= i13) {
            m26379S0();
        }
        char[] cArr3 = this.f64464H;
        int i26 = this.f64466M;
        this.f64466M = i26 + 1;
        cArr3[i26] = c11;
    }
}
