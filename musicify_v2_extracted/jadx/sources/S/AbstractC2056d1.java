package S;

import p252m1.C5461o;

/* JADX INFO: renamed from: S.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2056d1 extends O0.i.c implements p291o1.B0 {

    /* JADX INFO: renamed from: S.d1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2056d1 {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public C5461o f18730L;

        @Override // p291o1.B0
        public final Object q(O1.c cVar, Object obj) {
            X0 x10 = obj instanceof X0 ? (X0) obj : null;
            if (x10 == null) {
                x10 = new X0(0);
            }
            x10.f18703c = new F.a(new AbstractC2045a.C0194a(this.f18730L));
            return x10;
        }
    }
}
