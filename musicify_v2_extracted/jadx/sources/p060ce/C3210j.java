package p060ce;

import android.content.Context;
import android.os.RemoteException;
import p146ge.C4993b;
import p283ne.C5538m;
import p441ve.b;

/* JADX INFO: renamed from: ce.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3210j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4993b f37271c = new C4993b("SessionManager", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f37272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f37273b;

    public C3210j(F f10, Context context) {
        this.f37272a = f10;
        this.f37273b = context;
    }

    public final <T extends AbstractC3209i> void a(InterfaceC3211k<T> interfaceC3211k, Class<T> cls) throws NullPointerException {
        if (interfaceC3211k == null) {
            throw new NullPointerException("SessionManagerListener can't be null");
        }
        C5538m.d("Must be called from the main thread.");
        try {
            this.f37272a.T0(new K(interfaceC3211k, cls));
        } catch (RemoteException unused) {
            f37271c.b("Unable to call %s on %s.", "addSessionManagerListener", F.class.getSimpleName());
        }
    }

    public final void b(boolean z10) {
        C4993b c4993b = f37271c;
        C5538m.d("Must be called from the main thread.");
        try {
            c4993b.c("End session for %s", this.f37273b.getPackageName());
            this.f37272a.u3(z10);
        } catch (RemoteException unused) {
            c4993b.b("Unable to call %s on %s.", "endCurrentSession", F.class.getSimpleName());
        }
    }

    public final C3205e c() {
        C5538m.d("Must be called from the main thread.");
        AbstractC3209i abstractC3209iD = d();
        if (abstractC3209iD == null || !(abstractC3209iD instanceof C3205e)) {
            return null;
        }
        return (C3205e) abstractC3209iD;
    }

    public final AbstractC3209i d() {
        C5538m.d("Must be called from the main thread.");
        try {
            return (AbstractC3209i) b.j1(this.f37272a.d());
        } catch (RemoteException unused) {
            f37271c.b("Unable to call %s on %s.", "getWrappedCurrentSession", F.class.getSimpleName());
            return null;
        }
    }

    public final <T extends AbstractC3209i> void e(InterfaceC3211k<T> interfaceC3211k, Class<T> cls) {
        C5538m.d("Must be called from the main thread.");
        if (interfaceC3211k == null) {
            return;
        }
        try {
            this.f37272a.g1(new K(interfaceC3211k, cls));
        } catch (RemoteException unused) {
            f37271c.b("Unable to call %s on %s.", "removeSessionManagerListener", F.class.getSimpleName());
        }
    }
}
