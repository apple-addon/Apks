package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f22109b;

    public /* synthetic */ O(java.lang.String r1, int r2) {
            r0 = this;
            r0.f22108a = r2
            r0.f22109b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            java.lang.String r0 = r3.f22109b
            r1 = 0
            int r3 = r3.f22108a
            switch(r3) {
                case 0: goto L18;
                default: goto L8;
            }
        L8:
            w1.L r4 = (p447w1.L) r4
            java.lang.String r3 = "$this$semantics"
            kotlin.jvm.internal.l.g(r4, r3)
            p447w1.H.n(r4, r1)
            p447w1.H.h(r0, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L18:
            o5.a r4 = (p295o5.a) r4
            java.lang.String r3 = "_connection"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)"
            o5.c r3 = r4.J0(r3)
            r4 = 1
            r3.J(r4, r0)     // Catch: java.lang.Throwable -> L42
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L42
            r4.<init>()     // Catch: java.lang.Throwable -> L42
        L2e:
            boolean r0 = r3.H0()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L44
            byte[] r0 = r3.i0(r1)     // Catch: java.lang.Throwable -> L42
            androidx.work.b r2 = androidx.work.b.f34062b     // Catch: java.lang.Throwable -> L42
            androidx.work.b r0 = androidx.work.b.C0407b.a(r0)     // Catch: java.lang.Throwable -> L42
            r4.add(r0)     // Catch: java.lang.Throwable -> L42
            goto L2e
        L42:
            r4 = move-exception
            goto L48
        L44:
            r3.close()
            return r4
        L48:
            r3.close()
            throw r4
    }
}
