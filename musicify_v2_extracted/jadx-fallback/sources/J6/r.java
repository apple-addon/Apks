package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, J6.r.a> f9234a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9236b;

        public a(long r1, int r3) {
                r0 = this;
                r0.<init>()
                r0.f9235a = r1
                r0.f9236b = r3
                return
        }
    }

    public r() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f9234a = r0
            return
    }

    public final long a(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "storeId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.HashMap<java.lang.String, J6.r$a> r1 = r1.f9234a
            java.lang.Object r1 = r1.get(r2)
            J6.r$a r1 = (J6.r.a) r1
            if (r1 == 0) goto L12
            long r1 = r1.f9235a
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final void b(boolean r7, java.lang.String r8, long r9) {
            r6 = this;
            java.lang.String r0 = "storeId"
            kotlin.jvm.internal.l.g(r8, r0)
            java.util.HashMap<java.lang.String, J6.r$a> r6 = r6.f9234a
            java.lang.Object r0 = r6.get(r8)
            J6.r$a r0 = (J6.r.a) r0
            if (r0 == 0) goto L28
            int r1 = r0.f9236b
            if (r7 == 0) goto L15
            int r1 = r1 + 1
        L15:
            long r2 = r0.f9235a
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 != 0) goto L1e
            goto L1f
        L1e:
            r9 = r2
        L1f:
            J6.r$a r7 = new J6.r$a
            r7.<init>(r9, r1)
            r6.put(r8, r7)
            return
        L28:
            J6.r$a r0 = new J6.r$a
            r0.<init>(r9, r7)
            r6.put(r8, r0)
            return
    }
}
