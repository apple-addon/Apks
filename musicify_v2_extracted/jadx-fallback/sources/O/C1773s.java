package O;

/* JADX INFO: renamed from: O.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1773s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<O.C1781w.a> f14231a;

    public C1773s() {
            r3 = this;
            r3.<init>()
            B0.c r0 = new B0.c
            r1 = 16
            O.w$a[] r1 = new O.C1781w.a[r1]
            r2 = 0
            r0.<init>(r2, r1)
            r3.f14231a = r0
            return
    }

    public final void a(java.util.concurrent.CancellationException r6) {
            r5 = this;
            B0.c<O.w$a> r5 = r5.f14231a
            int r0 = r5.f757c
            Nj.j[] r1 = new Nj.InterfaceC1705j[r0]
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r0) goto L17
            T[] r4 = r5.f755a
            r4 = r4[r3]
            O.w$a r4 = (O.C1781w.a) r4
            Nj.l r4 = r4.f14286b
            r1[r3] = r4
            int r3 = r3 + 1
            goto L8
        L17:
            if (r2 >= r0) goto L21
            r3 = r1[r2]
            r3.q(r6)
            int r2 = r2 + 1
            goto L17
        L21:
            int r5 = r5.f757c
            if (r5 != 0) goto L26
            return
        L26:
            java.lang.String r5 = "uncancelled requests present"
            R.d.c(r5)
            return
    }

    public final void b() {
            r4 = this;
            B0.c<O.w$a> r4 = r4.f14231a
            int r0 = r4.f757c
            r1 = 0
            ui.f r0 = p425ui.j.n(r1, r0)
            int r1 = r0.f76976a
            int r0 = r0.f76977b
            if (r1 > r0) goto L21
        Lf:
            T[] r2 = r4.f755a
            r2 = r2[r1]
            O.w$a r2 = (O.C1781w.a) r2
            Nj.l r2 = r2.f14286b
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r2.resumeWith(r3)
            if (r1 == r0) goto L21
            int r1 = r1 + 1
            goto Lf
        L21:
            r4.o()
            return
    }
}
