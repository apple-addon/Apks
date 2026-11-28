package com.google.android.gms.internal.measurement;

import de.AbstractC18125f;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import p150H.C1787a;
import p195J3.C2503i;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17147e3 extends AbstractC18125f {

    /* JADX INFO: renamed from: c */
    public static final Logger f55166c = Logger.getLogger(AbstractC17147e3.class.getName());

    /* JADX INFO: renamed from: d */
    public static final boolean f55167d = C17234q4.f55309e;

    /* JADX INFO: renamed from: b */
    public C17163g3 f55168b;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC17147e3 {

        /* JADX INFO: renamed from: e */
        public final byte[] f55169e;

        /* JADX INFO: renamed from: f */
        public final int f55170f;

        /* JADX INFO: renamed from: g */
        public int f55171g;

        public a(byte[] bArr, int i10) {
            if (((bArr.length - i10) | i10) < 0) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException(C2521r.m4025d(bArr.length, i10, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            }
            this.f55169e = bArr;
            this.f55171g = 0;
            this.f55170f = i10;
        }

        /* JADX INFO: renamed from: A1 */
        public final void m21427A1(int i10) throws IOException {
            if (i10 >= 0) {
                m21431E1(i10);
            } else {
                m21430D1(i10);
            }
        }

        /* JADX INFO: renamed from: B1 */
        public final void m21428B1(int i10, int i11) throws IOException {
            m21432F1(i10, 0);
            m21427A1(i11);
        }

        /* JADX INFO: renamed from: C1 */
        public final void m21429C1(int i10, long j10) throws IOException {
            m21432F1(i10, 0);
            m21430D1(j10);
        }

        /* JADX INFO: renamed from: D1 */
        public final void m21430D1(long j10) throws IOException {
            int i10;
            int i11 = this.f55171g;
            boolean z10 = AbstractC17147e3.f55167d;
            byte[] bArr = this.f55169e;
            if (!z10 || m21434o1() < 10) {
                while ((j10 & (-128)) != 0) {
                    i10 = i11 + 1;
                    try {
                        bArr[i11] = (byte) (((int) j10) | 128);
                        j10 >>>= 7;
                        i11 = i10;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new b(i10, this.f55170f, 1, e10);
                    }
                }
                i10 = i11 + 1;
                bArr[i11] = (byte) j10;
            } else {
                while ((j10 & (-128)) != 0) {
                    C17234q4.f55307c.mo21657c(bArr, C17234q4.f55310f + ((long) i11), (byte) (((int) j10) | 128));
                    j10 >>>= 7;
                    i11++;
                }
                i10 = i11 + 1;
                C17234q4.f55307c.mo21657c(bArr, C17234q4.f55310f + ((long) i11), (byte) j10);
            }
            this.f55171g = i10;
        }

        /* JADX INFO: renamed from: E1 */
        public final void m21431E1(int i10) throws IOException {
            int i11;
            int i12 = this.f55171g;
            while (true) {
                int i13 = i10 & (-128);
                byte[] bArr = this.f55169e;
                if (i13 == 0) {
                    i11 = i12 + 1;
                    bArr[i12] = (byte) i10;
                    this.f55171g = i11;
                    return;
                } else {
                    i11 = i12 + 1;
                    try {
                        bArr[i12] = (byte) (i10 | 128);
                        i10 >>>= 7;
                        i12 = i11;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new b(i11, this.f55170f, 1, e10);
                    }
                }
                throw new b(i11, this.f55170f, 1, e10);
            }
        }

        /* JADX INFO: renamed from: F1 */
        public final void m21432F1(int i10, int i11) throws IOException {
            m21431E1((i10 << 3) | i11);
        }

        /* JADX INFO: renamed from: G1 */
        public final void m21433G1(int i10, int i11) throws IOException {
            m21432F1(i10, 0);
            m21431E1(i11);
        }

        /* JADX INFO: renamed from: o1 */
        public final int m21434o1() {
            return this.f55170f - this.f55171g;
        }

        /* JADX INFO: renamed from: q1 */
        public final void m21435q1(byte b10) throws IOException {
            int i10 = this.f55171g;
            try {
                int i11 = i10 + 1;
                try {
                    this.f55169e[i10] = b10;
                    this.f55171g = i11;
                } catch (IndexOutOfBoundsException e10) {
                    e = e10;
                    i10 = i11;
                    throw new b(i10, this.f55170f, 1, e);
                }
            } catch (IndexOutOfBoundsException e11) {
                e = e11;
            }
        }

        /* JADX INFO: renamed from: r1 */
        public final void m21436r1(int i10) throws IOException {
            int i11 = this.f55171g;
            try {
                byte[] bArr = this.f55169e;
                bArr[i11] = (byte) i10;
                bArr[i11 + 1] = (byte) (i10 >> 8);
                bArr[i11 + 2] = (byte) (i10 >> 16);
                bArr[i11 + 3] = i10 >> 24;
                this.f55171g = i11 + 4;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(i11, this.f55170f, 4, e10);
            }
        }

        /* JADX INFO: renamed from: t1 */
        public final void m21437t1(int i10, int i11) throws IOException {
            m21432F1(i10, 5);
            m21436r1(i11);
        }

        /* JADX INFO: renamed from: u1 */
        public final void m21438u1(int i10, long j10) throws IOException {
            m21432F1(i10, 1);
            m21442y1(j10);
        }

        /* JADX INFO: renamed from: v1 */
        public final void m21439v1(int i10, AbstractC17093X2 abstractC17093X2) throws IOException {
            m21432F1(i10, 2);
            m21431E1(abstractC17093X2.mo21383r());
            abstractC17093X2.mo21381n(this);
        }

        /* JADX INFO: renamed from: w1 */
        public final void m21440w1(int i10, String str) throws IOException {
            m21432F1(i10, 2);
            int i11 = this.f55171g;
            try {
                int iM21425m1 = AbstractC17147e3.m21425m1(str.length() * 3);
                int iM21425m2 = AbstractC17147e3.m21425m1(str.length());
                byte[] bArr = this.f55169e;
                if (iM21425m2 != iM21425m1) {
                    m21431E1(C17248s4.m21688a(str));
                    this.f55171g = C17248s4.m21689b(str, bArr, this.f55171g, m21434o1());
                    return;
                }
                int i12 = i11 + iM21425m2;
                this.f55171g = i12;
                int iM21689b = C17248s4.m21689b(str, bArr, i12, m21434o1());
                this.f55171g = i11;
                m21431E1((iM21689b - i11) - iM21425m2);
                this.f55171g = iM21689b;
            } catch (C17276w4 e10) {
                this.f55171g = i11;
                AbstractC17147e3.f55166c.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e10);
                byte[] bytes = str.getBytes(C17268v3.f55346a);
                try {
                    m21431E1(bytes.length);
                    m21443z1(bytes, 0, bytes.length);
                } catch (IndexOutOfBoundsException e11) {
                    throw new b(e11);
                }
            } catch (IndexOutOfBoundsException e12) {
                throw new b(e12);
            }
        }

        /* JADX INFO: renamed from: x1 */
        public final void m21441x1(int i10, boolean z10) throws IOException {
            m21432F1(i10, 0);
            m21435q1(z10 ? (byte) 1 : (byte) 0);
        }

        /* JADX INFO: renamed from: y1 */
        public final void m21442y1(long j10) throws IOException {
            int i10 = this.f55171g;
            try {
                byte[] bArr = this.f55169e;
                bArr[i10] = (byte) j10;
                bArr[i10 + 1] = (byte) (j10 >> 8);
                bArr[i10 + 2] = (byte) (j10 >> 16);
                bArr[i10 + 3] = (byte) (j10 >> 24);
                bArr[i10 + 4] = (byte) (j10 >> 32);
                bArr[i10 + 5] = (byte) (j10 >> 40);
                bArr[i10 + 6] = (byte) (j10 >> 48);
                bArr[i10 + 7] = (byte) (j10 >> 56);
                this.f55171g = i10 + 8;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(i10, this.f55170f, 8, e10);
            }
        }

        /* JADX INFO: renamed from: z1 */
        public final void m21443z1(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f55169e, this.f55171g, i11);
                this.f55171g += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new b(this.f55171g, this.f55170f, i11, e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends IOException {
        public b(IndexOutOfBoundsException indexOutOfBoundsException) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public b(int i10, int i11, int i12, IndexOutOfBoundsException indexOutOfBoundsException) {
            Locale locale = Locale.US;
            StringBuilder sbM3021g = C1787a.m3021g(i10, "Pos: ", ", limit: ");
            sbM3021g.append(i11);
            sbM3021g.append(", len: ");
            sbM3021g.append(i12);
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbM3021g.toString()), indexOutOfBoundsException);
        }
    }

    public AbstractC17147e3() {
        super(12);
    }

    @Deprecated
    /* JADX INFO: renamed from: h1 */
    public static int m21420h1(int i10, InterfaceC17066T3 interfaceC17066T3, InterfaceC17156f4 interfaceC17156f4) {
        return ((AbstractC17045Q2) interfaceC17066T3).mo21244d(interfaceC17156f4) + (m21425m1(i10 << 3) << 1);
    }

    /* JADX INFO: renamed from: i1 */
    public static int m21421i1(String str) {
        int length;
        try {
            length = C17248s4.m21688a(str);
        } catch (C17276w4 unused) {
            length = str.getBytes(C17268v3.f55346a).length;
        }
        return m21425m1(length) + length;
    }

    /* JADX INFO: renamed from: j1 */
    public static int m21422j1(int i10, AbstractC17093X2 abstractC17093X2) {
        int iM21425m1 = m21425m1(i10 << 3);
        int iMo21383r = abstractC17093X2.mo21383r();
        return C2503i.m3994a(iMo21383r, iMo21383r, iM21425m1);
    }

    /* JADX INFO: renamed from: k1 */
    public static int m21423k1(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: l1 */
    public static int m21424l1(int i10) {
        return m21425m1(i10 << 3);
    }

    /* JADX INFO: renamed from: m1 */
    public static int m21425m1(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: n1 */
    public static int m21426n1(int i10, int i11) {
        return m21425m1(i11) + m21425m1(i10 << 3);
    }
}
