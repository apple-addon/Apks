package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class PanModeDelegateImpl implements androidx.car.app.navigation.model.a {
    private final androidx.car.app.navigation.model.IPanModeListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class PanModeListenerStub extends androidx.car.app.navigation.model.IPanModeListener.Stub {
        private final androidx.car.app.navigation.model.c mListener;

        public PanModeListenerStub(androidx.car.app.navigation.model.c r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private /* synthetic */ java.lang.Object lambda$onPanModeChanged$0(boolean r1) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.navigation.model.PanModeDelegateImpl.PanModeListenerStub r0, boolean r1) {
                java.lang.Object r0 = r0.lambda$onPanModeChanged$0(r1)
                return r0
        }

        @Override // androidx.car.app.navigation.model.IPanModeListener
        public void onPanModeChanged(boolean r2, androidx.car.app.IOnDoneCallback r3) {
                r1 = this;
                androidx.car.app.navigation.model.b r0 = new androidx.car.app.navigation.model.b
                r0.<init>(r1, r2)
                java.lang.String r1 = "onPanModeChanged"
                androidx.car.app.utils.RemoteUtils.b(r3, r1, r0)
                return
        }
    }

    private PanModeDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mStub = r0
            return
    }

    private PanModeDelegateImpl(androidx.car.app.navigation.model.c r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.navigation.model.PanModeDelegateImpl$PanModeListenerStub r0 = new androidx.car.app.navigation.model.PanModeDelegateImpl$PanModeListenerStub
            r0.<init>(r2)
            r1.mStub = r0
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.navigation.model.a create(androidx.car.app.navigation.model.c r1) {
            androidx.car.app.navigation.model.PanModeDelegateImpl r0 = new androidx.car.app.navigation.model.PanModeDelegateImpl
            r0.<init>(r1)
            return r0
    }

    public void sendPanModeChanged(boolean r1, androidx.car.app.r r2) {
            r0 = this;
            androidx.car.app.navigation.model.IPanModeListener r0 = r0.mStub     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r2 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onPanModeChanged(r1, r2)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
