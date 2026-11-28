package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f31494a;

    public S(V v9) {
        this.f31494a = v9;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        if (aVar == AbstractC2922u.a.ON_CREATE) {
            c10.getLifecycle().d(this);
            this.f31494a.b();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
