package R0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.n implements p308oi.l<R0.d, R0.k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U5.G f16305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p233l0.g1 f16306b;

    public i(U5.G r1, p233l0.g1 r2) {
            r0 = this;
            r0.f16305a = r1
            r0.f16306b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final R0.k invoke(R0.d r2) {
            r1 = this;
            R0.d r2 = (R0.d) r2
            U5.G r0 = r1.f16305a
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L13
            l0.g1 r1 = r1.f16306b
            return r1
        L13:
            r1 = 0
            return r1
    }
}
