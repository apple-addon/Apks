package p215K2;

import java.io.File;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: K2.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3097N extends AbstractC19983n implements InterfaceC21233l<File, InterfaceC3107Y> {

    /* JADX INFO: renamed from: a */
    public static final C3097N f10049a = new C3097N(1);

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC3107Y invoke(File file) {
        File it = file;
        C19981l.m26525g(it, "it");
        String absolutePath = it.getCanonicalFile().getAbsolutePath();
        C19981l.m26524f(absolutePath, "file.canonicalFile.absolutePath");
        return new C3128j0(absolutePath);
    }
}
