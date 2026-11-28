package Re;

/* JADX INFO: renamed from: Re.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1925h3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.G f17856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17857d;

    public RunnableC1925h3(Re.K2 r1, Re.k4 r2, boolean r3, Re.G r4) {
            r0 = this;
            r0.<init>()
            r0.f17854a = r2
            r0.f17855b = r3
            r0.f17856c = r4
            r0.f17857d = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            Re.K2 r0 = r4.f17857d
            Re.U r1 = r0.f17447d
            if (r1 != 0) goto L12
            Re.m0 r4 = r0.j()
            java.lang.String r0 = "Discarding data. Failed to send event to service"
            Re.o0 r4 = r4.f17991f
            r4.b(r0)
            return
        L12:
            Re.G r2 = r4.f17856c
            Re.k4 r3 = r4.f17854a
            boolean r4 = r4.f17855b
            if (r4 == 0) goto L1b
            r2 = 0
        L1b:
            r0.q(r1, r2, r3)
            r0.A()
            return
    }
}
