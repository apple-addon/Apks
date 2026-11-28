package Ri;

/* JADX INFO: renamed from: Ri.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2036o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p288nj.m f18424c;

    public /* synthetic */ C2036o(Object obj, p288nj.m mVar, int i10) {
        this.f18422a = i10;
        this.f18423b = obj;
        this.f18424c = mVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f18422a) {
            case 0:
                Qi.i iVar = (Qi.i) this.f18423b;
                Qi.c cVar = iVar.f15907a;
                return p042bi.v.R0(cVar.f15895x.c(((C2042v) this.f18424c).f18433n, iVar));
            default:
                return p042bi.L.u(((sj.q.b) this.f18423b).f75761a.keySet(), ((p388sj.q) this.f18424c).o());
        }
    }
}
