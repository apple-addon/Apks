package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.C1995w f17468b;

    public L(Re.C1995w r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f17467a = r2
            r0.f17468b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            Re.w r0 = r3.f17468b
            long r1 = r3.f17467a
            r0.q(r1)
            return
    }
}
