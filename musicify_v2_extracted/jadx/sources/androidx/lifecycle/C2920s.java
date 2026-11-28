package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2920s implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC2922u f31589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p218k5.c f31590b;

    public C2920s(AbstractC2922u abstractC2922u, p218k5.c cVar) {
        this.f31589a = abstractC2922u;
        this.f31590b = cVar;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        if (aVar == AbstractC2922u.a.ON_START) {
            this.f31589a.d(this);
            this.f31590b.d();
        }
    }
}
