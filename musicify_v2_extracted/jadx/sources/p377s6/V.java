package p377s6;

import Ji.e;
import com.android.billingclient.api.d;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.AbstractBinderC4740a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V extends AbstractBinderC4740a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC6262f f75268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T f75269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f75270h;

    public V(InterfaceC6262f interfaceC6262f, T t9, int i10) {
        super("com.android.vending.billing.IInAppBillingDelegateToBackendCallback");
        this.f75268f = interfaceC6262f;
        this.f75269g = t9;
        this.f75270h = i10;
    }

    public final void j1(d dVar) {
        InterfaceC6262f interfaceC6262f = this.f75268f;
        if (interfaceC6262f != null) {
            interfaceC6262f.onBillingConfigResponse(dVar, null);
            return;
        }
        e.j(A2.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, dVar, this.f75269g, Q.zza.e(), this.f75270h);
    }
}
