package kh;

import com.google.android.exoplayer2.C16311C;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import p195J3.C2456G;

/* JADX INFO: renamed from: kh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19950c {

    /* JADX INFO: renamed from: a */
    public static final Charset f64564a = Charset.forName(C16311C.ASCII_NAME);

    /* JADX INFO: renamed from: b */
    public static final Charset f64565b = Charset.forName(C16311C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    public static void m26445a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m26446b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException(C2456G.m3868b(file, "not a readable directory: "));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m26446b(file2);
            }
            if (!file2.delete()) {
                throw new IOException(C2456G.m3868b(file2, "failed to delete file: "));
            }
        }
    }
}
