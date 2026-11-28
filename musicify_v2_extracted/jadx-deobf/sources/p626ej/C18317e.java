package p626ej;

import java.io.IOException;
import java.io.OutputStream;
import p195J3.C2519q;

/* JADX INFO: renamed from: ej.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18317e {

    /* JADX INFO: renamed from: a */
    public final byte[] f58887a;

    /* JADX INFO: renamed from: b */
    public final int f58888b;

    /* JADX INFO: renamed from: c */
    public int f58889c = 0;

    /* JADX INFO: renamed from: d */
    public final OutputStream f58890d;

    /* JADX INFO: renamed from: ej.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends IOException {
    }

    public C18317e(OutputStream outputStream, byte[] bArr) {
        this.f58890d = outputStream;
        this.f58887a = bArr;
        this.f58888b = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public static int m24375a(int i10, int i11) {
        return m24377c(i11) + m24382h(i10);
    }

    /* JADX INFO: renamed from: b */
    public static int m24376b(int i10, int i11) {
        return m24377c(i11) + m24382h(i10);
    }

    /* JADX INFO: renamed from: c */
    public static int m24377c(int i10) {
        if (i10 >= 0) {
            return m24380f(i10);
        }
        return 10;
    }

    /* JADX INFO: renamed from: d */
    public static int m24378d(int i10, InterfaceC18328p interfaceC18328p) {
        return m24379e(interfaceC18328p) + m24382h(i10);
    }

    /* JADX INFO: renamed from: e */
    public static int m24379e(InterfaceC18328p interfaceC18328p) {
        int serializedSize = interfaceC18328p.getSerializedSize();
        return m24380f(serializedSize) + serializedSize;
    }

    /* JADX INFO: renamed from: f */
    public static int m24380f(int i10) {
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

    /* JADX INFO: renamed from: g */
    public static int m24381g(long j10) {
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

    /* JADX INFO: renamed from: h */
    public static int m24382h(int i10) {
        return m24380f(i10 << 3);
    }

    /* JADX INFO: renamed from: j */
    public static C18317e m24383j(OutputStream outputStream, int i10) {
        return new C18317e(outputStream, new byte[i10]);
    }

    /* JADX INFO: renamed from: i */
    public final void m24384i() throws IOException {
        if (this.f58890d != null) {
            m24385k();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m24385k() throws IOException {
        OutputStream outputStream = this.f58890d;
        if (outputStream == null) {
            throw new a("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
        outputStream.write(this.f58887a, 0, this.f58889c);
        this.f58889c = 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m24386l(int i10, int i11) throws IOException {
        m24398x(i10, 0);
        m24388n(i11);
    }

    /* JADX INFO: renamed from: m */
    public final void m24387m(int i10, int i11) throws IOException {
        m24398x(i10, 0);
        m24388n(i11);
    }

    /* JADX INFO: renamed from: n */
    public final void m24388n(int i10) throws IOException {
        if (i10 >= 0) {
            m24396v(i10);
        } else {
            m24397w(i10);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m24389o(int i10, InterfaceC18328p interfaceC18328p) throws IOException {
        m24398x(i10, 2);
        m24390p(interfaceC18328p);
    }

    /* JADX INFO: renamed from: p */
    public final void m24390p(InterfaceC18328p interfaceC18328p) throws IOException {
        m24396v(interfaceC18328p.getSerializedSize());
        interfaceC18328p.mo10459a(this);
    }

    /* JADX INFO: renamed from: q */
    public final void m24391q(int i10) throws IOException {
        byte b10 = (byte) i10;
        if (this.f58889c == this.f58888b) {
            m24385k();
        }
        int i11 = this.f58889c;
        this.f58889c = i11 + 1;
        this.f58887a[i11] = b10;
    }

    /* JADX INFO: renamed from: r */
    public final void m24392r(AbstractC18315c abstractC18315c) throws IOException {
        int size = abstractC18315c.size();
        int i10 = this.f58889c;
        int i11 = this.f58888b;
        int i12 = i11 - i10;
        byte[] bArr = this.f58887a;
        if (i12 >= size) {
            abstractC18315c.m24346f(0, i10, size, bArr);
            this.f58889c += size;
            return;
        }
        abstractC18315c.m24346f(0, i10, i12, bArr);
        int i13 = size - i12;
        this.f58889c = i11;
        m24385k();
        if (i13 <= i11) {
            abstractC18315c.m24346f(i12, 0, i13, bArr);
            this.f58889c = i13;
        } else {
            if (i12 < 0) {
                throw new IndexOutOfBoundsException(C2519q.m4020b(30, i12, "Source offset < 0: "));
            }
            if (i13 < 0) {
                throw new IndexOutOfBoundsException(C2519q.m4020b(23, i13, "Length < 0: "));
            }
            int i14 = i12 + i13;
            if (i14 > abstractC18315c.size()) {
                throw new IndexOutOfBoundsException(C2519q.m4020b(39, i14, "Source end offset exceeded: "));
            }
            if (i13 > 0) {
                abstractC18315c.mo24344F(this.f58890d, i12, i13);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m24393s(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i10 = this.f58889c;
        int i11 = this.f58888b;
        int i12 = i11 - i10;
        byte[] bArr2 = this.f58887a;
        if (i12 >= length) {
            System.arraycopy(bArr, 0, bArr2, i10, length);
            this.f58889c += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i10, i12);
        int i13 = length - i12;
        this.f58889c = i11;
        m24385k();
        if (i13 > i11) {
            this.f58890d.write(bArr, i12, i13);
        } else {
            System.arraycopy(bArr, i12, bArr2, 0, i13);
            this.f58889c = i13;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m24394t(int i10) throws IOException {
        m24391q(i10 & 255);
        m24391q((i10 >> 8) & 255);
        m24391q((i10 >> 16) & 255);
        m24391q((i10 >> 24) & 255);
    }

    /* JADX INFO: renamed from: u */
    public final void m24395u(long j10) throws IOException {
        m24391q(((int) j10) & 255);
        m24391q(((int) (j10 >> 8)) & 255);
        m24391q(((int) (j10 >> 16)) & 255);
        m24391q(((int) (j10 >> 24)) & 255);
        m24391q(((int) (j10 >> 32)) & 255);
        m24391q(((int) (j10 >> 40)) & 255);
        m24391q(((int) (j10 >> 48)) & 255);
        m24391q(((int) (j10 >> 56)) & 255);
    }

    /* JADX INFO: renamed from: v */
    public final void m24396v(int i10) throws IOException {
        while ((i10 & (-128)) != 0) {
            m24391q((i10 & 127) | 128);
            i10 >>>= 7;
        }
        m24391q(i10);
    }

    /* JADX INFO: renamed from: w */
    public final void m24397w(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            m24391q((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        m24391q((int) j10);
    }

    /* JADX INFO: renamed from: x */
    public final void m24398x(int i10, int i11) throws IOException {
        m24396v((i10 << 3) | i11);
    }
}
