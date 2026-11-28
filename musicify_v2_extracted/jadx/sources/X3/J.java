package X3;

import C3.L;
import android.view.Surface;
import java.util.List;
import p509z3.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface J {

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(long j10);

        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.r f25575a;

        public c(Exception exc, p509z3.r rVar) {
            super(exc);
            this.f25575a = rVar;
        }
    }

    void b();

    Surface c();

    void e(long j10);

    void f();

    void g(List<Object> list);

    boolean h(boolean z10);

    void i();

    boolean isEnded();

    boolean isInitialized();

    void j(float f10);

    void k(p509z3.r rVar, long j10, int i10, List list);

    void l();

    void m();

    void n(int i10);

    void o();

    void p(Surface surface, L l);

    void q(boolean z10);

    boolean r(long j10, C2715i.a aVar);

    void release();

    void render(long j10, long j11) throws c;

    void s(C2714h c2714h, Zf.h hVar);

    void t(n nVar);

    boolean u(p509z3.r rVar) throws c;

    void v(boolean z10);

    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0269a f25574a = new C0269a();

        /* JADX INFO: renamed from: X3.J$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0269a implements a {
        }

        default void a() {
        }

        default void b() {
        }

        default void d() {
        }

        default void onVideoSizeChanged(W w) {
        }
    }
}
