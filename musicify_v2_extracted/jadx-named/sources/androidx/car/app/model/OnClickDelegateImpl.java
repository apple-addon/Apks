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
public class OnClickDelegateImpl implements InterfaceC8753l {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnClickListenerStub extends IOnClickListener.Stub {
        private final InterfaceC8755n mOnClickListener;

        public OnClickListenerStub(InterfaceC8755n interfaceC8755n) {
            this.mOnClickListener = interfaceC8755n;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onClick$0() throws C0005f {
            this.mOnClickListener.onClick();
            return null;
        }

        @Override // androidx.car.app.model.IOnClickListener
        public void onClick(IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.m11427b(iOnDoneCallback, "onClick", new RemoteUtils.InterfaceC8797a() { // from class: androidx.car.app.model.m
                @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8797a
                /* JADX INFO: renamed from: a */
                public final Object mo3986a() {
                    return this.f30351a.lambda$onClick$0();
                }
            });
        }
    }

    private OnClickDelegateImpl(InterfaceC8755n interfaceC8755n, boolean z10) {
        this.mListener = new OnClickListenerStub(interfaceC8755n);
        this.mIsParkedOnly = z10;
    }

    @SuppressLint({"ExecutorRegistration"})
    public static InterfaceC8753l create(InterfaceC8755n interfaceC8755n) {
        return new OnClickDelegateImpl(interfaceC8755n, interfaceC8755n instanceof ParkedOnlyOnClickListener);
    }

    @Override // androidx.car.app.model.InterfaceC8753l
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(InterfaceC8791r interfaceC8791r) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(RemoteUtils.m11426a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
