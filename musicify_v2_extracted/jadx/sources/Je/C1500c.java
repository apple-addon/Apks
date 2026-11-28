package Je;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import p283ne.AbstractC5532g;

/* JADX INFO: renamed from: Je.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1500c extends AbstractC5532g {
    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.fido.u2f.internal.zeroparty.IU2fZeroPartyService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.fido.u2f.zeroparty.START";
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
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.u2f.internal.zeroparty.IU2fZeroPartyService");
        return iInterfaceQueryLocalInterface instanceof Y ? (Y) iInterfaceQueryLocalInterface : new Y(iBinder, "com.google.android.gms.fido.u2f.internal.zeroparty.IU2fZeroPartyService");
    }

    @Override // p283ne.AbstractC5527b
    public final Bundle x() {
        return F9.g.d("ACTION_START_SERVICE", "com.google.android.gms.fido.u2f.zeroparty.START");
    }
}
