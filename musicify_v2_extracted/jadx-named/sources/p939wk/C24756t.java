package p939wk;

import bi.C10080s;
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
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: wk.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C24756t extends AbstractC24748l {
    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: a */
    public final void mo10952a(C24762z path) throws IOException {
        C19981l.m26525g(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileM30845o = path.m30845o();
        if (fileM30845o.delete() || !fileM30845o.exists()) {
            return;
        }
        throw new IOException("failed to delete " + path);
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: d */
    public final List<C24762z> mo10953d(C24762z dir) throws IOException {
        C19981l.m26525g(dir, "dir");
        File fileM30845o = dir.m30845o();
        String[] list = fileM30845o.list();
        if (list == null) {
            if (fileM30845o.exists()) {
                throw new IOException("failed to list " + dir);
            }
            throw new FileNotFoundException("no such file: " + dir);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            C19981l.m26522d(str);
            arrayList.add(dir.m30844n(str));
        }
        C10080s.m14411O(arrayList);
        return arrayList;
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: f */
    public C24747k mo10954f(C24762z path) {
        C19981l.m26525g(path, "path");
        File fileM30845o = path.m30845o();
        boolean zIsFile = fileM30845o.isFile();
        boolean zIsDirectory = fileM30845o.isDirectory();
        long jLastModified = fileM30845o.lastModified();
        long length = fileM30845o.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !fileM30845o.exists()) {
            return null;
        }
        return new C24747k(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: g */
    public final AbstractC24746j mo10955g(C24762z file) {
        C19981l.m26525g(file, "file");
        return new C24755s(new RandomAccessFile(file.m30845o(), "r"));
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: h */
    public final InterfaceC24732G mo10956h(C24762z file) {
        C19981l.m26525g(file, "file");
        File fileM30845o = file.m30845o();
        Logger logger = C24759w.f84295a;
        return new C24761y(new FileOutputStream(fileM30845o, false), new C24735J());
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: i */
    public final InterfaceC24734I mo10957i(C24762z file) {
        C19981l.m26525g(file, "file");
        File fileM30845o = file.m30845o();
        Logger logger = C24759w.f84295a;
        return new C24754r(new FileInputStream(fileM30845o), C24735J.f84237d);
    }

    /* JADX INFO: renamed from: j */
    public void mo30832j(C24762z source, C24762z target) throws IOException {
        C19981l.m26525g(source, "source");
        C19981l.m26525g(target, "target");
        if (source.m30845o().renameTo(target.m30845o())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
