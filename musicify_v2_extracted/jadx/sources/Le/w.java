package Le;

import Pe.C;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p206je.C5157d;
import p245le.C5419y;
import p283ne.AbstractC5532g;
import p283ne.C5529d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class w extends AbstractC5532g<h> {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final String f11722f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final v f11723g0;

    public w(Context context, Looper looper, C5419y c5419y, C5419y c5419y2, C5529d c5529d) {
        super(context, looper, 23, c5529d, c5419y, c5419y2);
        this.f11723g0 = new v(this);
        this.f11722f0 = "locationServices";
    }

    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 11717000;
    }

    @Override // p283ne.AbstractC5527b
    public final IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof h ? (h) iInterfaceQueryLocalInterface : new g(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // p283ne.AbstractC5527b
    public final C5157d[] u() {
        return C.f15402c;
    }

    @Override // p283ne.AbstractC5527b
    public final Bundle x() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", this.f11722f0);
        return bundle;
    }
}
