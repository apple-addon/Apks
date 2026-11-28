package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25147a = null;

        static {
                Bi.p[] r0 = Bi.p.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Bi.p r1 = Bi.p.BOOLEAN     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Bi.p r1 = Bi.p.CHAR     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Bi.p r1 = Bi.p.BYTE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Bi.p r1 = Bi.p.SHORT     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Bi.p r1 = Bi.p.INT     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                Bi.p r1 = Bi.p.FLOAT     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                Bi.p r1 = Bi.p.LONG     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                Bi.p r1 = Bi.p.DOUBLE     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                Wi.r.a.f25147a = r0
                return
        }
    }

    static {
            return
    }

    public static Wi.q a(java.lang.String r8) {
            java.lang.String r0 = "representation"
            kotlin.jvm.internal.l.g(r8, r0)
            r0 = 0
            char r1 = r8.charAt(r0)
            lj.c[] r2 = p249lj.c.values()
            int r3 = r2.length
            r4 = r0
        L10:
            r5 = 0
            if (r4 >= r3) goto L23
            r6 = r2[r4]
            java.lang.String r7 = r6.n()
            char r7 = r7.charAt(r0)
            if (r7 != r1) goto L20
            goto L24
        L20:
            int r4 = r4 + 1
            goto L10
        L23:
            r6 = r5
        L24:
            if (r6 == 0) goto L2c
            Wi.q$c r8 = new Wi.q$c
            r8.<init>(r6)
            return r8
        L2c:
            r0 = 86
            if (r1 == r0) goto L64
            r0 = 1
            r2 = 91
            java.lang.String r3 = "substring(...)"
            if (r1 == r2) goto L53
            r2 = 76
            if (r1 != r2) goto L41
            r1 = 59
            boolean r1 = Gj.A.I(r8, r1)
        L41:
            Wi.q$b r1 = new Wi.q$b
            int r2 = r8.length()
            int r2 = r2 - r0
            java.lang.String r8 = r8.substring(r0, r2)
            kotlin.jvm.internal.l.f(r8, r3)
            r1.<init>(r8)
            return r1
        L53:
            Wi.q$a r1 = new Wi.q$a
            java.lang.String r8 = r8.substring(r0)
            kotlin.jvm.internal.l.f(r8, r3)
            Wi.q r8 = a(r8)
            r1.<init>(r8)
            return r1
        L64:
            Wi.q$c r8 = new Wi.q$c
            r8.<init>(r5)
            return r8
    }

    public static java.lang.String b(Wi.q r2) {
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof Wi.q.a
            if (r0 == 0) goto L20
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            Wi.q$a r2 = (Wi.q.a) r2
            Wi.q r2 = r2.f25144i
            java.lang.String r2 = b(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L20:
            boolean r0 = r2 instanceof Wi.q.c
            if (r0 == 0) goto L35
            Wi.q$c r2 = (Wi.q.c) r2
            lj.c r2 = r2.f25146i
            if (r2 == 0) goto L32
            java.lang.String r2 = r2.n()
            if (r2 != 0) goto L31
            goto L32
        L31:
            return r2
        L32:
            java.lang.String r2 = "V"
            return r2
        L35:
            boolean r0 = r2 instanceof Wi.q.b
            if (r0 == 0) goto L4b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "L"
            r0.<init>(r1)
            Wi.q$b r2 = (Wi.q.b) r2
            java.lang.String r2 = r2.f25145i
            r1 = 59
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
        L4b:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }
}
