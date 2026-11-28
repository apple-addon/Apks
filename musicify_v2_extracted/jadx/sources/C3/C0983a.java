package C3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: C3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0983a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f1705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f1706b;

    /* JADX INFO: renamed from: C3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0017a extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final FileOutputStream f1707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1708b = false;

        public C0017a(File file) throws FileNotFoundException {
            this.f1707a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            FileOutputStream fileOutputStream = this.f1707a;
            if (this.f1708b) {
                return;
            }
            this.f1708b = true;
            flush();
            try {
                fileOutputStream.getFD().sync();
            } catch (IOException e10) {
                C1005x.h("Failed to sync file descriptor:", e10);
            }
            fileOutputStream.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() throws IOException {
            this.f1707a.flush();
        }

        @Override // java.io.OutputStream
        public final void write(int i10) throws IOException {
            this.f1707a.write(i10);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            this.f1707a.write(bArr);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f1707a.write(bArr, i10, i11);
        }
    }

    public C0983a(File file) {
        this.f1705a = file;
        this.f1706b = new File(file.getPath() + ".bak");
    }

    public final C0017a a() throws IOException {
        File file = this.f1705a;
        if (file.exists()) {
            File file2 = this.f1706b;
            if (file2.exists()) {
                file.delete();
            } else if (!file.renameTo(file2)) {
                C1005x.g("Couldn't rename file " + file + " to backup file " + file2);
            }
        }
        try {
            return new C0017a(file);
        } catch (FileNotFoundException e10) {
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException(J3.G.b(file, "Couldn't create "), e10);
            }
            try {
                return new C0017a(file);
            } catch (FileNotFoundException e11) {
                throw new IOException(J3.G.b(file, "Couldn't create "), e11);
            }
        }
    }
}
