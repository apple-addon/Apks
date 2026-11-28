package p868s6;

import android.util.Log;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17393X2;
import p101Ed.C1059a;
import p101Ed.EnumC1063e;
import p101Ed.InterfaceC1066h;
import p163Hd.C1960w;
import p163Hd.C1961x;

/* JADX INFO: renamed from: s6.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23050U {

    /* JADX INFO: renamed from: a */
    public boolean f76994a;

    /* JADX INFO: renamed from: b */
    public InterfaceC1066h f76995b;

    /* JADX INFO: renamed from: a */
    public final void m29386a(C17393X2 c17393x2) {
        if (this.f76994a) {
            int i10 = C17307C.f55387a;
            Log.isLoggable("BillingLogger", 5);
            return;
        }
        try {
            ((C1961x) this.f76995b).m3268a(new C1059a(null, c17393x2, EnumC1063e.DEFAULT, null), new C1960w(0));
        } catch (Throwable unused) {
            int i11 = C17307C.f55387a;
            Log.isLoggable("BillingLogger", 5);
        }
    }
}
