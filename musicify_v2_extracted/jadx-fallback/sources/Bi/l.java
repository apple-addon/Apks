package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f1459b;

    public /* synthetic */ l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1458a = r2
            r0.f1459b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f1458a
            switch(r0) {
                case 0: goto L2a;
                case 1: goto L13;
                default: goto L5;
            }
        L5:
            uj.z r4 = (p426uj.AbstractC6333z) r4
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r3 = r3.f1459b
            fj.q r3 = (p130fj.q) r3
            java.lang.String r3 = r3.Y(r4)
            return r3
        L13:
            Vi.Z$a$a r4 = (Vi.Z.a.C0253a) r4
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r4, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r0 = new Vi.C2611h[]{r0, r0, r0}
            java.lang.Object r3 = r3.f1459b
            java.lang.String r3 = (java.lang.String) r3
            r4.a(r3, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2a:
            dj.f r4 = (p087dj.f) r4
            java.lang.Object r3 = r3.f1459b
            Bi.m r3 = (Bi.m) r3
            Hi.N r3 = r3.l()
            dj.c r0 = Bi.s.l
            Ei.P r3 = r3.o0(r0)
            nj.l r3 = r3.l()
            if (r3 == 0) goto L8a
            Mi.c r1 = Mi.c.FROM_BUILTINS
            nj.a r3 = (p288nj.a) r3
            Ei.h r3 = r3.g(r4, r1)
            if (r3 == 0) goto L6d
            boolean r0 = r3 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L51
            Ei.e r3 = (Ei.InterfaceC1072e) r3
            return r3
        L51:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Must be a class descriptor "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = ", but was "
            r1.append(r4)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L6d:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Built-in class "
            r1.<init>(r2)
            dj.c r4 = r0.a(r4)
            r1.append(r4)
            java.lang.String r4 = " is not found"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r3.<init>(r4)
            throw r3
        L8a:
            r3 = 11
            Bi.m.a(r3)
            r3 = 0
            throw r3
    }
}
