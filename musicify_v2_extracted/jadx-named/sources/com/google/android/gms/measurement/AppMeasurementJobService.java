package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.google.android.gms.internal.measurement.C16945C0;
import com.google.android.gms.internal.measurement.C17029O0;
import java.util.Objects;
import ne.C20856m;
import p371Re.C5153I;
import p371Re.C5198R0;
import p371Re.C5259c4;
import p371Re.C5315m0;
import p371Re.C5372v3;
import p371Re.InterfaceC5389y3;
import p371Re.RunnableC5366u3;
import p371Re.RunnableC5378w3;
import p371Re.RunnableC5394z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements InterfaceC5389y3 {

    /* JADX INFO: renamed from: a */
    public C5372v3<AppMeasurementJobService> f55651a;

    /* JADX INFO: renamed from: a */
    public final C5372v3<AppMeasurementJobService> m22182a() {
        if (this.f55651a == null) {
            this.f55651a = new C5372v3<>(this);
        }
        return this.f55651a;
    }

    @Override // p371Re.InterfaceC5389y3
    /* JADX INFO: renamed from: l */
    public final boolean mo8015l(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // p371Re.InterfaceC5389y3
    @TargetApi(24)
    /* JADX INFO: renamed from: n */
    public final void mo8017n(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        C5315m0 c5315m0 = C5198R0.m7580c(m22182a().f18402a, null, null).f17828j;
        C5198R0.m7584h(c5315m0);
        c5315m0.f18220H.m7868b("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        C5315m0 c5315m0 = C5198R0.m7580c(m22182a().f18402a, null, null).f17828j;
        C5198R0.m7584h(c5315m0);
        c5315m0.f18220H.m7868b("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        C5372v3<AppMeasurementJobService> c5372v3M22182a = m22182a();
        if (intent == null) {
            c5372v3M22182a.m7971a().f18224f.m7868b("onRebind called with null intent");
            return;
        }
        c5372v3M22182a.getClass();
        c5372v3M22182a.m7971a().f18220H.m7867a(intent.getAction(), "onRebind called. action");
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        C5372v3<AppMeasurementJobService> c5372v3M22182a = m22182a();
        c5372v3M22182a.getClass();
        String string = jobParameters.getExtras().getString("action");
        boolean zEquals = Objects.equals(string, "com.google.android.gms.measurement.UPLOAD");
        Service service = c5372v3M22182a.f18402a;
        if (zEquals) {
            C20856m.m27427h(string);
            C5259c4 c5259c4M7654g = C5259c4.m7654g(service);
            C5315m0 c5315m0Mo7589j = c5259c4M7654g.mo7589j();
            c5315m0Mo7589j.f18220H.m7867a(string, "Local AppMeasurementJobService called. action");
            RunnableC5378w3 runnableC5378w3 = new RunnableC5378w3();
            runnableC5378w3.f18413a = c5372v3M22182a;
            runnableC5378w3.f18414b = c5315m0Mo7589j;
            runnableC5378w3.f18415c = jobParameters;
            c5259c4M7654g.mo7590k().m7526r(new RunnableC5394z3(c5259c4M7654g, runnableC5378w3));
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        C20856m.m27427h(string);
        C16945C0 c16945c0M20746a = C16945C0.m20746a(service, null);
        if (!C5153I.f17554S0.m7600a(null).booleanValue()) {
            return true;
        }
        RunnableC5366u3 runnableC5366u3 = new RunnableC5366u3();
        runnableC5366u3.f18377a = c5372v3M22182a;
        runnableC5366u3.f18378b = jobParameters;
        c16945c0M20746a.getClass();
        c16945c0M20746a.m20747b(new C17029O0(c16945c0M20746a, runnableC5366u3));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        C5372v3<AppMeasurementJobService> c5372v3M22182a = m22182a();
        if (intent == null) {
            c5372v3M22182a.m7971a().f18224f.m7868b("onUnbind called with null intent");
            return true;
        }
        c5372v3M22182a.getClass();
        c5372v3M22182a.m7971a().f18220H.m7867a(intent.getAction(), "onUnbind called for intent. action");
        return true;
    }

    @Override // p371Re.InterfaceC5389y3
    /* JADX INFO: renamed from: m */
    public final void mo8016m(Intent intent) {
    }
}
