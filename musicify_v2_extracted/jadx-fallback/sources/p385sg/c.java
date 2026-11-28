package p385sg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p385sg.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.c.a f75691c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pg.a<p385sg.a> f75692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<p385sg.a> f75693b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p385sg.e {
        @Override // p385sg.e
        public final java.io.File a() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p385sg.e
        public final yg.F.a b() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p385sg.e
        public final java.io.File c() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p385sg.e
        public final java.io.File d() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p385sg.e
        public final java.io.File e() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p385sg.e
        public final java.io.File f() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p385sg.e
        public final java.io.File g() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    static {
            sg.c$a r0 = new sg.c$a
            r0.<init>()
            p385sg.c.f75691c = r0
            return
    }

    public c(Pg.a<p385sg.a> r3) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            r2.f75693b = r0
            r2.f75692a = r3
            J4.U r0 = new J4.U
            r0.<init>(r2)
            pg.t r3 = (p326pg.t) r3
            r3.a(r0)
            return
    }

    @Override // p385sg.a
    public final p385sg.e a(java.lang.String r1) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<sg.a> r0 = r0.f75693b
            java.lang.Object r0 = r0.get()
            sg.a r0 = (p385sg.a) r0
            if (r0 != 0) goto Ld
            sg.c$a r0 = p385sg.c.f75691c
            return r0
        Ld:
            sg.e r0 = r0.a(r1)
            return r0
    }

    @Override // p385sg.a
    public final boolean b() {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<sg.a> r0 = r0.f75693b
            java.lang.Object r0 = r0.get()
            sg.a r0 = (p385sg.a) r0
            if (r0 == 0) goto L12
            boolean r0 = r0.b()
            if (r0 == 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // p385sg.a
    public final void c(java.lang.String r3, long r4, p501yg.B r6) {
            r2 = this;
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 2
            android.util.Log.isLoggable(r0, r1)
            sg.b r0 = new sg.b
            r0.<init>(r3, r4, r6)
            Pg.a<sg.a> r2 = r2.f75692a
            pg.t r2 = (p326pg.t) r2
            r2.a(r0)
            return
    }

    @Override // p385sg.a
    public final boolean d(java.lang.String r1) {
            r0 = this;
            java.util.concurrent.atomic.AtomicReference<sg.a> r0 = r0.f75693b
            java.lang.Object r0 = r0.get()
            sg.a r0 = (p385sg.a) r0
            if (r0 == 0) goto L12
            boolean r0 = r0.d(r1)
            if (r0 == 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }
}
