package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q implements p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f43959b;

    public Q(com.apple.android.music.library.fragments.LibraryPinsFragment r1, android.content.Context r2) {
            r0 = this;
            r0.<init>()
            r0.f43958a = r1
            r0.f43959b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(com.apple.android.music.mediaapi.models.MediaEntity r11) {
            r10 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            java.lang.String r0 = "unpinItem"
            kotlin.jvm.internal.l.g(r11, r0)
            int r0 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            com.apple.android.music.library.fragments.LibraryPinsFragment r0 = r10.f43958a
            r0.A1(r11)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNPIN
            java.lang.String r4 = r11.getId()
            int r11 = r11.getContentType()
            java.util.HashMap r7 = com.apple.android.music.common.actionsheet.C3413e.x0(r11)
            android.content.Context r1 = r10.f43959b
            r8 = 0
            java.lang.String r9 = "contextualAction"
            r5 = 0
            r6 = 0
            com.apple.android.music.metrics.b.u(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
