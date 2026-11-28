package p377s6;

import com.android.billingclient.api.h;
import com.android.billingclient.api.i;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.C;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import p448w2.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f75256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f75257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f75258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75259d;

    public L(h hVar, int i10, a aVar, Runnable runnable) {
        this.f75259d = i10;
        this.f75256a = aVar;
        this.f75257b = runnable;
        Objects.requireNonNull(hVar);
        this.f75258c = hVar;
    }

    public final void a(Throwable th2) {
        boolean z10 = th2 instanceof TimeoutException;
        h hVar = this.f75258c;
        if (z10) {
            hVar.P(28, i.f37727F, A2.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT);
            C.h("BillingClientTesting");
        } else {
            hVar.P(28, i.f37727F, A2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
            C.h("BillingClientTesting");
        }
        this.f75257b.run();
    }
}
