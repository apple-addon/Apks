package p459wd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends p459wd.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f82310c;

    public g(p303od.g r3, Ad.n r4) {
            r2 = this;
            r2.<init>(r3, r4)
            java.lang.Class<?> r3 = r3.f67370b
            java.lang.String r3 = r3.getName()
            r4 = 46
            int r4 = r3.lastIndexOf(r4)
            if (r4 >= 0) goto L16
            java.lang.String r3 = "."
            r2.f82310c = r3
            return
        L16:
            int r0 = r4 + 1
            r1 = 0
            java.lang.String r0 = r3.substring(r1, r0)
            r2.f82310c = r0
            r3.substring(r1, r4)
            return
    }

    @Override // p459wd.f, p440vd.b
    public final java.lang.String a(java.lang.Object r2) {
            r1 = this;
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.String r1 = r1.f82310c
            boolean r0 = r2.startsWith(r1)
            if (r0 == 0) goto L1b
            int r1 = r1.length()
            int r1 = r1 + (-1)
            java.lang.String r1 = r2.substring(r1)
            return r1
        L1b:
            return r2
    }
}
