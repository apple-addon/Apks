package androidx.datastore.preferences.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import p195J3.C2519q;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8932i {

    /* JADX INFO: renamed from: a */
    public int f31128a;

    /* JADX INFO: renamed from: b */
    public final int f31129b = 100;

    /* JADX INFO: renamed from: c */
    public final int f31130c = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: d */
    public C8934j f31131d;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC8932i {

        /* JADX INFO: renamed from: e */
        public final byte[] f31132e;

        /* JADX INFO: renamed from: f */
        public int f31133f;

        /* JADX INFO: renamed from: g */
        public int f31134g;

        /* JADX INFO: renamed from: h */
        public int f31135h;

        /* JADX INFO: renamed from: i */
        public final int f31136i;

        /* JADX INFO: renamed from: j */
        public int f31137j;

        /* JADX INFO: renamed from: k */
        public int f31138k = Log.LOG_LEVEL_OFF;

        public a(byte[] bArr, int i10, int i11, boolean z10) {
            this.f31132e = bArr;
            this.f31133f = i11 + i10;
            this.f31135h = i10;
            this.f31136i = i10;
        }

        /* JADX INFO: renamed from: A */
        public final long m11881A() throws IOException {
            int i10 = this.f31135h;
            if (this.f31133f - i10 < 8) {
                throw C8960z.m12089e();
            }
            this.f31135h = i10 + 8;
            byte[] bArr = this.f31132e;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        /* JADX INFO: renamed from: B */
        public final int m11882B() throws IOException {
            int i10;
            int i11 = this.f31135h;
            int i12 = this.f31133f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f31132e;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f31135h = i13;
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
                    this.f31135h = i14;
                    return i10;
                }
            }
            return (int) m11884D();
        }

        /* JADX INFO: renamed from: C */
        public final long m11883C() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f31135h;
            int i11 = this.f31133f;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f31132e;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f31135h = i12;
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
                    this.f31135h = i13;
                    return j10;
                }
            }
            return m11884D();
        }

        /* JADX INFO: renamed from: D */
        public final long m11884D() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.f31135h;
                if (i11 == this.f31133f) {
                    throw C8960z.m12089e();
                }
                this.f31135h = i11 + 1;
                byte b10 = this.f31132e[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw C8960z.m12087c();
        }

        /* JADX INFO: renamed from: E */
        public final void m11885E() {
            int i10 = this.f31133f + this.f31134g;
            this.f31133f = i10;
            int i11 = i10 - this.f31136i;
            int i12 = this.f31138k;
            if (i11 <= i12) {
                this.f31134g = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f31134g = i13;
            this.f31133f = i10 - i13;
        }

        /* JADX INFO: renamed from: F */
        public final void m11886F(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f31133f;
                int i12 = this.f31135h;
                if (i10 <= i11 - i12) {
                    this.f31135h = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C8960z.m12089e();
            }
            throw C8960z.m12088d();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: a */
        public final void mo11856a(int i10) throws C8960z {
            if (this.f31137j != i10) {
                throw new C8960z("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: b */
        public final int mo11857b() {
            return this.f31135h - this.f31136i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: c */
        public final boolean mo11858c() throws IOException {
            return this.f31135h == this.f31133f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: d */
        public final void mo11859d(int i10) {
            this.f31138k = i10;
            m11885E();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: e */
        public final int mo11860e(int i10) throws C8960z {
            if (i10 < 0) {
                throw C8960z.m12088d();
            }
            int iMo11857b = mo11857b() + i10;
            if (iMo11857b < 0) {
                throw new C8960z("Failed to parse the message.");
            }
            int i11 = this.f31138k;
            if (iMo11857b > i11) {
                throw C8960z.m12089e();
            }
            this.f31138k = iMo11857b;
            m11885E();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: f */
        public final boolean mo11861f() throws IOException {
            return m11883C() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: g */
        public final AbstractC8930h.f mo11862g() throws IOException {
            byte[] bArrCopyOfRange;
            int iM11882B = m11882B();
            byte[] bArr = this.f31132e;
            if (iM11882B > 0) {
                int i10 = this.f31133f;
                int i11 = this.f31135h;
                if (iM11882B <= i10 - i11) {
                    AbstractC8930h.f fVarM11846f = AbstractC8930h.m11846f(bArr, i11, iM11882B);
                    this.f31135h += iM11882B;
                    return fVarM11846f;
                }
            }
            if (iM11882B == 0) {
                return AbstractC8930h.f31122b;
            }
            if (iM11882B > 0) {
                int i12 = this.f31133f;
                int i13 = this.f31135h;
                if (iM11882B <= i12 - i13) {
                    int i14 = iM11882B + i13;
                    this.f31135h = i14;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                } else {
                    if (iM11882B <= 0) {
                        throw C8960z.m12089e();
                    }
                    if (iM11882B == 0) {
                        throw C8960z.m12088d();
                    }
                    bArrCopyOfRange = C8959y.f31225b;
                }
            } else {
                if (iM11882B <= 0) {
                    throw C8960z.m12089e();
                }
                if (iM11882B == 0) {
                    throw C8960z.m12088d();
                }
                bArrCopyOfRange = C8959y.f31225b;
            }
            AbstractC8930h.f fVar = AbstractC8930h.f31122b;
            return new AbstractC8930h.f(bArrCopyOfRange);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: h */
        public final double mo11863h() throws IOException {
            return Double.longBitsToDouble(m11881A());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: i */
        public final int mo11864i() throws IOException {
            return m11882B();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: j */
        public final int mo11865j() throws IOException {
            return m11887z();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: k */
        public final long mo11866k() throws IOException {
            return m11881A();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: l */
        public final float mo11867l() throws IOException {
            return Float.intBitsToFloat(m11887z());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: m */
        public final int mo11868m() throws IOException {
            return m11882B();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: n */
        public final long mo11869n() throws IOException {
            return m11883C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: o */
        public final int mo11870o() throws IOException {
            return m11887z();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: p */
        public final long mo11871p() throws IOException {
            return m11881A();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: q */
        public final int mo11872q() throws IOException {
            int iM11882B = m11882B();
            return (-(iM11882B & 1)) ^ (iM11882B >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: r */
        public final long mo11873r() throws IOException {
            long jM11883C = m11883C();
            return (-(jM11883C & 1)) ^ (jM11883C >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: s */
        public final String mo11874s() throws IOException {
            int iM11882B = m11882B();
            if (iM11882B > 0) {
                int i10 = this.f31133f;
                int i11 = this.f31135h;
                if (iM11882B <= i10 - i11) {
                    String str = new String(this.f31132e, i11, iM11882B, C8959y.f31224a);
                    this.f31135h += iM11882B;
                    return str;
                }
            }
            if (iM11882B == 0) {
                return "";
            }
            if (iM11882B < 0) {
                throw C8960z.m12088d();
            }
            throw C8960z.m12089e();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: t */
        public final String mo11875t() throws IOException {
            int iM11882B = m11882B();
            if (iM11882B > 0) {
                int i10 = this.f31133f;
                int i11 = this.f31135h;
                if (iM11882B <= i10 - i11) {
                    String strMo12050a = C8947p0.f31204a.mo12050a(this.f31132e, i11, iM11882B);
                    this.f31135h += iM11882B;
                    return strMo12050a;
                }
            }
            if (iM11882B == 0) {
                return "";
            }
            if (iM11882B <= 0) {
                throw C8960z.m12088d();
            }
            throw C8960z.m12089e();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: u */
        public final int mo11876u() throws IOException {
            if (mo11858c()) {
                this.f31137j = 0;
                return 0;
            }
            int iM11882B = m11882B();
            this.f31137j = iM11882B;
            if ((iM11882B >>> 3) != 0) {
                return iM11882B;
            }
            throw new C8960z("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: v */
        public final int mo11877v() throws IOException {
            return m11882B();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: w */
        public final long mo11878w() throws IOException {
            return m11883C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: x */
        public final boolean mo11879x(int i10) throws IOException {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    m11886F(8);
                    return true;
                }
                if (i11 == 2) {
                    m11886F(m11882B());
                    return true;
                }
                if (i11 == 3) {
                    m11880y();
                    mo11856a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C8960z.m12086b();
                }
                m11886F(4);
                return true;
            }
            int i13 = this.f31133f - this.f31135h;
            byte[] bArr = this.f31132e;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f31135h;
                    this.f31135h = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw C8960z.m12087c();
            }
            while (i12 < 10) {
                int i15 = this.f31135h;
                if (i15 == this.f31133f) {
                    throw C8960z.m12089e();
                }
                this.f31135h = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw C8960z.m12087c();
            return true;
        }

        /* JADX INFO: renamed from: z */
        public final int m11887z() throws IOException {
            int i10 = this.f31135h;
            if (this.f31133f - i10 < 4) {
                throw C8960z.m12089e();
            }
            this.f31135h = i10 + 4;
            byte[] bArr = this.f31132e;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC8932i {

        /* JADX INFO: renamed from: e */
        public final FileInputStream f31139e;

        /* JADX INFO: renamed from: f */
        public final byte[] f31140f;

        /* JADX INFO: renamed from: g */
        public int f31141g;

        /* JADX INFO: renamed from: h */
        public int f31142h;

        /* JADX INFO: renamed from: i */
        public int f31143i;

        /* JADX INFO: renamed from: j */
        public int f31144j;

        /* JADX INFO: renamed from: k */
        public int f31145k;

        /* JADX INFO: renamed from: l */
        public int f31146l = Log.LOG_LEVEL_OFF;

        public b(FileInputStream fileInputStream) {
            Charset charset = C8959y.f31224a;
            this.f31139e = fileInputStream;
            this.f31140f = new byte[4096];
            this.f31141g = 0;
            this.f31143i = 0;
            this.f31145k = 0;
        }

        /* JADX INFO: renamed from: A */
        public final byte[] m11888A(int i10) throws IOException {
            if (i10 == 0) {
                return C8959y.f31225b;
            }
            if (i10 < 0) {
                throw C8960z.m12088d();
            }
            int i11 = this.f31145k;
            int i12 = this.f31143i;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f31130c > 0) {
                throw new C8960z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            int i14 = this.f31146l;
            if (i13 > i14) {
                m11897J((i14 - i11) - i12);
                throw C8960z.m12089e();
            }
            int i15 = this.f31141g - i12;
            int i16 = i10 - i15;
            FileInputStream fileInputStream = this.f31139e;
            if (i16 >= 4096) {
                try {
                    if (i16 > fileInputStream.available()) {
                        return null;
                    }
                } catch (C8960z e10) {
                    e10.f31226a = true;
                    throw e10;
                }
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f31140f, this.f31143i, bArr, 0, i15);
            this.f31145k += this.f31141g;
            this.f31143i = 0;
            this.f31141g = 0;
            while (i15 < i10) {
                try {
                    int i17 = fileInputStream.read(bArr, i15, i10 - i15);
                    if (i17 == -1) {
                        throw C8960z.m12089e();
                    }
                    this.f31145k += i17;
                    i15 += i17;
                } catch (C8960z e11) {
                    e11.f31226a = true;
                    throw e11;
                }
            }
            return bArr;
        }

        /* JADX INFO: renamed from: B */
        public final ArrayList m11889B(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f31139e.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw C8960z.m12089e();
                    }
                    this.f31145k += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: C */
        public final int m11890C() throws IOException {
            int i10 = this.f31143i;
            if (this.f31141g - i10 < 4) {
                m11896I(4);
                i10 = this.f31143i;
            }
            this.f31143i = i10 + 4;
            byte[] bArr = this.f31140f;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: D */
        public final long m11891D() throws IOException {
            int i10 = this.f31143i;
            if (this.f31141g - i10 < 8) {
                m11896I(8);
                i10 = this.f31143i;
            }
            this.f31143i = i10 + 8;
            byte[] bArr = this.f31140f;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        /* JADX INFO: renamed from: E */
        public final int m11892E() throws IOException {
            int i10;
            int i11 = this.f31143i;
            int i12 = this.f31141g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f31140f;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f31143i = i13;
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
                    this.f31143i = i14;
                    return i10;
                }
            }
            return (int) m11894G();
        }

        /* JADX INFO: renamed from: F */
        public final long m11893F() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f31143i;
            int i11 = this.f31141g;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f31140f;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f31143i = i12;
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
                    this.f31143i = i13;
                    return j10;
                }
            }
            return m11894G();
        }

        /* JADX INFO: renamed from: G */
        public final long m11894G() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                if (this.f31143i == this.f31141g) {
                    m11896I(1);
                }
                int i11 = this.f31143i;
                this.f31143i = i11 + 1;
                byte b10 = this.f31140f[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw C8960z.m12087c();
        }

        /* JADX INFO: renamed from: H */
        public final void m11895H() {
            int i10 = this.f31141g + this.f31142h;
            this.f31141g = i10;
            int i11 = this.f31145k + i10;
            int i12 = this.f31146l;
            if (i11 <= i12) {
                this.f31142h = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f31142h = i13;
            this.f31141g = i10 - i13;
        }

        /* JADX INFO: renamed from: I */
        public final void m11896I(int i10) throws IOException {
            if (m11898K(i10)) {
                return;
            }
            if (i10 <= (this.f31130c - this.f31145k) - this.f31143i) {
                throw C8960z.m12089e();
            }
            throw new C8960z("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }

        /* JADX INFO: renamed from: J */
        public final void m11897J(int i10) throws IOException {
            int i11 = this.f31141g;
            int i12 = this.f31143i;
            int i13 = i11 - i12;
            if (i10 <= i13 && i10 >= 0) {
                this.f31143i = i12 + i10;
                return;
            }
            FileInputStream fileInputStream = this.f31139e;
            if (i10 < 0) {
                throw C8960z.m12088d();
            }
            int i14 = this.f31145k;
            int i15 = i14 + i12;
            int i16 = i15 + i10;
            int i17 = this.f31146l;
            if (i16 > i17) {
                m11897J((i17 - i14) - i12);
                throw C8960z.m12089e();
            }
            this.f31145k = i15;
            this.f31141g = 0;
            this.f31143i = 0;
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
                    } catch (C8960z e10) {
                        e10.f31226a = true;
                        throw e10;
                    }
                } catch (Throwable th2) {
                    this.f31145k += i13;
                    m11895H();
                    throw th2;
                }
            }
            this.f31145k += i13;
            m11895H();
            if (i13 >= i10) {
                return;
            }
            int i18 = this.f31141g;
            int i19 = i18 - this.f31143i;
            this.f31143i = i18;
            m11896I(1);
            while (true) {
                int i20 = i10 - i19;
                int i21 = this.f31141g;
                if (i20 <= i21) {
                    this.f31143i = i20;
                    return;
                } else {
                    i19 += i21;
                    this.f31143i = i21;
                    m11896I(1);
                }
            }
        }

        /* JADX INFO: renamed from: K */
        public final boolean m11898K(int i10) throws IOException {
            int i11 = this.f31143i;
            int i12 = i11 + i10;
            int i13 = this.f31141g;
            if (i12 <= i13) {
                throw new IllegalStateException(C2519q.m4021d(i10, "refillBuffer() called when ", " bytes were already available in buffer"));
            }
            int i14 = this.f31145k;
            int i15 = this.f31130c;
            if (i10 <= (i15 - i14) - i11 && i14 + i11 + i10 <= this.f31146l) {
                byte[] bArr = this.f31140f;
                if (i11 > 0) {
                    if (i13 > i11) {
                        System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                    }
                    this.f31145k += i11;
                    this.f31141g -= i11;
                    this.f31143i = 0;
                }
                int i16 = this.f31141g;
                int iMin = Math.min(bArr.length - i16, (i15 - this.f31145k) - i16);
                FileInputStream fileInputStream = this.f31139e;
                try {
                    int i17 = fileInputStream.read(bArr, i16, iMin);
                    if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
                    }
                    if (i17 > 0) {
                        this.f31141g += i17;
                        m11895H();
                        if (this.f31141g >= i10) {
                            return true;
                        }
                        return m11898K(i10);
                    }
                } catch (C8960z e10) {
                    e10.f31226a = true;
                    throw e10;
                }
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: a */
        public final void mo11856a(int i10) throws C8960z {
            if (this.f31144j != i10) {
                throw new C8960z("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: b */
        public final int mo11857b() {
            return this.f31145k + this.f31143i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: c */
        public final boolean mo11858c() throws IOException {
            return this.f31143i == this.f31141g && !m11898K(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: d */
        public final void mo11859d(int i10) {
            this.f31146l = i10;
            m11895H();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: e */
        public final int mo11860e(int i10) throws C8960z {
            if (i10 < 0) {
                throw C8960z.m12088d();
            }
            int i11 = this.f31145k + this.f31143i + i10;
            if (i11 < 0) {
                throw new C8960z("Failed to parse the message.");
            }
            int i12 = this.f31146l;
            if (i11 > i12) {
                throw C8960z.m12089e();
            }
            this.f31146l = i11;
            m11895H();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: f */
        public final boolean mo11861f() throws IOException {
            return m11893F() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: g */
        public final AbstractC8930h.f mo11862g() throws IOException {
            int iM11892E = m11892E();
            int i10 = this.f31141g;
            int i11 = this.f31143i;
            int i12 = i10 - i11;
            byte[] bArr = this.f31140f;
            if (iM11892E <= i12 && iM11892E > 0) {
                AbstractC8930h.f fVarM11846f = AbstractC8930h.m11846f(bArr, i11, iM11892E);
                this.f31143i += iM11892E;
                return fVarM11846f;
            }
            if (iM11892E == 0) {
                return AbstractC8930h.f31122b;
            }
            if (iM11892E < 0) {
                throw C8960z.m12088d();
            }
            byte[] bArrM11888A = m11888A(iM11892E);
            if (bArrM11888A != null) {
                return AbstractC8930h.m11846f(bArrM11888A, 0, bArrM11888A.length);
            }
            int i13 = this.f31143i;
            int i14 = this.f31141g;
            int length = i14 - i13;
            this.f31145k += i14;
            this.f31143i = 0;
            this.f31141g = 0;
            ArrayList<byte[]> arrayListM11889B = m11889B(iM11892E - length);
            byte[] bArr2 = new byte[iM11892E];
            System.arraycopy(bArr, i13, bArr2, 0, length);
            for (byte[] bArr3 : arrayListM11889B) {
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            AbstractC8930h.f fVar = AbstractC8930h.f31122b;
            return new AbstractC8930h.f(bArr2);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: h */
        public final double mo11863h() throws IOException {
            return Double.longBitsToDouble(m11891D());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: i */
        public final int mo11864i() throws IOException {
            return m11892E();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: j */
        public final int mo11865j() throws IOException {
            return m11890C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: k */
        public final long mo11866k() throws IOException {
            return m11891D();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: l */
        public final float mo11867l() throws IOException {
            return Float.intBitsToFloat(m11890C());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: m */
        public final int mo11868m() throws IOException {
            return m11892E();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: n */
        public final long mo11869n() throws IOException {
            return m11893F();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: o */
        public final int mo11870o() throws IOException {
            return m11890C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: p */
        public final long mo11871p() throws IOException {
            return m11891D();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: q */
        public final int mo11872q() throws IOException {
            int iM11892E = m11892E();
            return (-(iM11892E & 1)) ^ (iM11892E >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: r */
        public final long mo11873r() throws IOException {
            long jM11893F = m11893F();
            return (-(jM11893F & 1)) ^ (jM11893F >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: s */
        public final String mo11874s() throws IOException {
            int iM11892E = m11892E();
            byte[] bArr = this.f31140f;
            if (iM11892E > 0) {
                int i10 = this.f31141g;
                int i11 = this.f31143i;
                if (iM11892E <= i10 - i11) {
                    String str = new String(bArr, i11, iM11892E, C8959y.f31224a);
                    this.f31143i += iM11892E;
                    return str;
                }
            }
            if (iM11892E == 0) {
                return "";
            }
            if (iM11892E < 0) {
                throw C8960z.m12088d();
            }
            if (iM11892E > this.f31141g) {
                return new String(m11899z(iM11892E), C8959y.f31224a);
            }
            m11896I(iM11892E);
            String str2 = new String(bArr, this.f31143i, iM11892E, C8959y.f31224a);
            this.f31143i += iM11892E;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: t */
        public final String mo11875t() throws IOException {
            int iM11892E = m11892E();
            int i10 = this.f31143i;
            int i11 = this.f31141g;
            int i12 = i11 - i10;
            byte[] bArrM11899z = this.f31140f;
            if (iM11892E <= i12 && iM11892E > 0) {
                this.f31143i = i10 + iM11892E;
            } else {
                if (iM11892E == 0) {
                    return "";
                }
                if (iM11892E < 0) {
                    throw C8960z.m12088d();
                }
                i10 = 0;
                if (iM11892E <= i11) {
                    m11896I(iM11892E);
                    this.f31143i = iM11892E;
                } else {
                    bArrM11899z = m11899z(iM11892E);
                }
            }
            return C8947p0.f31204a.mo12050a(bArrM11899z, i10, iM11892E);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: u */
        public final int mo11876u() throws IOException {
            if (mo11858c()) {
                this.f31144j = 0;
                return 0;
            }
            int iM11892E = m11892E();
            this.f31144j = iM11892E;
            if ((iM11892E >>> 3) != 0) {
                return iM11892E;
            }
            throw new C8960z("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: v */
        public final int mo11877v() throws IOException {
            return m11892E();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: w */
        public final long mo11878w() throws IOException {
            return m11893F();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8932i
        /* JADX INFO: renamed from: x */
        public final boolean mo11879x(int i10) throws IOException {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    m11897J(8);
                    return true;
                }
                if (i11 == 2) {
                    m11897J(m11892E());
                    return true;
                }
                if (i11 == 3) {
                    m11880y();
                    mo11856a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C8960z.m12086b();
                }
                m11897J(4);
                return true;
            }
            int i13 = this.f31141g - this.f31143i;
            byte[] bArr = this.f31140f;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f31143i;
                    this.f31143i = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw C8960z.m12087c();
            }
            while (i12 < 10) {
                if (this.f31143i == this.f31141g) {
                    m11896I(1);
                }
                int i15 = this.f31143i;
                this.f31143i = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw C8960z.m12087c();
            return true;
        }

        /* JADX INFO: renamed from: z */
        public final byte[] m11899z(int i10) throws IOException {
            byte[] bArrM11888A = m11888A(i10);
            if (bArrM11888A != null) {
                return bArrM11888A;
            }
            int i11 = this.f31143i;
            int i12 = this.f31141g;
            int length = i12 - i11;
            this.f31145k += i12;
            this.f31143i = 0;
            this.f31141g = 0;
            ArrayList<byte[]> arrayListM11889B = m11889B(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f31140f, i11, bArr, 0, length);
            for (byte[] bArr2 : arrayListM11889B) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo11856a(int i10) throws C8960z;

    /* JADX INFO: renamed from: b */
    public abstract int mo11857b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo11858c() throws IOException;

    /* JADX INFO: renamed from: d */
    public abstract void mo11859d(int i10);

    /* JADX INFO: renamed from: e */
    public abstract int mo11860e(int i10) throws C8960z;

    /* JADX INFO: renamed from: f */
    public abstract boolean mo11861f() throws IOException;

    /* JADX INFO: renamed from: g */
    public abstract AbstractC8930h.f mo11862g() throws IOException;

    /* JADX INFO: renamed from: h */
    public abstract double mo11863h() throws IOException;

    /* JADX INFO: renamed from: i */
    public abstract int mo11864i() throws IOException;

    /* JADX INFO: renamed from: j */
    public abstract int mo11865j() throws IOException;

    /* JADX INFO: renamed from: k */
    public abstract long mo11866k() throws IOException;

    /* JADX INFO: renamed from: l */
    public abstract float mo11867l() throws IOException;

    /* JADX INFO: renamed from: m */
    public abstract int mo11868m() throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract long mo11869n() throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract int mo11870o() throws IOException;

    /* JADX INFO: renamed from: p */
    public abstract long mo11871p() throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract int mo11872q() throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract long mo11873r() throws IOException;

    /* JADX INFO: renamed from: s */
    public abstract String mo11874s() throws IOException;

    /* JADX INFO: renamed from: t */
    public abstract String mo11875t() throws IOException;

    /* JADX INFO: renamed from: u */
    public abstract int mo11876u() throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract int mo11877v() throws IOException;

    /* JADX INFO: renamed from: w */
    public abstract long mo11878w() throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract boolean mo11879x(int i10) throws IOException;

    /* JADX INFO: renamed from: y */
    public final void m11880y() throws IOException {
        boolean zMo11879x;
        do {
            int iMo11876u = mo11876u();
            if (iMo11876u == 0) {
                return;
            }
            int i10 = this.f31128a;
            if (i10 >= this.f31129b) {
                throw new C8960z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f31128a = i10 + 1;
            zMo11879x = mo11879x(iMo11876u);
            this.f31128a--;
        } while (zMo11879x);
    }
}
