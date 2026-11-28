package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.SparseArray;
import p371Re.BinderC5218V0;
import p371Re.C5198R0;
import p371Re.C5259c4;
import p371Re.C5315m0;
import p371Re.C5372v3;
import p371Re.InterfaceC5389y3;
import p371Re.RunnableC5384x3;
import p371Re.RunnableC5394z3;
import p810p3.AbstractC21509a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementService extends Service implements InterfaceC5389y3 {

    /* JADX INFO: renamed from: a */
    public C5372v3<AppMeasurementService> f55653a;

    /* JADX INFO: renamed from: a */
    public final C5372v3<AppMeasurementService> m22183a() {
        if (this.f55653a == null) {
            this.f55653a = new C5372v3<>(this);
        }
        return this.f55653a;
    }

    @Override // p371Re.InterfaceC5389y3
    /* JADX INFO: renamed from: l */
    public final boolean mo8015l(int i10) {
        return stopSelfResult(i10);
    }

    @Override // p371Re.InterfaceC5389y3
    /* JADX INFO: renamed from: m */
    public final void mo8016m(Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = AbstractC21509a.f69768a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray<PowerManager.WakeLock> sparseArray2 = AbstractC21509a.f69768a;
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

    @Override // p371Re.InterfaceC5389y3
    /* JADX INFO: renamed from: n */
    public final void mo8017n(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        C5372v3<AppMeasurementService> c5372v3M22183a = m22183a();
        if (intent == null) {
            c5372v3M22183a.m7971a().f18224f.m7868b("onBind called with null intent");
            return null;
        }
        c5372v3M22183a.getClass();
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC5218V0(C5259c4.m7654g(c5372v3M22183a.f18402a));
        }
        c5372v3M22183a.m7971a().f18227j.m7867a(action, "onBind received unknown action");
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        C5315m0 c5315m0 = C5198R0.m7580c(m22183a().f18402a, null, null).f17828j;
        C5198R0.m7584h(c5315m0);
        c5315m0.f18220H.m7868b("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        C5315m0 c5315m0 = C5198R0.m7580c(m22183a().f18402a, null, null).f17828j;
        C5198R0.m7584h(c5315m0);
        c5315m0.f18220H.m7868b("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        C5372v3<AppMeasurementService> c5372v3M22183a = m22183a();
        if (intent == null) {
            c5372v3M22183a.m7971a().f18224f.m7868b("onRebind called with null intent");
            return;
        }
        c5372v3M22183a.getClass();
        c5372v3M22183a.m7971a().f18220H.m7867a(intent.getAction(), "onRebind called. action");
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        C5372v3<AppMeasurementService> c5372v3M22183a = m22183a();
        Service service = c5372v3M22183a.f18402a;
        C5315m0 c5315m0 = C5198R0.m7580c(service, null, null).f17828j;
        C5198R0.m7584h(c5315m0);
        if (intent == null) {
            c5315m0.f18227j.m7868b("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        c5315m0.f18220H.m7869c("Local AppMeasurementService called. startId, action", Integer.valueOf(i11), action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        RunnableC5384x3 runnableC5384x3 = new RunnableC5384x3();
        runnableC5384x3.f18449a = c5372v3M22183a;
        runnableC5384x3.f18450b = i11;
        runnableC5384x3.f18451c = c5315m0;
        runnableC5384x3.f18452d = intent;
        C5259c4 c5259c4M7654g = C5259c4.m7654g(service);
        c5259c4M7654g.mo7590k().m7526r(new RunnableC5394z3(c5259c4M7654g, runnableC5384x3));
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        C5372v3<AppMeasurementService> c5372v3M22183a = m22183a();
        if (intent == null) {
            c5372v3M22183a.m7971a().f18224f.m7868b("onUnbind called with null intent");
            return true;
        }
        c5372v3M22183a.getClass();
        c5372v3M22183a.m7971a().f18220H.m7867a(intent.getAction(), "onUnbind called for intent. action");
        return true;
    }
}
