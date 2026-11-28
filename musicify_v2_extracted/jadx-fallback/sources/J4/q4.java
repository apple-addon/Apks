package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f8968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.C1093a<java.lang.Integer, J4.q4.a<?>> f8970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public J4.Y0 f8971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.os.Handler f8972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8973f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Zf.b<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f8974h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final J4.v4 f8975j;

        public a(int r1, J4.v4 r2) {
                r0 = this;
                r0.<init>()
                r0.f8974h = r1
                r0.f8975j = r2
                return
        }

        public final void q() {
                r1 = this;
                J4.v4 r0 = r1.f8975j
                super.l(r0)
                return
        }
    }

    public q4() {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f8968a = r0
            F.a r0 = new F.a
            r0.<init>()
            r1.f8970c = r0
            return
    }

    public final J4.q4.a a(J4.v4 r4) {
            r3 = this;
            java.lang.Object r0 = r3.f8968a
            monitor-enter(r0)
            int r1 = r3.b()     // Catch: java.lang.Throwable -> L14
            J4.q4$a r2 = new J4.q4$a     // Catch: java.lang.Throwable -> L14
            r2.<init>(r1, r4)     // Catch: java.lang.Throwable -> L14
            boolean r4 = r3.f8973f     // Catch: java.lang.Throwable -> L14
            if (r4 == 0) goto L16
            r2.q()     // Catch: java.lang.Throwable -> L14
            goto L1f
        L14:
            r3 = move-exception
            goto L21
        L16:
            F.a<java.lang.Integer, J4.q4$a<?>> r3 = r3.f8970c     // Catch: java.lang.Throwable -> L14
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L14
            r3.put(r4, r2)     // Catch: java.lang.Throwable -> L14
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return r2
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r3
    }

    public final int b() {
            r3 = this;
            java.lang.Object r0 = r3.f8968a
            monitor-enter(r0)
            int r1 = r3.f8969b     // Catch: java.lang.Throwable -> Lb
            int r2 = r1 + 1
            r3.f8969b = r2     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return r1
        Lb:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r3
    }

    public final void c() {
            r4 = this;
            java.lang.Object r0 = r4.f8968a
            monitor-enter(r0)
            r1 = 1
            r4.f8973f = r1     // Catch: java.lang.Throwable -> L2a
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2a
            F.a<java.lang.Integer, J4.q4$a<?>> r2 = r4.f8970c     // Catch: java.lang.Throwable -> L2a
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Throwable -> L2a
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L2a
            F.a<java.lang.Integer, J4.q4$a<?>> r2 = r4.f8970c     // Catch: java.lang.Throwable -> L2a
            r2.clear()     // Catch: java.lang.Throwable -> L2a
            J4.Y0 r2 = r4.f8971d     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L2c
            android.os.Handler r2 = r4.f8972e     // Catch: java.lang.Throwable -> L2a
            r2.getClass()     // Catch: java.lang.Throwable -> L2a
            J4.Y0 r3 = r4.f8971d     // Catch: java.lang.Throwable -> L2a
            r2.post(r3)     // Catch: java.lang.Throwable -> L2a
            r2 = 0
            r4.f8971d = r2     // Catch: java.lang.Throwable -> L2a
            r4.f8972e = r2     // Catch: java.lang.Throwable -> L2a
            goto L2c
        L2a:
            r4 = move-exception
            goto L42
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            java.util.Iterator r4 = r1.iterator()
        L31:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r4.next()
            J4.q4$a r0 = (J4.q4.a) r0
            r0.q()
            goto L31
        L41:
            return
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            throw r4
    }

    public final <T> void d(int r5, T r6) {
            r4 = this;
            java.lang.String r0 = "Type mismatch, expected "
            java.lang.Object r1 = r4.f8968a
            monitor-enter(r1)
            F.a<java.lang.Integer, J4.q4$a<?>> r2 = r4.f8970c     // Catch: java.lang.Throwable -> L23
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L23
            java.lang.Object r5 = r2.remove(r5)     // Catch: java.lang.Throwable -> L23
            J4.q4$a r5 = (J4.q4.a) r5     // Catch: java.lang.Throwable -> L23
            if (r5 == 0) goto L46
            J4.v4 r2 = r5.f8975j     // Catch: java.lang.Throwable -> L23
            java.lang.Class r2 = r2.getClass()     // Catch: java.lang.Throwable -> L23
            java.lang.Class r3 = r6.getClass()     // Catch: java.lang.Throwable -> L23
            if (r2 != r3) goto L25
            r5.l(r6)     // Catch: java.lang.Throwable -> L23
            goto L46
        L23:
            r4 = move-exception
            goto L57
        L25:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L23
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L23
            J4.v4 r5 = r5.f8975j     // Catch: java.lang.Throwable -> L23
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L23
            r2.append(r5)     // Catch: java.lang.Throwable -> L23
            java.lang.String r5 = ", but was "
            r2.append(r5)     // Catch: java.lang.Throwable -> L23
            java.lang.Class r5 = r6.getClass()     // Catch: java.lang.Throwable -> L23
            r2.append(r5)     // Catch: java.lang.Throwable -> L23
            java.lang.String r5 = r2.toString()     // Catch: java.lang.Throwable -> L23
            C3.C1005x.g(r5)     // Catch: java.lang.Throwable -> L23
        L46:
            J4.Y0 r5 = r4.f8971d     // Catch: java.lang.Throwable -> L23
            if (r5 == 0) goto L55
            F.a<java.lang.Integer, J4.q4$a<?>> r5 = r4.f8970c     // Catch: java.lang.Throwable -> L23
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L23
            if (r5 == 0) goto L55
            r4.c()     // Catch: java.lang.Throwable -> L23
        L55:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            return
        L57:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            throw r4
    }
}
