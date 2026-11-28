package Eh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Ah.b, Ah.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.LinkedList f3395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f3396b;

    @Override // Ah.c
    public final boolean a(Ah.b r1) {
            r0 = this;
            boolean r0 = r0.b(r1)
            if (r0 == 0) goto Ld
            Oh.l r1 = (Oh.l) r1
            r1.dispose()
            r0 = 1
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // Ah.c
    public final boolean b(Ah.b r3) {
            r2 = this;
            boolean r0 = r2.f3396b
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            monitor-enter(r2)
            boolean r0 = r2.f3396b     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
            return r1
        Ld:
            r3 = move-exception
            goto L1f
        Lf:
            java.util.LinkedList r0 = r2.f3395a     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto L1d
            boolean r3 = r0.remove(r3)     // Catch: java.lang.Throwable -> Ld
            if (r3 != 0) goto L1a
            goto L1d
        L1a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
            r2 = 1
            return r2
        L1d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
            return r1
        L1f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
            throw r3
    }

    @Override // Ah.c
    public final boolean c(Ah.b r2) {
            r1 = this;
            boolean r0 = r1.f3396b
            if (r0 != 0) goto L21
            monitor-enter(r1)
            boolean r0 = r1.f3396b     // Catch: java.lang.Throwable -> L15
            if (r0 != 0) goto L1d
            java.util.LinkedList r0 = r1.f3395a     // Catch: java.lang.Throwable -> L15
            if (r0 != 0) goto L17
            java.util.LinkedList r0 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L15
            r0.<init>()     // Catch: java.lang.Throwable -> L15
            r1.f3395a = r0     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r2 = move-exception
            goto L1f
        L17:
            r0.add(r2)     // Catch: java.lang.Throwable -> L15
            r2 = 1
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            return r2
        L1d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            goto L21
        L1f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L15
            throw r2
        L21:
            r2.dispose()
            r1 = 0
            return r1
    }

    @Override // Ah.b
    public final void dispose() {
            r3 = this;
            boolean r0 = r3.f3396b
            if (r0 == 0) goto L5
            goto L57
        L5:
            monitor-enter(r3)
            boolean r0 = r3.f3396b     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            goto L58
        Le:
            r0 = 1
            r3.f3396b = r0     // Catch: java.lang.Throwable -> Lc
            java.util.LinkedList r1 = r3.f3395a     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            r3.f3395a = r2     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
            if (r1 != 0) goto L1a
            goto L57
        L1a:
            java.util.Iterator r3 = r1.iterator()
        L1e:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r3.next()
            Ah.b r1 = (Ah.b) r1
            r1.dispose()     // Catch: java.lang.Throwable -> L2e
            goto L1e
        L2e:
            r1 = move-exception
            Bh.b.j(r1)
            if (r2 != 0) goto L39
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L39:
            r2.add(r1)
            goto L1e
        L3d:
            if (r2 == 0) goto L57
            int r3 = r2.size()
            if (r3 != r0) goto L51
            r3 = 0
            java.lang.Object r3 = r2.get(r3)
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.RuntimeException r3 = Rh.f.c(r3)
            throw r3
        L51:
            Bh.a r3 = new Bh.a
            r3.<init>(r2)
            throw r3
        L57:
            return
        L58:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // Ah.b
    public final boolean e() {
            r0 = this;
            boolean r0 = r0.f3396b
            return r0
    }
}
