package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11330d;

    public /* synthetic */ i(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f11327a = r4
            r0.f11328b = r1
            r0.f11329c = r2
            r0.f11330d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f11327a
            switch(r0) {
                case 0: goto L48;
                default: goto L5;
            }
        L5:
            O4.s r7 = (O4.C1808s) r7
            java.lang.String r0 = "backStackEntry"
            kotlin.jvm.internal.l.g(r7, r0)
            O4.G r0 = r7.f14721b
            r1 = 0
            if (r0 == 0) goto L12
            goto L13
        L12:
            r0 = r1
        L13:
            if (r0 != 0) goto L16
            goto L2e
        L16:
            R4.c r2 = r7.f14727h
            android.os.Bundle r3 = r2.a()
            java.lang.Object r4 = r6.f11329c
            O4.L r4 = (O4.L) r4
            java.lang.Object r5 = r6.f11330d
            O4.S$a r5 = (O4.S.a) r5
            java.lang.Object r6 = r6.f11328b
            O4.S r6 = (O4.S) r6
            O4.G r3 = r6.c(r0, r3, r4, r5)
            if (r3 != 0) goto L30
        L2e:
            r7 = r1
            goto L47
        L30:
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L37
            goto L47
        L37:
            O4.U r6 = r6.b()
            android.os.Bundle r7 = r2.a()
            android.os.Bundle r7 = r3.d(r7)
            O4.s r7 = r6.a(r3, r7)
        L47:
            return r7
        L48:
            z0.S r7 = (p506z0.S) r7
            java.lang.Object r7 = r6.f11328b
            L0.l r7 = (L0.l) r7
            F.K<java.lang.Object, L0.n> r0 = r7.f11340b
            java.lang.Object r1 = r6.f11329c
            boolean r0 = r0.a(r1)
            if (r0 != 0) goto L6c
            java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r0 = r7.f11339a
            r0.remove(r1)
            F.K<java.lang.Object, L0.n> r0 = r7.f11340b
            java.lang.Object r6 = r6.f11330d
            L0.r r6 = (L0.r) r6
            r0.m(r1, r6)
            L0.k r0 = new L0.k
            r0.<init>(r7, r1, r6)
            return r0
        L6c:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Key "
            r6.<init>(r7)
            r6.append(r1)
            java.lang.String r7 = " was used multiple times "
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }
}
