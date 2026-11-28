package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2200a;

    public /* synthetic */ B(int r1) {
            r0 = this;
            r0.f2200a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r4 = r4.f2200a
            switch(r4) {
                case 0: goto L38;
                case 1: goto L2f;
                default: goto L5;
            }
        L5:
            L0.w r5 = (L0.w) r5
            java.util.List r6 = (java.util.List) r6
            java.util.ArrayList r4 = new java.util.ArrayList
            int r0 = r6.size()
            r4.<init>(r0)
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
        L1a:
            if (r1 >= r0) goto L2e
            java.lang.Object r2 = r6.get(r1)
            z1.c$d r2 = (p507z1.C7015c.d) r2
            L0.u r3 = p507z1.H.f86249c
            java.lang.Object r2 = p507z1.H.a(r2, r3, r5)
            r4.add(r2)
            int r1 = r1 + 1
            goto L1a
        L2e:
            return r4
        L2f:
            g3.o r5 = (p135g3.o) r5
            X2.s r6 = (X2.s) r6
            r5.f58574d = r6
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L38:
            U0.d r5 = (U0.d) r5
            U0.d r6 = (U0.d) r6
            java.lang.String r4 = "draggingItem"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "item"
            kotlin.jvm.internal.l.g(r6, r4)
            long r0 = r6.d()
            boolean r4 = r5.a(r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
    }
}
