package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Dh.e, C3.C1004w.a, W0.i, Dh.g, com.airbnb.epoxy.d0, com.google.android.exoplayer2.util.Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5102b;

    public /* synthetic */ i(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5101a = r2
            r0.f5102b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f5101a
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            switch(r0) {
                case 0: goto L4a;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f5102b
            com.apple.android.music.utils.f r1 = (com.apple.android.music.utils.C4147f) r1
            android.content.Context r1 = r1.f51258a
            if (r1 == 0) goto L49
            java.util.Locale r1 = java.util.Locale.getDefault()
            if (r1 == 0) goto L28
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r1 = r1.getCountry()
            if (r1 == 0) goto L28
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r1 = r1.getCountry()
            goto L2a
        L28:
            java.lang.String r1 = ""
        L2a:
            boolean r2 = A.b.g()
            if (r2 == 0) goto L38
            lb.b r1 = D1.v.e()
            java.lang.String r1 = r1.k()
        L38:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Error when checking for app update with locale "
            r2.<init>(r0)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            p080dc.c.b(r1)
        L49:
            return
        L4a:
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "addDownloadableItem query operation resulted in ERROR "
            java.lang.Object r1 = r1.f5102b
            G8.x r1 = (G8.x) r1
            r1.k(r2)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r2) {
            r1 = this;
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r1 = r1.f5102b
            com.apple.android.music.common.N r1 = (com.apple.android.music.common.N) r1
            r1.getClass()
            r2.size()
            int r1 = r2.size()
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 <= r0) goto L21
            int r1 = r2.size()
            int r1 = r1 - r0
            int r0 = r2.size()
            java.util.List r2 = r2.subList(r1, r0)
        L21:
            java.util.Collections.reverse(r2)
            r2.size()
            java.util.List r2 = (java.util.List) r2
            Ih.j r1 = new Ih.j
            java.util.List r2 = (java.util.List) r2
            r1.<init>(r2)
            return r1
    }

    @Override // com.airbnb.epoxy.d0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.widget.CompoundButton r3, boolean r4, int r5) {
            r0 = this;
            com.apple.android.music.k0 r1 = (com.apple.android.music.C3613k0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f5102b
            com.apple.android.music.library2.LibraryMainContentEpoxyController r0 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r0
            com.apple.android.music.library2.LibraryMainContentEpoxyController.p(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f5102b
            com.apple.android.music.playback.player.PlayerTrackSelector r0 = (com.apple.android.music.playback.player.PlayerTrackSelector) r0
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.a(r0, r1)
            return r0
    }

    @Override // W0.i
    public double h(double r3) {
            r2 = this;
            java.lang.Object r2 = r2.f5102b
            W0.p r2 = (W0.p) r2
            double r0 = r2.f24724e
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L17
            double r0 = r2.f24721b
            double r0 = r0 * r3
            double r3 = r2.f24722c
            double r0 = r0 + r3
            double r2 = r2.f24720a
            double r2 = java.lang.Math.pow(r0, r2)
            return r2
        L17:
            double r0 = r2.f24723d
            double r0 = r0 * r3
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f5102b
            J4.m4 r0 = (J4.m4) r0
            z3.W r0 = r0.l
            r1.onVideoSizeChanged(r0)
            return
    }
}
