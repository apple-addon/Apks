package Bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends java.lang.RuntimeException {
    private static final long serialVersionUID = 3026362227162912146L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<java.lang.Throwable> f1441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f1442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Throwable f1443c;

    /* JADX INFO: renamed from: Bh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0016a extends java.lang.RuntimeException {
        private static final long serialVersionUID = 3875212506787802066L;

        @Override // java.lang.Throwable
        public final synchronized java.lang.Throwable fillInStackTrace() {
                r0 = this;
                monitor-enter(r0)
                monitor-exit(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        public abstract Bh.a.b a(java.io.Serializable r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Bh.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.PrintStream f1444a;

        public c(java.io.PrintStream r1) {
                r0 = this;
                r0.<init>()
                r0.f1444a = r1
                return
        }

        @Override // Bh.a.b
        public final Bh.a.b a(java.io.Serializable r2) {
                r1 = this;
                java.io.PrintStream r0 = r1.f1444a
                r0.print(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Bh.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.PrintWriter f1445a;

        public d(java.io.PrintWriter r1) {
                r0 = this;
                r0.<init>()
                r0.f1445a = r1
                return
        }

        @Override // Bh.a.b
        public final Bh.a.b a(java.io.Serializable r2) {
                r1 = this;
                java.io.PrintWriter r0 = r1.f1445a
                r0.print(r2)
                return r1
        }
    }

    public a(java.util.List r4) {
            r3 = this;
            r3.<init>()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            if (r4 == 0) goto L37
            java.util.Iterator r4 = r4.iterator()
        Le:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L41
            java.lang.Object r1 = r4.next()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            boolean r2 = r1 instanceof Bh.a
            if (r2 == 0) goto L26
            Bh.a r1 = (Bh.a) r1
            java.util.List<java.lang.Throwable> r1 = r1.f1441a
            r0.addAll(r1)
            goto Le
        L26:
            if (r1 == 0) goto L2c
            r0.add(r1)
            goto Le
        L2c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Throwable was null!"
            r1.<init>(r2)
            r0.add(r1)
            goto Le
        L37:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r1 = "errors was null"
            r4.<init>(r1)
            r0.add(r4)
        L41:
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L6a
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r0)
            java.util.List r4 = java.util.Collections.unmodifiableList(r4)
            r3.f1441a = r4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r4 = r4.size()
            r0.append(r4)
            java.lang.String r4 = " exceptions occurred. "
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.f1442b = r4
            return
        L6a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "errors is empty"
            r3.<init>(r4)
            throw r3
    }

    public a(java.lang.Throwable... r1) {
            r0 = this;
            java.util.List r1 = java.util.Arrays.asList(r1)
            java.util.List r1 = (java.util.List) r1
            r0.<init>(r1)
            return
    }

    public static void a(Bh.a.b r5, java.lang.Throwable r6, java.lang.String r7) {
            Bh.a$b r7 = r5.a(r7)
            Bh.a$b r7 = r7.a(r6)
            r0 = 10
            java.lang.Character r0 = java.lang.Character.valueOf(r0)
            r7.a(r0)
            java.lang.StackTraceElement[] r7 = r6.getStackTrace()
            int r1 = r7.length
            r2 = 0
        L17:
            if (r2 >= r1) goto L2b
            r3 = r7[r2]
            java.lang.String r4 = "\t\tat "
            Bh.a$b r4 = r5.a(r4)
            Bh.a$b r3 = r4.a(r3)
            r3.a(r0)
            int r2 = r2 + 1
            goto L17
        L2b:
            java.lang.Throwable r7 = r6.getCause()
            if (r7 == 0) goto L3f
            java.lang.String r7 = "\tCaused by: "
            r5.a(r7)
            java.lang.Throwable r6 = r6.getCause()
            java.lang.String r7 = ""
            a(r5, r6, r7)
        L3f:
            return
    }

    public final void b(Bh.a.b r7) {
            r6 = this;
            Bh.a$b r0 = r7.a(r6)
            java.lang.String r1 = "\n"
            r0.a(r1)
            java.lang.StackTraceElement[] r0 = r6.getStackTrace()
            int r2 = r0.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L23
            r4 = r0[r3]
            java.lang.String r5 = "\tat "
            Bh.a$b r5 = r7.a(r5)
            Bh.a$b r4 = r5.a(r4)
            r4.a(r1)
            int r3 = r3 + 1
            goto Lf
        L23:
            java.util.List<java.lang.Throwable> r6 = r6.f1441a
            java.util.Iterator r6 = r6.iterator()
            r0 = 1
            r2 = r0
        L2b:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L51
            java.lang.Object r3 = r6.next()
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.String r4 = "  ComposedException "
            Bh.a$b r4 = r7.a(r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            Bh.a$b r4 = r4.a(r5)
            java.lang.String r5 = " :\n"
            r4.a(r5)
            java.lang.String r4 = "\t"
            a(r7, r3, r4)
            int r2 = r2 + r0
            goto L2b
        L51:
            r7.a(r1)
            return
    }

    @Override // java.lang.Throwable
    public final synchronized java.lang.Throwable getCause() {
            r13 = this;
            monitor-enter(r13)
            java.lang.Throwable r0 = r13.f1443c     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L127
            java.lang.String r0 = "line.separator"
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.Throwable -> L55
            java.util.List<java.lang.Throwable> r1 = r13.f1441a     // Catch: java.lang.Throwable -> L55
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L55
            r2 = 1
            r3 = 0
            if (r1 <= r2) goto L11d
            java.util.IdentityHashMap r1 = new java.util.IdentityHashMap     // Catch: java.lang.Throwable -> L55
            r1.<init>()     // Catch: java.lang.Throwable -> L55
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L55
            r2.<init>()     // Catch: java.lang.Throwable -> L55
            java.lang.String r4 = "Multiple exceptions ("
            r2.append(r4)     // Catch: java.lang.Throwable -> L55
            java.util.List<java.lang.Throwable> r4 = r13.f1441a     // Catch: java.lang.Throwable -> L55
            int r4 = r4.size()     // Catch: java.lang.Throwable -> L55
            r2.append(r4)     // Catch: java.lang.Throwable -> L55
            java.lang.String r4 = ")"
            r2.append(r4)     // Catch: java.lang.Throwable -> L55
            r2.append(r0)     // Catch: java.lang.Throwable -> L55
            java.util.List<java.lang.Throwable> r4 = r13.f1441a     // Catch: java.lang.Throwable -> L55
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L55
        L3b:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L55
            if (r5 == 0) goto L10d
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L55
            java.lang.Throwable r5 = (java.lang.Throwable) r5     // Catch: java.lang.Throwable -> L55
            r6 = r3
        L48:
            if (r5 == 0) goto L3b
            r7 = r3
        L4b:
            if (r7 >= r6) goto L58
            java.lang.String r8 = "  "
            r2.append(r8)     // Catch: java.lang.Throwable -> L55
            int r7 = r7 + 1
            goto L4b
        L55:
            r0 = move-exception
            goto L12b
        L58:
            java.lang.String r7 = "|-- "
            r2.append(r7)     // Catch: java.lang.Throwable -> L55
            java.lang.Class r7 = r5.getClass()     // Catch: java.lang.Throwable -> L55
            java.lang.String r7 = r7.getCanonicalName()     // Catch: java.lang.Throwable -> L55
            r2.append(r7)     // Catch: java.lang.Throwable -> L55
            java.lang.String r7 = ": "
            r2.append(r7)     // Catch: java.lang.Throwable -> L55
            java.lang.String r7 = r5.getMessage()     // Catch: java.lang.Throwable -> L55
            if (r7 == 0) goto L9c
            boolean r8 = r7.contains(r0)     // Catch: java.lang.Throwable -> L55
            if (r8 == 0) goto L9c
            r2.append(r0)     // Catch: java.lang.Throwable -> L55
            java.lang.String[] r7 = r7.split(r0)     // Catch: java.lang.Throwable -> L55
            int r8 = r7.length     // Catch: java.lang.Throwable -> L55
            r9 = r3
        L82:
            if (r9 >= r8) goto La2
            r10 = r7[r9]     // Catch: java.lang.Throwable -> L55
            r11 = r3
        L87:
            int r12 = r6 + 2
            if (r11 >= r12) goto L93
            java.lang.String r12 = "  "
            r2.append(r12)     // Catch: java.lang.Throwable -> L55
            int r11 = r11 + 1
            goto L87
        L93:
            r2.append(r10)     // Catch: java.lang.Throwable -> L55
            r2.append(r0)     // Catch: java.lang.Throwable -> L55
            int r9 = r9 + 1
            goto L82
        L9c:
            r2.append(r7)     // Catch: java.lang.Throwable -> L55
            r2.append(r0)     // Catch: java.lang.Throwable -> L55
        La2:
            r7 = r3
        La3:
            int r8 = r6 + 2
            if (r7 >= r8) goto Laf
            java.lang.String r8 = "  "
            r2.append(r8)     // Catch: java.lang.Throwable -> L55
            int r7 = r7 + 1
            goto La3
        Laf:
            java.lang.StackTraceElement[] r7 = r5.getStackTrace()     // Catch: java.lang.Throwable -> L55
            int r9 = r7.length     // Catch: java.lang.Throwable -> L55
            if (r9 <= 0) goto Lc3
            java.lang.String r9 = "at "
            r2.append(r9)     // Catch: java.lang.Throwable -> L55
            r7 = r7[r3]     // Catch: java.lang.Throwable -> L55
            r2.append(r7)     // Catch: java.lang.Throwable -> L55
            r2.append(r0)     // Catch: java.lang.Throwable -> L55
        Lc3:
            boolean r7 = r1.containsKey(r5)     // Catch: java.lang.Throwable -> L55
            if (r7 != 0) goto Ld6
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L55
            r1.put(r5, r7)     // Catch: java.lang.Throwable -> L55
            java.lang.Throwable r5 = r5.getCause()     // Catch: java.lang.Throwable -> L55
            int r6 = r6 + 1
            goto L48
        Ld6:
            java.lang.Throwable r5 = r5.getCause()     // Catch: java.lang.Throwable -> L55
            if (r5 == 0) goto L3b
            r6 = r3
        Ldd:
            if (r6 >= r8) goto Le7
            java.lang.String r7 = "  "
            r2.append(r7)     // Catch: java.lang.Throwable -> L55
            int r6 = r6 + 1
            goto Ldd
        Le7:
            java.lang.String r6 = "|-- "
            r2.append(r6)     // Catch: java.lang.Throwable -> L55
            java.lang.String r6 = "(cause not expanded again) "
            r2.append(r6)     // Catch: java.lang.Throwable -> L55
            java.lang.Class r6 = r5.getClass()     // Catch: java.lang.Throwable -> L55
            java.lang.String r6 = r6.getCanonicalName()     // Catch: java.lang.Throwable -> L55
            r2.append(r6)     // Catch: java.lang.Throwable -> L55
            java.lang.String r6 = ": "
            r2.append(r6)     // Catch: java.lang.Throwable -> L55
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L55
            r2.append(r5)     // Catch: java.lang.Throwable -> L55
            r2.append(r0)     // Catch: java.lang.Throwable -> L55
            goto L3b
        L10d:
            Bh.a$a r0 = new Bh.a$a     // Catch: java.lang.Throwable -> L55
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L55
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Throwable -> L55
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L55
            r13.f1443c = r0     // Catch: java.lang.Throwable -> L55
            goto L127
        L11d:
            java.util.List<java.lang.Throwable> r0 = r13.f1441a     // Catch: java.lang.Throwable -> L55
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L55
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> L55
            r13.f1443c = r0     // Catch: java.lang.Throwable -> L55
        L127:
            java.lang.Throwable r0 = r13.f1443c     // Catch: java.lang.Throwable -> L55
            monitor-exit(r13)
            return r0
        L12b:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L55
            throw r0
    }

    @Override // java.lang.Throwable
    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.f1442b
            return r0
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
            r1 = this;
            java.io.PrintStream r0 = java.lang.System.err
            r1.printStackTrace(r0)
            return
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(java.io.PrintStream r2) {
            r1 = this;
            Bh.a$c r0 = new Bh.a$c
            r0.<init>(r2)
            r1.b(r0)
            return
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(java.io.PrintWriter r2) {
            r1 = this;
            Bh.a$d r0 = new Bh.a$d
            r0.<init>(r2)
            r1.b(r0)
            return
    }
}
