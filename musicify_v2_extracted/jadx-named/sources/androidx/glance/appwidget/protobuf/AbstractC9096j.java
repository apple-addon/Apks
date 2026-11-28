package androidx.glance.appwidget.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import p195J3.C2519q;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9096j {

    /* JADX INFO: renamed from: a */
    public int f31758a;

    /* JADX INFO: renamed from: b */
    public final int f31759b = 100;

    /* JADX INFO: renamed from: c */
    public final int f31760c = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: d */
    public C9098k f31761d;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9096j {

        /* JADX INFO: renamed from: e */
        public final byte[] f31762e;

        /* JADX INFO: renamed from: f */
        public int f31763f;

        /* JADX INFO: renamed from: g */
        public int f31764g;

        /* JADX INFO: renamed from: h */
        public int f31765h;

        /* JADX INFO: renamed from: i */
        public final int f31766i;

        /* JADX INFO: renamed from: j */
        public int f31767j;

        /* JADX INFO: renamed from: k */
        public int f31768k = Log.LOG_LEVEL_OFF;

        public a(byte[] bArr, int i10, int i11, boolean z10) {
            this.f31762e = bArr;
            this.f31763f = i11 + i10;
            this.f31765h = i10;
            this.f31766i = i10;
        }

        /* JADX INFO: renamed from: B */
        public final int m12562B() throws IOException {
            int i10 = this.f31765h;
            if (this.f31763f - i10 < 4) {
                throw C9053A.m12381g();
            }
            this.f31765h = i10 + 4;
            byte[] bArr = this.f31762e;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: C */
        public final long m12563C() throws IOException {
            int i10 = this.f31765h;
            if (this.f31763f - i10 < 8) {
                throw C9053A.m12381g();
            }
            this.f31765h = i10 + 8;
            byte[] bArr = this.f31762e;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        /* JADX INFO: renamed from: D */
        public final int m12564D() throws IOException {
            int i10;
            int i11 = this.f31765h;
            int i12 = this.f31763f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f31762e;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f31765h = i13;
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
                    this.f31765h = i14;
                    return i10;
                }
            }
            return (int) m12566F();
        }

        /* JADX INFO: renamed from: E */
        public final long m12565E() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f31765h;
            int i11 = this.f31763f;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f31762e;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f31765h = i12;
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
                    this.f31765h = i13;
                    return j10;
                }
            }
            return m12566F();
        }

        /* JADX INFO: renamed from: F */
        public final long m12566F() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.f31765h;
                if (i11 == this.f31763f) {
                    throw C9053A.m12381g();
                }
                this.f31765h = i11 + 1;
                byte b10 = this.f31762e[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw C9053A.m12378d();
        }

        /* JADX INFO: renamed from: G */
        public final void m12567G() {
            int i10 = this.f31763f + this.f31764g;
            this.f31763f = i10;
            int i11 = i10 - this.f31766i;
            int i12 = this.f31768k;
            if (i11 <= i12) {
                this.f31764g = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f31764g = i13;
            this.f31763f = i10 - i13;
        }

        /* JADX INFO: renamed from: H */
        public final void m12568H(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f31763f;
                int i12 = this.f31765h;
                if (i10 <= i11 - i12) {
                    this.f31765h = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw C9053A.m12381g();
            }
            throw C9053A.m12379e();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: a */
        public final void mo12538a(int i10) throws C9053A {
            if (this.f31767j != i10) {
                throw new C9053A("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: d */
        public final int mo12539d() {
            return this.f31765h - this.f31766i;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: e */
        public final boolean mo12540e() throws IOException {
            return this.f31765h == this.f31763f;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: f */
        public final void mo12541f(int i10) {
            this.f31768k = i10;
            m12567G();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: g */
        public final int mo12542g(int i10) throws C9053A {
            if (i10 < 0) {
                throw C9053A.m12379e();
            }
            int iMo12539d = mo12539d() + i10;
            if (iMo12539d < 0) {
                throw C9053A.m12380f();
            }
            int i11 = this.f31768k;
            if (iMo12539d > i11) {
                throw C9053A.m12381g();
            }
            this.f31768k = iMo12539d;
            m12567G();
            return i11;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: h */
        public final boolean mo12543h() throws IOException {
            return m12565E() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: i */
        public final AbstractC9094i.f mo12544i() throws IOException {
            byte[] bArrCopyOfRange;
            int iM12564D = m12564D();
            byte[] bArr = this.f31762e;
            if (iM12564D > 0) {
                int i10 = this.f31763f;
                int i11 = this.f31765h;
                if (iM12564D <= i10 - i11) {
                    AbstractC9094i.f fVarM12525f = AbstractC9094i.m12525f(bArr, i11, iM12564D);
                    this.f31765h += iM12564D;
                    return fVarM12525f;
                }
            }
            if (iM12564D == 0) {
                return AbstractC9094i.f31752b;
            }
            if (iM12564D > 0) {
                int i12 = this.f31763f;
                int i13 = this.f31765h;
                if (iM12564D <= i12 - i13) {
                    int i14 = iM12564D + i13;
                    this.f31765h = i14;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                } else {
                    if (iM12564D <= 0) {
                        throw C9053A.m12381g();
                    }
                    if (iM12564D == 0) {
                        throw C9053A.m12379e();
                    }
                    bArrCopyOfRange = C9123z.f31855b;
                }
            } else {
                if (iM12564D <= 0) {
                    throw C9053A.m12381g();
                }
                if (iM12564D == 0) {
                    throw C9053A.m12379e();
                }
                bArrCopyOfRange = C9123z.f31855b;
            }
            AbstractC9094i.f fVar = AbstractC9094i.f31752b;
            return new AbstractC9094i.f(bArrCopyOfRange);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: j */
        public final double mo12545j() throws IOException {
            return Double.longBitsToDouble(m12563C());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: k */
        public final int mo12546k() throws IOException {
            return m12564D();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: l */
        public final int mo12547l() throws IOException {
            return m12562B();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: m */
        public final long mo12548m() throws IOException {
            return m12563C();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: n */
        public final float mo12549n() throws IOException {
            return Float.intBitsToFloat(m12562B());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: o */
        public final int mo12550o() throws IOException {
            return m12564D();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: p */
        public final long mo12551p() throws IOException {
            return m12565E();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: q */
        public final int mo12552q() throws IOException {
            return m12562B();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: r */
        public final long mo12553r() throws IOException {
            return m12563C();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: s */
        public final int mo12554s() throws IOException {
            return AbstractC9096j.m12535b(m12564D());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: t */
        public final long mo12555t() throws IOException {
            return AbstractC9096j.m12536c(m12565E());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: u */
        public final String mo12556u() throws IOException {
            int iM12564D = m12564D();
            if (iM12564D > 0) {
                int i10 = this.f31763f;
                int i11 = this.f31765h;
                if (iM12564D <= i10 - i11) {
                    String str = new String(this.f31762e, i11, iM12564D, C9123z.f31854a);
                    this.f31765h += iM12564D;
                    return str;
                }
            }
            if (iM12564D == 0) {
                return "";
            }
            if (iM12564D < 0) {
                throw C9053A.m12379e();
            }
            throw C9053A.m12381g();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: v */
        public final String mo12557v() throws IOException {
            int iM12564D = m12564D();
            if (iM12564D > 0) {
                int i10 = this.f31763f;
                int i11 = this.f31765h;
                if (iM12564D <= i10 - i11) {
                    String strMo12731a = C9111q0.f31833a.mo12731a(this.f31762e, i11, iM12564D);
                    this.f31765h += iM12564D;
                    return strMo12731a;
                }
            }
            if (iM12564D == 0) {
                return "";
            }
            if (iM12564D <= 0) {
                throw C9053A.m12379e();
            }
            throw C9053A.m12381g();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: w */
        public final int mo12558w() throws IOException {
            if (mo12540e()) {
                this.f31767j = 0;
                return 0;
            }
            int iM12564D = m12564D();
            this.f31767j = iM12564D;
            if ((iM12564D >>> 3) != 0) {
                return iM12564D;
            }
            throw C9053A.m12375a();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: x */
        public final int mo12559x() throws IOException {
            return m12564D();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: y */
        public final long mo12560y() throws IOException {
            return m12565E();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: z */
        public final boolean mo12561z(int i10) throws IOException {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    m12568H(8);
                    return true;
                }
                if (i11 == 2) {
                    m12568H(m12564D());
                    return true;
                }
                if (i11 == 3) {
                    m12537A();
                    mo12538a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C9053A.m12377c();
                }
                m12568H(4);
                return true;
            }
            int i13 = this.f31763f - this.f31765h;
            byte[] bArr = this.f31762e;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f31765h;
                    this.f31765h = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw C9053A.m12378d();
            }
            while (i12 < 10) {
                int i15 = this.f31765h;
                if (i15 == this.f31763f) {
                    throw C9053A.m12381g();
                }
                this.f31765h = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw C9053A.m12378d();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC9096j {

        /* JADX INFO: renamed from: e */
        public final FileInputStream f31769e;

        /* JADX INFO: renamed from: f */
        public final byte[] f31770f;

        /* JADX INFO: renamed from: g */
        public int f31771g;

        /* JADX INFO: renamed from: h */
        public int f31772h;

        /* JADX INFO: renamed from: i */
        public int f31773i;

        /* JADX INFO: renamed from: j */
        public int f31774j;

        /* JADX INFO: renamed from: k */
        public int f31775k;

        /* JADX INFO: renamed from: l */
        public int f31776l = Log.LOG_LEVEL_OFF;

        public b(FileInputStream fileInputStream) {
            Charset charset = C9123z.f31854a;
            this.f31769e = fileInputStream;
            this.f31770f = new byte[4096];
            this.f31771g = 0;
            this.f31773i = 0;
            this.f31775k = 0;
        }

        /* JADX INFO: renamed from: B */
        public final byte[] m12569B(int i10) throws IOException {
            byte[] bArrM12570C = m12570C(i10);
            if (bArrM12570C != null) {
                return bArrM12570C;
            }
            int i11 = this.f31773i;
            int i12 = this.f31771g;
            int length = i12 - i11;
            this.f31775k += i12;
            this.f31773i = 0;
            this.f31771g = 0;
            ArrayList<byte[]> arrayListM12571D = m12571D(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f31770f, i11, bArr, 0, length);
            for (byte[] bArr2 : arrayListM12571D) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: C */
        public final byte[] m12570C(int i10) throws IOException {
            if (i10 == 0) {
                return C9123z.f31855b;
            }
            if (i10 < 0) {
                throw C9053A.m12379e();
            }
            int i11 = this.f31775k;
            int i12 = this.f31773i;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f31760c > 0) {
                throw new C9053A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            int i14 = this.f31776l;
            if (i13 > i14) {
                m12579L((i14 - i11) - i12);
                throw C9053A.m12381g();
            }
            int i15 = this.f31771g - i12;
            int i16 = i10 - i15;
            FileInputStream fileInputStream = this.f31769e;
            if (i16 >= 4096) {
                try {
                    if (i16 > fileInputStream.available()) {
                        return null;
                    }
                } catch (C9053A e10) {
                    e10.f31685a = true;
                    throw e10;
                }
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f31770f, this.f31773i, bArr, 0, i15);
            this.f31775k += this.f31771g;
            this.f31773i = 0;
            this.f31771g = 0;
            while (i15 < i10) {
                try {
                    int i17 = fileInputStream.read(bArr, i15, i10 - i15);
                    if (i17 == -1) {
                        throw C9053A.m12381g();
                    }
                    this.f31775k += i17;
                    i15 += i17;
                } catch (C9053A e11) {
                    e11.f31685a = true;
                    throw e11;
                }
            }
            return bArr;
        }

        /* JADX INFO: renamed from: D */
        public final ArrayList m12571D(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f31769e.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw C9053A.m12381g();
                    }
                    this.f31775k += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: E */
        public final int m12572E() throws IOException {
            int i10 = this.f31773i;
            if (this.f31771g - i10 < 4) {
                m12578K(4);
                i10 = this.f31773i;
            }
            this.f31773i = i10 + 4;
            byte[] bArr = this.f31770f;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: F */
        public final long m12573F() throws IOException {
            int i10 = this.f31773i;
            if (this.f31771g - i10 < 8) {
                m12578K(8);
                i10 = this.f31773i;
            }
            this.f31773i = i10 + 8;
            byte[] bArr = this.f31770f;
            return ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
        }

        /* JADX INFO: renamed from: G */
        public final int m12574G() throws IOException {
            int i10;
            int i11 = this.f31773i;
            int i12 = this.f31771g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f31770f;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f31773i = i13;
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
                    this.f31773i = i14;
                    return i10;
                }
            }
            return (int) m12576I();
        }

        /* JADX INFO: renamed from: H */
        public final long m12575H() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f31773i;
            int i11 = this.f31771g;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f31770f;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f31773i = i12;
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
                    this.f31773i = i13;
                    return j10;
                }
            }
            return m12576I();
        }

        /* JADX INFO: renamed from: I */
        public final long m12576I() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                if (this.f31773i == this.f31771g) {
                    m12578K(1);
                }
                int i11 = this.f31773i;
                this.f31773i = i11 + 1;
                byte b10 = this.f31770f[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw C9053A.m12378d();
        }

        /* JADX INFO: renamed from: J */
        public final void m12577J() {
            int i10 = this.f31771g + this.f31772h;
            this.f31771g = i10;
            int i11 = this.f31775k + i10;
            int i12 = this.f31776l;
            if (i11 <= i12) {
                this.f31772h = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f31772h = i13;
            this.f31771g = i10 - i13;
        }

        /* JADX INFO: renamed from: K */
        public final void m12578K(int i10) throws IOException {
            if (m12580M(i10)) {
                return;
            }
            if (i10 <= (this.f31760c - this.f31775k) - this.f31773i) {
                throw C9053A.m12381g();
            }
            throw new C9053A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }

        /* JADX INFO: renamed from: L */
        public final void m12579L(int i10) throws IOException {
            int i11 = this.f31771g;
            int i12 = this.f31773i;
            int i13 = i11 - i12;
            if (i10 <= i13 && i10 >= 0) {
                this.f31773i = i12 + i10;
                return;
            }
            FileInputStream fileInputStream = this.f31769e;
            if (i10 < 0) {
                throw C9053A.m12379e();
            }
            int i14 = this.f31775k;
            int i15 = i14 + i12;
            int i16 = i15 + i10;
            int i17 = this.f31776l;
            if (i16 > i17) {
                m12579L((i17 - i14) - i12);
                throw C9053A.m12381g();
            }
            this.f31775k = i15;
            this.f31771g = 0;
            this.f31773i = 0;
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
                    } catch (C9053A e10) {
                        e10.f31685a = true;
                        throw e10;
                    }
                } catch (Throwable th2) {
                    this.f31775k += i13;
                    m12577J();
                    throw th2;
                }
            }
            this.f31775k += i13;
            m12577J();
            if (i13 >= i10) {
                return;
            }
            int i18 = this.f31771g;
            int i19 = i18 - this.f31773i;
            this.f31773i = i18;
            m12578K(1);
            while (true) {
                int i20 = i10 - i19;
                int i21 = this.f31771g;
                if (i20 <= i21) {
                    this.f31773i = i20;
                    return;
                } else {
                    i19 += i21;
                    this.f31773i = i21;
                    m12578K(1);
                }
            }
        }

        /* JADX INFO: renamed from: M */
        public final boolean m12580M(int i10) throws IOException {
            int i11 = this.f31773i;
            int i12 = i11 + i10;
            int i13 = this.f31771g;
            if (i12 <= i13) {
                throw new IllegalStateException(C2519q.m4021d(i10, "refillBuffer() called when ", " bytes were already available in buffer"));
            }
            int i14 = this.f31775k;
            int i15 = this.f31760c;
            if (i10 <= (i15 - i14) - i11 && i14 + i11 + i10 <= this.f31776l) {
                byte[] bArr = this.f31770f;
                if (i11 > 0) {
                    if (i13 > i11) {
                        System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                    }
                    this.f31775k += i11;
                    this.f31771g -= i11;
                    this.f31773i = 0;
                }
                int i16 = this.f31771g;
                int iMin = Math.min(bArr.length - i16, (i15 - this.f31775k) - i16);
                FileInputStream fileInputStream = this.f31769e;
                try {
                    int i17 = fileInputStream.read(bArr, i16, iMin);
                    if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
                    }
                    if (i17 > 0) {
                        this.f31771g += i17;
                        m12577J();
                        if (this.f31771g >= i10) {
                            return true;
                        }
                        return m12580M(i10);
                    }
                } catch (C9053A e10) {
                    e10.f31685a = true;
                    throw e10;
                }
            }
            return false;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: a */
        public final void mo12538a(int i10) throws C9053A {
            if (this.f31774j != i10) {
                throw new C9053A("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: d */
        public final int mo12539d() {
            return this.f31775k + this.f31773i;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: e */
        public final boolean mo12540e() throws IOException {
            return this.f31773i == this.f31771g && !m12580M(1);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: f */
        public final void mo12541f(int i10) {
            this.f31776l = i10;
            m12577J();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: g */
        public final int mo12542g(int i10) throws C9053A {
            if (i10 < 0) {
                throw C9053A.m12379e();
            }
            int i11 = this.f31775k + this.f31773i + i10;
            if (i11 < 0) {
                throw C9053A.m12380f();
            }
            int i12 = this.f31776l;
            if (i11 > i12) {
                throw C9053A.m12381g();
            }
            this.f31776l = i11;
            m12577J();
            return i12;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: h */
        public final boolean mo12543h() throws IOException {
            return m12575H() != 0;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: i */
        public final AbstractC9094i.f mo12544i() throws IOException {
            int iM12574G = m12574G();
            int i10 = this.f31771g;
            int i11 = this.f31773i;
            int i12 = i10 - i11;
            byte[] bArr = this.f31770f;
            if (iM12574G <= i12 && iM12574G > 0) {
                AbstractC9094i.f fVarM12525f = AbstractC9094i.m12525f(bArr, i11, iM12574G);
                this.f31773i += iM12574G;
                return fVarM12525f;
            }
            if (iM12574G == 0) {
                return AbstractC9094i.f31752b;
            }
            if (iM12574G < 0) {
                throw C9053A.m12379e();
            }
            byte[] bArrM12570C = m12570C(iM12574G);
            if (bArrM12570C != null) {
                return AbstractC9094i.m12525f(bArrM12570C, 0, bArrM12570C.length);
            }
            int i13 = this.f31773i;
            int i14 = this.f31771g;
            int length = i14 - i13;
            this.f31775k += i14;
            this.f31773i = 0;
            this.f31771g = 0;
            ArrayList<byte[]> arrayListM12571D = m12571D(iM12574G - length);
            byte[] bArr2 = new byte[iM12574G];
            System.arraycopy(bArr, i13, bArr2, 0, length);
            for (byte[] bArr3 : arrayListM12571D) {
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            AbstractC9094i.f fVar = AbstractC9094i.f31752b;
            return new AbstractC9094i.f(bArr2);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: j */
        public final double mo12545j() throws IOException {
            return Double.longBitsToDouble(m12573F());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: k */
        public final int mo12546k() throws IOException {
            return m12574G();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: l */
        public final int mo12547l() throws IOException {
            return m12572E();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: m */
        public final long mo12548m() throws IOException {
            return m12573F();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: n */
        public final float mo12549n() throws IOException {
            return Float.intBitsToFloat(m12572E());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: o */
        public final int mo12550o() throws IOException {
            return m12574G();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: p */
        public final long mo12551p() throws IOException {
            return m12575H();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: q */
        public final int mo12552q() throws IOException {
            return m12572E();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: r */
        public final long mo12553r() throws IOException {
            return m12573F();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: s */
        public final int mo12554s() throws IOException {
            return AbstractC9096j.m12535b(m12574G());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: t */
        public final long mo12555t() throws IOException {
            return AbstractC9096j.m12536c(m12575H());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: u */
        public final String mo12556u() throws IOException {
            int iM12574G = m12574G();
            byte[] bArr = this.f31770f;
            if (iM12574G > 0) {
                int i10 = this.f31771g;
                int i11 = this.f31773i;
                if (iM12574G <= i10 - i11) {
                    String str = new String(bArr, i11, iM12574G, C9123z.f31854a);
                    this.f31773i += iM12574G;
                    return str;
                }
            }
            if (iM12574G == 0) {
                return "";
            }
            if (iM12574G < 0) {
                throw C9053A.m12379e();
            }
            if (iM12574G > this.f31771g) {
                return new String(m12569B(iM12574G), C9123z.f31854a);
            }
            m12578K(iM12574G);
            String str2 = new String(bArr, this.f31773i, iM12574G, C9123z.f31854a);
            this.f31773i += iM12574G;
            return str2;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: v */
        public final String mo12557v() throws IOException {
            int iM12574G = m12574G();
            int i10 = this.f31773i;
            int i11 = this.f31771g;
            int i12 = i11 - i10;
            byte[] bArrM12569B = this.f31770f;
            if (iM12574G <= i12 && iM12574G > 0) {
                this.f31773i = i10 + iM12574G;
            } else {
                if (iM12574G == 0) {
                    return "";
                }
                if (iM12574G < 0) {
                    throw C9053A.m12379e();
                }
                i10 = 0;
                if (iM12574G <= i11) {
                    m12578K(iM12574G);
                    this.f31773i = iM12574G;
                } else {
                    bArrM12569B = m12569B(iM12574G);
                }
            }
            return C9111q0.f31833a.mo12731a(bArrM12569B, i10, iM12574G);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: w */
        public final int mo12558w() throws IOException {
            if (mo12540e()) {
                this.f31774j = 0;
                return 0;
            }
            int iM12574G = m12574G();
            this.f31774j = iM12574G;
            if ((iM12574G >>> 3) != 0) {
                return iM12574G;
            }
            throw C9053A.m12375a();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: x */
        public final int mo12559x() throws IOException {
            return m12574G();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: y */
        public final long mo12560y() throws IOException {
            return m12575H();
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9096j
        /* JADX INFO: renamed from: z */
        public final boolean mo12561z(int i10) throws IOException {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    m12579L(8);
                    return true;
                }
                if (i11 == 2) {
                    m12579L(m12574G());
                    return true;
                }
                if (i11 == 3) {
                    m12537A();
                    mo12538a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw C9053A.m12377c();
                }
                m12579L(4);
                return true;
            }
            int i13 = this.f31771g - this.f31773i;
            byte[] bArr = this.f31770f;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f31773i;
                    this.f31773i = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw C9053A.m12378d();
            }
            while (i12 < 10) {
                if (this.f31773i == this.f31771g) {
                    m12578K(1);
                }
                int i15 = this.f31773i;
                this.f31773i = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw C9053A.m12378d();
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m12535b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    /* JADX INFO: renamed from: c */
    public static long m12536c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    /* JADX INFO: renamed from: A */
    public final void m12537A() throws IOException {
        boolean zMo12561z;
        do {
            int iMo12558w = mo12558w();
            if (iMo12558w == 0) {
                return;
            }
            int i10 = this.f31758a;
            if (i10 >= this.f31759b) {
                throw new C9053A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f31758a = i10 + 1;
            zMo12561z = mo12561z(iMo12558w);
            this.f31758a--;
        } while (zMo12561z);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo12538a(int i10) throws C9053A;

    /* JADX INFO: renamed from: d */
    public abstract int mo12539d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo12540e() throws IOException;

    /* JADX INFO: renamed from: f */
    public abstract void mo12541f(int i10);

    /* JADX INFO: renamed from: g */
    public abstract int mo12542g(int i10) throws C9053A;

    /* JADX INFO: renamed from: h */
    public abstract boolean mo12543h() throws IOException;

    /* JADX INFO: renamed from: i */
    public abstract AbstractC9094i.f mo12544i() throws IOException;

    /* JADX INFO: renamed from: j */
    public abstract double mo12545j() throws IOException;

    /* JADX INFO: renamed from: k */
    public abstract int mo12546k() throws IOException;

    /* JADX INFO: renamed from: l */
    public abstract int mo12547l() throws IOException;

    /* JADX INFO: renamed from: m */
    public abstract long mo12548m() throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract float mo12549n() throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract int mo12550o() throws IOException;

    /* JADX INFO: renamed from: p */
    public abstract long mo12551p() throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract int mo12552q() throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract long mo12553r() throws IOException;

    /* JADX INFO: renamed from: s */
    public abstract int mo12554s() throws IOException;

    /* JADX INFO: renamed from: t */
    public abstract long mo12555t() throws IOException;

    /* JADX INFO: renamed from: u */
    public abstract String mo12556u() throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract String mo12557v() throws IOException;

    /* JADX INFO: renamed from: w */
    public abstract int mo12558w() throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract int mo12559x() throws IOException;

    /* JADX INFO: renamed from: y */
    public abstract long mo12560y() throws IOException;

    /* JADX INFO: renamed from: z */
    public abstract boolean mo12561z(int i10) throws IOException;
}
