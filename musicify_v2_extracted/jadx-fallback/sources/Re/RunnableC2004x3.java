package Re;

/* JADX INFO: renamed from: Re.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC2004x3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Re.C1994v3 f18213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ int f18214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Re.C1947m0 f18215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ android.content.Intent f18216d;

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            Re.v3 r0 = r5.f18213a
            android.app.Service r1 = r0.f18167a
            r2 = r1
            Re.y3 r2 = (Re.InterfaceC2009y3) r2
            int r3 = r5.f18214b
            boolean r2 = r2.l(r3)
            if (r2 == 0) goto L2e
            Re.m0 r2 = r5.f18215c
            Re.o0 r2 = r2.f17987H
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "Local AppMeasurementService processed last upload request. StartId"
            r2.a(r3, r4)
            Re.m0 r0 = r0.a()
            java.lang.String r2 = "Completed wakeful intent."
            Re.o0 r0 = r0.f17987H
            r0.b(r2)
            Re.y3 r1 = (Re.InterfaceC2009y3) r1
            android.content.Intent r5 = r5.f18216d
            r1.m(r5)
        L2e:
            return
    }
}
