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
public class TabCallbackDelegateImpl implements InterfaceC8769y {
    private final ITabCallback mStubCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class TabCallbackStub extends ITabCallback.Stub {
        private final TabTemplate.InterfaceC8739b mCallback;

        public TabCallbackStub(TabTemplate.InterfaceC8739b interfaceC8739b) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onTabSelected$0(String str) throws C0005f {
            throw null;
        }

        @Override // androidx.car.app.model.ITabCallback
        public void onTabSelected(final String str, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onTabSelected", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.z
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30362a.lambda$onTabSelected$0(str);
                }
            });
        }
    }

    private TabCallbackDelegateImpl(TabTemplate.InterfaceC8739b interfaceC8739b) {
        this.mStubCallback = new TabCallbackStub(interfaceC8739b);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InterfaceC8769y create(TabTemplate.InterfaceC8739b interfaceC8739b) {
        return new TabCallbackDelegateImpl(interfaceC8739b);
    }

    public void sendTabSelected(String str, InterfaceC8791r interfaceC8791r) {
        try {
            ITabCallback iTabCallback = this.mStubCallback;
            Objects.requireNonNull(iTabCallback);
            iTabCallback.onTabSelected(str, RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private TabCallbackDelegateImpl() {
        this.mStubCallback = null;
    }
}
