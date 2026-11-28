package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class OnItemVisibilityChangedDelegateImpl implements androidx.car.app.model.r {
    private final androidx.car.app.model.IOnItemVisibilityChangedListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnItemVisibilityChangedListenerStub extends androidx.car.app.model.IOnItemVisibilityChangedListener.Stub {
        private final androidx.car.app.model.ItemList.b mListener;

        public OnItemVisibilityChangedListenerStub(androidx.car.app.model.ItemList.b r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private /* synthetic */ java.lang.Object lambda$onItemVisibilityChanged$0(int r1, int r2) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.model.OnItemVisibilityChangedDelegateImpl.OnItemVisibilityChangedListenerStub r0, int r1, int r2) {
                java.lang.Object r0 = r0.lambda$onItemVisibilityChanged$0(r1, r2)
                return r0
        }

        @Override // androidx.car.app.model.IOnItemVisibilityChangedListener
        public void onItemVisibilityChanged(int r2, int r3, androidx.car.app.IOnDoneCallback r4) {
                r1 = this;
                androidx.car.app.model.s r0 = new androidx.car.app.model.s
                r0.<init>(r1, r2, r3)
                java.lang.String r1 = "onItemVisibilityChanged"
                androidx.car.app.utils.RemoteUtils.b(r4, r1, r0)
                return
        }
    }

    private OnItemVisibilityChangedDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mStub = r0
            return
    }

    private OnItemVisibilityChangedDelegateImpl(androidx.car.app.model.ItemList.b r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.model.OnItemVisibilityChangedDelegateImpl$OnItemVisibilityChangedListenerStub r0 = new androidx.car.app.model.OnItemVisibilityChangedDelegateImpl$OnItemVisibilityChangedListenerStub
            r0.<init>(r2)
            r1.mStub = r0
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.r create(androidx.car.app.model.ItemList.b r1) {
            androidx.car.app.model.OnItemVisibilityChangedDelegateImpl r0 = new androidx.car.app.model.OnItemVisibilityChangedDelegateImpl
            r0.<init>(r1)
            return r0
    }

    public void sendItemVisibilityChanged(int r1, int r2, androidx.car.app.r r3) {
            r0 = this;
            androidx.car.app.model.IOnItemVisibilityChangedListener r0 = r0.mStub     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r3 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onItemVisibilityChanged(r1, r2, r3)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
