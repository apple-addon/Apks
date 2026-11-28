package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3332x implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f39321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.Typed2EpoxyController f39322c;

    public /* synthetic */ C3332x(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r3) {
            r1 = this;
            r0 = 0
            r1.f39320a = r0
            r1.<init>()
            r1.f39321b = r2
            r1.f39322c = r3
            return
    }

    public /* synthetic */ C3332x(com.apple.android.music.songcredits.SongCreditsEpoxyController r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r1 = this;
            r0 = 1
            r1.f39320a = r0
            r1.<init>()
            r1.f39322c = r2
            r1.f39321b = r3
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            int r0 = r1.f39320a
            switch(r0) {
                case 0: goto L13;
                default: goto L5;
            }
        L5:
            com.apple.android.music.l1 r2 = (com.apple.android.music.C3617l1) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.airbnb.epoxy.Typed2EpoxyController r0 = r1.f39322c
            com.apple.android.music.songcredits.SongCreditsEpoxyController r0 = (com.apple.android.music.songcredits.SongCreditsEpoxyController) r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f39321b
            com.apple.android.music.songcredits.SongCreditsEpoxyController.g(r0, r1, r2, r3, r4)
            return
        L13:
            com.apple.android.music.v0 r2 = (com.apple.android.music.C4189v0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.f39321b
            com.airbnb.epoxy.Typed2EpoxyController r1 = r1.f39322c
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController r1 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController) r1
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.a(r0, r1, r2, r3, r4)
            return
    }
}
