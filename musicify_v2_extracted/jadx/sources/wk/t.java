package wk;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class t extends l {
    @Override // wk.l
    public final void a(z path) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileO = path.o();
        if (fileO.delete() || !fileO.exists()) {
            return;
        }
        throw new IOException("failed to delete " + path);
    }

    @Override // wk.l
    public final List<z> d(z dir) throws IOException {
        kotlin.jvm.internal.l.g(dir, "dir");
        File fileO = dir.o();
        String[] list = fileO.list();
        if (list == null) {
            if (fileO.exists()) {
                throw new IOException("failed to list " + dir);
            }
            throw new FileNotFoundException("no such file: " + dir);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            kotlin.jvm.internal.l.d(str);
            arrayList.add(dir.n(str));
        }
        p042bi.s.O(arrayList);
        return arrayList;
    }

    @Override // wk.l
    public C6721k f(z path) {
        kotlin.jvm.internal.l.g(path, "path");
        File fileO = path.o();
        boolean zIsFile = fileO.isFile();
        boolean zIsDirectory = fileO.isDirectory();
        long jLastModified = fileO.lastModified();
        long length = fileO.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !fileO.exists()) {
            return null;
        }
        return new C6721k(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    @Override // wk.l
    public final AbstractC6720j g(z file) {
        kotlin.jvm.internal.l.g(file, "file");
        return new s(new RandomAccessFile(file.o(), "r"));
    }

    @Override // wk.l
    public final G h(z file) {
        kotlin.jvm.internal.l.g(file, "file");
        File fileO = file.o();
        Logger logger = w.f82450a;
        return new y(new FileOutputStream(fileO, false), new J());
    }

    @Override // wk.l
    public final I i(z file) {
        kotlin.jvm.internal.l.g(file, "file");
        File fileO = file.o();
        Logger logger = w.f82450a;
        return new r(new FileInputStream(fileO), J.f82393d);
    }

    public void j(z source, z target) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        kotlin.jvm.internal.l.g(target, "target");
        if (source.o().renameTo(target.o())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
