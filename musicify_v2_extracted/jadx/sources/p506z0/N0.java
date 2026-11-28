package p506z0;

import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N0<T> implements M0<T>, InterfaceC7000t0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<T> f85905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f85906b;

    public N0(InterfaceC7000t0<T> interfaceC7000t0, e eVar) {
        this.f85905a = interfaceC7000t0;
        this.f85906b = eVar;
    }

    @Override // Nj.G
    public final e getCoroutineContext() {
        return this.f85906b;
    }

    @Override // p506z0.D1
    public final T getValue() {
        return this.f85905a.getValue();
    }

    @Override // p506z0.InterfaceC7000t0
    public final void setValue(T t9) {
        this.f85905a.setValue(t9);
    }
}
