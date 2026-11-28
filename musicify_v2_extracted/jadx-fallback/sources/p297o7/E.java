package p297o7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class E extends com.apple.android.music.common.C3492t0 {
    public E(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public static F9.a G0(android.os.Bundle r8) {
            r0 = 0
            if (r8 == 0) goto La
            java.lang.String r1 = "intent_key_library_downloaded_music"
            boolean r1 = r8.getBoolean(r1)
            goto Lb
        La:
            r1 = r0
        Lb:
            if (r8 == 0) goto L14
            java.lang.String r2 = "launchMode"
            int r2 = r8.getInt(r2, r0)
            goto L15
        L14:
            r2 = r0
        L15:
            r3 = 1
            if (r2 != r3) goto L19
            goto L1a
        L19:
            r3 = r0
        L1a:
            if (r8 == 0) goto L25
            java.lang.String r2 = "intent_key_filter_by_entity"
            android.os.Parcelable r8 = r8.getParcelable(r2)
            F9.a r8 = (F9.a) r8
            goto L26
        L25:
            r8 = 0
        L26:
            if (r8 == 0) goto L2a
            int r0 = r8.f4104b
        L2a:
            r4 = 0
            if (r8 == 0) goto L31
            long r6 = r8.f4106d
            goto L32
        L31:
            r6 = r4
        L32:
            F9.a$b r8 = new F9.a$b
            r8.<init>()
            r8.f4110a = r1
            r8.f4114e = r3
            if (r0 <= 0) goto L45
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 <= 0) goto L45
            r8.f4111b = r0
            r8.f4113d = r6
        L45:
            F9.a r0 = new F9.a
            r0.<init>(r8)
            return r0
    }

    public final void F0(com.apple.android.music.model.CollectionItemView r3, boolean r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            gc.d r0 = p144gc.d.d()
            com.apple.android.music.common.activity.BaseActivity r1 = r2.K()
            r0.getClass()
            boolean r0 = p144gc.d.f(r1)
            if (r0 != 0) goto L23
            gc.d r3 = p144gc.d.d()
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            r3.getClass()
            p144gc.d.i(r2)
            return
        L23:
            if (r4 == 0) goto L2c
            com.apple.android.music.common.activity.BaseActivity r4 = r2.K()
            com.apple.android.music.metrics.b.r(r4, r3)
        L2c:
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            F9.o.a(r3, r2)
            return
    }

    public final void H0(com.apple.android.music.model.CollectionItemView r2, boolean r3) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            if (r3 == 0) goto Le
            com.apple.android.music.common.activity.BaseActivity r3 = r1.K()
            java.lang.String r0 = "button"
            com.apple.android.music.metrics.b.z(r3, r2, r0)
        Le:
            com.apple.android.music.common.activity.BaseActivity r1 = r1.K()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
            r3 = 28
            r0 = 0
            com.apple.android.music.download.controller.a.d(r1, r2, r0, r3)
            return
    }

    public final void I0(com.apple.android.music.mediaapi.models.MediaEntity r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.getId()
            r4.getType()
            r4.getPersistentId()
            java.lang.String r0 = "launch_mode"
            r1 = 0
            r5.getInt(r0, r1)
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 == 0) goto L21
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            boolean r2 = r2.isReady()
            goto L22
        L21:
            r2 = r1
        L22:
            if (r2 != 0) goto L2c
            com.apple.android.music.common.activity.BaseActivity r3 = r3.K()
            com.apple.android.music.common.r.u0(r3)
            return
        L2c:
            r4.getId()
            r4.getType()
            r4.getPersistentId()
            r5.getInt(r0, r1)
            boolean r2 = r4 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r2 == 0) goto L49
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r2 = r4
            com.apple.android.music.mediaapi.models.Playlist r2 = (com.apple.android.music.mediaapi.models.Playlist) r2
            r0.getClass()
            boolean r0 = com.apple.android.music.download.controller.a.o(r2)
            goto L56
        L49:
            int r0 = r5.getInt(r0, r1)
            com.apple.android.music.download.controller.a r2 = com.apple.android.music.download.controller.a.f43025a
            r2.getClass()
            boolean r0 = com.apple.android.music.download.controller.a.j(r4, r0)
        L56:
            r4.getId()
            r4.getType()
            r4.getPersistentId()
            r2 = 0
            if (r0 == 0) goto L6a
            com.apple.android.music.model.CollectionItemView r4 = r4.toCollectionItemView(r5)
            r3.t(r2, r4)
            return
        L6a:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r4.getLibraryAttributes()
            if (r5 == 0) goto L75
            boolean r5 = r5.getInMyLibrary()
            goto L76
        L75:
            r5 = r1
        L76:
            r4.getId()
            r4.getType()
            r4.getPersistentId()
            r0 = 1
            if (r5 == 0) goto L8a
            com.apple.android.music.model.CollectionItemView r4 = r4.toCollectionItemView(r2, r1)
            r3.H0(r4, r0)
            return
        L8a:
            com.apple.android.music.model.CollectionItemView r4 = r4.toCollectionItemView(r2)
            r3.F0(r4, r0)
            return
    }

    public final void J0(com.apple.android.music.mediaapi.models.MediaEntity r20, android.view.View r21, android.os.Bundle r22) {
            r19 = this;
            r0 = r20
            r1 = r22
            java.lang.String r2 = "item"
            kotlin.jvm.internal.l.g(r0, r2)
            boolean r2 = r0 instanceof com.apple.android.music.mediaapi.models.Playlist
            int r3 = r21.getId()
            java.lang.String r4 = "FavoriteSongs"
            r5 = 0
            r6 = 2131362216(0x7f0a01a8, float:1.8344206E38)
            java.lang.String r7 = "playType"
            java.lang.String r8 = "kind"
            java.lang.String r9 = "getContext(...)"
            if (r3 == r6) goto Lb2
            int r3 = r21.getId()
            r6 = 2131362219(0x7f0a01ab, float:1.8344212E38)
            if (r3 == r6) goto Lb2
            int r3 = r21.getId()
            r6 = 2131362217(0x7f0a01a9, float:1.8344208E38)
            if (r3 != r6) goto L31
            goto Lb2
        L31:
            int r3 = r21.getId()
            r6 = 2131362221(0x7f0a01ad, float:1.8344216E38)
            if (r3 == r6) goto L4c
            int r3 = r21.getId()
            r6 = 2131362223(0x7f0a01af, float:1.834422E38)
            if (r3 == r6) goto L4c
            int r3 = r21.getId()
            r6 = 2131362222(0x7f0a01ae, float:1.8344218E38)
            if (r3 != r6) goto L117
        L4c:
            com.apple.android.music.model.CollectionItemView r3 = r0.toCollectionItemView(r1)
            F9.a r1 = G0(r1)
            com.apple.android.music.common.activity.BaseActivity r6 = r19.K()
            kotlin.jvm.internal.l.f(r6, r9)
            com.apple.android.music.player.L0.K(r3, r1, r6, r2, r5)
            if (r2 == 0) goto L117
            com.apple.android.music.common.activity.BaseActivity r10 = r19.K()
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            int r3 = r0.getContentType()
            N8.c$c r5 = N8.c.Companion
            r5.getClass()
            java.lang.String r3 = N8.c.C0128c.a(r3)
            r1.put(r8, r3)
            java.lang.String r3 = "ShuffleAll"
            r1.put(r7, r3)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.HashMap r3 = com.apple.android.music.metrics.b.o(r0)
            r15.add(r3)
            java.lang.String r3 = r0.getId()
            if (r2 == 0) goto La2
            com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
            boolean r2 = r0.isFavoritePlaylist()
            if (r2 == 0) goto La2
            boolean r0 = r0.isPublic()
            if (r0 != 0) goto La2
            r13 = r4
            goto La3
        La2:
            r13 = r3
        La3:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.playlistDetail
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            r14 = 0
            r17 = 0
            java.lang.String r18 = "button"
            r16 = r1
            com.apple.android.music.metrics.b.u(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
        Lb2:
            com.apple.android.music.model.CollectionItemView r3 = r0.toCollectionItemView(r1)
            F9.a r1 = G0(r1)
            com.apple.android.music.common.activity.BaseActivity r6 = r19.K()
            kotlin.jvm.internal.l.f(r6, r9)
            com.apple.android.music.player.L0.N(r3, r1, r6, r2, r5)
            if (r2 == 0) goto L117
            com.apple.android.music.common.activity.BaseActivity r10 = r19.K()
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            int r3 = r0.getContentType()
            N8.c$c r5 = N8.c.Companion
            r5.getClass()
            java.lang.String r3 = N8.c.C0128c.a(r3)
            r1.put(r8, r3)
            java.lang.String r3 = "all"
            r1.put(r7, r3)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.HashMap r3 = com.apple.android.music.metrics.b.o(r0)
            r15.add(r3)
            java.lang.String r3 = r0.getId()
            if (r2 == 0) goto L108
            com.apple.android.music.mediaapi.models.Playlist r0 = (com.apple.android.music.mediaapi.models.Playlist) r0
            boolean r2 = r0.isFavoritePlaylist()
            if (r2 == 0) goto L108
            boolean r0 = r0.isPublic()
            if (r0 != 0) goto L108
            r13 = r4
            goto L109
        L108:
            r13 = r3
        L109:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.playlistDetail
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            r14 = 0
            r17 = 0
            java.lang.String r18 = "button"
            r16 = r1
            com.apple.android.music.metrics.b.u(r10, r11, r12, r13, r14, r15, r16, r17, r18)
        L117:
            return
    }

    public final void K0(com.apple.android.music.mediaapi.models.MediaEntity r12, android.os.Bundle r13) {
            r11 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r12.getLibraryAttributes()
            r1 = 0
            if (r0 == 0) goto Lc
            boolean r0 = r0.getInMyLibrary()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto L3b
            java.lang.Long r0 = r12.getPersistentId()
            r2 = 0
            if (r0 == 0) goto L1c
            long r4 = r0.longValue()
            goto L1d
        L1c:
            r4 = r2
        L1d:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L28
            r12.getTitle()
            r12.getId()
            return
        L28:
            com.apple.android.music.common.activity.BaseActivity r0 = r11.K()
            com.apple.android.music.model.CollectionItemView r2 = r12.toCollectionItemView(r13)
            com.apple.android.music.metrics.b.O(r0, r2)
            com.apple.android.music.model.CollectionItemView r12 = r12.toCollectionItemView(r13)
            r11.H0(r12, r1)
            return
        L3b:
            com.apple.android.music.common.activity.BaseActivity r2 = r11.K()
            com.apple.android.music.model.CollectionItemView r0 = r12.toCollectionItemView(r13)
            com.apple.android.music.metrics.b r3 = com.apple.android.music.metrics.b.INSTANCE
            java.lang.String r3 = "addTo"
            java.lang.String r4 = "Library"
            java.util.HashMap r8 = J3.B.b(r3, r4)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            java.lang.String r5 = r0.getId()
            r9 = 0
            java.lang.String r10 = "swipeMenu"
            r6 = 0
            r7 = 0
            com.apple.android.music.metrics.b.u(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            com.apple.android.music.model.CollectionItemView r12 = r12.toCollectionItemView(r13)
            r11.F0(r12, r1)
            return
    }

    public final void L0(com.apple.android.music.mediaapi.models.MediaEntity r11, com.apple.android.music.mediaapi.models.MediaEntity r12, android.view.View r13, int r14, android.os.Bundle r15) {
            r10 = this;
            java.lang.String r4 = "container"
            kotlin.jvm.internal.l.g(r11, r4)
            java.lang.String r4 = "item"
            kotlin.jvm.internal.l.g(r12, r4)
            java.lang.String r4 = "view"
            kotlin.jvm.internal.l.g(r13, r4)
            int r4 = r12.getContentType()
            r5 = 1
            if (r4 == r5) goto L21
            r5 = 2
            if (r4 == r5) goto L21
            r5 = 36
            if (r4 == r5) goto L21
            r10.j(r12, r13, r14, r15)
            return
        L21:
            com.apple.android.music.model.CollectionItemView r0 = r11.toCollectionItemView(r15)
            com.apple.android.music.model.CollectionItemView r1 = r12.toCollectionItemView(r15)
            F9.a r2 = G0(r15)
            com.apple.android.music.common.activity.BaseActivity r3 = r10.K()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            com.apple.android.music.player.L0 r4 = com.apple.android.music.player.L0.f45981a
            r4.getClass()
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 1
            r4 = r1
            r1 = r2
            r2 = r3
            r3 = r0
            r0 = r14
            com.apple.android.music.player.L0.r(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public final boolean M0(com.apple.android.music.mediaapi.models.MediaEntity r4, com.apple.android.music.mediaapi.models.MediaEntity r5, android.view.View r6, int r7, android.os.Bundle r8) {
            r3 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.common.actionsheet.J$a r6 = new com.apple.android.music.common.actionsheet.J$a
            r6.<init>()
            java.lang.Long r0 = r4.getPersistentId()
            if (r0 == 0) goto L1f
            long r0 = r0.longValue()
            goto L21
        L1f:
            r0 = -1
        L21:
            r6.f40805a = r0
            java.lang.String r0 = r4.getId()
            r6.f40806b = r0
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r4.toCollectionItemView(r0)
            boolean r1 = r0 instanceof com.apple.android.music.model.Playlist
            r2 = 0
            if (r1 == 0) goto L5b
            com.apple.android.music.model.Playlist r0 = (com.apple.android.music.model.Playlist) r0
            boolean r1 = r0.isSmart()
            if (r1 != 0) goto L5b
            boolean r1 = r0.isFolder()
            if (r1 != 0) goto L5b
            boolean r1 = r0.isSmartGenius()
            if (r1 != 0) goto L5b
            boolean r1 = r0.isOwner()
            if (r1 != 0) goto L53
            boolean r1 = r0.isCollaborative()
            if (r1 == 0) goto L5b
        L53:
            boolean r0 = r0.isEditable()
            if (r0 == 0) goto L5b
            r0 = 1
            goto L5c
        L5b:
            r0 = r2
        L5c:
            r6.f40808d = r0
            boolean r0 = r4 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r0 == 0) goto L69
            com.apple.android.music.mediaapi.models.Playlist r4 = (com.apple.android.music.mediaapi.models.Playlist) r4
            boolean r4 = r4.isFavoritePlaylist()
            goto L6a
        L69:
            r4 = r2
        L6a:
            r6.f40807c = r4
            r6.f40809e = r7
            com.apple.android.music.common.actionsheet.J r4 = r6.a()
            if (r8 != 0) goto L79
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
        L79:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r5.getLibraryAttributes()
            boolean r6 = r6 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r6 == 0) goto L95
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r5.getLibraryAttributes()
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes"
            kotlin.jvm.internal.l.e(r6, r0)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r6 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r6
            java.lang.String r6 = r6.getArtistId()
            java.lang.String r0 = "KEY_ARTIST_ID"
            r8.putString(r0, r6)
        L95:
            com.apple.android.music.model.CollectionItemView r5 = r5.toCollectionItemView(r8, r2)
            boolean r3 = r3.b0(r5, r7, r4)
            return r3
    }

    public final void N0(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            com.apple.android.music.common.activity.BaseActivity r0 = r3.K()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            java.lang.String r1 = "notes_dialog"
            java.lang.String r2 = ""
            if (r0 == 0) goto L3e
            int r0 = com.apple.android.music.collection.mediaapi.fragment.E.f38718a
            if (r4 != 0) goto L13
            r4 = r2
        L13:
            if (r5 != 0) goto L16
            r5 = r2
        L16:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.apple.android.music.collection.mediaapi.fragment.F$a r2 = com.apple.android.music.collection.mediaapi.fragment.F.f38723s
            r2.getClass()
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38725b
            r0.putString(r2, r5)
            java.lang.String r5 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38726c
            r0.putString(r5, r4)
            com.apple.android.music.collection.mediaapi.fragment.E r4 = new com.apple.android.music.collection.mediaapi.fragment.E
            r4.<init>()
            r4.setArguments(r0)
            com.apple.android.music.common.activity.BaseActivity r3 = r3.K()
            androidx.fragment.app.H r3 = r3.M()
            r4.show(r3, r1)
            return
        L3e:
            int r0 = com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment.f38708b
            if (r4 != 0) goto L43
            r4 = r2
        L43:
            if (r5 != 0) goto L46
            r5 = r2
        L46:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.apple.android.music.collection.mediaapi.fragment.F$a r2 = com.apple.android.music.collection.mediaapi.fragment.F.f38723s
            r2.getClass()
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38726c
            r0.putString(r2, r4)
            java.lang.String r4 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38725b
            r0.putString(r4, r5)
            com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment r4 = new com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment
            r4.<init>()
            r4.setArguments(r0)
            com.apple.android.music.common.activity.BaseActivity r3 = r3.K()
            androidx.fragment.app.H r3 = r3.M()
            r4.show(r3, r1)
            return
    }

    @Override // com.apple.android.music.common.r
    public final boolean Q() {
            r0 = this;
            r0 = 1
            return r0
    }
}
