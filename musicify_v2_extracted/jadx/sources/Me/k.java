package Me;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f12467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f12468c;

    public k(m mVar, IBinder iBinder) {
        this.f12467b = iBinder;
        this.f12468c = mVar;
    }

    @Override // Me.e
    public final void b() {
        Lf.b c0102a;
        int i10 = Lf.b.a.f11733f;
        IBinder iBinder = this.f12467b;
        if (iBinder == null) {
            c0102a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.agesignals.protocol.IAgeSignalsService");
            c0102a = iInterfaceQueryLocalInterface instanceof Lf.b ? (Lf.b) iInterfaceQueryLocalInterface : new Lf.b.a.C0102a(iBinder);
        }
        n nVar = this.f12468c.f12470a;
        nVar.f12483m = c0102a;
        d dVar = nVar.f12473b;
        dVar.c("linkToDeath", new Object[0]);
        try {
            nVar.f12483m.asBinder().linkToDeath(nVar.f12481j, 0);
        } catch (RemoteException e10) {
            dVar.b(e10, "linkToDeath failed", new Object[0]);
        }
        nVar.f12478g = false;
        ArrayList arrayList = nVar.f12475d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        arrayList.clear();
    }
}
