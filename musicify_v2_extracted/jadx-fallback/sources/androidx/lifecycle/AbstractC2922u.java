package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2922u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Di.s f31592a;

    /* JADX INFO: renamed from: androidx.lifecycle.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<androidx.lifecycle.AbstractC2922u.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ androidx.lifecycle.AbstractC2922u.a[] $VALUES = null;
        public static final androidx.lifecycle.AbstractC2922u.a.C0367a Companion = null;
        public static final androidx.lifecycle.AbstractC2922u.a ON_ANY = null;
        public static final androidx.lifecycle.AbstractC2922u.a ON_CREATE = null;
        public static final androidx.lifecycle.AbstractC2922u.a ON_DESTROY = null;
        public static final androidx.lifecycle.AbstractC2922u.a ON_PAUSE = null;
        public static final androidx.lifecycle.AbstractC2922u.a ON_RESUME = null;
        public static final androidx.lifecycle.AbstractC2922u.a ON_START = null;
        public static final androidx.lifecycle.AbstractC2922u.a ON_STOP = null;

        /* JADX INFO: renamed from: androidx.lifecycle.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0367a {

            /* JADX INFO: renamed from: androidx.lifecycle.u$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final /* synthetic */ class C0368a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f31593a = null;

                static {
                        androidx.lifecycle.u$b[] r0 = androidx.lifecycle.AbstractC2922u.b.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.CREATED     // Catch: java.lang.NoSuchFieldError -> L10
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                        r2 = 1
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                    L10:
                        androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.STARTED     // Catch: java.lang.NoSuchFieldError -> L19
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                        r2 = 2
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                    L19:
                        androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.RESUMED     // Catch: java.lang.NoSuchFieldError -> L22
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                        r2 = 3
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                    L22:
                        androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED     // Catch: java.lang.NoSuchFieldError -> L2b
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                        r2 = 4
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                    L2b:
                        androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED     // Catch: java.lang.NoSuchFieldError -> L34
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                        r2 = 5
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                    L34:
                        androidx.lifecycle.AbstractC2922u.a.C0367a.C0368a.f31593a = r0
                        return
                }
            }

            public static androidx.lifecycle.AbstractC2922u.a a(androidx.lifecycle.AbstractC2922u.b r1) {
                    java.lang.String r0 = "state"
                    kotlin.jvm.internal.l.g(r1, r0)
                    int[] r0 = androidx.lifecycle.AbstractC2922u.a.C0367a.C0368a.f31593a
                    int r1 = r1.ordinal()
                    r1 = r0[r1]
                    r0 = 1
                    if (r1 == r0) goto L1e
                    r0 = 2
                    if (r1 == r0) goto L1b
                    r0 = 3
                    if (r1 == r0) goto L18
                    r1 = 0
                    return r1
                L18:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_PAUSE
                    return r1
                L1b:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
                    return r1
                L1e:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
                    return r1
            }

            public static androidx.lifecycle.AbstractC2922u.a b(androidx.lifecycle.AbstractC2922u.b r1) {
                    java.lang.String r0 = "state"
                    kotlin.jvm.internal.l.g(r1, r0)
                    int[] r0 = androidx.lifecycle.AbstractC2922u.a.C0367a.C0368a.f31593a
                    int r1 = r1.ordinal()
                    r1 = r0[r1]
                    r0 = 1
                    if (r1 == r0) goto L1e
                    r0 = 2
                    if (r1 == r0) goto L1b
                    r0 = 5
                    if (r1 == r0) goto L18
                    r1 = 0
                    return r1
                L18:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
                    return r1
                L1b:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME
                    return r1
                L1e:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_START
                    return r1
            }

            public static androidx.lifecycle.AbstractC2922u.a c(androidx.lifecycle.AbstractC2922u.b r1) {
                    java.lang.String r0 = "state"
                    kotlin.jvm.internal.l.g(r1, r0)
                    int[] r0 = androidx.lifecycle.AbstractC2922u.a.C0367a.C0368a.f31593a
                    int r1 = r1.ordinal()
                    r1 = r0[r1]
                    r0 = 1
                    if (r1 == r0) goto L1e
                    r0 = 2
                    if (r1 == r0) goto L1b
                    r0 = 3
                    if (r1 == r0) goto L18
                    r1 = 0
                    return r1
                L18:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME
                    return r1
                L1b:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_START
                    return r1
                L1e:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
                    return r1
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.u$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f31594a = null;

            static {
                    androidx.lifecycle.u$a[] r0 = androidx.lifecycle.AbstractC2922u.a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_STOP     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_START     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_PAUSE     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY     // Catch: java.lang.NoSuchFieldError -> L3d
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                    r2 = 6
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
                L3d:
                    androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_ANY     // Catch: java.lang.NoSuchFieldError -> L46
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                    r2 = 7
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
                L46:
                    androidx.lifecycle.AbstractC2922u.a.b.f31594a = r0
                    return
            }
        }

        static {
                androidx.lifecycle.u$a r0 = new androidx.lifecycle.u$a
                java.lang.String r1 = "ON_CREATE"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.lifecycle.AbstractC2922u.a.ON_CREATE = r0
                androidx.lifecycle.u$a r1 = new androidx.lifecycle.u$a
                java.lang.String r2 = "ON_START"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.lifecycle.AbstractC2922u.a.ON_START = r1
                androidx.lifecycle.u$a r2 = new androidx.lifecycle.u$a
                java.lang.String r3 = "ON_RESUME"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.lifecycle.AbstractC2922u.a.ON_RESUME = r2
                androidx.lifecycle.u$a r3 = new androidx.lifecycle.u$a
                java.lang.String r4 = "ON_PAUSE"
                r5 = 3
                r3.<init>(r4, r5)
                androidx.lifecycle.AbstractC2922u.a.ON_PAUSE = r3
                androidx.lifecycle.u$a r4 = new androidx.lifecycle.u$a
                java.lang.String r5 = "ON_STOP"
                r6 = 4
                r4.<init>(r5, r6)
                androidx.lifecycle.AbstractC2922u.a.ON_STOP = r4
                androidx.lifecycle.u$a r5 = new androidx.lifecycle.u$a
                java.lang.String r6 = "ON_DESTROY"
                r7 = 5
                r5.<init>(r6, r7)
                androidx.lifecycle.AbstractC2922u.a.ON_DESTROY = r5
                androidx.lifecycle.u$a r6 = new androidx.lifecycle.u$a
                java.lang.String r7 = "ON_ANY"
                r8 = 6
                r6.<init>(r7, r8)
                androidx.lifecycle.AbstractC2922u.a.ON_ANY = r6
                androidx.lifecycle.u$a[] r0 = new androidx.lifecycle.AbstractC2922u.a[]{r0, r1, r2, r3, r4, r5, r6}
                androidx.lifecycle.AbstractC2922u.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                androidx.lifecycle.AbstractC2922u.a.$ENTRIES = r0
                androidx.lifecycle.u$a$a r0 = new androidx.lifecycle.u$a$a
                r0.<init>()
                androidx.lifecycle.AbstractC2922u.a.Companion = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static androidx.lifecycle.AbstractC2922u.a valueOf(java.lang.String r1) {
                java.lang.Class<androidx.lifecycle.u$a> r0 = androidx.lifecycle.AbstractC2922u.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.lifecycle.u$a r1 = (androidx.lifecycle.AbstractC2922u.a) r1
                return r1
        }

        public static androidx.lifecycle.AbstractC2922u.a[] values() {
                androidx.lifecycle.u$a[] r0 = androidx.lifecycle.AbstractC2922u.a.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.lifecycle.u$a[] r0 = (androidx.lifecycle.AbstractC2922u.a[]) r0
                return r0
        }

        public final androidx.lifecycle.AbstractC2922u.b a() {
                r2 = this;
                int[] r0 = androidx.lifecycle.AbstractC2922u.a.b.f31594a
                int r1 = r2.ordinal()
                r0 = r0[r1]
                switch(r0) {
                    case 1: goto L31;
                    case 2: goto L31;
                    case 3: goto L2e;
                    case 4: goto L2e;
                    case 5: goto L2b;
                    case 6: goto L28;
                    case 7: goto L11;
                    default: goto Lb;
                }
            Lb:
                ai.n r2 = new ai.n
                r2.<init>()
                throw r2
            L11:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r2)
                java.lang.String r2 = " has no target state"
                r1.append(r2)
                java.lang.String r2 = r1.toString()
                r0.<init>(r2)
                throw r0
            L28:
                androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
                return r2
            L2b:
                androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.RESUMED
                return r2
            L2e:
                androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.STARTED
                return r2
            L31:
                androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.CREATED
                return r2
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<androidx.lifecycle.AbstractC2922u.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ androidx.lifecycle.AbstractC2922u.b[] $VALUES = null;
        public static final androidx.lifecycle.AbstractC2922u.b CREATED = null;
        public static final androidx.lifecycle.AbstractC2922u.b DESTROYED = null;
        public static final androidx.lifecycle.AbstractC2922u.b INITIALIZED = null;
        public static final androidx.lifecycle.AbstractC2922u.b RESUMED = null;
        public static final androidx.lifecycle.AbstractC2922u.b STARTED = null;

        static {
                androidx.lifecycle.u$b r0 = new androidx.lifecycle.u$b
                java.lang.String r1 = "DESTROYED"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.lifecycle.AbstractC2922u.b.DESTROYED = r0
                androidx.lifecycle.u$b r1 = new androidx.lifecycle.u$b
                java.lang.String r2 = "INITIALIZED"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.lifecycle.AbstractC2922u.b.INITIALIZED = r1
                androidx.lifecycle.u$b r2 = new androidx.lifecycle.u$b
                java.lang.String r3 = "CREATED"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.lifecycle.AbstractC2922u.b.CREATED = r2
                androidx.lifecycle.u$b r3 = new androidx.lifecycle.u$b
                java.lang.String r4 = "STARTED"
                r5 = 3
                r3.<init>(r4, r5)
                androidx.lifecycle.AbstractC2922u.b.STARTED = r3
                androidx.lifecycle.u$b r4 = new androidx.lifecycle.u$b
                java.lang.String r5 = "RESUMED"
                r6 = 4
                r4.<init>(r5, r6)
                androidx.lifecycle.AbstractC2922u.b.RESUMED = r4
                androidx.lifecycle.u$b[] r0 = new androidx.lifecycle.AbstractC2922u.b[]{r0, r1, r2, r3, r4}
                androidx.lifecycle.AbstractC2922u.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                androidx.lifecycle.AbstractC2922u.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static androidx.lifecycle.AbstractC2922u.b valueOf(java.lang.String r1) {
                java.lang.Class<androidx.lifecycle.u$b> r0 = androidx.lifecycle.AbstractC2922u.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.lifecycle.u$b r1 = (androidx.lifecycle.AbstractC2922u.b) r1
                return r1
        }

        public static androidx.lifecycle.AbstractC2922u.b[] values() {
                androidx.lifecycle.u$b[] r0 = androidx.lifecycle.AbstractC2922u.b.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.lifecycle.u$b[] r0 = (androidx.lifecycle.AbstractC2922u.b[]) r0
                return r0
        }

        public final boolean a(androidx.lifecycle.AbstractC2922u.b r2) {
                r1 = this;
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r2, r0)
                int r1 = r1.compareTo(r2)
                if (r1 < 0) goto Ld
                r1 = 1
                return r1
            Ld:
                r1 = 0
                return r1
        }
    }

    public AbstractC2922u() {
            r1 = this;
            r1.<init>()
            Di.s r0 = new Di.s
            r0.<init>()
            r1.f31592a = r0
            return
    }

    public abstract void a(androidx.lifecycle.B r1);

    public abstract androidx.lifecycle.AbstractC2922u.b b();

    public Qj.l0 c() {
            r2 = this;
            androidx.lifecycle.u$b r0 = r2.b()
            Qj.y0 r0 = Qj.z0.a(r0)
            androidx.lifecycle.t r1 = new androidx.lifecycle.t
            r1.<init>(r0)
            r2.a(r1)
            Qj.l0 r2 = com.apple.android.music.library3.Q0.f(r0)
            return r2
    }

    public abstract void d(androidx.lifecycle.B r1);
}
