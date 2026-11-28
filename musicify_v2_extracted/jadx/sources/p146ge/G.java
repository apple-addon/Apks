package p146ge;

import android.util.Log;
import com.android.billingclient.api.b;
import com.android.billingclient.api.d;
import com.google.android.gms.internal.play_billing.C;
import java.util.Objects;
import p060ce.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58733a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f58734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f58735c;

    public /* synthetic */ G(b bVar, d dVar) {
        this.f58734b = bVar;
        this.f58735c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        switch (this.f58733a) {
            case 0:
                J j10 = (J) this.f58734b;
                String str = ((C4994c) this.f58735c).f58773a;
                if (C4992a.d(str, j10.f58751m0)) {
                    z10 = false;
                } else {
                    j10.f58751m0 = str;
                    z10 = true;
                }
                J.f58742y0.a("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z10), Boolean.valueOf(j10.f58753o0));
                W w = j10.f58746h0;
                if (w != null && (z10 || j10.f58753o0)) {
                    w.onApplicationStatusChanged();
                }
                j10.f58753o0 = false;
                break;
            default:
                b bVar = (b) this.f58734b;
                d dVar = (d) this.f58735c;
                if (bVar.f37638f.f75277b == null) {
                    int i10 = C.f53942a;
                    Log.isLoggable("BillingClient", 5);
                } else {
                    bVar.f37638f.f75277b.onPurchasesUpdated(dVar, null);
                }
                break;
        }
    }

    public G(I i10, J j10, C4994c c4994c) {
        this.f58734b = j10;
        this.f58735c = c4994c;
        Objects.requireNonNull(i10);
    }
}
