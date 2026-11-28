package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18442b;

    public /* synthetic */ w(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18441a = r2
            r0.f18442b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            int r0 = r7.f18441a
            switch(r0) {
                case 0: goto L27;
                default: goto L5;
            }
        L5:
            java.lang.Object r7 = r7.f18442b
            yi.y$a r7 = (p503yi.C6951y.a) r7
            java.util.Collection r0 = r7.a()
            vi.l<java.lang.Object>[] r1 = p503yi.C6951y.a.f85801n
            r2 = 11
            r1 = r1[r2]
            yi.j0$a r7 = r7.f85809j
            java.lang.Object r7 = r7.invoke()
            java.lang.String r1 = "getValue(...)"
            kotlin.jvm.internal.l.f(r7, r1)
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r7 = p042bi.v.u0(r7, r0)
            return r7
        L27:
            java.lang.Object r7 = r7.f18442b
            Ri.z r7 = (Ri.z) r7
            Qi.i r0 = r7.f18449h
            Qi.c r0 = r0.f15907a
            dj.c r1 = r7.f6418e
            dj.d r1 = r1.f56897a
            java.lang.String r1 = r1.f56900a
            Wi.z r0 = r0.l
            r0.a(r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            bi.w r1 = p042bi.w.f36257a
        L41:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8a
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            lj.b r3 = p249lj.b.c(r2)
            dj.c r4 = new dj.c
            r5 = 46
            java.lang.String r3 = r3.f64547a
            r6 = 47
            java.lang.String r3 = r3.replace(r6, r5)
            r4.<init>(r3)
            dj.b r3 = new dj.b
            dj.c r5 = r4.b()
            dj.d r4 = r4.f56897a
            dj.f r4 = r4.f()
            r3.<init>(r5, r4)
            Qi.i r4 = r7.f18449h
            Qi.c r4 = r4.f15907a
            cj.e r5 = r7.f18450j
            Ji.g r4 = r4.f15876c
            Wi.u r3 = Wi.t.a(r4, r3, r5)
            if (r3 == 0) goto L83
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r2, r3)
            goto L84
        L83:
            r4 = 0
        L84:
            if (r4 == 0) goto L41
            r0.add(r4)
            goto L41
        L8a:
            java.util.Map r7 = p042bi.H.y(r0)
            return r7
    }
}
