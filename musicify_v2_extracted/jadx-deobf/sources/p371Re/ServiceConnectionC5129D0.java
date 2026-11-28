package p371Re;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.measurement.AbstractBinderC17083W;
import com.google.android.gms.internal.measurement.C17104Z;
import com.google.android.gms.internal.measurement.InterfaceC17090X;

/* JADX INFO: renamed from: Re.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC5129D0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final String f17437a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5124C0 f17438b;

    public ServiceConnectionC5129D0(C5124C0 c5124c0, String str) {
        this.f17438b = c5124c0;
        this.f17437a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C5124C0 c5124c0 = this.f17438b;
        if (iBinder == null) {
            C5315m0 c5315m0 = c5124c0.f17425a.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18227j.m7868b("Install Referrer connection returned with null binder");
            return;
        }
        try {
            int i10 = AbstractBinderC17083W.f55069f;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            InterfaceC17090X c17104z = iInterfaceQueryLocalInterface instanceof InterfaceC17090X ? (InterfaceC17090X) iInterfaceQueryLocalInterface : new C17104Z(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            if (c17104z == null) {
                C5315m0 c5315m1 = c5124c0.f17425a.f17828j;
                C5198R0.m7584h(c5315m1);
                c5315m1.f18227j.m7868b("Install Referrer Service implementation was not found");
            } else {
                C5315m0 c5315m2 = c5124c0.f17425a.f17828j;
                C5198R0.m7584h(c5315m2);
                c5315m2.f18220H.m7868b("Install Referrer Service connected");
                C5184O0 c5184o0 = c5124c0.f17425a.f17829k;
                C5198R0.m7584h(c5184o0);
                c5184o0.m7526r(new RunnableC5390z(this, c17104z, this));
            }
        } catch (RuntimeException e10) {
            C5315m0 c5315m3 = c5124c0.f17425a.f17828j;
            C5198R0.m7584h(c5315m3);
            c5315m3.f18227j.m7867a(e10, "Exception occurred while calling Install Referrer API");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C5315m0 c5315m0 = this.f17438b.f17425a.f17828j;
        C5198R0.m7584h(c5315m0);
        c5315m0.f18220H.m7868b("Install Referrer Service disconnected");
    }
}
