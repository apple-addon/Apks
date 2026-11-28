package Pe;

import C3.C0984b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Le.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ve.l f15422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D f15423g;

    public j(Ve.l lVar, D d10) {
        this.f15422f = lVar;
        this.f15423g = d10;
    }

    @Override // Le.f
    public final void N0(Le.b bVar) {
        C0984b.m(bVar.f11695a, null, this.f15422f);
    }

    @Override // Le.f
    public final void c() {
        D d10 = this.f15423g;
        d10.f15404b.f15424a = false;
        d10.f15403a.f(d10.f15405c);
        ((Ve.l) d10.f15406d.f3372a).d(null);
    }
}
