package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f67805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p312p1.K f67806b;

    public I(android.content.Context r1, p312p1.K r2) {
            r0 = this;
            r0.<init>()
            r0.f67805a = r1
            r0.f67806b = r2
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            android.content.Context r0 = r1.f67805a
            android.content.Context r0 = r0.getApplicationContext()
            p1.K r1 = r1.f67806b
            r0.unregisterComponentCallbacks(r1)
            return
    }
}
