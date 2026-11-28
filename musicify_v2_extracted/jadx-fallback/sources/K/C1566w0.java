package K;

/* JADX INFO: renamed from: K.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1566w0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f9823b;

    public /* synthetic */ C1566w0(java.lang.String r1, int r2) {
            r0 = this;
            r0.f9822a = r2
            r0.f9823b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f9822a
            switch(r0) {
                case 0: goto L45;
                case 1: goto L24;
                default: goto L5;
            }
        L5:
            androidx.work.impl.WorkDatabase r2 = (androidx.work.impl.WorkDatabase) r2
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r2, r0)
            A3.f r0 = U5.z.f22168z
            U5.A r2 = r2.g()
            java.lang.String r1 = r1.f9823b
            java.util.List r1 = r2.m(r1)
            java.lang.Object r1 = r0.apply(r1)
            java.lang.String r2 = "apply(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.util.List r1 = (java.util.List) r1
            return r1
        L24:
            java.lang.String r1 = r1.f9823b
            o5.a r2 = (p295o5.a) r2
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "DELETE from WorkProgress where work_spec_id=?"
            o5.c r2 = r2.J0(r0)
            r0 = 1
            r2.J(r0, r1)     // Catch: java.lang.Throwable -> L40
            r2.H0()     // Catch: java.lang.Throwable -> L40
            r2.close()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L40:
            r1 = move-exception
            r2.close()
            throw r1
        L45:
            w1.L r2 = (p447w1.L) r2
            java.lang.String r1 = r1.f9823b
            p447w1.H.h(r1, r2)
            r1 = 5
            p447w1.H.n(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
