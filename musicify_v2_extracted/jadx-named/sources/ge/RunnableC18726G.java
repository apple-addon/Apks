package ge;

import android.util.Log;
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10476d;
import com.google.android.gms.internal.play_billing.C17307C;
import java.util.Objects;
import p582ce.C10306W;

/* JADX INFO: renamed from: ge.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC18726G implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f60291a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f60292b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f60293c;

    public /* synthetic */ RunnableC18726G(C10474b c10474b, C10476d c10476d) {
        this.f60292b = c10474b;
        this.f60293c = c10476d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        switch (this.f60291a) {
            case 0:
                C18729J c18729j = (C18729J) this.f60292b;
                String str = ((C18733c) this.f60293c).f60331a;
                if (C18731a.m24853d(str, c18729j.f60309m0)) {
                    z10 = false;
                } else {
                    c18729j.f60309m0 = str;
                    z10 = true;
                }
                C18729J.f60300y0.m24856a("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z10), Boolean.valueOf(c18729j.f60311o0));
                C10306W c10306w = c18729j.f60304h0;
                if (c10306w != null && (z10 || c18729j.f60311o0)) {
                    c10306w.onApplicationStatusChanged();
                }
                c18729j.f60311o0 = false;
                break;
            default:
                C10474b c10474b = (C10474b) this.f60292b;
                C10476d c10476d = (C10476d) this.f60293c;
                if (c10474b.f38227f.f77005b == null) {
                    int i10 = C17307C.f55387a;
                    Log.isLoggable("BillingClient", 5);
                } else {
                    c10474b.f38227f.f77005b.onPurchasesUpdated(c10476d, null);
                }
                break;
        }
    }

    public RunnableC18726G(BinderC18728I binderC18728I, C18729J c18729j, C18733c c18733c) {
        this.f60292b = c18729j;
        this.f60293c = c18733c;
        Objects.requireNonNull(binderC18728I);
    }
}
