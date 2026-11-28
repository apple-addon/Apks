package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class TabCallbackDelegateImpl implements y {
    private final ITabCallback mStubCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class TabCallbackStub extends ITabCallback.Stub {
        private final TabTemplate.b mCallback;

        public TabCallbackStub(TabTemplate.b bVar) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onTabSelected$0(String str) throws A.f {
            throw null;
        }

        @Override // androidx.car.app.model.ITabCallback
        public void onTabSelected(final String str, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onTabSelected", new RemoteUtils.a() { // from class: androidx.car.app.model.z
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29925a.lambda$onTabSelected$0(str);
                }
            });
        }
    }

    private TabCallbackDelegateImpl(TabTemplate.b bVar) {
        this.mStubCallback = new TabCallbackStub(bVar);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static y create(TabTemplate.b bVar) {
        return new TabCallbackDelegateImpl(bVar);
    }

    public void sendTabSelected(String str, androidx.car.app.r rVar) {
        try {
            ITabCallback iTabCallback = this.mStubCallback;
            Objects.requireNonNull(iTabCallback);
            iTabCallback.onTabSelected(str, RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private TabCallbackDelegateImpl() {
        this.mStubCallback = null;
    }
}
