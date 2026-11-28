package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24252b;

    public /* synthetic */ F(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24251a = r2
            r0.f24252b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f24251a
            switch(r0) {
                case 0: goto L63;
                default: goto L5;
            }
        L5:
            vj.g r5 = (vj.g) r5
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f24252b
            uj.y r4 = (p426uj.C6332y) r4
            r4.getClass()
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.LinkedHashSet<uj.z> r0 = r4.f77086b
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
        L2a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L3f
            java.lang.Object r2 = r0.next()
            uj.z r2 = (p426uj.AbstractC6333z) r2
            uj.z r2 = r2.J0(r5)
            r1.add(r2)
            r2 = 1
            goto L2a
        L3f:
            r0 = 0
            if (r2 != 0) goto L43
            goto L5a
        L43:
            uj.z r2 = r4.f77085a
            if (r2 == 0) goto L4b
            uj.z r0 = r2.J0(r5)
        L4b:
            uj.y r5 = new uj.y
            r5.<init>(r1)
            uj.y r1 = new uj.y
            java.util.LinkedHashSet<uj.z> r5 = r5.f77086b
            r1.<init>(r5)
            r1.f77085a = r0
            r0 = r1
        L5a:
            if (r0 != 0) goto L5d
            goto L5e
        L5d:
            r4 = r0
        L5e:
            uj.H r4 = r4.f()
            return r4
        L63:
            Vi.Z$a$a r5 = (Vi.Z.a.C0253a) r5
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r5, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h r1 = Vi.Q.f24270c
            Vi.h[] r0 = new Vi.C2611h[]{r0, r1}
            java.lang.Object r4 = r4.f24252b
            java.lang.String r4 = (java.lang.String) r4
            r5.a(r4, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
