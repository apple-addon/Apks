package p371Re;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9175j0;
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10481i;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import p868s6.InterfaceC23059c;

/* JADX INFO: renamed from: Re.m3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5318m3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18239a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18240b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18241c;

    public /* synthetic */ RunnableC5318m3(Object obj, int i10, Object obj2) {
        this.f18239a = i10;
        this.f18240b = obj;
        this.f18241c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18239a) {
            case 0:
                synchronized (((ServiceConnectionC5324n3) this.f18241c)) {
                    try {
                        ((ServiceConnectionC5324n3) this.f18241c).f18248a = false;
                        if (!((ServiceConnectionC5324n3) this.f18241c).f18250c.m7497w()) {
                            ((ServiceConnectionC5324n3) this.f18241c).f18250c.mo7589j().f18220H.m7868b("Connected to service");
                            C5166K2 c5166k2 = ((ServiceConnectionC5324n3) this.f18241c).f18250c;
                            InterfaceC5212U interfaceC5212U = (InterfaceC5212U) this.f18240b;
                            c5166k2.mo7517g();
                            c5166k2.f17671d = interfaceC5212U;
                            c5166k2.m7488A();
                            c5166k2.m7500z();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 1:
                ((AbstractC9187u) this.f18240b).mo12772d((C9175j0) this.f18241c);
                return;
            default:
                EnumC17302A2 enumC17302A2 = EnumC17302A2.EXECUTE_ASYNC_TIMEOUT;
                C10476d c10476d = C10481i.f38329k;
                ((C10474b) this.f18240b).m15030u(3, c10476d, enumC17302A2);
                ((InterfaceC23059c) this.f18241c).onAcknowledgePurchaseResponse(c10476d);
                return;
        }
    }

    public RunnableC5318m3(ServiceConnectionC5324n3 serviceConnectionC5324n3, InterfaceC5212U interfaceC5212U) {
        this.f18239a = 0;
        this.f18240b = interfaceC5212U;
        this.f18241c = serviceConnectionC5324n3;
    }
}
