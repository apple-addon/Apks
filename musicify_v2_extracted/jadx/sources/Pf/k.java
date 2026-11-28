package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f15440b;

    public k(p pVar) {
        this.f15440b = pVar;
    }

    @Override // Pf.h
    public final void a() {
        p pVar = this.f15440b;
        if (pVar.f15457m != null) {
            pVar.f15447b.a("Unbind from service.", new Object[0]);
            pVar.f15446a.unbindService(pVar.l);
            pVar.f15452g = false;
            pVar.f15457m = null;
            pVar.l = null;
        }
        pVar.b();
    }
}
