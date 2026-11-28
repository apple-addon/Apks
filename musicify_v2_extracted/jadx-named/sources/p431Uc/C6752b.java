package p431Uc;

import java.io.File;
import p225Kc.InterfaceC3281v;
import p315P0.C4569o;

/* JADX INFO: renamed from: Uc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6752b implements InterfaceC3281v<File> {

    /* JADX INFO: renamed from: a */
    public final File f22916a;

    public C6752b(File file) {
        C4569o.m6867h(file, "Argument must not be null");
        this.f22916a = file;
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: c */
    public final Class<File> mo5163c() {
        return this.f22916a.getClass();
    }

    @Override // p225Kc.InterfaceC3281v
    public final File get() {
        return this.f22916a;
    }

    @Override // p225Kc.InterfaceC3281v
    public final int getSize() {
        return 1;
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: b */
    public final void mo5162b() {
    }
}
