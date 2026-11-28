package Re;

import android.os.Bundle;

/* JADX INFO: renamed from: Re.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC2010z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18237a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18239c;

    public RunnableC2010z(AbstractC1990v abstractC1990v, InterfaceC1997w1 interfaceC1997w1) {
        this.f18238b = interfaceC1997w1;
        this.f18239c = abstractC1990v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18237a) {
            case 0:
                ((InterfaceC1997w1) this.f18238b).f();
                if (C1906e.g()) {
                    ((InterfaceC1997w1) this.f18238b).k().r(this);
                    return;
                }
                boolean z10 = ((AbstractC1990v) this.f18239c).f18155c != 0;
                ((AbstractC1990v) this.f18239c).f18155c = 0L;
                if (z10) {
                    ((AbstractC1990v) this.f18239c).c();
                    return;
                }
                return;
            default:
                D0 d10 = (D0) this.f18239c;
                C0 c10 = d10.f17219b;
                R0 r10 = c10.f17206a;
                O0 o10 = r10.f17601k;
                R0.h(o10);
                o10.g();
                com.google.android.gms.internal.measurement.X x10 = (com.google.android.gms.internal.measurement.X) this.f18238b;
                C1947m0 c1947m0 = r10.f17600j;
                Bundle bundle = new Bundle();
                bundle.putString("package_name", d10.f17218a);
                try {
                    if (x10.o(bundle) == null) {
                        R0.h(c1947m0);
                        c1947m0.f17991f.b("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e10) {
                    R0.h(c1947m0);
                    c1947m0.f17991f.a(e10.getMessage(), "Exception occurred while retrieving the Install Referrer");
                }
                O0 o11 = c10.f17206a.f17601k;
                R0.h(o11);
                o11.g();
                throw new IllegalStateException("Unexpected call on client side");
        }
    }

    public RunnableC2010z(D0 d10, com.google.android.gms.internal.measurement.X x10, D0 d11) {
        this.f18238b = x10;
        this.f18239c = d10;
    }
}
