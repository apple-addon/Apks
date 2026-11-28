package p186ie;

import He.b;
import Re.RunnableC1944l2;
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
import p364re.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59823a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Messenger f59824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f59825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f59826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f59827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f59828f;

    public t(z zVar) {
        this.f59828f = zVar;
        b bVar = new b(Looper.getMainLooper(), new Handler.Callback() { // from class: ie.s
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                int i10 = message.arg1;
                Log.isLoggable("MessengerIpcClient", 3);
                t tVar = this.f59822a;
                synchronized (tVar) {
                    try {
                        w wVar = (w) tVar.f59827e.get(i10);
                        if (wVar == null) {
                            return true;
                        }
                        tVar.f59827e.remove(i10);
                        tVar.c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            wVar.c(new x("Not supported by GmsCore", null));
                            return true;
                        }
                        wVar.a(data);
                        return true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
        Looper.getMainLooper();
        this.f59824b = new Messenger(bVar);
        this.f59826d = new ArrayDeque();
        this.f59827e = new SparseArray();
    }

    public final synchronized void a(String str) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i10 = this.f59823a;
            if (i10 == 0) {
                throw new IllegalStateException();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f59823a = 4;
                return;
            }
            Log.isLoggable("MessengerIpcClient", 2);
            this.f59823a = 4;
            a.b().c(this.f59828f.f59836a, this);
            x xVar = new x(str, securityException);
            Iterator it = this.f59826d.iterator();
            while (it.hasNext()) {
                ((w) it.next()).c(xVar);
            }
            this.f59826d.clear();
            for (int i11 = 0; i11 < this.f59827e.size(); i11++) {
                ((w) this.f59827e.valueAt(i11)).c(xVar);
            }
            this.f59827e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c() {
        if (this.f59823a == 2 && this.f59826d.isEmpty() && this.f59827e.size() == 0) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.f59823a = 3;
            a.b().c(this.f59828f.f59836a, this);
        }
    }

    public final synchronized boolean d(w wVar) {
        int i10 = this.f59823a;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f59826d.add(wVar);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            this.f59826d.add(wVar);
            this.f59828f.f59837b.execute(new p(this, 0));
            return true;
        }
        this.f59826d.add(wVar);
        if (this.f59823a != 0) {
            throw new IllegalStateException();
        }
        Log.isLoggable("MessengerIpcClient", 2);
        this.f59823a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (a.b().a(this.f59828f.f59836a, intent, this, 1)) {
                this.f59828f.f59837b.schedule(new Runnable() { // from class: ie.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        t tVar = this.f59820a;
                        synchronized (tVar) {
                            if (tVar.f59823a == 1) {
                                tVar.a("Timed out while binding");
                            }
                        }
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a("Unable to bind to service");
            }
        } catch (SecurityException e10) {
            b("Unable to bind to service", e10);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.isLoggable("MessengerIpcClient", 2);
        this.f59828f.f59837b.execute(new RunnableC1944l2(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("MessengerIpcClient", 2);
        this.f59828f.f59837b.execute(new Runnable() { // from class: ie.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f59821a.a("Service disconnected");
            }
        });
    }
}
