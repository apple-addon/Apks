package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Oc.g.d<java.io.InputStream> {
    @Override // Oc.g.d
    public final java.lang.Class<java.io.InputStream> a() {
            r0 = this;
            java.lang.Class<java.io.InputStream> r0 = java.io.InputStream.class
            return r0
    }

    @Override // Oc.g.d
    public final void b(java.io.InputStream r1) throws java.io.IOException {
            r0 = this;
            java.io.InputStream r1 = (java.io.InputStream) r1
            r1.close()
            return
    }

    @Override // Oc.g.d
    public final java.io.InputStream c(java.io.File r1) throws java.io.FileNotFoundException {
            r0 = this;
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r1)
            return r0
    }
}
