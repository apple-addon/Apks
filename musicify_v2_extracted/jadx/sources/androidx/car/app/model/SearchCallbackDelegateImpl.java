package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SearchCallbackDelegateImpl implements v {
    private final ISearchCallback mStubCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class SearchCallbackStub extends ISearchCallback.Stub {
        private final SearchTemplate.b mCallback;

        public SearchCallbackStub(SearchTemplate.b bVar) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSearchSubmitted$1(String str) throws A.f {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onSearchTextChanged$0(String str) throws A.f {
            throw null;
        }

        @Override // androidx.car.app.model.ISearchCallback
        public void onSearchSubmitted(final String str, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onSearchSubmitted", new RemoteUtils.a() { // from class: androidx.car.app.model.w
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29921a.lambda$onSearchSubmitted$1(str);
                }
            });
        }

        @Override // androidx.car.app.model.ISearchCallback
        public void onSearchTextChanged(final String str, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onSearchTextChanged", new RemoteUtils.a() { // from class: androidx.car.app.model.x
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29923a.lambda$onSearchTextChanged$0(str);
                }
            });
        }
    }

    private SearchCallbackDelegateImpl(SearchTemplate.b bVar) {
        this.mStubCallback = new SearchCallbackStub(bVar);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static v create(SearchTemplate.b bVar) {
        return new SearchCallbackDelegateImpl(bVar);
    }

    public void sendSearchSubmitted(String str, androidx.car.app.r rVar) {
        try {
            ISearchCallback iSearchCallback = this.mStubCallback;
            Objects.requireNonNull(iSearchCallback);
            iSearchCallback.onSearchSubmitted(str, RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void sendSearchTextChanged(String str, androidx.car.app.r rVar) {
        try {
            ISearchCallback iSearchCallback = this.mStubCallback;
            Objects.requireNonNull(iSearchCallback);
            iSearchCallback.onSearchTextChanged(str, RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private SearchCallbackDelegateImpl() {
        this.mStubCallback = null;
    }
}
