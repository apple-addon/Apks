package p121Fc;

import com.google.android.exoplayer2.C16311C;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import p195J3.C2456G;

/* JADX INFO: renamed from: Fc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1413c {

    /* JADX INFO: renamed from: a */
    public static final Charset f4392a = Charset.forName(C16311C.ASCII_NAME);

    static {
        Charset.forName(C16311C.UTF8_NAME);
    }

    /* JADX INFO: renamed from: a */
    public static void m2429a(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException(C2456G.m3868b(file, "not a readable directory: "));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m2429a(file2);
            }
            if (!file2.delete()) {
                throw new IOException(C2456G.m3868b(file2, "failed to delete file: "));
            }
        }
    }
}
