package androidx.emoji2.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.emoji2.text.c.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.emoji2.text.c.a f30817a;

    public b(androidx.emoji2.text.c.a r1) {
            r0 = this;
            r0.<init>()
            r0.f30817a = r1
            return
    }

    @Override // androidx.emoji2.text.c.h
    public final void a(java.lang.Throwable r1) {
            r0 = this;
            androidx.emoji2.text.c$a r0 = r0.f30817a
            androidx.emoji2.text.c r0 = r0.f30831a
            r0.f(r1)
            return
    }

    @Override // androidx.emoji2.text.c.h
    public final void b(R2.l r6) {
            r5 = this;
            androidx.emoji2.text.c$a r5 = r5.f30817a
            r5.f30830c = r6
            R2.h r6 = new R2.h
            R2.l r0 = r5.f30830c
            androidx.emoji2.text.c r1 = r5.f30831a
            androidx.emoji2.text.c$d r2 = r1.f30826g
            R2.c r1 = r1.f30828i
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 34
            if (r3 < r4) goto L19
            java.util.Set r3 = R2.f.a()
            goto L1d
        L19:
            java.util.Set r3 = R2.g.a()
        L1d:
            r6.<init>(r0, r2, r1, r3)
            r5.f30829b = r6
            androidx.emoji2.text.c r5 = r5.f30831a
            r5.getClass()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.f30820a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.lock()
            r0 = 1
            r5.f30822c = r0     // Catch: java.lang.Throwable -> L59
            F.b r0 = r5.f30821b     // Catch: java.lang.Throwable -> L59
            r6.addAll(r0)     // Catch: java.lang.Throwable -> L59
            F.b r0 = r5.f30821b     // Catch: java.lang.Throwable -> L59
            r0.clear()     // Catch: java.lang.Throwable -> L59
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.f30820a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            android.os.Handler r0 = r5.f30823d
            androidx.emoji2.text.c$f r1 = new androidx.emoji2.text.c$f
            int r5 = r5.f30822c
            r2 = 0
            r1.<init>(r6, r5, r2)
            r0.post(r1)
            return
        L59:
            r6 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r5 = r5.f30820a
            java.util.concurrent.locks.Lock r5 = r5.writeLock()
            r5.unlock()
            throw r6
    }
}
