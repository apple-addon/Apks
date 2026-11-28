package p879t6;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import de.AbstractC18125f;
import java.util.List;
import p268Mf.C3723c;
import p411Td.InterfaceC6446a;

/* JADX INFO: renamed from: t6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23289a extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public int f77848b;

    /* JADX INFO: renamed from: c */
    public final Context f77849c;

    /* JADX INFO: renamed from: d */
    public InterfaceC6446a f77850d;

    /* JADX INFO: renamed from: e */
    public a f77851e;

    /* JADX INFO: renamed from: t6.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        public final InterfaceC23290b f77852a;

        public a(InterfaceC23290b interfaceC23290b) {
            this.f77852a = interfaceC23290b;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InterfaceC6446a c26036a;
            Log.isLoggable("InstallReferrerClient", 2);
            int i10 = InterfaceC6446a.a.f21720f;
            if (iBinder == null) {
                c26036a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                c26036a = iInterfaceQueryLocalInterface instanceof InterfaceC6446a ? (InterfaceC6446a) iInterfaceQueryLocalInterface : new InterfaceC6446a.a.C26036a(iBinder);
            }
            C23289a c23289a = C23289a.this;
            c23289a.f77850d = c26036a;
            c23289a.f77848b = 2;
            this.f77852a.mo1842u(0);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.isLoggable("InstallReferrerClient", 5);
            C23289a c23289a = C23289a.this;
            c23289a.f77850d = null;
            c23289a.f77848b = 0;
            this.f77852a.mo1841A();
        }
    }

    public C23289a(Context context) {
        super(26);
        this.f77848b = 0;
        this.f77849c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: h1 */
    public final C3723c m29601h1() throws RemoteException {
        if (this.f77848b != 2 || this.f77850d == null || this.f77851e == null) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f77849c.getPackageName());
        try {
            return new C3723c(this.f77850d.mo8689k(bundle));
        } catch (RemoteException e10) {
            Log.isLoggable("InstallReferrerClient", 5);
            this.f77848b = 0;
            throw e10;
        }
    }

    /* JADX INFO: renamed from: i1 */
    public final void m29602i1(InterfaceC23290b interfaceC23290b) {
        ServiceInfo serviceInfo;
        int i10 = this.f77848b;
        if ((i10 != 2 || this.f77850d == null || this.f77851e == null) ? false : true) {
            Log.isLoggable("InstallReferrerClient", 2);
            interfaceC23290b.mo1842u(0);
            return;
        }
        if (i10 == 1) {
            Log.isLoggable("InstallReferrerClient", 5);
            interfaceC23290b.mo1842u(3);
            return;
        }
        if (i10 == 3) {
            Log.isLoggable("InstallReferrerClient", 5);
            interfaceC23290b.mo1842u(3);
            return;
        }
        Log.isLoggable("InstallReferrerClient", 2);
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.f77849c;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f77848b = 0;
            Log.isLoggable("InstallReferrerClient", 2);
            interfaceC23290b.mo1842u(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    a aVar = new a(interfaceC23290b);
                    this.f77851e = aVar;
                    try {
                        if (context.bindService(intent2, aVar, 1)) {
                            Log.isLoggable("InstallReferrerClient", 2);
                            return;
                        }
                        Log.isLoggable("InstallReferrerClient", 5);
                        this.f77848b = 0;
                        interfaceC23290b.mo1842u(1);
                        return;
                    } catch (SecurityException unused) {
                        Log.isLoggable("InstallReferrerClient", 5);
                        this.f77848b = 0;
                        interfaceC23290b.mo1842u(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        Log.isLoggable("InstallReferrerClient", 5);
        this.f77848b = 0;
        interfaceC23290b.mo1842u(2);
    }
}
