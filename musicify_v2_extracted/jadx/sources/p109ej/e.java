package p109ej;

import J3.C1358q;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f57366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57368c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OutputStream f57369d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends IOException {
    }

    public e(OutputStream outputStream, byte[] bArr) {
        this.f57369d = outputStream;
        this.f57366a = bArr;
        this.f57367b = bArr.length;
    }

    public static int a(int i10, int i11) {
        return c(i11) + h(i10);
    }

    public static int b(int i10, int i11) {
        return c(i11) + h(i10);
    }

    public static int c(int i10) {
        if (i10 >= 0) {
            return f(i10);
        }
        return 10;
    }

    public static int d(int i10, p pVar) {
        return e(pVar) + h(i10);
    }

    public static int e(p pVar) {
        int serializedSize = pVar.getSerializedSize();
        return f(serializedSize) + serializedSize;
    }

    public static int f(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int g(long j10) {
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (((-16384) & j10) == 0) {
            return 2;
        }
        if (((-2097152) & j10) == 0) {
            return 3;
        }
        if (((-268435456) & j10) == 0) {
            return 4;
        }
        if (((-34359738368L) & j10) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j10) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j10) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j10) == 0) {
            return 8;
        }
        return (j10 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int h(int i10) {
        return f(i10 << 3);
    }

    public static e j(OutputStream outputStream, int i10) {
        return new e(outputStream, new byte[i10]);
    }

    public final void i() throws IOException {
        if (this.f57369d != null) {
            k();
        }
    }

    public final void k() throws IOException {
        OutputStream outputStream = this.f57369d;
        if (outputStream == null) {
            throw new a("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
        outputStream.write(this.f57366a, 0, this.f57368c);
        this.f57368c = 0;
    }

    public final void l(int i10, int i11) throws IOException {
        x(i10, 0);
        n(i11);
    }

    public final void m(int i10, int i11) throws IOException {
        x(i10, 0);
        n(i11);
    }

    public final void n(int i10) throws IOException {
        if (i10 >= 0) {
            v(i10);
        } else {
            w(i10);
        }
    }

    public final void o(int i10, p pVar) throws IOException {
        x(i10, 2);
        p(pVar);
    }

    public final void p(p pVar) throws IOException {
        v(pVar.getSerializedSize());
        pVar.a(this);
    }

    public final void q(int i10) throws IOException {
        byte b10 = (byte) i10;
        if (this.f57368c == this.f57367b) {
            k();
        }
        int i11 = this.f57368c;
        this.f57368c = i11 + 1;
        this.f57366a[i11] = b10;
    }

    public final void r(c cVar) throws IOException {
        int size = cVar.size();
        int i10 = this.f57368c;
        int i11 = this.f57367b;
        int i12 = i11 - i10;
        byte[] bArr = this.f57366a;
        if (i12 >= size) {
            cVar.f(0, i10, size, bArr);
            this.f57368c += size;
            return;
        }
        cVar.f(0, i10, i12, bArr);
        int i13 = size - i12;
        this.f57368c = i11;
        k();
        if (i13 <= i11) {
            cVar.f(i12, 0, i13, bArr);
            this.f57368c = i13;
        } else {
            if (i12 < 0) {
                throw new IndexOutOfBoundsException(C1358q.b(30, i12, "Source offset < 0: "));
            }
            if (i13 < 0) {
                throw new IndexOutOfBoundsException(C1358q.b(23, i13, "Length < 0: "));
            }
            int i14 = i12 + i13;
            if (i14 > cVar.size()) {
                throw new IndexOutOfBoundsException(C1358q.b(39, i14, "Source end offset exceeded: "));
            }
            if (i13 > 0) {
                cVar.F(this.f57369d, i12, i13);
            }
        }
    }

    public final void s(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i10 = this.f57368c;
        int i11 = this.f57367b;
        int i12 = i11 - i10;
        byte[] bArr2 = this.f57366a;
        if (i12 >= length) {
            System.arraycopy(bArr, 0, bArr2, i10, length);
            this.f57368c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i10, i12);
        int i13 = length - i12;
        this.f57368c = i11;
        k();
        if (i13 > i11) {
            this.f57369d.write(bArr, i12, i13);
        } else {
            System.arraycopy(bArr, i12, bArr2, 0, i13);
            this.f57368c = i13;
        }
    }

    public final void t(int i10) throws IOException {
        q(i10 & 255);
        q((i10 >> 8) & 255);
        q((i10 >> 16) & 255);
        q((i10 >> 24) & 255);
    }

    public final void u(long j10) throws IOException {
        q(((int) j10) & 255);
        q(((int) (j10 >> 8)) & 255);
        q(((int) (j10 >> 16)) & 255);
        q(((int) (j10 >> 24)) & 255);
        q(((int) (j10 >> 32)) & 255);
        q(((int) (j10 >> 40)) & 255);
        q(((int) (j10 >> 48)) & 255);
        q(((int) (j10 >> 56)) & 255);
    }

    public final void v(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            q((i10 & 127) | 128);
            i10 >>>= 7;
        }
        q(i10);
    }

    public final void w(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            q((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        q((int) j10);
    }

    public final void x(int i10, int i11) throws IOException {
        v((i10 << 3) | i11);
    }
}
