package p247Le;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import je.C19514d;
import ne.AbstractC20844g;
import ne.C20838d;
import p329Pe.C4615C;
import p750le.C20385y;

/* JADX INFO: renamed from: Le.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C3526w extends AbstractC20844g<InterfaceC3511h> {

    /* JADX INFO: renamed from: f0 */
    public final String f11858f0;

    /* JADX INFO: renamed from: g0 */
    public final C3525v f11859g0;

    public C3526w(Context context, Looper looper, C20385y c20385y, C20385y c20385y2, C20838d c20838d) {
        super(context, looper, 23, c20838d, c20385y, c20385y2);
        this.f11859g0 = new C3525v(this);
        this.f11858f0 = "locationServices";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 11717000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC3511h ? (InterfaceC3511h) iInterfaceQueryLocalInterface : new C3510g(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: u */
    public final C19514d[] mo1796u() {
        return C4615C.f15593c;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: x */
    public final Bundle mo1506x() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", this.f11858f0);
        return bundle;
    }
}
