package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qj.y0 f3987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qj.l0 f3988b;

    public K() {
            r2 = this;
            r2.<init>()
            Kj.d r0 = Kj.d.f11271c
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>"
            kotlin.jvm.internal.l.e(r0, r1)
            Qj.y0 r0 = Qj.z0.a(r0)
            r2.f3987a = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r2.f3988b = r0
            return
    }

    public final void a(java.util.Collection<java.lang.String> r8, p308oi.p<? super java.lang.String, ? super D7.u.a, D7.u.a> r9) {
            r7 = this;
        L0:
            Qj.y0 r0 = r7.f3987a
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            Jj.a r2 = (Jj.a) r2
            if (r8 != 0) goto L12
            java.util.Set r3 = r2.keySet()
            java.util.Collection r3 = (java.util.Collection) r3
            goto L13
        L12:
            r3 = r8
        L13:
            Jj.a$a r2 = r2.r()
            java.util.Iterator r3 = r3.iterator()
        L1b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L40
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r2.get(r4)
            D7.u$a r5 = (D7.u.a) r5
            if (r5 != 0) goto L30
            goto L1b
        L30:
            java.lang.Object r6 = r9.invoke(r4, r5)
            D7.u$a r6 = (D7.u.a) r6
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            if (r5 != 0) goto L1b
            r2.put(r4, r6)
            goto L1b
        L40:
            Jj.a r2 = r2.build()
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L0
            return
    }
}
