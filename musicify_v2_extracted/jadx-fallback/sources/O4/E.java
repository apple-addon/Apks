package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Gj.n f14601q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Gj.n f14602r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Gj.n f14603s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Gj.n f14604t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Gj.n f14605u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Gj.n f14606v = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f14607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f14608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f14609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f14610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f14611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f14612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p020ai.t f14613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Object f14614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Object f14616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.Object f14617k;
    public final java.lang.Object l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p020ai.t f14618m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.lang.String f14619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p020ai.t f14620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f14621p;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f14622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f14623b;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f14623b = r0
                return
        }
    }

    static {
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "^[a-zA-Z]+[+\\w\\-.]*:"
            r0.<init>(r1)
            O4.E.f14601q = r0
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "\\{(.+?)\\}"
            r0.<init>(r1)
            O4.E.f14602r = r0
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "http[s]?://"
            r0.<init>(r1)
            O4.E.f14603s = r0
            Gj.n r0 = new Gj.n
            java.lang.String r1 = ".*"
            r0.<init>(r1)
            O4.E.f14604t = r0
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "([^/]*?|)"
            r0.<init>(r1)
            O4.E.f14605u = r0
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "^[^?#]+\\?([^#]*).*"
            r0.<init>(r1)
            O4.E.f14606v = r0
            return
    }

    public E(java.lang.String r7, java.lang.String r8, java.lang.String r9) {
            r6 = this;
            r6.<init>()
            r6.f14607a = r7
            r6.f14608b = r8
            r6.f14609c = r9
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r6.f14610d = r8
            F7.n r0 = new F7.n
            r1 = 1
            r0.<init>(r6, r1)
            ai.t r0 = p020ai.l.b(r0)
            r6.f14612f = r0
            F7.o r0 = new F7.o
            r0.<init>(r6, r1)
            ai.t r0 = p020ai.l.b(r0)
            r6.f14613g = r0
            ai.m r0 = p020ai.m.NONE
            F7.p r1 = new F7.p
            r2 = 1
            r1.<init>(r6, r2)
            ai.k r1 = p020ai.l.a(r0, r1)
            r6.f14614h = r1
            O4.z r1 = new O4.z
            r2 = 0
            r1.<init>(r6, r2)
            ai.k r1 = p020ai.l.a(r0, r1)
            r6.f14616j = r1
            O4.A r1 = new O4.A
            r1.<init>(r6, r2)
            ai.k r1 = p020ai.l.a(r0, r1)
            r6.f14617k = r1
            O4.B r1 = new O4.B
            r1.<init>(r6, r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            r6.l = r0
            O4.C r0 = new O4.C
            r1 = 0
            r0.<init>(r6, r1)
            ai.t r0 = p020ai.l.b(r0)
            r6.f14618m = r0
            F7.v r0 = new F7.v
            r1 = 1
            r0.<init>(r6, r1)
            ai.t r0 = p020ai.l.b(r0)
            r6.f14620o = r0
            r0 = 1
            r1 = 0
            java.lang.String r2 = "compile(...)"
            if (r7 != 0) goto L76
            goto Le8
        L76:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "^"
            r3.<init>(r4)
            Gj.n r4 = O4.E.f14601q
            boolean r4 = r4.a(r7)
            if (r4 != 0) goto L95
            Gj.n r4 = O4.E.f14603s
            java.util.regex.Pattern r4 = r4.f5566a
            java.lang.String r4 = r4.pattern()
            java.lang.String r5 = "pattern(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r3.append(r4)
        L95:
            java.lang.String r4 = "(\\?|#|$)"
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)
            kotlin.jvm.internal.l.f(r4, r2)
            java.util.regex.Matcher r4 = r4.matcher(r7)
            java.lang.String r5 = "matcher(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            Gj.k r4 = Gj.p.d(r4, r1, r7)
            if (r4 == 0) goto Ld9
            ui.f r4 = r4.a()
            int r4 = r4.f76976a
            java.lang.String r7 = r7.substring(r1, r4)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.l.f(r7, r4)
            a(r7, r8, r3)
            Gj.n r7 = O4.E.f14604t
            boolean r7 = r7.a(r3)
            if (r7 != 0) goto Ld1
            Gj.n r7 = O4.E.f14605u
            boolean r7 = r7.a(r3)
            if (r7 != 0) goto Ld1
            r7 = r0
            goto Ld2
        Ld1:
            r7 = r1
        Ld2:
            r6.f14621p = r7
            java.lang.String r7 = "($|(\\?(.)*)|(#(.)*))"
            r3.append(r7)
        Ld9:
            java.lang.String r7 = r3.toString()
            java.lang.String r8 = "toString(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            java.lang.String r7 = f(r7)
            r6.f14611e = r7
        Le8:
            if (r9 != 0) goto Leb
            return
        Leb:
            java.lang.String r7 = "^[\\s\\S]+/[\\s\\S]+$"
            java.util.regex.Pattern r7 = java.util.regex.Pattern.compile(r7)
            kotlin.jvm.internal.l.f(r7, r2)
            java.util.regex.Matcher r7 = r7.matcher(r9)
            boolean r7 = r7.matches()
            if (r7 == 0) goto L159
            Gj.n r7 = new Gj.n
            java.lang.String r8 = "/"
            r7.<init>(r8)
            java.util.List r7 = r7.h(r1, r9)
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L136
            int r8 = r7.size()
            java.util.ListIterator r8 = r7.listIterator(r8)
        L117:
            boolean r9 = r8.hasPrevious()
            if (r9 == 0) goto L136
            java.lang.Object r9 = r8.previous()
            java.lang.String r9 = (java.lang.String) r9
            int r9 = r9.length()
            if (r9 != 0) goto L12a
            goto L117
        L12a:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            int r8 = r8.nextIndex()
            int r8 = r8 + r0
            java.util.List r7 = p042bi.v.G0(r7, r8)
            goto L138
        L136:
            bi.x r7 = p042bi.x.f36258a
        L138:
            java.lang.Object r8 = r7.get(r1)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r7.get(r0)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r9 = "^("
            java.lang.String r0 = "|[*]+)/("
            java.lang.String r1 = "|[*]+)$"
            java.lang.String r7 = J3.C1344j.e(r9, r8, r0, r7, r1)
            java.lang.String r8 = "*|[*]"
            java.lang.String r9 = "[\\s\\S]"
            java.lang.String r7 = Gj.w.B(r7, r8, r9)
            r6.f14619n = r7
            return
        L159:
            java.lang.String r6 = "The given mimeType "
            java.lang.String r7 = " does not match to required \"type/subtype\" format"
            java.lang.String r6 = F9.j.c(r6, r9, r7)
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    public static void a(java.lang.String r6, java.util.ArrayList r7, java.lang.StringBuilder r8) {
            Gj.n r0 = O4.E.f14602r
            Gj.k r0 = r0.b(r6)
            r1 = 0
        L7:
            java.lang.String r2 = "quote(...)"
            java.lang.String r3 = "substring(...)"
            if (r0 == 0) goto L57
            Gj.k$b r4 = r0.f5557c
            r5 = 1
            Gj.h r4 = r4.e(r5)
            kotlin.jvm.internal.l.d(r4)
            java.lang.String r4 = r4.f5553a
            r7.add(r4)
            ui.f r4 = r0.a()
            int r4 = r4.f76976a
            if (r4 <= r1) goto L3b
            ui.f r4 = r0.a()
            int r4 = r4.f76976a
            java.lang.String r1 = r6.substring(r1, r4)
            kotlin.jvm.internal.l.f(r1, r3)
            java.lang.String r1 = java.util.regex.Pattern.quote(r1)
            kotlin.jvm.internal.l.f(r1, r2)
            r8.append(r1)
        L3b:
            Gj.n r1 = O4.E.f14605u
            java.util.regex.Pattern r1 = r1.f5566a
            java.lang.String r1 = r1.pattern()
            java.lang.String r2 = "pattern(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r8.append(r1)
            ui.f r1 = r0.a()
            int r1 = r1.f76977b
            int r1 = r1 + r5
            Gj.k r0 = r0.next()
            goto L7
        L57:
            int r7 = r6.length()
            if (r1 >= r7) goto L6e
            java.lang.String r6 = r6.substring(r1)
            kotlin.jvm.internal.l.f(r6, r3)
            java.lang.String r6 = java.util.regex.Pattern.quote(r6)
            kotlin.jvm.internal.l.f(r6, r2)
            r8.append(r6)
        L6e:
            return
    }

    public static void e(android.os.Bundle r1, java.lang.String r2, java.lang.String r3, O4.r r4) {
            java.lang.String r0 = "key"
            if (r4 == 0) goto L11
            O4.N<java.lang.Object> r4 = r4.f14716a
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r3 = r4.d(r3)
            r4.e(r1, r2, r3)
            return
        L11:
            kotlin.jvm.internal.l.g(r2, r0)
            r1.putString(r2, r3)
            return
    }

    public static java.lang.String f(java.lang.String r3) {
            java.lang.String r0 = "\\Q"
            r1 = 0
            boolean r0 = Gj.A.F(r3, r0, r1)
            java.lang.String r2 = ".*"
            if (r0 == 0) goto L1a
            java.lang.String r0 = "\\E"
            boolean r0 = Gj.A.F(r3, r0, r1)
            if (r0 == 0) goto L1a
            java.lang.String r0 = "\\E.*\\Q"
            java.lang.String r3 = Gj.w.B(r3, r2, r0)
            return r3
        L1a:
            java.lang.String r0 = "\\.\\*"
            boolean r1 = Gj.A.F(r3, r0, r1)
            if (r1 == 0) goto L26
            java.lang.String r3 = Gj.w.B(r3, r0, r2)
        L26:
            return r3
    }

    public final java.util.ArrayList b() {
            r4 = this;
            java.util.ArrayList r0 = r4.f14610d
            java.lang.Object r1 = r4.f14614h
            java.lang.Object r1 = r1.getValue()
            java.util.Map r1 = (java.util.Map) r1
            java.util.Collection r1 = r1.values()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r1.next()
            O4.E$a r3 = (O4.E.a) r3
            java.util.ArrayList r3 = r3.f14623b
            p042bi.s.D(r3, r2)
            goto L19
        L2b:
            java.util.ArrayList r0 = p042bi.v.u0(r2, r0)
            java.lang.Object r4 = r4.f14617k
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r4 = p042bi.v.u0(r4, r0)
            return r4
    }

    public final boolean c(Gj.k r7, android.os.Bundle r8, java.util.LinkedHashMap r9) {
            r6 = this;
            java.util.ArrayList r6 = r6.f14610d
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
            r1 = 0
            r2 = r1
        L13:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L50
            java.lang.Object r3 = r6.next()
            int r4 = r2 + 1
            r5 = 0
            if (r2 < 0) goto L4c
            java.lang.String r3 = (java.lang.String) r3
            Gj.k$b r2 = r7.f5557c
            Gj.h r2 = r2.e(r4)
            if (r2 == 0) goto L37
            java.lang.String r2 = r2.f5553a
            java.lang.String r5 = android.net.Uri.decode(r2)
            java.lang.String r2 = "decode(...)"
            kotlin.jvm.internal.l.f(r5, r2)
        L37:
            if (r5 != 0) goto L3b
            java.lang.String r5 = ""
        L3b:
            java.lang.Object r2 = r9.get(r3)
            O4.r r2 = (O4.r) r2
            e(r8, r3, r5, r2)     // Catch: java.lang.IllegalArgumentException -> L4b
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r0.add(r2)
            r2 = r4
            goto L13
        L4b:
            return r1
        L4c:
            p042bi.o.z()
            throw r5
        L50:
            r6 = 1
            return r6
    }

    public final boolean d(android.net.Uri r20, android.os.Bundle r21, java.util.LinkedHashMap r22) {
            r19 = this;
            r0 = r19
            r1 = r22
            java.lang.Object r2 = r0.f14614h
            java.lang.Object r2 = r2.getValue()
            java.util.Map r2 = (java.util.Map) r2
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L14:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L151
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r5 = r3.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r3 = r3.getValue()
            O4.E$a r3 = (O4.E.a) r3
            r6 = r20
            java.util.List r5 = r6.getQueryParameters(r5)
            boolean r7 = r0.f14615i
            if (r7 == 0) goto L4a
            java.lang.String r7 = r6.getQuery()
            if (r7 == 0) goto L4a
            java.lang.String r8 = r6.toString()
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L4a
            java.util.List r5 = Bd.c.l(r7)
        L4a:
            r7 = 0
            kotlin.Pair[] r8 = new kotlin.Pair[r7]
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r7)
            kotlin.Pair[] r8 = (kotlin.Pair[]) r8
            android.os.Bundle r8 = p352r2.c.a(r8)
            java.util.ArrayList r9 = r3.f14623b
            java.util.Iterator r9 = r9.iterator()
        L5d:
            boolean r10 = r9.hasNext()
            r11 = 0
            if (r10 == 0) goto L86
            java.lang.Object r10 = r9.next()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r12 = r1.get(r10)
            O4.r r12 = (O4.r) r12
            if (r12 == 0) goto L74
            O4.N<java.lang.Object> r11 = r12.f14716a
        L74:
            boolean r13 = r11 instanceof O4.AbstractC1796f
            if (r13 == 0) goto L5d
            boolean r12 = r12.f14718c
            if (r12 != 0) goto L5d
            O4.f r11 = (O4.AbstractC1796f) r11
            java.lang.Object r12 = r11.g()
            r11.e(r8, r10, r12)
            goto L5d
        L86:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L8c:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L14a
            java.lang.Object r9 = r5.next()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = r3.f14622a
            if (r10 == 0) goto Lc0
            java.util.regex.Pattern r10 = java.util.regex.Pattern.compile(r10)
            java.lang.String r12 = "compile(...)"
            kotlin.jvm.internal.l.f(r10, r12)
            java.lang.String r12 = "input"
            kotlin.jvm.internal.l.g(r9, r12)
            java.util.regex.Matcher r10 = r10.matcher(r9)
            java.lang.String r12 = "matcher(...)"
            kotlin.jvm.internal.l.f(r10, r12)
            boolean r12 = r10.matches()
            if (r12 != 0) goto Lba
            goto Lc0
        Lba:
            Gj.k r12 = new Gj.k
            r12.<init>(r10, r9)
            goto Lc1
        Lc0:
            r12 = r11
        Lc1:
            if (r12 != 0) goto Lc4
            return r7
        Lc4:
            java.util.ArrayList r9 = r3.f14623b
            java.util.ArrayList r10 = new java.util.ArrayList
            r13 = 10
            int r13 = p042bi.p.A(r9, r13)
            r10.<init>(r13)
            java.util.Iterator r9 = r9.iterator()
            r13 = r7
        Ld6:
            boolean r14 = r9.hasNext()
            if (r14 == 0) goto L8c
            java.lang.Object r14 = r9.next()
            int r15 = r13 + 1
            if (r13 < 0) goto L146
            java.lang.String r14 = (java.lang.String) r14
            Gj.k$b r13 = r12.f5557c
            Gj.h r13 = r13.e(r15)
            if (r13 == 0) goto Lf1
            java.lang.String r13 = r13.f5553a
            goto Lf2
        Lf1:
            r13 = r11
        Lf2:
            if (r13 != 0) goto Lf6
            java.lang.String r13 = ""
        Lf6:
            java.lang.Object r16 = r1.get(r14)
            r17 = 1
            r4 = r16
            O4.r r4 = (O4.r) r4
            java.lang.String r7 = "key"
            kotlin.jvm.internal.l.g(r14, r7)     // Catch: java.lang.IllegalArgumentException -> L13e
            boolean r7 = r8.containsKey(r14)     // Catch: java.lang.IllegalArgumentException -> L13e
            if (r7 != 0) goto L111
            e(r8, r14, r13, r4)     // Catch: java.lang.IllegalArgumentException -> L13e
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.IllegalArgumentException -> L13e
            goto L140
        L111:
            boolean r7 = r8.containsKey(r14)     // Catch: java.lang.IllegalArgumentException -> L13e
            if (r7 != 0) goto L11a
            r4 = r17
            goto L139
        L11a:
            if (r4 == 0) goto L138
            O4.N<java.lang.Object> r4 = r4.f14716a     // Catch: java.lang.IllegalArgumentException -> L13e
            java.lang.Object r7 = r4.a(r14, r8)     // Catch: java.lang.IllegalArgumentException -> L13e
            boolean r18 = r8.containsKey(r14)     // Catch: java.lang.IllegalArgumentException -> L13e
            if (r18 == 0) goto L130
            java.lang.Object r7 = r4.c(r7, r13)     // Catch: java.lang.IllegalArgumentException -> L13e
            r4.e(r8, r14, r7)     // Catch: java.lang.IllegalArgumentException -> L13e
            goto L138
        L130:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.lang.IllegalArgumentException -> L13e
            java.lang.String r7 = "There is no previous value in this savedState."
            r4.<init>(r7)     // Catch: java.lang.IllegalArgumentException -> L13e
            throw r4     // Catch: java.lang.IllegalArgumentException -> L13e
        L138:
            r4 = 0
        L139:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.IllegalArgumentException -> L13e
            goto L140
        L13e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L140:
            r10.add(r4)
            r13 = r15
            r7 = 0
            goto Ld6
        L146:
            p042bi.o.z()
            throw r11
        L14a:
            r4 = r21
            r4.putAll(r8)
            goto L14
        L151:
            r17 = 1
            return r17
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L2a
            boolean r1 = r4 instanceof O4.E
            if (r1 != 0) goto L8
            goto L2a
        L8:
            O4.E r4 = (O4.E) r4
            java.lang.String r1 = r4.f14607a
            java.lang.String r2 = r3.f14607a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L2a
            java.lang.String r1 = r3.f14608b
            java.lang.String r2 = r4.f14608b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L2a
            java.lang.String r3 = r3.f14609c
            java.lang.String r4 = r4.f14609c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L2a
            r3 = 1
            return r3
        L2a:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f14607a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r3.f14608b
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r0
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.String r3 = r3.f14609c
            if (r3 == 0) goto L22
            int r0 = r3.hashCode()
        L22:
            int r1 = r1 + r0
            return r1
    }
}
