package Re;

import android.os.IBinder;
import android.os.IInterface;
import p283ne.AbstractC5527b;

/* JADX INFO: renamed from: Re.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1922h0 extends AbstractC5527b<U> {
    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.measurement.START";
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
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof U ? (U) iInterfaceQueryLocalInterface : new W(iBinder);
    }
}
