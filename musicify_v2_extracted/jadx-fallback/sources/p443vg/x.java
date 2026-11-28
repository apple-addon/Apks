package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p443vg.z f77861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f77862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f77863c;

    public /* synthetic */ x(p443vg.z r1, long r2, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f77861a = r1
            r0.f77862b = r2
            r0.f77863c = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            vg.z r0 = r5.f77861a
            wg.i r1 = r0.f77879p
            wg.b r1 = r1.f82339b
            X3.A r2 = new X3.A
            long r3 = r5.f77862b
            java.lang.String r5 = r5.f77863c
            r2.<init>(r0, r3, r5)
            r1.a(r2)
            return
    }
}
