package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.util.SparseIntArray f65897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p206je.C5158e f65898b;

    public A(p206je.C5158e r2) {
            r1 = this;
            r1.<init>()
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1.f65897a = r0
            p283ne.C5538m.h(r2)
            r1.f65898b = r2
            return
    }

    public final int a(android.content.Context r6, ke.a.f r7) {
            r5 = this;
            p283ne.C5538m.h(r6)
            p283ne.C5538m.h(r7)
            boolean r0 = r7.e()
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            int r7 = r7.m()
            android.util.SparseIntArray r0 = r5.f65897a
            monitor-enter(r0)
            r2 = -1
            int r3 = r0.get(r7, r2)     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            if (r3 == r2) goto L1e
            return r3
        L1e:
            android.util.SparseIntArray r3 = r5.f65897a
            monitor-enter(r3)
            r0 = r1
        L22:
            int r4 = r3.size()     // Catch: java.lang.Throwable -> L35
            if (r0 >= r4) goto L3a
            int r4 = r3.keyAt(r0)     // Catch: java.lang.Throwable -> L35
            if (r4 <= r7) goto L37
            int r4 = r3.get(r4)     // Catch: java.lang.Throwable -> L35
            if (r4 != 0) goto L37
            goto L3b
        L35:
            r5 = move-exception
            goto L48
        L37:
            int r0 = r0 + 1
            goto L22
        L3a:
            r1 = r2
        L3b:
            if (r1 != r2) goto L43
            je.e r5 = r5.f65898b     // Catch: java.lang.Throwable -> L35
            int r1 = r5.b(r6, r7)     // Catch: java.lang.Throwable -> L35
        L43:
            r3.put(r7, r1)     // Catch: java.lang.Throwable -> L35
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            return r1
        L48:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            throw r5
        L4a:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4a
            throw r5
    }
}
