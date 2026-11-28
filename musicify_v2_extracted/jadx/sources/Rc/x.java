package Rc;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile byte[] f17159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lc.g f17164f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;
    }

    public x(InputStream inputStream, Lc.g gVar) {
        super(inputStream);
        this.f17162d = -1;
        this.f17164f = gVar;
        this.f17159a = (byte[]) gVar.d(com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE, byte[].class);
    }

    public static void c() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    public final int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i10 = this.f17162d;
        if (i10 != -1) {
            int i11 = this.f17163e - i10;
            int i12 = this.f17161c;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.f17160b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f17164f.d(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f17159a = bArr2;
                    this.f17164f.h(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.f17163e - this.f17162d;
                this.f17163e = i13;
                this.f17162d = 0;
                this.f17160b = 0;
                int i14 = inputStream.read(bArr, i13, bArr.length - i13);
                int i15 = this.f17163e;
                if (i14 > 0) {
                    i15 += i14;
                }
                this.f17160b = i15;
                return i14;
            }
        }
        int i16 = inputStream.read(bArr);
        if (i16 > 0) {
            this.f17162d = -1;
            this.f17163e = 0;
            this.f17160b = i16;
        }
        return i16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f17159a == null || inputStream == null) {
            c();
            throw null;
        }
        return (this.f17160b - this.f17163e) + inputStream.available();
    }

    public final synchronized void b() {
        if (this.f17159a != null) {
            this.f17164f.h(this.f17159a);
            this.f17159a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f17159a != null) {
            this.f17164f.h(this.f17159a);
            this.f17159a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i10) {
        this.f17161c = Math.max(this.f17161c, i10);
        this.f17162d = this.f17163e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() throws IOException {
        byte[] bArr = this.f17159a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            c();
            throw null;
        }
        if (this.f17163e >= this.f17160b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f17159a && (bArr = this.f17159a) == null) {
            c();
            throw null;
        }
        int i10 = this.f17160b;
        int i11 = this.f17163e;
        if (i10 - i11 <= 0) {
            return -1;
        }
        this.f17163e = i11 + 1;
        return bArr[i11] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
        if (this.f17159a == null) {
            throw new IOException("Stream is closed");
        }
        int i10 = this.f17162d;
        if (-1 == i10) {
            throw new a("Mark has been invalidated, pos: " + this.f17163e + " markLimit: " + this.f17161c);
        }
        this.f17163e = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j10) throws IOException {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.f17159a;
        if (bArr == null) {
            c();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            c();
            throw null;
        }
        int i10 = this.f17160b;
        int i11 = this.f17163e;
        if (i10 - i11 >= j10) {
            this.f17163e = (int) (((long) i11) + j10);
            return j10;
        }
        long j11 = ((long) i10) - ((long) i11);
        this.f17163e = i10;
        if (this.f17162d == -1 || j10 > this.f17161c) {
            long jSkip = inputStream.skip(j10 - j11);
            if (jSkip > 0) {
                this.f17162d = -1;
            }
            return j11 + jSkip;
        }
        if (a(inputStream, bArr) == -1) {
            return j11;
        }
        int i12 = this.f17160b;
        int i13 = this.f17163e;
        if (i12 - i13 >= j10 - j11) {
            this.f17163e = (int) ((((long) i13) + j10) - j11);
            return j10;
        }
        long j12 = (j11 + ((long) i12)) - ((long) i13);
        this.f17163e = i12;
        return j12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13;
        byte[] bArr2 = this.f17159a;
        if (bArr2 == null) {
            c();
            throw null;
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i14 = this.f17163e;
            int i15 = this.f17160b;
            if (i14 < i15) {
                int i16 = i15 - i14;
                if (i16 >= i11) {
                    i16 = i11;
                }
                System.arraycopy(bArr2, i14, bArr, i10, i16);
                this.f17163e += i16;
                if (i16 == i11 || inputStream.available() == 0) {
                    return i16;
                }
                i10 += i16;
                i12 = i11 - i16;
            } else {
                i12 = i11;
            }
            while (true) {
                if (this.f17162d == -1 && i12 >= bArr2.length) {
                    i13 = inputStream.read(bArr, i10, i12);
                    if (i13 == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                    if (bArr2 != this.f17159a && (bArr2 = this.f17159a) == null) {
                        c();
                        throw null;
                    }
                    int i17 = this.f17160b;
                    int i18 = this.f17163e;
                    i13 = i17 - i18;
                    if (i13 >= i12) {
                        i13 = i12;
                    }
                    System.arraycopy(bArr2, i18, bArr, i10, i13);
                    this.f17163e += i13;
                }
                i12 -= i13;
                if (i12 == 0) {
                    return i11;
                }
                if (inputStream.available() == 0) {
                    return i11 - i12;
                }
                i10 += i13;
            }
        } else {
            c();
            throw null;
        }
    }
}
