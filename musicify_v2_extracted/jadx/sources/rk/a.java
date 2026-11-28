package rk;

import J3.G;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;
import wk.J;
import wk.w;
import wk.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f75151a = new a();

    public final void a(File file) throws IOException {
        l.g(file, "file");
        if (!file.delete() && file.exists()) {
            throw new IOException(G.b(file, "failed to delete "));
        }
    }

    public final void b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException(G.b(file, "not a readable directory: "));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                b(file2);
            }
            if (!file2.delete()) {
                throw new IOException(G.b(file2, "failed to delete "));
            }
        }
    }

    public final boolean c(File file) {
        l.g(file, "file");
        return file.exists();
    }

    public final void d(File from, File to) throws IOException {
        l.g(from, "from");
        l.g(to, "to");
        a(to);
        if (from.renameTo(to)) {
            return;
        }
        throw new IOException("failed to rename " + from + " to " + to);
    }

    public final y e(File file) throws FileNotFoundException {
        l.g(file, "file");
        try {
            Logger logger = w.f82450a;
            return new y(new FileOutputStream(file, false), new J());
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            Logger logger2 = w.f82450a;
            return new y(new FileOutputStream(file, false), new J());
        }
    }

    public final String toString() {
        return "FileSystem.SYSTEM";
    }
}
