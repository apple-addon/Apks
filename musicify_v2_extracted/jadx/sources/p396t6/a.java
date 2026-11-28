package p396t6;

import Mf.c;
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
import java.util.List;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f76103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f76104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Td.a f76105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ServiceConnectionC0828a f76106e;

    /* JADX INFO: renamed from: t6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class ServiceConnectionC0828a implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f76107a;

        public ServiceConnectionC0828a(b bVar) {
            this.f76107a = bVar;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Td.a c0223a;
            Log.isLoggable("InstallReferrerClient", 2);
            int i10 = Td.a.AbstractBinderC0222a.f21454f;
            if (iBinder == null) {
                c0223a = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                c0223a = iInterfaceQueryLocalInterface instanceof Td.a ? (Td.a) iInterfaceQueryLocalInterface : new Td.a.AbstractBinderC0222a.C0223a(iBinder);
            }
            a aVar = a.this;
            aVar.f76105d = c0223a;
            aVar.f76103b = 2;
            this.f76107a.u(0);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.isLoggable("InstallReferrerClient", 5);
            a aVar = a.this;
            aVar.f76105d = null;
            aVar.f76103b = 0;
            this.f76107a.A();
        }
    }

    public a(Context context) {
        super(26);
        this.f76103b = 0;
        this.f76104c = context.getApplicationContext();
    }

    public final c h1() throws RemoteException {
        if (this.f76103b != 2 || this.f76105d == null || this.f76106e == null) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f76104c.getPackageName());
        try {
            return new c(this.f76105d.k(bundle));
        } catch (RemoteException e10) {
            Log.isLoggable("InstallReferrerClient", 5);
            this.f76103b = 0;
            throw e10;
        }
    }

    public final void i1(b bVar) {
        ServiceInfo serviceInfo;
        int i10 = this.f76103b;
        if ((i10 != 2 || this.f76105d == null || this.f76106e == null) ? false : true) {
            Log.isLoggable("InstallReferrerClient", 2);
            bVar.u(0);
            return;
        }
        if (i10 == 1) {
            Log.isLoggable("InstallReferrerClient", 5);
            bVar.u(3);
            return;
        }
        if (i10 == 3) {
            Log.isLoggable("InstallReferrerClient", 5);
            bVar.u(3);
            return;
        }
        Log.isLoggable("InstallReferrerClient", 2);
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.f76104c;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f76103b = 0;
            Log.isLoggable("InstallReferrerClient", 2);
            bVar.u(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    ServiceConnectionC0828a serviceConnectionC0828a = new ServiceConnectionC0828a(bVar);
                    this.f76106e = serviceConnectionC0828a;
                    try {
                        if (context.bindService(intent2, serviceConnectionC0828a, 1)) {
                            Log.isLoggable("InstallReferrerClient", 2);
                            return;
                        }
                        Log.isLoggable("InstallReferrerClient", 5);
                        this.f76103b = 0;
                        bVar.u(1);
                        return;
                    } catch (SecurityException unused) {
                        Log.isLoggable("InstallReferrerClient", 5);
                        this.f76103b = 0;
                        bVar.u(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        Log.isLoggable("InstallReferrerClient", 5);
        this.f76103b = 0;
        bVar.u(2);
    }
}
