package com.apple.android.music.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr, java.lang.Exception>> f45315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ eightbitlab.com.blurview.BlurTarget f45316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.lyrics.StaticLyricsFragment f45317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f45318d;

    public d(androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr, java.lang.Exception>> r1, eightbitlab.com.blurview.BlurTarget r2, com.apple.android.music.lyrics.StaticLyricsFragment r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f45315a = r1
            r0.f45316b = r2
            r0.f45317c = r3
            r0.f45318d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r5, java.lang.Integer r6) {
            r4 = this;
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r6 = r6 & 3
            r0 = 2
            if (r6 != r0) goto L18
            boolean r6 = r5.j()
            if (r6 != 0) goto L14
            goto L18
        L14:
            r5.I()
            goto L65
        L18:
            androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr, java.lang.Exception>> r6 = r4.f45315a
            java.lang.Object r0 = r6.getValue()
            r1 = 0
            z0.t0 r6 = com.apple.android.music.library3.librarypin.j.f(r6, r0, r5, r1)
            r0 = 228686663(0xda17b47, float:9.952069E-31)
            r5.P(r0)
            java.lang.Object r0 = r5.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L3a
            ja.i0 r0 = p202ja.C5120i0.f60834a
            Qj.b0 r0 = p202ja.C5120i0.j()
            r5.t(r0)
        L3a:
            Qj.g r0 = (Qj.InterfaceC1832g) r0
            r5.J()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r2 = 48
            z0.t0 r0 = p333q3.b.b(r0, r1, r5, r2)
            z0.E1 r1 = Rb.n.f17006a
            eightbitlab.com.blurview.BlurTarget r2 = r4.f45316b
            z0.P0 r1 = r1.b(r2)
            com.apple.android.music.lyrics.c r2 = new com.apple.android.music.lyrics.c
            com.apple.android.music.lyrics.StaticLyricsFragment r3 = r4.f45317c
            java.lang.String r4 = r4.f45318d
            r2.<init>(r3, r4, r6, r0)
            r4 = 1309739499(0x4e1109eb, float:6.083366E8)
            r6 = 1
            H0.h r4 = H0.i.c(r4, r6, r2, r5)
            r6 = 56
            p506z0.F.a(r1, r4, r5, r6)
        L65:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
