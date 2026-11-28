package Re;

/* JADX INFO: renamed from: Re.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC1999w3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.C1994v3 f18178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Re.C1947m0 f18179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ android.app.job.JobParameters f18180c;

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            Re.m0 r0 = r2.f18179b
            java.lang.String r1 = "AppMeasurementJobService processed last upload request."
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            Re.v3 r0 = r2.f18178a
            android.app.Service r0 = r0.f18167a
            Re.y3 r0 = (Re.InterfaceC2009y3) r0
            android.app.job.JobParameters r2 = r2.f18180c
            r0.n(r2)
            return
    }
}
