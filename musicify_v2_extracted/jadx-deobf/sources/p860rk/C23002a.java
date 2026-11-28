package p860rk;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Logger;
import kotlin.jvm.internal.C19981l;
import p195J3.C2456G;
import p939wk.C24735J;
import p939wk.C24759w;
import p939wk.C24761y;

/* JADX INFO: renamed from: rk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23002a {

    /* JADX INFO: renamed from: a */
    public static final C23002a f76877a = new C23002a();

    /* JADX INFO: renamed from: a */
    public final void m29334a(File file) throws IOException {
        C19981l.m26525g(file, "file");
        if (!file.delete() && file.exists()) {
            throw new IOException(C2456G.m3868b(file, "failed to delete "));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29335b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException(C2456G.m3868b(file, "not a readable directory: "));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m29335b(file2);
            }
            if (!file2.delete()) {
                throw new IOException(C2456G.m3868b(file2, "failed to delete "));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m29336c(File file) {
        C19981l.m26525g(file, "file");
        return file.exists();
    }

    /* JADX INFO: renamed from: d */
    public final void m29337d(File from, File to) throws IOException {
        C19981l.m26525g(from, "from");
        C19981l.m26525g(to, "to");
        m29334a(to);
        if (from.renameTo(to)) {
            return;
        }
        throw new IOException("failed to rename " + from + " to " + to);
    }

    /* JADX INFO: renamed from: e */
    public final C24761y m29338e(File file) throws FileNotFoundException {
        C19981l.m26525g(file, "file");
        try {
            Logger logger = C24759w.f84295a;
            return new C24761y(new FileOutputStream(file, false), new C24735J());
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            Logger logger2 = C24759w.f84295a;
            return new C24761y(new FileOutputStream(file, false), new C24735J());
        }
    }

    public final String toString() {
        return "FileSystem.SYSTEM";
    }
}
