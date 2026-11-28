package p371Re;

/* JADX INFO: renamed from: Re.R1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5199R1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5155I1 f17833a;

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f17833a;
        c5155i1.mo7517g();
        if (c5155i1.m7964d().f18426W.m7979b()) {
            c5155i1.mo7589j().f18231y.m7868b("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jM7999a = c5155i1.m7964d().f18427X.m7999a();
        c5155i1.m7964d().f18427X.m8000b(1 + jM7999a);
        if (jM7999a >= 5) {
            c5155i1.mo7589j().f18227j.m7868b("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            c5155i1.m7964d().f18426W.m7978a(true);
        } else {
            if (c5155i1.f17644V == null) {
                c5155i1.f17644V = new C5281g2(c5155i1, c5155i1.f18376a);
            }
            c5155i1.f17644V.m7968b(0L);
        }
    }
}
