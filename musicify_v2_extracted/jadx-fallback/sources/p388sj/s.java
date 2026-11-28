package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sj.q.b f75775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p388sj.q f75776b;

    public s(sj.q.b r1, p388sj.q r2) {
            r0 = this;
            r0.<init>()
            r0.f75775a = r1
            r0.f75776b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            sj.q$b r0 = r1.f75775a
            java.util.LinkedHashMap r0 = r0.f75762b
            java.util.Set r0 = r0.keySet()
            sj.q r1 = r1.f75776b
            java.util.Set r1 = r1.p()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.LinkedHashSet r1 = p042bi.L.u(r0, r1)
            return r1
    }
}
