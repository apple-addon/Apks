package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends java.lang.Exception {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.StackTraceElement[] f10920f = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<java.lang.Throwable> f10921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ic.f f10922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ic.a f10923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Class<?> f10924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f10925e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.Appendable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Appendable f10926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f10927b;

        public a(java.lang.Appendable r2) {
                r1 = this;
                r1.<init>()
                r0 = 1
                r1.f10927b = r0
                r1.f10926a = r2
                return
        }

        @Override // java.lang.Appendable
        public final java.lang.Appendable append(char r4) throws java.io.IOException {
                r3 = this;
                boolean r0 = r3.f10927b
                java.lang.Appendable r1 = r3.f10926a
                r2 = 0
                if (r0 == 0) goto Le
                r3.f10927b = r2
                java.lang.String r0 = "  "
                r1.append(r0)
            Le:
                r0 = 10
                if (r4 != r0) goto L13
                r2 = 1
            L13:
                r3.f10927b = r2
                r1.append(r4)
                return r3
        }

        @Override // java.lang.Appendable
        public final java.lang.Appendable append(java.lang.CharSequence r3) throws java.io.IOException {
                r2 = this;
                if (r3 != 0) goto L4
                java.lang.String r3 = ""
            L4:
                r0 = 0
                int r1 = r3.length()
                r2.append(r3, r0, r1)
                return r2
        }

        @Override // java.lang.Appendable
        public final java.lang.Appendable append(java.lang.CharSequence r5, int r6, int r7) throws java.io.IOException {
                r4 = this;
                if (r5 != 0) goto L4
                java.lang.String r5 = ""
            L4:
                boolean r0 = r4.f10927b
                java.lang.Appendable r1 = r4.f10926a
                r2 = 0
                if (r0 == 0) goto L12
                r4.f10927b = r2
                java.lang.String r0 = "  "
                r1.append(r0)
            L12:
                int r0 = r5.length()
                if (r0 <= 0) goto L23
                int r0 = r7 + (-1)
                char r0 = r5.charAt(r0)
                r3 = 10
                if (r0 != r3) goto L23
                r2 = 1
            L23:
                r4.f10927b = r2
                r1.append(r5, r6, r7)
                return r4
        }
    }

    static {
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            Kc.q.f10920f = r0
            return
    }

    public q(java.lang.String r2) {
            r1 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.<init>(r2, r0)
            return
    }

    public q(java.lang.String r1, java.util.List<java.lang.Throwable> r2) {
            r0 = this;
            r0.<init>()
            r0.f10925e = r1
            java.lang.StackTraceElement[] r1 = Kc.q.f10920f
            r0.setStackTrace(r1)
            r0.f10921a = r2
            return
    }

    public static void a(java.lang.Throwable r1, java.util.ArrayList r2) {
            boolean r0 = r1 instanceof Kc.q
            if (r0 == 0) goto L1d
            Kc.q r1 = (Kc.q) r1
            java.util.List<java.lang.Throwable> r1 = r1.f10921a
            java.util.Iterator r1 = r1.iterator()
        Lc:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r1.next()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            a(r0, r2)
            goto Lc
        L1c:
            return
        L1d:
            r2.add(r1)
            return
    }

    public static void b(java.util.List r4, Kc.q.a r5) throws java.io.IOException {
            int r0 = r4.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L3b
            java.lang.String r2 = "Cause ("
            r5.append(r2)
            int r2 = r1 + 1
            java.lang.String r3 = java.lang.String.valueOf(r2)
            r5.append(r3)
            java.lang.String r3 = " of "
            r5.append(r3)
            java.lang.String r3 = java.lang.String.valueOf(r0)
            r5.append(r3)
            java.lang.String r3 = "): "
            r5.append(r3)
            java.lang.Object r1 = r4.get(r1)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            boolean r3 = r1 instanceof Kc.q
            if (r3 == 0) goto L36
            Kc.q r1 = (Kc.q) r1
            r1.d(r5)
            goto L39
        L36:
            c(r1, r5)
        L39:
            r1 = r2
            goto L5
        L3b:
            return
    }

    public static void c(java.lang.Throwable r1, java.lang.Appendable r2) {
            java.lang.Class r0 = r1.getClass()     // Catch: java.io.IOException -> L20
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> L20
            java.lang.Appendable r2 = r2.append(r0)     // Catch: java.io.IOException -> L20
            java.lang.String r0 = ": "
            java.lang.Appendable r2 = r2.append(r0)     // Catch: java.io.IOException -> L20
            java.lang.String r0 = r1.getMessage()     // Catch: java.io.IOException -> L20
            java.lang.Appendable r2 = r2.append(r0)     // Catch: java.io.IOException -> L20
            r0 = 10
            r2.append(r0)     // Catch: java.io.IOException -> L20
            return
        L20:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
    }

    public final void d(java.lang.Appendable r2) {
            r1 = this;
            c(r1, r2)
            Kc.q$a r0 = new Kc.q$a
            r0.<init>(r2)
            java.util.List<java.lang.Throwable> r1 = r1.f10921a
            b(r1, r0)     // Catch: java.io.IOException -> Le
            return
        Le:
            r1 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            r2.<init>(r1)
            throw r2
    }

    @Override // java.lang.Throwable
    public final java.lang.Throwable fillInStackTrace() {
            r0 = this;
            return r0
    }

    @Override // java.lang.Throwable
    public final java.lang.String getMessage() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 71
            r0.<init>(r1)
            java.lang.String r1 = r5.f10925e
            r0.append(r1)
            java.lang.Class<?> r1 = r5.f10924d
            java.lang.String r2 = ""
            java.lang.String r3 = ", "
            if (r1 == 0) goto L23
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            java.lang.Class<?> r4 = r5.f10924d
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            goto L24
        L23:
            r1 = r2
        L24:
            r0.append(r1)
            Ic.a r1 = r5.f10923c
            if (r1 == 0) goto L3a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            Ic.a r4 = r5.f10923c
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            goto L3b
        L3a:
            r1 = r2
        L3b:
            r0.append(r1)
            Ic.f r1 = r5.f10922b
            if (r1 == 0) goto L50
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            Ic.f r2 = r5.f10922b
            r1.append(r2)
            java.lang.String r2 = r1.toString()
        L50:
            r0.append(r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            a(r5, r1)
            boolean r5 = r1.isEmpty()
            if (r5 == 0) goto L66
            java.lang.String r5 = r0.toString()
            return r5
        L66:
            int r5 = r1.size()
            r2 = 1
            if (r5 != r2) goto L73
            java.lang.String r5 = "\nThere was 1 root cause:"
            r0.append(r5)
            goto L84
        L73:
            java.lang.String r5 = "\nThere were "
            r0.append(r5)
            int r5 = r1.size()
            r0.append(r5)
            java.lang.String r5 = " root causes:"
            r0.append(r5)
        L84:
            java.util.Iterator r5 = r1.iterator()
        L88:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lb6
            java.lang.Object r1 = r5.next()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r2 = 10
            r0.append(r2)
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getName()
            r0.append(r2)
            r2 = 40
            r0.append(r2)
            java.lang.String r1 = r1.getMessage()
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            goto L88
        Lb6:
            java.lang.String r5 = "\n call GlideException#logRootCauses(String) for more detail"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
            r1 = this;
            java.io.PrintStream r0 = java.lang.System.err
            r1.d(r0)
            return
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(java.io.PrintStream r1) {
            r0 = this;
            r0.d(r1)
            return
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(java.io.PrintWriter r1) {
            r0 = this;
            r0.d(r1)
            return
    }
}
