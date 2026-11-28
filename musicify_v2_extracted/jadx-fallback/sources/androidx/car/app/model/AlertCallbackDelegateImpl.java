package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AlertCallbackDelegateImpl implements androidx.car.app.model.b {
    private final androidx.car.app.model.IAlertCallback mCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class AlertCallbackStub extends androidx.car.app.model.IAlertCallback.Stub {
        private final androidx.car.app.model.InterfaceC2827a mCallback;

        public AlertCallbackStub(androidx.car.app.model.InterfaceC2827a r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ java.lang.Object A(androidx.car.app.model.AlertCallbackDelegateImpl.AlertCallbackStub r0) {
                java.lang.Object r0 = r0.lambda$onAlertDismissed$1()
                return r0
        }

        private /* synthetic */ java.lang.Object lambda$onAlertCancelled$0(int r1) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        private /* synthetic */ java.lang.Object lambda$onAlertDismissed$1() throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.model.AlertCallbackDelegateImpl.AlertCallbackStub r0, int r1) {
                java.lang.Object r0 = r0.lambda$onAlertCancelled$0(r1)
                return r0
        }

        @Override // androidx.car.app.model.IAlertCallback
        public void onAlertCancelled(int r2, androidx.car.app.IOnDoneCallback r3) {
                r1 = this;
                androidx.car.app.model.d r0 = new androidx.car.app.model.d
                r0.<init>(r1, r2)
                java.lang.String r1 = "onCancel"
                androidx.car.app.utils.RemoteUtils.b(r3, r1, r0)
                return
        }

        @Override // androidx.car.app.model.IAlertCallback
        public void onAlertDismissed(androidx.car.app.IOnDoneCallback r2) {
                r1 = this;
                androidx.car.app.model.c r0 = new androidx.car.app.model.c
                r0.<init>(r1)
                java.lang.String r1 = "onDismiss"
                androidx.car.app.utils.RemoteUtils.b(r2, r1, r0)
                return
        }
    }

    private AlertCallbackDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mCallback = r0
            return
    }

    private AlertCallbackDelegateImpl(androidx.car.app.model.InterfaceC2827a r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.model.AlertCallbackDelegateImpl$AlertCallbackStub r0 = new androidx.car.app.model.AlertCallbackDelegateImpl$AlertCallbackStub
            r0.<init>(r2)
            r1.mCallback = r0
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.b create(androidx.car.app.model.InterfaceC2827a r1) {
            androidx.car.app.model.AlertCallbackDelegateImpl r0 = new androidx.car.app.model.AlertCallbackDelegateImpl
            r0.<init>(r1)
            return r0
    }

    public void sendCancel(int r1, androidx.car.app.r r2) {
            r0 = this;
            androidx.car.app.model.IAlertCallback r0 = r0.mCallback     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r2 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onAlertCancelled(r1, r2)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    public void sendDismiss(androidx.car.app.r r1) {
            r0 = this;
            androidx.car.app.model.IAlertCallback r0 = r0.mCallback     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r1 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onAlertDismissed(r1)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
