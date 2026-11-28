package com.apple.android.medialibrary.results;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends com.apple.android.medialibrary.results.l {
    public static com.apple.android.medialibrary.results.f o(com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr r2, boolean r3, java.lang.String r4) {
            com.apple.android.medialibrary.results.f r0 = new com.apple.android.medialibrary.results.f
            com.apple.android.medialibrary.results.l$a r1 = com.apple.android.medialibrary.results.l.a.ENTITIES
            if (r3 == 0) goto L8
            r3 = 0
            goto La
        L8:
            r3 = 128(0x80, float:1.8E-43)
        La:
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // com.apple.android.medialibrary.results.l
    public final synchronized B6.f a(int r4) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.h()     // Catch: java.lang.Throwable -> Lb8
            r1 = 0
            if (r0 != 0) goto Lca
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r0 = r3.m()     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r0 = r0.get()     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r4 = r0.getItemAtIdx(r4)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
            if (r4 == 0) goto Lb2
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r4.get()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 == 0) goto Lb2
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r4.get()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r0 = r0.type()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ITEM     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r2 = r2.a()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 != r2) goto L39
            B6.i r1 = B6.i.a(r4)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            goto Lb2
        L32:
            r0 = move-exception
            r1 = r4
            goto Lc4
        L36:
            r0 = move-exception
            goto Lbe
        L39:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ALBUM     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r2 = r2.a()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 != r2) goto L47
            B6.b r1 = B6.b.a(r4)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            goto Lb2
        L47:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_PLAYLIST     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r2 = r2.a()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 != r2) goto L54
            B6.k r1 = B6.k.a(r4)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            goto Lb2
        L54:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ARTIST     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r2 = r2.a()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 != r2) goto L62
            r0 = 0
            B6.c r1 = B6.c.a(r4, r0)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            goto Lb2
        L62:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ITEM_ARTIST     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r2 = r2.a()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 != r2) goto L70
            r0 = 1
            B6.c r1 = B6.c.a(r4, r0)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            goto Lb2
        L70:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_COMPOSER     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r2 = r2.a()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 != r2) goto L7d
            B6.e r1 = B6.e.a(r4)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            goto Lb2
        L7d:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_GENRE     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r2 = r2.a()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 != r2) goto L8a
            B6.g r1 = B6.g.a(r4)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            goto Lb2
        L8a:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_PERSON     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r2 = r2.a()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 != r2) goto L99
            B6.j r0 = new B6.j     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            r1 = r0
            goto Lb2
        L99:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_REACTION     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r2 = r2.a()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 != r2) goto La6
            B6.l r1 = B6.l.a(r4)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            goto Lb2
        La6:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r2 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_COLLABORATOR     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            int r2 = r2.a()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
            if (r0 != r2) goto Lb2
            B6.d r1 = B6.d.a(r4)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L36
        Lb2:
            if (r4 == 0) goto Lca
        Lb4:
            r4.deallocate()     // Catch: java.lang.Throwable -> Lb8
            goto Lca
        Lb8:
            r4 = move-exception
            goto Lcc
        Lba:
            r0 = move-exception
            goto Lc4
        Lbc:
            r0 = move-exception
            r4 = r1
        Lbe:
            r0.getMessage()     // Catch: java.lang.Throwable -> L32
            if (r4 == 0) goto Lca
            goto Lb4
        Lc4:
            if (r1 == 0) goto Lc9
            r1.deallocate()     // Catch: java.lang.Throwable -> Lb8
        Lc9:
            throw r0     // Catch: java.lang.Throwable -> Lb8
        Lca:
            monitor-exit(r3)
            return r1
        Lcc:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lb8
            throw r4
    }

    @Override // com.apple.android.medialibrary.results.l, Z6.c, Z6.f
    public final synchronized com.apple.android.music.model.CollectionItemView getItemAtIndex(int r5) {
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.h()     // Catch: java.lang.Throwable -> L11
            r1 = 0
            if (r0 != 0) goto Lf4
            com.apple.android.medialibrary.results.m r0 = r4.f37828d     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L14
            com.apple.android.music.model.CollectionItemView r0 = r0.b(r5)     // Catch: java.lang.Throwable -> L11
            goto L15
        L11:
            r5 = move-exception
            goto Lf6
        L14:
            r0 = r1
        L15:
            if (r0 != 0) goto Le6
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResultsPtr r2 = r4.m()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 == 0) goto Le1
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r3 = r2.get()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r3 == 0) goto Le1
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative$SVMediaLibraryQueryResults r2 = r2.get()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r1 = r2.getItemAtIdx(r5)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r1 == 0) goto Le1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 == 0) goto Le1
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r2 = r2.type()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ITEM     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 != r3) goto L4f
            com.apple.android.music.model.BasePlaybackItem r0 = C6.a.g(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto Ld8
        L49:
            r5 = move-exception
            goto Lee
        L4c:
            r5 = move-exception
            goto Le8
        L4f:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ALBUM     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 != r3) goto L71
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r1.get()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            r3 = 202(0xca, float:2.83E-43)
            int r2 = r2.get32BitNumericProperty(r3)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            r3 = 512(0x200, float:7.17E-43)
            if (r2 != r3) goto L6b
            com.apple.android.music.model.TvSeason r0 = C6.a.k(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto Ld8
        L6b:
            com.apple.android.music.model.Album r0 = C6.a.b(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto Ld8
        L71:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_PLAYLIST     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 != r3) goto L7e
            com.apple.android.music.model.Playlist r0 = C6.a.i(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto Ld8
        L7e:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ARTIST     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 != r3) goto L8b
            com.apple.android.music.model.ArtistCollectionItem r0 = C6.a.c(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto Ld8
        L8b:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_ITEM_ARTIST     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 != r3) goto L98
            com.apple.android.music.model.Show r0 = C6.a.l(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto Ld8
        L98:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_COMPOSER     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 != r3) goto La5
            com.apple.android.music.model.Composer r0 = C6.a.e(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto Ld8
        La5:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_GENRE     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 != r3) goto Lb2
            com.apple.android.music.model.Genre r0 = C6.a.f(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto Ld8
        Lb2:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_PERSON     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 != r3) goto Lbf
            com.apple.android.music.model.SocialProfile r0 = C6.a.h(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto Ld8
        Lbf:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_REACTION     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 != r3) goto Lcc
            com.apple.android.music.model.Reaction r0 = C6.a.j(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            goto Ld8
        Lcc:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance$a r3 = com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntityNativeInstance.a.ENTITY_TYPE_COLLABORATOR     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 != r3) goto Ld8
            com.apple.android.music.model.Collaborator r0 = C6.a.d(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
        Ld8:
            com.apple.android.medialibrary.results.m r2 = r4.f37828d     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
            if (r2 == 0) goto Le1
            if (r0 == 0) goto Le1
            r2.a(r5, r0)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4c
        Le1:
            if (r1 == 0) goto Le6
        Le3:
            r1.deallocate()     // Catch: java.lang.Throwable -> L11
        Le6:
            r1 = r0
            goto Lf4
        Le8:
            r5.getMessage()     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto Le6
            goto Le3
        Lee:
            if (r1 == 0) goto Lf3
            r1.deallocate()     // Catch: java.lang.Throwable -> L11
        Lf3:
            throw r5     // Catch: java.lang.Throwable -> L11
        Lf4:
            monitor-exit(r4)
            return r1
        Lf6:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            throw r5
    }
}
