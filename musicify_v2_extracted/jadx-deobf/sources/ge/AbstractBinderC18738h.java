package ge;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.BinderC16555I;
import com.google.android.gms.internal.cast.C16717c0;

/* JADX INFO: renamed from: ge.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC18738h extends BinderC16555I implements InterfaceC18739i {
    public AbstractBinderC18738h() {
        super("com.google.android.gms.cast.internal.IBundleCallback");
    }

    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) C16717c0.m20494a(parcel, Bundle.CREATOR);
        C16717c0.m20497d(parcel);
        mo24859j3(bundle);
        return true;
    }
}
