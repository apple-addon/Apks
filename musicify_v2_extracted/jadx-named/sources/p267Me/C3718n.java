package p267Me;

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
import p248Lf.InterfaceC3531b;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Me.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3718n {

    /* JADX INFO: renamed from: n */
    public static final HashMap f12623n = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f12624a;

    /* JADX INFO: renamed from: b */
    public final C3708d f12625b;

    /* JADX INFO: renamed from: g */
    public boolean f12630g;

    /* JADX INFO: renamed from: h */
    public final Intent f12631h;

    /* JADX INFO: renamed from: l */
    public ServiceConnectionC3717m f12635l;

    /* JADX INFO: renamed from: m */
    public InterfaceC3531b f12636m;

    /* JADX INFO: renamed from: d */
    public final ArrayList f12627d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final HashSet f12628e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Object f12629f = new Object();

    /* JADX INFO: renamed from: j */
    public final C3710f f12633j = new IBinder.DeathRecipient() { // from class: Me.f
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C3718n c3718n = this.f12612a;
            C3708d c3708d = c3718n.f12625b;
            c3708d.m5730c("reportBinderDeath", new Object[0]);
            InterfaceC3714j interfaceC3714j = (InterfaceC3714j) c3718n.f12632i.get();
            if (interfaceC3714j != null) {
                c3708d.m5730c("calling onBinderDied", new Object[0]);
                interfaceC3714j.m5732a();
            } else {
                c3708d.m5730c("%s : Binder has died.", c3718n.f12626c);
                ArrayList arrayList = c3718n.f12627d;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractRunnableC3709e) it.next()).mo5195a(new RemoteException(String.valueOf(c3718n.f12626c).concat(" : Binder has died.")));
                }
                arrayList.clear();
            }
            synchronized (c3718n.f12629f) {
                HashSet hashSet = c3718n.f12628e;
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C7202l) it2.next()).m9687c(new RemoteException(String.valueOf(c3718n.f12626c).concat(" : Binder has died.")));
                }
                hashSet.clear();
            }
        }
    };

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f12634k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public final String f12626c = "AgeSignalsService";

    /* JADX INFO: renamed from: i */
    public final WeakReference f12632i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [Me.f] */
    public C3718n(Context context, C3708d c3708d, Intent intent) {
        this.f12624a = context;
        this.f12625b = c3708d;
        this.f12631h = intent;
    }

    /* JADX INFO: renamed from: b */
    public static void m5733b(C3718n c3718n, AbstractRunnableC3709e abstractRunnableC3709e) {
        InterfaceC3531b interfaceC3531b = c3718n.f12636m;
        ArrayList arrayList = c3718n.f12627d;
        C3708d c3708d = c3718n.f12625b;
        if (interfaceC3531b != null || c3718n.f12630g) {
            if (!c3718n.f12630g) {
                abstractRunnableC3709e.run();
                return;
            } else {
                c3708d.m5730c("Waiting to bind to the service.", new Object[0]);
                arrayList.add(abstractRunnableC3709e);
                return;
            }
        }
        c3708d.m5730c("Initiate binding to the service.", new Object[0]);
        arrayList.add(abstractRunnableC3709e);
        ServiceConnectionC3717m serviceConnectionC3717m = new ServiceConnectionC3717m(c3718n);
        c3718n.f12635l = serviceConnectionC3717m;
        c3718n.f12630g = true;
        if (c3718n.f12624a.bindService(c3718n.f12631h, serviceConnectionC3717m, 1)) {
            return;
        }
        c3708d.m5730c("Failed to bind to the service.", new Object[0]);
        c3718n.f12630g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC3709e) it.next()).mo5195a(new C3719o("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: a */
    public final Handler m5734a() {
        Handler handler;
        HashMap map = f12623n;
        synchronized (map) {
            try {
                String str = this.f12626c;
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
    public final void m5735c(C7202l c7202l) {
        synchronized (this.f12629f) {
            this.f12628e.remove(c7202l);
        }
        m5734a().post(new C3713i(this));
    }
}
