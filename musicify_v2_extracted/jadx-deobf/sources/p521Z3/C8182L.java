package p521Z3;

/* JADX INFO: renamed from: Z3.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8182L implements InterfaceC8202p {

    /* JADX INFO: renamed from: a */
    public final long f28387a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8202p f28388b;

    /* JADX INFO: renamed from: Z3.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C8209w {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC8176F f28389b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC8176F interfaceC8176F, InterfaceC8176F interfaceC8176F2) {
            super(interfaceC8176F);
            this.f28389b = interfaceC8176F2;
        }

        @Override // p521Z3.C8209w, p521Z3.InterfaceC8176F
        public final InterfaceC8176F.a getSeekPoints(long j10) {
            InterfaceC8176F.a seekPoints = this.f28389b.getSeekPoints(j10);
            C8177G c8177g = seekPoints.f28371a;
            long j11 = c8177g.f28376a;
            long j12 = C8182L.this.f28387a;
            C8177G c8177g2 = new C8177G(j11, c8177g.f28377b + j12);
            C8177G c8177g3 = seekPoints.f28372b;
            return new InterfaceC8176F.a(c8177g2, new C8177G(c8177g3.f28376a, c8177g3.f28377b + j12));
        }
    }

    public C8182L(long j10, InterfaceC8202p interfaceC8202p) {
        this.f28387a = j10;
        this.f28388b = interfaceC8202p;
    }

    @Override // p521Z3.InterfaceC8202p
    /* JADX INFO: renamed from: b */
    public final void mo5365b(InterfaceC8176F interfaceC8176F) {
        this.f28388b.mo5365b(new a(interfaceC8176F, interfaceC8176F));
    }

    @Override // p521Z3.InterfaceC8202p
    public final void endTracks() {
        this.f28388b.endTracks();
    }

    @Override // p521Z3.InterfaceC8202p
    public final InterfaceC8183M track(int i10, int i11) {
        return this.f28388b.track(i10, i11);
    }
}
