package R5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements R5.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S5.i<T> f16936a;

    public c(S5.i<T> r2) {
            r1 = this;
            java.lang.String r0 = "tracker"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f16936a = r2
            return
    }

    @Override // R5.f
    public final Qj.C1823b b(M5.C1645e r2) {
            r1 = this;
            java.lang.String r0 = "constraints"
            kotlin.jvm.internal.l.g(r2, r0)
            R5.b r2 = new R5.b
            r0 = 0
            r2.<init>(r1, r0)
            Qj.b r1 = com.apple.android.music.library3.Q0.h(r2)
            return r1
    }

    public abstract int c();

    public abstract boolean d(T r1);
}
