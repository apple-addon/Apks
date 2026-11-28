package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T implements A, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SavedStateHandle f31498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31499c;

    public T(SavedStateHandle savedStateHandle, String str) {
        this.f31497a = str;
        this.f31498b = savedStateHandle;
    }

    public final void a(AbstractC2922u lifecycle, p218k5.c registry) {
        kotlin.jvm.internal.l.g(registry, "registry");
        kotlin.jvm.internal.l.g(lifecycle, "lifecycle");
        if (this.f31499c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f31499c = true;
        lifecycle.a(this);
        registry.c(this.f31497a, this.f31498b.f31496b.f74677e);
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        if (aVar == AbstractC2922u.a.ON_DESTROY) {
            this.f31499c = false;
            c10.getLifecycle().d(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
