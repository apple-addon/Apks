package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class OnContentRefreshDelegateImpl implements o {
    private final IOnContentRefreshListener mListener;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnContentRefreshListenerStub extends IOnContentRefreshListener.Stub {
        private final q mOnContentRefreshListener;

        public OnContentRefreshListenerStub(q qVar) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onContentRefreshRequested$0() throws A.f {
            throw null;
        }

        @Override // androidx.car.app.model.IOnContentRefreshListener
        public void onContentRefreshRequested(IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onClick", new RemoteUtils.a() { // from class: androidx.car.app.model.p
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29915a.lambda$onContentRefreshRequested$0();
                }
            });
        }
    }

    private OnContentRefreshDelegateImpl(q qVar) {
        this.mListener = new OnContentRefreshListenerStub(qVar);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static o create(q qVar) {
        return new OnContentRefreshDelegateImpl(qVar);
    }

    public void sendContentRefreshRequested(androidx.car.app.r rVar) {
        try {
            IOnContentRefreshListener iOnContentRefreshListener = this.mListener;
            Objects.requireNonNull(iOnContentRefreshListener);
            iOnContentRefreshListener.onContentRefreshRequested(RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private OnContentRefreshDelegateImpl() {
        this.mListener = null;
    }
}
