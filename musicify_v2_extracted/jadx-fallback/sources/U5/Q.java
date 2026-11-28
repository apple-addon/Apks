package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f22114b;

    public /* synthetic */ Q(java.lang.String r1, int r2) {
            r0 = this;
            r0.f22113a = r2
            r0.f22114b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            java.lang.String r1 = r5.f22114b
            int r5 = r5.f22113a
            switch(r5) {
                case 0: goto L2d;
                default: goto L8;
            }
        L8:
            V.M r6 = (V.M) r6
            int r5 = com.apple.android.music.concerts.ConcertHubRoomFragment.f42801e
            java.lang.String r5 = "$this$StackedGridScreen"
            kotlin.jvm.internal.l.g(r6, r5)
            E1.K r5 = new E1.K
            r2 = 8
            r5.<init>(r2)
            com.apple.android.music.concerts.ConcertHubRoomFragment$c r2 = new com.apple.android.music.concerts.ConcertHubRoomFragment$c
            r2.<init>(r1)
            H0.h r1 = new H0.h
            r3 = 462871593(0x1b96dc29, float:2.4957694E-22)
            r1.<init>(r3, r2, r0)
            r0 = 5
            r2 = 0
            V.M.c(r6, r2, r5, r1, r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L2d:
            o5.a r6 = (p295o5.a) r6
            java.lang.String r5 = "_connection"
            kotlin.jvm.internal.l.g(r6, r5)
            java.lang.String r5 = "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"
            o5.c r5 = r6.J0(r5)
            r5.J(r0, r1)     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6d
            r6.<init>()     // Catch: java.lang.Throwable -> L6d
        L42:
            boolean r1 = r5.H0()     // Catch: java.lang.Throwable -> L6d
            if (r1 == 0) goto L6f
            r1 = 0
            java.lang.String r1 = r5.y0(r1)     // Catch: java.lang.Throwable -> L6d
            long r2 = r5.n0(r0)     // Catch: java.lang.Throwable -> L6d
            int r2 = (int) r2     // Catch: java.lang.Throwable -> L6d
            M5.C$b r2 = U5.X.f(r2)     // Catch: java.lang.Throwable -> L6d
            U5.z$b r3 = new U5.z$b     // Catch: java.lang.Throwable -> L6d
            java.lang.String r4 = "id"
            kotlin.jvm.internal.l.g(r1, r4)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r4 = "state"
            kotlin.jvm.internal.l.g(r2, r4)     // Catch: java.lang.Throwable -> L6d
            r3.<init>()     // Catch: java.lang.Throwable -> L6d
            r3.f22192a = r1     // Catch: java.lang.Throwable -> L6d
            r3.f22193b = r2     // Catch: java.lang.Throwable -> L6d
            r6.add(r3)     // Catch: java.lang.Throwable -> L6d
            goto L42
        L6d:
            r6 = move-exception
            goto L73
        L6f:
            r5.close()
            return r6
        L73:
            r5.close()
            throw r6
    }
}
