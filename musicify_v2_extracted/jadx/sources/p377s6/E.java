package p377s6;

import com.android.billingclient.api.b;
import com.android.billingclient.api.d;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.AbstractBinderC4748c;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractBinderC4748c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D f75239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f75240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f75241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f75242i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(b bVar, D d10, Boolean bool, int i10) {
        super("com.android.vending.billing.IInAppBillingInitializeCallback");
        Objects.requireNonNull(bVar);
        this.f75242i = bVar;
        this.f75239f = d10;
        this.f75240g = bool;
        this.f75241h = i10;
    }

    public final void j1(D d10, d dVar, A2 a10, boolean z10, String str, int i10) {
        this.f75242i.E(0);
        d10.b(dVar, a10, str, z10, i10);
        d10.d(dVar);
    }
}
