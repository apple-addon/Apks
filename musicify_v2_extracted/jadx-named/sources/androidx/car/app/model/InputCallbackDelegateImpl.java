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
public class InputCallbackDelegateImpl implements InterfaceC8747f {
    private final IInputCallback mCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnInputCallbackStub extends IInputCallback.Stub {
        private final InterfaceC8746e mCallback;

        public OnInputCallbackStub(InterfaceC8746e interfaceC8746e) {
            this.mCallback = interfaceC8746e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onInputSubmitted$0(String str) throws C0005f {
            this.mCallback.getClass();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onInputTextChanged$1(String str) throws C0005f {
            this.mCallback.getClass();
            return null;
        }

        @Override // androidx.car.app.model.IInputCallback
        public void onInputSubmitted(final String str, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onInputSubmitted", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.h
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30347a.lambda$onInputSubmitted$0(str);
                }
            });
        }

        @Override // androidx.car.app.model.IInputCallback
        public void onInputTextChanged(final String str, IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onInputTextChanged", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.g
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30345a.lambda$onInputTextChanged$1(str);
                }
            });
        }
    }

    private InputCallbackDelegateImpl(InterfaceC8746e interfaceC8746e) {
        this.mCallback = new OnInputCallbackStub(interfaceC8746e);
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InterfaceC8747f create(InterfaceC8746e interfaceC8746e) {
        Objects.requireNonNull(interfaceC8746e);
        return new InputCallbackDelegateImpl(interfaceC8746e);
    }

    public void sendInputSubmitted(String str, InterfaceC8791r interfaceC8791r) {
        try {
            IInputCallback iInputCallback = this.mCallback;
            Objects.requireNonNull(iInputCallback);
            iInputCallback.onInputSubmitted(str, RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void sendInputTextChanged(String str, InterfaceC8791r interfaceC8791r) {
        try {
            IInputCallback iInputCallback = this.mCallback;
            Objects.requireNonNull(iInputCallback);
            iInputCallback.onInputTextChanged(str, RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private InputCallbackDelegateImpl() {
        this.mCallback = null;
    }
}
