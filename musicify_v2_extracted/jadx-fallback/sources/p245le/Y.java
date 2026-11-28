package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64381a;

    public Y(int r1) {
            r0 = this;
            r0.<init>()
            r0.f64381a = r1
            return
    }

    public static com.google.android.gms.common.api.Status e(android.os.RemoteException r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            java.lang.String r3 = r3.getLocalizedMessage()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 0
            r2 = 19
            r0.<init>(r2, r3, r1, r1)
            return r0
    }

    public abstract void a(com.google.android.gms.common.api.Status r1);

    public abstract void b(java.lang.RuntimeException r1);

    public abstract void c(p245le.r r1, boolean r2);

    public abstract void d(p245le.C5419y r1) throws android.os.DeadObjectException;
}
