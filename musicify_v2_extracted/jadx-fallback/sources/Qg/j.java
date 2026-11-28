package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Qg.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ve.l<java.lang.String> f15851a;

    public j(Ve.l<java.lang.String> r1) {
            r0 = this;
            r0.<init>()
            r0.f15851a = r1
            return
    }

    @Override // Qg.m
    public final boolean a(java.lang.Exception r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Qg.m
    public final boolean b(Sg.a r3) {
            r2 = this;
            Sg.c$a r0 = r3.f()
            Sg.c$a r1 = Sg.c.a.UNREGISTERED
            if (r0 != r1) goto L9
            goto L1a
        L9:
            Sg.c$a r0 = r3.f()
            Sg.c$a r1 = Sg.c.a.REGISTERED
            if (r0 != r1) goto L12
            goto L1a
        L12:
            Sg.c$a r0 = r3.f()
            Sg.c$a r1 = Sg.c.a.REGISTER_ERROR
            if (r0 != r1) goto L23
        L1a:
            Ve.l<java.lang.String> r2 = r2.f15851a
            java.lang.String r3 = r3.f20626b
            r2.d(r3)
            r2 = 1
            return r2
        L23:
            r2 = 0
            return r2
    }
}
