package Je;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import p206je.C5157d;
import p283ne.AbstractC5532g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends AbstractC5532g {
    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.fido.fido2.regular.START";
    }

    @Override // p283ne.AbstractC5527b
    public final boolean F() {
        return true;
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 13000000;
    }

    @Override // p283ne.AbstractC5527b
    public final IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
        return iInterfaceQueryLocalInterface instanceof X ? (X) iInterfaceQueryLocalInterface : new X(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    @Override // p283ne.AbstractC5527b
    public final C5157d[] u() {
        return new C5157d[]{p479xe.b.f83824b, p479xe.b.f83823a};
    }

    @Override // p283ne.AbstractC5527b
    public final Bundle x() {
        return F9.g.d("FIDO2_ACTION_START_SERVICE", "com.google.android.gms.fido.fido2.regular.START");
    }
}
