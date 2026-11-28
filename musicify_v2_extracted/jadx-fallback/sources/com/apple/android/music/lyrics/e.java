package com.apple.android.music.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr, java.lang.Exception>> f45319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ eightbitlab.com.blurview.BlurTarget f45320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.lyrics.StaticLyricsFragment f45321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f45322d;

    public e(androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr, java.lang.Exception>> r1, eightbitlab.com.blurview.BlurTarget r2, com.apple.android.music.lyrics.StaticLyricsFragment r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f45319a = r1
            r0.f45320b = r2
            r0.f45321c = r3
            r0.f45322d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r3 = this;
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r5 = r5 & 3
            r0 = 2
            if (r5 != r0) goto L18
            boolean r5 = r4.j()
            if (r5 != 0) goto L14
            goto L18
        L14:
            r4.I()
            goto L33
        L18:
            com.apple.android.music.lyrics.d r5 = new com.apple.android.music.lyrics.d
            androidx.lifecycle.H<kotlin.Pair<com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr, java.lang.Exception>> r0 = r3.f45319a
            com.apple.android.music.lyrics.StaticLyricsFragment r1 = r3.f45321c
            java.lang.String r2 = r3.f45322d
            eightbitlab.com.blurview.BlurTarget r3 = r3.f45320b
            r5.<init>(r0, r3, r1, r2)
            r3 = -1350879957(0xffffffffaf7b352b, float:-2.2847206E-10)
            r0 = 1
            H0.h r3 = H0.i.c(r3, r0, r5, r4)
            r5 = 48
            r1 = 0
            p036bc.e.b(r1, r3, r4, r5, r0)
        L33:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
