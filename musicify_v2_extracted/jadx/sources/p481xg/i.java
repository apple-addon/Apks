package p481xg;

import G8.m;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Logger f83869g = Logger.getLogger(i.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RandomAccessFile f83870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f83871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f83872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f83873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f83874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f83875f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f83876a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ StringBuilder f83877b;

        public a(StringBuilder sb2) {
            this.f83877b = sb2;
        }

        @Override // xg.i.d
        public final void a(c cVar, int i10) throws IOException {
            boolean z10 = this.f83876a;
            StringBuilder sb2 = this.f83877b;
            if (z10) {
                this.f83876a = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f83878c = new b(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f83879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f83880b;

        public b(int i10, int i11) {
            this.f83879a = i10;
            this.f83880b = i11;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(b.class.getSimpleName());
            sb2.append("[position = ");
            sb2.append(this.f83879a);
            sb2.append(", length = ");
            return m.b(this.f83880b, "]", sb2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a(c cVar, int i10) throws IOException;
    }

    public i(File file) throws IOException {
        byte[] bArr = new byte[16];
        this.f83875f = bArr;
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
                    r(bArr2, i10, iArr[i11]);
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
        this.f83870a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int iJ = j(0, bArr);
        this.f83871b = iJ;
        if (iJ > randomAccessFile2.length()) {
            throw new IOException("File is truncated. Expected length: " + this.f83871b + ", Actual length: " + randomAccessFile2.length());
        }
        this.f83872c = j(4, bArr);
        int iJ2 = j(8, bArr);
        int iJ3 = j(12, bArr);
        this.f83873d = i(iJ2);
        this.f83874e = i(iJ3);
    }

    public static int j(int i10, byte[] bArr) {
        return ((bArr[i10] & 255) << 24) + ((bArr[i10 + 1] & 255) << 16) + ((bArr[i10 + 2] & 255) << 8) + (bArr[i10 + 3] & 255);
    }

    public static void r(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    public final void a(byte[] bArr) throws IOException {
        int iO;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    b(length);
                    boolean zH = h();
                    if (zH) {
                        iO = 16;
                    } else {
                        b bVar = this.f83874e;
                        iO = o(bVar.f83879a + 4 + bVar.f83880b);
                    }
                    b bVar2 = new b(iO, length);
                    r(this.f83875f, 0, length);
                    m(this.f83875f, iO, 4);
                    m(bArr, iO + 4, length);
                    p(this.f83871b, this.f83872c + 1, zH ? iO : this.f83873d.f83879a, iO);
                    this.f83874e = bVar2;
                    this.f83872c++;
                    if (zH) {
                        this.f83873d = bVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public final void b(int i10) throws IOException {
        int i11 = i10 + 4;
        int iN = this.f83871b - n();
        if (iN >= i11) {
            return;
        }
        int i12 = this.f83871b;
        do {
            iN += i12;
            i12 <<= 1;
        } while (iN < i11);
        RandomAccessFile randomAccessFile = this.f83870a;
        randomAccessFile.setLength(i12);
        randomAccessFile.getChannel().force(true);
        b bVar = this.f83874e;
        int iO = o(bVar.f83879a + 4 + bVar.f83880b);
        if (iO < this.f83873d.f83879a) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.f83871b);
            long j10 = iO - 4;
            if (channel.transferTo(16L, j10, channel) != j10) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i13 = this.f83874e.f83879a;
        int i14 = this.f83873d.f83879a;
        if (i13 < i14) {
            int i15 = (this.f83871b + i13) - 16;
            p(i12, this.f83872c, i14, i15);
            this.f83874e = new b(i15, this.f83874e.f83880b);
        } else {
            p(i12, this.f83872c, i14, i13);
        }
        this.f83871b = i12;
    }

    public final synchronized void c(d dVar) throws IOException {
        int iO = this.f83873d.f83879a;
        for (int i10 = 0; i10 < this.f83872c; i10++) {
            b bVarI = i(iO);
            dVar.a(new c(bVarI), bVarI.f83880b);
            iO = o(bVarI.f83879a + 4 + bVarI.f83880b);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.f83870a.close();
    }

    public final synchronized boolean h() {
        return this.f83872c == 0;
    }

    public final b i(int i10) throws IOException {
        if (i10 == 0) {
            return b.f83878c;
        }
        RandomAccessFile randomAccessFile = this.f83870a;
        randomAccessFile.seek(i10);
        return new b(i10, randomAccessFile.readInt());
    }

    public final synchronized void k() throws IOException {
        if (h()) {
            throw new NoSuchElementException();
        }
        if (this.f83872c == 1) {
            synchronized (this) {
                p(4096, 0, 0, 0);
                this.f83872c = 0;
                b bVar = b.f83878c;
                this.f83873d = bVar;
                this.f83874e = bVar;
                if (this.f83871b > 4096) {
                    RandomAccessFile randomAccessFile = this.f83870a;
                    randomAccessFile.setLength(4096);
                    randomAccessFile.getChannel().force(true);
                }
                this.f83871b = 4096;
            }
        } else {
            b bVar2 = this.f83873d;
            int iO = o(bVar2.f83879a + 4 + bVar2.f83880b);
            l(iO, 0, 4, this.f83875f);
            int iJ = j(0, this.f83875f);
            p(this.f83871b, this.f83872c - 1, iO, this.f83874e.f83879a);
            this.f83872c--;
            this.f83873d = new b(iO, iJ);
        }
    }

    public final void l(int i10, int i11, int i12, byte[] bArr) throws IOException {
        int iO = o(i10);
        int i13 = iO + i12;
        int i14 = this.f83871b;
        RandomAccessFile randomAccessFile = this.f83870a;
        if (i13 <= i14) {
            randomAccessFile.seek(iO);
            randomAccessFile.readFully(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iO;
        randomAccessFile.seek(iO);
        randomAccessFile.readFully(bArr, i11, i15);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i11 + i15, i12 - i15);
    }

    public final void m(byte[] bArr, int i10, int i11) throws IOException {
        int iO = o(i10);
        int i12 = iO + i11;
        int i13 = this.f83871b;
        RandomAccessFile randomAccessFile = this.f83870a;
        if (i12 <= i13) {
            randomAccessFile.seek(iO);
            randomAccessFile.write(bArr, 0, i11);
            return;
        }
        int i14 = i13 - iO;
        randomAccessFile.seek(iO);
        randomAccessFile.write(bArr, 0, i14);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i14, i11 - i14);
    }

    public final int n() {
        if (this.f83872c == 0) {
            return 16;
        }
        b bVar = this.f83874e;
        int i10 = bVar.f83879a;
        int i11 = this.f83873d.f83879a;
        return i10 >= i11 ? (i10 - i11) + 4 + bVar.f83880b + 16 : (((i10 + 4) + bVar.f83880b) + this.f83871b) - i11;
    }

    public final int o(int i10) {
        int i11 = this.f83871b;
        return i10 < i11 ? i10 : (i10 + 16) - i11;
    }

    public final void p(int i10, int i11, int i12, int i13) throws IOException {
        int[] iArr = {i10, i11, i12, i13};
        byte[] bArr = this.f83875f;
        int i14 = 0;
        for (int i15 = 0; i15 < 4; i15++) {
            r(bArr, i14, iArr[i15]);
            i14 += 4;
        }
        RandomAccessFile randomAccessFile = this.f83870a;
        randomAccessFile.seek(0L);
        randomAccessFile.write(bArr);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i.class.getSimpleName());
        sb2.append("[fileLength=");
        sb2.append(this.f83871b);
        sb2.append(", size=");
        sb2.append(this.f83872c);
        sb2.append(", first=");
        sb2.append(this.f83873d);
        sb2.append(", last=");
        sb2.append(this.f83874e);
        sb2.append(", element lengths=[");
        try {
            c(new a(sb2));
        } catch (IOException e10) {
            f83869g.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f83881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f83882b;

        public c(b bVar) {
            this.f83881a = i.this.o(bVar.f83879a + 4);
            this.f83882b = bVar.f83880b;
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i10, int i11) throws IOException {
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i12 = this.f83882b;
            if (i12 <= 0) {
                return -1;
            }
            if (i11 > i12) {
                i11 = i12;
            }
            int i13 = this.f83881a;
            i iVar = i.this;
            iVar.l(i13, i10, i11, bArr);
            this.f83881a = iVar.o(this.f83881a + i11);
            this.f83882b -= i11;
            return i11;
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            if (this.f83882b == 0) {
                return -1;
            }
            i iVar = i.this;
            iVar.f83870a.seek(this.f83881a);
            int i10 = iVar.f83870a.read();
            this.f83881a = iVar.o(this.f83881a + 1);
            this.f83882b--;
            return i10;
        }
    }
}
