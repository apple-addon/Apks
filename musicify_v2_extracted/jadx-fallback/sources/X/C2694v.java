package X;

/* JADX INFO: renamed from: X.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2694v implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25356c;

    public /* synthetic */ C2694v(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f25354a = r2
            r0.f25355b = r1
            r0.f25356c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f25354a
            switch(r0) {
                case 0: goto L17;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f25355b
            androidx.room.a$a r0 = (androidx.room.AbstractC2967a.C0400a) r0
            java.lang.Object r3 = r3.f25356c
            java.lang.String r3 = (java.lang.String) r3
            o5.a r3 = r0.a(r3)
            java.lang.String r0 = "PRAGMA query_only = 1"
            H1.a.j(r0, r3)
            return r3
        L17:
            java.lang.Object r0 = r3.f25355b
            X.d r0 = (X.C2677d) r0
            boolean r1 = r0.c()
            if (r1 == 0) goto L31
            X.y r1 = new X.y
            r2 = 0
            r1.<init>(r0, r2)
            r0 = 3
            java.lang.Object r3 = r3.f25356c
            Nj.G r3 = (Nj.G) r3
            Nj.C1699g.c(r3, r2, r2, r1, r0)
            r3 = 1
            goto L32
        L31:
            r3 = 0
        L32:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
    }
}
