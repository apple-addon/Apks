package com.apple.android.music.library3;

/* JADX INFO: renamed from: com.apple.android.music.library3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3709s implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f44772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f44774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f44775e;

    public C3709s(com.apple.android.music.mediaapi.models.MediaEntity r1, boolean r2, com.apple.android.music.library3.LibraryComposeContentFragment r3, int r4, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5) {
            r0 = this;
            r0.<init>()
            r0.f44771a = r1
            r0.f44772b = r2
            r0.f44773c = r3
            r0.f44774d = r4
            r0.f44775e = r5
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r14 = this;
            int r0 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r14.f44771a
            r0.getTitle()
            r0.getId()
            r0.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r0.getLibraryAttributes()
            if (r1 == 0) goto L16
            r1.getPinAction()
        L16:
            boolean r1 = r14.f44772b
            if (r1 != 0) goto L1a6
            float r1 = com.apple.android.music.library3.librarypin.l.f44711a
            com.apple.android.music.library3.LibraryComposeContentFragment r1 = r14.f44773c
            java.lang.String r2 = "library / pins"
            r1.setPlayActivityFeatureName(r2)
            com.apple.android.music.library.model.LibraryState r3 = r1.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_PINS
            if (r3 != r4) goto L2d
            goto L1a6
        L2d:
            android.content.Context r5 = r1.requireContext()
            java.lang.String r3 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r5, r3)
            r3 = 1
            com.apple.android.music.common.t0 r4 = r1.z1(r3)
            int r6 = r0.getContentType()
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r7 = r14.f44775e
            r8 = 0
            r9 = 0
            int r14 = r14.f44774d
            r10 = 3
            if (r6 == r3) goto L57
            int r6 = r0.getContentType()
            r11 = 36
            if (r6 == r11) goto L57
            int r6 = r0.getContentType()
            r11 = 2
            if (r6 != r11) goto L5a
        L57:
            r12 = r7
            goto L157
        L5a:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r0.getLibraryAttributes()
            if (r4 == 0) goto L69
            int r4 = r4.getPinAction()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L6a
        L69:
            r4 = r9
        L6a:
            if (r4 != 0) goto L6e
        L6c:
            r12 = r7
            goto Lb8
        L6e:
            int r6 = r4.intValue()
            if (r6 != r3) goto L6c
            boolean r4 = com.apple.android.music.library3.librarypin.LibraryPinKt.g(r0)
            if (r4 != 0) goto L7f
            r1.D1()
            goto L1a6
        L7f:
            com.apple.android.music.model.CollectionItemView r4 = r0.toCollectionItemView(r9, r3)
            com.apple.android.music.library2.LibraryViewModel r1 = r1.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            boolean r6 = r4 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r6 == 0) goto L93
            com.apple.android.music.library3.librarypin.LibraryPinKt.h(r4, r8, r5, r1)
            goto L9a
        L93:
            F9.a r1 = com.apple.android.music.library3.librarypin.LibraryPinKt.c(r1)
            com.apple.android.music.player.L0.N(r4, r1, r5, r3, r2)
        L9a:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            r12 = r7
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r8 = r0.getId()
            java.util.ArrayList r10 = com.apple.android.music.library3.librarypin.LibraryPinKt.e(r0, r14, r12)
            int r14 = r0.getContentType()
            java.util.HashMap r11 = com.apple.android.music.common.actionsheet.C3413e.x0(r14)
            java.lang.String r13 = "contextualAction"
            r9 = 0
            r12 = 0
            com.apple.android.music.metrics.b.u(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto L1a6
        Lb8:
            if (r4 != 0) goto Lbb
            goto L108
        Lbb:
            int r6 = r4.intValue()
            if (r6 != r11) goto L108
            boolean r4 = com.apple.android.music.library3.librarypin.LibraryPinKt.g(r0)
            if (r4 != 0) goto Lcc
            r1.D1()
            goto L1a6
        Lcc:
            com.apple.android.music.model.CollectionItemView r4 = r0.toCollectionItemView(r9, r3)
            com.apple.android.music.library2.LibraryViewModel r1 = r1.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r1 = r1.getCurrentLibraryState()
            boolean r6 = r4 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r6 == 0) goto Le0
            com.apple.android.music.library3.librarypin.LibraryPinKt.h(r4, r3, r5, r1)
            goto Leb
        Le0:
            com.apple.android.music.model.CollectionItemView r4 = r0.toCollectionItemView(r9)
            F9.a r1 = com.apple.android.music.library3.librarypin.LibraryPinKt.c(r1)
            com.apple.android.music.player.L0.K(r4, r1, r5, r3, r2)
        Leb:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r8 = r0.getId()
            java.util.ArrayList r10 = com.apple.android.music.library3.librarypin.LibraryPinKt.e(r0, r14, r12)
            int r14 = r0.getContentType()
            java.util.HashMap r11 = com.apple.android.music.common.actionsheet.C3413e.x0(r14)
            java.lang.String r13 = "contextualAction"
            r9 = 0
            r12 = 0
            com.apple.android.music.metrics.b.u(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto L1a6
        L108:
            if (r4 != 0) goto L10c
            goto L1a6
        L10c:
            int r2 = r4.intValue()
            if (r2 != r10) goto L1a6
            h9.a r2 = r1.f44386T
            if (r2 == 0) goto L11c
            boolean r4 = r1.isDownloadedMusicMode()
            r2.f59090W = r4
        L11c:
            h9.a r2 = r1.f44386T
            if (r2 == 0) goto L126
            boolean r4 = r1.isDownloadedMusicMode()
            r2.f59093Z = r4
        L126:
            h9.a r2 = r1.f44386T
            if (r2 == 0) goto L12e
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            r2.f59095b0 = r4
        L12e:
            if (r2 == 0) goto L13b
            com.apple.android.music.model.CollectionItemView r3 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r0, r9, r3, r9)
            android.view.View r1 = r1.requireView()
            r2.a0(r3, r1, r8, r9)
        L13b:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r8 = r0.getId()
            java.util.ArrayList r10 = com.apple.android.music.library3.librarypin.LibraryPinKt.e(r0, r14, r12)
            int r14 = r0.getContentType()
            java.util.HashMap r11 = com.apple.android.music.common.actionsheet.C3413e.x0(r14)
            java.lang.String r13 = "contextualAction"
            r9 = 0
            r12 = 0
            com.apple.android.music.metrics.b.u(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto L1a6
        L157:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r0.getLibraryAttributes()
            if (r2 == 0) goto L166
            int r2 = r2.getPinAction()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L167
        L166:
            r2 = r9
        L167:
            if (r2 != 0) goto L16a
            goto L19a
        L16a:
            int r6 = r2.intValue()
            if (r6 != r3) goto L19a
            android.view.View r1 = r1.requireView()
            java.lang.String r2 = "requireView(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.library2.m r4 = (com.apple.android.music.library2.C3655m) r4
            r4.j(r0, r1, r8, r9)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r8 = r0.getId()
            java.util.ArrayList r10 = com.apple.android.music.library3.librarypin.LibraryPinKt.e(r0, r14, r12)
            int r14 = r0.getContentType()
            java.util.HashMap r11 = com.apple.android.music.common.actionsheet.C3413e.x0(r14)
            java.lang.String r13 = "contextualAction"
            r9 = 0
            r12 = 0
            com.apple.android.music.metrics.b.u(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto L1a6
        L19a:
            if (r2 != 0) goto L19d
            goto L1a6
        L19d:
            int r1 = r2.intValue()
            if (r1 != r10) goto L1a6
            com.apple.android.music.library3.librarypin.LibraryPinKt.d(r0, r4, r5, r14, r12)
        L1a6:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
