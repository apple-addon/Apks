package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U<V> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y<V> f54037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceFutureC4801p0<? extends V> f54038b;

    public U(Y y10, InterfaceFutureC4801p0 interfaceFutureC4801p0) {
        this.f54037a = y10;
        this.f54038b = interfaceFutureC4801p0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f54037a.f54097a != this) {
            return;
        }
        InterfaceFutureC4801p0<? extends V> interfaceFutureC4801p0 = this.f54038b;
        if (AbstractC4757e0.f54096g.f(this.f54037a, this, Y.g(interfaceFutureC4801p0))) {
            Y.j(this.f54037a);
        }
    }
}
