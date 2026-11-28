package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface J {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final X3.J.a.C0269a f25574a = null;

        /* JADX INFO: renamed from: X3.J$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0269a implements X3.J.a {
        }

        static {
                X3.J$a$a r0 = new X3.J$a$a
                r0.<init>()
                X3.J.a.f25574a = r0
                return
        }

        default void a() {
                r0 = this;
                return
        }

        default void b() {
                r0 = this;
                return
        }

        default void d() {
                r0 = this;
                return
        }

        default void onVideoSizeChanged(p509z3.W r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(long r1);

        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends java.lang.Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.r f25575a;

        public c(java.lang.Exception r1, p509z3.r r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f25575a = r2
                return
        }
    }

    void b();

    android.view.Surface c();

    void e(long r1);

    void f();

    void g(java.util.List<java.lang.Object> r1);

    boolean h(boolean r1);

    void i();

    boolean isEnded();

    boolean isInitialized();

    void j(float r1);

    void k(p509z3.r r1, long r2, int r4, java.util.List r5);

    void l();

    void m();

    void n(int r1);

    void o();

    void p(android.view.Surface r1, C3.L r2);

    void q(boolean r1);

    boolean r(long r1, X3.C2715i.a r3);

    void release();

    void render(long r1, long r3) throws X3.J.c;

    void s(X3.C2714h r1, Zf.h r2);

    void t(X3.n r1);

    boolean u(p509z3.r r1) throws X3.J.c;

    void v(boolean r1);
}
