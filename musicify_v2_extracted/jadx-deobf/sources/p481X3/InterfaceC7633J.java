package p481X3;

import android.view.Surface;
import java.util.List;
import p047C3.C0498L;
import p533Zf.EnumC8288h;
import p987z3.C25721W;
import p987z3.C25739r;

/* JADX INFO: renamed from: X3.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7633J {

    /* JADX INFO: renamed from: X3.J$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo10135a(long j10);

        /* JADX INFO: renamed from: b */
        void mo10136b();
    }

    /* JADX INFO: renamed from: X3.J$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: a */
        public final C25739r f25920a;

        public c(Exception exc, C25739r c25739r) {
            super(exc);
            this.f25920a = c25739r;
        }
    }

    /* JADX INFO: renamed from: b */
    void mo10112b();

    /* JADX INFO: renamed from: c */
    Surface mo10113c();

    /* JADX INFO: renamed from: e */
    void mo10114e(long j10);

    /* JADX INFO: renamed from: f */
    void mo10115f();

    /* JADX INFO: renamed from: g */
    void mo10116g(List<Object> list);

    /* JADX INFO: renamed from: h */
    boolean mo10117h(boolean z10);

    /* JADX INFO: renamed from: i */
    void mo10118i();

    boolean isEnded();

    boolean isInitialized();

    /* JADX INFO: renamed from: j */
    void mo10119j(float f10);

    /* JADX INFO: renamed from: k */
    void mo10120k(C25739r c25739r, long j10, int i10, List list);

    /* JADX INFO: renamed from: l */
    void mo10121l();

    /* JADX INFO: renamed from: m */
    void mo10122m();

    /* JADX INFO: renamed from: n */
    void mo10123n(int i10);

    /* JADX INFO: renamed from: o */
    void mo10124o();

    /* JADX INFO: renamed from: p */
    void mo10125p(Surface surface, C0498L c0498l);

    /* JADX INFO: renamed from: q */
    void mo10126q(boolean z10);

    /* JADX INFO: renamed from: r */
    boolean mo10127r(long j10, C7642i.a aVar);

    void release();

    void render(long j10, long j11) throws c;

    /* JADX INFO: renamed from: s */
    void mo10128s(C7641h c7641h, EnumC8288h enumC8288h);

    /* JADX INFO: renamed from: t */
    void mo10129t(InterfaceC7647n interfaceC7647n);

    /* JADX INFO: renamed from: u */
    boolean mo10130u(C25739r c25739r) throws c;

    /* JADX INFO: renamed from: v */
    void mo10131v(boolean z10);

    /* JADX INFO: renamed from: X3.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final C26059a f25919a = new C26059a();

        /* JADX INFO: renamed from: X3.J$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C26059a implements a {
        }

        /* JADX INFO: renamed from: a */
        default void mo10132a() {
        }

        /* JADX INFO: renamed from: b */
        default void mo10133b() {
        }

        /* JADX INFO: renamed from: d */
        default void mo10134d() {
        }

        default void onVideoSizeChanged(C25721W c25721w) {
        }
    }
}
