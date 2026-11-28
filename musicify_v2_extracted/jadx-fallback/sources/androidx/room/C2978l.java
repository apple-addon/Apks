package androidx.room;

/* JADX INFO: renamed from: androidx.room.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2978l extends kotlin.jvm.internal.C5267k implements p308oi.l<java.util.Set<? extends java.lang.Integer>, kotlin.Unit> {
    @Override // p308oi.l
    public final kotlin.Unit invoke(java.util.Set<? extends java.lang.Integer> r9) {
            r8 = this;
            java.util.Set r9 = (java.util.Set) r9
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.Object r8 = r8.receiver
            androidx.room.j r8 = (androidx.room.C2976j) r8
            java.util.concurrent.locks.ReentrantLock r0 = r8.f33755e
            r0.lock()
            java.util.LinkedHashMap r8 = r8.f33754d     // Catch: java.lang.Throwable -> L86
            java.util.Collection r8 = r8.values()     // Catch: java.lang.Throwable -> L86
            java.lang.Iterable r8 = (java.lang.Iterable) r8     // Catch: java.lang.Throwable -> L86
            java.util.List r8 = p042bi.v.M0(r8)     // Catch: java.lang.Throwable -> L86
            r0.unlock()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L25:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r0 = r8.next()
            androidx.room.r r0 = (androidx.room.r) r0
            r0.getClass()
            int[] r1 = r0.f33801b
            int r2 = r1.length
            bi.z r3 = p042bi.z.f36260a
            if (r2 == 0) goto L74
            r4 = 1
            r5 = 0
            if (r2 == r4) goto L66
            ci.i r2 = new ci.i
            r2.<init>()
            int r3 = r1.length
            r4 = r5
        L46:
            if (r5 >= r3) goto L61
            r6 = r1[r5]
            int r7 = r4 + 1
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            boolean r6 = r9.contains(r6)
            if (r6 == 0) goto L5d
            java.lang.String[] r6 = r0.f33802c
            r4 = r6[r4]
            r2.add(r4)
        L5d:
            int r5 = r5 + 1
            r4 = r7
            goto L46
        L61:
            ci.i r3 = G.b.e(r2)
            goto L74
        L66:
            r1 = r1[r5]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r1 = r9.contains(r1)
            if (r1 == 0) goto L74
            java.util.Set<java.lang.String> r3 = r0.f33803d
        L74:
            r1 = r3
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L25
            androidx.room.j$a r0 = r0.f33800a
            r0.a(r3)
            goto L25
        L83:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L86:
            r8 = move-exception
            r0.unlock()
            throw r8
    }
}
