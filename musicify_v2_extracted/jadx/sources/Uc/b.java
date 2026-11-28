package Uc;

import Kc.v;
import P0.o;
import java.io.File;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements v<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f22626a;

    public b(File file) {
        o.h(file, "Argument must not be null");
        this.f22626a = file;
    }

    @Override // Kc.v
    public final Class<File> c() {
        return this.f22626a.getClass();
    }

    @Override // Kc.v
    public final File get() {
        return this.f22626a;
    }

    @Override // Kc.v
    public final int getSize() {
        return 1;
    }

    @Override // Kc.v
    public final void b() {
    }
}
