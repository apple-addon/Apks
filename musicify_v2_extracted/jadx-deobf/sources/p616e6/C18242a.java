package p616e6;

import java.io.File;
import p688i6.C19106k;

/* JADX INFO: renamed from: e6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18242a implements InterfaceC18243b<File> {

    /* JADX INFO: renamed from: a */
    public final boolean f58637a;

    public C18242a(boolean z10) {
        this.f58637a = z10;
    }

    @Override // p616e6.InterfaceC18243b
    /* JADX INFO: renamed from: a */
    public final String mo24255a(File file, C19106k c19106k) {
        File file2 = file;
        if (!this.f58637a) {
            return file2.getPath();
        }
        return file2.getPath() + ':' + file2.lastModified();
    }
}
