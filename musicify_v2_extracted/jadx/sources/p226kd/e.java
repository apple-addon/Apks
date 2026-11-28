package p226kd;

import Bd.f;
import com.fasterxml.jackson.core.m;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import p205jd.a;
import p205jd.d;
import p303od.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final char[] f62847U = (char[]) a.f61092a.clone();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public char[] f62848H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f62849L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f62850M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f62851Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public char[] f62852T;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Writer f62853x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final char f62854y;

    public e(p174i2.a aVar, int i10, p pVar, Writer writer) {
        super(aVar, i10, pVar);
        this.f62854y = '\"';
        this.f62853x = writer;
        if (((char[]) aVar.f59554d) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        p282nd.a aVar2 = (p282nd.a) aVar.f59551a;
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
        this.f62848H = cArr2;
        this.f62851Q = cArr2.length;
    }

    public static int V0(f fVar, byte[] bArr, int i10, int i11, int i12) throws IOException {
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
        boolean z10 = this.f59780c;
        int i10 = this.f62851Q;
        if (!z10) {
            if (this.f62850M + 6 >= i10) {
                S0();
            }
            this.f62850M = d.h(this.f62848H, s10, this.f62850M);
            return;
        }
        if (this.f62850M + 8 >= i10) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i11 = this.f62850M;
        int i12 = i11 + 1;
        this.f62850M = i12;
        char c10 = this.f62854y;
        cArr[i11] = c10;
        int iH = d.h(cArr, s10, i12);
        char[] cArr2 = this.f62848H;
        this.f62850M = iH + 1;
        cArr2[iH] = c10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void G(char c10) throws IOException {
        if (this.f62850M >= this.f62851Q) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i10 = this.f62850M;
        this.f62850M = i10 + 1;
        cArr[i10] = c10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void L(String str) throws IOException {
        int length = str.length();
        int i10 = this.f62850M;
        int i11 = this.f62851Q;
        int i12 = i11 - i10;
        if (i12 == 0) {
            S0();
            i12 = i11 - this.f62850M;
        }
        if (i12 >= length) {
            str.getChars(0, length, this.f62848H, this.f62850M);
            this.f62850M += length;
            return;
        }
        int i13 = this.f62850M;
        int i14 = i11 - i13;
        str.getChars(0, i14, this.f62848H, i13);
        this.f62850M += i14;
        S0();
        int length2 = str.length() - i14;
        while (length2 > i11) {
            int i15 = i14 + i11;
            str.getChars(i14, i15, this.f62848H, 0);
            this.f62849L = 0;
            this.f62850M = i11;
            S0();
            length2 -= i11;
            i14 = i15;
        }
        str.getChars(i14, i14 + length2, this.f62848H, 0);
        this.f62849L = 0;
        this.f62850M = length2;
    }

    @Override // p185id.a
    public final void L0(String str) throws IOException {
        char c10;
        int iE = this.f59781d.e();
        if (this.f52471a != null) {
            O0(iE, str);
            return;
        }
        if (iE == 1) {
            c10 = ',';
        } else {
            if (iE != 2) {
                if (iE != 3) {
                    if (iE != 5) {
                        return;
                    }
                    N0(str);
                    throw null;
                }
                p205jd.e eVar = this.f62826j;
                if (eVar != null) {
                    L(eVar.f61106a);
                    return;
                }
                return;
            }
            c10 = ':';
        }
        if (this.f62850M >= this.f62851Q) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i10 = this.f62850M;
        this.f62850M = i10 + 1;
        cArr[i10] = c10;
    }

    public final char[] Q0() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u', 0, 0, 0, 0};
        this.f62852T = cArr;
        return cArr;
    }

    public final void R0(char c10, int i10) throws IOException {
        int i11;
        int i12 = this.f62851Q;
        if (i10 >= 0) {
            if (this.f62850M + 2 > i12) {
                S0();
            }
            char[] cArr = this.f62848H;
            int i13 = this.f62850M;
            int i14 = i13 + 1;
            this.f62850M = i14;
            cArr[i13] = '\\';
            this.f62850M = i13 + 2;
            cArr[i14] = (char) i10;
            return;
        }
        if (i10 == -2) {
            throw null;
        }
        if (this.f62850M + 5 >= i12) {
            S0();
        }
        int i15 = this.f62850M;
        char[] cArr2 = this.f62848H;
        cArr2[i15] = '\\';
        int i16 = i15 + 2;
        cArr2[i15 + 1] = 'u';
        char[] cArr3 = f62847U;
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
        this.f62850M = i11 + 2;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void S(p205jd.e eVar) throws IOException {
        L(eVar.f61106a);
    }

    public final void S0() throws IOException {
        int i10 = this.f62850M;
        int i11 = this.f62849L;
        int i12 = i10 - i11;
        if (i12 > 0) {
            this.f62849L = 0;
            this.f62850M = 0;
            this.f62853x.write(this.f62848H, i11, i12);
        }
    }

    public final int T0(char[] cArr, int i10, int i11, char c10, int i12) throws IOException {
        int i13;
        Writer writer = this.f62853x;
        if (i12 >= 0) {
            if (i10 > 1 && i10 < i11) {
                int i14 = i10 - 2;
                cArr[i14] = '\\';
                cArr[i10 - 1] = (char) i12;
                return i14;
            }
            char[] cArrQ0 = this.f62852T;
            if (cArrQ0 == null) {
                cArrQ0 = Q0();
            }
            cArrQ0[1] = (char) i12;
            writer.write(cArrQ0, 0, 2);
            return i10;
        }
        if (i12 == -2) {
            throw null;
        }
        char[] cArr2 = f62847U;
        if (i10 <= 5 || i10 >= i11) {
            char[] cArrQ1 = this.f62852T;
            if (cArrQ1 == null) {
                cArrQ1 = Q0();
            }
            this.f62849L = this.f62850M;
            if (c10 <= 255) {
                cArrQ1[6] = cArr2[c10 >> 4];
                cArrQ1[7] = cArr2[c10 & 15];
                writer.write(cArrQ1, 2, 6);
                return i10;
            }
            int i15 = c10 >> '\b';
            cArrQ1[10] = cArr2[(i15 & 255) >> 4];
            cArrQ1[11] = cArr2[i15 & 15];
            cArrQ1[12] = cArr2[(c10 & 255) >> 4];
            cArrQ1[13] = cArr2[c10 & 15];
            writer.write(cArrQ1, 8, 6);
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

    public final void U0(char c10, int i10) throws IOException {
        int i11;
        Writer writer = this.f62853x;
        if (i10 >= 0) {
            int i12 = this.f62850M;
            if (i12 >= 2) {
                int i13 = i12 - 2;
                this.f62849L = i13;
                char[] cArr = this.f62848H;
                cArr[i13] = '\\';
                cArr[i12 - 1] = (char) i10;
                return;
            }
            char[] cArrQ0 = this.f62852T;
            if (cArrQ0 == null) {
                cArrQ0 = Q0();
            }
            this.f62849L = this.f62850M;
            cArrQ0[1] = (char) i10;
            writer.write(cArrQ0, 0, 2);
            return;
        }
        if (i10 == -2) {
            throw null;
        }
        int i14 = this.f62850M;
        char[] cArr2 = f62847U;
        if (i14 < 6) {
            char[] cArrQ1 = this.f62852T;
            if (cArrQ1 == null) {
                cArrQ1 = Q0();
            }
            this.f62849L = this.f62850M;
            if (c10 <= 255) {
                cArrQ1[6] = cArr2[c10 >> 4];
                cArrQ1[7] = cArr2[c10 & 15];
                writer.write(cArrQ1, 2, 6);
                return;
            } else {
                int i15 = c10 >> '\b';
                cArrQ1[10] = cArr2[(i15 & 255) >> 4];
                cArrQ1[11] = cArr2[i15 & 15];
                cArrQ1[12] = cArr2[(c10 & 255) >> 4];
                cArrQ1[13] = cArr2[c10 & 15];
                writer.write(cArrQ1, 8, 6);
                return;
            }
        }
        char[] cArr3 = this.f62848H;
        int i16 = i14 - 6;
        this.f62849L = i16;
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

    public final int W0(com.fasterxml.jackson.core.a aVar, f fVar, byte[] bArr) throws IOException {
        int i10 = this.f62851Q - 6;
        int i11 = 2;
        int i12 = aVar.f52458g >> 2;
        int i13 = -3;
        int i14 = 0;
        int iV0 = 0;
        int i15 = 0;
        while (true) {
            if (i14 > i13) {
                iV0 = V0(fVar, bArr, i14, iV0, bArr.length);
                if (iV0 < 3) {
                    break;
                }
                i13 = iV0 - 3;
                i14 = 0;
            }
            if (this.f62850M > i10) {
                S0();
            }
            int i16 = i14 + 2;
            int i17 = ((bArr[i14 + 1] & 255) | (bArr[i14] << 8)) << 8;
            i14 += 3;
            i15 += 3;
            int iB = aVar.b(this.f62848H, (bArr[i16] & 255) | i17, this.f62850M);
            this.f62850M = iB;
            i12--;
            if (i12 <= 0) {
                char[] cArr = this.f62848H;
                int i18 = iB + 1;
                this.f62850M = i18;
                cArr[iB] = '\\';
                this.f62850M = iB + 2;
                cArr[i18] = 'n';
                i12 = aVar.f52458g >> 2;
            }
        }
        if (iV0 <= 0) {
            return i15;
        }
        if (this.f62850M > i10) {
            S0();
        }
        int i19 = bArr[0] << 16;
        if (1 < iV0) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i11 = 1;
        }
        int i20 = i15 + i11;
        this.f62850M = aVar.d(i19, i11, this.f62850M, this.f62848H);
        return i20;
    }

    public final int X0(com.fasterxml.jackson.core.a aVar, f fVar, byte[] bArr, int i10) throws IOException {
        int iV0;
        int i11 = this.f62851Q - 6;
        int i12 = 2;
        int i13 = aVar.f52458g >> 2;
        int i14 = -3;
        int i15 = 0;
        int iV1 = 0;
        while (i10 > 2) {
            if (i15 > i14) {
                iV1 = V0(fVar, bArr, i15, iV1, i10);
                if (iV1 < 3) {
                    i15 = 0;
                    break;
                }
                i14 = iV1 - 3;
                i15 = 0;
            }
            if (this.f62850M > i11) {
                S0();
            }
            int i16 = i15 + 2;
            int i17 = ((bArr[i15 + 1] & 255) | (bArr[i15] << 8)) << 8;
            i15 += 3;
            i10 -= 3;
            int iB = aVar.b(this.f62848H, (bArr[i16] & 255) | i17, this.f62850M);
            this.f62850M = iB;
            i13--;
            if (i13 <= 0) {
                char[] cArr = this.f62848H;
                int i18 = iB + 1;
                this.f62850M = i18;
                cArr[iB] = '\\';
                this.f62850M = iB + 2;
                cArr[i18] = 'n';
                i13 = aVar.f52458g >> 2;
            }
        }
        if (i10 <= 0 || (iV0 = V0(fVar, bArr, i15, iV1, i10)) <= 0) {
            return i10;
        }
        if (this.f62850M > i11) {
            S0();
        }
        int i19 = bArr[0] << 16;
        if (1 < iV0) {
            i19 |= (bArr[1] & 255) << 8;
        } else {
            i12 = 1;
        }
        this.f62850M = aVar.d(i19, i12, this.f62850M, this.f62848H);
        return i10 - i12;
    }

    public final void Y0() throws IOException {
        if (this.f62850M + 4 >= this.f62851Q) {
            S0();
        }
        int i10 = this.f62850M;
        char[] cArr = this.f62848H;
        cArr[i10] = 'n';
        cArr[i10 + 1] = 'u';
        cArr[i10 + 2] = 'l';
        cArr[i10 + 3] = 'l';
        this.f62850M = i10 + 4;
    }

    public final void Z0(String str) throws IOException {
        int i10 = this.f62850M;
        int i11 = this.f62851Q;
        if (i10 >= i11) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i12 = this.f62850M;
        this.f62850M = i12 + 1;
        char c10 = this.f62854y;
        cArr[i12] = c10;
        L(str);
        if (this.f62850M >= i11) {
            S0();
        }
        char[] cArr2 = this.f62848H;
        int i13 = this.f62850M;
        this.f62850M = i13 + 1;
        cArr2[i13] = c10;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b A[PHI: r16
      0x004b: PHI (r16v3 int) = (r16v0 int), (r16v4 int) binds: [B:18:0x0046, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0068 A[LOOP:2: B:13:0x0039->B:28:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:90:0x004f A[EDGE_INSN: B:90:0x004f->B:22:0x004f BREAK  A[LOOP:2: B:13:0x0039->B:28:0x0068], SYNTHETIC] */
    public final void a1(String str) throws IOException {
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
        Writer writer = this.f62853x;
        int i16 = this.f62851Q;
        if (length <= i16) {
            if (this.f62850M + length > i16) {
                S0();
            }
            str.getChars(0, length, this.f62848H, this.f62850M);
            int i17 = this.f62825h;
            if (i17 == 0) {
                int i18 = this.f62850M + length;
                int[] iArr = this.f62824g;
                int length2 = iArr.length;
                while (this.f62850M < i18) {
                    do {
                        char[] cArr3 = this.f62848H;
                        int i19 = this.f62850M;
                        char c12 = cArr3[i19];
                        if (c12 >= length2 || iArr[c12] == 0) {
                            i10 = i19 + 1;
                            this.f62850M = i10;
                        } else {
                            int i20 = this.f62849L;
                            int i21 = i19 - i20;
                            if (i21 > 0) {
                                writer.write(cArr3, i20, i21);
                            }
                            char[] cArr4 = this.f62848H;
                            int i22 = this.f62850M;
                            this.f62850M = i22 + 1;
                            char c13 = cArr4[i22];
                            U0(c13, iArr[c13]);
                        }
                    } while (i10 < i18);
                    return;
                }
                return;
            }
            int i23 = this.f62850M + length;
            int[] iArr2 = this.f62824g;
            int iMin = Math.min(iArr2.length, i17 + 1);
            while (this.f62850M < i23) {
                do {
                    char[] cArr5 = this.f62848H;
                    int i24 = this.f62850M;
                    char c14 = cArr5[i24];
                    if (c14 < iMin) {
                        i11 = iArr2[c14];
                        if (i11 != 0) {
                            i12 = this.f62849L;
                            i13 = i24 - i12;
                            if (i13 > 0) {
                                writer.write(cArr5, i12, i13);
                            }
                            this.f62850M++;
                            U0(c14, i11);
                        }
                        i14 = i24 + 1;
                        this.f62850M = i14;
                    } else {
                        if (c14 > i17) {
                            i11 = -1;
                            i12 = this.f62849L;
                            i13 = i24 - i12;
                            if (i13 > 0) {
                                writer.write(cArr5, i12, i13);
                            }
                            this.f62850M++;
                            U0(c14, i11);
                        }
                        i14 = i24 + 1;
                        this.f62850M = i14;
                    }
                } while (i14 < i23);
                return;
            }
            return;
        }
        S0();
        int length3 = str.length();
        int i25 = 0;
        while (true) {
            int i26 = i25 + i16 > length3 ? length3 - i25 : i16;
            int i27 = i25 + i26;
            str.getChars(i25, i27, this.f62848H, 0);
            int i28 = this.f62825h;
            if (i28 != 0) {
                int[] iArr3 = this.f62824g;
                int iMin2 = Math.min(iArr3.length, i28 + 1);
                int i29 = 0;
                int iT0 = 0;
                int i30 = 0;
                while (i29 < i26) {
                    while (true) {
                        cArr2 = this.f62848H;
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
                    int i31 = i29 - iT0;
                    if (i31 > 0) {
                        writer.write(cArr2, iT0, i31);
                        if (i29 >= i26) {
                            break;
                        }
                    }
                    int i32 = i29 + 1;
                    int i33 = i15;
                    iT0 = T0(this.f62848H, i32, i26, c11, i33);
                    i29 = i32;
                    i30 = i33;
                }
            } else {
                int[] iArr4 = this.f62824g;
                int length4 = iArr4.length;
                int i34 = 0;
                int iT1 = 0;
                while (i34 < i26) {
                    do {
                        cArr = this.f62848H;
                        c10 = cArr[i34];
                        if (c10 < length4 && iArr4[c10] != 0) {
                            break;
                        } else {
                            i34++;
                        }
                    } while (i34 < i26);
                    int i35 = i34 - iT1;
                    if (i35 > 0) {
                        writer.write(cArr, iT1, i35);
                        if (i34 >= i26) {
                            break;
                        }
                    }
                    int i36 = i34 + 1;
                    iT1 = T0(this.f62848H, i36, i26, c10, iArr4[c10]);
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

    @Override // com.fasterxml.jackson.core.f
    public final void c0(char[] cArr, int i10) throws IOException {
        if (i10 >= 32) {
            S0();
            this.f62853x.write(cArr, 0, i10);
        } else {
            if (i10 > this.f62851Q - this.f62850M) {
                S0();
            }
            System.arraycopy(cArr, 0, this.f62848H, this.f62850M, i10);
            this.f62850M += i10;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f62848H != null && M0(com.fasterxml.jackson.core.f.b.AUTO_CLOSE_JSON_CONTENT)) {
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
        S0();
        this.f62849L = 0;
        this.f62850M = 0;
        p174i2.a aVar = this.f62823f;
        Writer writer = this.f62853x;
        if (writer != null) {
            aVar.getClass();
            if (M0(com.fasterxml.jackson.core.f.b.AUTO_CLOSE_TARGET)) {
                writer.close();
            } else if (M0(com.fasterxml.jackson.core.f.b.FLUSH_PASSED_TO_STREAM)) {
                writer.flush();
            }
        }
        char[] cArr = this.f62848H;
        if (cArr != null) {
            this.f62848H = null;
            char[] cArr2 = (char[]) aVar.f59554d;
            if (cArr != cArr2 && cArr.length < cArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            aVar.f59554d = null;
            ((p282nd.a) aVar.f59551a).f65859b[1] = cArr;
        }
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
        if (this.f62850M >= this.f62851Q) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i10 = this.f62850M;
        this.f62850M = i10 + 1;
        cArr[i10] = '[';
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
        if (this.f62850M >= this.f62851Q) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i10 = this.f62850M;
        this.f62850M = i10 + 1;
        cArr[i10] = '{';
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        S0();
        Writer writer = this.f62853x;
        if (writer == null || !M0(com.fasterxml.jackson.core.f.b.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        writer.flush();
    }

    @Override // com.fasterxml.jackson.core.f
    public final int i(com.fasterxml.jackson.core.a aVar, f fVar, int i10) throws IOException {
        L0("write a binary value");
        int i11 = this.f62850M;
        int i12 = this.f62851Q;
        if (i11 >= i12) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i13 = this.f62850M;
        this.f62850M = i13 + 1;
        char c10 = this.f62854y;
        cArr[i13] = c10;
        p174i2.a aVar2 = this.f62823f;
        if (((byte[]) aVar2.f59553c) != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
        byte[] bArrA = ((p282nd.a) aVar2.f59551a).a(3);
        aVar2.f59553c = bArrA;
        try {
            if (i10 < 0) {
                i10 = W0(aVar, fVar, bArrA);
            } else {
                int iX0 = X0(aVar, fVar, bArrA, i10);
                if (iX0 > 0) {
                    a("Too few bytes available: missing " + iX0 + " bytes (out of " + i10 + ")");
                    throw null;
                }
            }
            aVar2.b(bArrA);
            if (this.f62850M >= i12) {
                S0();
            }
            char[] cArr2 = this.f62848H;
            int i14 = this.f62850M;
            this.f62850M = i14 + 1;
            cArr2[i14] = c10;
            return i10;
        } catch (Throwable th2) {
            aVar2.b(bArrA);
            throw th2;
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void j(com.fasterxml.jackson.core.a aVar, byte[] bArr, int i10, int i11) throws IOException {
        int iB;
        L0("write a binary value");
        int i12 = this.f62850M;
        int i13 = this.f62851Q;
        if (i12 >= i13) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i14 = this.f62850M;
        this.f62850M = i14 + 1;
        char c10 = this.f62854y;
        cArr[i14] = c10;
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
                if (this.f62850M > i17) {
                    S0();
                }
                int i20 = i10 + 2;
                int i21 = ((bArr[i10 + 1] & 255) | (bArr[i10] << 8)) << 8;
                i10 += 3;
                iB = aVar.b(this.f62848H, i21 | (bArr[i20] & 255), this.f62850M);
                this.f62850M = iB;
                i19--;
            } while (i19 > 0);
            char[] cArr2 = this.f62848H;
            int i22 = iB + 1;
            this.f62850M = i22;
            cArr2[iB] = '\\';
            this.f62850M = iB + 2;
            cArr2[i22] = 'n';
            i18 = aVar.f52458g;
        }
        int i23 = i15 - i10;
        if (i23 > 0) {
            if (this.f62850M > i17) {
                S0();
            }
            int i24 = i10 + 1;
            int i25 = bArr[i10] << 16;
            if (i23 == 2) {
                i25 |= (bArr[i24] & 255) << 8;
            }
            this.f62850M = aVar.d(i25, i23, this.f62850M, this.f62848H);
        }
        if (this.f62850M >= i13) {
            S0();
        }
        char[] cArr3 = this.f62848H;
        int i26 = this.f62850M;
        this.f62850M = i26 + 1;
        cArr3[i26] = c10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void k(boolean z10) throws IOException {
        int i10;
        L0("write a boolean value");
        if (this.f62850M + 5 >= this.f62851Q) {
            S0();
        }
        int i11 = this.f62850M;
        char[] cArr = this.f62848H;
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
        this.f62850M = i10 + 1;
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
            if (this.f62850M >= this.f62851Q) {
                S0();
            }
            char[] cArr = this.f62848H;
            int i10 = this.f62850M;
            this.f62850M = i10 + 1;
            cArr[i10] = ']';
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
        if (this.f62850M >= this.f62851Q) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i10 = this.f62850M;
        this.f62850M = i10 + 1;
        cArr[i10] = '{';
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
            if (this.f62850M >= this.f62851Q) {
                S0();
            }
            char[] cArr = this.f62848H;
            int i10 = this.f62850M;
            this.f62850M = i10 + 1;
            cArr[i10] = '}';
        }
        c cVar2 = this.f59781d;
        cVar2.f62832g = null;
        this.f59781d = cVar2.f62828c;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void n(String str) throws IOException {
        int iD = this.f59781d.d(str);
        if (iD == 4) {
            a("Can not write a field name, expecting a value");
            throw null;
        }
        boolean z10 = iD == 1;
        m mVar = this.f52471a;
        char c10 = this.f62854y;
        int i10 = this.f62851Q;
        if (mVar != null) {
            if (z10) {
                mVar.e(this);
            } else {
                mVar.c(this);
            }
            if (this.f62827k) {
                a1(str);
                return;
            }
            if (this.f62850M >= i10) {
                S0();
            }
            char[] cArr = this.f62848H;
            int i11 = this.f62850M;
            this.f62850M = i11 + 1;
            cArr[i11] = c10;
            a1(str);
            if (this.f62850M >= i10) {
                S0();
            }
            char[] cArr2 = this.f62848H;
            int i12 = this.f62850M;
            this.f62850M = i12 + 1;
            cArr2[i12] = c10;
            return;
        }
        if (this.f62850M + 1 >= i10) {
            S0();
        }
        if (z10) {
            char[] cArr3 = this.f62848H;
            int i13 = this.f62850M;
            this.f62850M = i13 + 1;
            cArr3[i13] = ',';
        }
        if (this.f62827k) {
            a1(str);
            return;
        }
        char[] cArr4 = this.f62848H;
        int i14 = this.f62850M;
        this.f62850M = i14 + 1;
        cArr4[i14] = c10;
        a1(str);
        if (this.f62850M >= i10) {
            S0();
        }
        char[] cArr5 = this.f62848H;
        int i15 = this.f62850M;
        this.f62850M = i15 + 1;
        cArr5[i15] = c10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void o(p205jd.e eVar) throws IOException {
        int iD = this.f59781d.d(eVar.e());
        if (iD == 4) {
            a("Can not write a field name, expecting a value");
            throw null;
        }
        boolean z10 = iD == 1;
        m mVar = this.f52471a;
        char c10 = this.f62854y;
        int i10 = this.f62851Q;
        if (mVar != null) {
            if (z10) {
                mVar.e(this);
            } else {
                mVar.c(this);
            }
            char[] cArrB = eVar.b();
            if (this.f62827k) {
                c0(cArrB, cArrB.length);
                return;
            }
            if (this.f62850M >= i10) {
                S0();
            }
            char[] cArr = this.f62848H;
            int i11 = this.f62850M;
            this.f62850M = i11 + 1;
            cArr[i11] = c10;
            c0(cArrB, cArrB.length);
            if (this.f62850M >= i10) {
                S0();
            }
            char[] cArr2 = this.f62848H;
            int i12 = this.f62850M;
            this.f62850M = i12 + 1;
            cArr2[i12] = c10;
            return;
        }
        if (this.f62850M + 1 >= i10) {
            S0();
        }
        if (z10) {
            char[] cArr3 = this.f62848H;
            int i13 = this.f62850M;
            this.f62850M = i13 + 1;
            cArr3[i13] = ',';
        }
        char[] cArrB2 = eVar.b();
        if (this.f62827k) {
            c0(cArrB2, cArrB2.length);
            return;
        }
        char[] cArr4 = this.f62848H;
        int i14 = this.f62850M;
        int i15 = i14 + 1;
        this.f62850M = i15;
        cArr4[i14] = c10;
        int length = cArrB2.length;
        if (i15 + length + 1 < i10) {
            System.arraycopy(cArrB2, 0, cArr4, i15, length);
            int i16 = this.f62850M + length;
            char[] cArr5 = this.f62848H;
            this.f62850M = i16 + 1;
            cArr5[i16] = c10;
            return;
        }
        c0(cArrB2, length);
        if (this.f62850M >= i10) {
            S0();
        }
        char[] cArr6 = this.f62848H;
        int i17 = this.f62850M;
        this.f62850M = i17 + 1;
        cArr6[i17] = c10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void o0(String str) throws IOException {
        L0("write a string");
        if (str == null) {
            Y0();
            return;
        }
        int i10 = this.f62850M;
        int i11 = this.f62851Q;
        if (i10 >= i11) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i12 = this.f62850M;
        this.f62850M = i12 + 1;
        char c10 = this.f62854y;
        cArr[i12] = c10;
        a1(str);
        if (this.f62850M >= i11) {
            S0();
        }
        char[] cArr2 = this.f62848H;
        int i13 = this.f62850M;
        this.f62850M = i13 + 1;
        cArr2[i13] = c10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void p() throws IOException {
        L0("write a null");
        Y0();
    }

    @Override // com.fasterxml.jackson.core.f
    public final void r(double d10) throws IOException {
        if (this.f59780c || (M0(com.fasterxml.jackson.core.f.b.QUOTE_NON_NUMERIC_NUMBERS) && (Double.isNaN(d10) || Double.isInfinite(d10)))) {
            o0(String.valueOf(d10));
        } else {
            L0("write a number");
            L(String.valueOf(d10));
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void t(float f10) throws IOException {
        if (this.f59780c || (M0(com.fasterxml.jackson.core.f.b.QUOTE_NON_NUMERIC_NUMBERS) && (Float.isNaN(f10) || Float.isInfinite(f10)))) {
            o0(String.valueOf(f10));
        } else {
            L0("write a number");
            L(String.valueOf(f10));
        }
    }

    @Override // com.fasterxml.jackson.core.f
    public final void u(int i10) throws IOException {
        L0("write a number");
        boolean z10 = this.f59780c;
        int i11 = this.f62851Q;
        if (!z10) {
            if (this.f62850M + 11 >= i11) {
                S0();
            }
            this.f62850M = d.h(this.f62848H, i10, this.f62850M);
            return;
        }
        if (this.f62850M + 13 >= i11) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i12 = this.f62850M;
        int i13 = i12 + 1;
        this.f62850M = i13;
        char c10 = this.f62854y;
        cArr[i12] = c10;
        int iH = d.h(cArr, i10, i13);
        char[] cArr2 = this.f62848H;
        this.f62850M = iH + 1;
        cArr2[iH] = c10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void v(long j10) throws IOException {
        L0("write a number");
        boolean z10 = this.f59780c;
        int i10 = this.f62851Q;
        if (!z10) {
            if (this.f62850M + 21 >= i10) {
                S0();
            }
            this.f62850M = d.j(j10, this.f62848H, this.f62850M);
            return;
        }
        if (this.f62850M + 23 >= i10) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i11 = this.f62850M;
        int i12 = i11 + 1;
        this.f62850M = i12;
        char c10 = this.f62854y;
        cArr[i11] = c10;
        int iJ = d.j(j10, cArr, i12);
        char[] cArr2 = this.f62848H;
        this.f62850M = iJ + 1;
        cArr2[iJ] = c10;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void v0(p205jd.e eVar) throws IOException {
        L0("write a string");
        int i10 = this.f62850M;
        int i11 = this.f62851Q;
        if (i10 >= i11) {
            S0();
        }
        char[] cArr = this.f62848H;
        int i12 = this.f62850M;
        this.f62850M = i12 + 1;
        char c10 = this.f62854y;
        cArr[i12] = c10;
        char[] cArrB = eVar.b();
        int length = cArrB.length;
        if (length < 32) {
            if (length > i11 - this.f62850M) {
                S0();
            }
            System.arraycopy(cArrB, 0, this.f62848H, this.f62850M, length);
            this.f62850M += length;
        } else {
            S0();
            this.f62853x.write(cArrB, 0, length);
        }
        if (this.f62850M >= i11) {
            S0();
        }
        char[] cArr2 = this.f62848H;
        int i13 = this.f62850M;
        this.f62850M = i13 + 1;
        cArr2[i13] = c10;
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

    /* JADX WARN: Code duplicated, block: B:17:0x0045 A[PHI: r11
      0x0045: PHI (r11v6 int) = (r11v3 int), (r11v7 int) binds: [B:15:0x0041, B:13:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.fasterxml.jackson.core.f
    public final void z0(char[] cArr, int i10, int i11) throws IOException {
        char c10;
        L0("write a string");
        int i12 = this.f62850M;
        int i13 = this.f62851Q;
        if (i12 >= i13) {
            S0();
        }
        char[] cArr2 = this.f62848H;
        int i14 = this.f62850M;
        this.f62850M = i14 + 1;
        char c11 = this.f62854y;
        cArr2[i14] = c11;
        int i15 = this.f62825h;
        Writer writer = this.f62853x;
        int i16 = 32;
        if (i15 != 0) {
            int i17 = i11 + i10;
            int[] iArr = this.f62824g;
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
                    if (this.f62850M + i21 > i13) {
                        S0();
                    }
                    if (i21 > 0) {
                        System.arraycopy(cArr, i19, this.f62848H, this.f62850M, i21);
                        this.f62850M += i21;
                    }
                } else {
                    S0();
                    writer.write(cArr, i19, i21);
                }
                if (i20 >= i17) {
                    break;
                }
                i19 = i20 + 1;
                R0(c10, i18);
                i16 = 32;
            }
        } else {
            int i22 = i11 + i10;
            int[] iArr2 = this.f62824g;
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
                    if (this.f62850M + i25 > i13) {
                        S0();
                    }
                    if (i25 > 0) {
                        System.arraycopy(cArr, i23, this.f62848H, this.f62850M, i25);
                        this.f62850M += i25;
                    }
                } else {
                    S0();
                    writer.write(cArr, i23, i25);
                }
                if (i24 >= i22) {
                    break;
                }
                i23 = i24 + 1;
                char c13 = cArr[i24];
                R0(c13, iArr2[c13]);
            }
        }
        if (this.f62850M >= i13) {
            S0();
        }
        char[] cArr3 = this.f62848H;
        int i26 = this.f62850M;
        this.f62850M = i26 + 1;
        cArr3[i26] = c11;
    }
}
