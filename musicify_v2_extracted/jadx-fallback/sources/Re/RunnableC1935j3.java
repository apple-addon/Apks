package Re;

/* JADX INFO: renamed from: Re.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1935j3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.C1926i f17911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17912d;

    public RunnableC1935j3(Re.K2 r1, Re.k4 r2, boolean r3, Re.C1926i r4, Re.C1926i r5) {
            r0 = this;
            r0.<init>()
            r0.f17909a = r2
            r0.f17910b = r3
            r0.f17911c = r4
            r0.f17912d = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            Re.K2 r0 = r4.f17912d
            Re.U r1 = r0.f17447d
            if (r1 != 0) goto L12
            Re.m0 r4 = r0.j()
            java.lang.String r0 = "Discarding data. Failed to send conditional user property to service"
            Re.o0 r4 = r4.f17991f
            r4.b(r0)
            return
        L12:
            Re.k4 r2 = r4.f17909a
            boolean r3 = r4.f17910b
            if (r3 == 0) goto L1a
            r4 = 0
            goto L1c
        L1a:
            Re.i r4 = r4.f17911c
        L1c:
            r0.q(r1, r4, r2)
            r0.A()
            return
    }
}
