package p868s6;

import com.android.billingclient.api.C10476d;
import com.google.android.gms.internal.play_billing.AbstractBinderC17402a;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import p210Ji.C2933e;

/* JADX INFO: renamed from: s6.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC23051V extends AbstractBinderC17402a {

    /* JADX INFO: renamed from: f */
    public final InterfaceC23062f f76996f;

    /* JADX INFO: renamed from: g */
    public final C23049T f76997g;

    /* JADX INFO: renamed from: h */
    public final int f76998h;

    public BinderC23051V(InterfaceC23062f interfaceC23062f, C23049T c23049t, int i10) {
        super("com.android.vending.billing.IInAppBillingDelegateToBackendCallback");
        this.f76996f = interfaceC23062f;
        this.f76997g = c23049t;
        this.f76998h = i10;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m29387j1(C10476d c10476d) {
        InterfaceC23062f interfaceC23062f = this.f76996f;
        if (interfaceC23062f != null) {
            interfaceC23062f.onBillingConfigResponse(c10476d, null);
            return;
        }
        C2933e.m4764j(EnumC17302A2.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, c10476d, this.f76997g, EnumC23047Q.zza.m29373e(), this.f76998h);
    }
}
