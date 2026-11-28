package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f67511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f67512c;

    public /* synthetic */ F(int r2, C7.a r3) {
            r1 = this;
            r0 = 1
            r1.f67510a = r0
            r1.<init>()
            r1.f67511b = r2
            r1.f67512c = r3
            return
    }

    public /* synthetic */ F(p311p0.B r2, int r3) {
            r1 = this;
            r0 = 0
            r1.f67510a = r0
            r1.<init>()
            r1.f67512c = r2
            r1.f67511b = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f67510a
            switch(r0) {
                case 0: goto L24;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f67512c
            C7.a r0 = (C7.a) r0
            java.lang.String r0 = r0.f1915a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "related-shelf index="
            r1.<init>(r2)
            int r3 = r3.f67511b
            r1.append(r3)
            java.lang.String r3 = " key="
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r1.toString()
            return r3
        L24:
            java.lang.Object r0 = r3.f67512c
            p0.B r0 = (p311p0.B) r0
            z1.Q r0 = r0.f67494d
            z1.s r0 = r0.f86314b
            int r3 = r3.f67511b
            int r3 = r0.d(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
    }
}
