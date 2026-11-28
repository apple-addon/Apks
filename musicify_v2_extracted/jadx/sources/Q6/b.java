package Q6;

import Gj.A;
import Gj.w;
import java.io.File;
import java.io.FileFilter;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        l.g(file, "file");
        if (file.isFile()) {
            String name = file.getName();
            l.d(name);
            return w.x(name, ".daap", false);
        }
        if (!file.isDirectory()) {
            return false;
        }
        String name2 = file.getName();
        l.f(name2, "getName(...)");
        return A.F(name2, "CloudDaap_", false);
    }
}
