package S;

/* JADX INFO: renamed from: S.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2056d1 extends O0.i.c implements p291o1.B0 {

    /* JADX INFO: renamed from: S.d1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends S.AbstractC2056d1 {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public p252m1.C5461o f18730L;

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
                S.a$a r1 = new S.a$a
                m1.o r0 = r0.f18730L
                r1.<init>(r0)
                S.F$a r0 = new S.F$a
                r0.<init>(r1)
                r2.f18703c = r0
                return r2
        }
    }
}
