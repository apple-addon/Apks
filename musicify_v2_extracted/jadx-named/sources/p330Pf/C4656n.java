package p330Pf;

/* JADX INFO: renamed from: Pf.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4656n extends AbstractRunnableC4650h {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ServiceConnectionC4657o f15634b;

    public C4656n(ServiceConnectionC4657o serviceConnectionC4657o) {
        this.f15634b = serviceConnectionC4657o;
    }

    @Override // p330Pf.AbstractRunnableC4650h
    /* JADX INFO: renamed from: a */
    public final void mo6827a() {
        C4658p c4658p = this.f15634b.f15635a;
        c4658p.f15638b.m6914a("unlinkToDeath", new Object[0]);
        c4658p.f15649m.asBinder().unlinkToDeath(c4658p.f15646j, 0);
        c4658p.f15649m = null;
        c4658p.f15643g = false;
    }
}
