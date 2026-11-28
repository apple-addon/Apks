package p377s6;

import Ed.a;
import Ed.e;
import Ed.h;
import Hd.w;
import Hd.x;
import android.util.Log;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f75266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f75267b;

    public final void a(X2 x10) {
        if (this.f75266a) {
            int i10 = C.f53942a;
            Log.isLoggable("BillingLogger", 5);
            return;
        }
        try {
            ((x) this.f75267b).a(new a(null, x10, e.DEFAULT, null), new w(0));
        } catch (Throwable unused) {
            int i11 = C.f53942a;
            Log.isLoggable("BillingLogger", 5);
        }
    }
}
