package p371Re;

import android.content.ComponentName;
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10481i;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import p868s6.InterfaceC23062f;

/* JADX INFO: renamed from: Re.o3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5330o3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18274a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18275b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18276c;

    public /* synthetic */ RunnableC5330o3(C10474b c10474b, InterfaceC23062f interfaceC23062f) {
        this.f18275b = c10474b;
        this.f18276c = interfaceC23062f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18274a) {
            case 0:
                C5166K2 c5166k2 = ((ServiceConnectionC5324n3) this.f18276c).f18250c;
                c5166k2.mo7517g();
                if (c5166k2.f17671d != null) {
                    c5166k2.f17671d = null;
                    c5166k2.mo7589j().f18220H.m7867a((ComponentName) this.f18275b, "Disconnected from device MeasurementService");
                    c5166k2.mo7517g();
                    c5166k2.m7495u();
                }
                break;
            default:
                EnumC17302A2 enumC17302A2 = EnumC17302A2.EXECUTE_ASYNC_TIMEOUT;
                C10476d c10476d = C10481i.f38329k;
                ((C10474b) this.f18275b).m15030u(13, c10476d, enumC17302A2);
                ((InterfaceC23062f) this.f18276c).onBillingConfigResponse(c10476d, null);
                break;
        }
    }

    public RunnableC5330o3(ServiceConnectionC5324n3 serviceConnectionC5324n3, ComponentName componentName) {
        this.f18275b = componentName;
        this.f18276c = serviceConnectionC5324n3;
    }
}
