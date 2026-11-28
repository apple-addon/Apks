package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class T extends p245le.H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ve.l f64374b;

    public T(int r1, Ve.l r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f64374b = r2
            return
    }

    @Override // p245le.Y
    public final void a(com.google.android.gms.common.api.Status r2) {
            r1 = this;
            ke.b r0 = new ke.b
            r0.<init>(r2)
            Ve.l r1 = r1.f64374b
            r1.c(r0)
            return
    }

    @Override // p245le.Y
    public final void b(java.lang.RuntimeException r1) {
            r0 = this;
            Ve.l r0 = r0.f64374b
            r0.c(r1)
            return
    }

    @Override // p245le.Y
    public final void d(p245le.C5419y r2) throws android.os.DeadObjectException {
            r1 = this;
            r1.h(r2)     // Catch: java.lang.RuntimeException -> L4 android.os.RemoteException -> Lb android.os.DeadObjectException -> L14
            return
        L4:
            r2 = move-exception
            Ve.l r1 = r1.f64374b
            r1.c(r2)
            return
        Lb:
            r2 = move-exception
            com.google.android.gms.common.api.Status r2 = p245le.Y.e(r2)
            r1.a(r2)
            return
        L14:
            r2 = move-exception
            com.google.android.gms.common.api.Status r0 = p245le.Y.e(r2)
            r1.a(r0)
            throw r2
    }

    public abstract void h(p245le.C5419y r1) throws android.os.RemoteException;
}
