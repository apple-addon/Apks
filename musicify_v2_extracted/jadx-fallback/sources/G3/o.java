package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements G3.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.TreeSet<G3.h> f4615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4616b;

    public o() {
            r2 = this;
            r2.<init>()
            java.util.TreeSet r0 = new java.util.TreeSet
            G3.n r1 = new G3.n
            r1.<init>()
            r0.<init>(r1)
            r2.f4615a = r0
            return
    }

    @Override // G3.a.b
    public final void a(G3.h r5) {
            r4 = this;
            java.util.TreeSet<G3.h> r0 = r4.f4615a
            r0.remove(r5)
            long r0 = r4.f4616b
            long r2 = r5.f4583c
            long r0 = r0 - r2
            r4.f4616b = r0
            return
    }

    @Override // G3.a.b
    public final void b(G3.r r1, G3.s r2, G3.s r3) {
            r0 = this;
            r0.a(r2)
            r0.c(r1, r3)
            return
    }

    @Override // G3.a.b
    public final void c(G3.r r5, G3.s r6) {
            r4 = this;
            java.util.TreeSet<G3.h> r0 = r4.f4615a
            r0.add(r6)
            long r0 = r4.f4616b
            long r2 = r6.f4583c
            long r0 = r0 + r2
            r4.f4616b = r0
        Lc:
            long r0 = r4.f4616b
            r2 = 104857600(0x6400000, double:5.1806538E-316)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 <= 0) goto L2c
            java.util.TreeSet<G3.h> r6 = r4.f4615a
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L2c
            java.lang.Object r6 = r6.first()
            G3.h r6 = (G3.h) r6
            monitor-enter(r5)
            r5.l(r6)     // Catch: java.lang.Throwable -> L29
            monitor-exit(r5)
            goto Lc
        L29:
            r4 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L29
            throw r4
        L2c:
            return
    }
}
