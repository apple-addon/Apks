package p371Re;

import android.app.job.JobParameters;

/* JADX INFO: renamed from: Re.w3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5378w3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5372v3 f18413a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ C5315m0 f18414b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ JobParameters f18415c;

    @Override // java.lang.Runnable
    public final void run() {
        this.f18414b.f18220H.m7868b("AppMeasurementJobService processed last upload request.");
        ((InterfaceC5389y3) this.f18413a.f18402a).mo8017n(this.f18415c);
    }
}
