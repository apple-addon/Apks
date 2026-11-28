package p119f8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends androidx.recyclerview.widget.m.e<com.apple.android.music.model.CollectionItemView> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p119f8.c f58006a = null;

    static {
            f8.c r0 = new f8.c
            r0.<init>()
            p119f8.c.f58006a = r0
            return
    }

    public static boolean d(com.apple.android.music.model.CollectionItemView r6, com.apple.android.music.model.CollectionItemView r7) {
            r0 = 0
            if (r6 != 0) goto L7
            if (r7 != 0) goto L7
            goto Lc5
        L7:
            r1 = 1
            if (r6 != 0) goto Lc
            r2 = r1
            goto Ld
        Lc:
            r2 = r0
        Ld:
            if (r7 != 0) goto L11
            r3 = r1
            goto L12
        L11:
            r3 = r0
        L12:
            r2 = r2 ^ r3
            if (r2 == 0) goto L17
            goto Lc6
        L17:
            java.lang.String r2 = r6.getTitle()
            if (r2 == 0) goto L29
            java.lang.String r3 = r7.getTitle()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L29
            goto Lc5
        L29:
            java.lang.String r2 = r6.getSubTitle()
            if (r2 == 0) goto L3b
            java.lang.String r3 = r7.getSubTitle()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3b
            goto Lc5
        L3b:
            java.lang.String r2 = r6.getImageUrl()
            if (r2 == 0) goto L4d
            java.lang.String r3 = r7.getImageUrl()
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L4d
            goto Lc5
        L4d:
            if (r2 != 0) goto L6f
            java.lang.String r2 = r7.getImageUrl()
            if (r2 != 0) goto L6f
            java.lang.String r2 = r6.getArtworkToken()
            java.lang.String r3 = r7.getArtworkToken()
            if (r2 == 0) goto L66
            boolean r4 = r2.equals(r3)
            if (r4 != 0) goto L66
            goto Lc5
        L66:
            if (r3 == 0) goto L6f
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L6f
            goto Lc5
        L6f:
            boolean r2 = r6.isHiddenOnSocialProfile()
            boolean r3 = r7.isHiddenOnSocialProfile()
            if (r3 == r2) goto L7a
            goto Lc5
        L7a:
            boolean r2 = r6 instanceof com.apple.android.music.model.SocialProfile
            if (r2 == 0) goto L87
            boolean r2 = r7 instanceof com.apple.android.music.model.SocialProfile
            if (r2 == 0) goto L87
            boolean r6 = r6.equals(r7)
            return r6
        L87:
            boolean r2 = r6 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r2 == 0) goto La2
            boolean r2 = r7 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r2 == 0) goto La2
            r2 = r6
            com.apple.android.music.model.AlbumCollectionItem r2 = (com.apple.android.music.model.AlbumCollectionItem) r2
            long r2 = r2.getRepresentativeItemPersistentID()
            r4 = r7
            com.apple.android.music.model.AlbumCollectionItem r4 = (com.apple.android.music.model.AlbumCollectionItem) r4
            long r4 = r4.getRepresentativeItemPersistentID()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto La2
            goto Lc5
        La2:
            boolean r2 = r6 instanceof com.apple.android.music.common.w0
            if (r2 == 0) goto Lbb
            boolean r2 = r7 instanceof com.apple.android.music.common.w0
            if (r2 == 0) goto Lbb
            r2 = r6
            com.apple.android.music.common.w0 r2 = (com.apple.android.music.common.w0) r2
            r3 = r7
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            int r2 = r2.getItemCount()
            int r3 = r3.getItemCount()
            if (r2 == r3) goto Lbb
            goto Lc5
        Lbb:
            int r6 = r6.getLikeState()
            int r7 = r7.getLikeState()
            if (r6 == r7) goto Lc6
        Lc5:
            return r0
        Lc6:
            return r1
    }

    public static boolean e(com.apple.android.music.model.CollectionItemView r6, com.apple.android.music.model.CollectionItemView r7) {
            if (r6 != 0) goto L6
            if (r7 != 0) goto L6
            goto L79
        L6:
            if (r6 == 0) goto L79
            if (r7 != 0) goto Lc
            goto L79
        Lc:
            java.lang.String r0 = r6.getId()
            if (r0 == 0) goto L2b
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L2b
            java.lang.String r1 = "0"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L2b
            java.lang.String r1 = r7.getId()
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L2b
            goto L77
        L2b:
            long r1 = r6.getPersistentId()
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L3e
            long r4 = r7.getPersistentId()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L3e
            goto L77
        L3e:
            boolean r1 = r6 instanceof com.apple.android.music.model.PageModule
            if (r1 == 0) goto L63
            boolean r1 = r7 instanceof com.apple.android.music.model.PageModule
            if (r1 == 0) goto L63
            r1 = r6
            com.apple.android.music.model.PageModule r1 = (com.apple.android.music.model.PageModule) r1
            java.lang.String r1 = r1.getRecoId()
            if (r1 == 0) goto L63
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L63
            r2 = r7
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            java.lang.String r2 = r2.getRecoId()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L63
            goto L77
        L63:
            if (r0 != 0) goto L79
            if (r3 != 0) goto L79
            java.lang.String r6 = r6.getTitle()
            if (r6 == 0) goto L79
            java.lang.String r7 = r7.getTitle()
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L79
        L77:
            r6 = 1
            return r6
        L79:
            r6 = 0
            return r6
    }

    @Override // androidx.recyclerview.widget.m.e
    public final /* bridge */ /* synthetic */ boolean a(com.apple.android.music.model.CollectionItemView r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            boolean r0 = d(r1, r2)
            return r0
    }

    @Override // androidx.recyclerview.widget.m.e
    public final /* bridge */ /* synthetic */ boolean b(com.apple.android.music.model.CollectionItemView r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            boolean r0 = e(r1, r2)
            return r0
    }
}
