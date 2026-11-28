package androidx.car.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class CarContext$1 extends androidx.car.app.IOnRequestPermissionsListener.Stub {
    final /* synthetic */ androidx.car.app.p this$0;
    final /* synthetic */ java.util.concurrent.Executor val$executor;
    final /* synthetic */ androidx.lifecycle.AbstractC2922u val$lifecycle;
    final /* synthetic */ androidx.car.app.s val$listener;

    public CarContext$1(androidx.car.app.p r1, androidx.lifecycle.AbstractC2922u r2, java.util.concurrent.Executor r3, androidx.car.app.s r4) {
            r0 = this;
            r0.this$0 = r1
            r0.val$lifecycle = r2
            r0.val$executor = r3
            r0.<init>()
            return
    }

    private static /* synthetic */ void lambda$onRequestPermissionsResult$0(androidx.car.app.s r0, java.util.List r1, java.util.List r2) {
            r0.a()
            return
    }

    public static /* synthetic */ void s(java.util.List r1, java.util.List r2) {
            r0 = 0
            lambda$onRequestPermissionsResult$0(r0, r1, r2)
            return
    }

    @Override // androidx.car.app.IOnRequestPermissionsListener
    public void onRequestPermissionsResult(java.lang.String[] r3, java.lang.String[] r4) {
            r2 = this;
            androidx.lifecycle.u r0 = r2.val$lifecycle
            androidx.lifecycle.u$b r0 = r0.b()
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.CREATED
            boolean r0 = r0.a(r1)
            if (r0 == 0) goto L20
            java.util.List r3 = java.util.Arrays.asList(r3)
            java.util.List r4 = java.util.Arrays.asList(r4)
            java.util.concurrent.Executor r2 = r2.val$executor
            androidx.car.app.o r0 = new androidx.car.app.o
            r0.<init>(r3, r4)
            r2.execute(r0)
        L20:
            return
    }
}
