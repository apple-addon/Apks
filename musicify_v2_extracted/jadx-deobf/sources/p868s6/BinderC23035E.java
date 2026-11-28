package p868s6;

import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10476d;
import com.google.android.gms.internal.play_billing.AbstractBinderC17412c;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import java.util.Objects;

/* JADX INFO: renamed from: s6.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC23035E extends AbstractBinderC17412c {

    /* JADX INFO: renamed from: f */
    public final ServiceConnectionC23034D f76967f;

    /* JADX INFO: renamed from: g */
    public final Boolean f76968g;

    /* JADX INFO: renamed from: h */
    public final int f76969h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C10474b f76970i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC23035E(C10474b c10474b, ServiceConnectionC23034D serviceConnectionC23034D, Boolean bool, int i10) {
        super("com.android.vending.billing.IInAppBillingInitializeCallback");
        Objects.requireNonNull(c10474b);
        this.f76970i = c10474b;
        this.f76967f = serviceConnectionC23034D;
        this.f76968g = bool;
        this.f76969h = i10;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m29366j1(ServiceConnectionC23034D serviceConnectionC23034D, C10476d c10476d, EnumC17302A2 enumC17302A2, boolean z10, String str, int i10) {
        this.f76970i.m15014E(0);
        serviceConnectionC23034D.m29361b(c10476d, enumC17302A2, str, z10, i10);
        serviceConnectionC23034D.m29363d(c10476d);
    }
}
