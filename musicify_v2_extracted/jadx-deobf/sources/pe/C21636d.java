package pe;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.apple.android.music.playback.C13449BR;
import je.C19514d;
import ke.AbstractC19926g;
import ne.AbstractC20844g;
import ne.C20838d;
import ne.C20860q;
import p144Ge.C1669d;

/* JADX INFO: renamed from: pe.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C21636d extends AbstractC20844g {

    /* JADX INFO: renamed from: f0 */
    public final C20860q f70242f0;

    public C21636d(Context context, Looper looper, C20838d c20838d, C20860q c20860q, AbstractC19926g.a aVar, AbstractC19926g.b bVar) {
        super(context, looper, C13449BR.likeEnabled, c20838d, aVar, bVar);
        this.f70242f0 = c20860q;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: C */
    public final boolean mo1795C() {
        return true;
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 203400000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof C21633a ? (C21633a) iInterfaceQueryLocalInterface : new C21633a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: u */
    public final C19514d[] mo1796u() {
        return C1669d.f5441b;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: x */
    public final Bundle mo1506x() {
        C20860q c20860q = this.f70242f0;
        c20860q.getClass();
        Bundle bundle = new Bundle();
        String str = c20860q.f67703a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }
}
