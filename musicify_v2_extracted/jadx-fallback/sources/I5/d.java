package I5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends I5.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f7201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.LinkedHashMap f7202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.LinkedHashMap f7203i;

    public d(androidx.window.extensions.layout.WindowLayoutComponent r1, F5.d r2) {
            r0 = this;
            r0.<init>(r1, r2)
            java.util.concurrent.locks.ReentrantLock r1 = new java.util.concurrent.locks.ReentrantLock
            r1.<init>()
            r0.f7201g = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f7202h = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f7203i = r1
            return
    }

    @Override // I5.c, I5.a, H5.a
    public final void a(android.content.Context r4, p007a5.i r5, G5.j r6) {
            r3 = this;
            java.util.concurrent.locks.ReentrantLock r5 = r3.f7201g
            r5.lock()
            java.util.LinkedHashMap r0 = r3.f7202h
            java.lang.Object r1 = r0.get(r4)     // Catch: java.lang.Throwable -> L18
            I5.h r1 = (I5.h) r1     // Catch: java.lang.Throwable -> L18
            java.util.LinkedHashMap r2 = r3.f7203i
            if (r1 == 0) goto L1a
            r1.a(r6)     // Catch: java.lang.Throwable -> L18
            r2.put(r6, r4)     // Catch: java.lang.Throwable -> L18
            goto L2f
        L18:
            r3 = move-exception
            goto L35
        L1a:
            I5.h r1 = new I5.h     // Catch: java.lang.Throwable -> L18
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L18
            r0.put(r4, r1)     // Catch: java.lang.Throwable -> L18
            r2.put(r6, r4)     // Catch: java.lang.Throwable -> L18
            r1.a(r6)     // Catch: java.lang.Throwable -> L18
            androidx.window.extensions.layout.WindowLayoutComponent r3 = r3.f7195a     // Catch: java.lang.Throwable -> L18
            androidx.window.extensions.core.util.function.Consumer r1 = (androidx.window.extensions.core.util.function.Consumer) r1     // Catch: java.lang.Throwable -> L18
            r3.addWindowLayoutInfoListener(r4, r1)     // Catch: java.lang.Throwable -> L18
        L2f:
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L18
            r5.unlock()
            return
        L35:
            r5.unlock()
            throw r3
    }

    @Override // I5.c, I5.a, H5.a
    public final void b(G5.j r8) {
            r7 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r7.f7201g
            r0.lock()
            java.util.LinkedHashMap r1 = r7.f7203i
            java.lang.Object r2 = r1.get(r8)     // Catch: java.lang.Throwable -> L44
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.Throwable -> L44
            if (r2 != 0) goto L13
            r0.unlock()
            return
        L13:
            java.util.LinkedHashMap r3 = r7.f7202h
            java.lang.Object r4 = r3.get(r2)     // Catch: java.lang.Throwable -> L44
            I5.h r4 = (I5.h) r4     // Catch: java.lang.Throwable -> L44
            if (r4 != 0) goto L21
            r0.unlock()
            return
        L21:
            java.util.concurrent.locks.ReentrantLock r5 = r4.f7205b     // Catch: java.lang.Throwable -> L44
            r5.lock()     // Catch: java.lang.Throwable -> L44
            java.util.LinkedHashSet r6 = r4.f7207d     // Catch: java.lang.Throwable -> L4c
            r6.remove(r8)     // Catch: java.lang.Throwable -> L4c
            r5.unlock()     // Catch: java.lang.Throwable -> L44
            r1.remove(r8)     // Catch: java.lang.Throwable -> L44
            java.util.LinkedHashSet r8 = r4.f7207d     // Catch: java.lang.Throwable -> L44
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L44
            if (r8 == 0) goto L46
            r3.remove(r2)     // Catch: java.lang.Throwable -> L44
            androidx.window.extensions.layout.WindowLayoutComponent r7 = r7.f7195a     // Catch: java.lang.Throwable -> L44
            androidx.window.extensions.core.util.function.Consumer r4 = (androidx.window.extensions.core.util.function.Consumer) r4     // Catch: java.lang.Throwable -> L44
            r7.removeWindowLayoutInfoListener(r4)     // Catch: java.lang.Throwable -> L44
            goto L46
        L44:
            r7 = move-exception
            goto L51
        L46:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L44
            r0.unlock()
            return
        L4c:
            r7 = move-exception
            r5.unlock()     // Catch: java.lang.Throwable -> L44
            throw r7     // Catch: java.lang.Throwable -> L44
        L51:
            r0.unlock()
            throw r7
    }
}
