package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3291j implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39191b;

    public /* synthetic */ C3291j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39190a = r2
            r0.f39191b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r10) {
            r9 = this;
            r0 = 0
            java.lang.Object r1 = r9.f39191b
            int r9 = r9.f39190a
            switch(r9) {
                case 0: goto Lc4;
                case 1: goto Lbc;
                default: goto L8;
            }
        L8:
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            if (r9 != 0) goto Lbb
            r6 = r1
            com.apple.android.music.common.actionsheet.M r6 = (com.apple.android.music.common.actionsheet.M) r6
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r9 = r6.e1()
            java.lang.Integer r9 = r9.getSortSelection()
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r10 = r6.e1()
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r10.getContainer()
            if (r9 == 0) goto Lb8
            if (r10 == 0) goto Lb8
            int r4 = r9.intValue()
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r9 = r6.e1()
            java.lang.Integer r9 = r9.getSortDescriptor()
            if (r9 != 0) goto L36
            goto L3c
        L36:
            int r9 = r9.intValue()
            if (r4 == r9) goto L40
        L3c:
            N6.l$b r9 = N6.l.b.ASCENDING_ORDER
        L3e:
            r5 = r9
            goto L5b
        L40:
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel r9 = r6.e1()
            java.lang.Integer r9 = r9.getSortOrdering()
            N6.l$b r1 = N6.l.b.ASCENDING_ORDER
            int r2 = r1.ordinal()
            if (r9 != 0) goto L51
            goto L5a
        L51:
            int r9 = r9.intValue()
            if (r9 != r2) goto L5a
            N6.l$b r9 = N6.l.b.DESCENDING_ORDER
            goto L3e
        L5a:
            r5 = r1
        L5b:
            java.lang.Long r9 = r10.getPersistentId()
            r1 = 0
            if (r9 != 0) goto L64
            goto L6c
        L64:
            long r7 = r9.longValue()
            int r9 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r9 == 0) goto Lbb
        L6c:
            java.lang.Long r9 = r10.getPersistentId()
            if (r9 == 0) goto Lbb
            com.apple.android.medialibrary.library.MediaLibrary$e r9 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            java.lang.Long r10 = r10.getPersistentId()
            if (r10 == 0) goto L80
            long r1 = r10.longValue()
        L80:
            r10 = r3
            M6.d r3 = new M6.d
            r3.<init>(r9, r10, r1)
            androidx.lifecycle.C r9 = r6.getViewLifecycleOwner()
            java.lang.String r10 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            androidx.lifecycle.x r9 = E.a.g(r9)
            Xj.c r10 = Nj.Y.f13596a
            Xj.b r10 = Xj.b.f26480b
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.common.actionsheet.N r2 = new com.apple.android.music.common.actionsheet.N
            r2.<init>(r1)
            ei.e r10 = r10.plus(r2)
            com.apple.android.music.common.actionsheet.O r2 = new com.apple.android.music.common.actionsheet.O
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            r1 = 2
            Nj.J0 r9 = Nj.C1699g.c(r9, r10, r0, r2, r1)
            C9.k r10 = new C9.k
            r0 = 9
            r10.<init>(r6, r0)
            r9.G(r10)
            goto Lbb
        Lb8:
            com.apple.android.music.utils.ExtensionsKt.w(r6)
        Lbb:
            return
        Lbc:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel) r1
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r10
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.g(r1, r10)
            return
        Lc4:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            r10.getClass()
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r1
            boolean r9 = r1.f38621M
            if (r9 != 0) goto Ld0
            goto L104
        Ld0:
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r9 = r1.w1()
            m7.f r9 = r9.getColorScheme()
            if (r9 != 0) goto Le0
            int r9 = p258m7.f.f65148k
            m7.f r9 = m7.f.a.d()
        Le0:
            r10 = 0
            r1.u1(r9, r10)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r9 = r1.f38637h
            java.lang.String r10 = "albumPageController"
            if (r9 == 0) goto L109
            r9.clearCachedHeader()
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r9 = r1.f38637h
            if (r9 == 0) goto L105
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r10 = r1.w1()
            com.apple.android.music.mediaapi.models.Album r10 = r10.getData()
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r0 = r1.w1()
            java.util.Set r0 = r0.getSelectedItemIds()
            r9.setData(r10, r0)
        L104:
            return
        L105:
            kotlin.jvm.internal.l.m(r10)
            throw r0
        L109:
            kotlin.jvm.internal.l.m(r10)
            throw r0
    }
}
