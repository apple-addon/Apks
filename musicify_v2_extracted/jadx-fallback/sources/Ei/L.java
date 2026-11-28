package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f3416b;

    public /* synthetic */ L(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3415a = r2
            r0.f3416b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.lang.String r0 = "it"
            java.lang.Object r1 = r2.f3416b
            int r2 = r2.f3415a
            switch(r2) {
                case 0: goto L41;
                case 1: goto L2a;
                case 2: goto L19;
                default: goto L9;
            }
        L9:
            Yi.p r3 = (Yi.p) r3
            kotlin.jvm.internal.l.g(r3, r0)
            qj.N r1 = (p348qj.N) r1
            qj.n r2 = r1.f74411a
            aj.g r2 = r2.f74464d
            Yi.p r2 = p021aj.f.a(r3, r2)
            return r2
        L19:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "The request was cancelled"
            r2.<init>(r3)
            Nj.l r1 = (Nj.C1709l) r1
            r1.q(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2a:
            Vi.Z$a$a r3 = (Vi.Z.a.C0253a) r3
            java.lang.String r2 = "$this$function"
            kotlin.jvm.internal.l.g(r3, r2)
            Vi.h r2 = Vi.Q.f24269b
            Vi.h r0 = Vi.Q.f24270c
            Vi.h[] r2 = new Vi.C2611h[]{r2, r0}
            java.lang.String r1 = (java.lang.String) r1
            r3.b(r1, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L41:
            dj.c r3 = (p087dj.c) r3
            kotlin.jvm.internal.l.g(r3, r0)
            dj.d r2 = r3.f56897a
            boolean r2 = r2.c()
            if (r2 != 0) goto L5c
            dj.c r2 = r3.b()
            dj.c r1 = (p087dj.c) r1
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L5c
            r2 = 1
            goto L5d
        L5c:
            r2 = 0
        L5d:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
