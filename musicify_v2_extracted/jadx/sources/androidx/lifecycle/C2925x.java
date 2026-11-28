package androidx.lifecycle;

import Nj.C1727u0;

/* JADX INFO: renamed from: androidx.lifecycle.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2925x extends AbstractC2923v implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2922u f31597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f31598b;

    public C2925x(AbstractC2922u abstractC2922u, p108ei.e coroutineContext) {
        kotlin.jvm.internal.l.g(coroutineContext, "coroutineContext");
        this.f31597a = abstractC2922u;
        this.f31598b = coroutineContext;
        if (abstractC2922u.b() == AbstractC2922u.b.DESTROYED) {
            C1727u0.e(coroutineContext, null);
        }
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
        return this.f31598b;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        AbstractC2922u abstractC2922u = this.f31597a;
        if (abstractC2922u.b().compareTo(AbstractC2922u.b.DESTROYED) <= 0) {
            abstractC2922u.d(this);
            C1727u0.e(this.f31598b, null);
        }
    }
}
