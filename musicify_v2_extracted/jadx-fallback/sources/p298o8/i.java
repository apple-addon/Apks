package p298o8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i<T> implements p298o8.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p298o8.e f67095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantReadWriteLock f67096b;

    public i(p298o8.e r1) {
            r0 = this;
            r0.<init>()
            r0.f67095a = r1
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = new java.util.concurrent.locks.ReentrantReadWriteLock
            r1.<init>()
            r0.f67096b = r1
            return
    }

    @Override // p298o8.b
    public final java.util.List<p298o8.h<T>> a(java.lang.String r2) {
            r1 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r1.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            o8.e r1 = r1.f67095a     // Catch: java.lang.Throwable -> L13
            java.util.List r1 = r1.a(r2)     // Catch: java.lang.Throwable -> L13
            r0.unlock()
            return r1
        L13:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    @Override // p298o8.b
    public final java.util.List<T> b() {
            r1 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r1.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            o8.e r1 = r1.f67095a     // Catch: java.lang.Throwable -> L13
            java.util.List r1 = r1.b()     // Catch: java.lang.Throwable -> L13
            r0.unlock()
            return r1
        L13:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    @Override // p298o8.b
    public final boolean c() {
            r1 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r1.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            o8.e r1 = r1.f67095a     // Catch: java.lang.Throwable -> L13
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L13
            r0.unlock()
            return r1
        L13:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    @Override // p298o8.b
    public final T d(int r2) {
            r1 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r1.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            o8.e r1 = r1.f67095a     // Catch: java.lang.Throwable -> L13
            java.lang.Object r1 = r1.d(r2)     // Catch: java.lang.Throwable -> L13
            r0.unlock()
            return r1
        L13:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    @Override // p298o8.b
    public final void e(p298o8.h<T> r6) {
            r5 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r0.readLock()
            int r2 = r0.getWriteHoldCount()
            r3 = 0
            if (r2 != 0) goto L12
            int r2 = r0.getReadHoldCount()
            goto L13
        L12:
            r2 = r3
        L13:
            r4 = r3
        L14:
            if (r4 >= r2) goto L1c
            r1.unlock()
            int r4 = r4 + 1
            goto L14
        L1c:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.lock()
            o8.e r5 = r5.f67095a     // Catch: java.lang.Throwable -> L36
            r5.e(r6)     // Catch: java.lang.Throwable -> L36
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L36
        L2a:
            if (r3 >= r2) goto L32
            r1.lock()
            int r3 = r3 + 1
            goto L2a
        L32:
            r0.unlock()
            return
        L36:
            r5 = move-exception
        L37:
            if (r3 >= r2) goto L3f
            r1.lock()
            int r3 = r3 + 1
            goto L37
        L3f:
            r0.unlock()
            throw r5
    }

    @Override // p298o8.b
    public final java.lang.String f(java.lang.String r2) {
            r1 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r1.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            o8.e r1 = r1.f67095a     // Catch: java.lang.Throwable -> L17
            java.util.LinkedHashMap r1 = r1.f67076b     // Catch: java.lang.Throwable -> L17
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L17
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L17
            r0.unlock()
            return r1
        L17:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    @Override // p298o8.b
    public final boolean g() {
            r1 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r1.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            o8.e r1 = r1.f67095a     // Catch: java.lang.Throwable -> L13
            boolean r1 = r1.g()     // Catch: java.lang.Throwable -> L13
            r0.unlock()
            return r1
        L13:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    @Override // p298o8.b
    public final java.util.Map<java.lang.String, java.lang.String> getMetadata() {
            r1 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r1.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            o8.e r1 = r1.f67095a     // Catch: java.lang.Throwable -> L13
            java.util.Map r1 = r1.getMetadata()     // Catch: java.lang.Throwable -> L13
            r0.unlock()
            return r1
        L13:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    @Override // p298o8.b
    public final void h() {
            r5 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r0.readLock()
            int r2 = r0.getWriteHoldCount()
            r3 = 0
            if (r2 != 0) goto L12
            int r2 = r0.getReadHoldCount()
            goto L13
        L12:
            r2 = r3
        L13:
            r4 = r3
        L14:
            if (r4 >= r2) goto L1c
            r1.unlock()
            int r4 = r4 + 1
            goto L14
        L1c:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.lock()
            o8.e r5 = r5.f67095a     // Catch: java.lang.Throwable -> L36
            r5.h()     // Catch: java.lang.Throwable -> L36
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L36
        L2a:
            if (r3 >= r2) goto L32
            r1.lock()
            int r3 = r3 + 1
            goto L2a
        L32:
            r0.unlock()
            return
        L36:
            r5 = move-exception
        L37:
            if (r3 >= r2) goto L3f
            r1.lock()
            int r3 = r3 + 1
            goto L37
        L3f:
            r0.unlock()
            throw r5
    }

    @Override // p298o8.b
    public final void i() {
            r5 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r0.readLock()
            int r2 = r0.getWriteHoldCount()
            r3 = 0
            if (r2 != 0) goto L12
            int r2 = r0.getReadHoldCount()
            goto L13
        L12:
            r2 = r3
        L13:
            r4 = r3
        L14:
            if (r4 >= r2) goto L1c
            r1.unlock()
            int r4 = r4 + 1
            goto L14
        L1c:
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.lock()
            o8.e r5 = r5.f67095a     // Catch: java.lang.Throwable -> L36
            r5.i()     // Catch: java.lang.Throwable -> L36
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L36
        L2a:
            if (r3 >= r2) goto L32
            r1.lock()
            int r3 = r3 + 1
            goto L2a
        L32:
            r0.unlock()
            return
        L36:
            r5 = move-exception
        L37:
            if (r3 >= r2) goto L3f
            r1.lock()
            int r3 = r3 + 1
            goto L37
        L3f:
            r0.unlock()
            throw r5
    }

    @Override // p298o8.b
    public final int size() {
            r1 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r1.f67096b
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            o8.e r1 = r1.f67095a     // Catch: java.lang.Throwable -> L13
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L13
            r0.unlock()
            return r1
        L13:
            r1 = move-exception
            r0.unlock()
            throw r1
    }
}
