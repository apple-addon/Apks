package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class M implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17476a;

    public /* synthetic */ M(int r1) {
            r0 = this;
            r0.f17476a = r1
            r0.<init>()
            return
    }

    public static final long b(int r2, int r3, long r4, int r6) {
            int r0 = p507z1.W.g(r4)
            int r1 = p507z1.W.f(r4)
            if (r1 >= r2) goto Lb
            return r4
        Lb:
            if (r0 > r2) goto L17
            if (r3 > r1) goto L17
            int r3 = r3 - r2
            int r6 = r6 - r3
            if (r0 != r1) goto L14
            goto L22
        L14:
            int r2 = r1 + r6
            goto L2c
        L17:
            if (r0 <= r2) goto L1e
            if (r1 >= r3) goto L1e
            int r2 = r2 + r6
            r0 = r2
            goto L2c
        L1e:
            if (r0 < r3) goto L24
            int r3 = r3 - r2
            int r6 = r6 - r3
        L22:
            int r0 = r0 + r6
            goto L14
        L24:
            if (r2 >= r0) goto L2c
            int r0 = r2 + r6
            int r3 = r3 - r2
            int r6 = r6 - r3
            int r2 = r6 + r1
        L2c:
            long r2 = Nj.C1727u0.d(r0, r2)
            return r2
    }

    public static O0.i c(O0.i r2) {
            Sa.y r0 = new Sa.y
            r1 = 5
            r0.<init>(r1)
            x0.S r1 = new x0.S
            r1.<init>(r0)
            O0.i r2 = r2.d1(r1)
            return r2
    }

    public static java.lang.Object d(java.lang.Iterable r2) {
            boolean r0 = r2 instanceof java.util.List
            if (r0 == 0) goto L18
            java.util.List r2 = (java.util.List) r2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L12
            r0 = 1
            java.lang.Object r2 = J3.C1366x.b(r0, r2)
            return r2
        L12:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
        L18:
            java.util.Iterator r2 = r2.iterator()
        L1c:
            java.lang.Object r0 = r2.next()
            boolean r1 = r2.hasNext()
            if (r1 != 0) goto L1c
            return r0
    }

    public static final int e(android.widget.RemoteViews r1, Z2.o1 r2, int r3, int r4, java.lang.Integer r5) {
            r0 = -1
            if (r3 == r0) goto L3a
            if (r5 == 0) goto La
            int r2 = r5.intValue()
            goto L17
        La:
            java.util.concurrent.atomic.AtomicInteger r2 = r2.f27847g
            int r2 = r2.incrementAndGet()
            int r5 = Z2.Y.f27703j
            if (r2 >= r5) goto L32
            int r5 = Z2.Y.f27702i
            int r2 = r2 + r5
        L17:
            java.lang.String r5 = "<this>"
            if (r2 == r0) goto L23
            kotlin.jvm.internal.l.g(r1, r5)
            java.lang.String r0 = "setInflatedId"
            r1.setInt(r3, r0, r2)
        L23:
            if (r4 == 0) goto L2d
            kotlin.jvm.internal.l.g(r1, r5)
            java.lang.String r5 = "setLayoutResource"
            r1.setInt(r3, r5, r4)
        L2d:
            r4 = 0
            r1.setViewVisibility(r3, r4)
            return r2
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "There are too many views"
            r1.<init>(r2)
            throw r1
        L3a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "viewStubId must not be View.NO_ID"
            r1.<init>(r2)
            throw r1
    }

    public static /* synthetic */ int f(android.widget.RemoteViews r0, Z2.o1 r1, int r2, int r3, int r4) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r4 = 0
            int r0 = e(r0, r1, r2, r3, r4)
            return r0
    }

    public static final void g(p213k0.a r2, int r3, int r4) {
            l0.E0 r0 = r2.f61730b
            int r0 = r0.length()
            r1 = 0
            int r3 = p425ui.j.h(r3, r1, r0)
            l0.E0 r0 = r2.f61730b
            int r0 = r0.length()
            int r4 = p425ui.j.h(r4, r1, r0)
            long r3 = Nj.C1727u0.d(r3, r4)
            r2.f(r3)
            return
    }

    public static void h(java.util.List r2, Tf.j r3, int r4, int r5) {
            int r0 = r2.size()
            int r0 = r0 + (-1)
        L6:
            if (r0 <= r5) goto L18
            java.lang.Object r1 = r2.get(r0)
            boolean r1 = r3.apply(r1)
            if (r1 == 0) goto L15
            r2.remove(r0)
        L15:
            int r0 = r0 + (-1)
            goto L6
        L18:
            int r5 = r5 + (-1)
        L1a:
            if (r5 < r4) goto L22
            r2.remove(r5)
            int r5 = r5 + (-1)
            goto L1a
        L22:
            return
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f17476a
            switch(r2) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.L()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.y5 r2 = com.google.android.gms.internal.measurement.C4732y5.f53930b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.x5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4725x5) r2
            boolean r2 = r2.a()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
