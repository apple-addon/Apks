package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g extends kotlin.jvm.internal.C5267k implements p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> {
    @Override // p308oi.l
    public final kotlin.Unit invoke(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r3 = r3.receiver
            com.apple.android.music.concerts.ConcertDetailsFragment r3 = (com.apple.android.music.concerts.ConcertDetailsFragment) r3
            int r0 = com.apple.android.music.concerts.ConcertDetailsFragment.f42721g
            r3.getClass()
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.posterItem
            int r1 = r1.ordinal()
            java.lang.String r2 = "KEY_ITEM_TARGET_TYPE_ORDINAL"
            r0.putInt(r2, r1)
            java.util.List r4 = Bd.c.l(r4)
            r1 = 0
            r3.onLockupClicked(r1, r4, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
