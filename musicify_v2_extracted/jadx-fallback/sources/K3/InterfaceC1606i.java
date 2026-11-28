package K3;

/* JADX INFO: renamed from: K3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1606i {

    /* JADX INFO: renamed from: K3.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.lang.Exception {
    }

    /* JADX INFO: renamed from: K3.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.r f10351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.C7043f f10352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.media.AudioDeviceInfo f10353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f10354d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f10355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f10356f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f10357g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f10358h;

        /* JADX INFO: renamed from: K3.i$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p509z3.r f10359a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p509z3.C7043f f10360b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public android.media.AudioDeviceInfo f10361c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f10362d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f10363e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f10364f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f10365g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f10366h;

            public a(p509z3.r r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f10359a = r1
                    z3.f r1 = p509z3.C7043f.f86736i
                    r0.f10360b = r1
                    r1 = 0
                    r0.f10363e = r1
                    r1 = -1
                    r0.f10364f = r1
                    r0.f10366h = r1
                    return
            }
        }

        public b(K3.InterfaceC1606i.b.a r2) {
                r1 = this;
                r1.<init>()
                z3.r r0 = r2.f10359a
                r1.f10351a = r0
                z3.f r0 = r2.f10360b
                r1.f10352b = r0
                android.media.AudioDeviceInfo r0 = r2.f10361c
                r1.f10353c = r0
                boolean r0 = r2.f10362d
                r1.f10354d = r0
                int r0 = r2.f10363e
                r1.f10355e = r0
                int r0 = r2.f10364f
                r1.f10356f = r0
                boolean r0 = r2.f10365g
                r1.f10357g = r0
                int r2 = r2.f10366h
                r1.f10358h = r2
                return
        }
    }

    /* JADX INFO: renamed from: K3.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f10367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10370d;

        /* JADX INFO: renamed from: K3.i$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f10371a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f10372b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f10373c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f10374d;

            public a() {
                    r1 = this;
                    r1.<init>()
                    r0 = 0
                    r1.f10374d = r0
                    return
            }

            public final K3.InterfaceC1606i.c a() {
                    r1 = this;
                    boolean r0 = r1.f10371a
                    if (r0 != 0) goto L15
                    boolean r0 = r1.f10372b
                    if (r0 != 0) goto Ld
                    boolean r0 = r1.f10373c
                    if (r0 != 0) goto Ld
                    goto L15
                Ld:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r0 = "Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false"
                    r1.<init>(r0)
                    throw r1
                L15:
                    K3.i$c r0 = new K3.i$c
                    r0.<init>(r1)
                    return r0
            }
        }

        static {
                K3.i$c$a r0 = new K3.i$c$a
                r0.<init>()
                r0.a()
                return
        }

        public c(K3.InterfaceC1606i.c.a r2) {
                r1 = this;
                r1.<init>()
                boolean r0 = r2.f10371a
                r1.f10367a = r0
                boolean r0 = r2.f10372b
                r1.f10368b = r0
                boolean r0 = r2.f10373c
                r1.f10369c = r0
                int r2 = r2.f10374d
                r1.f10370d = r2
                return
        }
    }

    /* JADX INFO: renamed from: K3.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends java.lang.Exception {
    }

    /* JADX INFO: renamed from: K3.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        void a();
    }

    /* JADX INFO: renamed from: K3.i$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10377c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f10378d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f10379e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f10380f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final p509z3.C7043f f10381g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f10382h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f10383i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f10384j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f10385k;

        /* JADX INFO: renamed from: K3.i$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f10386a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f10387b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f10388c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f10389d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f10390e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f10391f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public p509z3.C7043f f10392g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f10393h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public int f10394i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public boolean f10395j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public boolean f10396k;
        }

        public f(K3.InterfaceC1606i.f.a r2) {
                r1 = this;
                r1.<init>()
                int r0 = r2.f10386a
                r1.f10375a = r0
                int r0 = r2.f10387b
                r1.f10376b = r0
                int r0 = r2.f10388c
                r1.f10377c = r0
                boolean r0 = r2.f10389d
                r1.f10378d = r0
                boolean r0 = r2.f10390e
                r1.f10379e = r0
                int r0 = r2.f10391f
                r1.f10380f = r0
                z3.f r0 = r2.f10392g
                r1.f10381g = r0
                int r0 = r2.f10393h
                r1.f10382h = r0
                int r0 = r2.f10394i
                r1.f10383i = r0
                boolean r0 = r2.f10395j
                r1.f10384j = r0
                boolean r2 = r2.f10396k
                r1.f10385k = r2
                return
        }

        public final K3.InterfaceC1606i.f.a a() {
                r2 = this;
                K3.i$f$a r0 = new K3.i$f$a
                r0.<init>()
                int r1 = r2.f10375a
                r0.f10386a = r1
                int r1 = r2.f10376b
                r0.f10387b = r1
                int r1 = r2.f10377c
                r0.f10388c = r1
                boolean r1 = r2.f10378d
                r0.f10389d = r1
                boolean r1 = r2.f10379e
                r0.f10390e = r1
                int r1 = r2.f10380f
                r0.f10391f = r1
                z3.f r1 = r2.f10381g
                r0.f10392g = r1
                int r1 = r2.f10382h
                r0.f10393h = r1
                int r1 = r2.f10383i
                r0.f10394i = r1
                boolean r1 = r2.f10384j
                r0.f10395j = r1
                boolean r2 = r2.f10385k
                r0.f10396k = r2
                return r0
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L56
            L3:
                if (r3 == 0) goto L58
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<K3.i$f> r1 = K3.InterfaceC1606i.f.class
                if (r1 == r0) goto Le
                goto L58
            Le:
                K3.i$f r3 = (K3.InterfaceC1606i.f) r3
                int r0 = r2.f10375a
                int r1 = r3.f10375a
                if (r0 != r1) goto L58
                int r0 = r2.f10376b
                int r1 = r3.f10376b
                if (r0 != r1) goto L58
                int r0 = r2.f10377c
                int r1 = r3.f10377c
                if (r0 != r1) goto L58
                boolean r0 = r2.f10378d
                boolean r1 = r3.f10378d
                if (r0 != r1) goto L58
                boolean r0 = r2.f10379e
                boolean r1 = r3.f10379e
                if (r0 != r1) goto L58
                int r0 = r2.f10380f
                int r1 = r3.f10380f
                if (r0 != r1) goto L58
                int r0 = r2.f10382h
                int r1 = r3.f10382h
                if (r0 != r1) goto L58
                int r0 = r2.f10383i
                int r1 = r3.f10383i
                if (r0 != r1) goto L58
                boolean r0 = r2.f10384j
                boolean r1 = r3.f10384j
                if (r0 != r1) goto L58
                boolean r0 = r2.f10385k
                boolean r1 = r3.f10385k
                if (r0 != r1) goto L58
                z3.f r2 = r2.f10381g
                z3.f r3 = r3.f10381g
                boolean r2 = r2.equals(r3)
                if (r2 == 0) goto L58
            L56:
                r2 = 1
                return r2
            L58:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r12 = this;
                int r0 = r12.f10375a
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                int r0 = r12.f10376b
                java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                int r0 = r12.f10377c
                java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                boolean r0 = r12.f10378d
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
                boolean r0 = r12.f10379e
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
                int r0 = r12.f10380f
                java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
                int r0 = r12.f10382h
                java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
                int r0 = r12.f10383i
                java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
                boolean r0 = r12.f10385k
                java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
                boolean r0 = r12.f10384j
                java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
                z3.f r7 = r12.f10381g
                java.lang.Object[] r12 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
                int r12 = java.util.Objects.hash(r12)
                return r12
        }
    }

    K3.InterfaceC1606i.c a(K3.InterfaceC1606i.b r1);

    void b(K3.K r1);

    K3.C1620x c(K3.InterfaceC1606i.f r1) throws K3.InterfaceC1606i.d;

    K3.InterfaceC1606i.f d(K3.InterfaceC1606i.b r1) throws K3.InterfaceC1606i.a;

    default void e(C3.Q r1) {
            r0 = this;
            return
    }

    void release();
}
