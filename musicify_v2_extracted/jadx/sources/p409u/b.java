package p409u;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.apple.android.music.commerce.activities.ChromeTabsActivity;
import java.util.Objects;
import p023b.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f76337a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a aVar;
        String strReplace;
        if (this.f76337a == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        int i10 = a.AbstractBinderC0410a.f34138f;
        if (iBinder == null) {
            aVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a.f34137c);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) {
                a.AbstractBinderC0410a.C0411a c0411a = new a.AbstractBinderC0410a.C0411a();
                c0411a.f34139f = iBinder;
                aVar = c0411a;
            } else {
                aVar = (a) iInterfaceQueryLocalInterface;
            }
        }
        com.apple.android.music.commerce.activities.a aVar2 = (com.apple.android.music.commerce.activities.a) this;
        int i11 = ChromeTabsActivity.f39946u0;
        String str = aVar2.f39980b;
        Objects.toString(Uri.parse(str));
        a aVarA = new a.d().a();
        try {
            aVar.F3();
        } catch (RemoteException unused) {
        }
        StringBuilder sb2 = new StringBuilder("android-app://");
        ChromeTabsActivity chromeTabsActivity = aVar2.f39981c;
        sb2.append(chromeTabsActivity.getPackageName());
        aVarA.f76331a.putExtra("android.intent.extra.REFERRER", Uri.parse(sb2.toString()));
        if (Uri.parse(str).getQueryParameterNames().size() > 1) {
            strReplace = str.endsWith("external=1") ? str.replace("external=1", "") : str.replace("external=1&", "");
        } else {
            strReplace = str.replace("?external=1", "");
        }
        int i12 = ChromeTabsActivity.f39946u0;
        aVarA.a(chromeTabsActivity, Uri.parse(strReplace));
        chromeTabsActivity.f39952t0 = true;
    }
}
