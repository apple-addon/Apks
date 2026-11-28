package O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f14388L;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f14389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O0.o f14390b;

        public a(p252m1.y0 r1, O0.o r2) {
                r0 = this;
                r0.f14389a = r1
                r0.f14390b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r3) {
                r2 = this;
                m1.y0$a r3 = (m1.y0.a) r3
                O0.o r0 = r2.f14390b
                float r0 = r0.f14388L
                m1.y0 r2 = r2.f14389a
                r1 = 0
                r3.h(r2, r1, r1, r0)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r2, p252m1.Z r3, long r4) {
            r1 = this;
            m1.y0 r3 = r3.z(r4)
            int r4 = r3.f65019a
            int r5 = r3.f65020b
            O0.o$a r0 = new O0.o$a
            r0.<init>(r3, r1)
            bi.y r1 = p042bi.y.f36259a
            m1.b0 r1 = r2.G0(r4, r5, r1, r0)
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ZIndexModifier(zIndex="
            r0.<init>(r1)
            float r2 = r2.f14388L
            r1 = 41
            java.lang.String r2 = H.C1151a.e(r0, r2, r1)
            return r2
    }
}
