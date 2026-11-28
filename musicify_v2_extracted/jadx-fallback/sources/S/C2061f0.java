package S;

/* JADX INFO: renamed from: S.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2061f0 extends O0.i.c implements p291o1.B0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public O0.e.a f18756L;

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
            O0.e$a r0 = r0.f18756L
            S.F$b r1 = new S.F$b
            r1.<init>(r0)
            r2.f18703c = r1
            return r2
    }
}
