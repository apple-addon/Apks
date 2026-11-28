package Ei;

/* JADX INFO: renamed from: Ei.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1083p extends Ei.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ei.q0 f3441a;

    public AbstractC1083p(Ei.q0 r2) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f3441a = r2
            return
    }

    @Override // Ei.r
    public final Ei.q0 a() {
            r0 = this;
            Ei.q0 r0 = r0.f3441a
            return r0
    }

    @Override // Ei.r
    public final java.lang.String b() {
            r0 = this;
            Ei.q0 r0 = r0.f3441a
            java.lang.String r0 = r0.s()
            return r0
    }

    @Override // Ei.r
    public final Ei.r d() {
            r0 = this;
            Ei.q0 r0 = r0.f3441a
            Ei.q0 r0 = r0.u()
            Ei.r r0 = Ei.C1084q.g(r0)
            return r0
    }
}
