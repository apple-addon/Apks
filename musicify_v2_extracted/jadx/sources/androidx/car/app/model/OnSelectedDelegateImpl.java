package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class OnSelectedDelegateImpl implements t {
    private final IOnSelectedListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnSelectedListenerStub extends IOnSelectedListener.Stub {
        private final ItemList.c mListener;

        public OnSelectedListenerStub(ItemList.c cVar) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSelected$0(int i10) throws A.f {
            throw null;
        }

        @Override // androidx.car.app.model.IOnSelectedListener
        public void onSelected(final int i10, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onSelectedListener", new RemoteUtils.a() { // from class: androidx.car.app.model.u
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29919a.lambda$onSelected$0(i10);
                }
            });
        }
    }

    private OnSelectedDelegateImpl(ItemList.c cVar) {
        this.mStub = new OnSelectedListenerStub(cVar);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static t create(ItemList.c cVar) {
        return new OnSelectedDelegateImpl(cVar);
    }

    public void sendSelected(int i10, androidx.car.app.r rVar) {
        try {
            IOnSelectedListener iOnSelectedListener = this.mStub;
            Objects.requireNonNull(iOnSelectedListener);
            iOnSelectedListener.onSelected(i10, RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private OnSelectedDelegateImpl() {
        this.mStub = null;
    }
}
