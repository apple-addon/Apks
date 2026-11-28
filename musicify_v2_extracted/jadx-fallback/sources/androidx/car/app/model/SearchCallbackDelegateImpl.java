package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SearchCallbackDelegateImpl implements androidx.car.app.model.v {
    private final androidx.car.app.model.ISearchCallback mStubCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class SearchCallbackStub extends androidx.car.app.model.ISearchCallback.Stub {
        private final androidx.car.app.model.SearchTemplate.b mCallback;

        public SearchCallbackStub(androidx.car.app.model.SearchTemplate.b r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ java.lang.Object A(androidx.car.app.model.SearchCallbackDelegateImpl.SearchCallbackStub r0, java.lang.String r1) {
                java.lang.Object r0 = r0.lambda$onSearchSubmitted$1(r1)
                return r0
        }

        private /* synthetic */ java.lang.Object lambda$onSearchSubmitted$1(java.lang.String r1) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        private /* synthetic */ java.lang.Object lambda$onSearchTextChanged$0(java.lang.String r1) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.model.SearchCallbackDelegateImpl.SearchCallbackStub r0, java.lang.String r1) {
                java.lang.Object r0 = r0.lambda$onSearchTextChanged$0(r1)
                return r0
        }

        @Override // androidx.car.app.model.ISearchCallback
        public void onSearchSubmitted(java.lang.String r2, androidx.car.app.IOnDoneCallback r3) {
                r1 = this;
                androidx.car.app.model.w r0 = new androidx.car.app.model.w
                r0.<init>(r1, r2)
                java.lang.String r1 = "onSearchSubmitted"
                androidx.car.app.utils.RemoteUtils.b(r3, r1, r0)
                return
        }

        @Override // androidx.car.app.model.ISearchCallback
        public void onSearchTextChanged(java.lang.String r2, androidx.car.app.IOnDoneCallback r3) {
                r1 = this;
                androidx.car.app.model.x r0 = new androidx.car.app.model.x
                r0.<init>(r1, r2)
                java.lang.String r1 = "onSearchTextChanged"
                androidx.car.app.utils.RemoteUtils.b(r3, r1, r0)
                return
        }
    }

    private SearchCallbackDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mStubCallback = r0
            return
    }

    private SearchCallbackDelegateImpl(androidx.car.app.model.SearchTemplate.b r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.model.SearchCallbackDelegateImpl$SearchCallbackStub r0 = new androidx.car.app.model.SearchCallbackDelegateImpl$SearchCallbackStub
            r0.<init>(r2)
            r1.mStubCallback = r0
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.v create(androidx.car.app.model.SearchTemplate.b r1) {
            androidx.car.app.model.SearchCallbackDelegateImpl r0 = new androidx.car.app.model.SearchCallbackDelegateImpl
            r0.<init>(r1)
            return r0
    }

    public void sendSearchSubmitted(java.lang.String r1, androidx.car.app.r r2) {
            r0 = this;
            androidx.car.app.model.ISearchCallback r0 = r0.mStubCallback     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r2 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onSearchSubmitted(r1, r2)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    public void sendSearchTextChanged(java.lang.String r1, androidx.car.app.r r2) {
            r0 = this;
            androidx.car.app.model.ISearchCallback r0 = r0.mStubCallback     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r2 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onSearchTextChanged(r1, r2)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
