package p514z8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface f {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z8.f.a.EnumC0920a f87271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final H8.b f87272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f87273c;

        /* JADX INFO: renamed from: z8.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final enum EnumC0920a extends java.lang.Enum<z8.f.a.EnumC0920a> {
            private static final /* synthetic */ p169hi.a $ENTRIES = null;
            private static final /* synthetic */ z8.f.a.EnumC0920a[] $VALUES = null;
            public static final z8.f.a.EnumC0920a PROGRESS_EVENT = null;
            public static final z8.f.a.EnumC0920a STATE_CHANGE_EVENT = null;

            static {
                    z8.f$a$a r0 = new z8.f$a$a
                    java.lang.String r1 = "STATE_CHANGE_EVENT"
                    r2 = 0
                    r0.<init>(r1, r2)
                    z8.f.a.EnumC0920a.STATE_CHANGE_EVENT = r0
                    z8.f$a$a r1 = new z8.f$a$a
                    java.lang.String r2 = "PROGRESS_EVENT"
                    r3 = 1
                    r1.<init>(r2, r3)
                    z8.f.a.EnumC0920a.PROGRESS_EVENT = r1
                    z8.f$a$a[] r0 = new z8.f.a.EnumC0920a[]{r0, r1}
                    z8.f.a.EnumC0920a.$VALUES = r0
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    z8.f.a.EnumC0920a.$ENTRIES = r0
                    return
            }

            public EnumC0920a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            public static z8.f.a.EnumC0920a valueOf(java.lang.String r1) {
                    java.lang.Class<z8.f$a$a> r0 = z8.f.a.EnumC0920a.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    z8.f$a$a r1 = (z8.f.a.EnumC0920a) r1
                    return r1
            }

            public static z8.f.a.EnumC0920a[] values() {
                    z8.f$a$a[] r0 = z8.f.a.EnumC0920a.$VALUES
                    java.lang.Object r0 = r0.clone()
                    z8.f$a$a[] r0 = (z8.f.a.EnumC0920a[]) r0
                    return r0
            }
        }

        public a(z8.f.a.EnumC0920a r2, H8.b r3, java.lang.String r4) {
                r1 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f87271a = r2
                r1.f87272b = r3
                r1.f87273c = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends z8.f.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f87274d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f87275e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final double f87276f;

        public b(java.lang.String r5, H8.b r6, long r7, long r9) {
                r4 = this;
                double r0 = (double) r7
                r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                double r0 = r0 * r2
                double r2 = (double) r9
                double r0 = r0 / r2
                z8.f$a$a r2 = z8.f.a.EnumC0920a.PROGRESS_EVENT
                r4.<init>(r2, r6, r5)
                r4.f87274d = r7
                r4.f87275e = r9
                r4.f87276f = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<z8.f.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ z8.f.c[] $VALUES = null;
        public static final z8.f.c CANCELLED = null;
        public static final z8.f.c COMPLETED = null;
        public static final z8.f.c DOWNLOADING = null;
        public static final z8.f.c ERROR = null;
        public static final z8.f.c IDLE = null;
        public static final z8.f.c PAUSED = null;

        static {
                z8.f$c r0 = new z8.f$c
                java.lang.String r1 = "IDLE"
                r2 = 0
                r0.<init>(r1, r2)
                z8.f.c.IDLE = r0
                z8.f$c r1 = new z8.f$c
                java.lang.String r2 = "DOWNLOADING"
                r3 = 1
                r1.<init>(r2, r3)
                z8.f.c.DOWNLOADING = r1
                z8.f$c r2 = new z8.f$c
                java.lang.String r3 = "COMPLETED"
                r4 = 2
                r2.<init>(r3, r4)
                z8.f.c.COMPLETED = r2
                z8.f$c r3 = new z8.f$c
                java.lang.String r4 = "CANCELLED"
                r5 = 3
                r3.<init>(r4, r5)
                z8.f.c.CANCELLED = r3
                z8.f$c r4 = new z8.f$c
                java.lang.String r5 = "ERROR"
                r6 = 4
                r4.<init>(r5, r6)
                z8.f.c.ERROR = r4
                z8.f$c r5 = new z8.f$c
                java.lang.String r6 = "PAUSED"
                r7 = 5
                r5.<init>(r6, r7)
                z8.f.c.PAUSED = r5
                z8.f$c[] r0 = new z8.f.c[]{r0, r1, r2, r3, r4, r5}
                z8.f.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                z8.f.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static z8.f.c valueOf(java.lang.String r1) {
                java.lang.Class<z8.f$c> r0 = z8.f.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                z8.f$c r1 = (z8.f.c) r1
                return r1
        }

        public static z8.f.c[] values() {
                z8.f$c[] r0 = z8.f.c.$VALUES
                java.lang.Object r0 = r0.clone()
                z8.f$c[] r0 = (z8.f.c[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends z8.f.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final z8.f.c f87277d;

        public d(java.lang.String r2, H8.b r3, z8.f.c r4, z8.f.c r5) {
                r1 = this;
                java.lang.String r0 = "prevState"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r4 = "currentState"
                kotlin.jvm.internal.l.g(r5, r4)
                z8.f$a$a r4 = z8.f.a.EnumC0920a.STATE_CHANGE_EVENT
                r1.<init>(r4, r3, r2)
                r1.f87277d = r5
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum e extends java.lang.Enum<z8.f.e> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ z8.f.e[] $VALUES = null;
        public static final z8.f.e ARTWORK = null;
        public static final z8.f.e ASSET = null;

        static {
                z8.f$e r0 = new z8.f$e
                java.lang.String r1 = "ARTWORK"
                r2 = 0
                r0.<init>(r1, r2)
                z8.f.e.ARTWORK = r0
                z8.f$e r1 = new z8.f$e
                java.lang.String r2 = "ASSET"
                r3 = 1
                r1.<init>(r2, r3)
                z8.f.e.ASSET = r1
                z8.f$e[] r0 = new z8.f.e[]{r0, r1}
                z8.f.e.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                z8.f.e.$ENTRIES = r0
                return
        }

        public e() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static z8.f.e valueOf(java.lang.String r1) {
                java.lang.Class<z8.f$e> r0 = z8.f.e.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                z8.f$e r1 = (z8.f.e) r1
                return r1
        }

        public static z8.f.e[] values() {
                z8.f$e[] r0 = z8.f.e.$VALUES
                java.lang.Object r0 = r0.clone()
                z8.f$e[] r0 = (z8.f.e[]) r0
                return r0
        }
    }

    void a(z8.f.c r1);

    H8.b b();

    void cancel();

    long d();

    long e();

    void f();

    java.lang.String h();

    Xh.c i();

    java.lang.String id();

    void pause();

    void run();

    z8.f.c state();

    z8.f.e type();
}
