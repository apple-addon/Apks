package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class OnClickDelegateImpl implements androidx.car.app.model.l {
    private final boolean mIsParkedOnly;
    private final androidx.car.app.model.IOnClickListener mListener;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnClickListenerStub extends androidx.car.app.model.IOnClickListener.Stub {
        private final androidx.car.app.model.n mOnClickListener;

        public OnClickListenerStub(androidx.car.app.model.n r1) {
                r0 = this;
                r0.<init>()
                r0.mOnClickListener = r1
                return
        }

        private /* synthetic */ java.lang.Object lambda$onClick$0() throws A.f {
                r0 = this;
                androidx.car.app.model.n r0 = r0.mOnClickListener
                r0.onClick()
                r0 = 0
                return r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.model.OnClickDelegateImpl.OnClickListenerStub r0) {
                java.lang.Object r0 = r0.lambda$onClick$0()
                return r0
        }

        @Override // androidx.car.app.model.IOnClickListener
        public void onClick(androidx.car.app.IOnDoneCallback r2) {
                r1 = this;
                androidx.car.app.model.m r0 = new androidx.car.app.model.m
                r0.<init>(r1)
                java.lang.String r1 = "onClick"
                androidx.car.app.utils.RemoteUtils.b(r2, r1, r0)
                return
        }
    }

    private OnClickDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mListener = r0
            r0 = 0
            r1.mIsParkedOnly = r0
            return
    }

    private OnClickDelegateImpl(androidx.car.app.model.n r2, boolean r3) {
            r1 = this;
            r1.<init>()
            androidx.car.app.model.OnClickDelegateImpl$OnClickListenerStub r0 = new androidx.car.app.model.OnClickDelegateImpl$OnClickListenerStub
            r0.<init>(r2)
            r1.mListener = r0
            r1.mIsParkedOnly = r3
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.l create(androidx.car.app.model.n r2) {
            androidx.car.app.model.OnClickDelegateImpl r0 = new androidx.car.app.model.OnClickDelegateImpl
            boolean r1 = r2 instanceof androidx.car.app.model.ParkedOnlyOnClickListener
            r0.<init>(r2, r1)
            return r0
    }

    @Override // androidx.car.app.model.l
    public boolean isParkedOnly() {
            r0 = this;
            boolean r0 = r0.mIsParkedOnly
            return r0
    }

    public void sendClick(androidx.car.app.r r1) {
            r0 = this;
            androidx.car.app.model.IOnClickListener r0 = r0.mListener     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r1 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onClick(r1)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
