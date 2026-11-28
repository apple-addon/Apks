package X;

/* JADX INFO: renamed from: X.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2695w implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25359c;

    public /* synthetic */ C2695w(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f25357a = r2
            r0.f25358b = r1
            r0.f25359c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f25357a
            switch(r0) {
                case 0: goto L12;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f25358b
            androidx.room.a$a r0 = (androidx.room.AbstractC2967a.C0400a) r0
            java.lang.Object r3 = r3.f25359c
            java.lang.String r3 = (java.lang.String) r3
            o5.a r3 = r0.a(r3)
            return r3
        L12:
            java.lang.Object r0 = r3.f25358b
            X.d r0 = (X.C2677d) r0
            boolean r1 = r0.d()
            if (r1 == 0) goto L2c
            X.z r1 = new X.z
            r2 = 0
            r1.<init>(r0, r2)
            r0 = 3
            java.lang.Object r3 = r3.f25359c
            Nj.G r3 = (Nj.G) r3
            Nj.C1699g.c(r3, r2, r2, r1, r0)
            r3 = 1
            goto L2d
        L2c:
            r3 = 0
        L2d:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
    }
}
