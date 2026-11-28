package p330Pf;

import android.app.PendingIntent;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import p118F9.C1357c;
import p309Of.BinderC4500h;
import p309Of.C4495c;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Pf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BinderC4643a extends Binder implements IInterface {
    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i10, parcel, parcel2, i11)) {
            return true;
        }
        AbstractBinderC4648f abstractBinderC4648f = (AbstractBinderC4648f) this;
        if (i10 != 2) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        int i12 = C4644b.f15623a;
        Bundle bundle = (Bundle) (parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel));
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(C1357c.m2282a(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
        BinderC4500h binderC4500h = (BinderC4500h) abstractBinderC4648f;
        C4658p c4658p = binderC4500h.f15250h.f15252a;
        if (c4658p != null) {
            C7202l c7202l = binderC4500h.f15249g;
            synchronized (c4658p.f15642f) {
                c4658p.f15641e.remove(c7202l);
            }
            synchronized (c4658p.f15642f) {
                try {
                    if (c4658p.f15647k.get() <= 0 || c4658p.f15647k.decrementAndGet() <= 0) {
                        c4658p.m6916a().post(new C4653k(c4658p));
                    } else {
                        c4658p.f15638b.m6914a("Leaving the connection open for other ongoing calls.", new Object[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        binderC4500h.f15248f.m6914a("onGetLaunchReviewFlowInfo", new Object[0]);
        binderC4500h.f15249g.m9688d(new C4495c((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
