package p124fd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p124fd.a.C0684a f58112a = null;

    /* JADX INFO: renamed from: fd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0684a implements fd.a.e<java.lang.Object> {
        @Override // fd.a.e
        public final void a(java.lang.Object r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        T a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final fd.a.b<T> f58113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final fd.a.e<T> f58114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p448w2.d f58115c;

        public c(p448w2.d r1, fd.a.b r2, fd.a.e r3) {
                r0 = this;
                r0.<init>()
                r0.f58115c = r1
                r0.f58113a = r2
                r0.f58114b = r3
                return
        }

        public final T a() {
                r2 = this;
                w2.d r0 = r2.f58115c
                java.lang.Object r0 = r0.a()
                if (r0 != 0) goto L1e
                fd.a$b<T> r2 = r2.f58113a
                java.lang.Object r0 = r2.a()
                java.lang.String r2 = "FactoryPools"
                r1 = 2
                boolean r2 = android.util.Log.isLoggable(r2, r1)
                if (r2 == 0) goto L1e
                java.lang.Class r2 = r0.getClass()
                r2.toString()
            L1e:
                boolean r2 = r0 instanceof fd.a.d
                if (r2 == 0) goto L2c
                r2 = r0
                fd.a$d r2 = (fd.a.d) r2
                fd.d$a r2 = r2.e()
                r1 = 0
                r2.f58116a = r1
            L2c:
                return r0
        }

        public final boolean b(T r3) {
                r2 = this;
                boolean r0 = r3 instanceof fd.a.d
                if (r0 == 0) goto Le
                r0 = r3
                fd.a$d r0 = (fd.a.d) r0
                fd.d$a r0 = r0.e()
                r1 = 1
                r0.f58116a = r1
            Le:
                fd.a$e<T> r0 = r2.f58114b
                r0.a(r3)
                w2.d r2 = r2.f58115c
                boolean r2 = r2.b(r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        fd.d.a e();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e<T> {
        void a(T r1);
    }

    static {
            fd.a$a r0 = new fd.a$a
            r0.<init>()
            p124fd.a.f58112a = r0
            return
    }

    public static fd.a.c a(int r2, fd.a.b r3) {
            w2.d r0 = new w2.d
            r0.<init>(r2)
            fd.a$a r2 = p124fd.a.f58112a
            fd.a$c r1 = new fd.a$c
            r1.<init>(r0, r3, r2)
            return r1
    }
}
