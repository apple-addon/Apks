package p459wd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends p459wd.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f82309c;

    public d(p440vd.b r1, p303od.c r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f82309c = r3
            return
    }

    @Override // p459wd.a, p440vd.d
    public /* bridge */ /* synthetic */ p440vd.d a(p303od.c r1) {
            r0 = this;
            wd.d r0 = r0.h(r1)
            return r0
    }

    @Override // p459wd.l, p440vd.d
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f82309c
            return r0
    }

    @Override // p459wd.a, p440vd.d
    public hd.A.a c() {
            r0 = this;
            hd.A$a r0 = hd.A.a.PROPERTY
            return r0
    }

    @Override // p459wd.a
    public /* bridge */ /* synthetic */ p459wd.a g(p303od.c r1) {
            r0 = this;
            wd.d r0 = r0.h(r1)
            return r0
    }

    public p459wd.d h(p303od.c r3) {
            r2 = this;
            od.c r0 = r2.f82323b
            if (r0 != r3) goto L5
            return r2
        L5:
            wd.d r0 = new wd.d
            vd.b r1 = r2.f82322a
            java.lang.String r2 = r2.f82309c
            r0.<init>(r1, r3, r2)
            return r0
    }
}
