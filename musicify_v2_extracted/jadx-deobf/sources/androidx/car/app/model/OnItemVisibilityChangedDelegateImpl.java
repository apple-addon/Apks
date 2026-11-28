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
public class OnItemVisibilityChangedDelegateImpl implements InterfaceC8759r {
    private final IOnItemVisibilityChangedListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnItemVisibilityChangedListenerStub extends IOnItemVisibilityChangedListener.Stub {
        private final ItemList.InterfaceC8721b mListener;

        public OnItemVisibilityChangedListenerStub(ItemList.InterfaceC8721b interfaceC8721b) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onItemVisibilityChanged$0(int i10, int i11) throws C0005f {
            throw null;
        }

        @Override // androidx.car.app.model.IOnItemVisibilityChangedListener
        public void onItemVisibilityChanged(final int i10, final int i11, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onItemVisibilityChanged", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.s
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30353a.lambda$onItemVisibilityChanged$0(i10, i11);
                }
            });
        }
    }

    private OnItemVisibilityChangedDelegateImpl(ItemList.InterfaceC8721b interfaceC8721b) {
        this.mStub = new OnItemVisibilityChangedListenerStub(interfaceC8721b);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InterfaceC8759r create(ItemList.InterfaceC8721b interfaceC8721b) {
        return new OnItemVisibilityChangedDelegateImpl(interfaceC8721b);
    }

    public void sendItemVisibilityChanged(int i10, int i11, InterfaceC8791r interfaceC8791r) {
        try {
            IOnItemVisibilityChangedListener iOnItemVisibilityChangedListener = this.mStub;
            Objects.requireNonNull(iOnItemVisibilityChangedListener);
            iOnItemVisibilityChangedListener.onItemVisibilityChanged(i10, i11, RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private OnItemVisibilityChangedDelegateImpl() {
        this.mStub = null;
    }
}
