package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends com.fasterxml.jackson.core.l implements java.io.Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p342qd.a f67382f = null;
    private static final long serialVersionUID = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p303od.o f67383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p303od.u f67384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p478xd.i f67385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p478xd.f f67386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p303od.e f67387e;

    static {
            java.lang.Class<od.j> r0 = p303od.j.class
            Ad.k.J1(r0)
            ud.s r3 = new ud.s
            r3.<init>()
            Bd.j r0 = new Bd.j
            r1 = 48
            r0.<init>(r1, r1)
            r3.f76821a = r0
            r0 = 1
            r3.f76822b = r0
            qd.a r1 = new qd.a
            Ad.n r4 = Ad.n.f463c
            Bd.r r5 = Bd.r.f1276x
            java.util.Locale r6 = java.util.Locale.getDefault()
            com.fasterxml.jackson.core.a r7 = com.fasterxml.jackson.core.b.f52460b
            r2 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            p303od.p.f67382f = r1
            return
    }

    public p() {
            r18 = this;
            r0 = r18
            r1 = 7
            r0.<init>()
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r3 = 1058642330(0x3f19999a, float:0.6)
            r4 = 2
            r5 = 64
            r2.<init>(r5, r3, r4)
            od.o r2 = new od.o
            r2.<init>()
            java.lang.System.currentTimeMillis()
            java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
            g1.c r4 = new g1.c
            r4.<init>(r1)
            r3.<init>(r4)
            java.lang.System.currentTimeMillis()
            java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
            Nj.u0 r4 = new Nj.u0
            r4.<init>(r1)
            r3.<init>(r4)
            int r1 = com.fasterxml.jackson.core.d.f52463e
            r2.f52467b = r1
            int r1 = com.fasterxml.jackson.core.d.f52464f
            r2.f52468c = r1
            jd.e r1 = com.fasterxml.jackson.core.d.f52465g
            r2.f52469d = r1
            r2.f52466a = r0
            r0.f67383a = r2
            wd.h r8 = new wd.h
            r8.<init>()
            Bd.p r10 = new Bd.p
            r10.<init>()
            od.g[] r1 = Ad.n.f462b
            ud.C r9 = new ud.C
            r9.<init>()
            ud.o r12 = new ud.o
            r12.<init>()
            qd.a r1 = p303od.p.f67382f
            ud.o r2 = r1.f74269a
            if (r2 != r12) goto L5e
            r7 = r1
            goto L72
        L5e:
            qd.a r11 = new qd.a
            ud.s r13 = r1.f74270b
            Ad.n r14 = r1.f74271c
            java.util.Locale r2 = r1.f74273e
            java.text.DateFormat r15 = r1.f74272d
            com.fasterxml.jackson.core.a r1 = r1.f74274f
            r17 = r1
            r16 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r7 = r11
        L72:
            qd.d r11 = new qd.d
            hd.p$b r1 = hd.p.b.f59216e
            hd.x$a r2 = hd.x.a.f59221c
            ud.F$a r2 = ud.F.a.f76728f
            r11.<init>()
            r11.f74276a = r1
            od.u r6 = new od.u
            r6.<init>(r7, r8, r9, r10, r11)
            r0.f67384b = r6
            od.e r6 = new od.e
            r6.<init>(r7, r8, r9, r10, r11)
            r0.f67387e = r6
            od.u r1 = r0.f67384b
            od.n r2 = p303od.n.SORT_PROPERTIES_ALPHABETICALLY
            boolean r1 = r1.g(r2)
            if (r1 == 0) goto Ld8
            od.u r1 = r0.f67384b
            od.n[] r3 = new p303od.n[]{r2}
            r1.getClass()
            r4 = 0
            r3 = r3[r4]
            int r3 = r3.e()
            int r3 = ~r3
            int r6 = r1.f74282a
            r3 = r3 & r6
            if (r3 != r6) goto Lae
            goto Lb6
        Lae:
            od.u r6 = new od.u
            int r7 = r1.f67405y
            r6.<init>(r1, r3, r7)
            r1 = r6
        Lb6:
            r0.f67384b = r1
            od.e r1 = r0.f67387e
            od.n[] r2 = new p303od.n[]{r2}
            r1.getClass()
            r2 = r2[r4]
            int r2 = r2.e()
            int r2 = ~r2
            int r3 = r1.f74282a
            r2 = r2 & r3
            if (r2 != r3) goto Lce
            goto Ld6
        Lce:
            od.e r3 = new od.e
            int r4 = r1.f67369x
            r3.<init>(r1, r2, r4)
            r1 = r3
        Ld6:
            r0.f67387e = r1
        Ld8:
            xd.i$a r1 = new xd.i$a
            r1.<init>()
            r0.f67385c = r1
            int r1 = p363rd.b.f74945b
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r2 = 4
            r3 = 1061158912(0x3f400000, float:0.75)
            r1.<init>(r5, r3, r2)
            java.util.HashMap r1 = new java.util.HashMap
            r2 = 8
            r1.<init>(r2)
            xd.f r1 = p478xd.f.f83811c
            r0.f67386d = r1
            return
    }

    public final void a(p226kd.b r8, java.lang.Object r9) throws java.io.IOException {
            r7 = this;
            r0 = 0
            r1 = 0
            od.u r2 = r7.f67384b
            r2.getClass()
            od.v r3 = p303od.v.INDENT_OUTPUT
            int r4 = r2.f67405y
            boolean r3 = r3.g(r4)
            if (r3 == 0) goto L26
            com.fasterxml.jackson.core.m r3 = r8.f52471a
            if (r3 != 0) goto L26
            nd.e r3 = r2.f67404x
            if (r3 == 0) goto L22
            r3.getClass()
            nd.e r5 = new nd.e
            r5.<init>(r3)
            r3 = r5
        L22:
            if (r3 == 0) goto L26
            r8.f52471a = r3
        L26:
            od.v r3 = p303od.v.WRITE_BIGDECIMAL_AS_PLAIN
            boolean r3 = r3.g(r4)
            if (r3 == 0) goto L9a
            if (r3 == 0) goto L38
            com.fasterxml.jackson.core.f$b r3 = com.fasterxml.jackson.core.f.b.WRITE_BIGDECIMAL_AS_PLAIN
            int r3 = r3.g()
        L36:
            r4 = r3
            goto L3a
        L38:
            r3 = r1
            goto L36
        L3a:
            int r5 = r8.f59779b
            int r6 = ~r4
            r6 = r6 & r5
            r3 = r3 & r4
            r3 = r3 | r6
            r4 = r5 ^ r3
            if (r4 == 0) goto L9a
            r8.f59779b = r3
            r8.getClass()
            int r5 = p185id.a.f59778e
            r5 = r5 & r4
            if (r5 != 0) goto L4f
            goto L90
        L4f:
            com.fasterxml.jackson.core.f$b r5 = com.fasterxml.jackson.core.f.b.WRITE_NUMBERS_AS_STRINGS
            boolean r5 = r5.e(r3)
            r8.f59780c = r5
            com.fasterxml.jackson.core.f$b r5 = com.fasterxml.jackson.core.f.b.ESCAPE_NON_ASCII
            boolean r6 = r5.e(r4)
            if (r6 == 0) goto L6c
            boolean r5 = r5.e(r3)
            if (r5 == 0) goto L6a
            r1 = 127(0x7f, float:1.78E-43)
            r8.f62825h = r1
            goto L6c
        L6a:
            r8.f62825h = r1
        L6c:
            com.fasterxml.jackson.core.f$b r1 = com.fasterxml.jackson.core.f.b.STRICT_DUPLICATE_DETECTION
            boolean r4 = r1.e(r4)
            if (r4 == 0) goto L90
            boolean r1 = r1.e(r3)
            if (r1 == 0) goto L8a
            kd.c r1 = r8.f59781d
            kd.a r4 = r1.f62829d
            if (r4 != 0) goto L90
            kd.a r4 = new kd.a
            r4.<init>(r8)
            r1.f62829d = r4
            r8.f59781d = r1
            goto L90
        L8a:
            kd.c r1 = r8.f59781d
            r1.f62829d = r0
            r8.f59781d = r1
        L90:
            com.fasterxml.jackson.core.f$b r1 = com.fasterxml.jackson.core.f.b.QUOTE_FIELD_NAMES
            boolean r1 = r1.e(r3)
            r1 = r1 ^ 1
            r8.f62827k = r1
        L9a:
            od.v r1 = p303od.v.CLOSE_CLOSEABLE
            boolean r1 = r2.j(r1)
            if (r1 == 0) goto Le6
            boolean r1 = r9 instanceof java.io.Closeable
            if (r1 == 0) goto Le6
            r1 = r9
            java.io.Closeable r1 = (java.io.Closeable) r1
            xd.i$a r7 = r7.b(r2)     // Catch: java.lang.Exception -> Lbb
            r7.z(r8, r9)     // Catch: java.lang.Exception -> Lbb
            r1.close()     // Catch: java.lang.Exception -> Lb7
            r8.close()
            return
        Lb7:
            r7 = move-exception
            goto Lbd
        Lb9:
            r0 = r1
            goto Lbd
        Lbb:
            r7 = move-exception
            goto Lb9
        Lbd:
            java.lang.annotation.Annotation[] r9 = Bd.g.f1245a
            com.fasterxml.jackson.core.f$b r9 = com.fasterxml.jackson.core.f.b.AUTO_CLOSE_JSON_CONTENT
            r8.P0(r9)
            r8.close()     // Catch: java.lang.Exception -> Lc8
            goto Lcc
        Lc8:
            r8 = move-exception
            r7.addSuppressed(r8)
        Lcc:
            if (r0 == 0) goto Ld6
            r0.close()     // Catch: java.lang.Exception -> Ld2
            goto Ld6
        Ld2:
            r8 = move-exception
            r7.addSuppressed(r8)
        Ld6:
            boolean r8 = r7 instanceof java.io.IOException
            if (r8 != 0) goto Le3
            Bd.g.q(r7)
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            r8.<init>(r7)
            throw r8
        Le3:
            java.io.IOException r7 = (java.io.IOException) r7
            throw r7
        Le6:
            xd.i$a r7 = r7.b(r2)     // Catch: java.lang.Exception -> Lf1
            r7.z(r8, r9)     // Catch: java.lang.Exception -> Lf1
            r8.close()
            return
        Lf1:
            r7 = move-exception
            java.lang.annotation.Annotation[] r9 = Bd.g.f1245a
            com.fasterxml.jackson.core.f$b r9 = com.fasterxml.jackson.core.f.b.AUTO_CLOSE_JSON_CONTENT
            r8.P0(r9)
            r8.close()     // Catch: java.lang.Exception -> Lfd
            goto L101
        Lfd:
            r8 = move-exception
            r7.addSuppressed(r8)
        L101:
            boolean r8 = r7 instanceof java.io.IOException
            if (r8 != 0) goto L10e
            Bd.g.q(r7)
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            r8.<init>(r7)
            throw r8
        L10e:
            java.io.IOException r7 = (java.io.IOException) r7
            throw r7
    }

    public final xd.i.a b(p303od.u r3) {
            r2 = this;
            xd.f r0 = r2.f67386d
            xd.i r2 = r2.f67385c
            xd.i$a r2 = (xd.i.a) r2
            r2.getClass()
            xd.i$a r1 = new xd.i$a
            r1.<init>(r2, r3, r0)
            return r1
    }
}
