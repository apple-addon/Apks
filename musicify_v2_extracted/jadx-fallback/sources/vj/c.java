package vj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends uj.X.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vj.b f77901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p426uj.k0 f77902b;

    public c(vj.b r1, p426uj.k0 r2) {
            r0 = this;
            r0.f77901a = r1
            r0.f77902b = r2
            r0.<init>()
            return
    }

    @Override // uj.X.b
    public final p484xj.g a(p426uj.X r2, p484xj.f r3) {
            r1 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "type"
            kotlin.jvm.internal.l.g(r3, r2)
            vj.b r2 = r1.f77901a
            uj.H r3 = r2.s(r3)
            uj.p0 r0 = p426uj.p0.INVARIANT
            uj.k0 r1 = r1.f77902b
            uj.z r1 = r1.h(r3, r0)
            uj.H r1 = r2.b(r1)
            kotlin.jvm.internal.l.d(r1)
            return r1
    }
}
