package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16876t6 extends AbstractC16894v6 {

    /* JADX INFO: renamed from: f */
    public final byte[] f54761f;

    /* JADX INFO: renamed from: g */
    public final int f54762g;

    /* JADX INFO: renamed from: h */
    public int f54763h;

    public C16876t6(byte[] bArr, int i10) {
        int length = bArr.length;
        if (((length - i10) | i10) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(C2521r.m4025d(length, i10, "Array range is invalid. Buffer.length=", ", offset=0, length="));
        }
        this.f54761f = bArr;
        this.f54763h = 0;
        this.f54762g = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m20689e(int i10, int i11) throws IOException {
        m20700p((i10 << 3) | i11);
    }

    /* JADX INFO: renamed from: f */
    public final void m20690f(int i10, int i11) throws IOException {
        m20700p(i10 << 3);
        m20699o(i11);
    }

    /* JADX INFO: renamed from: g */
    public final void m20691g(int i10, int i11) throws IOException {
        m20700p(i10 << 3);
        m20700p(i11);
    }

    /* JADX INFO: renamed from: h */
    public final void m20692h(int i10, int i11) throws IOException {
        m20700p((i10 << 3) | 5);
        m20701q(i11);
    }

    /* JADX INFO: renamed from: i */
    public final void m20693i(int i10, long j10) throws IOException {
        m20700p(i10 << 3);
        m20702r(j10);
    }

    /* JADX INFO: renamed from: j */
    public final void m20694j(int i10, long j10) throws IOException {
        m20700p((i10 << 3) | 1);
        m20703s(j10);
    }

    /* JADX INFO: renamed from: k */
    public final void m20695k(int i10, boolean z10) throws IOException {
        m20700p(i10 << 3);
        m20698n(z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: l */
    public final void m20696l(int i10, String str) throws IOException {
        m20700p((i10 << 3) | 2);
        int i11 = this.f54763h;
        try {
            int iM20712b = AbstractC16894v6.m20712b(str.length() * 3);
            int iM20712b2 = AbstractC16894v6.m20712b(str.length());
            byte[] bArr = this.f54761f;
            int i12 = this.f54762g;
            if (iM20712b2 != iM20712b) {
                m20700p(C16788k.m20575a(str));
                int i13 = this.f54763h;
                this.f54763h = C16788k.m20576b(str, bArr, i13, i12 - i13);
            } else {
                int i14 = i11 + iM20712b2;
                this.f54763h = i14;
                int iM20576b = C16788k.m20576b(str, bArr, i14, i12 - i14);
                this.f54763h = i11;
                m20700p((iM20576b - i11) - iM20712b2);
                this.f54763h = iM20576b;
            }
        } catch (C16779j e10) {
            this.f54763h = i11;
            AbstractC16894v6.f54788d.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e10);
            byte[] bytes = str.getBytes(C16626Q6.f54409a);
            try {
                int length = bytes.length;
                m20700p(length);
                m20704t(length, bytes);
            } catch (IndexOutOfBoundsException e11) {
                throw new C16885u6(e11);
            }
        } catch (IndexOutOfBoundsException e12) {
            throw new C16885u6(e12);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m20697m(int i10, AbstractC16867s6 abstractC16867s6) throws IOException {
        m20700p((i10 << 3) | 2);
        m20700p(abstractC16867s6.mo20635f());
        abstractC16867s6.mo20646n(this);
    }

    /* JADX INFO: renamed from: n */
    public final void m20698n(byte b10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f54763h;
        try {
            int i11 = i10 + 1;
            try {
                this.f54761f[i10] = b10;
                this.f54763h = i11;
            } catch (IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                i10 = i11;
                throw new C16885u6(i10, this.f54762g, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e11) {
            indexOutOfBoundsException = e11;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m20699o(int i10) throws IOException {
        if (i10 >= 0) {
            m20700p(i10);
        } else {
            m20702r(i10);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m20700p(int i10) throws IOException {
        int i11;
        int i12 = this.f54763h;
        while (true) {
            int i13 = i10 & (-128);
            byte[] bArr = this.f54761f;
            if (i13 == 0) {
                i11 = i12 + 1;
                bArr[i12] = (byte) i10;
                this.f54763h = i11;
                return;
            } else {
                i11 = i12 + 1;
                try {
                    bArr[i12] = (byte) (i10 | 128);
                    i10 >>>= 7;
                    i12 = i11;
                } catch (IndexOutOfBoundsException e10) {
                    throw new C16885u6(i11, this.f54762g, 1, e10);
                }
            }
            throw new C16885u6(i11, this.f54762g, 1, e10);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m20701q(int i10) throws IOException {
        int i11 = this.f54763h;
        try {
            byte[] bArr = this.f54761f;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f54763h = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new C16885u6(i11, this.f54762g, 4, e10);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m20702r(long j10) throws IOException {
        int i10;
        int i11 = this.f54763h;
        byte[] bArr = this.f54761f;
        boolean z10 = AbstractC16894v6.f54789e;
        int i12 = this.f54762g;
        if (!z10 || i12 - i11 < 10) {
            long j11 = j10;
            while ((j11 & (-128)) != 0) {
                i10 = i11 + 1;
                try {
                    bArr[i11] = (byte) (((int) j11) | 128);
                    j11 >>>= 7;
                    i11 = i10;
                } catch (IndexOutOfBoundsException e10) {
                    throw new C16885u6(i10, i12, 1, e10);
                }
            }
            i10 = i11 + 1;
            bArr[i11] = (byte) j11;
        } else {
            long j12 = j10;
            while ((j12 & (-128)) != 0) {
                C16770i.f54591c.mo20523a(bArr, C16770i.f54594f + ((long) i11), (byte) (((int) j12) | 128));
                j12 >>>= 7;
                i11++;
            }
            i10 = i11 + 1;
            C16770i.f54591c.mo20523a(bArr, C16770i.f54594f + ((long) i11), (byte) j12);
        }
        this.f54763h = i10;
    }

    /* JADX INFO: renamed from: s */
    public final void m20703s(long j10) throws IOException {
        int i10 = this.f54763h;
        try {
            byte[] bArr = this.f54761f;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f54763h = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new C16885u6(i10, this.f54762g, 8, e10);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m20704t(int i10, byte[] bArr) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.f54761f, this.f54763h, i10);
            this.f54763h += i10;
        } catch (IndexOutOfBoundsException e10) {
            throw new C16885u6(this.f54763h, this.f54762g, i10, e10);
        }
    }
}
