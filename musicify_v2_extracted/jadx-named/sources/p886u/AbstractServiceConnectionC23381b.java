package p886u;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.apple.android.music.commerce.activities.C11263a;
import com.apple.android.music.commerce.activities.ChromeTabsActivity;
import java.util.Objects;
import p557b.InterfaceC9580a;

/* JADX INFO: renamed from: u.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceConnectionC23381b implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public Context f78083a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC9580a interfaceC9580a;
        String strReplace;
        if (this.f78083a == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        int i10 = InterfaceC9580a.a.f34659f;
        if (iBinder == null) {
            interfaceC9580a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC9580a.f34658c);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC9580a)) {
                InterfaceC9580a.a.C26115a c26115a = new InterfaceC9580a.a.C26115a();
                c26115a.f34660f = iBinder;
                interfaceC9580a = c26115a;
            } else {
                interfaceC9580a = (InterfaceC9580a) iInterfaceQueryLocalInterface;
            }
        }
        C11263a c11263a = (C11263a) this;
        int i11 = ChromeTabsActivity.f41126u0;
        String str = c11263a.f41160b;
        Objects.toString(Uri.parse(str));
        C23380a c23380aM29684a = new C23380a.d().m29684a();
        try {
            interfaceC9580a.mo13959F3();
        } catch (RemoteException unused) {
        }
        StringBuilder sb2 = new StringBuilder("android-app://");
        ChromeTabsActivity chromeTabsActivity = c11263a.f41161c;
        sb2.append(chromeTabsActivity.getPackageName());
        c23380aM29684a.f78077a.putExtra("android.intent.extra.REFERRER", Uri.parse(sb2.toString()));
        if (Uri.parse(str).getQueryParameterNames().size() > 1) {
            strReplace = str.endsWith("external=1") ? str.replace("external=1", "") : str.replace("external=1&", "");
        } else {
            strReplace = str.replace("?external=1", "");
        }
        int i12 = ChromeTabsActivity.f41126u0;
        c23380aM29684a.m29680a(chromeTabsActivity, Uri.parse(strReplace));
        chromeTabsActivity.f41132t0 = true;
    }
}
