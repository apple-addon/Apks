package androidx.car.app.navigation.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.InterfaceC8791r;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;
import p000A.C0005f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class PanModeDelegateImpl implements InterfaceC8785a {
    private final IPanModeListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class PanModeListenerStub extends IPanModeListener.Stub {
        private final InterfaceC8787c mListener;

        public PanModeListenerStub(InterfaceC8787c interfaceC8787c) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onPanModeChanged$0(boolean z10) throws C0005f {
            throw null;
        }

        @Override // androidx.car.app.navigation.model.IPanModeListener
        public void onPanModeChanged(final boolean z10, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onPanModeChanged", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.navigation.model.b
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30366a.lambda$onPanModeChanged$0(z10);
                }
            });
        }
    }

    private PanModeDelegateImpl(InterfaceC8787c interfaceC8787c) {
        this.mStub = new PanModeListenerStub(interfaceC8787c);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InterfaceC8785a create(InterfaceC8787c interfaceC8787c) {
        return new PanModeDelegateImpl(interfaceC8787c);
    }

    public void sendPanModeChanged(boolean z10, InterfaceC8791r interfaceC8791r) {
        try {
            IPanModeListener iPanModeListener = this.mStub;
            Objects.requireNonNull(iPanModeListener);
            iPanModeListener.onPanModeChanged(z10, RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private PanModeDelegateImpl() {
        this.mStub = null;
    }
}
