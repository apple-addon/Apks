package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T2 implements J4.C1373a3.g, androidx.car.app.utils.RemoteUtils.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8279b;

    public /* synthetic */ T2(J4.C1373a3 r1, J4.C1394f r2) {
            r0 = this;
            r0.<init>()
            r0.f8278a = r1
            r0.f8279b = r2
            return
    }

    public /* synthetic */ T2(androidx.car.app.IOnDoneCallback r1, java.lang.Exception r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f8278a = r1
            r0.f8279b = r2
            return
    }

    @Override // androidx.car.app.utils.RemoteUtils.b
    public java.lang.Object call() {
            r2 = this;
            java.lang.Object r0 = r2.f8278a
            androidx.car.app.IOnDoneCallback r0 = (androidx.car.app.IOnDoneCallback) r0
            java.lang.Object r2 = r2.f8279b
            java.lang.Exception r2 = (java.lang.Exception) r2
            androidx.car.app.FailureResponse r1 = new androidx.car.app.FailureResponse     // Catch: A.f -> L15
            r1.<init>(r2)     // Catch: A.f -> L15
            A.a r2 = new A.a     // Catch: A.f -> L15
            r2.<init>(r1)     // Catch: A.f -> L15
            r0.onFailure(r2)     // Catch: A.f -> L15
        L15:
            r2 = 0
            return r2
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r1 = r0.f8278a
            J4.a3 r1 = (J4.C1373a3) r1
            J4.G2 r1 = r1.f8389f
            J4.n4 r1 = r1.f8095t
            java.lang.Object r0 = r0.f8279b
            J4.f r0 = (J4.C1394f) r0
            r0.h(r1)
            return
    }
}
