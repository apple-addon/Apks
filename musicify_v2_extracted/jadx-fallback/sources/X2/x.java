package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25547a;

    public /* synthetic */ x(int r1) {
            r0 = this;
            r1 = 2
            r0.f25547a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ x(int r1, byte r2) {
            r0 = this;
            r0.f25547a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r4 = r4.f25547a
            switch(r4) {
                case 0: goto L71;
                case 1: goto L43;
                case 2: goto L31;
                default: goto L5;
            }
        L5:
            L0.w r5 = (L0.w) r5
            G1.c r6 = (G1.c) r6
            java.util.List<G1.b> r4 = r6.f4538a
            java.util.ArrayList r6 = new java.util.ArrayList
            int r0 = r4.size()
            r6.<init>(r0)
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
        L1c:
            if (r1 >= r0) goto L30
            java.lang.Object r2 = r4.get(r1)
            G1.b r2 = (G1.b) r2
            L0.u r3 = p507z1.H.f86242B
            java.lang.Object r2 = p507z1.H.a(r2, r3, r5)
            r6.add(r2)
            int r1 = r1 + 1
            goto L1c
        L30:
            return r6
        L31:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            p453w7.C.d(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L43:
            java.lang.String r5 = (java.lang.String) r5
            ei.e$a r6 = (ei.e.a) r6
            java.lang.String r4 = "acc"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "element"
            kotlin.jvm.internal.l.g(r6, r4)
            int r4 = r5.length()
            if (r4 != 0) goto L5c
            java.lang.String r4 = r6.toString()
            goto L70
        L5c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r5)
            java.lang.String r5 = ", "
            r4.append(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
        L70:
            return r4
        L71:
            X2.n r5 = (X2.n) r5
            X2.E r6 = (X2.E) r6
            r5.f25524b = r6
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
