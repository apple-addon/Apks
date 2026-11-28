package ie;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import p164He.HandlerC1965b;
import p371Re.RunnableC5311l2;
import re.C22956a;

/* JADX INFO: renamed from: ie.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC19165t implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public int f61391a = 0;

    /* JADX INFO: renamed from: b */
    public final Messenger f61392b;

    /* JADX INFO: renamed from: c */
    public C19166u f61393c;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f61394d;

    /* JADX INFO: renamed from: e */
    public final SparseArray f61395e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19171z f61396f;

    public ServiceConnectionC19165t(C19171z c19171z) {
        this.f61396f = c19171z;
        HandlerC1965b handlerC1965b = new HandlerC1965b(Looper.getMainLooper(), new Handler.Callback() { // from class: ie.s
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                int i10 = message.arg1;
                Log.isLoggable("MessengerIpcClient", 3);
                ServiceConnectionC19165t serviceConnectionC19165t = this.f61390a;
                synchronized (serviceConnectionC19165t) {
                    try {
                        AbstractC19168w abstractC19168w = (AbstractC19168w) serviceConnectionC19165t.f61395e.get(i10);
                        if (abstractC19168w == null) {
                            return true;
                        }
                        serviceConnectionC19165t.f61395e.remove(i10);
                        serviceConnectionC19165t.m25387c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            abstractC19168w.m25391c(new C19169x("Not supported by GmsCore", null));
                            return true;
                        }
                        abstractC19168w.mo25389a(data);
                        return true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
        Looper.getMainLooper();
        this.f61392b = new Messenger(handlerC1965b);
        this.f61394d = new ArrayDeque();
        this.f61395e = new SparseArray();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m25385a(String str) {
        m25386b(str, null);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m25386b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i10 = this.f61391a;
            if (i10 == 0) {
                throw new IllegalStateException();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f61391a = 4;
                return;
            }
            Log.isLoggable("MessengerIpcClient", 2);
            this.f61391a = 4;
            C22956a.m29271b().m29273c(this.f61396f.f61404a, this);
            C19169x c19169x = new C19169x(str, securityException);
            Iterator it = this.f61394d.iterator();
            while (it.hasNext()) {
                ((AbstractC19168w) it.next()).m25391c(c19169x);
            }
            this.f61394d.clear();
            for (int i11 = 0; i11 < this.f61395e.size(); i11++) {
                ((AbstractC19168w) this.f61395e.valueAt(i11)).m25391c(c19169x);
            }
            this.f61395e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m25387c() {
        if (this.f61391a == 2 && this.f61394d.isEmpty() && this.f61395e.size() == 0) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.f61391a = 3;
            C22956a.m29271b().m29273c(this.f61396f.f61404a, this);
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m25388d(AbstractC19168w abstractC19168w) {
        int i10 = this.f61391a;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f61394d.add(abstractC19168w);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            this.f61394d.add(abstractC19168w);
            this.f61396f.f61405b.execute(new RunnableC19161p(this, 0));
            return true;
        }
        this.f61394d.add(abstractC19168w);
        if (this.f61391a != 0) {
            throw new IllegalStateException();
        }
        Log.isLoggable("MessengerIpcClient", 2);
        this.f61391a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (C22956a.m29271b().m29272a(this.f61396f.f61404a, intent, this, 1)) {
                this.f61396f.f61405b.schedule(new Runnable() { // from class: ie.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ServiceConnectionC19165t serviceConnectionC19165t = this.f61388a;
                        synchronized (serviceConnectionC19165t) {
                            if (serviceConnectionC19165t.f61391a == 1) {
                                serviceConnectionC19165t.m25385a("Timed out while binding");
                            }
                        }
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                m25385a("Unable to bind to service");
            }
        } catch (SecurityException e10) {
            m25386b("Unable to bind to service", e10);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.isLoggable("MessengerIpcClient", 2);
        this.f61396f.f61405b.execute(new RunnableC5311l2(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("MessengerIpcClient", 2);
        this.f61396f.f61405b.execute(new Runnable() { // from class: ie.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f61389a.m25385a("Service disconnected");
            }
        });
    }
}
