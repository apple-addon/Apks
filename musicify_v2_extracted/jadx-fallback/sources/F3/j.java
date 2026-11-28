package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements C3.InterfaceC0989g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Tf.r<Zf.r> f3743e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zf.r f3744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.o.a f3745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3747d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f3748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3750c;

        public a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f3748a = r1
                r1 = -1
                r0.f3749b = r1
                return
        }
    }

    static {
            F3.g r0 = new F3.g
            r0.<init>()
            Tf.r r0 = Tf.s.a(r0)
            F3.j.f3743e = r0
            return
    }

    public j(F3.j.a r3) {
            r2 = this;
            r2.<init>()
            r3.getClass()
            F3.o$a r0 = new F3.o$a
            android.content.Context r1 = r3.f3748a
            r0.<init>(r1)
            r2.f3745b = r0
            Tf.r<Zf.r> r0 = F3.j.f3743e
            java.lang.Object r0 = r0.get()
            Zf.r r0 = (Zf.r) r0
            r0.getClass()
            r2.f3744a = r0
            int r0 = r3.f3749b
            r2.f3746c = r0
            boolean r3 = r3.f3750c
            r2.f3747d = r3
            return
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<android.graphics.Bitmap> b(android.net.Uri r2) {
            r1 = this;
            F3.i r0 = new F3.i
            r0.<init>(r1, r2)
            Zf.r r1 = r1.f3744a
            Zf.q r1 = r1.submit(r0)
            return r1
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<android.graphics.Bitmap> c(byte[] r2) {
            r1 = this;
            F3.h r0 = new F3.h
            r0.<init>(r1, r2)
            Zf.r r1 = r1.f3744a
            Zf.q r1 = r1.submit(r0)
            return r1
    }
}
