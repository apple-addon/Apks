package com.apple.android.music.songcredits2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r4 = this;
            java.lang.Object r4 = r4.receiver
            com.apple.android.music.songcredits2.SongCreditsFragment r4 = (com.apple.android.music.songcredits2.SongCreditsFragment) r4
            int r0 = com.apple.android.music.songcredits2.SongCreditsFragment.f50525d
            androidx.lifecycle.d0 r0 = r4.f50527b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r0 = (com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel) r0
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getSongCreditsData()
            if (r0 != 0) goto L15
            goto L29
        L15:
            r1 = 0
            com.apple.android.music.model.CollectionItemView r0 = r0.toCollectionItemView(r1)
            android.content.Context r4 = r4.requireContext()
            java.lang.String r2 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r2)
            r2 = 0
            android.util.Pair[] r3 = new android.util.Pair[r2]
            com.apple.android.music.player.L0.t(r0, r4, r2, r1, r3)
        L29:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
