package J4;

import p509z3.C7059w;

/* JADX INFO: renamed from: J4.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1457r3 implements i4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C7059w f8982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8983b;

    public /* synthetic */ C1457r3(C7059w c7059w, boolean z10) {
        this.f8982a = c7059w;
        this.f8983b = z10;
    }

    @Override // J4.i4.f
    public final Object g(G2 g10, C1452q2.e eVar, int i10) {
        Uf.l0 l0VarE = Uf.E.E(this.f8982a);
        boolean z10 = this.f8983b;
        return g10.x(eVar, l0VarE, z10 ? -1 : g10.f8095t.Z(), z10 ? com.google.android.exoplayer2.C.TIME_UNSET : g10.f8095t.getCurrentPosition());
    }
}
