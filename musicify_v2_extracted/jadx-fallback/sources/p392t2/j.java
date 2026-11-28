package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements p448w2.a<t2.k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75849a;

    public j(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f75849a = r1
            return
    }

    @Override // p448w2.a
    public final void accept(t2.k.a r4) {
            r3 = this;
            t2.k$a r4 = (t2.k.a) r4
            java.lang.Object r0 = p392t2.k.f75852c
            monitor-enter(r0)
            F.b0<java.lang.String, java.util.ArrayList<w2.a<t2.k$a>>> r1 = p392t2.k.f75853d     // Catch: java.lang.Throwable -> L13
            java.lang.String r2 = r3.f75849a     // Catch: java.lang.Throwable -> L13
            java.lang.Object r2 = r1.get(r2)     // Catch: java.lang.Throwable -> L13
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch: java.lang.Throwable -> L13
            if (r2 != 0) goto L15
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r3 = move-exception
            goto L2f
        L15:
            java.lang.String r3 = r3.f75849a     // Catch: java.lang.Throwable -> L13
            r1.remove(r3)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            r3 = 0
        L1c:
            int r0 = r2.size()
            if (r3 >= r0) goto L2e
            java.lang.Object r0 = r2.get(r3)
            w2.a r0 = (p448w2.a) r0
            r0.accept(r4)
            int r3 = r3 + 1
            goto L1c
        L2e:
            return
        L2f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r3
    }
}
