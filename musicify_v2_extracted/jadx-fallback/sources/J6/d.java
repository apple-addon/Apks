package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J6.b f9179a;

    public d(int r7) {
            r6 = this;
            J6.b r0 = new J6.b
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r1 = java.util.Collections.synchronizedList(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r2 = java.util.Collections.synchronizedList(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r3 = java.util.Collections.synchronizedList(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r4 = java.util.Collections.synchronizedList(r7)
            J6.r r5 = new J6.r
            r5.<init>()
            r0.<init>(r1, r2, r3, r4, r5)
            r6.<init>()
            r6.f9179a = r0
            return
    }

    public static void b(int r1, int r2, java.util.List r3) {
            int r0 = r3.size()
            if (r0 <= r1) goto L21
            int r0 = r3.size()
            if (r0 <= r2) goto L21
            r0 = 1
            if (r2 <= r1) goto L19
            int r2 = r2 + r0
            java.util.List r1 = r3.subList(r1, r2)
            r2 = -1
            java.util.Collections.rotate(r1, r2)
            return
        L19:
            int r1 = r1 + r0
            java.util.List r1 = r3.subList(r2, r1)
            java.util.Collections.rotate(r1, r0)
        L21:
            return
    }

    public final boolean a(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "storeId"
            kotlin.jvm.internal.l.g(r2, r0)
            J6.b r1 = r1.f9179a
            J6.r r1 = r1.f9176e
            r1.getClass()
            java.util.HashMap<java.lang.String, J6.r$a> r1 = r1.f9234a
            java.lang.Object r1 = r1.get(r2)
            J6.r$a r1 = (J6.r.a) r1
            r2 = 0
            if (r1 == 0) goto L1a
            int r1 = r1.f9236b
            goto L1b
        L1a:
            r1 = r2
        L1b:
            if (r1 <= 0) goto L1f
            r1 = 1
            return r1
        L1f:
            return r2
    }
}
