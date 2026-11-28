package p096e6;

import java.io.File;
import p178i6.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57122a;

    public a(boolean z10) {
        this.f57122a = z10;
    }

    @Override // p096e6.b
    public final String a(File file, k kVar) {
        File file2 = file;
        if (!this.f57122a) {
            return file2.getPath();
        }
        return file2.getPath() + ':' + file2.lastModified();
    }
}
