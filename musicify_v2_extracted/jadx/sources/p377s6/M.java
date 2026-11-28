package p377s6;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.BinderC4772i;
import com.google.android.gms.internal.play_billing.n3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends BinderC4772i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n3 f75260f;

    public M(n3 n3Var) {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback");
        this.f75260f = n3Var;
    }

    @Override // com.google.android.gms.internal.play_billing.BinderC4772i
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        int i11 = parcel.readInt();
        BinderC4772i.A(parcel);
        this.f75260f.a(Integer.valueOf(i11));
        return true;
    }
}
