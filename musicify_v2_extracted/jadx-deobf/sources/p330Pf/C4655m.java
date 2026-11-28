package p330Pf;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: renamed from: Pf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4655m extends AbstractRunnableC4650h {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IBinder f15632b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ServiceConnectionC4657o f15633c;

    public C4655m(ServiceConnectionC4657o serviceConnectionC4657o, IBinder iBinder) {
        this.f15633c = serviceConnectionC4657o;
        this.f15632b = iBinder;
    }

    @Override // p330Pf.AbstractRunnableC4650h
    /* JADX INFO: renamed from: a */
    public final void mo6827a() {
        InterfaceC4647e c4645c;
        ServiceConnectionC4657o serviceConnectionC4657o = this.f15633c;
        int i10 = AbstractBinderC4646d.f15625f;
        IBinder iBinder = this.f15632b;
        if (iBinder == null) {
            c4645c = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
            c4645c = iInterfaceQueryLocalInterface instanceof InterfaceC4647e ? (InterfaceC4647e) iInterfaceQueryLocalInterface : new C4645c(iBinder);
        }
        C4658p c4658p = serviceConnectionC4657o.f15635a;
        c4658p.f15649m = c4645c;
        c4658p.f15638b.m6914a("linkToDeath", new Object[0]);
        try {
            c4658p.f15649m.asBinder().linkToDeath(c4658p.f15646j, 0);
        } catch (RemoteException unused) {
            Object[] objArr = new Object[0];
            C4649g c4649g = c4658p.f15638b;
            c4649g.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                C4649g.m6913b(c4649g.f15626a, "linkToDeath failed", objArr);
            }
        }
        c4658p.f15643g = false;
        Iterator it = c4658p.f15640d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        c4658p.f15640d.clear();
    }
}
