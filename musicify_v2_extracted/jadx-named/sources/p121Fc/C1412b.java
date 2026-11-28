package p121Fc;

import com.google.android.exoplayer2.C16311C;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: Fc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1412b implements Closeable {

    /* JADX INFO: renamed from: a */
    public final FileInputStream f4386a;

    /* JADX INFO: renamed from: b */
    public final Charset f4387b;

    /* JADX INFO: renamed from: c */
    public byte[] f4388c;

    /* JADX INFO: renamed from: d */
    public int f4389d;

    /* JADX INFO: renamed from: e */
    public int f4390e;

    /* JADX INFO: renamed from: Fc.b$a */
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
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, C1412b.this.f4387b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public C1412b(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(C1413c.f4392a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f4386a = fileInputStream;
        this.f4387b = charset;
        this.f4388c = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX INFO: renamed from: a */
    public final String m2428a() throws IOException {
        int i10;
        synchronized (this.f4386a) {
            try {
                byte[] bArr = this.f4388c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f4389d >= this.f4390e) {
                    int i11 = this.f4386a.read(bArr, 0, bArr.length);
                    if (i11 == -1) {
                        throw new EOFException();
                    }
                    this.f4389d = 0;
                    this.f4390e = i11;
                }
                for (int i12 = this.f4389d; i12 != this.f4390e; i12++) {
                    byte[] bArr2 = this.f4388c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f4389d;
                        if (i12 != i13) {
                            i10 = i12 - 1;
                            if (bArr2[i10] != 13) {
                                i10 = i12;
                            }
                        } else {
                            i10 = i12;
                        }
                        String str = new String(bArr2, i13, i10 - i13, this.f4387b.name());
                        this.f4389d = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f4390e - this.f4389d) + 80);
                while (true) {
                    byte[] bArr3 = this.f4388c;
                    int i14 = this.f4389d;
                    aVar.write(bArr3, i14, this.f4390e - i14);
                    this.f4390e = -1;
                    byte[] bArr4 = this.f4388c;
                    int i15 = this.f4386a.read(bArr4, 0, bArr4.length);
                    if (i15 == -1) {
                        throw new EOFException();
                    }
                    this.f4389d = 0;
                    this.f4390e = i15;
                    for (int i16 = 0; i16 != this.f4390e; i16++) {
                        byte[] bArr5 = this.f4388c;
                        if (bArr5[i16] == 10) {
                            int i17 = this.f4389d;
                            if (i16 != i17) {
                                aVar.write(bArr5, i17, i16 - i17);
                            }
                            this.f4389d = i16 + 1;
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
        synchronized (this.f4386a) {
            try {
                if (this.f4388c != null) {
                    this.f4388c = null;
                    this.f4386a.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
