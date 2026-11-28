package p278N4;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import p046C2.C0476b;

/* JADX INFO: renamed from: N4.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3842w {

    /* JADX INFO: renamed from: a */
    public final Context f13111a;

    /* JADX INFO: renamed from: b */
    public final C3820a f13112b;

    /* JADX INFO: renamed from: d */
    public final PackageManager f13114d;

    /* JADX INFO: renamed from: f */
    public boolean f13116f;

    /* JADX INFO: renamed from: g */
    public boolean f13117g;

    /* JADX INFO: renamed from: e */
    public final ArrayList<ServiceConnectionC3841v> f13115e = new ArrayList<>();

    /* JADX INFO: renamed from: h */
    public final a f13118h = new a();

    /* JADX INFO: renamed from: i */
    public final b f13119i = new b();

    /* JADX INFO: renamed from: c */
    public final Handler f13113c = new Handler();

    /* JADX INFO: renamed from: N4.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C3842w.this.m5940a();
        }
    }

    /* JADX INFO: renamed from: N4.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3842w.this.m5940a();
        }
    }

    public C3842w(Context context, C3820a c3820a) {
        this.f13111a = context;
        this.f13112b = c3820a;
        this.f13114d = context.getPackageManager();
    }

    /* JADX INFO: renamed from: a */
    public final void m5940a() {
        Context context;
        ArrayList<ServiceConnectionC3841v> arrayList;
        C3820a c3820a;
        int i10;
        if (this.f13117g) {
            new ArrayList();
            Intent intent = new Intent("android.media.MediaRoute2ProviderService");
            ArrayList arrayList2 = new ArrayList();
            PackageManager packageManager = this.f13114d;
            Iterator<ResolveInfo> it = packageManager.queryIntentServices(intent, 0).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                context = this.f13111a;
                if (!zHasNext) {
                    break;
                }
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (!this.f13116f || TextUtils.equals(context.getPackageName(), serviceInfo.packageName)) {
                    arrayList2.add(serviceInfo);
                }
            }
            Iterator<ResolveInfo> it2 = packageManager.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0).iterator();
            int i11 = 0;
            while (true) {
                boolean zHasNext2 = it2.hasNext();
                arrayList = this.f13115e;
                boolean z10 = true;
                c3820a = this.f13112b;
                if (!zHasNext2) {
                    break;
                }
                ServiceInfo serviceInfo2 = it2.next().serviceInfo;
                if (serviceInfo2 != null) {
                    if ((C3832m.f12984c == null ? false : C3832m.m5879c().m5825i()) && !arrayList2.isEmpty()) {
                        Iterator it3 = arrayList2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                ServiceInfo serviceInfo3 = (ServiceInfo) it3.next();
                                if (!serviceInfo2.packageName.equals(serviceInfo3.packageName) || !serviceInfo2.name.equals(serviceInfo3.name)) {
                                }
                            }
                        }
                    }
                    String str = serviceInfo2.packageName;
                    String str2 = serviceInfo2.name;
                    int size = arrayList.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            i12 = -1;
                            break;
                        }
                        ComponentName componentName = arrayList.get(i12).f13075j;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    if (i12 < 0) {
                        ServiceConnectionC3841v serviceConnectionC3841v = new ServiceConnectionC3841v(context, new ComponentName(serviceInfo2.packageName, serviceInfo2.name));
                        serviceConnectionC3841v.f13074M = new C0476b(this, serviceConnectionC3841v);
                        if (!serviceConnectionC3841v.f13078x) {
                            serviceConnectionC3841v.f13078x = true;
                            serviceConnectionC3841v.m5932l();
                        }
                        i10 = i11 + 1;
                        arrayList.add(i11, serviceConnectionC3841v);
                        c3820a.m5817a(serviceConnectionC3841v, false);
                    } else if (i12 >= i11) {
                        ServiceConnectionC3841v serviceConnectionC3841v2 = arrayList.get(i12);
                        if (!serviceConnectionC3841v2.f13078x) {
                            serviceConnectionC3841v2.f13078x = true;
                            serviceConnectionC3841v2.m5932l();
                        }
                        if (serviceConnectionC3841v2.f13072H == null) {
                            if (!serviceConnectionC3841v2.f13078x || (serviceConnectionC3841v2.f12956e == null && serviceConnectionC3841v2.f13077l.isEmpty())) {
                                z10 = false;
                            }
                            if (z10) {
                                serviceConnectionC3841v2.m5931k();
                                serviceConnectionC3841v2.m5928h();
                            }
                        }
                        i10 = i11 + 1;
                        Collections.swap(arrayList, i12, i11);
                    }
                    i11 = i10;
                }
            }
            if (i11 < arrayList.size()) {
                for (int size2 = arrayList.size() - 1; size2 >= i11; size2--) {
                    ServiceConnectionC3841v serviceConnectionC3841v3 = arrayList.get(size2);
                    C3832m.f fVarM5820d = c3820a.m5820d(serviceConnectionC3841v3);
                    if (fVarM5820d != null) {
                        serviceConnectionC3841v3.getClass();
                        C3832m.m5878b();
                        serviceConnectionC3841v3.f12955d = null;
                        serviceConnectionC3841v3.m5865g(null);
                        c3820a.m5832p(fVarM5820d, null);
                        c3820a.f12871a.m5837b(514, fVarM5820d);
                        c3820a.f12883m.remove(fVarM5820d);
                    }
                    arrayList.remove(serviceConnectionC3841v3);
                    serviceConnectionC3841v3.f13074M = null;
                    if (serviceConnectionC3841v3.f13078x) {
                        serviceConnectionC3841v3.f13078x = false;
                        serviceConnectionC3841v3.m5932l();
                    }
                }
            }
        }
    }
}
