package com.apple.android.music.songcredits2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r7 = this;
            java.lang.Object r7 = r7.receiver
            com.apple.android.music.songcredits2.SongCreditsFragment r7 = (com.apple.android.music.songcredits2.SongCreditsFragment) r7
            int r0 = com.apple.android.music.songcredits2.SongCreditsFragment.f50525d
            androidx.lifecycle.d0 r0 = r7.f50527b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r0 = (com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel) r0
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getSongCreditsData()
            if (r0 != 0) goto L15
            goto L41
        L15:
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            r1 = 0
            r2 = 1
            com.apple.android.music.model.CollectionItemView r1 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r0, r1, r2, r1)
            java.lang.String r4 = "lyrics_contentitem"
            r3.putSerializable(r4, r1)
            java.lang.String r1 = com.apple.android.music.lyrics.StaticLyricsFragment.f45290H
            java.lang.String r0 = r0.getId()
            r3.putString(r1, r0)
            java.lang.String r0 = com.apple.android.music.lyrics.StaticLyricsFragment.f45292M
            r3.putBoolean(r0, r2)
            O4.w r1 = E1.M.g(r7)
            r2 = 2131364430(0x7f0a0a4e, float:1.8348697E38)
            r6 = 12
            r4 = 0
            r5 = 0
            M9.p.p(r1, r2, r3, r4, r5, r6)
        L41:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
