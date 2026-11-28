package L1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11359a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f11359a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r19, java.lang.Object r20) {
            r18 = this;
            r0 = r18
            int r0 = r0.f11359a
            switch(r0) {
                case 0: goto L48;
                case 1: goto L25;
                case 2: goto L16;
                default: goto L7;
            }
        L7:
            r0 = r19
            L0.w r0 = (L0.w) r0
            r0 = r20
            K1.j r0 = (K1.j) r0
            int r0 = r0.f9879a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L16:
            r0 = r19
            b3.a r0 = (p027b3.a) r0
            r1 = r20
            g3.a$a r1 = (p135g3.C4987a.C0691a) r1
            int r1 = r1.f58554a
            r0.f35002e = r1
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L25:
            r3 = r19
            java.lang.String r3 = (java.lang.String) r3
            r4 = r20
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r4, r0)
            Q7.e r1 = new Q7.e
            Q7.e$a r2 = Q7.e.a.MLI_CONNECTIVITY
            r10 = 0
            r11 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 2036(0x7f4, float:2.853E-42)
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r1
        L48:
            r0 = r19
            z0.n r0 = (p506z0.InterfaceC6988n) r0
            r1 = r20
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r3 = 2
            r4 = 1
            if (r2 == r3) goto L5c
            r2 = r4
            goto L5d
        L5c:
            r2 = 0
        L5d:
            r1 = r1 & r4
            boolean r1 = r0.s(r1, r2)
            if (r1 == 0) goto L7a
            r15 = 0
            r17 = 6
            r2 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = r0
            p331q0.g1.c(r2, r3, r5, r7, r9, r11, r12, r13, r14, r15, r16, r17)
            goto L7f
        L7a:
            r16 = r0
            r16.I()
        L7f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
