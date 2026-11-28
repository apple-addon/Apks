package p957xg;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p138G8.C1592m;

/* JADX INFO: renamed from: xg.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25128i implements Closeable {

    /* JADX INFO: renamed from: g */
    public static final Logger f85726g = Logger.getLogger(C25128i.class.getName());

    /* JADX INFO: renamed from: a */
    public final RandomAccessFile f85727a;

    /* JADX INFO: renamed from: b */
    public int f85728b;

    /* JADX INFO: renamed from: c */
    public int f85729c;

    /* JADX INFO: renamed from: d */
    public b f85730d;

    /* JADX INFO: renamed from: e */
    public b f85731e;

    /* JADX INFO: renamed from: f */
    public final byte[] f85732f;

    /* JADX INFO: renamed from: xg.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements d {

        /* JADX INFO: renamed from: a */
        public boolean f85733a = true;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ StringBuilder f85734b;

        public a(StringBuilder sb2) {
            this.f85734b = sb2;
        }

        @Override // p957xg.C25128i.d
        /* JADX INFO: renamed from: a */
        public final void mo31279a(c cVar, int i10) throws IOException {
            boolean z10 = this.f85733a;
            StringBuilder sb2 = this.f85734b;
            if (z10) {
                this.f85733a = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(i10);
        }
    }

    /* JADX INFO: renamed from: xg.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c */
        public static final b f85735c = new b(0, 0);

        /* JADX INFO: renamed from: a */
        public final int f85736a;

        /* JADX INFO: renamed from: b */
        public final int f85737b;

        public b(int i10, int i11) {
            this.f85736a = i10;
            this.f85737b = i11;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(b.class.getSimpleName());
            sb2.append("[position = ");
            sb2.append(this.f85736a);
            sb2.append(", length = ");
            return C1592m.m2677b(this.f85737b, "]", sb2);
        }
    }

    /* JADX INFO: renamed from: xg.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo31279a(c cVar, int i10) throws IOException;
    }

    public C25128i(File file) throws IOException {
        byte[] bArr = new byte[16];
        this.f85732f = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i10 = 0;
                for (int i11 = 0; i11 < 4; i11++) {
                    m31267r(bArr2, i10, iArr[i11]);
                    i10 += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th2) {
                randomAccessFile.close();
                throw th2;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f85727a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int iM31266j = m31266j(0, bArr);
        this.f85728b = iM31266j;
        if (iM31266j > randomAccessFile2.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f85728b + ", Actual length: " + randomAccessFile2.length());
        }
        this.f85729c = m31266j(4, bArr);
        int iM31266j2 = m31266j(8, bArr);
        int iM31266j3 = m31266j(12, bArr);
        this.f85730d = m31272i(iM31266j2);
        this.f85731e = m31272i(iM31266j3);
    }

    /* JADX INFO: renamed from: j */
    public static int m31266j(int i10, byte[] bArr) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    /* JADX INFO: renamed from: r */
    public static void m31267r(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m31268a(byte[] bArr) throws IOException {
        int iM31277o;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    m31269b(length);
                    boolean zM31271h = m31271h();
                    if (zM31271h) {
                        iM31277o = 16;
                    } else {
                        b bVar = this.f85731e;
                        iM31277o = m31277o(bVar.f85736a + 4 + bVar.f85737b);
                    }
                    b bVar2 = new b(iM31277o, length);
                    m31267r(this.f85732f, 0, length);
                    m31275m(this.f85732f, iM31277o, 4);
                    m31275m(bArr, iM31277o + 4, length);
                    m31278p(this.f85728b, this.f85729c + 1, zM31271h ? iM31277o : this.f85730d.f85736a, iM31277o);
                    this.f85731e = bVar2;
                    this.f85729c++;
                    if (zM31271h) {
                        this.f85730d = bVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m31269b(int i10) throws IOException {
        int i11 = i10 + 4;
        int iM31276n = this.f85728b - m31276n();
        if (iM31276n >= i11) {
            return;
        }
        int i12 = this.f85728b;
        do {
            iM31276n += i12;
            i12 <<= 1;
        } while (iM31276n < i11);
        RandomAccessFile randomAccessFile = this.f85727a;
        randomAccessFile.setLength(i12);
        randomAccessFile.getChannel().force(true);
        b bVar = this.f85731e;
        int iM31277o = m31277o(bVar.f85736a + 4 + bVar.f85737b);
        if (iM31277o < this.f85730d.f85736a) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.f85728b);
            long j10 = iM31277o - 4;
            if (channel.transferTo(16L, j10, channel) != j10) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i13 = this.f85731e.f85736a;
        int i14 = this.f85730d.f85736a;
        if (i13 < i14) {
            int i15 = (this.f85728b + i13) - 16;
            m31278p(i12, this.f85729c, i14, i15);
            this.f85731e = new b(i15, this.f85731e.f85737b);
        } else {
            m31278p(i12, this.f85729c, i14, i13);
        }
        this.f85728b = i12;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m31270c(d dVar) throws IOException {
        int iM31277o = this.f85730d.f85736a;
        for (int i10 = 0; i10 < this.f85729c; i10++) {
            b bVarM31272i = m31272i(iM31277o);
            dVar.mo31279a(new c(bVarM31272i), bVarM31272i.f85737b);
            iM31277o = m31277o(bVarM31272i.f85736a + 4 + bVarM31272i.f85737b);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.f85727a.close();
    }

    /* JADX INFO: renamed from: h */
    public final synchronized boolean m31271h() {
        return this.f85729c == 0;
    }

    /* JADX INFO: renamed from: i */
    public final b m31272i(int i10) throws IOException {
        if (i10 == 0) {
            return b.f85735c;
        }
        RandomAccessFile randomAccessFile = this.f85727a;
        randomAccessFile.seek(i10);
        return new b(i10, randomAccessFile.readInt());
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m31273k() throws IOException {
        if (m31271h()) {
            throw new NoSuchElementException();
        }
        if (this.f85729c == 1) {
            synchronized (this) {
                m31278p(4096, 0, 0, 0);
                this.f85729c = 0;
                b bVar = b.f85735c;
                this.f85730d = bVar;
                this.f85731e = bVar;
                if (this.f85728b > 4096) {
                    RandomAccessFile randomAccessFile = this.f85727a;
                    randomAccessFile.setLength(4096);
                    randomAccessFile.getChannel().force(true);
                }
                this.f85728b = 4096;
            }
        } else {
            b bVar2 = this.f85730d;
            int iM31277o = m31277o(bVar2.f85736a + 4 + bVar2.f85737b);
            m31274l(iM31277o, 0, 4, this.f85732f);
            int iM31266j = m31266j(0, this.f85732f);
            m31278p(this.f85728b, this.f85729c - 1, iM31277o, this.f85731e.f85736a);
            this.f85729c--;
            this.f85730d = new b(iM31277o, iM31266j);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m31274l(int i10, int i11, int i12, byte[] bArr) throws IOException {
        int iM31277o = m31277o(i10);
        int i13 = iM31277o + i12;
        int i14 = this.f85728b;
        RandomAccessFile randomAccessFile = this.f85727a;
        if (i13 <= i14) {
            randomAccessFile.seek(iM31277o);
            randomAccessFile.readFully(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iM31277o;
        randomAccessFile.seek(iM31277o);
        randomAccessFile.readFully(bArr, i11, i15);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i11 + i15, i12 - i15);
    }

    /* JADX INFO: renamed from: m */
    public final void m31275m(byte[] bArr, int i10, int i11) throws IOException {
        int iM31277o = m31277o(i10);
        int i12 = iM31277o + i11;
        int i13 = this.f85728b;
        RandomAccessFile randomAccessFile = this.f85727a;
        if (i12 <= i13) {
            randomAccessFile.seek(iM31277o);
            randomAccessFile.write(bArr, 0, i11);
            return;
        }
        int i14 = i13 - iM31277o;
        randomAccessFile.seek(iM31277o);
        randomAccessFile.write(bArr, 0, i14);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i14, i11 - i14);
    }

    /* JADX INFO: renamed from: n */
    public final int m31276n() {
        if (this.f85729c == 0) {
            return 16;
        }
        b bVar = this.f85731e;
        int i10 = bVar.f85736a;
        int i11 = this.f85730d.f85736a;
        return i10 >= i11 ? (i10 - i11) + 4 + bVar.f85737b + 16 : (((i10 + 4) + bVar.f85737b) + this.f85728b) - i11;
    }

    /* JADX INFO: renamed from: o */
    public final int m31277o(int i10) {
        int i11 = this.f85728b;
        return i10 < i11 ? i10 : (i10 + 16) - i11;
    }

    /* JADX INFO: renamed from: p */
    public final void m31278p(int i10, int i11, int i12, int i13) throws IOException {
        int[] iArr = {i10, i11, i12, i13};
        byte[] bArr = this.f85732f;
        int i14 = 0;
        for (int i15 = 0; i15 < 4; i15++) {
            m31267r(bArr, i14, iArr[i15]);
            i14 += 4;
        }
        RandomAccessFile randomAccessFile = this.f85727a;
        randomAccessFile.seek(0L);
        randomAccessFile.write(bArr);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C25128i.class.getSimpleName());
        sb2.append("[fileLength=");
        sb2.append(this.f85728b);
        sb2.append(", size=");
        sb2.append(this.f85729c);
        sb2.append(", first=");
        sb2.append(this.f85730d);
        sb2.append(", last=");
        sb2.append(this.f85731e);
        sb2.append(", element lengths=[");
        try {
            m31270c(new a(sb2));
        } catch (IOException e10) {
            f85726g.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: xg.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c extends InputStream {

        /* JADX INFO: renamed from: a */
        public int f85738a;

        /* JADX INFO: renamed from: b */
        public int f85739b;

        public c(b bVar) {
            this.f85738a = C25128i.this.m31277o(bVar.f85736a + 4);
            this.f85739b = bVar.f85737b;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) throws IOException {
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i12 = this.f85739b;
            if (i12 <= 0) {
                return -1;
            }
            if (i11 > i12) {
                i11 = i12;
            }
            int i13 = this.f85738a;
            C25128i c25128i = C25128i.this;
            c25128i.m31274l(i13, i10, i11, bArr);
            this.f85738a = c25128i.m31277o(this.f85738a + i11);
            this.f85739b -= i11;
            return i11;
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            if (this.f85739b == 0) {
                return -1;
            }
            C25128i c25128i = C25128i.this;
            c25128i.f85727a.seek(this.f85738a);
            int i10 = c25128i.f85727a.read();
            this.f85738a = c25128i.m31277o(this.f85738a + 1);
            this.f85739b--;
            return i10;
        }
    }
}
