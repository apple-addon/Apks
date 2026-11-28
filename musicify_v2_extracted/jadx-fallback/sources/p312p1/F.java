package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f67790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p312p1.H f67791b;

    public F(android.content.Context r1, p312p1.H r2) {
            r0 = this;
            r0.<init>()
            r0.f67790a = r1
            r0.f67791b = r2
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            android.content.Context r0 = r1.f67790a
            android.content.Context r0 = r0.getApplicationContext()
            p1.H r1 = r1.f67791b
            r0.unregisterComponentCallbacks(r1)
            return
    }
}
