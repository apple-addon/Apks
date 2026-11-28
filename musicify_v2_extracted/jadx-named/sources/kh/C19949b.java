package kh;

import com.google.android.exoplayer2.C16311C;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: kh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19949b implements Closeable {

    /* JADX INFO: renamed from: a */
    public final FileInputStream f64558a;

    /* JADX INFO: renamed from: b */
    public final Charset f64559b;

    /* JADX INFO: renamed from: c */
    public byte[] f64560c;

    /* JADX INFO: renamed from: d */
    public int f64561d;

    /* JADX INFO: renamed from: e */
    public int f64562e;

    /* JADX INFO: renamed from: kh.b$a */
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
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, C19949b.this.f64559b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public C19949b(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(C19950c.f64564a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f64558a = fileInputStream;
        this.f64559b = charset;
        this.f64560c = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX INFO: renamed from: a */
    public final String m26444a() throws IOException {
        int i10;
        synchronized (this.f64558a) {
            try {
                byte[] bArr = this.f64560c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f64561d >= this.f64562e) {
                    int i11 = this.f64558a.read(bArr, 0, bArr.length);
                    if (i11 == -1) {
                        throw new EOFException();
                    }
                    this.f64561d = 0;
                    this.f64562e = i11;
                }
                for (int i12 = this.f64561d; i12 != this.f64562e; i12++) {
                    byte[] bArr2 = this.f64560c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f64561d;
                        if (i12 != i13) {
                            i10 = i12 - 1;
                            if (bArr2[i10] != 13) {
                                i10 = i12;
                            }
                        } else {
                            i10 = i12;
                        }
                        String str = new String(bArr2, i13, i10 - i13, this.f64559b.name());
                        this.f64561d = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f64562e - this.f64561d) + 80);
                while (true) {
                    byte[] bArr3 = this.f64560c;
                    int i14 = this.f64561d;
                    aVar.write(bArr3, i14, this.f64562e - i14);
                    this.f64562e = -1;
                    byte[] bArr4 = this.f64560c;
                    int i15 = this.f64558a.read(bArr4, 0, bArr4.length);
                    if (i15 == -1) {
                        throw new EOFException();
                    }
                    this.f64561d = 0;
                    this.f64562e = i15;
                    for (int i16 = 0; i16 != this.f64562e; i16++) {
                        byte[] bArr5 = this.f64560c;
                        if (bArr5[i16] == 10) {
                            int i17 = this.f64561d;
                            if (i16 != i17) {
                                aVar.write(bArr5, i17, i16 - i17);
                            }
                            this.f64561d = i16 + 1;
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
        synchronized (this.f64558a) {
            try {
                if (this.f64560c != null) {
                    this.f64560c = null;
                    this.f64558a.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
