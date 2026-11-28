package Fe;

import android.os.IBinder;
import android.os.IInterface;
import p206je.C5157d;
import p283ne.AbstractC5532g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends AbstractC5532g {
    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
        return true;
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 12451000;
    }

    @Override // p283ne.AbstractC5527b
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new e(iBinder);
    }

    @Override // p283ne.AbstractC5527b
    public final C5157d[] u() {
        return b.f4399b;
    }
}
