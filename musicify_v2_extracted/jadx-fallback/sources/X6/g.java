package X6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25880b;

    public g(java.lang.String r2) {
            r1 = this;
            r0 = 0
            r1.f25879a = r0
            r1.<init>()
            r1.f25880b = r2
            return
    }

    public g(p446w0.N4 r2) {
            r1 = this;
            r0 = 1
            r1.f25879a = r0
            H0.h r0 = p446w0.C6505u0.f79792a
            r1.<init>()
            r1.f25880b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f25879a
            switch(r0) {
                case 0: goto L35;
                default: goto L5;
            }
        L5:
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0 = r9 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L16
            r0 = r3
            goto L17
        L16:
            r0 = r2
        L17:
            r9 = r9 & r3
            boolean r9 = r8.s(r9, r0)
            if (r9 == 0) goto L2f
            java.lang.Object r7 = r7.f25880b
            w0.N4 r7 = (p446w0.N4) r7
            kotlin.jvm.internal.l.d(r7)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            H0.h r0 = p446w0.C6505u0.f79792a
            r0.invoke(r7, r8, r9)
            goto L32
        L2f:
            r8.I()
        L32:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L35:
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r8 = r8 & 3
            r9 = 2
            if (r8 != r9) goto L4e
            boolean r8 = r5.j()
            if (r8 != 0) goto L4a
            goto L4e
        L4a:
            r5.I()
            goto L5b
        L4e:
            java.lang.Object r7 = r7.f25880b
            r1 = r7
            java.lang.String r1 = (java.lang.String) r1
            r6 = 0
            r0 = 0
            r2 = 0
            r3 = 0
            p014ac.g.a(r0, r1, r2, r3, r5, r6)
        L5b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
