package p024b0;

/* JADX INFO: renamed from: b0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3045u extends android.database.ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p024b0.InterfaceC2996d0 f34691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f34692b;

    public C3045u(p024b0.InterfaceC2996d0 r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2, android.os.Handler r3) {
            r0 = this;
            r0.f34691a = r1
            r0.f34692b = r2
            r0.<init>(r3)
            return
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r1) {
            r0 = this;
            b0.d0 r1 = r0.f34691a
            boolean r1 = r1.a()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.t0<java.lang.Boolean> r0 = r0.f34692b
            r0.setValue(r1)
            return
    }
}
