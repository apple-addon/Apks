package androidx.car.app.navigation.model;

import A.f;
import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.r;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class PanModeDelegateImpl implements a {
    private final IPanModeListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class PanModeListenerStub extends IPanModeListener.Stub {
        private final c mListener;

        public PanModeListenerStub(c cVar) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onPanModeChanged$0(boolean z10) throws f {
            throw null;
        }

        @Override // androidx.car.app.navigation.model.IPanModeListener
        public void onPanModeChanged(final boolean z10, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onPanModeChanged", new RemoteUtils.a() { // from class: androidx.car.app.navigation.model.b
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29929a.lambda$onPanModeChanged$0(z10);
                }
            });
        }
    }

    private PanModeDelegateImpl(c cVar) {
        this.mStub = new PanModeListenerStub(cVar);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static a create(c cVar) {
        return new PanModeDelegateImpl(cVar);
    }

    public void sendPanModeChanged(boolean z10, r rVar) {
        try {
            IPanModeListener iPanModeListener = this.mStub;
            Objects.requireNonNull(iPanModeListener);
            iPanModeListener.onPanModeChanged(z10, RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private PanModeDelegateImpl() {
        this.mStub = null;
    }
}
