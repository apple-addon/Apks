package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3652j implements com.airbnb.epoxy.b0, androidx.fragment.app.M, p522zh.p, com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44260b;

    public /* synthetic */ C3652j(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f44259a = r1
            r0.f44260b = r2
            r0.<init>()
            return
    }

    @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a
    public void a(boolean r2) {
            r1 = this;
            java.lang.Object r0 = r1.f44259a
            int[] r0 = (int[]) r0
            java.lang.Object r1 = r1.f44260b
            java.util.concurrent.Semaphore r1 = (java.util.concurrent.Semaphore) r1
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin.L(r0, r1, r2)
            return
    }

    @Override // androidx.fragment.app.M
    public void b(java.lang.String r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            java.lang.String r0 = "s"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.hashCode()
            r1 = 733475211(0x2bb7f18b, float:1.3069974E-12)
            if (r0 == r1) goto L11
            goto L2a
        L11:
            java.lang.String r0 = "result_emojikeyboard"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L2a
            java.lang.String r3 = "emoji"
            java.lang.String r3 = r4.getString(r3)
            java.lang.Object r4 = r2.f44259a
            com.apple.android.music.player.fragment.PlayerSongViewFragment r4 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r4
            java.lang.Object r2 = r2.f44260b
            com.apple.android.music.player.viewmodel.EmojiBar r2 = (com.apple.android.music.player.viewmodel.EmojiBar) r2
            r4.W1(r2, r3)
        L2a:
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.f0 r2 = (com.apple.android.music.C3589f0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f44259a
            com.apple.android.music.library2.LibraryMainContentEpoxyController r0 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r0
            java.lang.Object r1 = r1.f44260b
            com.apple.android.music.f0 r1 = (com.apple.android.music.C3589f0) r1
            com.apple.android.music.library2.LibraryMainContentEpoxyController.k(r0, r1, r2, r3, r4)
            return
    }

    @Override // p522zh.p
    public void subscribe(p522zh.n r5) {
            r4 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            kb.k r1 = new kb.k
            Mh.a$a r5 = (Mh.a.C0120a) r5
            java.lang.Object r2 = r4.f44259a
            java.util.Collection r2 = (java.util.Collection) r2
            java.lang.Object r4 = r4.f44260b
            java.lang.String r4 = (java.lang.String) r4
            r3 = 0
            r1.<init>(r2, r4, r5, r3)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r3, r3, r1, r4)
            kb.i r0 = new kb.i
            r0.<init>(r4)
            r5.b(r0)
            return
    }
}
