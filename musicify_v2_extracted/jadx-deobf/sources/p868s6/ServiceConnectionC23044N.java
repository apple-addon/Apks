package p868s6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.android.billingclient.api.C10480h;
import com.google.android.gms.internal.play_billing.AbstractBinderC17457l;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17452k;
import com.google.android.gms.internal.play_billing.InterfaceC17467n;
import java.util.Objects;

/* JADX INFO: renamed from: s6.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC23044N implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10480h f76989a;

    public /* synthetic */ ServiceConnectionC23044N(C10480h c10480h) {
        Objects.requireNonNull(c10480h);
        this.f76989a = c10480h;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC17467n c17452k;
        C17307C.m21794g("BillingClientTesting", "Billing Override Service connected.");
        C10480h c10480h = this.f76989a;
        int i10 = AbstractBinderC17457l.f55570f;
        if (iBinder == null) {
            c17452k = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
            c17452k = iInterfaceQueryLocalInterface instanceof InterfaceC17467n ? (InterfaceC17467n) iInterfaceQueryLocalInterface : new C17452k(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
        }
        c10480h.f38310K = c17452k;
        c10480h.f38309J = 2;
        c10480h.m15048Q(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i10 = C17307C.f55387a;
        Log.isLoggable("BillingClientTesting", 5);
        C10480h c10480h = this.f76989a;
        c10480h.f38310K = null;
        c10480h.f38309J = 0;
    }
}
