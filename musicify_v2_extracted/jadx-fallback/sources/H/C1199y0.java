package H;

/* JADX INFO: renamed from: H.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1199y0 extends kotlin.jvm.internal.n implements p308oi.l<V0.M, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f5907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<java.lang.Boolean> f5908b;

    public C1199y0(p308oi.a r1, boolean r2) {
            r0 = this;
            r0.f5907a = r2
            r0.f5908b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(V0.M r2) {
            r1 = this;
            V0.M r2 = (V0.M) r2
            boolean r0 = r1.f5907a
            if (r0 != 0) goto L16
            oi.a<java.lang.Boolean> r1 = r1.f5908b
            java.lang.Object r1 = r1.invoke()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L16
            r1 = 1
            goto L17
        L16:
            r1 = 0
        L17:
            r2.v0(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
