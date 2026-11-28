package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.InterfaceC8791r;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;
import p000A.C0005f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AlertCallbackDelegateImpl implements InterfaceC8743b {
    private final IAlertCallback mCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class AlertCallbackStub extends IAlertCallback.Stub {
        private final InterfaceC8742a mCallback;

        public AlertCallbackStub(InterfaceC8742a interfaceC8742a) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onAlertCancelled$0(int i10) throws C0005f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onAlertDismissed$1() throws C0005f {
            throw null;
        }

        @Override // androidx.car.app.model.IAlertCallback
        public void onAlertCancelled(final int i10, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onCancel", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.d
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30343a.lambda$onAlertCancelled$0(i10);
                }
            });
        }

        @Override // androidx.car.app.model.IAlertCallback
        public void onAlertDismissed(IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onDismiss", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.c
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30342a.lambda$onAlertDismissed$1();
                }
            });
        }
    }

    private AlertCallbackDelegateImpl(InterfaceC8742a interfaceC8742a) {
        this.mCallback = new AlertCallbackStub(interfaceC8742a);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InterfaceC8743b create(InterfaceC8742a interfaceC8742a) {
        return new AlertCallbackDelegateImpl(interfaceC8742a);
    }

    public void sendCancel(int i10, InterfaceC8791r interfaceC8791r) {
        try {
            IAlertCallback iAlertCallback = this.mCallback;
            Objects.requireNonNull(iAlertCallback);
            iAlertCallback.onAlertCancelled(i10, RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void sendDismiss(InterfaceC8791r interfaceC8791r) {
        try {
            IAlertCallback iAlertCallback = this.mCallback;
            Objects.requireNonNull(iAlertCallback);
            iAlertCallback.onAlertDismissed(RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private AlertCallbackDelegateImpl() {
        this.mCallback = null;
    }
}
