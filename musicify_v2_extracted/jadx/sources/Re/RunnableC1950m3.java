package Re;

import androidx.lifecycle.AbstractC2922u;
import p377s6.InterfaceC6259c;

/* JADX INFO: renamed from: Re.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1950m3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18007c;

    public /* synthetic */ RunnableC1950m3(Object obj, int i10, Object obj2) {
        this.f18005a = i10;
        this.f18006b = obj;
        this.f18007c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18005a) {
            case 0:
                synchronized (((ServiceConnectionC1955n3) this.f18007c)) {
                    try {
                        ((ServiceConnectionC1955n3) this.f18007c).f18014a = false;
                        if (!((ServiceConnectionC1955n3) this.f18007c).f18016c.w()) {
                            ((ServiceConnectionC1955n3) this.f18007c).f18016c.j().f17987H.b("Connected to service");
                            K2 k10 = ((ServiceConnectionC1955n3) this.f18007c).f18016c;
                            U u9 = (U) this.f18006b;
                            k10.g();
                            k10.f17447d = u9;
                            k10.A();
                            k10.z();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 1:
                ((AbstractC2922u) this.f18006b).d((androidx.lifecycle.j0) this.f18007c);
                return;
            default:
                com.google.android.gms.internal.play_billing.A2 a10 = com.google.android.gms.internal.play_billing.A2.EXECUTE_ASYNC_TIMEOUT;
                com.android.billingclient.api.d dVar = com.android.billingclient.api.i.f37738k;
                ((com.android.billingclient.api.b) this.f18006b).u(3, dVar, a10);
                ((InterfaceC6259c) this.f18007c).onAcknowledgePurchaseResponse(dVar);
                return;
        }
    }

    public RunnableC1950m3(ServiceConnectionC1955n3 serviceConnectionC1955n3, U u9) {
        this.f18005a = 0;
        this.f18006b = u9;
        this.f18007c = serviceConnectionC1955n3;
    }
}
