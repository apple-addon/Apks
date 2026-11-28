package p372Rf;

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
import p093E5.C1001c;
import p268Mf.AbstractC3735o;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Rf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5405d {

    /* JADX INFO: renamed from: o */
    public static final HashMap f18494o = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f18495a;

    /* JADX INFO: renamed from: b */
    public final C5396B f18496b;

    /* JADX INFO: renamed from: g */
    public boolean f18501g;

    /* JADX INFO: renamed from: h */
    public final Intent f18502h;

    /* JADX INFO: renamed from: i */
    public final C1001c f18503i;

    /* JADX INFO: renamed from: m */
    public ServiceConnectionC5404c f18507m;

    /* JADX INFO: renamed from: n */
    public InterfaceC5426y f18508n;

    /* JADX INFO: renamed from: d */
    public final ArrayList f18498d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final HashSet f18499e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Object f18500f = new Object();

    /* JADX INFO: renamed from: k */
    public final C5398D f18505k = new IBinder.DeathRecipient() { // from class: Rf.D
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C5405d c5405d = this.f18485a;
            C5396B c5396b = c5405d.f18496b;
            c5396b.m8026b("reportBinderDeath", new Object[0]);
            InterfaceC5401G interfaceC5401G = (InterfaceC5401G) c5405d.f18504j.get();
            if (interfaceC5401G != null) {
                c5396b.m8026b("calling onBinderDied", new Object[0]);
                interfaceC5401G.m8027o();
            } else {
                c5396b.m8026b("%s : Binder has died.", c5405d.f18497c);
                ArrayList arrayList = c5405d.f18498d;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractRunnableC5397C) it.next()).mo5750a(new RemoteException(String.valueOf(c5405d.f18497c).concat(" : Binder has died.")));
                }
                arrayList.clear();
            }
            synchronized (c5405d.f18500f) {
                HashSet hashSet = c5405d.f18499e;
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C7202l) it2.next()).m9687c(new RemoteException(String.valueOf(c5405d.f18497c).concat(" : Binder has died.")));
                }
                hashSet.clear();
            }
        }
    };

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f18506l = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public final String f18497c = "ExpressIntegrityService";

    /* JADX INFO: renamed from: j */
    public final WeakReference f18504j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [Rf.D] */
    public C5405d(Context context, C5396B c5396b, Intent intent, C1001c c1001c) {
        this.f18495a = context;
        this.f18496b = c5396b;
        this.f18502h = intent;
        this.f18503i = c1001c;
    }

    /* JADX INFO: renamed from: b */
    public static void m8028b(C5405d c5405d, AbstractC3735o abstractC3735o) {
        InterfaceC5426y interfaceC5426y = c5405d.f18508n;
        ArrayList arrayList = c5405d.f18498d;
        C5396B c5396b = c5405d.f18496b;
        if (interfaceC5426y != null || c5405d.f18501g) {
            if (!c5405d.f18501g) {
                abstractC3735o.run();
                return;
            } else {
                c5396b.m8026b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(abstractC3735o);
                return;
            }
        }
        c5396b.m8026b("Initiate binding to the service.", new Object[0]);
        arrayList.add(abstractC3735o);
        ServiceConnectionC5404c serviceConnectionC5404c = new ServiceConnectionC5404c(c5405d);
        c5405d.f18507m = serviceConnectionC5404c;
        c5405d.f18501g = true;
        if (c5405d.f18495a.bindService(c5405d.f18502h, serviceConnectionC5404c, 1)) {
            return;
        }
        c5396b.m8026b("Failed to bind to the service.", new Object[0]);
        c5405d.f18501g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC5397C) it.next()).mo5750a(new C5406e("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: a */
    public final Handler m8029a() {
        Handler handler;
        HashMap map = f18494o;
        synchronized (map) {
            try {
                String str = this.f18497c;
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

    /* JADX INFO: renamed from: c */
    public final void m8030c(C7202l c7202l) {
        synchronized (this.f18500f) {
            this.f18499e.remove(c7202l);
        }
        m8029a().post(new C5400F(this));
    }
}
