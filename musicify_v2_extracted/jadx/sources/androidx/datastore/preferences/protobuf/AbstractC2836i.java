package androidx.datastore.preferences.protobuf;

import J3.C1358q;
import com.google.android.exoplayer2.util.Log;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2836i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30674b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30675c = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2837j f30676d;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2836i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f30677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30679g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f30680h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f30681i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30682j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30683k = Log.LOG_LEVEL_OFF;

        public a(byte[] bArr, int i10, int i11, boolean z10) {
            this.f30677e = bArr;
            this.f30678f = i11 + i10;
            this.f30680h = i10;
            this.f30681i = i10;
        }

        public final long A() throws IOException {
            int i10 = this.f30680h;
            if (this.f30678f - i10 < 8) {
                throw C2852z.e();
            }
            this.f30680h = i10 + 8;
            byte[] bArr = this.f30677e;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        public final int B() throws IOException {
            int i10;
            int i11 = this.f30680h;
            int i12 = this.f30678f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f30677e;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f30680h = i13;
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
                    this.f30680h = i14;
                    return i10;
                }
            }
            return (int) D();
        }

        public final long C() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f30680h;
            int i11 = this.f30678f;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f30677e;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f30680h = i12;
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
                    this.f30680h = i13;
                    return j10;
                }
            }
            return D();
        }

        public final long D() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.f30680h;
                if (i11 == this.f30678f) {
                    throw C2852z.e();
                }
                this.f30680h = i11 + 1;
                byte b10 = this.f30677e[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw C2852z.c();
        }

        public final void E() {
            int i10 = this.f30678f + this.f30679g;
            this.f30678f = i10;
            int i11 = i10 - this.f30681i;
            int i12 = this.f30683k;
            if (i11 <= i12) {
                this.f30679g = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f30679g = i13;
            this.f30678f = i10 - i13;
        }

        public final void F(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f30678f;
                int i12 = this.f30680h;
                if (i10 <= i11 - i12) {
                    this.f30680h = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C2852z.e();
            }
            throw C2852z.d();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final void a(int i10) throws C2852z {
            if (this.f30682j != i10) {
                throw new C2852z("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int b() {
            return this.f30680h - this.f30681i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean c() throws IOException {
            return this.f30680h == this.f30678f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final void d(int i10) {
            this.f30683k = i10;
            E();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int e(int i10) throws C2852z {
            if (i10 < 0) {
                throw C2852z.d();
            }
            int iB = b() + i10;
            if (iB < 0) {
                throw new C2852z("Failed to parse the message.");
            }
            int i11 = this.f30683k;
            if (iB > i11) {
                throw C2852z.e();
            }
            this.f30683k = iB;
            E();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean f() throws IOException {
            return C() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final AbstractC2835h.f g() throws IOException {
            byte[] bArrCopyOfRange;
            int iB = B();
            byte[] bArr = this.f30677e;
            if (iB > 0) {
                int i10 = this.f30678f;
                int i11 = this.f30680h;
                if (iB <= i10 - i11) {
                    AbstractC2835h.f fVarF = AbstractC2835h.f(bArr, i11, iB);
                    this.f30680h += iB;
                    return fVarF;
                }
            }
            if (iB == 0) {
                return AbstractC2835h.f30667b;
            }
            if (iB > 0) {
                int i12 = this.f30678f;
                int i13 = this.f30680h;
                if (iB <= i12 - i13) {
                    int i14 = iB + i13;
                    this.f30680h = i14;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                } else {
                    if (iB <= 0) {
                        throw C2852z.e();
                    }
                    if (iB == 0) {
                        throw C2852z.d();
                    }
                    bArrCopyOfRange = C2851y.f30769b;
                }
            } else {
                if (iB <= 0) {
                    throw C2852z.e();
                }
                if (iB == 0) {
                    throw C2852z.d();
                }
                bArrCopyOfRange = C2851y.f30769b;
            }
            AbstractC2835h.f fVar = AbstractC2835h.f30667b;
            return new AbstractC2835h.f(bArrCopyOfRange);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final double h() throws IOException {
            return Double.longBitsToDouble(A());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int i() throws IOException {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int j() throws IOException {
            return z();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long k() throws IOException {
            return A();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final float l() throws IOException {
            return Float.intBitsToFloat(z());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int m() throws IOException {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long n() throws IOException {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int o() throws IOException {
            return z();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long p() throws IOException {
            return A();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int q() throws IOException {
            int iB = B();
            return (-(iB & 1)) ^ (iB >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long r() throws IOException {
            long jC = C();
            return (-(jC & 1)) ^ (jC >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final String s() throws IOException {
            int iB = B();
            if (iB > 0) {
                int i10 = this.f30678f;
                int i11 = this.f30680h;
                if (iB <= i10 - i11) {
                    String str = new String(this.f30677e, i11, iB, C2851y.f30768a);
                    this.f30680h += iB;
                    return str;
                }
            }
            if (iB == 0) {
                return "";
            }
            if (iB < 0) {
                throw C2852z.d();
            }
            throw C2852z.e();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final String t() throws IOException {
            int iB = B();
            if (iB > 0) {
                int i10 = this.f30678f;
                int i11 = this.f30680h;
                if (iB <= i10 - i11) {
                    String strA = p0.f30748a.a(this.f30677e, i11, iB);
                    this.f30680h += iB;
                    return strA;
                }
            }
            if (iB == 0) {
                return "";
            }
            if (iB <= 0) {
                throw C2852z.d();
            }
            throw C2852z.e();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int u() throws IOException {
            if (c()) {
                this.f30682j = 0;
                return 0;
            }
            int iB = B();
            this.f30682j = iB;
            if ((iB >>> 3) != 0) {
                return iB;
            }
            throw new C2852z("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int v() throws IOException {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long w() throws IOException {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean x(int i10) throws IOException {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    F(8);
                    return true;
                }
                if (i11 == 2) {
                    F(B());
                    return true;
                }
                if (i11 == 3) {
                    y();
                    a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C2852z.b();
                }
                F(4);
                return true;
            }
            int i13 = this.f30678f - this.f30680h;
            byte[] bArr = this.f30677e;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f30680h;
                    this.f30680h = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw C2852z.c();
            }
            while (i12 < 10) {
                int i15 = this.f30680h;
                if (i15 == this.f30678f) {
                    throw C2852z.e();
                }
                this.f30680h = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw C2852z.c();
            return true;
        }

        public final int z() throws IOException {
            int i10 = this.f30680h;
            if (this.f30678f - i10 < 4) {
                throw C2852z.e();
            }
            this.f30680h = i10 + 4;
            byte[] bArr = this.f30677e;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC2836i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final FileInputStream f30684e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f30685f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30686g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f30687h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f30688i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30689j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30690k;
        public int l = Log.LOG_LEVEL_OFF;

        public b(FileInputStream fileInputStream) {
            Charset charset = C2851y.f30768a;
            this.f30684e = fileInputStream;
            this.f30685f = new byte[4096];
            this.f30686g = 0;
            this.f30688i = 0;
            this.f30690k = 0;
        }

        public final byte[] A(int i10) throws IOException {
            if (i10 == 0) {
                return C2851y.f30769b;
            }
            if (i10 < 0) {
                throw C2852z.d();
            }
            int i11 = this.f30690k;
            int i12 = this.f30688i;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f30675c > 0) {
                throw new C2852z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            int i14 = this.l;
            if (i13 > i14) {
                J((i14 - i11) - i12);
                throw C2852z.e();
            }
            int i15 = this.f30686g - i12;
            int i16 = i10 - i15;
            FileInputStream fileInputStream = this.f30684e;
            if (i16 >= 4096) {
                try {
                    if (i16 > fileInputStream.available()) {
                        return null;
                    }
                } catch (C2852z e10) {
                    e10.f30770a = true;
                    throw e10;
                }
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f30685f, this.f30688i, bArr, 0, i15);
            this.f30690k += this.f30686g;
            this.f30688i = 0;
            this.f30686g = 0;
            while (i15 < i10) {
                try {
                    int i17 = fileInputStream.read(bArr, i15, i10 - i15);
                    if (i17 == -1) {
                        throw C2852z.e();
                    }
                    this.f30690k += i17;
                    i15 += i17;
                } catch (C2852z e11) {
                    e11.f30770a = true;
                    throw e11;
                }
            }
            return bArr;
        }

        public final ArrayList B(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f30684e.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw C2852z.e();
                    }
                    this.f30690k += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public final int C() throws IOException {
            int i10 = this.f30688i;
            if (this.f30686g - i10 < 4) {
                I(4);
                i10 = this.f30688i;
            }
            this.f30688i = i10 + 4;
            byte[] bArr = this.f30685f;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long D() throws IOException {
            int i10 = this.f30688i;
            if (this.f30686g - i10 < 8) {
                I(8);
                i10 = this.f30688i;
            }
            this.f30688i = i10 + 8;
            byte[] bArr = this.f30685f;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        public final int E() throws IOException {
            int i10;
            int i11 = this.f30688i;
            int i12 = this.f30686g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f30685f;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f30688i = i13;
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
                    this.f30688i = i14;
                    return i10;
                }
            }
            return (int) G();
        }

        public final long F() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f30688i;
            int i11 = this.f30686g;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f30685f;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f30688i = i12;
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
                    this.f30688i = i13;
                    return j10;
                }
            }
            return G();
        }

        public final long G() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                if (this.f30688i == this.f30686g) {
                    I(1);
                }
                int i11 = this.f30688i;
                this.f30688i = i11 + 1;
                byte b10 = this.f30685f[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw C2852z.c();
        }

        public final void H() {
            int i10 = this.f30686g + this.f30687h;
            this.f30686g = i10;
            int i11 = this.f30690k + i10;
            int i12 = this.l;
            if (i11 <= i12) {
                this.f30687h = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f30687h = i13;
            this.f30686g = i10 - i13;
        }

        public final void I(int i10) throws IOException {
            if (K(i10)) {
                return;
            }
            if (i10 <= (this.f30675c - this.f30690k) - this.f30688i) {
                throw C2852z.e();
            }
            throw new C2852z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }

        public final void J(int i10) throws IOException {
            int i11 = this.f30686g;
            int i12 = this.f30688i;
            int i13 = i11 - i12;
            if (i10 <= i13 && i10 >= 0) {
                this.f30688i = i12 + i10;
                return;
            }
            FileInputStream fileInputStream = this.f30684e;
            if (i10 < 0) {
                throw C2852z.d();
            }
            int i14 = this.f30690k;
            int i15 = i14 + i12;
            int i16 = i15 + i10;
            int i17 = this.l;
            if (i16 > i17) {
                J((i17 - i14) - i12);
                throw C2852z.e();
            }
            this.f30690k = i15;
            this.f30686g = 0;
            this.f30688i = 0;
            while (i13 < i10) {
                long j10 = i10 - i13;
                try {
                    try {
                        long jSkip = fileInputStream.skip(j10);
                        if (jSkip < 0 || jSkip > j10) {
                            throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                        }
                        if (jSkip == 0) {
                            break;
                        } else {
                            i13 += (int) jSkip;
                        }
                    } catch (C2852z e10) {
                        e10.f30770a = true;
                        throw e10;
                    }
                } catch (Throwable th2) {
                    this.f30690k += i13;
                    H();
                    throw th2;
                }
            }
            this.f30690k += i13;
            H();
            if (i13 >= i10) {
                return;
            }
            int i18 = this.f30686g;
            int i19 = i18 - this.f30688i;
            this.f30688i = i18;
            I(1);
            while (true) {
                int i20 = i10 - i19;
                int i21 = this.f30686g;
                if (i20 <= i21) {
                    this.f30688i = i20;
                    return;
                } else {
                    i19 += i21;
                    this.f30688i = i21;
                    I(1);
                }
            }
        }

        public final boolean K(int i10) throws IOException {
            int i11 = this.f30688i;
            int i12 = i11 + i10;
            int i13 = this.f30686g;
            if (i12 <= i13) {
                throw new IllegalStateException(C1358q.d(i10, "refillBuffer() called when ", " bytes were already available in buffer"));
            }
            int i14 = this.f30690k;
            int i15 = this.f30675c;
            if (i10 <= (i15 - i14) - i11 && i14 + i11 + i10 <= this.l) {
                byte[] bArr = this.f30685f;
                if (i11 > 0) {
                    if (i13 > i11) {
                        System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                    }
                    this.f30690k += i11;
                    this.f30686g -= i11;
                    this.f30688i = 0;
                }
                int i16 = this.f30686g;
                int iMin = Math.min(bArr.length - i16, (i15 - this.f30690k) - i16);
                FileInputStream fileInputStream = this.f30684e;
                try {
                    int i17 = fileInputStream.read(bArr, i16, iMin);
                    if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
                    }
                    if (i17 > 0) {
                        this.f30686g += i17;
                        H();
                        if (this.f30686g >= i10) {
                            return true;
                        }
                        return K(i10);
                    }
                } catch (C2852z e10) {
                    e10.f30770a = true;
                    throw e10;
                }
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final void a(int i10) throws C2852z {
            if (this.f30689j != i10) {
                throw new C2852z("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int b() {
            return this.f30690k + this.f30688i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean c() throws IOException {
            return this.f30688i == this.f30686g && !K(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final void d(int i10) {
            this.l = i10;
            H();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int e(int i10) throws C2852z {
            if (i10 < 0) {
                throw C2852z.d();
            }
            int i11 = this.f30690k + this.f30688i + i10;
            if (i11 < 0) {
                throw new C2852z("Failed to parse the message.");
            }
            int i12 = this.l;
            if (i11 > i12) {
                throw C2852z.e();
            }
            this.l = i11;
            H();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean f() throws IOException {
            return F() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final AbstractC2835h.f g() throws IOException {
            int iE = E();
            int i10 = this.f30686g;
            int i11 = this.f30688i;
            int i12 = i10 - i11;
            byte[] bArr = this.f30685f;
            if (iE <= i12 && iE > 0) {
                AbstractC2835h.f fVarF = AbstractC2835h.f(bArr, i11, iE);
                this.f30688i += iE;
                return fVarF;
            }
            if (iE == 0) {
                return AbstractC2835h.f30667b;
            }
            if (iE < 0) {
                throw C2852z.d();
            }
            byte[] bArrA = A(iE);
            if (bArrA != null) {
                return AbstractC2835h.f(bArrA, 0, bArrA.length);
            }
            int i13 = this.f30688i;
            int i14 = this.f30686g;
            int length = i14 - i13;
            this.f30690k += i14;
            this.f30688i = 0;
            this.f30686g = 0;
            ArrayList<byte[]> arrayListB = B(iE - length);
            byte[] bArr2 = new byte[iE];
            System.arraycopy(bArr, i13, bArr2, 0, length);
            for (byte[] bArr3 : arrayListB) {
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            AbstractC2835h.f fVar = AbstractC2835h.f30667b;
            return new AbstractC2835h.f(bArr2);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final double h() throws IOException {
            return Double.longBitsToDouble(D());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int i() throws IOException {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int j() throws IOException {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long k() throws IOException {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final float l() throws IOException {
            return Float.intBitsToFloat(C());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int m() throws IOException {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long n() throws IOException {
            return F();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int o() throws IOException {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long p() throws IOException {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int q() throws IOException {
            int iE = E();
            return (-(iE & 1)) ^ (iE >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long r() throws IOException {
            long jF = F();
            return (-(jF & 1)) ^ (jF >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final String s() throws IOException {
            int iE = E();
            byte[] bArr = this.f30685f;
            if (iE > 0) {
                int i10 = this.f30686g;
                int i11 = this.f30688i;
                if (iE <= i10 - i11) {
                    String str = new String(bArr, i11, iE, C2851y.f30768a);
                    this.f30688i += iE;
                    return str;
                }
            }
            if (iE == 0) {
                return "";
            }
            if (iE < 0) {
                throw C2852z.d();
            }
            if (iE > this.f30686g) {
                return new String(z(iE), C2851y.f30768a);
            }
            I(iE);
            String str2 = new String(bArr, this.f30688i, iE, C2851y.f30768a);
            this.f30688i += iE;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final String t() throws IOException {
            int iE = E();
            int i10 = this.f30688i;
            int i11 = this.f30686g;
            int i12 = i11 - i10;
            byte[] bArrZ = this.f30685f;
            if (iE <= i12 && iE > 0) {
                this.f30688i = i10 + iE;
            } else {
                if (iE == 0) {
                    return "";
                }
                if (iE < 0) {
                    throw C2852z.d();
                }
                i10 = 0;
                if (iE <= i11) {
                    I(iE);
                    this.f30688i = iE;
                } else {
                    bArrZ = z(iE);
                }
            }
            return p0.f30748a.a(bArrZ, i10, iE);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int u() throws IOException {
            if (c()) {
                this.f30689j = 0;
                return 0;
            }
            int iE = E();
            this.f30689j = iE;
            if ((iE >>> 3) != 0) {
                return iE;
            }
            throw new C2852z("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final int v() throws IOException {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final long w() throws IOException {
            return F();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2836i
        public final boolean x(int i10) throws IOException {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    J(8);
                    return true;
                }
                if (i11 == 2) {
                    J(E());
                    return true;
                }
                if (i11 == 3) {
                    y();
                    a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C2852z.b();
                }
                J(4);
                return true;
            }
            int i13 = this.f30686g - this.f30688i;
            byte[] bArr = this.f30685f;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f30688i;
                    this.f30688i = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw C2852z.c();
            }
            while (i12 < 10) {
                if (this.f30688i == this.f30686g) {
                    I(1);
                }
                int i15 = this.f30688i;
                this.f30688i = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw C2852z.c();
            return true;
        }

        public final byte[] z(int i10) throws IOException {
            byte[] bArrA = A(i10);
            if (bArrA != null) {
                return bArrA;
            }
            int i11 = this.f30688i;
            int i12 = this.f30686g;
            int length = i12 - i11;
            this.f30690k += i12;
            this.f30688i = 0;
            this.f30686g = 0;
            ArrayList<byte[]> arrayListB = B(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f30685f, i11, bArr, 0, length);
            for (byte[] bArr2 : arrayListB) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }
    }

    public abstract void a(int i10) throws C2852z;

    public abstract int b();

    public abstract boolean c() throws IOException;

    public abstract void d(int i10);

    public abstract int e(int i10) throws C2852z;

    public abstract boolean f() throws IOException;

    public abstract AbstractC2835h.f g() throws IOException;

    public abstract double h() throws IOException;

    public abstract int i() throws IOException;

    public abstract int j() throws IOException;

    public abstract long k() throws IOException;

    public abstract float l() throws IOException;

    public abstract int m() throws IOException;

    public abstract long n() throws IOException;

    public abstract int o() throws IOException;

    public abstract long p() throws IOException;

    public abstract int q() throws IOException;

    public abstract long r() throws IOException;

    public abstract String s() throws IOException;

    public abstract String t() throws IOException;

    public abstract int u() throws IOException;

    public abstract int v() throws IOException;

    public abstract long w() throws IOException;

    public abstract boolean x(int i10) throws IOException;

    public final void y() throws IOException {
        boolean zX;
        do {
            int iU = u();
            if (iU == 0) {
                return;
            }
            int i10 = this.f30673a;
            if (i10 >= this.f30674b) {
                throw new C2852z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f30673a = i10 + 1;
            zX = x(iU);
            this.f30673a--;
        } while (zX);
    }
}
