package p342Q6;

import java.io.File;
import java.io.FileFilter;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1732w;

/* JADX INFO: renamed from: Q6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4740b implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        C19981l.m26525g(file, "file");
        if (file.isFile()) {
            String name = file.getName();
            C19981l.m26522d(name);
            return C1732w.m2979x(name, ".daap", false);
        }
        if (!file.isDirectory()) {
            return false;
        }
        String name2 = file.getName();
        C19981l.m26524f(name2, "getName(...)");
        return C1708A.m2849F(name2, "CloudDaap_", false);
    }
}
