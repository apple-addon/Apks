package Fc;

import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f4366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f4367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f4368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4370e;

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
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, b.this.f4367b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public b(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(c.f4372a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f4366a = fileInputStream;
        this.f4367b = charset;
        this.f4368c = new byte[C.ROLE_FLAG_EASY_TO_READ];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final String a() throws IOException {
        int i10;
        synchronized (this.f4366a) {
            try {
                byte[] bArr = this.f4368c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f4369d >= this.f4370e) {
                    int i11 = this.f4366a.read(bArr, 0, bArr.length);
                    if (i11 == -1) {
                        throw new EOFException();
                    }
                    this.f4369d = 0;
                    this.f4370e = i11;
                }
                for (int i12 = this.f4369d; i12 != this.f4370e; i12++) {
                    byte[] bArr2 = this.f4368c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f4369d;
                        if (i12 != i13) {
                            i10 = i12 - 1;
                            if (bArr2[i10] != 13) {
                                i10 = i12;
                            }
                        } else {
                            i10 = i12;
                        }
                        String str = new String(bArr2, i13, i10 - i13, this.f4367b.name());
                        this.f4369d = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f4370e - this.f4369d) + 80);
                while (true) {
                    byte[] bArr3 = this.f4368c;
                    int i14 = this.f4369d;
                    aVar.write(bArr3, i14, this.f4370e - i14);
                    this.f4370e = -1;
                    byte[] bArr4 = this.f4368c;
                    int i15 = this.f4366a.read(bArr4, 0, bArr4.length);
                    if (i15 == -1) {
                        throw new EOFException();
                    }
                    this.f4369d = 0;
                    this.f4370e = i15;
                    for (int i16 = 0; i16 != this.f4370e; i16++) {
                        byte[] bArr5 = this.f4368c;
                        if (bArr5[i16] == 10) {
                            int i17 = this.f4369d;
                            if (i16 != i17) {
                                aVar.write(bArr5, i17, i16 - i17);
                            }
                            this.f4369d = i16 + 1;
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
        synchronized (this.f4366a) {
            try {
                if (this.f4368c != null) {
                    this.f4368c = null;
                    this.f4366a.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
