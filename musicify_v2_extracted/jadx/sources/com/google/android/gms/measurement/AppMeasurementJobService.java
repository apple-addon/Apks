package com.google.android.gms.measurement;

import Re.C1947m0;
import Re.C1994v3;
import Re.I;
import Re.InterfaceC2009y3;
import Re.R0;
import Re.RunnableC1989u3;
import Re.RunnableC1999w3;
import Re.RunnableC2014z3;
import Re.c4;
import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.google.android.gms.internal.measurement.C0;
import com.google.android.gms.internal.measurement.O0;
import java.util.Objects;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements InterfaceC2009y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1994v3<AppMeasurementJobService> f54206a;

    public final C1994v3<AppMeasurementJobService> a() {
        if (this.f54206a == null) {
            this.f54206a = new C1994v3<>(this);
        }
        return this.f54206a;
    }

    @Override // Re.InterfaceC2009y3
    public final boolean l(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // Re.InterfaceC2009y3
    @TargetApi(24)
    public final void n(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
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
        C1994v3<AppMeasurementJobService> c1994v3A = a();
        if (intent == null) {
            c1994v3A.a().f17991f.b("onRebind called with null intent");
            return;
        }
        c1994v3A.getClass();
        c1994v3A.a().f17987H.a(intent.getAction(), "onRebind called. action");
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        C1994v3<AppMeasurementJobService> c1994v3A = a();
        c1994v3A.getClass();
        String string = jobParameters.getExtras().getString("action");
        boolean zEquals = Objects.equals(string, "com.google.android.gms.measurement.UPLOAD");
        Service service = c1994v3A.f18167a;
        if (zEquals) {
            C5538m.h(string);
            c4 c4VarG = c4.g(service);
            C1947m0 c1947m0J = c4VarG.j();
            c1947m0J.f17987H.a(string, "Local AppMeasurementJobService called. action");
            RunnableC1999w3 runnableC1999w3 = new RunnableC1999w3();
            runnableC1999w3.f18178a = c1994v3A;
            runnableC1999w3.f18179b = c1947m0J;
            runnableC1999w3.f18180c = jobParameters;
            c4VarG.k().r(new RunnableC2014z3(c4VarG, runnableC1999w3));
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        C5538m.h(string);
        C0 c0A = C0.a(service, null);
        if (!I.f17333S0.a(null).booleanValue()) {
            return true;
        }
        RunnableC1989u3 runnableC1989u3 = new RunnableC1989u3();
        runnableC1989u3.f18142a = c1994v3A;
        runnableC1989u3.f18143b = jobParameters;
        c0A.getClass();
        c0A.b(new O0(c0A, runnableC1989u3));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        C1994v3<AppMeasurementJobService> c1994v3A = a();
        if (intent == null) {
            c1994v3A.a().f17991f.b("onUnbind called with null intent");
            return true;
        }
        c1994v3A.getClass();
        c1994v3A.a().f17987H.a(intent.getAction(), "onUnbind called for intent. action");
        return true;
    }

    @Override // Re.InterfaceC2009y3
    public final void m(Intent intent) {
    }
}
