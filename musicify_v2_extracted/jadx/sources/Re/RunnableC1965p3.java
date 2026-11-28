package Re;

import android.util.Log;
import java.util.concurrent.Future;
import p206je.C5155b;

/* JADX INFO: renamed from: Re.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1965p3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18056a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18058c;

    public /* synthetic */ RunnableC1965p3(Future future, Runnable runnable) {
        this.f18057b = future;
        this.f18058c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f18058c;
        Object obj2 = this.f18057b;
        switch (this.f18056a) {
            case 0:
                ServiceConnectionC1955n3 serviceConnectionC1955n3 = (ServiceConnectionC1955n3) obj;
                K2 k10 = serviceConnectionC1955n3.f18016c;
                k10.f17447d = null;
                if (!k10.f18141a.f17595g.r(null, I.f17391o1) || ((C5155b) obj2).f61141b != 7777) {
                    serviceConnectionC1955n3.f18016c.z();
                }
                break;
            default:
                Future future = (Future) obj2;
                if (!future.isDone() && !future.isCancelled()) {
                    future.cancel(true);
                    int i10 = com.google.android.gms.internal.play_billing.C.f53942a;
                    Log.isLoggable("BillingClient", 5);
                    Runnable runnable = (Runnable) obj;
                    if (runnable != null) {
                        runnable.run();
                    }
                    break;
                }
                break;
        }
    }

    public RunnableC1965p3(ServiceConnectionC1955n3 serviceConnectionC1955n3, C5155b c5155b) {
        this.f18057b = c5155b;
        this.f18058c = serviceConnectionC1955n3;
    }
}
