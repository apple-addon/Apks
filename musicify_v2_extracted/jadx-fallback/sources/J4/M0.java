package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M0 implements C3.C1004w.a, p316p5.c.InterfaceC0799c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8183a;

    public /* synthetic */ M0(java.lang.Object r1) {
            r0 = this;
            r0.f8183a = r1
            r0.<init>()
            return
    }

    @Override // p316p5.c.InterfaceC0799c
    public p316p5.c a(p5.c.b r7) {
            r6 = this;
            java.lang.Object r6 = r6.f8183a
            r1 = r6
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r6 = "callback"
            p5.c$a r3 = r7.f68100c
            kotlin.jvm.internal.l.g(r3, r6)
            java.lang.String r2 = r7.f68099b
            if (r2 == 0) goto L1e
            int r6 = r2.length()
            if (r6 == 0) goto L1e
            q5.e r0 = new q5.e
            r4 = 1
            r5 = r4
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L1e:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Must set a non-null database name to a configuration that uses the no backup directory."
            r6.<init>(r7)
            throw r6
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8183a
            J4.m4 r0 = (J4.m4) r0
            B3.c r0 = r0.f8813r
            Uf.l0 r0 = r0.f872a
            r1.onCues(r0)
            return
    }
}
