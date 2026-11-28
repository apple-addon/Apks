package androidx.glance.appwidget.protobuf;

import J3.C1358q;
import com.google.android.exoplayer2.util.Log;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2887j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31295b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31296c = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2888k f31297d;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2887j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f31298e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31299f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f31300g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f31301h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f31302i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f31303j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f31304k = Log.LOG_LEVEL_OFF;

        public a(byte[] bArr, int i10, int i11, boolean z10) {
            this.f31298e = bArr;
            this.f31299f = i11 + i10;
            this.f31301h = i10;
            this.f31302i = i10;
        }

        public final int B() throws IOException {
            int i10 = this.f31301h;
            if (this.f31299f - i10 < 4) {
                throw A.g();
            }
            this.f31301h = i10 + 4;
            byte[] bArr = this.f31298e;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long C() throws IOException {
            int i10 = this.f31301h;
            if (this.f31299f - i10 < 8) {
                throw A.g();
            }
            this.f31301h = i10 + 8;
            byte[] bArr = this.f31298e;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        public final int D() throws IOException {
            int i10;
            int i11 = this.f31301h;
            int i12 = this.f31299f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f31298e;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f31301h = i13;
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
                    this.f31301h = i14;
                    return i10;
                }
            }
            return (int) F();
        }

        public final long E() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f31301h;
            int i11 = this.f31299f;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f31298e;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f31301h = i12;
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
                    this.f31301h = i13;
                    return j10;
                }
            }
            return F();
        }

        public final long F() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.f31301h;
                if (i11 == this.f31299f) {
                    throw A.g();
                }
                this.f31301h = i11 + 1;
                byte b10 = this.f31298e[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw A.d();
        }

        public final void G() {
            int i10 = this.f31299f + this.f31300g;
            this.f31299f = i10;
            int i11 = i10 - this.f31302i;
            int i12 = this.f31304k;
            if (i11 <= i12) {
                this.f31300g = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f31300g = i13;
            this.f31299f = i10 - i13;
        }

        public final void H(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f31299f;
                int i12 = this.f31301h;
                if (i10 <= i11 - i12) {
                    this.f31301h = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw A.g();
            }
            throw A.e();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final void a(int i10) throws A {
            if (this.f31303j != i10) {
                throw new A("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int d() {
            return this.f31301h - this.f31302i;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final boolean e() throws IOException {
            return this.f31301h == this.f31299f;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final void f(int i10) {
            this.f31304k = i10;
            G();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int g(int i10) throws A {
            if (i10 < 0) {
                throw A.e();
            }
            int iD = d() + i10;
            if (iD < 0) {
                throw A.f();
            }
            int i11 = this.f31304k;
            if (iD > i11) {
                throw A.g();
            }
            this.f31304k = iD;
            G();
            return i11;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final boolean h() throws IOException {
            return E() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final AbstractC2886i.f i() throws IOException {
            byte[] bArrCopyOfRange;
            int iD = D();
            byte[] bArr = this.f31298e;
            if (iD > 0) {
                int i10 = this.f31299f;
                int i11 = this.f31301h;
                if (iD <= i10 - i11) {
                    AbstractC2886i.f fVarF = AbstractC2886i.f(bArr, i11, iD);
                    this.f31301h += iD;
                    return fVarF;
                }
            }
            if (iD == 0) {
                return AbstractC2886i.f31288b;
            }
            if (iD > 0) {
                int i12 = this.f31299f;
                int i13 = this.f31301h;
                if (iD <= i12 - i13) {
                    int i14 = iD + i13;
                    this.f31301h = i14;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                } else {
                    if (iD <= 0) {
                        throw A.g();
                    }
                    if (iD == 0) {
                        throw A.e();
                    }
                    bArrCopyOfRange = C2902z.f31390b;
                }
            } else {
                if (iD <= 0) {
                    throw A.g();
                }
                if (iD == 0) {
                    throw A.e();
                }
                bArrCopyOfRange = C2902z.f31390b;
            }
            AbstractC2886i.f fVar = AbstractC2886i.f31288b;
            return new AbstractC2886i.f(bArrCopyOfRange);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final double j() throws IOException {
            return Double.longBitsToDouble(C());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int k() throws IOException {
            return D();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int l() throws IOException {
            return B();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final long m() throws IOException {
            return C();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final float n() throws IOException {
            return Float.intBitsToFloat(B());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int o() throws IOException {
            return D();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final long p() throws IOException {
            return E();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int q() throws IOException {
            return B();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final long r() throws IOException {
            return C();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int s() throws IOException {
            return AbstractC2887j.b(D());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final long t() throws IOException {
            return AbstractC2887j.c(E());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final String u() throws IOException {
            int iD = D();
            if (iD > 0) {
                int i10 = this.f31299f;
                int i11 = this.f31301h;
                if (iD <= i10 - i11) {
                    String str = new String(this.f31298e, i11, iD, C2902z.f31389a);
                    this.f31301h += iD;
                    return str;
                }
            }
            if (iD == 0) {
                return "";
            }
            if (iD < 0) {
                throw A.e();
            }
            throw A.g();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final String v() throws IOException {
            int iD = D();
            if (iD > 0) {
                int i10 = this.f31299f;
                int i11 = this.f31301h;
                if (iD <= i10 - i11) {
                    String strA = q0.f31368a.a(this.f31298e, i11, iD);
                    this.f31301h += iD;
                    return strA;
                }
            }
            if (iD == 0) {
                return "";
            }
            if (iD <= 0) {
                throw A.e();
            }
            throw A.g();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int w() throws IOException {
            if (e()) {
                this.f31303j = 0;
                return 0;
            }
            int iD = D();
            this.f31303j = iD;
            if ((iD >>> 3) != 0) {
                return iD;
            }
            throw A.a();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int x() throws IOException {
            return D();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final long y() throws IOException {
            return E();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final boolean z(int i10) throws IOException {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    H(8);
                    return true;
                }
                if (i11 == 2) {
                    H(D());
                    return true;
                }
                if (i11 == 3) {
                    A();
                    a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw A.c();
                }
                H(4);
                return true;
            }
            int i13 = this.f31299f - this.f31301h;
            byte[] bArr = this.f31298e;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f31301h;
                    this.f31301h = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw A.d();
            }
            while (i12 < 10) {
                int i15 = this.f31301h;
                if (i15 == this.f31299f) {
                    throw A.g();
                }
                this.f31301h = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw A.d();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC2887j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final FileInputStream f31305e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f31306f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f31307g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f31308h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f31309i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f31310j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f31311k;
        public int l = Log.LOG_LEVEL_OFF;

        public b(FileInputStream fileInputStream) {
            Charset charset = C2902z.f31389a;
            this.f31305e = fileInputStream;
            this.f31306f = new byte[4096];
            this.f31307g = 0;
            this.f31309i = 0;
            this.f31311k = 0;
        }

        public final byte[] B(int i10) throws IOException {
            byte[] bArrC = C(i10);
            if (bArrC != null) {
                return bArrC;
            }
            int i11 = this.f31309i;
            int i12 = this.f31307g;
            int length = i12 - i11;
            this.f31311k += i12;
            this.f31309i = 0;
            this.f31307g = 0;
            ArrayList<byte[]> arrayListD = D(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f31306f, i11, bArr, 0, length);
            for (byte[] bArr2 : arrayListD) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        public final byte[] C(int i10) throws IOException {
            if (i10 == 0) {
                return C2902z.f31390b;
            }
            if (i10 < 0) {
                throw A.e();
            }
            int i11 = this.f31311k;
            int i12 = this.f31309i;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f31296c > 0) {
                throw new A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            int i14 = this.l;
            if (i13 > i14) {
                L((i14 - i11) - i12);
                throw A.g();
            }
            int i15 = this.f31307g - i12;
            int i16 = i10 - i15;
            FileInputStream fileInputStream = this.f31305e;
            if (i16 >= 4096) {
                try {
                    if (i16 > fileInputStream.available()) {
                        return null;
                    }
                } catch (A e10) {
                    e10.f31222a = true;
                    throw e10;
                }
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f31306f, this.f31309i, bArr, 0, i15);
            this.f31311k += this.f31307g;
            this.f31309i = 0;
            this.f31307g = 0;
            while (i15 < i10) {
                try {
                    int i17 = fileInputStream.read(bArr, i15, i10 - i15);
                    if (i17 == -1) {
                        throw A.g();
                    }
                    this.f31311k += i17;
                    i15 += i17;
                } catch (A e11) {
                    e11.f31222a = true;
                    throw e11;
                }
            }
            return bArr;
        }

        public final ArrayList D(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f31305e.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw A.g();
                    }
                    this.f31311k += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public final int E() throws IOException {
            int i10 = this.f31309i;
            if (this.f31307g - i10 < 4) {
                K(4);
                i10 = this.f31309i;
            }
            this.f31309i = i10 + 4;
            byte[] bArr = this.f31306f;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long F() throws IOException {
            int i10 = this.f31309i;
            if (this.f31307g - i10 < 8) {
                K(8);
                i10 = this.f31309i;
            }
            this.f31309i = i10 + 8;
            byte[] bArr = this.f31306f;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        public final int G() throws IOException {
            int i10;
            int i11 = this.f31309i;
            int i12 = this.f31307g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f31306f;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f31309i = i13;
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
                    this.f31309i = i14;
                    return i10;
                }
            }
            return (int) I();
        }

        public final long H() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f31309i;
            int i11 = this.f31307g;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f31306f;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f31309i = i12;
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
                    this.f31309i = i13;
                    return j10;
                }
            }
            return I();
        }

        public final long I() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                if (this.f31309i == this.f31307g) {
                    K(1);
                }
                int i11 = this.f31309i;
                this.f31309i = i11 + 1;
                byte b10 = this.f31306f[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw A.d();
        }

        public final void J() {
            int i10 = this.f31307g + this.f31308h;
            this.f31307g = i10;
            int i11 = this.f31311k + i10;
            int i12 = this.l;
            if (i11 <= i12) {
                this.f31308h = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f31308h = i13;
            this.f31307g = i10 - i13;
        }

        public final void K(int i10) throws IOException {
            if (M(i10)) {
                return;
            }
            if (i10 <= (this.f31296c - this.f31311k) - this.f31309i) {
                throw A.g();
            }
            throw new A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }

        public final void L(int i10) throws IOException {
            int i11 = this.f31307g;
            int i12 = this.f31309i;
            int i13 = i11 - i12;
            if (i10 <= i13 && i10 >= 0) {
                this.f31309i = i12 + i10;
                return;
            }
            FileInputStream fileInputStream = this.f31305e;
            if (i10 < 0) {
                throw A.e();
            }
            int i14 = this.f31311k;
            int i15 = i14 + i12;
            int i16 = i15 + i10;
            int i17 = this.l;
            if (i16 > i17) {
                L((i17 - i14) - i12);
                throw A.g();
            }
            this.f31311k = i15;
            this.f31307g = 0;
            this.f31309i = 0;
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
                    } catch (A e10) {
                        e10.f31222a = true;
                        throw e10;
                    }
                } catch (Throwable th2) {
                    this.f31311k += i13;
                    J();
                    throw th2;
                }
            }
            this.f31311k += i13;
            J();
            if (i13 >= i10) {
                return;
            }
            int i18 = this.f31307g;
            int i19 = i18 - this.f31309i;
            this.f31309i = i18;
            K(1);
            while (true) {
                int i20 = i10 - i19;
                int i21 = this.f31307g;
                if (i20 <= i21) {
                    this.f31309i = i20;
                    return;
                } else {
                    i19 += i21;
                    this.f31309i = i21;
                    K(1);
                }
            }
        }

        public final boolean M(int i10) throws IOException {
            int i11 = this.f31309i;
            int i12 = i11 + i10;
            int i13 = this.f31307g;
            if (i12 <= i13) {
                throw new IllegalStateException(C1358q.d(i10, "refillBuffer() called when ", " bytes were already available in buffer"));
            }
            int i14 = this.f31311k;
            int i15 = this.f31296c;
            if (i10 <= (i15 - i14) - i11 && i14 + i11 + i10 <= this.l) {
                byte[] bArr = this.f31306f;
                if (i11 > 0) {
                    if (i13 > i11) {
                        System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                    }
                    this.f31311k += i11;
                    this.f31307g -= i11;
                    this.f31309i = 0;
                }
                int i16 = this.f31307g;
                int iMin = Math.min(bArr.length - i16, (i15 - this.f31311k) - i16);
                FileInputStream fileInputStream = this.f31305e;
                try {
                    int i17 = fileInputStream.read(bArr, i16, iMin);
                    if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
                    }
                    if (i17 > 0) {
                        this.f31307g += i17;
                        J();
                        if (this.f31307g >= i10) {
                            return true;
                        }
                        return M(i10);
                    }
                } catch (A e10) {
                    e10.f31222a = true;
                    throw e10;
                }
            }
            return false;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final void a(int i10) throws A {
            if (this.f31310j != i10) {
                throw new A("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int d() {
            return this.f31311k + this.f31309i;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final boolean e() throws IOException {
            return this.f31309i == this.f31307g && !M(1);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final void f(int i10) {
            this.l = i10;
            J();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int g(int i10) throws A {
            if (i10 < 0) {
                throw A.e();
            }
            int i11 = this.f31311k + this.f31309i + i10;
            if (i11 < 0) {
                throw A.f();
            }
            int i12 = this.l;
            if (i11 > i12) {
                throw A.g();
            }
            this.l = i11;
            J();
            return i12;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final boolean h() throws IOException {
            return H() != 0;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final AbstractC2886i.f i() throws IOException {
            int iG = G();
            int i10 = this.f31307g;
            int i11 = this.f31309i;
            int i12 = i10 - i11;
            byte[] bArr = this.f31306f;
            if (iG <= i12 && iG > 0) {
                AbstractC2886i.f fVarF = AbstractC2886i.f(bArr, i11, iG);
                this.f31309i += iG;
                return fVarF;
            }
            if (iG == 0) {
                return AbstractC2886i.f31288b;
            }
            if (iG < 0) {
                throw A.e();
            }
            byte[] bArrC = C(iG);
            if (bArrC != null) {
                return AbstractC2886i.f(bArrC, 0, bArrC.length);
            }
            int i13 = this.f31309i;
            int i14 = this.f31307g;
            int length = i14 - i13;
            this.f31311k += i14;
            this.f31309i = 0;
            this.f31307g = 0;
            ArrayList<byte[]> arrayListD = D(iG - length);
            byte[] bArr2 = new byte[iG];
            System.arraycopy(bArr, i13, bArr2, 0, length);
            for (byte[] bArr3 : arrayListD) {
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            AbstractC2886i.f fVar = AbstractC2886i.f31288b;
            return new AbstractC2886i.f(bArr2);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final double j() throws IOException {
            return Double.longBitsToDouble(F());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int k() throws IOException {
            return G();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int l() throws IOException {
            return E();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final long m() throws IOException {
            return F();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final float n() throws IOException {
            return Float.intBitsToFloat(E());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int o() throws IOException {
            return G();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final long p() throws IOException {
            return H();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int q() throws IOException {
            return E();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final long r() throws IOException {
            return F();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int s() throws IOException {
            return AbstractC2887j.b(G());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final long t() throws IOException {
            return AbstractC2887j.c(H());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final String u() throws IOException {
            int iG = G();
            byte[] bArr = this.f31306f;
            if (iG > 0) {
                int i10 = this.f31307g;
                int i11 = this.f31309i;
                if (iG <= i10 - i11) {
                    String str = new String(bArr, i11, iG, C2902z.f31389a);
                    this.f31309i += iG;
                    return str;
                }
            }
            if (iG == 0) {
                return "";
            }
            if (iG < 0) {
                throw A.e();
            }
            if (iG > this.f31307g) {
                return new String(B(iG), C2902z.f31389a);
            }
            K(iG);
            String str2 = new String(bArr, this.f31309i, iG, C2902z.f31389a);
            this.f31309i += iG;
            return str2;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final String v() throws IOException {
            int iG = G();
            int i10 = this.f31309i;
            int i11 = this.f31307g;
            int i12 = i11 - i10;
            byte[] bArrB = this.f31306f;
            if (iG <= i12 && iG > 0) {
                this.f31309i = i10 + iG;
            } else {
                if (iG == 0) {
                    return "";
                }
                if (iG < 0) {
                    throw A.e();
                }
                i10 = 0;
                if (iG <= i11) {
                    K(iG);
                    this.f31309i = iG;
                } else {
                    bArrB = B(iG);
                }
            }
            return q0.f31368a.a(bArrB, i10, iG);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int w() throws IOException {
            if (e()) {
                this.f31310j = 0;
                return 0;
            }
            int iG = G();
            this.f31310j = iG;
            if ((iG >>> 3) != 0) {
                return iG;
            }
            throw A.a();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final int x() throws IOException {
            return G();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final long y() throws IOException {
            return H();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2887j
        public final boolean z(int i10) throws IOException {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    L(8);
                    return true;
                }
                if (i11 == 2) {
                    L(G());
                    return true;
                }
                if (i11 == 3) {
                    A();
                    a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw A.c();
                }
                L(4);
                return true;
            }
            int i13 = this.f31307g - this.f31309i;
            byte[] bArr = this.f31306f;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f31309i;
                    this.f31309i = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw A.d();
            }
            while (i12 < 10) {
                if (this.f31309i == this.f31307g) {
                    K(1);
                }
                int i15 = this.f31309i;
                this.f31309i = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw A.d();
            return true;
        }
    }

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public final void A() throws IOException {
        boolean z10;
        do {
            int iW = w();
            if (iW == 0) {
                return;
            }
            int i10 = this.f31294a;
            if (i10 >= this.f31295b) {
                throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f31294a = i10 + 1;
            z10 = z(iW);
            this.f31294a--;
        } while (z10);
    }

    public abstract void a(int i10) throws A;

    public abstract int d();

    public abstract boolean e() throws IOException;

    public abstract void f(int i10);

    public abstract int g(int i10) throws A;

    public abstract boolean h() throws IOException;

    public abstract AbstractC2886i.f i() throws IOException;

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
