package androidx.car.app.model;

import android.annotation.SuppressLint;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class OnClickDelegateImpl implements l {
    private final boolean mIsParkedOnly;
    private final IOnClickListener mListener;

    /* JADX INFO: compiled from: MusicApp */
    public static class OnClickListenerStub extends IOnClickListener.Stub {
        private final n mOnClickListener;

        public OnClickListenerStub(n nVar) {
            this.mOnClickListener = nVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object lambda$onClick$0() throws A.f {
            this.mOnClickListener.onClick();
            return null;
        }

        @Override // androidx.car.app.model.IOnClickListener
        public void onClick(IOnDoneCallback iOnDoneCallback) {
            RemoteUtils.b(iOnDoneCallback, "onClick", new RemoteUtils.a() { // from class: androidx.car.app.model.m
                @Override // androidx.car.app.utils.RemoteUtils.a
                public final Object a() {
                    return this.f29914a.lambda$onClick$0();
                }
            });
        }
    }

    private OnClickDelegateImpl(n nVar, boolean z10) {
        this.mListener = new OnClickListenerStub(nVar);
        this.mIsParkedOnly = z10;
    }

    @SuppressLint({"ExecutorRegistration"})
    public static l create(n nVar) {
        return new OnClickDelegateImpl(nVar, nVar instanceof ParkedOnlyOnClickListener);
    }

    @Override // androidx.car.app.model.l
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    public void sendClick(androidx.car.app.r rVar) {
        try {
            IOnClickListener iOnClickListener = this.mListener;
            Objects.requireNonNull(iOnClickListener);
            iOnClickListener.onClick(RemoteUtils.a());
        } catch (RemoteException e10) {
            throw new RuntimeException(e10);
        }
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }
}
