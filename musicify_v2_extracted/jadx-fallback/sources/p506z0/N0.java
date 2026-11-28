package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N0<T> implements p506z0.M0<T>, p506z0.InterfaceC7000t0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<T> f85905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f85906b;

    public N0(p506z0.InterfaceC7000t0<T> r1, p108ei.e r2) {
            r0 = this;
            r0.<init>()
            r0.f85905a = r1
            r0.f85906b = r2
            return
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
            r0 = this;
            ei.e r0 = r0.f85906b
            return r0
    }

    @Override // p506z0.D1
    public final T getValue() {
            r0 = this;
            z0.t0<T> r0 = r0.f85905a
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    @Override // p506z0.InterfaceC7000t0
    public final void setValue(T r1) {
            r0 = this;
            z0.t0<T> r0 = r0.f85905a
            r0.setValue(r1)
            return
    }
}
