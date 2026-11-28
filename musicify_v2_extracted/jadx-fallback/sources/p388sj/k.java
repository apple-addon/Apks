package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sj.j.c f75751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p388sj.j f75752b;

    public k(sj.j.c r1, p388sj.j r2) {
            r0 = this;
            r0.<init>()
            r0.f75751a = r1
            r0.f75752b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r2 = r7
            dj.f r2 = (p087dj.f) r2
            java.lang.String r7 = "name"
            kotlin.jvm.internal.l.g(r2, r7)
            sj.j$c r7 = r6.f75751a
            java.util.LinkedHashMap r0 = r7.f75747a
            java.lang.Object r0 = r0.get(r2)
            Yi.f r0 = (Yi.f) r0
            if (r0 == 0) goto L36
            sj.j r1 = r6.f75752b
            qj.n r6 = r1.f75739x
            qj.l r6 = r6.f74461a
            tj.c r6 = r6.f74441a
            sj.a r4 = new sj.a
            qj.n r3 = r1.f75739x
            qj.l r3 = r3.f74461a
            tj.c r3 = r3.f74441a
            sj.l r5 = new sj.l
            r5.<init>(r1, r0)
            r4.<init>(r3, r5)
            Ei.b0$a r5 = Ei.b0.f3431a
            tj.i<java.util.Set<dj.f>> r3 = r7.f75749c
            r0 = r6
            Hi.z r6 = Hi.C1226z.U(r0, r1, r2, r3, r4, r5)
            return r6
        L36:
            r6 = 0
            return r6
    }
}
