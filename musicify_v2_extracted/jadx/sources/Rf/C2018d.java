package Rf;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Rf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2018d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final HashMap f18258o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f18260b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f18266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E5.c f18267i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ServiceConnectionC2017c f18270m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public y f18271n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f18262d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f18263e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f18264f = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final D f18269k = new IBinder.DeathRecipient() { // from class: Rf.D
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C2018d c2018d = this.f18249a;
            B b10 = c2018d.f18260b;
            b10.b("reportBinderDeath", new Object[0]);
            G g10 = (G) c2018d.f18268j.get();
            if (g10 != null) {
                b10.b("calling onBinderDied", new Object[0]);
                g10.o();
            } else {
                b10.b("%s : Binder has died.", c2018d.f18261c);
                ArrayList arrayList = c2018d.f18262d;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C) it.next()).a(new RemoteException(String.valueOf(c2018d.f18261c).concat(" : Binder has died.")));
                }
                arrayList.clear();
            }
            synchronized (c2018d.f18264f) {
                HashSet hashSet = c2018d.f18263e;
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((Ve.l) it2.next()).c(new RemoteException(String.valueOf(c2018d.f18261c).concat(" : Binder has died.")));
                }
                hashSet.clear();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18261c = "ExpressIntegrityService";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final WeakReference f18268j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [Rf.D] */
    public C2018d(Context context, B b10, Intent intent, E5.c cVar) {
        this.f18259a = context;
        this.f18260b = b10;
        this.f18266h = intent;
        this.f18267i = cVar;
    }

    public static void b(C2018d c2018d, Mf.o oVar) {
        y yVar = c2018d.f18271n;
        ArrayList arrayList = c2018d.f18262d;
        B b10 = c2018d.f18260b;
        if (yVar != null || c2018d.f18265g) {
            if (!c2018d.f18265g) {
                oVar.run();
                return;
            } else {
                b10.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(oVar);
                return;
            }
        }
        b10.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(oVar);
        ServiceConnectionC2017c serviceConnectionC2017c = new ServiceConnectionC2017c(c2018d);
        c2018d.f18270m = serviceConnectionC2017c;
        c2018d.f18265g = true;
        if (c2018d.f18259a.bindService(c2018d.f18266h, serviceConnectionC2017c, 1)) {
            return;
        }
        b10.b("Failed to bind to the service.", new Object[0]);
        c2018d.f18265g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C) it.next()).a(new C2019e("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = f18258o;
        synchronized (map) {
            try {
                String str = this.f18261c;
                if (!map.containsKey(str)) {
                    HandlerThread handlerThread = new HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final void c(Ve.l lVar) {
        synchronized (this.f18264f) {
            this.f18263e.remove(lVar);
        }
        a().post(new F(this));
    }
}
