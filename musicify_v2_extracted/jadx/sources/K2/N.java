package K2;

import java.io.File;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N extends kotlin.jvm.internal.n implements p308oi.l<File, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N f9937a = new N(1);

    @Override // p308oi.l
    public final Y invoke(File file) {
        File it = file;
        kotlin.jvm.internal.l.g(it, "it");
        String absolutePath = it.getCanonicalFile().getAbsolutePath();
        kotlin.jvm.internal.l.f(absolutePath, "file.canonicalFile.absolutePath");
        return new j0(absolutePath);
    }
}
