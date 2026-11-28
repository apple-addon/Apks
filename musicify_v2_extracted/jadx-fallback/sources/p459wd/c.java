package p459wd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p459wd.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f82308c;

    public c(p440vd.b r1, p303od.c r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f82308c = r3
            return
    }

    @Override // p440vd.d
    public final p440vd.d a(p303od.c r3) {
            r2 = this;
            od.c r0 = r2.f82323b
            if (r0 != r3) goto L5
            return r2
        L5:
            wd.c r0 = new wd.c
            vd.b r1 = r2.f82322a
            java.lang.String r2 = r2.f82308c
            r0.<init>(r1, r3, r2)
            return r0
    }

    @Override // p459wd.l, p440vd.d
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f82308c
            return r0
    }

    @Override // p440vd.d
    public final hd.A.a c() {
            r0 = this;
            hd.A$a r0 = hd.A.a.EXTERNAL_PROPERTY
            return r0
    }
}
