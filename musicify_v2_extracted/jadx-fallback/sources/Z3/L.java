package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L implements Z3.InterfaceC2808p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3.InterfaceC2808p f27992b;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Z3.w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Z3.F f27993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Z3.L f27994c;

        public a(Z3.L r1, Z3.F r2, Z3.F r3) {
                r0 = this;
                r0.f27994c = r1
                r0.f27993b = r3
                r0.<init>(r2)
                return
        }

        @Override // Z3.w, Z3.F
        public final Z3.F.a getSeekPoints(long r9) {
                r8 = this;
                Z3.F r0 = r8.f27993b
                Z3.F$a r9 = r0.getSeekPoints(r9)
                Z3.F$a r10 = new Z3.F$a
                Z3.G r0 = new Z3.G
                Z3.G r1 = r9.f27975a
                long r2 = r1.f27980a
                Z3.L r8 = r8.f27994c
                long r4 = r8.f27991a
                long r6 = r1.f27981b
                long r6 = r6 + r4
                r0.<init>(r2, r6)
                Z3.G r8 = new Z3.G
                Z3.G r9 = r9.f27976b
                long r1 = r9.f27980a
                long r6 = r9.f27981b
                long r6 = r6 + r4
                r8.<init>(r1, r6)
                r10.<init>(r0, r8)
                return r10
        }
    }

    public L(long r1, Z3.InterfaceC2808p r3) {
            r0 = this;
            r0.<init>()
            r0.f27991a = r1
            r0.f27992b = r3
            return
    }

    @Override // Z3.InterfaceC2808p
    public final void b(Z3.F r2) {
            r1 = this;
            Z3.L$a r0 = new Z3.L$a
            r0.<init>(r1, r2, r2)
            Z3.p r1 = r1.f27992b
            r1.b(r0)
            return
    }

    @Override // Z3.InterfaceC2808p
    public final void endTracks() {
            r0 = this;
            Z3.p r0 = r0.f27992b
            r0.endTracks()
            return
    }

    @Override // Z3.InterfaceC2808p
    public final Z3.M track(int r1, int r2) {
            r0 = this;
            Z3.p r0 = r0.f27992b
            Z3.M r0 = r0.track(r1, r2)
            return r0
    }
}
