package Re;

import android.content.ComponentName;
import p377s6.InterfaceC6262f;

/* JADX INFO: renamed from: Re.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1960o3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18039a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18041c;

    public /* synthetic */ RunnableC1960o3(com.android.billingclient.api.b bVar, InterfaceC6262f interfaceC6262f) {
        this.f18040b = bVar;
        this.f18041c = interfaceC6262f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18039a) {
            case 0:
                K2 k10 = ((ServiceConnectionC1955n3) this.f18041c).f18016c;
                k10.g();
                if (k10.f17447d != null) {
                    k10.f17447d = null;
                    k10.j().f17987H.a((ComponentName) this.f18040b, "Disconnected from device MeasurementService");
                    k10.g();
                    k10.u();
                }
                break;
            default:
                com.google.android.gms.internal.play_billing.A2 a10 = com.google.android.gms.internal.play_billing.A2.EXECUTE_ASYNC_TIMEOUT;
                com.android.billingclient.api.d dVar = com.android.billingclient.api.i.f37738k;
                ((com.android.billingclient.api.b) this.f18040b).u(13, dVar, a10);
                ((InterfaceC6262f) this.f18041c).onBillingConfigResponse(dVar, null);
                break;
        }
    }

    public RunnableC1960o3(ServiceConnectionC1955n3 serviceConnectionC1955n3, ComponentName componentName) {
        this.f18040b = componentName;
        this.f18041c = serviceConnectionC1955n3;
    }
}
