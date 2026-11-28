package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.n f20837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.paging.AbstractC2935h.g f20838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f20839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f20840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20841e;

    public A(p308oi.l r2, androidx.paging.AbstractC2935h.g r3) {
            r1 = this;
            java.lang.String r0 = "callbackInvoker"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            kotlin.jvm.internal.n r2 = (kotlin.jvm.internal.n) r2
            r1.f20837a = r2
            r1.f20838b = r3
            java.util.concurrent.locks.ReentrantLock r2 = new java.util.concurrent.locks.ReentrantLock
            r2.<init>()
            r1.f20839c = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f20840d = r2
            return
    }

    public final boolean a() {
            r4 = this;
            boolean r0 = r4.f20841e
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            java.util.concurrent.locks.ReentrantLock r0 = r4.f20839c
            r0.lock()     // Catch: java.lang.Throwable -> L39
            boolean r2 = r4.f20841e     // Catch: java.lang.Throwable -> L39
            if (r2 == 0) goto L13
            r0.unlock()
            return r1
        L13:
            r1 = 1
            r4.f20841e = r1     // Catch: java.lang.Throwable -> L39
            java.util.ArrayList r2 = r4.f20840d
            java.util.List r3 = p042bi.v.M0(r2)     // Catch: java.lang.Throwable -> L39
            r2.clear()     // Catch: java.lang.Throwable -> L39
            r0.unlock()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r0 = r3.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()
            kotlin.jvm.internal.n r3 = r4.f20837a
            r3.invoke(r2)
            goto L28
        L38:
            return r1
        L39:
            r4 = move-exception
            r0.unlock()
            throw r4
    }

    public final void b(T r5) {
            r4 = this;
            r0 = 1
            androidx.paging.h$g r1 = r4.f20838b
            if (r1 == 0) goto L14
            java.lang.Object r1 = r1.invoke()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != r0) goto L14
            r4.a()
        L14:
            boolean r1 = r4.f20841e
            kotlin.jvm.internal.n r2 = r4.f20837a
            if (r1 == 0) goto L1e
            r2.invoke(r5)
            return
        L1e:
            java.util.concurrent.locks.ReentrantLock r1 = r4.f20839c
            r1.lock()     // Catch: java.lang.Throwable -> L37
            boolean r3 = r4.f20841e     // Catch: java.lang.Throwable -> L37
            if (r3 == 0) goto L28
            goto L2e
        L28:
            java.util.ArrayList r4 = r4.f20840d     // Catch: java.lang.Throwable -> L37
            r4.add(r5)     // Catch: java.lang.Throwable -> L37
            r0 = 0
        L2e:
            r1.unlock()
            if (r0 == 0) goto L36
            r2.invoke(r5)
        L36:
            return
        L37:
            r4 = move-exception
            r1.unlock()
            throw r4
    }

    public final void c(T r2) {
            r1 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r1.f20839c
            r0.lock()     // Catch: java.lang.Throwable -> Le
            java.util.ArrayList r1 = r1.f20840d     // Catch: java.lang.Throwable -> Le
            r1.remove(r2)     // Catch: java.lang.Throwable -> Le
            r0.unlock()
            return
        Le:
            r1 = move-exception
            r0.unlock()
            throw r1
    }
}
