package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1.P.b f64914a;

    public T(m1.P.b r1) {
            r0 = this;
            r0.f64914a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r1 = this;
            m1.P$b r1 = r1.f64914a
            z0.C0 r0 = r1.f64886g
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L17
            z0.f1 r1 = r1.f64882c
            if (r1 == 0) goto L17
            r1.w()
        L17:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
