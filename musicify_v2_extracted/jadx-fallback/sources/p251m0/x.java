package p251m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p251m0.q f64811a;

    public x(p251m0.q r1) {
            r0 = this;
            r0.<init>()
            r0.f64811a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            U0.d r1 = (U0.d) r1
            m0.q r0 = r0.f64811a
            if (r1 == 0) goto L10
            h0.q r0 = r0.f64745f
            r0.b()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            return r0
        L10:
            h0.q r0 = r0.f64745f
            r0.a()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
