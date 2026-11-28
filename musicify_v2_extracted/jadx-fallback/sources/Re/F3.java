package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.C3 f17258c;

    public F3(Re.C3 r1, long r2, long r4) {
            r0 = this;
            r0.<init>()
            r0.f17258c = r1
            r0.f17256a = r2
            r0.f17257b = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            Re.C3 r0 = r2.f17258c
            java.lang.Object r0 = r0.f17211b
            Re.B3 r0 = (Re.B3) r0
            Re.O0 r0 = r0.k()
            Re.E3 r1 = new Re.E3
            r1.<init>()
            r1.f17240a = r2
            r0.r(r1)
            return
    }
}
