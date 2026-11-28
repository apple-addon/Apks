package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yd.m.a[] f85243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85244b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p303od.l<java.lang.Object> f85245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final yd.m.a f85246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Class<?> f85247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p303od.g f85248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f85249e;

        public a(yd.m.a r1, Bd.u r2, p303od.l<java.lang.Object> r3) {
                r0 = this;
                r0.<init>()
                r0.f85246b = r1
                r0.f85245a = r3
                boolean r1 = r2.f1287d
                r0.f85249e = r1
                java.lang.Class<?> r1 = r2.f1285b
                r0.f85247c = r1
                od.g r1 = r2.f1286c
                r0.f85248d = r1
                return
        }
    }

    public m(java.util.HashMap r7) {
            r6 = this;
            r6.<init>()
            int r0 = r7.size()
            r1 = 64
            if (r0 > r1) goto Ld
            int r0 = r0 + r0
            goto L10
        Ld:
            int r1 = r0 >> 2
            int r0 = r0 + r1
        L10:
            r1 = 8
        L12:
            if (r1 >= r0) goto L16
            int r1 = r1 + r1
            goto L12
        L16:
            int r0 = r1 + (-1)
            r6.f85244b = r0
            yd.m$a[] r0 = new yd.m.a[r1]
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L24:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r7.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            Bd.u r2 = (Bd.u) r2
            int r3 = r2.f1284a
            int r4 = r6.f85244b
            r3 = r3 & r4
            yd.m$a r4 = new yd.m$a
            r5 = r0[r3]
            java.lang.Object r1 = r1.getValue()
            od.l r1 = (p303od.l) r1
            r4.<init>(r5, r2, r1)
            r0[r3] = r4
            goto L24
        L4b:
            r6.f85243a = r0
            return
    }

    public final p303od.l<java.lang.Object> a(java.lang.Class<?> r3) {
            r2 = this;
            java.lang.String r0 = r3.getName()
            int r0 = r0.hashCode()
            int r1 = r2.f85244b
            r0 = r0 & r1
            yd.m$a[] r2 = r2.f85243a
            r2 = r2[r0]
            if (r2 != 0) goto L12
            goto L2c
        L12:
            java.lang.Class<?> r0 = r2.f85247c
            if (r0 != r3) goto L1d
            boolean r0 = r2.f85249e
            if (r0 != 0) goto L1d
            od.l<java.lang.Object> r2 = r2.f85245a
            return r2
        L1d:
            yd.m$a r2 = r2.f85246b
            if (r2 == 0) goto L2c
            java.lang.Class<?> r0 = r2.f85247c
            if (r0 != r3) goto L1d
            boolean r0 = r2.f85249e
            if (r0 != 0) goto L1d
            od.l<java.lang.Object> r2 = r2.f85245a
            return r2
        L2c:
            r2 = 0
            return r2
    }

    public final p303od.l<java.lang.Object> b(p303od.g r3) {
            r2 = this;
            int r0 = r3.f67371c
            int r0 = r0 + (-1)
            int r1 = r2.f85244b
            r0 = r0 & r1
            yd.m$a[] r2 = r2.f85243a
            r2 = r2[r0]
            if (r2 != 0) goto Le
            goto L30
        Le:
            boolean r0 = r2.f85249e
            if (r0 != 0) goto L1d
            od.g r0 = r2.f85248d
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1d
            od.l<java.lang.Object> r2 = r2.f85245a
            return r2
        L1d:
            yd.m$a r2 = r2.f85246b
            if (r2 == 0) goto L30
            boolean r0 = r2.f85249e
            if (r0 != 0) goto L1d
            od.g r0 = r2.f85248d
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1d
            od.l<java.lang.Object> r2 = r2.f85245a
            return r2
        L30:
            r2 = 0
            return r2
    }
}
