package Ei;

/* JADX INFO: renamed from: Ei.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1083p extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f3441a;

    public AbstractC1083p(q0 delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f3441a = delegate;
    }

    @Override // Ei.r
    public final q0 a() {
        return this.f3441a;
    }

    @Override // Ei.r
    public final String b() {
        return this.f3441a.s();
    }

    @Override // Ei.r
    public final r d() {
        return C1084q.g(this.f3441a.u());
    }
}
