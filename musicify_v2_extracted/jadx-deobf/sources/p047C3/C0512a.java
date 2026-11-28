package p047C3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p195J3.C2456G;

/* JADX INFO: renamed from: C3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0512a {

    /* JADX INFO: renamed from: a */
    public final File f1698a;

    /* JADX INFO: renamed from: b */
    public final File f1699b;

    /* JADX INFO: renamed from: C3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends OutputStream {

        /* JADX INFO: renamed from: a */
        public final FileOutputStream f1700a;

        /* JADX INFO: renamed from: b */
        public boolean f1701b = false;

        public a(File file) throws FileNotFoundException {
            this.f1700a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            FileOutputStream fileOutputStream = this.f1700a;
            if (this.f1701b) {
                return;
            }
            this.f1701b = true;
            flush();
            try {
                fileOutputStream.getFD().sync();
            } catch (IOException e10) {
                C0550x.m1063h("Failed to sync file descriptor:", e10);
            }
            fileOutputStream.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() throws IOException {
            this.f1700a.flush();
        }

        @Override // java.io.OutputStream
        public final void write(int i10) throws IOException {
            this.f1700a.write(i10);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            this.f1700a.write(bArr);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f1700a.write(bArr, i10, i11);
        }
    }

    public C0512a(File file) {
        this.f1698a = file;
        this.f1699b = new File(file.getPath() + ".bak");
    }

    /* JADX INFO: renamed from: a */
    public final a m943a() throws IOException {
        File file = this.f1698a;
        if (file.exists()) {
            File file2 = this.f1699b;
            if (file2.exists()) {
                file.delete();
            } else if (!file.renameTo(file2)) {
                C0550x.m1062g("Couldn't rename file " + file + " to backup file " + file2);
            }
        }
        try {
            return new a(file);
        } catch (FileNotFoundException e10) {
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException(C2456G.m3868b(file, "Couldn't create "), e10);
            }
            try {
                return new a(file);
            } catch (FileNotFoundException e11) {
                throw new IOException(C2456G.m3868b(file, "Couldn't create "), e11);
            }
        }
    }
}
