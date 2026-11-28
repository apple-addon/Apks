package p371Re;

import android.util.Log;
import com.google.android.gms.internal.play_billing.C17307C;
import java.util.concurrent.Future;
import je.C19512b;

/* JADX INFO: renamed from: Re.p3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5336p3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18291a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18292b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18293c;

    public /* synthetic */ RunnableC5336p3(Future future, Runnable runnable) {
        this.f18292b = future;
        this.f18293c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f18293c;
        Object obj2 = this.f18292b;
        switch (this.f18291a) {
            case 0:
                ServiceConnectionC5324n3 serviceConnectionC5324n3 = (ServiceConnectionC5324n3) obj;
                C5166K2 c5166k2 = serviceConnectionC5324n3.f18250c;
                c5166k2.f17671d = null;
                if (!c5166k2.f18376a.f17823g.m7745r(null, C5153I.f17613o1) || ((C19512b) obj2).f62730b != 7777) {
                    serviceConnectionC5324n3.f18250c.m7500z();
                }
                break;
            default:
                Future future = (Future) obj2;
                if (!future.isDone() && !future.isCancelled()) {
                    future.cancel(true);
                    int i10 = C17307C.f55387a;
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

    public RunnableC5336p3(ServiceConnectionC5324n3 serviceConnectionC5324n3, C19512b c19512b) {
        this.f18292b = c19512b;
        this.f18293c = serviceConnectionC5324n3;
    }
}
