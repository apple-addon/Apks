package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AlertCallbackDelegateImpl implements b {
    private final IAlertCallback mCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class AlertCallbackStub extends IAlertCallback.Stub {
        private final InterfaceC2827a mCallback;

        public AlertCallbackStub(InterfaceC2827a interfaceC2827a) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onAlertCancelled$0(int i10) throws A.f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onAlertDismissed$1() throws A.f {
            throw null;
        }

        @Override // androidx.car.app.model.IAlertCallback
        public void onAlertCancelled(final int i10, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onCancel", new RemoteUtils.a() { // from class: androidx.car.app.model.d
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29906a.lambda$onAlertCancelled$0(i10);
                }
            });
        }

        @Override // androidx.car.app.model.IAlertCallback
        public void onAlertDismissed(IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onDismiss", new RemoteUtils.a() { // from class: androidx.car.app.model.c
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29905a.lambda$onAlertDismissed$1();
                }
            });
        }
    }

    private AlertCallbackDelegateImpl(InterfaceC2827a interfaceC2827a) {
        this.mCallback = new AlertCallbackStub(interfaceC2827a);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static b create(InterfaceC2827a interfaceC2827a) {
        return new AlertCallbackDelegateImpl(interfaceC2827a);
    }

    public void sendCancel(int i10, androidx.car.app.r rVar) {
        try {
            IAlertCallback iAlertCallback = this.mCallback;
            Objects.requireNonNull(iAlertCallback);
            iAlertCallback.onAlertCancelled(i10, RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void sendDismiss(androidx.car.app.r rVar) {
        try {
            IAlertCallback iAlertCallback = this.mCallback;
            Objects.requireNonNull(iAlertCallback);
            iAlertCallback.onAlertDismissed(RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private AlertCallbackDelegateImpl() {
        this.mCallback = null;
    }
}
