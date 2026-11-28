package H4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Z3.r, Tf.e, C3.C1004w.a, C3.InterfaceC0997o, com.google.android.exoplayer2.util.Predicate, com.airbnb.epoxy.g0 {
    public static java.lang.String b(int r0, android.content.Context r1, java.lang.String r2) {
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.l.f(r0, r2)
            return r0
    }

    public static p445vi.n c(java.lang.Class r1, java.lang.String r2, java.lang.String r3, int r4, kotlin.jvm.internal.H r5) {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            r0.<init>(r1, r2, r3, r4)
            vi.n r1 = r5.g(r0)
            return r1
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.n4 r1 = (J4.n4) r1
            r1.h0()
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            J3.K r0 = new J3.K
            C3.j r1 = (C3.InterfaceC0992j) r1
            r0.<init>(r1)
            return r0
    }

    @Override // Z3.r
    public Z3.InterfaceC2806n[] createExtractors() {
            r2 = this;
            H4.c r2 = new H4.c
            r2.<init>()
            r0 = 1
            Z3.n[] r0 = new Z3.InterfaceC2806n[r0]
            r1 = 0
            r0[r1] = r2
            return r0
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            q7.e r1 = (p337q7.e) r1
            q7.d$a r2 = (q7.d.a) r2
            com.apple.android.music.collection.mediaapi.controller.AddMusicSuggestionsEpoxyController.c(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(java.lang.Object r1) {
            r0 = this;
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.c(r1)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
