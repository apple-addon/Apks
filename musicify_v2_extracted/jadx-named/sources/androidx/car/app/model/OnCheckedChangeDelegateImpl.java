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
public class OnCheckedChangeDelegateImpl implements InterfaceC8751j {
    private final IOnCheckedChangeListener mStub;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnCheckedChangeListenerStub extends IOnCheckedChangeListener.Stub {
        private final Toggle.InterfaceC8741b mListener;

        public OnCheckedChangeListenerStub(Toggle.InterfaceC8741b interfaceC8741b) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onCheckedChange$0(boolean z10) throws C0005f {
            throw null;
        }

        @Override // androidx.car.app.model.IOnCheckedChangeListener
        public void onCheckedChange(final boolean z10, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onCheckedChange", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.k
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30349a.lambda$onCheckedChange$0(z10);
                }
            });
        }
    }

    private OnCheckedChangeDelegateImpl(Toggle.InterfaceC8741b interfaceC8741b) {
        this.mStub = new OnCheckedChangeListenerStub(interfaceC8741b);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InterfaceC8751j create(Toggle.InterfaceC8741b interfaceC8741b) {
        return new OnCheckedChangeDelegateImpl(interfaceC8741b);
    }

    public void sendCheckedChange(boolean z10, InterfaceC8791r interfaceC8791r) {
        try {
            IOnCheckedChangeListener iOnCheckedChangeListener = this.mStub;
            Objects.requireNonNull(iOnCheckedChangeListener);
            iOnCheckedChangeListener.onCheckedChange(z10, RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private OnCheckedChangeDelegateImpl() {
        this.mStub = null;
    }
}
