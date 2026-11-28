package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4858i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55449b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C4859j f55450c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4858i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f55451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f55452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f55453f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f55454g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f55455h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f55456i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f55457j = Log.LOG_LEVEL_OFF;

        public a(byte[] bArr, int i10, int i11, boolean z10) {
            this.f55451d = bArr;
            this.f55452e = i11 + i10;
            this.f55454g = i10;
            this.f55455h = i10;
        }

        public final int A() throws IOException {
            int i10 = this.f55454g;
            if (this.f55452e - i10 < 4) {
                throw C4874z.f();
            }
            this.f55454g = i10 + 4;
            byte[] bArr = this.f55451d;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long B() throws IOException {
            int i10 = this.f55454g;
            if (this.f55452e - i10 < 8) {
                throw C4874z.f();
            }
            this.f55454g = i10 + 8;
            byte[] bArr = this.f55451d;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        public final int C() throws IOException {
            int i10;
            int i11 = this.f55454g;
            int i12 = this.f55452e;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f55451d;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f55454g = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f55454g = i14;
                    return i10;
                }
            }
            return (int) E();
        }

        public final long D() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f55454g;
            int i11 = this.f55452e;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f55451d;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f55454g = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                j13 = (-2080896) ^ i18;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    i17 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i17]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i17 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i19 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i19;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j13 = j11 ^ j16;
                                }
                                j10 = j12 ^ j15;
                            }
                            i13 = i17;
                            j10 = j13;
                        }
                    }
                    this.f55454g = i13;
                    return j10;
                }
            }
            return E();
        }

        public final long E() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.f55454g;
                if (i11 == this.f55452e) {
                    throw C4874z.f();
                }
                this.f55454g = i11 + 1;
                byte b10 = this.f55451d[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw C4874z.c();
        }

        public final void F() {
            int i10 = this.f55452e + this.f55453f;
            this.f55452e = i10;
            int i11 = i10 - this.f55455h;
            int i12 = this.f55457j;
            if (i11 <= i12) {
                this.f55453f = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f55453f = i13;
            this.f55452e = i10 - i13;
        }

        public final void G(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f55452e;
                int i12 = this.f55454g;
                if (i10 <= i11 - i12) {
                    this.f55454g = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C4874z.f();
            }
            throw C4874z.d();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final void a(int i10) throws C4874z {
            if (this.f55456i != i10) {
                throw new C4874z("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int d() {
            return this.f55454g - this.f55455h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final boolean e() throws IOException {
            return this.f55454g == this.f55452e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final void f(int i10) {
            this.f55457j = i10;
            F();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int g(int i10) throws C4874z {
            if (i10 < 0) {
                throw C4874z.d();
            }
            int iD = d() + i10;
            int i11 = this.f55457j;
            if (iD > i11) {
                throw C4874z.f();
            }
            this.f55457j = iD;
            F();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final boolean h() throws IOException {
            return D() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final AbstractC4857h.f i() throws IOException {
            byte[] bArrCopyOfRange;
            int iC = C();
            byte[] bArr = this.f55451d;
            if (iC > 0) {
                int i10 = this.f55452e;
                int i11 = this.f55454g;
                if (iC <= i10 - i11) {
                    AbstractC4857h.f fVarF = AbstractC4857h.f(bArr, i11, iC);
                    this.f55454g += iC;
                    return fVarF;
                }
            }
            if (iC == 0) {
                return AbstractC4857h.f55442b;
            }
            if (iC > 0) {
                int i12 = this.f55452e;
                int i13 = this.f55454g;
                if (iC <= i12 - i13) {
                    int i14 = iC + i13;
                    this.f55454g = i14;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                } else {
                    if (iC <= 0) {
                        throw C4874z.f();
                    }
                    if (iC == 0) {
                        throw C4874z.d();
                    }
                    bArrCopyOfRange = C4873y.f55539b;
                }
            } else {
                if (iC <= 0) {
                    throw C4874z.f();
                }
                if (iC == 0) {
                    throw C4874z.d();
                }
                bArrCopyOfRange = C4873y.f55539b;
            }
            AbstractC4857h.f fVar = AbstractC4857h.f55442b;
            return new AbstractC4857h.f(bArrCopyOfRange);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final double j() throws IOException {
            return Double.longBitsToDouble(B());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int k() throws IOException {
            return C();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int l() throws IOException {
            return A();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final long m() throws IOException {
            return B();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final float n() throws IOException {
            return Float.intBitsToFloat(A());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int o() throws IOException {
            return C();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final long p() throws IOException {
            return D();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int q() throws IOException {
            return A();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final long r() throws IOException {
            return B();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int s() throws IOException {
            return AbstractC4858i.b(C());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final long t() throws IOException {
            return AbstractC4858i.c(D());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final String u() throws IOException {
            int iC = C();
            if (iC > 0) {
                int i10 = this.f55452e;
                int i11 = this.f55454g;
                if (iC <= i10 - i11) {
                    String str = new String(this.f55451d, i11, iC, C4873y.f55538a);
                    this.f55454g += iC;
                    return str;
                }
            }
            if (iC == 0) {
                return "";
            }
            if (iC < 0) {
                throw C4874z.d();
            }
            throw C4874z.f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final String v() throws IOException {
            int iC = C();
            if (iC > 0) {
                int i10 = this.f55452e;
                int i11 = this.f55454g;
                if (iC <= i10 - i11) {
                    String strA = q0.f55518a.a(this.f55451d, i11, iC);
                    this.f55454g += iC;
                    return strA;
                }
            }
            if (iC == 0) {
                return "";
            }
            if (iC <= 0) {
                throw C4874z.d();
            }
            throw C4874z.f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int w() throws IOException {
            if (e()) {
                this.f55456i = 0;
                return 0;
            }
            int iC = C();
            this.f55456i = iC;
            if ((iC >>> 3) != 0) {
                return iC;
            }
            throw new C4874z("Protocol message contained an invalid tag (zero).");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final int x() throws IOException {
            return C();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final long y() throws IOException {
            return D();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4858i
        public final boolean z(int i10) throws IOException {
            int iW;
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 == 0) {
                int i13 = this.f55452e - this.f55454g;
                byte[] bArr = this.f55451d;
                if (i13 >= 10) {
                    while (i12 < 10) {
                        int i14 = this.f55454g;
                        this.f55454g = i14 + 1;
                        if (bArr[i14] < 0) {
                            i12++;
                        }
                    }
                    throw C4874z.c();
                }
                while (i12 < 10) {
                    int i15 = this.f55454g;
                    if (i15 == this.f55452e) {
                        throw C4874z.f();
                    }
                    this.f55454g = i15 + 1;
                    if (bArr[i15] < 0) {
                        i12++;
                    }
                }
                throw C4874z.c();
                return true;
            }
            if (i11 == 1) {
                G(8);
                return true;
            }
            if (i11 == 2) {
                G(C());
                return true;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C4874z.b();
                }
                G(4);
                return true;
            }
            do {
                iW = w();
                if (iW == 0) {
                    break;
                }
            } while (z(iW));
            a(((i10 >>> 3) << 3) | 4);
            return true;
        }
    }

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public abstract void a(int i10) throws C4874z;

    public abstract int d();

    public abstract boolean e() throws IOException;

    public abstract void f(int i10);

    public abstract int g(int i10) throws C4874z;

    public abstract boolean h() throws IOException;

    public abstract AbstractC4857h.f i() throws IOException;

    public abstract double j() throws IOException;

    public abstract int k() throws IOException;

    public abstract int l() throws IOException;

    public abstract long m() throws IOException;

    public abstract float n() throws IOException;

    public abstract int o() throws IOException;

    public abstract long p() throws IOException;

    public abstract int q() throws IOException;

    public abstract long r() throws IOException;

    public abstract int s() throws IOException;

    public abstract long t() throws IOException;

    public abstract String u() throws IOException;

    public abstract String v() throws IOException;

    public abstract int w() throws IOException;

    public abstract int x() throws IOException;

    public abstract long y() throws IOException;

    public abstract boolean z(int i10) throws IOException;
}
