package p060ce;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.G;
import com.google.android.gms.internal.cast.L;
import p146ge.C4993b;
import p283ne.C5538m;

/* JADX INFO: renamed from: ce.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3209i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4993b f37269b = new C4993b("Session", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f37270a;

    public AbstractC3209i(Context context, String str, String str2) {
        D dR;
        try {
            dR = G.a(context).R(str, str2, new J(this));
        } catch (RemoteException | C3206f unused) {
            G.f52907a.b("Unable to call %s on %s.", "newSessionImpl", L.class.getSimpleName());
            dR = null;
        }
        this.f37270a = dR;
    }

    public abstract void a(boolean z10);

    public long b() {
        C5538m.d("Must be called from the main thread.");
        return 0L;
    }

    public final boolean c() {
        C5538m.d("Must be called from the main thread.");
        D d10 = this.f37270a;
        if (d10 != null) {
            try {
                return d10.i();
            } catch (RemoteException unused) {
                f37269b.b("Unable to call %s on %s.", "isConnected", D.class.getSimpleName());
            }
        }
        return false;
    }

    public abstract void f(Bundle bundle);

    public abstract void g(Bundle bundle);

    public final int i() {
        C5538m.d("Must be called from the main thread.");
        D d10 = this.f37270a;
        if (d10 == null) {
            return 0;
        }
        try {
            if (d10.d() >= 211100000) {
                return d10.z();
            }
            return 0;
        } catch (RemoteException unused) {
            f37269b.b("Unable to call %s on %s.", "getSessionStartType", D.class.getSimpleName());
            return 0;
        }
    }

    public void d(Bundle bundle) {
    }

    public void e(Bundle bundle) {
    }

    public void h(Bundle bundle) {
    }
}
