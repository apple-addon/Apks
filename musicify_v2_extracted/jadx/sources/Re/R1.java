package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class R1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ I1 f17604a;

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f17604a;
        i10.g();
        if (i10.d().f18191W.b()) {
            i10.j().f17997y.b("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jA = i10.d().f18192X.a();
        i10.d().f18192X.b(1 + jA);
        if (jA >= 5) {
            i10.j().f17994j.b("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            i10.d().f18191W.a(true);
        } else {
            if (i10.f17421V == null) {
                i10.f17421V = new C1919g2(i10, i10.f18141a);
            }
            i10.f17421V.b(0L);
        }
    }
}
