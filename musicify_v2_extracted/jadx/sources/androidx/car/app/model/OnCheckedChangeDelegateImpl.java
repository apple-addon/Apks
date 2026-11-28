package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class OnCheckedChangeDelegateImpl implements j {
    private final IOnCheckedChangeListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnCheckedChangeListenerStub extends IOnCheckedChangeListener.Stub {
        private final Toggle.b mListener;

        public OnCheckedChangeListenerStub(Toggle.b bVar) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onCheckedChange$0(boolean z10) throws A.f {
            throw null;
        }

        @Override // androidx.car.app.model.IOnCheckedChangeListener
        public void onCheckedChange(final boolean z10, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onCheckedChange", new RemoteUtils.a() { // from class: androidx.car.app.model.k
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29912a.lambda$onCheckedChange$0(z10);
                }
            });
        }
    }

    private OnCheckedChangeDelegateImpl(Toggle.b bVar) {
        this.mStub = new OnCheckedChangeListenerStub(bVar);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static j create(Toggle.b bVar) {
        return new OnCheckedChangeDelegateImpl(bVar);
    }

    public void sendCheckedChange(boolean z10, androidx.car.app.r rVar) {
        try {
            IOnCheckedChangeListener iOnCheckedChangeListener = this.mStub;
            Objects.requireNonNull(iOnCheckedChangeListener);
            iOnCheckedChangeListener.onCheckedChange(z10, RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private OnCheckedChangeDelegateImpl() {
        this.mStub = null;
    }
}
