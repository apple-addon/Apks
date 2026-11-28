package Re;

import android.app.job.JobParameters;

/* JADX INFO: renamed from: Re.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC1999w3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ C1994v3 f18178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ C1947m0 f18179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ JobParameters f18180c;

    @Override // java.lang.Runnable
    public final void run() {
        this.f18179b.f17987H.b("AppMeasurementJobService processed last upload request.");
        ((InterfaceC2009y3) this.f18178a.f18167a).n(this.f18180c);
    }
}
