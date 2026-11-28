package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f56545m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f56538e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f56538e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // p070d2.f
    public final void d(int i10) {
        if (this.f56543j) {
            return;
        }
        this.f56543j = true;
        this.f56540g = i10;
        for (d dVar : this.f56544k) {
            dVar.a(dVar);
        }
    }
}
