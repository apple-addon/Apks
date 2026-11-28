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
public class OnContentRefreshDelegateImpl implements InterfaceC8756o {
    private final IOnContentRefreshListener mListener;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnContentRefreshListenerStub extends IOnContentRefreshListener.Stub {
        private final InterfaceC8758q mOnContentRefreshListener;

        public OnContentRefreshListenerStub(InterfaceC8758q interfaceC8758q) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onContentRefreshRequested$0() throws C0005f {
            throw null;
        }

        @Override // androidx.car.app.model.IOnContentRefreshListener
        public void onContentRefreshRequested(IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onClick", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.p
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30352a.lambda$onContentRefreshRequested$0();
                }
            });
        }
    }

    private OnContentRefreshDelegateImpl(InterfaceC8758q interfaceC8758q) {
        this.mListener = new OnContentRefreshListenerStub(interfaceC8758q);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InterfaceC8756o create(InterfaceC8758q interfaceC8758q) {
        return new OnContentRefreshDelegateImpl(interfaceC8758q);
    }

    public void sendContentRefreshRequested(InterfaceC8791r interfaceC8791r) {
        try {
            IOnContentRefreshListener iOnContentRefreshListener = this.mListener;
            Objects.requireNonNull(iOnContentRefreshListener);
            iOnContentRefreshListener.onContentRefreshRequested(RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private OnContentRefreshDelegateImpl() {
        this.mListener = null;
    }
}
