package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class InputCallbackDelegateImpl implements androidx.car.app.model.f {
    private final androidx.car.app.model.IInputCallback mCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnInputCallbackStub extends androidx.car.app.model.IInputCallback.Stub {
        private final androidx.car.app.model.e mCallback;

        public OnInputCallbackStub(androidx.car.app.model.e r1) {
                r0 = this;
                r0.<init>()
                r0.mCallback = r1
                return
        }

        public static /* synthetic */ java.lang.Object A(androidx.car.app.model.InputCallbackDelegateImpl.OnInputCallbackStub r0, java.lang.String r1) {
                java.lang.Object r0 = r0.lambda$onInputTextChanged$1(r1)
                return r0
        }

        private /* synthetic */ java.lang.Object lambda$onInputSubmitted$0(java.lang.String r1) throws A.f {
                r0 = this;
                androidx.car.app.model.e r0 = r0.mCallback
                r0.getClass()
                r0 = 0
                return r0
        }

        private /* synthetic */ java.lang.Object lambda$onInputTextChanged$1(java.lang.String r1) throws A.f {
                r0 = this;
                androidx.car.app.model.e r0 = r0.mCallback
                r0.getClass()
                r0 = 0
                return r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.model.InputCallbackDelegateImpl.OnInputCallbackStub r0, java.lang.String r1) {
                java.lang.Object r0 = r0.lambda$onInputSubmitted$0(r1)
                return r0
        }

        @Override // androidx.car.app.model.IInputCallback
        public void onInputSubmitted(java.lang.String r2, androidx.car.app.IOnDoneCallback r3) {
                r1 = this;
                androidx.car.app.model.h r0 = new androidx.car.app.model.h
                r0.<init>(r1, r2)
                java.lang.String r1 = "onInputSubmitted"
                androidx.car.app.utils.RemoteUtils.b(r3, r1, r0)
                return
        }

        @Override // androidx.car.app.model.IInputCallback
        public void onInputTextChanged(java.lang.String r2, androidx.car.app.IOnDoneCallback r3) {
                r1 = this;
                androidx.car.app.model.g r0 = new androidx.car.app.model.g
                r0.<init>(r1, r2)
                java.lang.String r1 = "onInputTextChanged"
                androidx.car.app.utils.RemoteUtils.b(r3, r1, r0)
                return
        }
    }

    private InputCallbackDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mCallback = r0
            return
    }

    private InputCallbackDelegateImpl(androidx.car.app.model.e r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.model.InputCallbackDelegateImpl$OnInputCallbackStub r0 = new androidx.car.app.model.InputCallbackDelegateImpl$OnInputCallbackStub
            r0.<init>(r2)
            r1.mCallback = r0
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.f create(androidx.car.app.model.e r1) {
            androidx.car.app.model.InputCallbackDelegateImpl r0 = new androidx.car.app.model.InputCallbackDelegateImpl
            java.util.Objects.requireNonNull(r1)
            androidx.car.app.model.e r1 = (androidx.car.app.model.e) r1
            r0.<init>(r1)
            return r0
    }

    public void sendInputSubmitted(java.lang.String r1, androidx.car.app.r r2) {
            r0 = this;
            androidx.car.app.model.IInputCallback r0 = r0.mCallback     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r2 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onInputSubmitted(r1, r2)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    public void sendInputTextChanged(java.lang.String r1, androidx.car.app.r r2) {
            r0 = this;
            androidx.car.app.model.IInputCallback r0 = r0.mCallback     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r2 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onInputTextChanged(r1, r2)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
