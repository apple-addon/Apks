package p371Re;

import android.os.IBinder;
import android.os.IInterface;
import ne.AbstractC20834b;

/* JADX INFO: renamed from: Re.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5285h0 extends AbstractC20834b<InterfaceC5212U> {
    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 12451000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final /* synthetic */ IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC5212U ? (InterfaceC5212U) iInterfaceQueryLocalInterface : new C5222W(iBinder);
    }
}
