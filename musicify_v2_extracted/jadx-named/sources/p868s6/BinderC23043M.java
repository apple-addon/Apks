package p868s6;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.BinderC17442i;
import com.google.android.gms.internal.play_billing.C17471n3;

/* JADX INFO: renamed from: s6.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC23043M extends BinderC17442i {

    /* JADX INFO: renamed from: f */
    public final C17471n3 f76988f;

    public BinderC23043M(C17471n3 c17471n3) {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback");
        this.f76988f = c17471n3;
    }

    @Override // com.google.android.gms.internal.play_billing.BinderC17442i
    /* JADX INFO: renamed from: s */
    public final boolean mo22026s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        int i11 = parcel.readInt();
        BinderC17442i.m22080A(parcel);
        this.f76988f.m22122a(Integer.valueOf(i11));
        return true;
    }
}
