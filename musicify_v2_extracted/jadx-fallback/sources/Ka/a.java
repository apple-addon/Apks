package Ka;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public final class a extends com.apple.android.music.common.w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.content.Context f10739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.medialibrary.results.l f10740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.model.CommonHeaderCollectionItem f10742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10743g;

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r8) {
            r7 = this;
            com.apple.android.medialibrary.results.l r0 = r7.f10740d
            r1 = 0
            if (r0 == 0) goto Ld1
            int r2 = r7.f10741e
            if (r2 <= 0) goto Ld1
            if (r8 != 0) goto Le
            com.apple.android.music.model.CommonHeaderCollectionItem r7 = r7.f10742f
            return r7
        Le:
            r2 = 1
            int r8 = r8 - r2
            com.apple.android.music.model.CollectionItemView r8 = r0.getItemAtIndex(r8)
            long r3 = r8.getFileSize()
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r5
            r5 = 1024(0x400, double:5.06E-321)
            long r3 = r3 * r5
            android.content.Context r7 = r7.f10739c
            java.lang.String r0 = android.text.format.Formatter.formatFileSize(r7, r3)
            int r3 = r8.getContentType()
            r4 = 6
            r5 = 2131886128(0x7f120030, float:1.9406826E38)
            if (r3 != r4) goto L54
            boolean r3 = r8 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r3 == 0) goto L54
            android.content.res.Resources r7 = r7.getResources()
            r1 = r8
            com.apple.android.music.model.ArtistCollectionItem r1 = (com.apple.android.music.model.ArtistCollectionItem) r1
            int r2 = r1.getItemCount()
            int r3 = r1.getItemCount()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r7 = r7.getQuantityString(r5, r2, r3)
            r8.setSubTitle(r7)
            r1.setSecondarySubTitle(r0)
            return r8
        L54:
            int r3 = r8.getContentType()
            r4 = 27
            if (r3 != r4) goto L5e
            r3 = r2
            goto L5f
        L5e:
            r3 = 0
        L5f:
            boolean r4 = r8 instanceof com.apple.android.music.model.TvEpisode
            r3 = r3 & r4
            if (r3 == 0) goto L6b
            r7 = r8
            com.apple.android.music.model.TvEpisode r7 = (com.apple.android.music.model.TvEpisode) r7
            r7.setSecondarySubTitle(r0)
            return r8
        L6b:
            int r3 = r8.getContentType()
            r4 = 30
            if (r3 != r4) goto L7e
            boolean r3 = r8 instanceof com.apple.android.music.model.Movie
            if (r3 == 0) goto L7e
            r7 = r8
            com.apple.android.music.model.Movie r7 = (com.apple.android.music.model.Movie) r7
            r7.setSecondarySubTitle(r0)
            return r8
        L7e:
            int r3 = r8.getContentType()
            r4 = 2
            if (r3 != r4) goto L8c
            r7 = r8
            com.apple.android.music.model.MusicVideo r7 = (com.apple.android.music.model.MusicVideo) r7
            r7.setSecondarySubTitle(r0)
            return r8
        L8c:
            int r3 = r8.getContentType()
            r4 = 3
            if (r3 == r4) goto Laf
            int r3 = r8.getContentType()
            r4 = 5
            if (r3 != r4) goto L9b
            goto Laf
        L9b:
            int r7 = r8.getContentType()
            if (r7 != r2) goto Lae
            boolean r7 = r8 instanceof com.apple.android.music.model.Song
            if (r7 == 0) goto Lae
            r7 = r8
            com.apple.android.music.model.Song r7 = (com.apple.android.music.model.Song) r7
            r7.setSecondarySubTitle(r0)
            r8.setSubTitle(r1)
        Lae:
            return r8
        Laf:
            android.content.res.Resources r7 = r7.getResources()
            r1 = r8
            com.apple.android.music.model.AlbumCollectionItem r1 = (com.apple.android.music.model.AlbumCollectionItem) r1
            int r2 = r1.getDownloadedItemCount()
            int r3 = r1.getDownloadedItemCount()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r7 = r7.getQuantityString(r5, r2, r3)
            r8.setSubTitle(r7)
            r1.setSecondarySubTitle(r0)
            return r8
        Ld1:
            return r1
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r1 = this;
            com.apple.android.medialibrary.results.l r0 = r1.f10740d
            if (r0 == 0) goto L11
            boolean r0 = r0.h()
            if (r0 != 0) goto L11
            int r1 = r1.f10741e
            if (r1 <= 0) goto L11
            int r1 = r1 + 1
            return r1
        L11:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.w0
    public final boolean isEnabled() {
            r1 = this;
            boolean r0 = r1.f42691b
            if (r0 == 0) goto L12
            com.apple.android.medialibrary.results.l r0 = r1.f10740d
            boolean r0 = r0.h()
            if (r0 != 0) goto L12
            int r1 = r1.f10741e
            if (r1 <= 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final void n(com.apple.android.medialibrary.results.l r3) {
            r2 = this;
            r2.f10740d = r3
            r0 = 0
            if (r3 == 0) goto L23
            boolean r3 = r3.h()
            if (r3 != 0) goto L23
            r3 = 1
            r2.f10743g = r3
            com.apple.android.medialibrary.results.l r1 = r2.f10740d
            int r1 = r1.getItemCount()
            r2.f10741e = r1
            if (r1 != 0) goto L20
            com.apple.android.medialibrary.results.l r3 = r2.f10740d
            r3.release()
            r2.f42691b = r0
            return
        L20:
            r2.f42691b = r3
            return
        L23:
            r2.f42691b = r0
            return
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
            r0 = this;
            com.apple.android.medialibrary.results.l r0 = r0.f10740d
            if (r0 == 0) goto L7
            r0.release()
        L7:
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final void setTitle(java.lang.String r2) {
            r1 = this;
            com.apple.android.music.model.CommonHeaderCollectionItem r0 = new com.apple.android.music.model.CommonHeaderCollectionItem
            r0.<init>(r2)
            r1.f10742f = r0
            return
    }
}
