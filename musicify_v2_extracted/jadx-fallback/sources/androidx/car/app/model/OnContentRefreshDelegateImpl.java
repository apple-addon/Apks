package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class OnContentRefreshDelegateImpl implements androidx.car.app.model.o {
    private final androidx.car.app.model.IOnContentRefreshListener mListener;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnContentRefreshListenerStub extends androidx.car.app.model.IOnContentRefreshListener.Stub {
        private final androidx.car.app.model.q mOnContentRefreshListener;

        public OnContentRefreshListenerStub(androidx.car.app.model.q r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private /* synthetic */ java.lang.Object lambda$onContentRefreshRequested$0() throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.model.OnContentRefreshDelegateImpl.OnContentRefreshListenerStub r0) {
                java.lang.Object r0 = r0.lambda$onContentRefreshRequested$0()
                return r0
        }

        @Override // androidx.car.app.model.IOnContentRefreshListener
        public void onContentRefreshRequested(androidx.car.app.IOnDoneCallback r2) {
                r1 = this;
                androidx.car.app.model.p r0 = new androidx.car.app.model.p
                r0.<init>(r1)
                java.lang.String r1 = "onClick"
                androidx.car.app.utils.RemoteUtils.b(r2, r1, r0)
                return
        }
    }

    private OnContentRefreshDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mListener = r0
            return
    }

    private OnContentRefreshDelegateImpl(androidx.car.app.model.q r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.model.OnContentRefreshDelegateImpl$OnContentRefreshListenerStub r0 = new androidx.car.app.model.OnContentRefreshDelegateImpl$OnContentRefreshListenerStub
            r0.<init>(r2)
            r1.mListener = r0
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.o create(androidx.car.app.model.q r1) {
            androidx.car.app.model.OnContentRefreshDelegateImpl r0 = new androidx.car.app.model.OnContentRefreshDelegateImpl
            r0.<init>(r1)
            return r0
    }

    public void sendContentRefreshRequested(androidx.car.app.r r1) {
            r0 = this;
            androidx.car.app.model.IOnContentRefreshListener r0 = r0.mListener     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r1 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onContentRefreshRequested(r1)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
