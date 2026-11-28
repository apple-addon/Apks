package p267Me;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import p248Lf.InterfaceC3531b;

/* JADX INFO: renamed from: Me.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3715k extends AbstractRunnableC3709e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IBinder f12619b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ServiceConnectionC3717m f12620c;

    public C3715k(ServiceConnectionC3717m serviceConnectionC3717m, IBinder iBinder) {
        this.f12619b = iBinder;
        this.f12620c = serviceConnectionC3717m;
    }

    @Override // p267Me.AbstractRunnableC3709e
    /* JADX INFO: renamed from: b */
    public final void mo5196b() {
        InterfaceC3531b c25981a;
        int i10 = InterfaceC3531b.a.f11869f;
        IBinder iBinder = this.f12619b;
        if (iBinder == null) {
            c25981a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.agesignals.protocol.IAgeSignalsService");
            c25981a = iInterfaceQueryLocalInterface instanceof InterfaceC3531b ? (InterfaceC3531b) iInterfaceQueryLocalInterface : new InterfaceC3531b.a.C25981a(iBinder);
        }
        C3718n c3718n = this.f12620c.f12622a;
        c3718n.f12636m = c25981a;
        C3708d c3708d = c3718n.f12625b;
        c3708d.m5730c("linkToDeath", new Object[0]);
        try {
            c3718n.f12636m.asBinder().linkToDeath(c3718n.f12633j, 0);
        } catch (RemoteException e10) {
            c3708d.m5729b(e10, "linkToDeath failed", new Object[0]);
        }
        c3718n.f12630g = false;
        ArrayList arrayList = c3718n.f12627d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        arrayList.clear();
    }
}
