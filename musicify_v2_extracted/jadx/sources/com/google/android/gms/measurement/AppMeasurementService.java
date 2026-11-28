package com.google.android.gms.measurement;

import Re.C1947m0;
import Re.C1994v3;
import Re.InterfaceC2009y3;
import Re.R0;
import Re.RunnableC2004x3;
import Re.RunnableC2014z3;
import Re.V0;
import Re.c4;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.SparseArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementService extends Service implements InterfaceC2009y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1994v3<AppMeasurementService> f54208a;

    public final C1994v3<AppMeasurementService> a() {
        if (this.f54208a == null) {
            this.f54208a = new C1994v3<>(this);
        }
        return this.f54208a;
    }

    @Override // Re.InterfaceC2009y3
    public final boolean l(int i10) {
        return stopSelfResult(i10);
    }

    @Override // Re.InterfaceC2009y3
    public final void m(Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = p314p3.a.f68081a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray<PowerManager.WakeLock> sparseArray2 = p314p3.a.f68081a;
        synchronized (sparseArray2) {
            try {
                PowerManager.WakeLock wakeLock = sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Re.InterfaceC2009y3
    public final void n(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        C1994v3<AppMeasurementService> c1994v3A = a();
        if (intent == null) {
            c1994v3A.a().f17991f.b("onBind called with null intent");
            return null;
        }
        c1994v3A.getClass();
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new V0(c4.g(c1994v3A.f18167a));
        }
        c1994v3A.a().f17994j.a(action, "onBind received unknown action");
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        C1947m0 c1947m0 = R0.c(a().f18167a, null, null).f17600j;
        R0.h(c1947m0);
        c1947m0.f17987H.b("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        C1947m0 c1947m0 = R0.c(a().f18167a, null, null).f17600j;
        R0.h(c1947m0);
        c1947m0.f17987H.b("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        C1994v3<AppMeasurementService> c1994v3A = a();
        if (intent == null) {
            c1994v3A.a().f17991f.b("onRebind called with null intent");
            return;
        }
        c1994v3A.getClass();
        c1994v3A.a().f17987H.a(intent.getAction(), "onRebind called. action");
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        C1994v3<AppMeasurementService> c1994v3A = a();
        Service service = c1994v3A.f18167a;
        C1947m0 c1947m0 = R0.c(service, null, null).f17600j;
        R0.h(c1947m0);
        if (intent == null) {
            c1947m0.f17994j.b("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        c1947m0.f17987H.c("Local AppMeasurementService called. startId, action", Integer.valueOf(i11), action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        RunnableC2004x3 runnableC2004x3 = new RunnableC2004x3();
        runnableC2004x3.f18213a = c1994v3A;
        runnableC2004x3.f18214b = i11;
        runnableC2004x3.f18215c = c1947m0;
        runnableC2004x3.f18216d = intent;
        c4 c4VarG = c4.g(service);
        c4VarG.k().r(new RunnableC2014z3(c4VarG, runnableC2004x3));
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        C1994v3<AppMeasurementService> c1994v3A = a();
        if (intent == null) {
            c1994v3A.a().f17991f.b("onUnbind called with null intent");
            return true;
        }
        c1994v3A.getClass();
        c1994v3A.a().f17987H.a(intent.getAction(), "onUnbind called for intent. action");
        return true;
    }
}
