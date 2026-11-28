package p518zd;

/* JADX INFO: renamed from: zd.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7074o extends p518zd.T<java.io.File> {
    public C7074o() {
            r1 = this;
            java.lang.Class<java.io.File> r0 = java.io.File.class
            r1.<init>(r0)
            return
    }

    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.io.File r1 = (java.io.File) r1
            java.lang.String r0 = r1.getAbsolutePath()
            r2.o0(r0)
            return
    }
}
