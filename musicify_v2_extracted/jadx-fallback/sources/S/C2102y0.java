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
    public final java.lang.Object q(O1.c r1, java.lang.Object r2) {
            r0 = this;
            boolean r1 = r2 instanceof S.X0
            if (r1 == 0) goto L7
            S.X0 r2 = (S.X0) r2
            goto L8
        L7:
            r2 = 0
        L8:
            if (r2 != 0) goto L10
            S.X0 r2 = new S.X0
            r1 = 0
            r2.<init>(r1)
        L10:
            float r1 = r0.f18898L
            r2.f18701a = r1
            boolean r0 = r0.f18899M
            r2.f18702b = r0
            return r2
    }
}
