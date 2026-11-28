package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3427s {
    public static final int a(int r7, int r8, int r9, int r10) {
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r1 = p202ja.Y.j()
            com.apple.android.medialibrary.library.MediaLibrary$b r2 = p202ja.Y.f60591C
            int r3 = r2.ordinal()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            O2.e$a<java.lang.Integer> r4 = p202ja.Y.f60590B
            java.lang.Object r1 = r1.d(r4, r3)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            com.apple.android.medialibrary.library.MediaLibrary$b[] r3 = com.apple.android.medialibrary.library.MediaLibrary.b.values()
            if (r1 < 0) goto L2a
            int r4 = r3.length
            if (r1 >= r4) goto L2a
            r2 = r3[r1]
        L2a:
            com.apple.android.medialibrary.library.MediaLibrary$b r1 = com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary
            r3 = 0
            r4 = 1
            if (r2 != r1) goto L32
            r1 = r4
            goto L33
        L32:
            r1 = r3
        L33:
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            com.apple.android.medialibrary.library.MediaLibrary$a r2 = p202ja.Y.f60593E
            int r5 = r2.ordinal()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            O2.e$a<java.lang.Integer> r6 = p202ja.Y.f60592D
            java.lang.Object r0 = r0.d(r6, r5)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            com.apple.android.medialibrary.library.MediaLibrary$a[] r5 = com.apple.android.medialibrary.library.MediaLibrary.a.values()
            if (r0 < 0) goto L5b
            int r6 = r5.length
            if (r0 >= r6) goto L5b
            r2 = r5[r0]
        L5b:
            com.apple.android.medialibrary.library.MediaLibrary$a r0 = com.apple.android.medialibrary.library.MediaLibrary.a.AddToFavoritesBehaviorAddToLibrary
            if (r2 != r0) goto L60
            r3 = r4
        L60:
            if (r1 == 0) goto L65
            if (r3 == 0) goto L65
            return r10
        L65:
            if (r3 == 0) goto L68
            return r9
        L68:
            if (r1 == 0) goto L6b
            return r8
        L6b:
            return r7
    }

    public static int b(com.apple.android.music.model.BaseContentItem r1, int r2, int r3, int r4) {
            boolean r0 = r1 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r0 == 0) goto L14
            com.apple.android.music.model.PlaylistCollectionItem r1 = (com.apple.android.music.model.PlaylistCollectionItem) r1
            boolean r0 = r1.isCollaborative()
            if (r0 == 0) goto L14
            boolean r1 = r1.isOwner()
            if (r1 == 0) goto L13
            return r2
        L13:
            return r3
        L14:
            return r4
    }

    public static java.lang.String c(com.apple.android.music.common.activity.BaseActivity r11, com.apple.android.music.model.BaseContentItem r12, boolean r13) {
            r0 = 42
            r1 = 33
            r2 = 30
            r3 = 27
            r4 = 14
            r5 = 5
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 1
            if (r13 == 0) goto L71
            int r13 = r12.getContentType()
            r10 = 2132018206(0x7f14041e, float:1.9674712E38)
            if (r13 == r9) goto L63
            if (r13 == r8) goto L5e
            if (r13 == r7) goto L4c
            if (r13 == r6) goto L3d
            if (r13 == r5) goto L4c
            if (r13 == r4) goto L5e
            if (r13 == r3) goto L38
            if (r13 == r2) goto L33
            if (r13 == r1) goto L2e
            if (r13 == r0) goto L63
            goto Lc9
        L2e:
            r10 = 2132018212(0x7f140424, float:1.9674724E38)
            goto Lc9
        L33:
            r10 = 2132018211(0x7f140423, float:1.9674722E38)
            goto Lc9
        L38:
            r10 = 2132018210(0x7f140422, float:1.967472E38)
            goto Lc9
        L3d:
            r13 = 2132018204(0x7f14041c, float:1.9674708E38)
            r0 = 2132018203(0x7f14041b, float:1.9674706E38)
            r1 = 2132018202(0x7f14041a, float:1.9674704E38)
            int r10 = b(r12, r0, r1, r13)
            goto Lc9
        L4c:
            r12 = 2132018198(0x7f140416, float:1.9674696E38)
            r13 = 2132018201(0x7f140419, float:1.9674702E38)
            r0 = 2132018199(0x7f140417, float:1.9674698E38)
            r1 = 2132018200(0x7f140418, float:1.96747E38)
            int r10 = a(r12, r13, r0, r1)
            goto Lc9
        L5e:
            r10 = 2132018214(0x7f140426, float:1.9674728E38)
            goto Lc9
        L63:
            r12 = 2132018208(0x7f140420, float:1.9674716E38)
            r13 = 2132018209(0x7f140421, float:1.9674718E38)
            r0 = 2132018207(0x7f14041f, float:1.9674714E38)
            int r10 = a(r10, r13, r0, r12)
            goto Lc9
        L71:
            int r13 = r12.getContentType()
            r10 = 2132018216(0x7f140428, float:1.9674732E38)
            if (r13 == r9) goto Lbc
            if (r13 == r8) goto Lb8
            if (r13 == r7) goto La7
            if (r13 == r6) goto L99
            if (r13 == r5) goto La7
            if (r13 == r4) goto Lb8
            if (r13 == r3) goto L95
            if (r13 == r2) goto L91
            if (r13 == r1) goto L8d
            if (r13 == r0) goto Lbc
            goto Lc9
        L8d:
            r10 = 2132018222(0x7f14042e, float:1.9674745E38)
            goto Lc9
        L91:
            r10 = 2132018221(0x7f14042d, float:1.9674743E38)
            goto Lc9
        L95:
            r10 = 2132018220(0x7f14042c, float:1.967474E38)
            goto Lc9
        L99:
            r13 = 2132018232(0x7f140438, float:1.9674765E38)
            r0 = 2132018194(0x7f140412, float:1.9674688E38)
            r1 = 2132018192(0x7f140410, float:1.9674684E38)
            int r10 = b(r12, r0, r1, r13)
            goto Lc9
        La7:
            r12 = 2132018228(0x7f140434, float:1.9674757E38)
            r13 = 2132018231(0x7f140437, float:1.9674763E38)
            r0 = 2132018229(0x7f140435, float:1.9674759E38)
            r1 = 2132018230(0x7f140436, float:1.967476E38)
            int r10 = a(r12, r13, r0, r1)
            goto Lc9
        Lb8:
            r10 = 2132018223(0x7f14042f, float:1.9674747E38)
            goto Lc9
        Lbc:
            r12 = 2132018218(0x7f14042a, float:1.9674736E38)
            r13 = 2132018219(0x7f14042b, float:1.9674738E38)
            r0 = 2132018217(0x7f140429, float:1.9674734E38)
            int r10 = a(r10, r13, r0, r12)
        Lc9:
            java.lang.String r11 = r11.getString(r10)
            java.lang.String r12 = "getString(...)"
            kotlin.jvm.internal.l.f(r11, r12)
            return r11
    }

    public static final void d(com.apple.android.music.model.BaseContentItem r6, com.apple.android.music.common.actionsheet.J r7) {
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = -1
            r1 = 0
            if (r7 == 0) goto L3b
            r2 = -1
            long r4 = r7.f40797b
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 == 0) goto L27
            boolean r0 = F9.o.s(r6)
            if (r0 != 0) goto L18
            goto L41
        L18:
            com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction r0 = new com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction
            r0.<init>(r6)
            r0.f2831c = r1
            int r6 = r7.f40800e
            r0.f2834f = r6
            r0.d()
            return
        L27:
            boolean r7 = F9.o.s(r6)
            if (r7 != 0) goto L2e
            goto L41
        L2e:
            com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction r7 = new com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction
            r7.<init>(r6)
            r7.f2831c = r1
            r7.f2834f = r0
            r7.d()
            return
        L3b:
            boolean r7 = F9.o.s(r6)
            if (r7 != 0) goto L42
        L41:
            return
        L42:
            com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction r7 = new com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction
            r7.<init>(r6)
            r7.f2831c = r1
            r7.f2834f = r0
            r7.d()
            return
    }

    public static final void e(com.apple.android.music.common.activity.BaseActivity r17, com.apple.android.music.model.BaseContentItem r18, boolean r19, com.apple.android.music.common.actionsheet.J r20, boolean r21, boolean r22) {
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            java.lang.String r5 = "activity"
            kotlin.jvm.internal.l.g(r0, r5)
            java.lang.String r5 = "item"
            kotlin.jvm.internal.l.g(r1, r5)
            boolean r5 = r1 instanceof com.apple.android.music.model.PlaylistCollectionItem
            r7 = 1
            if (r5 == 0) goto L24
            r8 = r1
            com.apple.android.music.model.PlaylistCollectionItem r8 = (com.apple.android.music.model.PlaylistCollectionItem) r8
            boolean r8 = r8.isFavoritesPlaylist()
            if (r8 == 0) goto L24
            r8 = r7
            goto L25
        L24:
            r8 = 0
        L25:
            boolean r9 = r1.isDownloaded()
            if (r9 == 0) goto L2f
            if (r22 != 0) goto L2f
            r9 = r7
            goto L30
        L2f:
            r9 = 0
        L30:
            boolean r10 = r1.isDownloaded()
            if (r10 != 0) goto L38
            if (r8 == 0) goto L63
        L38:
            com.apple.android.music.settings.services.MediaTransferService$b r10 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r11 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            if (r10 != r11) goto L63
            com.apple.android.music.download.g r1 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            com.apple.android.music.download.g r2 = com.apple.android.music.download.g.SDCARD
            if (r1 != r2) goto L48
            r1 = 2132018944(0x7f140700, float:1.9676209E38)
            goto L4b
        L48:
            r1 = 2132018942(0x7f1406fe, float:1.9676205E38)
        L4b:
            com.apple.android.music.commerce.fragments.b$c r2 = new com.apple.android.music.commerce.fragments.b$c
            r2.<init>()
            r3 = 2132018946(0x7f140702, float:1.9676213E38)
            java.lang.String r3 = r0.getString(r3)
            r2.f40223a = r3
            java.lang.String r1 = r0.getString(r1)
            r2.f40224b = r1
            r0.l0(r2)
            return
        L63:
            r10 = 2132019322(0x7f14087a, float:1.9676976E38)
            r11 = 2132017813(0x7f140295, float:1.9673915E38)
            r12 = 0
            if (r8 == 0) goto La7
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 2
            r3.<init>(r4)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r5 = r0.getString(r10)
            com.apple.android.music.common.actionsheet.r r6 = new com.apple.android.music.common.actionsheet.r
            r6.<init>(r0, r1, r2)
            r4.<init>(r5, r6)
            r3.add(r4)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r2 = r0.getString(r11)
            r1.<init>(r2, r12)
            com.apple.android.music.commerce.fragments.b$c r1 = I6.P.d(r3, r1)
            r2 = 2132019320(0x7f140878, float:1.9676972E38)
            java.lang.String r2 = r0.getString(r2)
            r1.f40224b = r2
            r1.f40225c = r3
            r1.f40226d = r7
            com.apple.android.music.commerce.fragments.b$e r2 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            if (r2 == 0) goto La3
            r1.f40228f = r2
        La3:
            r0.l0(r1)
            return
        La7:
            java.util.ArrayList r8 = new java.util.ArrayList
            r13 = 3
            r8.<init>(r13)
            com.apple.android.music.commerce.fragments.b$e r14 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            r15 = 42
            r6 = 5
            java.lang.String r12 = "getString(...)"
            r11 = 2131100725(0x7f060435, float:1.781384E38)
            if (r9 == 0) goto L15a
            java.lang.String r9 = c(r0, r1, r9)
            com.apple.android.music.commerce.fragments.b$e r14 = com.apple.android.music.commerce.fragments.C3368b.e.VERTICAL
            int r10 = r1.getContentType()
            if (r10 == r13) goto Lce
            int r10 = r1.getContentType()
            if (r10 != r6) goto Lcc
            goto Lce
        Lcc:
            r6 = 0
            goto Lcf
        Lce:
            r6 = r7
        Lcf:
            r10 = 2132019319(0x7f140877, float:1.967697E38)
            if (r6 != 0) goto L105
            int r6 = r1.getContentType()
            if (r6 == r7) goto L105
            int r6 = r1.getContentType()
            if (r6 != r15) goto Le1
            goto L105
        Le1:
            int r6 = r1.getContentType()
            r13 = 4
            r15 = 2132019318(0x7f140876, float:1.9676968E38)
            if (r6 != r13) goto Lf9
            if (r5 == 0) goto Lf7
            r5 = r1
            com.apple.android.music.model.PlaylistCollectionItem r5 = (com.apple.android.music.model.PlaylistCollectionItem) r5
            boolean r5 = r5.isCollaborative()
            if (r5 == 0) goto Lf7
            goto L105
        Lf7:
            r10 = r15
            goto L105
        Lf9:
            int r5 = r1.getContentType()
            r6 = 33
            if (r5 != r6) goto L102
            goto Lf7
        L102:
            r10 = 2132019322(0x7f14087a, float:1.9676976E38)
        L105:
            java.lang.String r5 = r0.getString(r10)
            kotlin.jvm.internal.l.f(r5, r12)
            com.apple.android.music.commerce.fragments.b$d r6 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.common.actionsheet.o r10 = new com.apple.android.music.common.actionsheet.o
            r10.<init>(r0, r1, r2)
            r6.<init>(r5, r10)
            int r2 = r0.getColor(r11)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6.f40231c = r2
            r8.add(r6)
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132018227(0x7f140433, float:1.9674755E38)
            java.lang.String r5 = r0.getString(r5)
            com.apple.android.music.common.actionsheet.p r6 = new com.apple.android.music.common.actionsheet.p
            r6.<init>(r3, r0, r1, r4)
            r2.<init>(r5, r6)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            int r1 = r1.getColor(r11)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.f40231c = r1
            r8.add(r2)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r2 = r0.getString(r2)
            r3 = 0
            r1.<init>(r2, r3)
            r8.add(r1)
            r12 = 0
            goto L1df
        L15a:
            int r2 = r1.getContentType()
            if (r2 == r7) goto L169
            int r2 = r1.getContentType()
            if (r2 != r15) goto L167
            goto L169
        L167:
            r2 = 0
            goto L16a
        L169:
            r2 = r7
        L16a:
            if (r5 == 0) goto L178
            r5 = r1
            com.apple.android.music.model.PlaylistCollectionItem r5 = (com.apple.android.music.model.PlaylistCollectionItem) r5
            boolean r5 = r5.isCollaborative()
            if (r5 == 0) goto L178
            r16 = r7
            goto L17a
        L178:
            r16 = 0
        L17a:
            r5 = 2132018224(0x7f140430, float:1.9674749E38)
            if (r16 == 0) goto L191
            r2 = 2132018193(0x7f140411, float:1.9674686E38)
            r6 = 2132018195(0x7f140413, float:1.967469E38)
            int r2 = b(r1, r6, r2, r5)
            java.lang.String r2 = r0.getString(r2)
            kotlin.jvm.internal.l.f(r2, r12)
            goto L1a6
        L191:
            if (r2 == 0) goto L195
        L193:
            r2 = 0
            goto L1a6
        L195:
            int r2 = r1.getContentType()
            if (r2 == r13) goto L193
            int r2 = r1.getContentType()
            if (r2 != r6) goto L1a2
            goto L193
        L1a2:
            java.lang.String r2 = r0.getString(r5)
        L1a6:
            java.lang.String r9 = c(r0, r1, r9)
            com.apple.android.music.commerce.fragments.b$d r5 = new com.apple.android.music.commerce.fragments.b$d
            r6 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r6 = r0.getString(r6)
            r10 = 0
            r5.<init>(r6, r10)
            com.apple.android.music.commerce.fragments.b$d r6 = new com.apple.android.music.commerce.fragments.b$d
            r10 = 2132018227(0x7f140433, float:1.9674755E38)
            java.lang.String r10 = r0.getString(r10)
            com.apple.android.music.common.actionsheet.q r12 = new com.apple.android.music.common.actionsheet.q
            r12.<init>(r3, r0, r1, r4)
            r6.<init>(r10, r12)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            int r1 = r1.getColor(r11)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6.f40231c = r1
            r8.add(r6)
            r8.add(r5)
            r12 = r2
        L1df:
            com.apple.android.music.commerce.fragments.b$c r1 = new com.apple.android.music.commerce.fragments.b$c
            r1.<init>()
            r1.f40223a = r12
            r1.f40224b = r9
            r1.f40225c = r8
            r1.f40226d = r7
            if (r14 == 0) goto L1f0
            r1.f40228f = r14
        L1f0:
            r0.l0(r1)
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.common.activity.BaseActivity r6, com.apple.android.music.model.BaseContentItem r7, boolean r8, boolean r9, int r10) {
            r10 = r10 & 16
            if (r10 == 0) goto L5
            r9 = 0
        L5:
            r4 = r9
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            e(r0, r1, r2, r3, r4, r5)
            return
    }

    public static final boolean g(com.apple.android.music.common.activity.BaseActivity r3, com.apple.android.music.mediaapi.models.MediaEntity r4, boolean r5, boolean r6) {
            r0 = 0
            r1 = 0
            if (r4 == 0) goto L9
            com.apple.android.music.model.CollectionItemView r4 = r4.toCollectionItemView(r1, r0)
            goto La
        L9:
            r4 = r1
        La:
            boolean r2 = r4 instanceof com.apple.android.music.model.BaseContentItem
            if (r2 == 0) goto L11
            r1 = r4
            com.apple.android.music.model.BaseContentItem r1 = (com.apple.android.music.model.BaseContentItem) r1
        L11:
            if (r3 == 0) goto L1d
            if (r1 != 0) goto L16
            goto L1d
        L16:
            r4 = 32
            f(r3, r1, r5, r6, r4)
            r3 = 1
            return r3
        L1d:
            java.util.Objects.toString(r3)
            java.util.Objects.toString(r1)
            return r0
    }
}
