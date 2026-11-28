package Pf;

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
public final class p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f15445n = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f15447b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Intent f15453h;
    public o l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f15457m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f15449d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f15450e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f15451f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f15455j = new IBinder.DeathRecipient() { // from class: Pf.i
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            p pVar = this.f15437a;
            pVar.f15447b.a("reportBinderDeath", new Object[0]);
            l lVar = (l) pVar.f15454i.get();
            g gVar = pVar.f15447b;
            if (lVar != null) {
                gVar.a("calling onBinderDied", new Object[0]);
                lVar.a();
            } else {
                String str = pVar.f15448c;
                gVar.a("%s : Binder has died.", str);
                ArrayList<h> arrayList = pVar.f15449d;
                for (h hVar : arrayList) {
                    RemoteException remoteException = new RemoteException(String.valueOf(str).concat(" : Binder has died."));
                    Ve.l lVar2 = hVar.f15436a;
                    if (lVar2 != null) {
                        lVar2.c(remoteException);
                    }
                }
                arrayList.clear();
            }
            pVar.b();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f15456k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15448c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WeakReference f15454i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [Pf.i] */
    public p(Context context, g gVar, Intent intent) {
        this.f15446a = context;
        this.f15447b = gVar;
        this.f15453h = intent;
    }

    public final Handler a() {
        Handler handler;
        HashMap map = f15445n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f15448c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f15448c, 10);
                    handlerThread.start();
                    map.put(this.f15448c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f15448c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final void b() {
        synchronized (this.f15451f) {
            try {
                Iterator it = this.f15450e.iterator();
                while (it.hasNext()) {
                    ((Ve.l) it.next()).c(new RemoteException(String.valueOf(this.f15448c).concat(" : Binder has died.")));
                }
                this.f15450e.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
