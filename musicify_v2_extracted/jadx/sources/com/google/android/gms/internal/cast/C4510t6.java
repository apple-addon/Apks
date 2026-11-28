package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4510t6 extends AbstractC4526v6 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f53320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f53321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f53322h;

    public C4510t6(byte[] bArr, int i10) {
        int length = bArr.length;
        if (((length - i10) | i10) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(J3.r.d(length, i10, "Array range is invalid. Buffer.length=", ", offset=0, length="));
        }
        this.f53320f = bArr;
        this.f53322h = 0;
        this.f53321g = i10;
    }

    public final void e(int i10, int i11) throws IOException {
        p((i10 << 3) | i11);
    }

    public final void f(int i10, int i11) throws IOException {
        p(i10 << 3);
        o(i11);
    }

    public final void g(int i10, int i11) throws IOException {
        p(i10 << 3);
        p(i11);
    }

    public final void h(int i10, int i11) throws IOException {
        p((i10 << 3) | 5);
        q(i11);
    }

    public final void i(int i10, long j10) throws IOException {
        p(i10 << 3);
        r(j10);
    }

    public final void j(int i10, long j10) throws IOException {
        p((i10 << 3) | 1);
        s(j10);
    }

    public final void k(int i10, boolean z10) throws IOException {
        p(i10 << 3);
        n(z10 ? (byte) 1 : (byte) 0);
    }

    public final void l(int i10, String str) throws IOException {
        p((i10 << 3) | 2);
        int i11 = this.f53322h;
        try {
            int iB = AbstractC4526v6.b(str.length() * 3);
            int iB2 = AbstractC4526v6.b(str.length());
            byte[] bArr = this.f53320f;
            int i12 = this.f53321g;
            if (iB2 != iB) {
                p(C4432k.a(str));
                int i13 = this.f53322h;
                this.f53322h = C4432k.b(str, bArr, i13, i12 - i13);
            } else {
                int i14 = i11 + iB2;
                this.f53322h = i14;
                int iB3 = C4432k.b(str, bArr, i14, i12 - i14);
                this.f53322h = i11;
                p((iB3 - i11) - iB2);
                this.f53322h = iB3;
            }
        } catch (C4424j e10) {
            this.f53322h = i11;
            AbstractC4526v6.f53347d.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e10);
            byte[] bytes = str.getBytes(Q6.f52973a);
            try {
                int length = bytes.length;
                p(length);
                t(length, bytes);
            } catch (IndexOutOfBoundsException e11) {
                throw new C4518u6(e11);
            }
        } catch (IndexOutOfBoundsException e12) {
            throw new C4518u6(e12);
        }
    }

    public final void m(int i10, AbstractC4502s6 abstractC4502s6) throws IOException {
        p((i10 << 3) | 2);
        p(abstractC4502s6.f());
        abstractC4502s6.n(this);
    }

    public final void n(byte b10) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f53322h;
        try {
            int i11 = i10 + 1;
            try {
                this.f53320f[i10] = b10;
                this.f53322h = i11;
            } catch (IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                i10 = i11;
                throw new C4518u6(i10, this.f53321g, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e11) {
            indexOutOfBoundsException = e11;
        }
    }

    public final void o(int i10) throws IOException {
        if (i10 >= 0) {
            p(i10);
        } else {
            r(i10);
        }
    }

    public final void p(int i10) throws IOException {
        int i11;
        int i12 = this.f53322h;
        while (true) {
            int i13 = i10 & (-128);
            byte[] bArr = this.f53320f;
            if (i13 == 0) {
                i11 = i12 + 1;
                bArr[i12] = (byte) i10;
                this.f53322h = i11;
                return;
            } else {
                i11 = i12 + 1;
                try {
                    bArr[i12] = (byte) (i10 | 128);
                    i10 >>>= 7;
                    i12 = i11;
                } catch (IndexOutOfBoundsException e10) {
                    throw new C4518u6(i11, this.f53321g, 1, e10);
                }
            }
            throw new C4518u6(i11, this.f53321g, 1, e10);
        }
    }

    public final void q(int i10) throws IOException {
        int i11 = this.f53322h;
        try {
            byte[] bArr = this.f53320f;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f53322h = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new C4518u6(i11, this.f53321g, 4, e10);
        }
    }

    public final void r(long j10) throws IOException {
        int i10;
        int i11 = this.f53322h;
        byte[] bArr = this.f53320f;
        boolean z10 = AbstractC4526v6.f53348e;
        int i12 = this.f53321g;
        if (!z10 || i12 - i11 < 10) {
            long j11 = j10;
            while ((j11 & (-128)) != 0) {
                i10 = i11 + 1;
                try {
                    bArr[i11] = (byte) (((int) j11) | 128);
                    j11 >>>= 7;
                    i11 = i10;
                } catch (IndexOutOfBoundsException e10) {
                    throw new C4518u6(i10, i12, 1, e10);
                }
            }
            i10 = i11 + 1;
            bArr[i11] = (byte) j11;
        } else {
            long j12 = j10;
            while ((j12 & (-128)) != 0) {
                C4416i.f53152c.a(bArr, C4416i.f53155f + ((long) i11), (byte) (((int) j12) | 128));
                j12 >>>= 7;
                i11++;
            }
            i10 = i11 + 1;
            C4416i.f53152c.a(bArr, C4416i.f53155f + ((long) i11), (byte) j12);
        }
        this.f53322h = i10;
    }

    public final void s(long j10) throws IOException {
        int i10 = this.f53322h;
        try {
            byte[] bArr = this.f53320f;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f53322h = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new C4518u6(i10, this.f53321g, 8, e10);
        }
    }

    public final void t(int i10, byte[] bArr) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.f53320f, this.f53322h, i10);
            this.f53322h += i10;
        } catch (IndexOutOfBoundsException e10) {
            throw new C4518u6(this.f53322h, this.f53321g, i10, e10);
        }
    }
}
