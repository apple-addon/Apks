package p377s6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.android.billingclient.api.h;
import com.google.android.gms.internal.play_billing.AbstractBinderC4784l;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.C4780k;
import com.google.android.gms.internal.play_billing.InterfaceC4792n;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f75261a;

    public /* synthetic */ N(h hVar) {
        Objects.requireNonNull(hVar);
        this.f75261a = hVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC4792n c4780k;
        C.g("BillingClientTesting", "Billing Override Service connected.");
        h hVar = this.f75261a;
        int i10 = AbstractBinderC4784l.f54125f;
        if (iBinder == null) {
            c4780k = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
            c4780k = iInterfaceQueryLocalInterface instanceof InterfaceC4792n ? (InterfaceC4792n) iInterfaceQueryLocalInterface : new C4780k(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
        }
        hVar.f37719K = c4780k;
        hVar.f37718J = 2;
        hVar.Q(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i10 = C.f53942a;
        Log.isLoggable("BillingClientTesting", 5);
        h hVar = this.f75261a;
        hVar.f37719K = null;
        hVar.f37718J = 0;
    }
}
