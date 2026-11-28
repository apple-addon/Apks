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
public class SearchCallbackDelegateImpl implements InterfaceC8766v {
    private final ISearchCallback mStubCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class SearchCallbackStub extends ISearchCallback.Stub {
        private final SearchTemplate.InterfaceC8735b mCallback;

        public SearchCallbackStub(SearchTemplate.InterfaceC8735b interfaceC8735b) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSearchSubmitted$1(String str) throws C0005f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSearchTextChanged$0(String str) throws C0005f {
            throw null;
        }

        @Override // androidx.car.app.model.ISearchCallback
        public void onSearchSubmitted(final String str, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onSearchSubmitted", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.w
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30358a.lambda$onSearchSubmitted$1(str);
                }
            });
        }

        @Override // androidx.car.app.model.ISearchCallback
        public void onSearchTextChanged(final String str, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onSearchTextChanged", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.x
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30360a.lambda$onSearchTextChanged$0(str);
                }
            });
        }
    }

    private SearchCallbackDelegateImpl(SearchTemplate.InterfaceC8735b interfaceC8735b) {
        this.mStubCallback = new SearchCallbackStub(interfaceC8735b);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InterfaceC8766v create(SearchTemplate.InterfaceC8735b interfaceC8735b) {
        return new SearchCallbackDelegateImpl(interfaceC8735b);
    }

    public void sendSearchSubmitted(String str, InterfaceC8791r interfaceC8791r) {
        try {
            ISearchCallback iSearchCallback = this.mStubCallback;
            Objects.requireNonNull(iSearchCallback);
            iSearchCallback.onSearchSubmitted(str, RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void sendSearchTextChanged(String str, InterfaceC8791r interfaceC8791r) {
        try {
            ISearchCallback iSearchCallback = this.mStubCallback;
            Objects.requireNonNull(iSearchCallback);
            iSearchCallback.onSearchTextChanged(str, RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private SearchCallbackDelegateImpl() {
        this.mStubCallback = null;
    }
}
