package p230kh;

import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f62940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f62941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f62942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f62943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f62944e;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends ByteArrayOutputStream {
        public a(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public final String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, b.this.f62941b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public b(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(c.f62946a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f62940a = fileInputStream;
        this.f62941b = charset;
        this.f62942c = new byte[C.ROLE_FLAG_EASY_TO_READ];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final String a() throws IOException {
        int i10;
        synchronized (this.f62940a) {
            try {
                byte[] bArr = this.f62942c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f62943d >= this.f62944e) {
                    int i11 = this.f62940a.read(bArr, 0, bArr.length);
                    if (i11 == -1) {
                        throw new EOFException();
                    }
                    this.f62943d = 0;
                    this.f62944e = i11;
                }
                for (int i12 = this.f62943d; i12 != this.f62944e; i12++) {
                    byte[] bArr2 = this.f62942c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f62943d;
                        if (i12 != i13) {
                            i10 = i12 - 1;
                            if (bArr2[i10] != 13) {
                                i10 = i12;
                            }
                        } else {
                            i10 = i12;
                        }
                        String str = new String(bArr2, i13, i10 - i13, this.f62941b.name());
                        this.f62943d = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f62944e - this.f62943d) + 80);
                while (true) {
                    byte[] bArr3 = this.f62942c;
                    int i14 = this.f62943d;
                    aVar.write(bArr3, i14, this.f62944e - i14);
                    this.f62944e = -1;
                    byte[] bArr4 = this.f62942c;
                    int i15 = this.f62940a.read(bArr4, 0, bArr4.length);
                    if (i15 == -1) {
                        throw new EOFException();
                    }
                    this.f62943d = 0;
                    this.f62944e = i15;
                    for (int i16 = 0; i16 != this.f62944e; i16++) {
                        byte[] bArr5 = this.f62942c;
                        if (bArr5[i16] == 10) {
                            int i17 = this.f62943d;
                            if (i16 != i17) {
                                aVar.write(bArr5, i17, i16 - i17);
                            }
                            this.f62943d = i16 + 1;
                            return aVar.toString();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this.f62940a) {
            try {
                if (this.f62942c != null) {
                    this.f62942c = null;
                    this.f62940a.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
