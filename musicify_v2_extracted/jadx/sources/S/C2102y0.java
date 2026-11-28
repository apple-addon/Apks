package S;

/* JADX INFO: renamed from: S.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2102y0 extends O0.i.c implements p291o1.B0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f18898L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18899M;

    @Override // p291o1.B0
    public final Object q(O1.c cVar, Object obj) {
        X0 x10 = obj instanceof X0 ? (X0) obj : null;
        if (x10 == null) {
            x10 = new X0(0);
        }
        x10.f18701a = this.f18898L;
        x10.f18702b = this.f18899M;
        return x10;
    }
}
