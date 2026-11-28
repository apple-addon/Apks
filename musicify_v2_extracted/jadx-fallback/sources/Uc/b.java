package Uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Kc.v<java.io.File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f22626a;

    public b(java.io.File r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r2, r0)
            r1.f22626a = r2
            return
    }

    @Override // Kc.v
    public final void b() {
            r0 = this;
            return
    }

    @Override // Kc.v
    public final java.lang.Class<java.io.File> c() {
            r0 = this;
            java.io.File r0 = r0.f22626a
            java.lang.Class r0 = r0.getClass()
            return r0
    }

    @Override // Kc.v
    public final java.io.File get() {
            r0 = this;
            java.io.File r0 = r0.f22626a
            return r0
    }

    @Override // Kc.v
    public final int getSize() {
            r0 = this;
            r0 = 1
            return r0
    }
}
