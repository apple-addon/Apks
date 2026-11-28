package N4;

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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N4.a f12949b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PackageManager f12951d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12954g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<v> f12952e = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f12955h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f12956i = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f12950c = new Handler();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            w.this.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            w.this.a();
        }
    }

    public w(Context context, N4.a aVar) {
        this.f12948a = context;
        this.f12949b = aVar;
        this.f12951d = context.getPackageManager();
    }

    public final void a() {
        Context context;
        ArrayList<v> arrayList;
        N4.a aVar;
        int i10;
        if (this.f12954g) {
            new ArrayList();
            Intent intent = new Intent("android.media.MediaRoute2ProviderService");
            ArrayList arrayList2 = new ArrayList();
            PackageManager packageManager = this.f12951d;
            Iterator<ResolveInfo> it = packageManager.queryIntentServices(intent, 0).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                context = this.f12948a;
                if (!zHasNext) {
                    break;
                }
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (!this.f12953f || TextUtils.equals(context.getPackageName(), serviceInfo.packageName)) {
                    arrayList2.add(serviceInfo);
                }
            }
            Iterator<ResolveInfo> it2 = packageManager.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0).iterator();
            int i11 = 0;
            while (true) {
                boolean zHasNext2 = it2.hasNext();
                arrayList = this.f12952e;
                boolean z10 = true;
                aVar = this.f12949b;
                if (!zHasNext2) {
                    break;
                }
                ServiceInfo serviceInfo2 = it2.next().serviceInfo;
                if (serviceInfo2 != null) {
                    if ((m.f12826c == null ? false : m.c().i()) && !arrayList2.isEmpty()) {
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
                        ComponentName componentName = arrayList.get(i12).f12914j;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    if (i12 < 0) {
                        v vVar = new v(context, new ComponentName(serviceInfo2.packageName, serviceInfo2.name));
                        vVar.f12913M = new C2.b(this, vVar);
                        if (!vVar.f12916x) {
                            vVar.f12916x = true;
                            vVar.l();
                        }
                        i10 = i11 + 1;
                        arrayList.add(i11, vVar);
                        aVar.a(vVar, false);
                    } else if (i12 >= i11) {
                        v vVar2 = arrayList.get(i12);
                        if (!vVar2.f12916x) {
                            vVar2.f12916x = true;
                            vVar2.l();
                        }
                        if (vVar2.f12911H == null) {
                            if (!vVar2.f12916x || (vVar2.f12798e == null && vVar2.l.isEmpty())) {
                                z10 = false;
                            }
                            if (z10) {
                                vVar2.k();
                                vVar2.h();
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
                    v vVar3 = arrayList.get(size2);
                    m.f fVarD = aVar.d(vVar3);
                    if (fVarD != null) {
                        vVar3.getClass();
                        m.b();
                        vVar3.f12797d = null;
                        vVar3.g(null);
                        aVar.p(fVarD, null);
                        aVar.f12717a.b(514, fVarD);
                        aVar.f12728m.remove(fVarD);
                    }
                    arrayList.remove(vVar3);
                    vVar3.f12913M = null;
                    if (vVar3.f12916x) {
                        vVar3.f12916x = false;
                        vVar3.l();
                    }
                }
            }
        }
    }
}
