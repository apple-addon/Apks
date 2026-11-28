package p371Re;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.InterfaceC17090X;

/* JADX INFO: renamed from: Re.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5390z implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18473a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18474b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18475c;

    public RunnableC5390z(AbstractC5368v abstractC5368v, InterfaceC5376w1 interfaceC5376w1) {
        this.f18474b = interfaceC5376w1;
        this.f18475c = abstractC5368v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18473a) {
            case 0:
                ((InterfaceC5376w1) this.f18474b).mo7587f();
                if (C5266e.m7722g()) {
                    ((InterfaceC5376w1) this.f18474b).mo7590k().m7526r(this);
                    return;
                }
                boolean z10 = ((AbstractC5368v) this.f18475c).f18390c != 0;
                ((AbstractC5368v) this.f18475c).f18390c = 0L;
                if (z10) {
                    ((AbstractC5368v) this.f18475c).mo7454c();
                    return;
                }
                return;
            default:
                ServiceConnectionC5129D0 serviceConnectionC5129D0 = (ServiceConnectionC5129D0) this.f18475c;
                C5124C0 c5124c0 = serviceConnectionC5129D0.f17438b;
                C5198R0 c5198r0 = c5124c0.f17425a;
                C5184O0 c5184o0 = c5198r0.f17829k;
                C5198R0.m7584h(c5184o0);
                c5184o0.mo7517g();
                InterfaceC17090X interfaceC17090X = (InterfaceC17090X) this.f18474b;
                C5315m0 c5315m0 = c5198r0.f17828j;
                Bundle bundle = new Bundle();
                bundle.putString("package_name", serviceConnectionC5129D0.f17437a);
                try {
                    if (interfaceC17090X.mo21376o(bundle) == null) {
                        C5198R0.m7584h(c5315m0);
                        c5315m0.f18224f.m7868b("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e10) {
                    C5198R0.m7584h(c5315m0);
                    c5315m0.f18224f.m7867a(e10.getMessage(), "Exception occurred while retrieving the Install Referrer");
                }
                C5184O0 c5184o1 = c5124c0.f17425a.f17829k;
                C5198R0.m7584h(c5184o1);
                c5184o1.mo7517g();
                throw new IllegalStateException("Unexpected call on client side");
        }
    }

    public RunnableC5390z(ServiceConnectionC5129D0 serviceConnectionC5129D0, InterfaceC17090X interfaceC17090X, ServiceConnectionC5129D0 serviceConnectionC5129D1) {
        this.f18474b = interfaceC17090X;
        this.f18475c = serviceConnectionC5129D0;
    }
}
