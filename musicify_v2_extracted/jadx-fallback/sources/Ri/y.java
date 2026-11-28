package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18446b;

    public /* synthetic */ y(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18445a = r2
            r0.f18446b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = r5.f18445a
            switch(r0) {
                case 0: goto L27;
                default: goto L5;
            }
        L5:
            java.lang.Object r5 = r5.f18446b
            yi.y$a r5 = (p503yi.C6951y.a) r5
            java.util.Collection r0 = r5.a()
            vi.l<java.lang.Object>[] r1 = p503yi.C6951y.a.f85801n
            r2 = 10
            r1 = r1[r2]
            yi.j0$a r5 = r5.f85808i
            java.lang.Object r5 = r5.invoke()
            java.lang.String r1 = "getValue(...)"
            kotlin.jvm.internal.l.f(r5, r1)
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r5 = p042bi.v.u0(r5, r0)
            return r5
        L27:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.Object r5 = r5.f18446b
            Ri.z r5 = (Ri.z) r5
            r5.getClass()
            vi.l<java.lang.Object>[] r1 = Ri.z.f18447H
            r2 = 0
            r1 = r1[r2]
            tj.i r5 = r5.f18451k
            java.lang.Object r5 = D1.v.f(r5, r1)
            java.util.Map r5 = (java.util.Map) r5
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L48:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L92
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            Wi.u r1 = (Wi.u) r1
            lj.b r2 = p249lj.b.c(r2)
            Xi.a r1 = r1.b()
            Xi.a$a r3 = r1.f26433a
            int[] r4 = Ri.z.a.f18454a
            int r3 = r3.ordinal()
            r3 = r4[r3]
            r4 = 1
            if (r3 == r4) goto L7d
            r1 = 2
            if (r3 == r1) goto L79
            goto L48
        L79:
            r0.put(r2, r2)
            goto L48
        L7d:
            Xi.a$a r3 = r1.f26433a
            Xi.a$a r4 = Xi.a.EnumC0281a.MULTIFILE_CLASS_PART
            if (r3 != r4) goto L86
            java.lang.String r1 = r1.f26438f
            goto L87
        L86:
            r1 = 0
        L87:
            if (r1 != 0) goto L8a
            goto L48
        L8a:
            lj.b r1 = p249lj.b.c(r1)
            r0.put(r2, r1)
            goto L48
        L92:
            return r0
    }
}
