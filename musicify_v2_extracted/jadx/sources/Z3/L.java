package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L implements InterfaceC2808p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2808p f27992b;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ F f27993b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(F f10, F f11) {
            super(f10);
            this.f27993b = f11;
        }

        @Override // Z3.w, Z3.F
        public final F.a getSeekPoints(long j10) {
            F.a seekPoints = this.f27993b.getSeekPoints(j10);
            G g10 = seekPoints.f27975a;
            long j11 = g10.f27980a;
            long j12 = L.this.f27991a;
            G g11 = new G(j11, g10.f27981b + j12);
            G g12 = seekPoints.f27976b;
            return new F.a(g11, new G(g12.f27980a, g12.f27981b + j12));
        }
    }

    public L(long j10, InterfaceC2808p interfaceC2808p) {
        this.f27991a = j10;
        this.f27992b = interfaceC2808p;
    }

    @Override // Z3.InterfaceC2808p
    public final void b(F f10) {
        this.f27992b.b(new a(f10, f10));
    }

    @Override // Z3.InterfaceC2808p
    public final void endTracks() {
        this.f27992b.endTracks();
    }

    @Override // Z3.InterfaceC2808p
    public final M track(int i10, int i11) {
        return this.f27992b.track(i10, i11);
    }
}
