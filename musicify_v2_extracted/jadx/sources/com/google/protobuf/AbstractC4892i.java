package com.google.protobuf;

import J3.C1358q;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4892i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55864b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55865c = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4894j f55866d;

    /* JADX INFO: renamed from: com.google.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC4892i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f55867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f55868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f55869g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f55870h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f55871i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f55872j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f55873k = Log.LOG_LEVEL_OFF;

        public a(byte[] bArr, int i10, int i11, boolean z10) {
            this.f55867e = bArr;
            this.f55868f = i11 + i10;
            this.f55870h = i10;
            this.f55871i = i10;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long A() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int B() throws IOException {
            return AbstractC4892i.c(x());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long C() throws IOException {
            return AbstractC4892i.d(L());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final String D() throws IOException {
            int iX = x();
            if (iX > 0) {
                int i10 = this.f55868f;
                int i11 = this.f55870h;
                if (iX <= i10 - i11) {
                    String str = new String(this.f55867e, i11, iX, K.f55772a);
                    this.f55870h += iX;
                    return str;
                }
            }
            if (iX == 0) {
                return "";
            }
            if (iX < 0) {
                throw L.f();
            }
            throw L.h();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final String E() throws IOException {
            int iX = x();
            if (iX > 0) {
                int i10 = this.f55868f;
                int i11 = this.f55870h;
                if (iX <= i10 - i11) {
                    String strA = S0.f55818a.a(this.f55867e, i11, iX);
                    this.f55870h += iX;
                    return strA;
                }
            }
            if (iX == 0) {
                return "";
            }
            if (iX <= 0) {
                throw L.f();
            }
            throw L.h();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int F() throws IOException {
            if (g()) {
                this.f55872j = 0;
                return 0;
            }
            int iX = x();
            this.f55872j = iX;
            if ((iX >>> 3) != 0) {
                return iX;
            }
            throw L.b();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int G() throws IOException {
            return x();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long H() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean I(int i10) throws IOException {
            int iF;
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 == 0) {
                int i13 = this.f55868f - this.f55870h;
                byte[] bArr = this.f55867e;
                if (i13 >= 10) {
                    while (i12 < 10) {
                        int i14 = this.f55870h;
                        this.f55870h = i14 + 1;
                        if (bArr[i14] < 0) {
                            i12++;
                        }
                    }
                    throw L.e();
                }
                while (i12 < 10) {
                    int i15 = this.f55870h;
                    if (i15 == this.f55868f) {
                        throw L.h();
                    }
                    this.f55870h = i15 + 1;
                    if (bArr[i15] < 0) {
                        i12++;
                    }
                }
                throw L.e();
                return true;
            }
            if (i11 == 1) {
                O(8);
                return true;
            }
            if (i11 == 2) {
                O(x());
                return true;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw L.d();
                }
                O(4);
                return true;
            }
            do {
                iF = F();
                if (iF == 0) {
                    break;
                }
            } while (I(iF));
            a(((i10 >>> 3) << 3) | 4);
            return true;
        }

        public final int J() throws IOException {
            int i10 = this.f55870h;
            if (this.f55868f - i10 < 4) {
                throw L.h();
            }
            this.f55870h = i10 + 4;
            byte[] bArr = this.f55867e;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long K() throws IOException {
            int i10 = this.f55870h;
            if (this.f55868f - i10 < 8) {
                throw L.h();
            }
            this.f55870h = i10 + 8;
            byte[] bArr = this.f55867e;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        public final long L() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f55870h;
            int i11 = this.f55868f;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f55867e;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f55870h = i12;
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
                    this.f55870h = i13;
                    return j10;
                }
            }
            return M();
        }

        public final long M() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.f55870h;
                if (i11 == this.f55868f) {
                    throw L.h();
                }
                this.f55870h = i11 + 1;
                byte b10 = this.f55867e[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw L.e();
        }

        public final void N() {
            int i10 = this.f55868f + this.f55869g;
            this.f55868f = i10;
            int i11 = i10 - this.f55871i;
            int i12 = this.f55873k;
            if (i11 <= i12) {
                this.f55869g = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f55869g = i13;
            this.f55868f = i10 - i13;
        }

        public final void O(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f55868f;
                int i12 = this.f55870h;
                if (i10 <= i11 - i12) {
                    this.f55870h = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw L.h();
            }
            throw L.f();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void a(int i10) throws L {
            if (this.f55872j != i10) {
                throw L.a();
            }
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int e() {
            int i10 = this.f55873k;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - f();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int f() {
            return this.f55870h - this.f55871i;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean g() throws IOException {
            return this.f55870h == this.f55868f;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void j(int i10) {
            this.f55873k = i10;
            N();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int k(int i10) throws L {
            if (i10 < 0) {
                throw L.f();
            }
            int iF = f() + i10;
            if (iF < 0) {
                throw L.g();
            }
            int i11 = this.f55873k;
            if (iF > i11) {
                throw L.h();
            }
            this.f55873k = iF;
            N();
            return i11;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean l() throws IOException {
            return L() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // com.google.protobuf.AbstractC4892i
        public final AbstractC4890h.C0647h m() throws IOException {
            byte[] bArrCopyOfRange;
            int iX = x();
            byte[] bArr = this.f55867e;
            if (iX > 0) {
                int i10 = this.f55868f;
                int i11 = this.f55870h;
                if (iX <= i10 - i11) {
                    AbstractC4890h.C0647h c0647hF = AbstractC4890h.f(bArr, i11, iX);
                    this.f55870h += iX;
                    return c0647hF;
                }
            }
            if (iX == 0) {
                return AbstractC4890h.f55854b;
            }
            if (iX > 0) {
                int i12 = this.f55868f;
                int i13 = this.f55870h;
                if (iX <= i12 - i13) {
                    int i14 = iX + i13;
                    this.f55870h = i14;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                } else {
                    if (iX <= 0) {
                        throw L.h();
                    }
                    if (iX == 0) {
                        throw L.f();
                    }
                    bArrCopyOfRange = K.f55774c;
                }
            } else {
                if (iX <= 0) {
                    throw L.h();
                }
                if (iX == 0) {
                    throw L.f();
                }
                bArrCopyOfRange = K.f55774c;
            }
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            return new AbstractC4890h.C0647h(bArrCopyOfRange);
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final double n() throws IOException {
            return Double.longBitsToDouble(K());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int o() throws IOException {
            return x();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int p() throws IOException {
            return J();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long q() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final float r() throws IOException {
            return Float.intBitsToFloat(J());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void s(int i10, InterfaceC4889g0.a aVar, C4919x c4919x) throws IOException {
            b();
            this.f55863a++;
            aVar.mergeFrom(this, c4919x);
            a((i10 << 3) | 4);
            this.f55863a--;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int t() throws IOException {
            return x();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long u() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final <T extends InterfaceC4889g0> T v(InterfaceC4912s0<T> interfaceC4912s0, C4919x c4919x) throws IOException {
            int iX = x();
            b();
            int iK = k(iX);
            this.f55863a++;
            T partialFrom = interfaceC4912s0.parsePartialFrom(this, c4919x);
            a(0);
            this.f55863a--;
            if (e() != 0) {
                throw L.h();
            }
            j(iK);
            return partialFrom;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void w(InterfaceC4889g0.a aVar, C4919x c4919x) throws IOException {
            int iX = x();
            b();
            int iK = k(iX);
            this.f55863a++;
            aVar.mergeFrom(this, c4919x);
            a(0);
            this.f55863a--;
            if (e() != 0) {
                throw L.h();
            }
            j(iK);
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int x() throws IOException {
            int i10;
            int i11 = this.f55870h;
            int i12 = this.f55868f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f55867e;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f55870h = i13;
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
                    this.f55870h = i14;
                    return i10;
                }
            }
            return (int) M();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int z() throws IOException {
            return J();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4892i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final InputStream f55874e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f55875f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f55876g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f55877h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f55878i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f55879j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f55880k;
        public int l = Log.LOG_LEVEL_OFF;

        public b(InputStream inputStream) {
            K.a(inputStream, "input");
            this.f55874e = inputStream;
            this.f55875f = new byte[4096];
            this.f55876g = 0;
            this.f55878i = 0;
            this.f55880k = 0;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long A() throws IOException {
            return N();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int B() throws IOException {
            return AbstractC4892i.c(x());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long C() throws IOException {
            return AbstractC4892i.d(O());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final String D() throws IOException {
            int iX = x();
            byte[] bArr = this.f55875f;
            if (iX > 0) {
                int i10 = this.f55876g;
                int i11 = this.f55878i;
                if (iX <= i10 - i11) {
                    String str = new String(bArr, i11, iX, K.f55772a);
                    this.f55878i += iX;
                    return str;
                }
            }
            if (iX == 0) {
                return "";
            }
            if (iX > this.f55876g) {
                return new String(J(iX), K.f55772a);
            }
            R(iX);
            String str2 = new String(bArr, this.f55878i, iX, K.f55772a);
            this.f55878i += iX;
            return str2;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final String E() throws IOException {
            int iX = x();
            int i10 = this.f55878i;
            int i11 = this.f55876g;
            int i12 = i11 - i10;
            byte[] bArrJ = this.f55875f;
            if (iX <= i12 && iX > 0) {
                this.f55878i = i10 + iX;
            } else {
                if (iX == 0) {
                    return "";
                }
                i10 = 0;
                if (iX <= i11) {
                    R(iX);
                    this.f55878i = iX;
                } else {
                    bArrJ = J(iX);
                }
            }
            return S0.f55818a.a(bArrJ, i10, iX);
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int F() throws IOException {
            if (g()) {
                this.f55879j = 0;
                return 0;
            }
            int iX = x();
            this.f55879j = iX;
            if ((iX >>> 3) != 0) {
                return iX;
            }
            throw L.b();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int G() throws IOException {
            return x();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long H() throws IOException {
            return O();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean I(int i10) throws IOException {
            int iF;
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 == 0) {
                int i13 = this.f55876g - this.f55878i;
                byte[] bArr = this.f55875f;
                if (i13 >= 10) {
                    while (i12 < 10) {
                        int i14 = this.f55878i;
                        this.f55878i = i14 + 1;
                        if (bArr[i14] < 0) {
                            i12++;
                        }
                    }
                    throw L.e();
                }
                while (i12 < 10) {
                    if (this.f55878i == this.f55876g) {
                        R(1);
                    }
                    int i15 = this.f55878i;
                    this.f55878i = i15 + 1;
                    if (bArr[i15] < 0) {
                        i12++;
                    }
                }
                throw L.e();
                return true;
            }
            if (i11 == 1) {
                S(8);
                return true;
            }
            if (i11 == 2) {
                S(x());
                return true;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw L.d();
                }
                S(4);
                return true;
            }
            do {
                iF = F();
                if (iF == 0) {
                    break;
                }
            } while (I(iF));
            a(((i10 >>> 3) << 3) | 4);
            return true;
        }

        public final byte[] J(int i10) throws IOException {
            byte[] bArrK = K(i10);
            if (bArrK != null) {
                return bArrK;
            }
            int i11 = this.f55878i;
            int i12 = this.f55876g;
            int length = i12 - i11;
            this.f55880k += i12;
            this.f55878i = 0;
            this.f55876g = 0;
            ArrayList<byte[]> arrayListL = L(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f55875f, i11, bArr, 0, length);
            for (byte[] bArr2 : arrayListL) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        public final byte[] K(int i10) throws IOException {
            if (i10 == 0) {
                return K.f55774c;
            }
            if (i10 < 0) {
                throw L.f();
            }
            int i11 = this.f55880k;
            int i12 = this.f55878i;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f55865c > 0) {
                throw new L("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            int i14 = this.l;
            if (i13 > i14) {
                S((i14 - i11) - i12);
                throw L.h();
            }
            int i15 = this.f55876g - i12;
            int i16 = i10 - i15;
            InputStream inputStream = this.f55874e;
            if (i16 >= 4096 && i16 > inputStream.available()) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f55875f, this.f55878i, bArr, 0, i15);
            this.f55880k += this.f55876g;
            this.f55878i = 0;
            this.f55876g = 0;
            while (i15 < i10) {
                int i17 = inputStream.read(bArr, i15, i10 - i15);
                if (i17 == -1) {
                    throw L.h();
                }
                this.f55880k += i17;
                i15 += i17;
            }
            return bArr;
        }

        public final ArrayList L(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f55874e.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw L.h();
                    }
                    this.f55880k += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public final int M() throws IOException {
            int i10 = this.f55878i;
            if (this.f55876g - i10 < 4) {
                R(4);
                i10 = this.f55878i;
            }
            this.f55878i = i10 + 4;
            byte[] bArr = this.f55875f;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long N() throws IOException {
            int i10 = this.f55878i;
            if (this.f55876g - i10 < 8) {
                R(8);
                i10 = this.f55878i;
            }
            this.f55878i = i10 + 8;
            byte[] bArr = this.f55875f;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        public final long O() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f55878i;
            int i11 = this.f55876g;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f55875f;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f55878i = i12;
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
                    this.f55878i = i13;
                    return j10;
                }
            }
            return P();
        }

        public final long P() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                if (this.f55878i == this.f55876g) {
                    R(1);
                }
                int i11 = this.f55878i;
                this.f55878i = i11 + 1;
                byte b10 = this.f55875f[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw L.e();
        }

        public final void Q() {
            int i10 = this.f55876g + this.f55877h;
            this.f55876g = i10;
            int i11 = this.f55880k + i10;
            int i12 = this.l;
            if (i11 <= i12) {
                this.f55877h = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f55877h = i13;
            this.f55876g = i10 - i13;
        }

        public final void R(int i10) throws IOException {
            if (T(i10)) {
                return;
            }
            if (i10 <= (this.f55865c - this.f55880k) - this.f55878i) {
                throw L.h();
            }
            throw new L("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }

        public final void S(int i10) throws IOException {
            int i11 = this.f55876g;
            int i12 = this.f55878i;
            if (i10 <= i11 - i12 && i10 >= 0) {
                this.f55878i = i12 + i10;
                return;
            }
            InputStream inputStream = this.f55874e;
            if (i10 < 0) {
                throw L.f();
            }
            int i13 = this.f55880k;
            int i14 = i13 + i12;
            int i15 = i14 + i10;
            int i16 = this.l;
            if (i15 > i16) {
                S((i16 - i13) - i12);
                throw L.h();
            }
            this.f55880k = i14;
            int i17 = i11 - i12;
            this.f55876g = 0;
            this.f55878i = 0;
            while (i17 < i10) {
                long j10 = i10 - i17;
                try {
                    long jSkip = inputStream.skip(j10);
                    if (jSkip < 0 || jSkip > j10) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i17 += (int) jSkip;
                    }
                } finally {
                    this.f55880k += i17;
                    Q();
                }
            }
            if (i17 >= i10) {
                return;
            }
            int i18 = this.f55876g;
            int i19 = i18 - this.f55878i;
            this.f55878i = i18;
            R(1);
            while (true) {
                int i20 = i10 - i19;
                int i21 = this.f55876g;
                if (i20 <= i21) {
                    this.f55878i = i20;
                    return;
                } else {
                    i19 += i21;
                    this.f55878i = i21;
                    R(1);
                }
            }
        }

        public final boolean T(int i10) throws IOException {
            int i11 = this.f55878i;
            int i12 = i11 + i10;
            int i13 = this.f55876g;
            if (i12 <= i13) {
                throw new IllegalStateException(C1358q.d(i10, "refillBuffer() called when ", " bytes were already available in buffer"));
            }
            int i14 = this.f55880k;
            int i15 = this.f55865c;
            if (i10 <= (i15 - i14) - i11 && i14 + i11 + i10 <= this.l) {
                byte[] bArr = this.f55875f;
                if (i11 > 0) {
                    if (i13 > i11) {
                        System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                    }
                    this.f55880k += i11;
                    this.f55876g -= i11;
                    this.f55878i = 0;
                }
                int i16 = this.f55876g;
                int iMin = Math.min(bArr.length - i16, (i15 - this.f55880k) - i16);
                InputStream inputStream = this.f55874e;
                int i17 = inputStream.read(bArr, i16, iMin);
                if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
                }
                if (i17 > 0) {
                    this.f55876g += i17;
                    Q();
                    if (this.f55876g >= i10) {
                        return true;
                    }
                    return T(i10);
                }
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void a(int i10) throws L {
            if (this.f55879j != i10) {
                throw L.a();
            }
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int e() {
            int i10 = this.l;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - (this.f55880k + this.f55878i);
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int f() {
            return this.f55880k + this.f55878i;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean g() throws IOException {
            return this.f55878i == this.f55876g && !T(1);
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void j(int i10) {
            this.l = i10;
            Q();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int k(int i10) throws L {
            if (i10 < 0) {
                throw L.f();
            }
            int i11 = this.f55880k + this.f55878i + i10;
            int i12 = this.l;
            if (i11 > i12) {
                throw L.h();
            }
            this.l = i11;
            Q();
            return i12;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean l() throws IOException {
            return O() != 0;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final AbstractC4890h.C0647h m() throws IOException {
            int iX = x();
            int i10 = this.f55876g;
            int i11 = this.f55878i;
            int i12 = i10 - i11;
            byte[] bArr = this.f55875f;
            if (iX <= i12 && iX > 0) {
                AbstractC4890h.C0647h c0647hF = AbstractC4890h.f(bArr, i11, iX);
                this.f55878i += iX;
                return c0647hF;
            }
            if (iX == 0) {
                return AbstractC4890h.f55854b;
            }
            byte[] bArrK = K(iX);
            if (bArrK != null) {
                return AbstractC4890h.f(bArrK, 0, bArrK.length);
            }
            int i13 = this.f55878i;
            int i14 = this.f55876g;
            int length = i14 - i13;
            this.f55880k += i14;
            this.f55878i = 0;
            this.f55876g = 0;
            ArrayList<byte[]> arrayListL = L(iX - length);
            byte[] bArr2 = new byte[iX];
            System.arraycopy(bArr, i13, bArr2, 0, length);
            for (byte[] bArr3 : arrayListL) {
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            return new AbstractC4890h.C0647h(bArr2);
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final double n() throws IOException {
            return Double.longBitsToDouble(N());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int o() throws IOException {
            return x();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int p() throws IOException {
            return M();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long q() throws IOException {
            return N();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final float r() throws IOException {
            return Float.intBitsToFloat(M());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void s(int i10, InterfaceC4889g0.a aVar, C4919x c4919x) throws IOException {
            b();
            this.f55863a++;
            aVar.mergeFrom(this, c4919x);
            a((i10 << 3) | 4);
            this.f55863a--;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int t() throws IOException {
            return x();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long u() throws IOException {
            return O();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final <T extends InterfaceC4889g0> T v(InterfaceC4912s0<T> interfaceC4912s0, C4919x c4919x) throws IOException {
            int iX = x();
            b();
            int iK = k(iX);
            this.f55863a++;
            T partialFrom = interfaceC4912s0.parsePartialFrom(this, c4919x);
            a(0);
            this.f55863a--;
            if (e() != 0) {
                throw L.h();
            }
            j(iK);
            return partialFrom;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void w(InterfaceC4889g0.a aVar, C4919x c4919x) throws IOException {
            int iX = x();
            b();
            int iK = k(iX);
            this.f55863a++;
            aVar.mergeFrom(this, c4919x);
            a(0);
            this.f55863a--;
            if (e() != 0) {
                throw L.h();
            }
            j(iK);
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int x() throws IOException {
            int i10;
            int i11 = this.f55878i;
            int i12 = this.f55876g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f55875f;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f55878i = i13;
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
                    this.f55878i = i14;
                    return i10;
                }
            }
            return (int) P();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int z() throws IOException {
            return M();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC4892i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ByteBuffer f55881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f55882f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f55883g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f55884h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f55885i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f55886j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f55887k;
        public int l = Log.LOG_LEVEL_OFF;

        public c(ByteBuffer byteBuffer, boolean z10) {
            this.f55881e = byteBuffer;
            long j10 = R0.f55808c.j(R0.f55812g, byteBuffer);
            this.f55882f = j10;
            this.f55883g = ((long) byteBuffer.limit()) + j10;
            long jPosition = j10 + ((long) byteBuffer.position());
            this.f55884h = jPosition;
            this.f55885i = jPosition;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long A() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int B() throws IOException {
            return AbstractC4892i.c(x());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long C() throws IOException {
            return AbstractC4892i.d(L());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final String D() throws IOException {
            int iX = x();
            if (iX > 0) {
                long j10 = this.f55883g;
                long j11 = this.f55884h;
                if (iX <= ((int) (j10 - j11))) {
                    byte[] bArr = new byte[iX];
                    long j12 = iX;
                    R0.f55808c.c(j11, bArr, 0L, j12);
                    String str = new String(bArr, K.f55772a);
                    this.f55884h += j12;
                    return str;
                }
            }
            if (iX == 0) {
                return "";
            }
            if (iX < 0) {
                throw L.f();
            }
            throw L.h();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final String E() throws IOException {
            int iX = x();
            if (iX > 0) {
                long j10 = this.f55883g;
                long j11 = this.f55884h;
                if (iX <= ((int) (j10 - j11))) {
                    String strB = S0.b(this.f55881e, (int) (j11 - this.f55882f), iX);
                    this.f55884h += (long) iX;
                    return strB;
                }
            }
            if (iX == 0) {
                return "";
            }
            if (iX <= 0) {
                throw L.f();
            }
            throw L.h();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int F() throws IOException {
            if (g()) {
                this.f55887k = 0;
                return 0;
            }
            int iX = x();
            this.f55887k = iX;
            if ((iX >>> 3) != 0) {
                return iX;
            }
            throw L.b();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int G() throws IOException {
            return x();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long H() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean I(int i10) throws IOException {
            int iF;
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 == 0) {
                if (((int) (this.f55883g - this.f55884h)) >= 10) {
                    while (i12 < 10) {
                        long j10 = this.f55884h;
                        this.f55884h = j10 + 1;
                        if (R0.f55808c.e(j10) < 0) {
                            i12++;
                        }
                    }
                    throw L.e();
                }
                while (i12 < 10) {
                    long j11 = this.f55884h;
                    if (j11 == this.f55883g) {
                        throw L.h();
                    }
                    this.f55884h = j11 + 1;
                    if (R0.f55808c.e(j11) < 0) {
                        i12++;
                    }
                }
                throw L.e();
                return true;
            }
            if (i11 == 1) {
                O(8);
                return true;
            }
            if (i11 == 2) {
                O(x());
                return true;
            }
            if (i11 != 3) {
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw L.d();
                }
                O(4);
                return true;
            }
            do {
                iF = F();
                if (iF == 0) {
                    break;
                }
            } while (I(iF));
            a(((i10 >>> 3) << 3) | 4);
            return true;
        }

        public final int J() throws IOException {
            long j10 = this.f55884h;
            if (this.f55883g - j10 < 4) {
                throw L.h();
            }
            this.f55884h = 4 + j10;
            R0.e eVar = R0.f55808c;
            return ((eVar.e(j10 + 3) & 255) << 24) | (eVar.e(j10) & 255) | ((eVar.e(1 + j10) & 255) << 8) | ((eVar.e(2 + j10) & 255) << 16);
        }

        public final long K() throws IOException {
            long j10 = this.f55884h;
            if (this.f55883g - j10 < 8) {
                throw L.h();
            }
            this.f55884h = 8 + j10;
            R0.e eVar = R0.f55808c;
            return ((((long) eVar.e(j10 + 7)) & 255) << 56) | (((long) eVar.e(j10)) & 255) | ((((long) eVar.e(1 + j10)) & 255) << 8) | ((((long) eVar.e(2 + j10)) & 255) << 16) | ((((long) eVar.e(3 + j10)) & 255) << 24) | ((((long) eVar.e(4 + j10)) & 255) << 32) | ((((long) eVar.e(5 + j10)) & 255) << 40) | ((((long) eVar.e(6 + j10)) & 255) << 48);
        }

        public final long L() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10;
            long j13 = this.f55884h;
            if (this.f55883g != j13) {
                long j14 = 1 + j13;
                R0.e eVar = R0.f55808c;
                byte bE = eVar.e(j13);
                if (bE >= 0) {
                    this.f55884h = j14;
                    return bE;
                }
                if (this.f55883g - j14 >= 9) {
                    long j15 = 2 + j13;
                    int iE = (eVar.e(j14) << 7) ^ bE;
                    if (iE >= 0) {
                        long j16 = 3 + j13;
                        int iE2 = iE ^ (eVar.e(j15) << 14);
                        if (iE2 < 0) {
                            j15 = j13 + 4;
                            int iE3 = iE2 ^ (eVar.e(j16) << 21);
                            if (iE3 < 0) {
                                i10 = (-2080896) ^ iE3;
                            } else {
                                j16 = 5 + j13;
                                long jE = ((long) iE3) ^ (((long) eVar.e(j15)) << 28);
                                if (jE >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j17 = 6 + j13;
                                    long jE2 = jE ^ (((long) eVar.e(j16)) << 35);
                                    if (jE2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j16 = 7 + j13;
                                        jE = jE2 ^ (((long) eVar.e(j17)) << 42);
                                        if (jE >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j17 = 8 + j13;
                                            jE2 = jE ^ (((long) eVar.e(j16)) << 49);
                                            if (jE2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                long j18 = j13 + 9;
                                                long jE3 = (jE2 ^ (((long) eVar.e(j17)) << 56)) ^ 71499008037633920L;
                                                if (jE3 < 0) {
                                                    long j19 = j13 + 10;
                                                    if (eVar.e(j18) >= 0) {
                                                        j15 = j19;
                                                        j10 = jE3;
                                                    }
                                                } else {
                                                    j10 = jE3;
                                                    j15 = j18;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jE2;
                                    j15 = j17;
                                }
                                j10 = j12 ^ jE;
                            }
                            this.f55884h = j15;
                            return j10;
                        }
                        j10 = iE2 ^ 16256;
                        j15 = j16;
                        this.f55884h = j15;
                        return j10;
                    }
                    i10 = iE ^ (-128);
                    j10 = i10;
                    this.f55884h = j15;
                    return j10;
                }
            }
            return M();
        }

        public final long M() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                long j11 = this.f55884h;
                if (j11 == this.f55883g) {
                    throw L.h();
                }
                this.f55884h = 1 + j11;
                byte bE = R0.f55808c.e(j11);
                j10 |= ((long) (bE & 127)) << i10;
                if ((bE & 128) == 0) {
                    return j10;
                }
            }
            throw L.e();
        }

        public final void N() {
            long j10 = this.f55883g + ((long) this.f55886j);
            this.f55883g = j10;
            int i10 = (int) (j10 - this.f55885i);
            int i11 = this.l;
            if (i10 <= i11) {
                this.f55886j = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f55886j = i12;
            this.f55883g = j10 - ((long) i12);
        }

        public final void O(int i10) throws IOException {
            if (i10 >= 0) {
                long j10 = this.f55883g;
                long j11 = this.f55884h;
                if (i10 <= ((int) (j10 - j11))) {
                    this.f55884h = j11 + ((long) i10);
                    return;
                }
            }
            if (i10 >= 0) {
                throw L.h();
            }
            throw L.f();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void a(int i10) throws L {
            if (this.f55887k != i10) {
                throw L.a();
            }
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int e() {
            int i10 = this.l;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - f();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int f() {
            return (int) (this.f55884h - this.f55885i);
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean g() throws IOException {
            return this.f55884h == this.f55883g;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void j(int i10) {
            this.l = i10;
            N();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int k(int i10) throws L {
            if (i10 < 0) {
                throw L.f();
            }
            int iF = f() + i10;
            int i11 = this.l;
            if (iF > i11) {
                throw L.h();
            }
            this.l = iF;
            N();
            return i11;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final boolean l() throws IOException {
            return L() != 0;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final AbstractC4890h.C0647h m() throws IOException {
            int iX = x();
            if (iX > 0) {
                long j10 = this.f55883g;
                long j11 = this.f55884h;
                if (iX <= ((int) (j10 - j11))) {
                    byte[] bArr = new byte[iX];
                    long j12 = iX;
                    R0.f55808c.c(j11, bArr, 0L, j12);
                    this.f55884h += j12;
                    AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
                    return new AbstractC4890h.C0647h(bArr);
                }
            }
            if (iX == 0) {
                return AbstractC4890h.f55854b;
            }
            if (iX < 0) {
                throw L.f();
            }
            throw L.h();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final double n() throws IOException {
            return Double.longBitsToDouble(K());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int o() throws IOException {
            return x();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int p() throws IOException {
            return J();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long q() throws IOException {
            return K();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final float r() throws IOException {
            return Float.intBitsToFloat(J());
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void s(int i10, InterfaceC4889g0.a aVar, C4919x c4919x) throws IOException {
            b();
            this.f55863a++;
            aVar.mergeFrom(this, c4919x);
            a((i10 << 3) | 4);
            this.f55863a--;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int t() throws IOException {
            return x();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final long u() throws IOException {
            return L();
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final <T extends InterfaceC4889g0> T v(InterfaceC4912s0<T> interfaceC4912s0, C4919x c4919x) throws IOException {
            int iX = x();
            b();
            int iK = k(iX);
            this.f55863a++;
            T partialFrom = interfaceC4912s0.parsePartialFrom(this, c4919x);
            a(0);
            this.f55863a--;
            if (e() != 0) {
                throw L.h();
            }
            j(iK);
            return partialFrom;
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final void w(InterfaceC4889g0.a aVar, C4919x c4919x) throws IOException {
            int iX = x();
            b();
            int iK = k(iX);
            this.f55863a++;
            aVar.mergeFrom(this, c4919x);
            a(0);
            this.f55863a--;
            if (e() != 0) {
                throw L.h();
            }
            j(iK);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0099 A[PHI: r6
          0x0099: PHI (r6v7 long) = (r6v6 long), (r6v8 long), (r6v10 long) binds: [B:25:0x006d, B:29:0x0080, B:33:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
        
            if (r4.e(r8) < 0) goto L34;
         */
        @Override // com.google.protobuf.AbstractC4892i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int x() throws java.io.IOException {
            /*
                r12 = this;
                long r0 = r12.f55884h
                long r2 = r12.f55883g
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L93
            La:
                r2 = 1
                long r2 = r2 + r0
                com.google.protobuf.R0$e r4 = com.google.protobuf.R0.f55808c
                byte r5 = r4.e(r0)
                if (r5 < 0) goto L18
                r12.f55884h = r2
                return r5
            L18:
                long r6 = r12.f55883g
                long r6 = r6 - r2
                r8 = 9
                int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r6 >= 0) goto L23
                goto L93
            L23:
                r6 = 2
                long r6 = r6 + r0
                byte r2 = r4.e(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r5
                if (r2 >= 0) goto L33
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto La0
            L33:
                r10 = 3
                long r10 = r10 + r0
                byte r3 = r4.e(r6)
                int r3 = r3 << 14
                r2 = r2 ^ r3
                if (r2 < 0) goto L43
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L41:
                r6 = r10
                goto La0
            L43:
                r5 = 4
                long r6 = r0 + r5
                byte r3 = r4.e(r10)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L55
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto La0
            L55:
                r10 = 5
                long r10 = r10 + r0
                byte r3 = r4.e(r6)
                int r5 = r3 << 28
                r2 = r2 ^ r5
                r5 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r5
                if (r3 >= 0) goto L9e
                r5 = 6
                long r6 = r0 + r5
                byte r3 = r4.e(r10)
                if (r3 >= 0) goto L99
                r10 = 7
                long r10 = r10 + r0
                byte r3 = r4.e(r6)
                if (r3 >= 0) goto L9e
                r5 = 8
                long r6 = r0 + r5
                byte r3 = r4.e(r10)
                if (r3 >= 0) goto L99
                long r8 = r8 + r0
                byte r3 = r4.e(r6)
                if (r3 >= 0) goto L9b
                r5 = 10
                long r6 = r0 + r5
                byte r0 = r4.e(r8)
                if (r0 >= 0) goto L99
            L93:
                long r0 = r12.M()
                int r12 = (int) r0
                return r12
            L99:
                r0 = r2
                goto La0
            L9b:
                r0 = r2
                r6 = r8
                goto La0
            L9e:
                r0 = r2
                goto L41
            La0:
                r12.f55884h = r6
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.AbstractC4892i.c.x():int");
        }

        @Override // com.google.protobuf.AbstractC4892i
        public final int z() throws IOException {
            return J();
        }
    }

    public static int c(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long d(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static a h(byte[] bArr, int i10, int i11, boolean z10) {
        a aVar = new a(bArr, i10, i11, z10);
        try {
            aVar.k(i11);
            return aVar;
        } catch (L e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static AbstractC4892i i(InputStream inputStream) {
        if (inputStream != null) {
            return new b(inputStream);
        }
        byte[] bArr = K.f55774c;
        return h(bArr, 0, bArr.length, false);
    }

    public static int y(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw L.h();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw L.h();
            }
            if ((i14 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw L.e();
    }

    public abstract long A() throws IOException;

    public abstract int B() throws IOException;

    public abstract long C() throws IOException;

    public abstract String D() throws IOException;

    public abstract String E() throws IOException;

    public abstract int F() throws IOException;

    public abstract int G() throws IOException;

    public abstract long H() throws IOException;

    public abstract boolean I(int i10) throws IOException;

    public abstract void a(int i10) throws L;

    public final void b() throws L {
        if (this.f55863a >= this.f55864b) {
            throw new L("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
    }

    public abstract int e();

    public abstract int f();

    public abstract boolean g() throws IOException;

    public abstract void j(int i10);

    public abstract int k(int i10) throws L;

    public abstract boolean l() throws IOException;

    public abstract AbstractC4890h.C0647h m() throws IOException;

    public abstract double n() throws IOException;

    public abstract int o() throws IOException;

    public abstract int p() throws IOException;

    public abstract long q() throws IOException;

    public abstract float r() throws IOException;

    public abstract void s(int i10, InterfaceC4889g0.a aVar, C4919x c4919x) throws IOException;

    public abstract int t() throws IOException;

    public abstract long u() throws IOException;

    public abstract <T extends InterfaceC4889g0> T v(InterfaceC4912s0<T> interfaceC4912s0, C4919x c4919x) throws IOException;

    public abstract void w(InterfaceC4889g0.a aVar, C4919x c4919x) throws IOException;

    public abstract int x() throws IOException;

    public abstract int z() throws IOException;
}
