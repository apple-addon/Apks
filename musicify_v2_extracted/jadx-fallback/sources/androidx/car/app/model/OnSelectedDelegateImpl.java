package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class OnSelectedDelegateImpl implements androidx.car.app.model.t {
    private final androidx.car.app.model.IOnSelectedListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnSelectedListenerStub extends androidx.car.app.model.IOnSelectedListener.Stub {
        private final androidx.car.app.model.ItemList.c mListener;

        public OnSelectedListenerStub(androidx.car.app.model.ItemList.c r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private /* synthetic */ java.lang.Object lambda$onSelected$0(int r1) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.model.OnSelectedDelegateImpl.OnSelectedListenerStub r0, int r1) {
                java.lang.Object r0 = r0.lambda$onSelected$0(r1)
                return r0
        }

        @Override // androidx.car.app.model.IOnSelectedListener
        public void onSelected(int r2, androidx.car.app.IOnDoneCallback r3) {
                r1 = this;
                androidx.car.app.model.u r0 = new androidx.car.app.model.u
                r0.<init>(r1, r2)
                java.lang.String r1 = "onSelectedListener"
                androidx.car.app.utils.RemoteUtils.b(r3, r1, r0)
                return
        }
    }

    private OnSelectedDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mStub = r0
            return
    }

    private OnSelectedDelegateImpl(androidx.car.app.model.ItemList.c r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.model.OnSelectedDelegateImpl$OnSelectedListenerStub r0 = new androidx.car.app.model.OnSelectedDelegateImpl$OnSelectedListenerStub
            r0.<init>(r2)
            r1.mStub = r0
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.t create(androidx.car.app.model.ItemList.c r1) {
            androidx.car.app.model.OnSelectedDelegateImpl r0 = new androidx.car.app.model.OnSelectedDelegateImpl
            r0.<init>(r1)
            return r0
    }

    public void sendSelected(int r1, androidx.car.app.r r2) {
            r0 = this;
            androidx.car.app.model.IOnSelectedListener r0 = r0.mStub     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r2 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onSelected(r1, r2)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
