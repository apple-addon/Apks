package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements Z3.r, C3.C1004w.a, C3.InterfaceC0997o, Dh.h, com.google.android.exoplayer2.extractor.ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4674a;

    public /* synthetic */ I(int r1) {
            r0 = this;
            r0.f4674a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ I(J3.InterfaceC1328b.a r1, boolean r2) {
            r0 = this;
            r1 = 1
            r0.f4674a = r1
            r0.<init>()
            return
    }

    public static java.lang.String b(java.lang.StringBuilder r0, java.util.List r1, java.lang.String r2) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public static p445vi.j c(java.lang.Class r1, java.lang.String r2, java.lang.String r3, int r4, kotlin.jvm.internal.H r5) {
            kotlin.jvm.internal.r r0 = new kotlin.jvm.internal.r
            r0.<init>(r1, r2, r3, r4)
            vi.j r1 = r5.e(r0)
            return r1
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.n4 r1 = (J4.n4) r1
            r1.x()
            return
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r6 = this;
            r6 = 0
            G4.J r0 = new G4.J
            w4.n$a$a r3 = w4.n.a.f80233a
            C3.U r4 = new C3.U
            r1 = 0
            r4.<init>(r1)
            G4.i r5 = new G4.i
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            r5.<init>(r6, r1)
            r2 = 1
            r1 = 1
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = 1
            Z3.n[] r1 = new Z3.InterfaceC2806n[r1]
            r1[r6] = r0
            return r1
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor.a()
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f4674a
            switch(r0) {
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            z3.F$c r1 = (z3.F.c) r1
            r0 = 0
            r1.onVolumeChanged(r0)
            return
        Lc:
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // Dh.h
    public boolean test(java.lang.Object r1) {
            r0 = this;
            v6.c r1 = (p434v6.c) r1
            boolean r0 = com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.b(r1)
            return r0
    }
}
