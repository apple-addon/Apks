package p330Pf;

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
import p452Ve.C7202l;

/* JADX INFO: renamed from: Pf.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4658p {

    /* JADX INFO: renamed from: n */
    public static final HashMap f15636n = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f15637a;

    /* JADX INFO: renamed from: b */
    public final C4649g f15638b;

    /* JADX INFO: renamed from: g */
    public boolean f15643g;

    /* JADX INFO: renamed from: h */
    public final Intent f15644h;

    /* JADX INFO: renamed from: l */
    public ServiceConnectionC4657o f15648l;

    /* JADX INFO: renamed from: m */
    public InterfaceC4647e f15649m;

    /* JADX INFO: renamed from: d */
    public final ArrayList f15640d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final HashSet f15641e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final Object f15642f = new Object();

    /* JADX INFO: renamed from: j */
    public final C4651i f15646j = new IBinder.DeathRecipient() { // from class: Pf.i
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C4658p c4658p = this.f15628a;
            c4658p.f15638b.m6914a("reportBinderDeath", new Object[0]);
            InterfaceC4654l interfaceC4654l = (InterfaceC4654l) c4658p.f15645i.get();
            C4649g c4649g = c4658p.f15638b;
            if (interfaceC4654l != null) {
                c4649g.m6914a("calling onBinderDied", new Object[0]);
                interfaceC4654l.m6915a();
            } else {
                String str = c4658p.f15639c;
                c4649g.m6914a("%s : Binder has died.", str);
                ArrayList<AbstractRunnableC4650h> arrayList = c4658p.f15640d;
                for (AbstractRunnableC4650h abstractRunnableC4650h : arrayList) {
                    RemoteException remoteException = new RemoteException(String.valueOf(str).concat(" : Binder has died."));
                    C7202l c7202l = abstractRunnableC4650h.f15627a;
                    if (c7202l != null) {
                        c7202l.m9687c(remoteException);
                    }
                }
                arrayList.clear();
            }
            c4658p.m6917b();
        }
    };

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f15647k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public final String f15639c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i */
    public final WeakReference f15645i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [Pf.i] */
    public C4658p(Context context, C4649g c4649g, Intent intent) {
        this.f15637a = context;
        this.f15638b = c4649g;
        this.f15644h = intent;
    }

    /* JADX INFO: renamed from: a */
    public final Handler m6916a() {
        Handler handler;
        HashMap map = f15636n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f15639c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f15639c, 10);
                    handlerThread.start();
                    map.put(this.f15639c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f15639c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: b */
    public final void m6917b() {
        synchronized (this.f15642f) {
            try {
                Iterator it = this.f15641e.iterator();
                while (it.hasNext()) {
                    ((C7202l) it.next()).m9687c(new RemoteException(String.valueOf(this.f15639c).concat(" : Binder has died.")));
                }
                this.f15641e.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
