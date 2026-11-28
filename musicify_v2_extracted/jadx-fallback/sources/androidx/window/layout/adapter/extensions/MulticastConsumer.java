package androidx.window.layout.adapter.extensions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/layout/adapter/extensions/MulticastConsumer;", "Lw2/a;", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "value", "", "accept", "(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MulticastConsumer implements p448w2.a<androidx.window.extensions.layout.WindowLayoutInfo> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f34010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f34011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G5.n f34012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashSet f34013d;

    public MulticastConsumer(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f34010a = r1
            java.util.concurrent.locks.ReentrantLock r1 = new java.util.concurrent.locks.ReentrantLock
            r1.<init>()
            r0.f34011b = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f34013d = r1
            return
    }

    public final void a(G5.j r3) {
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.f34011b
            r0.lock()
            G5.n r1 = r2.f34012c     // Catch: java.lang.Throwable -> Ld
            if (r1 == 0) goto Lf
            r3.accept(r1)     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r2 = move-exception
            goto L18
        Lf:
            java.util.LinkedHashSet r2 = r2.f34013d     // Catch: java.lang.Throwable -> Ld
            r2.add(r3)     // Catch: java.lang.Throwable -> Ld
            r0.unlock()
            return
        L18:
            r0.unlock()
            throw r2
    }

    /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
    public void accept2(androidx.window.extensions.layout.WindowLayoutInfo r4) {
            r3 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.concurrent.locks.ReentrantLock r0 = r3.f34011b
            r0.lock()
            android.content.Context r1 = r3.f34010a     // Catch: java.lang.Throwable -> L31
            G5.q r2 = new G5.q     // Catch: java.lang.Throwable -> L31
            r2.<init>()     // Catch: java.lang.Throwable -> L31
            G5.o r1 = r2.a(r1)     // Catch: java.lang.Throwable -> L31
            G5.n r4 = I5.g.b(r1, r4)     // Catch: java.lang.Throwable -> L31
            r3.f34012c = r4     // Catch: java.lang.Throwable -> L31
            java.util.LinkedHashSet r3 = r3.f34013d     // Catch: java.lang.Throwable -> L31
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L31
        L21:
            boolean r1 = r3.hasNext()     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L33
            java.lang.Object r1 = r3.next()     // Catch: java.lang.Throwable -> L31
            w2.a r1 = (p448w2.a) r1     // Catch: java.lang.Throwable -> L31
            r1.accept(r4)     // Catch: java.lang.Throwable -> L31
            goto L21
        L31:
            r3 = move-exception
            goto L39
        L33:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L31
            r0.unlock()
            return
        L39:
            r0.unlock()
            throw r3
    }

    @Override // p448w2.a
    public final /* bridge */ /* synthetic */ void accept(androidx.window.extensions.layout.WindowLayoutInfo r1) {
            r0 = this;
            androidx.window.extensions.layout.WindowLayoutInfo r1 = (androidx.window.extensions.layout.WindowLayoutInfo) r1
            r0.accept2(r1)
            return
    }
}
