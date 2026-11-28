package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f15443b;

    public n(o oVar) {
        this.f15443b = oVar;
    }

    @Override // Pf.h
    public final void a() {
        p pVar = this.f15443b.f15444a;
        pVar.f15447b.a("unlinkToDeath", new Object[0]);
        pVar.f15457m.asBinder().unlinkToDeath(pVar.f15455j, 0);
        pVar.f15457m = null;
        pVar.f15452g = false;
    }
}
