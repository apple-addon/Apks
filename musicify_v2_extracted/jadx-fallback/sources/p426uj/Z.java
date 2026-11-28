package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z extends p426uj.a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<p426uj.Y, p426uj.d0> f77032c;

    public Z(java.util.Map r1) {
            r0 = this;
            r0.f77032c = r1
            r0.<init>()
            return
    }

    @Override // p426uj.g0
    public final boolean a() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p426uj.g0
    public final boolean e() {
            r0 = this;
            java.util.Map<uj.Y, uj.d0> r0 = r0.f77032c
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // p426uj.a0
    public final p426uj.d0 g(p426uj.Y r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<uj.Y, uj.d0> r1 = r1.f77032c
            java.lang.Object r1 = r1.get(r2)
            uj.d0 r1 = (p426uj.d0) r1
            return r1
    }
}
