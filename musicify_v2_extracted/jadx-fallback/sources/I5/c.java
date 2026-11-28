package I5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c extends I5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.window.extensions.layout.WindowLayoutComponent f7195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F5.d f7196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f7197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f7198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashMap f7199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.LinkedHashMap f7200f;

    public c(androidx.window.extensions.layout.WindowLayoutComponent r1, F5.d r2) {
            r0 = this;
            r0.<init>()
            r0.f7195a = r1
            r0.f7196b = r2
            java.util.concurrent.locks.ReentrantLock r1 = new java.util.concurrent.locks.ReentrantLock
            r1.<init>()
            r0.f7197c = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f7198d = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f7199e = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f7200f = r1
            return
    }

    @Override // I5.a, H5.a
    public void a(android.content.Context r10, p007a5.i r11, G5.j r12) {
            r9 = this;
            java.util.concurrent.locks.ReentrantLock r11 = r9.f7197c
            r11.lock()
            java.util.LinkedHashMap r0 = r9.f7198d
            java.lang.Object r1 = r0.get(r10)     // Catch: java.lang.Throwable -> L18
            androidx.window.layout.adapter.extensions.MulticastConsumer r1 = (androidx.window.layout.adapter.extensions.MulticastConsumer) r1     // Catch: java.lang.Throwable -> L18
            java.util.LinkedHashMap r2 = r9.f7199e
            if (r1 == 0) goto L1b
            r1.a(r12)     // Catch: java.lang.Throwable -> L18
            r2.put(r12, r10)     // Catch: java.lang.Throwable -> L18
            goto L52
        L18:
            r0 = move-exception
            r9 = r0
            goto L66
        L1b:
            r1 = r2
            androidx.window.layout.adapter.extensions.MulticastConsumer r2 = new androidx.window.layout.adapter.extensions.MulticastConsumer     // Catch: java.lang.Throwable -> L18
            r2.<init>(r10)     // Catch: java.lang.Throwable -> L18
            r0.put(r10, r2)     // Catch: java.lang.Throwable -> L18
            r1.put(r12, r10)     // Catch: java.lang.Throwable -> L18
            r2.a(r12)     // Catch: java.lang.Throwable -> L18
            boolean r12 = r10 instanceof android.app.Activity     // Catch: java.lang.Throwable -> L18
            if (r12 == 0) goto L58
            F5.d r12 = r9.f7196b     // Catch: java.lang.Throwable -> L18
            androidx.window.extensions.layout.WindowLayoutComponent r7 = r9.f7195a     // Catch: java.lang.Throwable -> L18
            java.lang.Class<androidx.window.extensions.layout.WindowLayoutInfo> r0 = androidx.window.extensions.layout.WindowLayoutInfo.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a     // Catch: java.lang.Throwable -> L18
            vi.d r8 = r1.b(r0)     // Catch: java.lang.Throwable -> L18
            android.app.Activity r10 = (android.app.Activity) r10     // Catch: java.lang.Throwable -> L18
            I5.b r0 = new I5.b     // Catch: java.lang.Throwable -> L18
            java.lang.Class<androidx.window.layout.adapter.extensions.MulticastConsumer> r3 = androidx.window.layout.adapter.extensions.MulticastConsumer.class
            java.lang.String r4 = "accept"
            java.lang.String r5 = "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V"
            r6 = 0
            r1 = 1
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L18
            F5.e r10 = r12.a(r7, r8, r10, r0)     // Catch: java.lang.Throwable -> L18
            java.util.LinkedHashMap r9 = r9.f7200f     // Catch: java.lang.Throwable -> L18
            r9.put(r2, r10)     // Catch: java.lang.Throwable -> L18
        L52:
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L18
            r11.unlock()
            return
        L58:
            androidx.window.extensions.layout.WindowLayoutInfo r9 = new androidx.window.extensions.layout.WindowLayoutInfo     // Catch: java.lang.Throwable -> L18
            bi.x r10 = p042bi.x.f36258a     // Catch: java.lang.Throwable -> L18
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L18
            r2.accept2(r9)     // Catch: java.lang.Throwable -> L18
            r11.unlock()
            return
        L66:
            r11.unlock()
            throw r9
    }

    @Override // I5.a, H5.a
    public void b(G5.j r8) {
            r7 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r7.f7197c
            r0.lock()
            java.util.LinkedHashMap r1 = r7.f7199e
            java.lang.Object r2 = r1.get(r8)     // Catch: java.lang.Throwable -> L48
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.Throwable -> L48
            if (r2 != 0) goto L13
            r0.unlock()
            return
        L13:
            java.util.LinkedHashMap r3 = r7.f7198d
            java.lang.Object r4 = r3.get(r2)     // Catch: java.lang.Throwable -> L48
            androidx.window.layout.adapter.extensions.MulticastConsumer r4 = (androidx.window.layout.adapter.extensions.MulticastConsumer) r4     // Catch: java.lang.Throwable -> L48
            if (r4 != 0) goto L21
            r0.unlock()
            return
        L21:
            java.util.concurrent.locks.ReentrantLock r5 = r4.f34011b     // Catch: java.lang.Throwable -> L48
            r5.lock()     // Catch: java.lang.Throwable -> L48
            java.util.LinkedHashSet r6 = r4.f34013d
            r6.remove(r8)     // Catch: java.lang.Throwable -> L50
            r5.unlock()     // Catch: java.lang.Throwable -> L48
            r1.remove(r8)     // Catch: java.lang.Throwable -> L48
            boolean r8 = r6.isEmpty()     // Catch: java.lang.Throwable -> L48
            if (r8 == 0) goto L4a
            r3.remove(r2)     // Catch: java.lang.Throwable -> L48
            java.util.LinkedHashMap r7 = r7.f7200f     // Catch: java.lang.Throwable -> L48
            java.lang.Object r7 = r7.remove(r4)     // Catch: java.lang.Throwable -> L48
            F5.d$b r7 = (F5.d.b) r7     // Catch: java.lang.Throwable -> L48
            if (r7 == 0) goto L4a
            r7.dispose()     // Catch: java.lang.Throwable -> L48
            goto L4a
        L48:
            r7 = move-exception
            goto L55
        L4a:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L48
            r0.unlock()
            return
        L50:
            r7 = move-exception
            r5.unlock()     // Catch: java.lang.Throwable -> L48
            throw r7     // Catch: java.lang.Throwable -> L48
        L55:
            r0.unlock()
            throw r7
    }
}
