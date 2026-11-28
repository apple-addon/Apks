package p218k5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class b {
    public static final int a(java.lang.String r2, android.os.Bundle r3) {
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r1 = r3.getInt(r2, r0)
            if (r1 != r0) goto L1c
            r0 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r3.getInt(r2, r0)
            if (r3 == r0) goto L17
            goto L1c
        L17:
            B3.h.n(r2)
            r2 = 0
            throw r2
        L1c:
            return r1
    }

    public static final android.os.Bundle b(java.lang.String r1, android.os.Bundle r2) {
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r1, r0)
            android.os.Bundle r2 = r2.getBundle(r1)
            if (r2 == 0) goto Lc
            return r2
        Lc:
            B3.h.n(r1)
            r1 = 0
            throw r1
    }

    public static final java.util.ArrayList c(java.lang.String r3, android.os.Bundle r4) {
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<android.os.Bundle> r1 = android.os.Bundle.class
            vi.d r0 = r0.b(r1)
            java.lang.Class r0 = p287ni.a.h(r0)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 34
            if (r1 < r2) goto L1c
            java.util.ArrayList r4 = r2.b.a.b(r4, r3, r0)
            goto L20
        L1c:
            java.util.ArrayList r4 = r4.getParcelableArrayList(r3)
        L20:
            if (r4 == 0) goto L23
            return r4
        L23:
            B3.h.n(r3)
            r3 = 0
            throw r3
    }

    public static final boolean d(java.lang.String r1, android.os.Bundle r2) {
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r2.containsKey(r1)
            if (r0 == 0) goto L13
            java.lang.Object r1 = r2.get(r1)
            if (r1 != 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    public static final p064ci.c e(android.os.Bundle r4) {
            int r0 = r4.size()
            ci.c r1 = new ci.c
            r1.<init>(r0)
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L28
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            kotlin.jvm.internal.l.d(r2)
            java.lang.Object r3 = r4.get(r2)
            r1.put(r2, r3)
            goto L11
        L28:
            ci.c r4 = r1.b()
            return r4
    }
}
