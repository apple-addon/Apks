package p146ge;

import android.os.IBinder;
import android.os.IInterface;
import p038be.A;
import p206je.C5157d;
import p283ne.AbstractC5532g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends AbstractC5532g {
    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 12451000;
    }

    @Override // p283ne.AbstractC5527b
    public final IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return iInterfaceQueryLocalInterface instanceof m ? (m) iInterfaceQueryLocalInterface : new m(iBinder, "com.google.android.gms.cast.internal.ICastService");
    }

    @Override // p283ne.AbstractC5527b
    public final C5157d[] u() {
        return A.f35899e;
    }
}
