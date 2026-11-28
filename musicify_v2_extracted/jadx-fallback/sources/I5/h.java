package I5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p448w2.a<androidx.window.extensions.layout.WindowLayoutInfo>, androidx.window.reflection.Consumer2<androidx.window.extensions.layout.WindowLayoutInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f7204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f7205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G5.n f7206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashSet f7207d;

    public h(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f7204a = r1
            java.util.concurrent.locks.ReentrantLock r1 = new java.util.concurrent.locks.ReentrantLock
            r1.<init>()
            r0.f7205b = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f7207d = r1
            return
    }

    public final void a(G5.j r3) {
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.f7205b
            r0.lock()
            G5.n r1 = r2.f7206c     // Catch: java.lang.Throwable -> Ld
            if (r1 == 0) goto Lf
            r3.accept(r1)     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r2 = move-exception
            goto L18
        Lf:
            java.util.LinkedHashSet r2 = r2.f7207d     // Catch: java.lang.Throwable -> Ld
            r2.add(r3)     // Catch: java.lang.Throwable -> Ld
            r0.unlock()
            return
        L18:
            r0.unlock()
            throw r2
    }

    @Override // p448w2.a
    public final void accept(androidx.window.extensions.layout.WindowLayoutInfo r4) {
            r3 = this;
            androidx.window.extensions.layout.WindowLayoutInfo r4 = (androidx.window.extensions.layout.WindowLayoutInfo) r4
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.concurrent.locks.ReentrantLock r0 = r3.f7205b
            r0.lock()
            android.content.Context r1 = r3.f7204a     // Catch: java.lang.Throwable -> L33
            G5.q r2 = new G5.q     // Catch: java.lang.Throwable -> L33
            r2.<init>()     // Catch: java.lang.Throwable -> L33
            G5.o r1 = r2.a(r1)     // Catch: java.lang.Throwable -> L33
            G5.n r4 = I5.g.b(r1, r4)     // Catch: java.lang.Throwable -> L33
            r3.f7206c = r4     // Catch: java.lang.Throwable -> L33
            java.util.LinkedHashSet r3 = r3.f7207d     // Catch: java.lang.Throwable -> L33
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L33
        L23:
            boolean r1 = r3.hasNext()     // Catch: java.lang.Throwable -> L33
            if (r1 == 0) goto L35
            java.lang.Object r1 = r3.next()     // Catch: java.lang.Throwable -> L33
            w2.a r1 = (p448w2.a) r1     // Catch: java.lang.Throwable -> L33
            r1.accept(r4)     // Catch: java.lang.Throwable -> L33
            goto L23
        L33:
            r3 = move-exception
            goto L3b
        L35:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L33
            r0.unlock()
            return
        L3b:
            r0.unlock()
            throw r3
    }
}
