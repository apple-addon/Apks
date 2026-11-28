package p582ce;

import android.content.Context;
import android.os.RemoteException;
import ge.C18732b;
import ne.C20856m;
import ve.BinderC23744b;

/* JADX INFO: renamed from: ce.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10317j {

    /* JADX INFO: renamed from: c */
    public static final C18732b f37853c = new C18732b("SessionManager", null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC10290F f37854a;

    /* JADX INFO: renamed from: b */
    public final Context f37855b;

    public C10317j(InterfaceC10290F interfaceC10290F, Context context) {
        this.f37854a = interfaceC10290F;
        this.f37855b = context;
    }

    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC10316i> void m14802a(InterfaceC10318k<T> interfaceC10318k, Class<T> cls) throws NullPointerException {
        if (interfaceC10318k == null) {
            throw new NullPointerException("SessionManagerListener can't be null");
        }
        C20856m.m27423d("Must be called from the main thread.");
        try {
            this.f37854a.mo14771T0(new BinderC10295K(interfaceC10318k, cls));
        } catch (RemoteException unused) {
            f37853c.m24857b("Unable to call %s on %s.", "addSessionManagerListener", InterfaceC10290F.class.getSimpleName());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m14803b(boolean z10) {
        C18732b c18732b = f37853c;
        C20856m.m27423d("Must be called from the main thread.");
        try {
            c18732b.m24858c("End session for %s", this.f37855b.getPackageName());
            this.f37854a.mo14775u3(z10);
        } catch (RemoteException unused) {
            c18732b.m24857b("Unable to call %s on %s.", "endCurrentSession", InterfaceC10290F.class.getSimpleName());
        }
    }

    /* JADX INFO: renamed from: c */
    public final C10312e m14804c() {
        C20856m.m27423d("Must be called from the main thread.");
        AbstractC10316i abstractC10316iM14805d = m14805d();
        if (abstractC10316iM14805d == null || !(abstractC10316iM14805d instanceof C10312e)) {
            return null;
        }
        return (C10312e) abstractC10316iM14805d;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC10316i m14805d() {
        C20856m.m27423d("Must be called from the main thread.");
        try {
            return (AbstractC10316i) BinderC23744b.m30098j1(this.f37854a.mo14772d());
        } catch (RemoteException unused) {
            f37853c.m24857b("Unable to call %s on %s.", "getWrappedCurrentSession", InterfaceC10290F.class.getSimpleName());
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final <T extends AbstractC10316i> void m14806e(InterfaceC10318k<T> interfaceC10318k, Class<T> cls) {
        C20856m.m27423d("Must be called from the main thread.");
        if (interfaceC10318k == null) {
            return;
        }
        try {
            this.f37854a.mo14773g1(new BinderC10295K(interfaceC10318k, cls));
        } catch (RemoteException unused) {
            f37853c.m24857b("Unable to call %s on %s.", "removeSessionManagerListener", InterfaceC10290F.class.getSimpleName());
        }
    }
}
