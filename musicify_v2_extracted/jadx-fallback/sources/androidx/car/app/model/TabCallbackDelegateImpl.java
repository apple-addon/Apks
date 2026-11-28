package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class TabCallbackDelegateImpl implements androidx.car.app.model.y {
    private final androidx.car.app.model.ITabCallback mStubCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class TabCallbackStub extends androidx.car.app.model.ITabCallback.Stub {
        private final androidx.car.app.model.TabTemplate.b mCallback;

        public TabCallbackStub(androidx.car.app.model.TabTemplate.b r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private /* synthetic */ java.lang.Object lambda$onTabSelected$0(java.lang.String r1) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.model.TabCallbackDelegateImpl.TabCallbackStub r0, java.lang.String r1) {
                java.lang.Object r0 = r0.lambda$onTabSelected$0(r1)
                return r0
        }

        @Override // androidx.car.app.model.ITabCallback
        public void onTabSelected(java.lang.String r2, androidx.car.app.IOnDoneCallback r3) {
                r1 = this;
                androidx.car.app.model.z r0 = new androidx.car.app.model.z
                r0.<init>(r1, r2)
                java.lang.String r1 = "onTabSelected"
                androidx.car.app.utils.RemoteUtils.b(r3, r1, r0)
                return
        }
    }

    private TabCallbackDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mStubCallback = r0
            return
    }

    private TabCallbackDelegateImpl(androidx.car.app.model.TabTemplate.b r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.model.TabCallbackDelegateImpl$TabCallbackStub r0 = new androidx.car.app.model.TabCallbackDelegateImpl$TabCallbackStub
            r0.<init>(r2)
            r1.mStubCallback = r0
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.y create(androidx.car.app.model.TabTemplate.b r1) {
            androidx.car.app.model.TabCallbackDelegateImpl r0 = new androidx.car.app.model.TabCallbackDelegateImpl
            r0.<init>(r1)
            return r0
    }

    public void sendTabSelected(java.lang.String r1, androidx.car.app.r r2) {
            r0 = this;
            androidx.car.app.model.ITabCallback r0 = r0.mStubCallback     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r2 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onTabSelected(r1, r2)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
