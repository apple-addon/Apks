package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class InputCallbackDelegateImpl implements f {
    private final IInputCallback mCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnInputCallbackStub extends IInputCallback.Stub {
        private final e mCallback;

        public OnInputCallbackStub(e eVar) {
            this.mCallback = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onInputSubmitted$0(String str) throws A.f {
            this.mCallback.getClass();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onInputTextChanged$1(String str) throws A.f {
            this.mCallback.getClass();
            return null;
        }

        @Override // androidx.car.app.model.IInputCallback
        public void onInputSubmitted(final String str, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onInputSubmitted", new RemoteUtils.a() { // from class: androidx.car.app.model.h
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29910a.lambda$onInputSubmitted$0(str);
                }
            });
        }

        @Override // androidx.car.app.model.IInputCallback
        public void onInputTextChanged(final String str, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onInputTextChanged", new RemoteUtils.a() { // from class: androidx.car.app.model.g
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29908a.lambda$onInputTextChanged$1(str);
                }
            });
        }
    }

    private InputCallbackDelegateImpl(e eVar) {
        this.mCallback = new OnInputCallbackStub(eVar);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static f create(e eVar) {
        Objects.requireNonNull(eVar);
        return new InputCallbackDelegateImpl(eVar);
    }

    public void sendInputSubmitted(String str, androidx.car.app.r rVar) {
        try {
            IInputCallback iInputCallback = this.mCallback;
            Objects.requireNonNull(iInputCallback);
            iInputCallback.onInputSubmitted(str, RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void sendInputTextChanged(String str, androidx.car.app.r rVar) {
        try {
            IInputCallback iInputCallback = this.mCallback;
            Objects.requireNonNull(iInputCallback);
            iInputCallback.onInputTextChanged(str, RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private InputCallbackDelegateImpl() {
        this.mCallback = null;
    }
}
