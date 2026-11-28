package Me;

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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f12471n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f12473b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f12479h;
    public m l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Lf.b f12483m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f12475d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f12476e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f12477f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f12481j = new IBinder.DeathRecipient() { // from class: Me.f
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            n nVar = this.f12460a;
            d dVar = nVar.f12473b;
            dVar.c("reportBinderDeath", new Object[0]);
            j jVar = (j) nVar.f12480i.get();
            if (jVar != null) {
                dVar.c("calling onBinderDied", new Object[0]);
                jVar.a();
            } else {
                dVar.c("%s : Binder has died.", nVar.f12474c);
                ArrayList arrayList = nVar.f12475d;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).a(new RemoteException(String.valueOf(nVar.f12474c).concat(" : Binder has died.")));
                }
                arrayList.clear();
            }
            synchronized (nVar.f12477f) {
                HashSet hashSet = nVar.f12476e;
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((Ve.l) it2.next()).c(new RemoteException(String.valueOf(nVar.f12474c).concat(" : Binder has died.")));
                }
                hashSet.clear();
            }
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f12482k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12474c = "AgeSignalsService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f12480i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [Me.f] */
    public n(Context context, d dVar, Intent intent) {
        this.f12472a = context;
        this.f12473b = dVar;
        this.f12479h = intent;
    }

    public static void b(n nVar, e eVar) {
        Lf.b bVar = nVar.f12483m;
        ArrayList arrayList = nVar.f12475d;
        d dVar = nVar.f12473b;
        if (bVar != null || nVar.f12478g) {
            if (!nVar.f12478g) {
                eVar.run();
                return;
            } else {
                dVar.c("Waiting to bind to the service.", new Object[0]);
                arrayList.add(eVar);
                return;
            }
        }
        dVar.c("Initiate binding to the service.", new Object[0]);
        arrayList.add(eVar);
        m mVar = new m(nVar);
        nVar.l = mVar;
        nVar.f12478g = true;
        if (nVar.f12472a.bindService(nVar.f12479h, mVar, 1)) {
            return;
        }
        dVar.c("Failed to bind to the service.", new Object[0]);
        nVar.f12478g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((e) it.next()).a(new o("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = f12471n;
        synchronized (map) {
            try {
                String str = this.f12474c;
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
        synchronized (this.f12477f) {
            this.f12476e.remove(lVar);
        }
        a().post(new i(this));
    }
}
