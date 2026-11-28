package Nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f13408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Id.e f13409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Od.d f13410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nd.q f13411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.Executor f13412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Pd.b f13413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qd.a f13414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Qd.a f13415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Od.c f13416i;

    @javax.inject.Inject
    public l(android.content.Context r1, Id.e r2, Od.d r3, Nd.q r4, java.util.concurrent.Executor r5, Pd.b r6, Qd.a r7, Qd.a r8, Od.c r9) {
            r0 = this;
            r0.<init>()
            r0.f13408a = r1
            r0.f13409b = r2
            r0.f13410c = r3
            r0.f13411d = r4
            r0.f13412e = r5
            r0.f13413f = r6
            r0.f13414g = r7
            r0.f13415h = r8
            r0.f13416i = r9
            return
    }

    public final void a(Hd.l r13, int r14) {
            r12 = this;
            Id.e r0 = r12.f13409b
            java.lang.String r1 = r13.f6273a
            Id.m r0 = r0.v(r1)
            Id.b r1 = new Id.b
            Id.g$a r2 = Id.g.a.OK
            r3 = 0
            r1.<init>(r2, r3)
            r9 = r3
        L12:
            Nd.h r1 = new Nd.h
            r1.<init>(r12, r13)
            Pd.b r2 = r12.f13413f
            java.lang.Object r1 = r2.b(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L16e
            J4.E0 r1 = new J4.E0
            r1.<init>(r12, r13)
            java.lang.Object r1 = r2.b(r1)
            r7 = r1
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r1 = r7.iterator()
            boolean r1 = r1.hasNext()
            if (r1 != 0) goto L3c
            return
        L3c:
            if (r0 != 0) goto L50
            java.lang.String r1 = "Uploader"
            java.lang.String r3 = "Unknown backend for %s, deleting event batch for it..."
            Ld.a.a(r1, r3, r13)
            Id.b r1 = new Id.b
            Id.g$a r3 = Id.g.a.FATAL_ERROR
            r4 = -1
            r1.<init>(r3, r4)
            goto Le4
        L50:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r3 = r7.iterator()
        L59:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L6d
            java.lang.Object r4 = r3.next()
            Od.f r4 = (Od.f) r4
            Hd.p r4 = r4.a()
            r1.add(r4)
            goto L59
        L6d:
            byte[] r3 = r13.c()
            if (r3 == 0) goto Ld9
            Od.c r3 = r12.f13416i
            java.util.Objects.requireNonNull(r3)
            J4.m1 r4 = new J4.m1
            r5 = 1
            r4.<init>(r3, r5)
            java.lang.Object r3 = r2.b(r4)
            Kd.a r3 = (Kd.a) r3
            Hd.j$a r4 = new Hd.j$a
            r4.<init>()
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r4.f6263f = r5
            Qd.a r5 = r12.f13414g
            long r5 = r5.b()
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r4.f6261d = r5
            Qd.a r5 = r12.f13415h
            long r5 = r5.b()
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r4.f6262e = r5
            java.lang.String r5 = "GDT_CLIENT_METRICS"
            r4.f6258a = r5
            Hd.o r5 = new Hd.o
            Ed.c r6 = new Ed.c
            java.lang.String r8 = "proto"
            r6.<init>(r8)
            r3.getClass()
            Lg.h r8 = Hd.r.f6289a
            r8.getClass()
            java.io.ByteArrayOutputStream r11 = new java.io.ByteArrayOutputStream
            r11.<init>()
            r8.a(r3, r11)     // Catch: java.io.IOException -> Lc5
        Lc5:
            byte[] r3 = r11.toByteArray()
            r5.<init>(r6, r3)
            r4.f6260c = r5
            Hd.j r3 = r4.b()
            Hd.j r3 = r0.a(r3)
            r1.add(r3)
        Ld9:
            Id.a r3 = new Id.a
            byte[] r4 = r13.f6274b
            r3.<init>(r1, r4)
            Id.b r1 = r0.b(r3)
        Le4:
            Id.g$a r3 = Id.g.a.TRANSIENT_ERROR
            Id.g$a r4 = r1.f7597a
            r11 = 1
            if (r4 != r3) goto Lfc
            Nd.i r5 = new Nd.i
            r6 = r12
            r8 = r13
            r5.<init>(r6, r7, r8, r9)
            r2.b(r5)
            Nd.q r12 = r6.f13411d
            int r14 = r14 + r11
            r12.a(r8, r14, r11)
            return
        Lfc:
            r6 = r12
            r8 = r13
            Nd.j r12 = new Nd.j
            r12.<init>(r6, r7)
            r2.b(r12)
            Id.g$a r12 = Id.g.a.OK
            if (r4 != r12) goto L120
            long r12 = r1.f7598b
            long r12 = java.lang.Math.max(r9, r12)
            byte[] r1 = r8.c()
            if (r1 == 0) goto L11e
            J4.H0 r1 = new J4.H0
            r1.<init>(r6)
            r2.b(r1)
        L11e:
            r9 = r12
            goto L16a
        L120:
            Id.g$a r12 = Id.g.a.INVALID_PAYLOAD
            if (r4 != r12) goto L16a
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            java.util.Iterator r13 = r7.iterator()
        L12d:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto L162
            java.lang.Object r1 = r13.next()
            Od.f r1 = (Od.f) r1
            Hd.p r1 = r1.a()
            java.lang.String r1 = r1.k()
            boolean r3 = r12.containsKey(r1)
            if (r3 != 0) goto L14f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            r12.put(r1, r3)
            goto L12d
        L14f:
            java.lang.Object r3 = r12.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            int r3 = r3 + r11
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r12.put(r1, r3)
            goto L12d
        L162:
            J4.H r13 = new J4.H
            r13.<init>(r6, r12)
            r2.b(r13)
        L16a:
            r12 = r6
            r13 = r8
            goto L12
        L16e:
            r6 = r12
            r8 = r13
            Nd.k r12 = new Nd.k
            r12.<init>(r6, r8, r9)
            r2.b(r12)
            return
    }
}
