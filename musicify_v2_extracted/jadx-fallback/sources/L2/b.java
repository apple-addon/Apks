package L2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<T> implements K2.InterfaceC1575c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.n f11379a;

    public b(p308oi.l<? super K2.C1574b, ? extends T> r2) {
            r1 = this;
            java.lang.String r0 = "produceNewData"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            kotlin.jvm.internal.n r2 = (kotlin.jvm.internal.n) r2
            r1.f11379a = r2
            return
    }

    @Override // K2.InterfaceC1575c
    public final java.lang.Object a(K2.C1574b r1) throws java.io.IOException {
            r0 = this;
            kotlin.jvm.internal.n r0 = r0.f11379a
            java.lang.Object r0 = r0.invoke(r1)
            return r0
    }
}
