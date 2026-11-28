package p379s8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements B8.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.util.ArrayMap<B8.b, Ah.b> f75455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ih.t f75456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ih.e.b f75457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f75458d;

    /* JADX INFO: renamed from: s8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0823a extends Sh.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final B8.b f75459c;

        public C0823a(B8.b r2) {
                r1 = this;
                java.lang.String r0 = "listener"
                kotlin.jvm.internal.l.g(r2, r0)
                r0 = 1
                r1.<init>(r0)
                r1.f75459c = r2
                return
        }

        @Override // zk.b
        public final void b() {
                r0 = this;
                return
        }

        @Override // zk.b
        public final void c(java.lang.Object r2) {
                r1 = this;
                B8.a r2 = (B8.a) r2
                if (r2 == 0) goto L7
                B8.a$a r0 = r2.f965a
                goto L8
            L7:
                r0 = 0
            L8:
                java.util.Objects.toString(r0)
                if (r2 == 0) goto L12
                B8.b r1 = r1.f75459c
                r1.E(r2)
            L12:
                return
        }

        @Override // p522zh.o
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r1, r0)
                r1.getStackTrace()
                return
        }
    }

    public a() {
            r2 = this;
            r2.<init>()
            android.util.ArrayMap r0 = new android.util.ArrayMap
            r0.<init>()
            r2.f75455a = r0
            G8.v r0 = new G8.v
            r0.<init>(r2)
            zh.a r1 = p522zh.a.BUFFER
            Ih.e r0 = p522zh.c.c(r0, r1)
            zh.l r1 = p502yh.a.a()
            Ih.n r0 = r0.e(r1)
            Ih.r r0 = r0.f()
            Ih.t r1 = new Ih.t
            r1.<init>(r0)
            r2.f75456b = r1
            java.lang.String r0 = "DownloadErrorHandler"
            r2.f75458d = r0
            return
    }

    @Override // B8.e
    public final void a(java.lang.Exception r1) {
            r0 = this;
            r1.getMessage()
            p080dc.c.c(r1)
            return
    }

    public final void b(B8.a r2) {
            r1 = this;
            Ih.e$b r1 = r1.f75457c
            if (r1 == 0) goto Lf
            Eh.e r0 = r1.f7689b
            boolean r0 = r0.e()
            if (r0 != 0) goto Lf
            r1.c(r2)
        Lf:
            return
    }
}
