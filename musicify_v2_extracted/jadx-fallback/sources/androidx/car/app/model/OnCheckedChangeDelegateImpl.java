package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class OnCheckedChangeDelegateImpl implements androidx.car.app.model.j {
    private final androidx.car.app.model.IOnCheckedChangeListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnCheckedChangeListenerStub extends androidx.car.app.model.IOnCheckedChangeListener.Stub {
        private final androidx.car.app.model.Toggle.b mListener;

        public OnCheckedChangeListenerStub(androidx.car.app.model.Toggle.b r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private /* synthetic */ java.lang.Object lambda$onCheckedChange$0(boolean r1) throws A.f {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static /* synthetic */ java.lang.Object s(androidx.car.app.model.OnCheckedChangeDelegateImpl.OnCheckedChangeListenerStub r0, boolean r1) {
                java.lang.Object r0 = r0.lambda$onCheckedChange$0(r1)
                return r0
        }

        @Override // androidx.car.app.model.IOnCheckedChangeListener
        public void onCheckedChange(boolean r2, androidx.car.app.IOnDoneCallback r3) {
                r1 = this;
                androidx.car.app.model.k r0 = new androidx.car.app.model.k
                r0.<init>(r1, r2)
                java.lang.String r1 = "onCheckedChange"
                androidx.car.app.utils.RemoteUtils.b(r3, r1, r0)
                return
        }
    }

    private OnCheckedChangeDelegateImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mStub = r0
            return
    }

    private OnCheckedChangeDelegateImpl(androidx.car.app.model.Toggle.b r2) {
            r1 = this;
            r1.<init>()
            androidx.car.app.model.OnCheckedChangeDelegateImpl$OnCheckedChangeListenerStub r0 = new androidx.car.app.model.OnCheckedChangeDelegateImpl$OnCheckedChangeListenerStub
            r0.<init>(r2)
            r1.mStub = r0
            return
    }

    @android.annotation.SuppressLint({"ExecutorRegistration"})
    public static androidx.car.app.model.j create(androidx.car.app.model.Toggle.b r1) {
            androidx.car.app.model.OnCheckedChangeDelegateImpl r0 = new androidx.car.app.model.OnCheckedChangeDelegateImpl
            r0.<init>(r1)
            return r0
    }

    public void sendCheckedChange(boolean r1, androidx.car.app.r r2) {
            r0 = this;
            androidx.car.app.model.IOnCheckedChangeListener r0 = r0.mStub     // Catch: android.os.RemoteException -> Ld
            java.util.Objects.requireNonNull(r0)     // Catch: android.os.RemoteException -> Ld
            androidx.car.app.IOnDoneCallback r2 = androidx.car.app.utils.RemoteUtils.a()     // Catch: android.os.RemoteException -> Ld
            r0.onCheckedChange(r1, r2)     // Catch: android.os.RemoteException -> Ld
            return
        Ld:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }
}
