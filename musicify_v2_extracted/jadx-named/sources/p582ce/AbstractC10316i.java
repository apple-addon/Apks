package p582ce;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16539G;
import com.google.android.gms.internal.cast.InterfaceC16579L;
import ge.C18732b;
import ne.C20856m;

/* JADX INFO: renamed from: ce.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10316i {

    /* JADX INFO: renamed from: b */
    public static final C18732b f37851b = new C18732b("Session", null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC10288D f37852a;

    public AbstractC10316i(Context context, String str, String str2) {
        InterfaceC10288D interfaceC10288DMo20400R;
        try {
            interfaceC10288DMo20400R = C16539G.m20387a(context).mo20400R(str, str2, new BinderC10294J(this));
        } catch (RemoteException | C10313f unused) {
            C16539G.f54343a.m24857b("Unable to call %s on %s.", "newSessionImpl", InterfaceC16579L.class.getSimpleName());
            interfaceC10288DMo20400R = null;
        }
        this.f37852a = interfaceC10288DMo20400R;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo14785a(boolean z10);

    /* JADX INFO: renamed from: b */
    public long mo14786b() {
        C20856m.m27423d("Must be called from the main thread.");
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14800c() {
        C20856m.m27423d("Must be called from the main thread.");
        InterfaceC10288D interfaceC10288D = this.f37852a;
        if (interfaceC10288D != null) {
            try {
                return interfaceC10288D.mo14766i();
            } catch (RemoteException unused) {
                f37851b.m24857b("Unable to call %s on %s.", "isConnected", InterfaceC10288D.class.getSimpleName());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo14789f(Bundle bundle);

    /* JADX INFO: renamed from: g */
    public abstract void mo14790g(Bundle bundle);

    /* JADX INFO: renamed from: i */
    public final int m14801i() {
        C20856m.m27423d("Must be called from the main thread.");
        InterfaceC10288D interfaceC10288D = this.f37852a;
        if (interfaceC10288D == null) {
            return 0;
        }
        try {
            if (interfaceC10288D.mo14764d() >= 211100000) {
                return interfaceC10288D.mo14770z();
            }
            return 0;
        } catch (RemoteException unused) {
            f37851b.m24857b("Unable to call %s on %s.", "getSessionStartType", InterfaceC10288D.class.getSimpleName());
            return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo14787d(Bundle bundle) {
    }

    /* JADX INFO: renamed from: e */
    public void mo14788e(Bundle bundle) {
    }

    /* JADX INFO: renamed from: h */
    public void mo14791h(Bundle bundle) {
    }
}
