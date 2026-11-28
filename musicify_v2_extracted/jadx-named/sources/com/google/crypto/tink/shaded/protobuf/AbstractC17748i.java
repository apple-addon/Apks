package com.google.crypto.tink.shaded.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17748i {

    /* JADX INFO: renamed from: a */
    public int f56922a;

    /* JADX INFO: renamed from: b */
    public final int f56923b = 100;

    /* JADX INFO: renamed from: c */
    public C17750j f56924c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC17748i {

        /* JADX INFO: renamed from: d */
        public final byte[] f56925d;

        /* JADX INFO: renamed from: e */
        public int f56926e;

        /* JADX INFO: renamed from: f */
        public int f56927f;

        /* JADX INFO: renamed from: g */
        public int f56928g;

        /* JADX INFO: renamed from: h */
        public final int f56929h;

        /* JADX INFO: renamed from: i */
        public int f56930i;

        /* JADX INFO: renamed from: j */
        public int f56931j = Log.LOG_LEVEL_OFF;

        public a(byte[] bArr, int i10, int i11, boolean z10) {
            this.f56925d = bArr;
            this.f56926e = i11 + i10;
            this.f56928g = i10;
            this.f56929h = i10;
        }

        /* JADX INFO: renamed from: A */
        public final int m22834A() throws IOException {
            int i10 = this.f56928g;
            if (this.f56926e - i10 < 4) {
                throw C17777z.m23021f();
            }
            this.f56928g = i10 + 4;
            byte[] bArr = this.f56925d;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: B */
        public final long m22835B() throws IOException {
            int i10 = this.f56928g;
            if (this.f56926e - i10 < 8) {
                throw C17777z.m23021f();
            }
            this.f56928g = i10 + 8;
            byte[] bArr = this.f56925d;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        /* JADX INFO: renamed from: C */
        public final int m22836C() throws IOException {
            int i10;
            int i11 = this.f56928g;
            int i12 = this.f56926e;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f56925d;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f56928g = i13;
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
                    this.f56928g = i14;
                    return i10;
                }
            }
            return (int) m22838E();
        }

        /* JADX INFO: renamed from: D */
        public final long m22837D() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f56928g;
            int i11 = this.f56926e;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f56925d;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f56928g = i12;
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
                    this.f56928g = i13;
                    return j10;
                }
            }
            return m22838E();
        }

        /* JADX INFO: renamed from: E */
        public final long m22838E() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.f56928g;
                if (i11 == this.f56926e) {
                    throw C17777z.m23021f();
                }
                this.f56928g = i11 + 1;
                byte b10 = this.f56925d[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw C17777z.m23018c();
        }

        /* JADX INFO: renamed from: F */
        public final void m22839F() {
            int i10 = this.f56926e + this.f56927f;
            this.f56926e = i10;
            int i11 = i10 - this.f56929h;
            int i12 = this.f56931j;
            if (i11 <= i12) {
                this.f56927f = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f56927f = i13;
            this.f56926e = i10 - i13;
        }

        /* JADX INFO: renamed from: G */
        public final void m22840G(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f56926e;
                int i12 = this.f56928g;
                if (i10 <= i11 - i12) {
                    this.f56928g = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C17777z.m23021f();
            }
            throw C17777z.m23019d();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: a */
        public final void mo22810a(int i10) throws C17777z {
            if (this.f56930i != i10) {
                throw new C17777z("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: d */
        public final int mo22811d() {
            return this.f56928g - this.f56929h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: e */
        public final boolean mo22812e() throws IOException {
            return this.f56928g == this.f56926e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: f */
        public final void mo22813f(int i10) {
            this.f56931j = i10;
            m22839F();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: g */
        public final int mo22814g(int i10) throws C17777z {
            if (i10 < 0) {
                throw C17777z.m23019d();
            }
            int iMo22811d = mo22811d() + i10;
            int i11 = this.f56931j;
            if (iMo22811d > i11) {
                throw C17777z.m23021f();
            }
            this.f56931j = iMo22811d;
            m22839F();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: h */
        public final boolean mo22815h() throws IOException {
            return m22837D() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: i */
        public final AbstractC17746h.f mo22816i() throws IOException {
            byte[] bArrCopyOfRange;
            int iM22836C = m22836C();
            byte[] bArr = this.f56925d;
            if (iM22836C > 0) {
                int i10 = this.f56926e;
                int i11 = this.f56928g;
                if (iM22836C <= i10 - i11) {
                    AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArr, i11, iM22836C);
                    this.f56928g += iM22836C;
                    return fVarM22794f;
                }
            }
            if (iM22836C == 0) {
                return AbstractC17746h.f56916b;
            }
            if (iM22836C > 0) {
                int i12 = this.f56926e;
                int i13 = this.f56928g;
                if (iM22836C <= i12 - i13) {
                    int i14 = iM22836C + i13;
                    this.f56928g = i14;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                } else {
                    if (iM22836C <= 0) {
                        throw C17777z.m23021f();
                    }
                    if (iM22836C == 0) {
                        throw C17777z.m23019d();
                    }
                    bArrCopyOfRange = C17776y.f57013b;
                }
            } else {
                if (iM22836C <= 0) {
                    throw C17777z.m23021f();
                }
                if (iM22836C == 0) {
                    throw C17777z.m23019d();
                }
                bArrCopyOfRange = C17776y.f57013b;
            }
            AbstractC17746h.f fVar = AbstractC17746h.f56916b;
            return new AbstractC17746h.f(bArrCopyOfRange);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: j */
        public final double mo22817j() throws IOException {
            return Double.longBitsToDouble(m22835B());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: k */
        public final int mo22818k() throws IOException {
            return m22836C();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: l */
        public final int mo22819l() throws IOException {
            return m22834A();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: m */
        public final long mo22820m() throws IOException {
            return m22835B();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: n */
        public final float mo22821n() throws IOException {
            return Float.intBitsToFloat(m22834A());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: o */
        public final int mo22822o() throws IOException {
            return m22836C();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: p */
        public final long mo22823p() throws IOException {
            return m22837D();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: q */
        public final int mo22824q() throws IOException {
            return m22834A();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: r */
        public final long mo22825r() throws IOException {
            return m22835B();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: s */
        public final int mo22826s() throws IOException {
            return AbstractC17748i.m22808b(m22836C());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: t */
        public final long mo22827t() throws IOException {
            return AbstractC17748i.m22809c(m22837D());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: u */
        public final String mo22828u() throws IOException {
            int iM22836C = m22836C();
            if (iM22836C > 0) {
                int i10 = this.f56926e;
                int i11 = this.f56928g;
                if (iM22836C <= i10 - i11) {
                    String str = new String(this.f56925d, i11, iM22836C, C17776y.f57012a);
                    this.f56928g += iM22836C;
                    return str;
                }
            }
            if (iM22836C == 0) {
                return "";
            }
            if (iM22836C < 0) {
                throw C17777z.m23019d();
            }
            throw C17777z.m23021f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: v */
        public final String mo22829v() throws IOException {
            int iM22836C = m22836C();
            if (iM22836C > 0) {
                int i10 = this.f56926e;
                int i11 = this.f56928g;
                if (iM22836C <= i10 - i11) {
                    String strMo22979a = C17765q0.f56992a.mo22979a(this.f56925d, i11, iM22836C);
                    this.f56928g += iM22836C;
                    return strMo22979a;
                }
            }
            if (iM22836C == 0) {
                return "";
            }
            if (iM22836C <= 0) {
                throw C17777z.m23019d();
            }
            throw C17777z.m23021f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: w */
        public final int mo22830w() throws IOException {
            if (mo22812e()) {
                this.f56930i = 0;
                return 0;
            }
            int iM22836C = m22836C();
            this.f56930i = iM22836C;
            if ((iM22836C >>> 3) != 0) {
                return iM22836C;
            }
            throw new C17777z("Protocol message contained an invalid tag (zero).");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: x */
        public final int mo22831x() throws IOException {
            return m22836C();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: y */
        public final long mo22832y() throws IOException {
            return m22837D();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17748i
        /* JADX INFO: renamed from: z */
        public final boolean mo22833z(int i10) throws IOException {
            int iMo22830w;
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 == 0) {
                int i13 = this.f56926e - this.f56928g;
                byte[] bArr = this.f56925d;
                if (i13 >= 10) {
                    while (i12 < 10) {
                        int i14 = this.f56928g;
                        this.f56928g = i14 + 1;
                        if (bArr[i14] < 0) {
                            i12++;
                        }
                    }
                    throw C17777z.m23018c();
                }
                while (i12 < 10) {
                    int i15 = this.f56928g;
                    if (i15 == this.f56926e) {
                        throw C17777z.m23021f();
                    }
                    this.f56928g = i15 + 1;
                    if (bArr[i15] < 0) {
                        i12++;
                    }
                }
                throw C17777z.m23018c();
                return true;
            }
            if (i11 == 1) {
                m22840G(8);
                return true;
            }
            if (i11 == 2) {
                m22840G(m22836C());
                return true;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C17777z.m23017b();
                }
                m22840G(4);
                return true;
            }
            do {
                iMo22830w = mo22830w();
                if (iMo22830w == 0) {
                    break;
                }
            } while (mo22833z(iMo22830w));
            mo22810a(((i10 >>> 3) << 3) | 4);
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m22808b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    /* JADX INFO: renamed from: c */
    public static long m22809c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo22810a(int i10) throws C17777z;

    /* JADX INFO: renamed from: d */
    public abstract int mo22811d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo22812e() throws IOException;

    /* JADX INFO: renamed from: f */
    public abstract void mo22813f(int i10);

    /* JADX INFO: renamed from: g */
    public abstract int mo22814g(int i10) throws C17777z;

    /* JADX INFO: renamed from: h */
    public abstract boolean mo22815h() throws IOException;

    /* JADX INFO: renamed from: i */
    public abstract AbstractC17746h.f mo22816i() throws IOException;

    /* JADX INFO: renamed from: j */
    public abstract double mo22817j() throws IOException;

    /* JADX INFO: renamed from: k */
    public abstract int mo22818k() throws IOException;

    /* JADX INFO: renamed from: l */
    public abstract int mo22819l() throws IOException;

    /* JADX INFO: renamed from: m */
    public abstract long mo22820m() throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract float mo22821n() throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract int mo22822o() throws IOException;

    /* JADX INFO: renamed from: p */
    public abstract long mo22823p() throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract int mo22824q() throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract long mo22825r() throws IOException;

    /* JADX INFO: renamed from: s */
    public abstract int mo22826s() throws IOException;

    /* JADX INFO: renamed from: t */
    public abstract long mo22827t() throws IOException;

    /* JADX INFO: renamed from: u */
    public abstract String mo22828u() throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract String mo22829v() throws IOException;

    /* JADX INFO: renamed from: w */
    public abstract int mo22830w() throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract int mo22831x() throws IOException;

    /* JADX INFO: renamed from: y */
    public abstract long mo22832y() throws IOException;

    /* JADX INFO: renamed from: z */
    public abstract boolean mo22833z(int i10) throws IOException;
}
