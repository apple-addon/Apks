package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f43953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> f43955d;

    public O(com.apple.android.music.library.fragments.LibraryPinsFragment r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, p506z0.InterfaceC7000t0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r4) {
            r0 = this;
            r0.<init>()
            r0.f43952a = r1
            r0.f43953b = r2
            r0.f43954c = r3
            r0.f43955d = r4
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r12 = this;
            int r0 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            z0.t0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r12.f43955d
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            com.apple.android.music.library.fragments.LibraryPinsFragment r1 = r12.f43952a
            com.apple.android.music.library.LibraryPinsViewModel r2 = r1.z1()
            boolean r2 = r2.isEditMode()
            if (r2 == 0) goto L18
            goto L1b8
        L18:
            android.content.Context r3 = r1.getContext()
            if (r3 != 0) goto L20
            goto L1b8
        L20:
            androidx.lifecycle.C r2 = r1.getViewLifecycleOwner()
            androidx.lifecycle.u r2 = r2.getLifecycle()
            androidx.lifecycle.u$b r2 = r2.b()
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r2 = r2.a(r4)
            if (r2 != 0) goto L36
            goto L1b8
        L36:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r12.f43953b
            int r4 = r2.getContentType()
            int r12 = r12.f43954c
            r5 = 3
            r6 = 0
            r7 = 1
            r8 = 0
            if (r4 == r7) goto L166
            int r4 = r2.getContentType()
            r9 = 36
            if (r4 == r9) goto L166
            int r4 = r2.getContentType()
            r9 = 2
            if (r4 != r9) goto L55
            goto L166
        L55:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r2.getLibraryAttributes()
            if (r4 == 0) goto L64
            int r4 = r4.getPinAction()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L65
        L64:
            r4 = r8
        L65:
            java.lang.String r10 = "library / pins"
            if (r4 != 0) goto L6a
            goto Lbd
        L6a:
            int r11 = r4.intValue()
            if (r11 != r7) goto Lbd
            com.apple.android.music.model.CollectionItemView r4 = r2.toCollectionItemView(r8, r7)
            boolean r5 = com.apple.android.music.library3.librarypin.LibraryPinKt.g(r2)
            if (r5 != 0) goto L7f
            r1.B1()
            goto L1b8
        L7f:
            boolean r5 = r4 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r5 == 0) goto L8f
            com.apple.android.music.library2.LibraryViewModel r1 = r1.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            com.apple.android.music.library3.librarypin.LibraryPinKt.h(r4, r6, r3, r1)
            goto La0
        L8f:
            com.apple.android.music.library2.LibraryViewModel r1 = r1.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            F9.a r1 = com.apple.android.music.library3.librarypin.LibraryPinKt.c(r1)
            float r5 = com.apple.android.music.library3.librarypin.l.f44711a
            com.apple.android.music.player.L0.N(r4, r1, r3, r7, r10)
        La0:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r6 = r2.getId()
            java.util.ArrayList r8 = com.apple.android.music.library3.librarypin.LibraryPinKt.e(r2, r12, r0)
            int r12 = r2.getContentType()
            java.util.HashMap r9 = com.apple.android.music.common.actionsheet.C3413e.x0(r12)
            java.lang.String r11 = "contextualAction"
            r7 = 0
            r10 = 0
            com.apple.android.music.metrics.b.u(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L1b8
        Lbd:
            if (r4 != 0) goto Lc0
            goto L117
        Lc0:
            int r11 = r4.intValue()
            if (r11 != r9) goto L117
            com.apple.android.music.model.CollectionItemView r4 = r2.toCollectionItemView(r8, r7)
            boolean r5 = com.apple.android.music.library3.librarypin.LibraryPinKt.g(r2)
            if (r5 != 0) goto Ld5
            r1.B1()
            goto L1b8
        Ld5:
            boolean r5 = r4 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r5 == 0) goto Le5
            com.apple.android.music.library2.LibraryViewModel r1 = r1.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            com.apple.android.music.library3.librarypin.LibraryPinKt.h(r4, r7, r3, r1)
            goto Lfa
        Le5:
            com.apple.android.music.model.CollectionItemView r4 = r2.toCollectionItemView(r8)
            com.apple.android.music.library2.LibraryViewModel r1 = r1.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            F9.a r1 = com.apple.android.music.library3.librarypin.LibraryPinKt.c(r1)
            float r5 = com.apple.android.music.library3.librarypin.l.f44711a
            com.apple.android.music.player.L0.K(r4, r1, r3, r7, r10)
        Lfa:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r6 = r2.getId()
            java.util.ArrayList r8 = com.apple.android.music.library3.librarypin.LibraryPinKt.e(r2, r12, r0)
            int r12 = r2.getContentType()
            java.util.HashMap r9 = com.apple.android.music.common.actionsheet.C3413e.x0(r12)
            java.lang.String r11 = "contextualAction"
            r7 = 0
            r10 = 0
            com.apple.android.music.metrics.b.u(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L1b8
        L117:
            if (r4 != 0) goto L11b
            goto L1b8
        L11b:
            int r4 = r4.intValue()
            if (r4 != r5) goto L1b8
            h9.a r4 = r1.f43880y
            if (r4 == 0) goto L12b
            boolean r5 = r1.isDownloadedMusicMode()
            r4.f59090W = r5
        L12b:
            h9.a r4 = r1.f43880y
            if (r4 == 0) goto L135
            boolean r5 = r1.isDownloadedMusicMode()
            r4.f59093Z = r5
        L135:
            h9.a r4 = r1.f43880y
            if (r4 == 0) goto L13d
            com.apple.android.music.library.model.LibrarySections r5 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            r4.f59095b0 = r5
        L13d:
            if (r4 == 0) goto L14a
            com.apple.android.music.model.CollectionItemView r5 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r2, r8, r7, r8)
            android.view.View r1 = r1.requireView()
            r4.a0(r5, r1, r6, r8)
        L14a:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r6 = r2.getId()
            java.util.ArrayList r8 = com.apple.android.music.library3.librarypin.LibraryPinKt.e(r2, r12, r0)
            int r12 = r2.getContentType()
            java.util.HashMap r9 = com.apple.android.music.common.actionsheet.C3413e.x0(r12)
            java.lang.String r11 = "contextualAction"
            r7 = 0
            r10 = 0
            com.apple.android.music.metrics.b.u(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L1b8
        L166:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r2.getLibraryAttributes()
            if (r4 == 0) goto L175
            int r4 = r4.getPinAction()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L176
        L175:
            r4 = r8
        L176:
            if (r4 != 0) goto L179
            goto L1aa
        L179:
            int r9 = r4.intValue()
            if (r9 != r7) goto L1aa
            com.apple.android.music.library.fragments.U r4 = r1.f43879x
            if (r4 == 0) goto L18e
            com.apple.android.music.model.CollectionItemView r5 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r2, r8, r7, r8)
            android.view.View r1 = r1.requireView()
            r4.a0(r5, r1, r6, r8)
        L18e:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r6 = r2.getId()
            java.util.ArrayList r8 = com.apple.android.music.library3.librarypin.LibraryPinKt.e(r2, r12, r0)
            int r12 = r2.getContentType()
            java.util.HashMap r9 = com.apple.android.music.common.actionsheet.C3413e.x0(r12)
            java.lang.String r11 = "contextualAction"
            r7 = 0
            r10 = 0
            com.apple.android.music.metrics.b.u(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L1b8
        L1aa:
            if (r4 != 0) goto L1ad
            goto L1b8
        L1ad:
            int r4 = r4.intValue()
            if (r4 != r5) goto L1b8
            com.apple.android.music.library.fragments.U r1 = r1.f43879x
            com.apple.android.music.library3.librarypin.LibraryPinKt.d(r2, r1, r3, r12, r0)
        L1b8:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
