package Pf;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f15441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f15442c;

    public m(o oVar, IBinder iBinder) {
        this.f15442c = oVar;
        this.f15441b = iBinder;
    }

    @Override // Pf.h
    public final void a() {
        e cVar;
        o oVar = this.f15442c;
        int i10 = d.f15434f;
        IBinder iBinder = this.f15441b;
        if (iBinder == null) {
            cVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
            cVar = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new c(iBinder);
        }
        p pVar = oVar.f15444a;
        pVar.f15457m = cVar;
        pVar.f15447b.a("linkToDeath", new Object[0]);
        try {
            pVar.f15457m.asBinder().linkToDeath(pVar.f15455j, 0);
        } catch (RemoteException unused) {
            Object[] objArr = new Object[0];
            g gVar = pVar.f15447b;
            gVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                g.b(gVar.f15435a, "linkToDeath failed", objArr);
            }
        }
        pVar.f15452g = false;
        Iterator it = pVar.f15449d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        pVar.f15449d.clear();
    }
}
