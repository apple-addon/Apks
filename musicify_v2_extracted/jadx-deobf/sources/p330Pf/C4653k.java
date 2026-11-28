package p330Pf;

/* JADX INFO: renamed from: Pf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4653k extends AbstractRunnableC4650h {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4658p f15631b;

    public C4653k(C4658p c4658p) {
        this.f15631b = c4658p;
    }

    @Override // p330Pf.AbstractRunnableC4650h
    /* JADX INFO: renamed from: a */
    public final void mo6827a() {
        C4658p c4658p = this.f15631b;
        if (c4658p.f15649m != null) {
            c4658p.f15638b.m6914a("Unbind from service.", new Object[0]);
            c4658p.f15637a.unbindService(c4658p.f15648l);
            c4658p.f15643g = false;
            c4658p.f15649m = null;
            c4658p.f15648l = null;
        }
        c4658p.m6917b();
    }
}
