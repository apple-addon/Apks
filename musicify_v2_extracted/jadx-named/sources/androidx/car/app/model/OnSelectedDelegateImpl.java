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
public class OnSelectedDelegateImpl implements InterfaceC8764t {
    private final IOnSelectedListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnSelectedListenerStub extends IOnSelectedListener.Stub {
        private final ItemList.InterfaceC8722c mListener;

        public OnSelectedListenerStub(ItemList.InterfaceC8722c interfaceC8722c) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSelected$0(int i10) throws C0005f {
            throw null;
        }

        @Override // androidx.car.app.model.IOnSelectedListener
        public void onSelected(final int i10, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onSelectedListener", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.u
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30356a.lambda$onSelected$0(i10);
                }
            });
        }
    }

    private OnSelectedDelegateImpl(ItemList.InterfaceC8722c interfaceC8722c) {
        this.mStub = new OnSelectedListenerStub(interfaceC8722c);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InterfaceC8764t create(ItemList.InterfaceC8722c interfaceC8722c) {
        return new OnSelectedDelegateImpl(interfaceC8722c);
    }

    public void sendSelected(int i10, InterfaceC8791r interfaceC8791r) {
        try {
            IOnSelectedListener iOnSelectedListener = this.mStub;
            Objects.requireNonNull(iOnSelectedListener);
            iOnSelectedListener.onSelected(i10, RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private OnSelectedDelegateImpl() {
        this.mStub = null;
    }
}
