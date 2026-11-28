package p372Rf;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Rf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5402a extends AbstractRunnableC5397C {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IBinder f18490b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ServiceConnectionC5404c f18491c;

    public C5402a(ServiceConnectionC5404c serviceConnectionC5404c, IBinder iBinder) {
        this.f18490b = iBinder;
        this.f18491c = serviceConnectionC5404c;
    }

    @Override // p372Rf.AbstractRunnableC5397C
    /* JADX INFO: renamed from: b */
    public final void mo5747b() {
        InterfaceC5426y c5424w;
        C5405d c5405d = this.f18491c.f18493a;
        c5405d.f18503i.getClass();
        int i10 = AbstractBinderC5425x.f18533f;
        IBinder iBinder = this.f18490b;
        if (iBinder == null) {
            c5424w = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
            c5424w = iInterfaceQueryLocalInterface instanceof InterfaceC5426y ? (InterfaceC5426y) iInterfaceQueryLocalInterface : new C5424w(iBinder);
        }
        c5405d.f18508n = c5424w;
        C5396B c5396b = c5405d.f18496b;
        c5396b.m8026b("linkToDeath", new Object[0]);
        try {
            c5405d.f18508n.asBinder().linkToDeath(c5405d.f18505k, 0);
        } catch (RemoteException e10) {
            c5396b.m8025a(e10, "linkToDeath failed", new Object[0]);
        }
        c5405d.f18501g = false;
        ArrayList arrayList = c5405d.f18498d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        arrayList.clear();
    }
}
