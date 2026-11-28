package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Ak.InterfaceC0952f, Dh.e, Ve.InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f685a;

    public s() {
            r4 = this;
            r4.<init>()
            L3.e r0 = new L3.e
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            r3 = 5
            r0.<init>(r3, r1, r2)
            r4.f685a = r0
            return
    }

    public /* synthetic */ s(java.lang.Object r1) {
            r0 = this;
            r0.f685a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r2 = r2.f685a
            E8.e r2 = (E8.e) r2
            s8.a r2 = r2.f3271d
            E8.i r0 = new E8.i
            java.lang.String r3 = r3.getMessage()
            java.lang.String r1 = "DownloadManagerV3 "
            java.lang.String r3 = A.b.e(r1, r3)
            r0.<init>(r3)
            r2.getClass()
            r0.getMessage()
            p080dc.c.c(r0)
            return
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k r10) {
            r9 = this;
            java.lang.Object r9 = r9.f685a
            com.google.android.gms.internal.cast.Z r9 = (com.google.android.gms.internal.cast.Z) r9
            r9.getClass()
            boolean r0 = r10.o()
            ge.b r1 = com.google.android.gms.internal.cast.Z.f53037m
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3c
            java.lang.Object r10 = r10.k()
            android.os.Bundle r10 = (android.os.Bundle) r10
            java.lang.String r0 = "com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"
            if (r10 == 0) goto L23
            boolean r4 = r10.containsKey(r0)
            if (r4 == 0) goto L23
            r4 = r2
            goto L24
        L23:
            r4 = r3
        L24:
            if (r2 == r4) goto L29
            java.lang.String r5 = "not existed"
            goto L2b
        L29:
            java.lang.String r5 = "existed"
        L2b:
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "The module-to-client output switcher flag %s"
            r1.a(r6, r5)
            if (r4 == 0) goto L3c
            boolean r10 = r10.getBoolean(r0)
            r9.f53043k = r10
        L3c:
            boolean r10 = r9.f53043k
            N4.m r0 = r9.f53038f
            if (r0 == 0) goto La2
            ce.c r0 = r9.f53039g
            if (r0 != 0) goto L47
            goto La2
        L47:
            if (r10 == 0) goto L4f
            boolean r10 = r0.f37255y
            if (r10 == 0) goto L4f
            r10 = r2
            goto L50
        L4f:
            r10 = r3
        L50:
            N4.q$a r4 = new N4.q$a
            r4.<init>()
            r4.f12885b = r10
            boolean r5 = r0.l
            r4.f12887d = r5
            boolean r6 = r0.f37253k
            r4.f12886c = r6
            boolean r0 = r0.f37243T
            r4.f12888e = r0
            N4.q r0 = new N4.q
            r0.<init>(r4)
            N4.m.l(r0)
            boolean r0 = r9.f53042j
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r10)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r5)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r7, r8, r6}
            java.lang.String r6 = "media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b"
            r1.c(r6, r4)
            com.google.android.gms.internal.cast.d0 r9 = r9.f53041i
            if (r9 == 0) goto L92
            if (r0 == 0) goto L8f
            if (r10 == 0) goto L8f
            goto L90
        L8f:
            r2 = r3
        L90:
            r9.f53106f = r2
        L92:
            if (r0 == 0) goto L9b
            if (r10 == 0) goto L9b
            com.google.android.gms.internal.cast.N2 r9 = com.google.android.gms.internal.cast.N2.zzJ
            com.google.android.gms.internal.cast.C4507t3.a(r9)
        L9b:
            if (r5 == 0) goto La2
            com.google.android.gms.internal.cast.N2 r9 = com.google.android.gms.internal.cast.N2.zzK
            com.google.android.gms.internal.cast.C4507t3.a(r9)
        La2:
            return
    }

    @Override // Ak.InterfaceC0952f
    public void c(Ak.InterfaceC0950d r2, java.lang.Throwable r3) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            ai.q$a r2 = p020ai.r.a(r3)
            java.lang.Object r1 = r1.f685a
            Nj.l r1 = (Nj.C1709l) r1
            r1.resumeWith(r2)
            return
    }

    @Override // Ak.InterfaceC0952f
    public void g(Ak.InterfaceC0950d r2, Ak.E r3) {
            r1 = this;
            java.lang.String r0 = "call"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f685a
            Nj.l r1 = (Nj.C1709l) r1
            r1.resumeWith(r3)
            return
    }
}
