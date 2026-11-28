package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f15849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ve.l<k> f15850b;

    public i(n nVar, Ve.l<k> lVar) {
        this.f15849a = nVar;
        this.f15850b = lVar;
    }

    @Override // Qg.m
    public final boolean a(Exception exc) {
        this.f15850b.c(exc);
        return true;
    }

    @Override // Qg.m
    public final boolean b(Sg.a aVar) {
        if (aVar.f() != Sg.c.a.REGISTERED || this.f15849a.a(aVar)) {
            return false;
        }
        String str = aVar.f20628d;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.f15850b.b(new a(str, aVar.f20630f, aVar.f20631g));
        return true;
    }
}
