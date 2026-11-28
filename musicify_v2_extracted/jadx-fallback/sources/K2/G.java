package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends kotlin.jvm.internal.n implements p308oi.p<K2.Z.a<java.lang.Object>, java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K2.G f9913a = null;

    static {
            K2.G r0 = new K2.G
            r1 = 2
            r0.<init>(r1)
            K2.G.f9913a = r0
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(K2.Z.a<java.lang.Object> r1, java.lang.Throwable r2) {
            r0 = this;
            K2.Z$a r1 = (K2.Z.a) r1
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.l.g(r1, r0)
            if (r2 != 0) goto L12
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "DataStore scope was cancelled before updateData could complete"
            r2.<init>(r0)
        L12:
            Nj.s r0 = r1.f9971b
            r0.t(r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
