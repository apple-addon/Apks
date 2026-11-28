package p518zd;

/* JADX INFO: renamed from: zd.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7071l<T> extends p518zd.T<T> implements p478xd.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Boolean f87413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.text.DateFormat f87414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<java.text.DateFormat> f87415e;

    public AbstractC7071l(java.lang.Class<T> r1, java.lang.Boolean r2, java.text.DateFormat r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f87413c = r2
            r0.f87414d = r3
            if (r3 != 0) goto Lb
            r1 = 0
            goto L10
        Lb:
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r1.<init>()
        L10:
            r0.f87415e = r1
            return
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r12, p303od.c r13) throws p303od.i {
            r11 = this;
            java.lang.Class<T> r0 = r11.f87388a
            hd.i$d r13 = p518zd.U.k(r12, r13, r0)
            if (r13 != 0) goto La
            goto L73
        La:
            hd.i$c r1 = r13.f59204b
            boolean r2 = r1.a()
            r3 = 0
            if (r2 == 0) goto L1a
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            zd.l r11 = r11.q(r12, r3)
            return r11
        L1a:
            java.lang.String r2 = r13.f59206d
            java.util.Locale r4 = r13.f59205c
            od.u r5 = r12.f67407a
            java.lang.String r6 = r13.f59203a
            if (r6 == 0) goto L5d
            int r7 = r6.length()
            if (r7 <= 0) goto L5d
            if (r4 == 0) goto L2d
            goto L31
        L2d:
            qd.a r12 = r5.f74283b
            java.util.Locale r4 = r12.f74273e
        L31:
            java.text.SimpleDateFormat r12 = new java.text.SimpleDateFormat
            r12.<init>(r6, r4)
            boolean r0 = r13.c()
            if (r0 == 0) goto L4c
            java.util.TimeZone r0 = r13.f59209g
            if (r0 != 0) goto L4a
            if (r2 != 0) goto L43
            goto L53
        L43:
            java.util.TimeZone r3 = java.util.TimeZone.getTimeZone(r2)
            r13.f59209g = r3
            goto L53
        L4a:
            r3 = r0
            goto L53
        L4c:
            qd.a r13 = r5.f74283b
            r13.getClass()
            java.util.TimeZone r3 = p342qd.a.f74268g
        L53:
            r12.setTimeZone(r3)
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            zd.l r11 = r11.q(r13, r12)
            return r11
        L5d:
            r6 = 0
            r7 = 1
            if (r4 == 0) goto L63
            r8 = r7
            goto L64
        L63:
            r8 = r6
        L64:
            boolean r9 = r13.c()
            hd.i$c r10 = p164hd.InterfaceC5015i.c.STRING
            if (r1 != r10) goto L6d
            r6 = r7
        L6d:
            if (r8 != 0) goto L74
            if (r9 != 0) goto L74
            if (r6 != 0) goto L74
        L73:
            return r11
        L74:
            qd.a r1 = r5.f74283b
            java.text.DateFormat r1 = r1.f74272d
            boolean r5 = r1 instanceof Bd.r
            if (r5 == 0) goto Lcb
            Bd.r r1 = (Bd.r) r1
            if (r4 == 0) goto L93
            java.util.Locale r12 = r1.f1279b
            boolean r12 = r4.equals(r12)
            if (r12 == 0) goto L89
            goto L93
        L89:
            Bd.r r12 = new Bd.r
            java.util.TimeZone r0 = r1.f1278a
            java.lang.Boolean r1 = r1.f1280c
            r12.<init>(r0, r4, r1)
            r1 = r12
        L93:
            boolean r12 = r13.c()
            if (r12 == 0) goto Lc4
            java.util.TimeZone r12 = r13.f59209g
            if (r12 != 0) goto La7
            if (r2 != 0) goto La0
            goto La8
        La0:
            java.util.TimeZone r3 = java.util.TimeZone.getTimeZone(r2)
            r13.f59209g = r3
            goto La8
        La7:
            r3 = r12
        La8:
            r1.getClass()
            if (r3 != 0) goto Laf
            java.util.TimeZone r3 = Bd.r.f1274j
        Laf:
            java.util.TimeZone r12 = r1.f1278a
            if (r3 == r12) goto Lc4
            boolean r12 = r3.equals(r12)
            if (r12 == 0) goto Lba
            goto Lc4
        Lba:
            Bd.r r12 = new Bd.r
            java.lang.Boolean r13 = r1.f1280c
            java.util.Locale r0 = r1.f1279b
            r12.<init>(r3, r0, r13)
            r1 = r12
        Lc4:
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            zd.l r11 = r11.q(r12, r1)
            return r11
        Lcb:
            boolean r5 = r1 instanceof java.text.SimpleDateFormat
            if (r5 != 0) goto Lef
            java.lang.Class r11 = r1.getClass()
            java.lang.String r11 = r11.getName()
            java.lang.String r13 = "Configured `DateFormat` ("
            java.lang.String r1 = ") not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`"
            java.lang.String r11 = F9.j.c(r13, r11, r1)
            if (r0 != 0) goto Le2
            goto Leb
        Le2:
            Ad.n r13 = r12.o()
            Ad.m r1 = Ad.n.f464d
            r13.b(r3, r0, r1)
        Leb:
            r12.u(r11)
            throw r3
        Lef:
            java.text.SimpleDateFormat r1 = (java.text.SimpleDateFormat) r1
            if (r8 == 0) goto Lfd
            java.text.SimpleDateFormat r12 = new java.text.SimpleDateFormat
            java.lang.String r0 = r1.toPattern()
            r12.<init>(r0, r4)
            goto L103
        Lfd:
            java.lang.Object r12 = r1.clone()
            java.text.SimpleDateFormat r12 = (java.text.SimpleDateFormat) r12
        L103:
            java.util.TimeZone r0 = r13.f59209g
            if (r0 != 0) goto L111
            if (r2 != 0) goto L10a
            goto L112
        L10a:
            java.util.TimeZone r3 = java.util.TimeZone.getTimeZone(r2)
            r13.f59209g = r3
            goto L112
        L111:
            r3 = r0
        L112:
            if (r3 == 0) goto L121
            java.util.TimeZone r13 = r12.getTimeZone()
            boolean r13 = r3.equals(r13)
            if (r13 != 0) goto L121
            r12.setTimeZone(r3)
        L121:
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            zd.l r11 = r11.q(r13, r12)
            return r11
    }

    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    public final boolean o(p303od.w r2) {
            r1 = this;
            java.lang.Boolean r0 = r1.f87413c
            if (r0 == 0) goto L9
            boolean r1 = r0.booleanValue()
            return r1
        L9:
            java.text.DateFormat r0 = r1.f87414d
            if (r0 != 0) goto L2a
            if (r2 == 0) goto L18
            od.v r1 = p303od.v.WRITE_DATES_AS_TIMESTAMPS
            od.u r2 = r2.f67407a
            boolean r1 = r2.j(r1)
            return r1
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.Class<T> r1 = r1.f87388a
            java.lang.String r1 = r1.getName()
            java.lang.String r0 = "Null SerializerProvider passed for "
            java.lang.String r1 = r0.concat(r1)
            r2.<init>(r1)
            throw r2
        L2a:
            r1 = 0
            return r1
    }

    public final void p(java.util.Date r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.io.IOException {
            r2 = this;
            java.text.DateFormat r0 = r2.f87414d
            if (r0 != 0) goto L25
            r5.getClass()
            od.v r2 = p303od.v.WRITE_DATES_AS_TIMESTAMPS
            od.u r0 = r5.f67407a
            boolean r2 = r0.j(r2)
            if (r2 == 0) goto L19
            long r2 = r3.getTime()
            r4.v(r2)
            return
        L19:
            java.text.DateFormat r2 = r5.g()
            java.lang.String r2 = r2.format(r3)
            r4.o0(r2)
            return
        L25:
            java.util.concurrent.atomic.AtomicReference<java.text.DateFormat> r2 = r2.f87415e
            r5 = 0
            java.lang.Object r1 = r2.getAndSet(r5)
            java.text.DateFormat r1 = (java.text.DateFormat) r1
            if (r1 != 0) goto L37
            java.lang.Object r0 = r0.clone()
            r1 = r0
            java.text.DateFormat r1 = (java.text.DateFormat) r1
        L37:
            java.lang.String r3 = r1.format(r3)
            r4.o0(r3)
        L3e:
            boolean r3 = r2.compareAndSet(r5, r1)
            if (r3 == 0) goto L45
            goto L4b
        L45:
            java.lang.Object r3 = r2.get()
            if (r3 == 0) goto L3e
        L4b:
            return
    }

    public abstract p518zd.AbstractC7071l<T> q(java.lang.Boolean r1, java.text.DateFormat r2);
}
