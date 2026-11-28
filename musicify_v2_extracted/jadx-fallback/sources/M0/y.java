package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M0.y f11956b;

    public y() {
            r2 = this;
            M0.g r0 = M0.n.j()
            long r0 = r0.g()
            r2.<init>(r0)
            return
    }

    public y(long r1) {
            r0 = this;
            r0.<init>()
            r0.f11955a = r1
            return
    }

    public abstract void a(M0.y r1);

    public abstract M0.y b();

    public M0.y c(long r1) {
            r0 = this;
            M0.y r0 = r0.b()
            r0.f11955a = r1
            return r0
    }
}
