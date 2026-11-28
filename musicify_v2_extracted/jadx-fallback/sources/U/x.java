package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21718a;

    public /* synthetic */ x(int r1) {
            r0 = this;
            r0.f21718a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f21718a
            switch(r0) {
                case 0: goto L37;
                case 1: goto L22;
                case 2: goto L14;
                default: goto L5;
            }
        L5:
            z1.b0 r0 = new z1.b0
            if (r1 == 0) goto Lc
            java.lang.String r1 = (java.lang.String) r1
            goto Ld
        Lc:
            r1 = 0
        Ld:
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
        L14:
            m7.d r1 = (p258m7.d) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.f65130g
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L22:
            androidx.fragment.app.t r1 = (androidx.fragment.app.ActivityC2871t) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L37:
            m1.y0$a r1 = (m1.y0.a) r1
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
