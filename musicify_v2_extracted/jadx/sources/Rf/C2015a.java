package Rf;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Rf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2015a extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IBinder f18254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServiceConnectionC2017c f18255c;

    public C2015a(ServiceConnectionC2017c serviceConnectionC2017c, IBinder iBinder) {
        this.f18254b = iBinder;
        this.f18255c = serviceConnectionC2017c;
    }

    @Override // Rf.C
    public final void b() {
        y wVar;
        C2018d c2018d = this.f18255c.f18257a;
        c2018d.f18267i.getClass();
        int i10 = x.f18296f;
        IBinder iBinder = this.f18254b;
        if (iBinder == null) {
            wVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
            wVar = iInterfaceQueryLocalInterface instanceof y ? (y) iInterfaceQueryLocalInterface : new w(iBinder);
        }
        c2018d.f18271n = wVar;
        B b10 = c2018d.f18260b;
        b10.b("linkToDeath", new Object[0]);
        try {
            c2018d.f18271n.asBinder().linkToDeath(c2018d.f18269k, 0);
        } catch (RemoteException e10) {
            b10.a(e10, "linkToDeath failed", new Object[0]);
        }
        c2018d.f18265g = false;
        ArrayList arrayList = c2018d.f18262d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        arrayList.clear();
    }
}
