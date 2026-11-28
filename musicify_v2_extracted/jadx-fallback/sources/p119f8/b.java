package p119f8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends androidx.recyclerview.widget.m.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z6.f f58001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z6.f f58002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f58005e;

    public b(Z6.f r1, Z6.f r2) {
            r0 = this;
            r0.<init>()
            r0.f58001a = r1
            r0.f58002b = r2
            r2 = 0
            r0.f58003c = r2
            if (r1 != 0) goto Ld
            goto L11
        Ld:
            int r2 = r1.getItemCount()
        L11:
            r0.f58004d = r2
            return
    }

    @Override // androidx.recyclerview.widget.m.b
    public final boolean a(int r7, int r8) {
            r6 = this;
            int r0 = r6.f58003c
            r1 = 1
            if (r7 < r0) goto L176
            int r0 = r6.f58004d
            if (r7 <= r0) goto Lb
            goto L176
        Lb:
            Z6.f r0 = r6.f58001a
            com.apple.android.music.model.CollectionItemView r7 = r0.getItemAtIndex(r7)
            Z6.f r0 = r6.f58002b
            com.apple.android.music.model.CollectionItemView r8 = r0.getItemAtIndex(r8)
            r0 = 0
            if (r7 != 0) goto L1f
            if (r8 != 0) goto L1f
            r6.f58005e = r1
            return r0
        L1f:
            if (r7 != 0) goto L23
            r2 = r1
            goto L24
        L23:
            r2 = r0
        L24:
            if (r8 != 0) goto L28
            r3 = r1
            goto L29
        L28:
            r3 = r0
        L29:
            r2 = r2 ^ r3
            if (r2 == 0) goto L2e
            goto L176
        L2e:
            boolean r2 = r7 instanceof com.apple.android.music.download.d.a
            if (r2 == 0) goto L39
            boolean r2 = r8 instanceof com.apple.android.music.download.d.a
            if (r2 == 0) goto L39
            r6.f58005e = r1
            return r0
        L39:
            boolean r2 = r7 instanceof com.apple.android.music.library.LibraryPrimaryViewModel.e
            if (r2 == 0) goto L44
            boolean r2 = r8 instanceof com.apple.android.music.library.LibraryPrimaryViewModel.e
            if (r2 == 0) goto L44
            r6.f58005e = r1
            return r0
        L44:
            boolean r2 = r7 instanceof com.apple.android.music.model.CommonHeaderCollectionItem
            if (r2 == 0) goto L4f
            boolean r2 = r8 instanceof com.apple.android.music.model.CommonHeaderCollectionItem
            if (r2 == 0) goto L4f
            r6.f58005e = r1
            return r0
        L4f:
            java.lang.String r2 = r7.getTitle()
            if (r2 == 0) goto L62
            java.lang.String r3 = r8.getTitle()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L62
            r6.f58005e = r1
            return r0
        L62:
            java.lang.String r2 = r7.getSubTitle()
            if (r2 == 0) goto L75
            java.lang.String r3 = r8.getSubTitle()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L75
            r6.f58005e = r1
            return r0
        L75:
            boolean r2 = r7 instanceof com.apple.android.music.model.PageModule
            if (r2 == 0) goto La1
            boolean r2 = r8 instanceof com.apple.android.music.model.PageModule
            if (r2 == 0) goto La1
            r2 = r7
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            r3 = r8
            com.apple.android.music.model.PageModule r3 = (com.apple.android.music.model.PageModule) r3
            java.util.List r4 = r2.getContentItems()
            int r4 = r4.size()
            java.util.List r5 = r3.getContentItems()
            int r5 = r5.size()
            if (r4 == r5) goto L98
            r6.f58005e = r1
            return r0
        L98:
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto La1
            r6.f58005e = r1
            return r0
        La1:
            java.lang.String r2 = r7.getImageUrl()
            if (r2 == 0) goto Lb4
            java.lang.String r3 = r8.getImageUrl()
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto Lb4
            r6.f58005e = r1
            return r0
        Lb4:
            if (r2 != 0) goto Lda
            java.lang.String r2 = r8.getImageUrl()
            if (r2 != 0) goto Lda
            java.lang.String r2 = r7.getArtworkToken()
            java.lang.String r3 = r8.getArtworkToken()
            if (r2 == 0) goto Lcf
            boolean r4 = r2.equals(r3)
            if (r4 != 0) goto Lcf
            r6.f58005e = r1
            return r0
        Lcf:
            if (r3 == 0) goto Lda
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto Lda
            r6.f58005e = r1
            return r0
        Lda:
            boolean r2 = r7.isHiddenOnSocialProfile()
            boolean r3 = r8.isHiddenOnSocialProfile()
            if (r3 == r2) goto Le7
            r6.f58005e = r1
            return r0
        Le7:
            boolean r2 = r7 instanceof com.apple.android.music.model.SocialProfile
            if (r2 == 0) goto L126
            boolean r2 = r8 instanceof com.apple.android.music.model.SocialProfile
            if (r2 == 0) goto L126
            r2 = r7
            com.apple.android.music.model.SocialProfile r2 = (com.apple.android.music.model.SocialProfile) r2
            com.apple.android.music.model.Artwork r2 = r2.artwork
            r3 = r8
            com.apple.android.music.model.SocialProfile r3 = (com.apple.android.music.model.SocialProfile) r3
            com.apple.android.music.model.Artwork r3 = r3.artwork
            if (r2 == 0) goto L10e
            if (r3 == 0) goto L10e
            java.lang.String r2 = r2.url
            if (r2 == 0) goto L119
            java.lang.String r3 = r3.url
            if (r3 == 0) goto L119
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L119
            r6.f58005e = r1
            return r0
        L10e:
            if (r2 != 0) goto L112
            if (r3 != 0) goto L116
        L112:
            if (r2 == 0) goto L119
            if (r3 != 0) goto L119
        L116:
            r6.f58005e = r1
            return r0
        L119:
            boolean r7 = r7.equals(r8)
            boolean r8 = r6.f58005e
            if (r8 != 0) goto L125
            if (r7 != 0) goto L125
            r6.f58005e = r1
        L125:
            return r7
        L126:
            boolean r2 = r7 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r2 == 0) goto L143
            boolean r2 = r8 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r2 == 0) goto L143
            r2 = r7
            com.apple.android.music.model.AlbumCollectionItem r2 = (com.apple.android.music.model.AlbumCollectionItem) r2
            long r2 = r2.getRepresentativeItemPersistentID()
            r4 = r8
            com.apple.android.music.model.AlbumCollectionItem r4 = (com.apple.android.music.model.AlbumCollectionItem) r4
            long r4 = r4.getRepresentativeItemPersistentID()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L143
            r6.f58005e = r1
            return r0
        L143:
            boolean r2 = r7 instanceof com.apple.android.music.common.w0
            if (r2 == 0) goto L15e
            boolean r2 = r8 instanceof com.apple.android.music.common.w0
            if (r2 == 0) goto L15e
            r2 = r7
            com.apple.android.music.common.w0 r2 = (com.apple.android.music.common.w0) r2
            r3 = r8
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            int r2 = r2.getItemCount()
            int r3 = r3.getItemCount()
            if (r2 == r3) goto L15e
            r6.f58005e = r1
            return r0
        L15e:
            boolean r2 = r7.isPlaying()
            boolean r3 = r8.isPlaying()
            if (r2 == r3) goto L169
            return r0
        L169:
            int r7 = r7.getLikeState()
            int r8 = r8.getLikeState()
            if (r7 == r8) goto L176
            r6.f58005e = r1
            return r0
        L176:
            return r1
    }

    @Override // androidx.recyclerview.widget.m.b
    public final boolean b(int r9, int r10) {
            r8 = this;
            int r0 = r8.f58003c
            r1 = 1
            if (r9 < r0) goto L97
            int r0 = r8.f58004d
            if (r9 <= r0) goto Lb
            goto L97
        Lb:
            Z6.f r0 = r8.f58001a
            com.apple.android.music.model.CollectionItemView r9 = r0.getItemAtIndex(r9)
            Z6.f r0 = r8.f58002b
            com.apple.android.music.model.CollectionItemView r10 = r0.getItemAtIndex(r10)
            r0 = 0
            if (r9 != 0) goto L1f
            if (r10 != 0) goto L1f
            r8.f58005e = r1
            return r0
        L1f:
            if (r9 == 0) goto L94
            if (r10 != 0) goto L25
            goto L94
        L25:
            java.lang.String r2 = r9.getId()
            if (r2 == 0) goto L44
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L44
            java.lang.String r3 = "0"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L44
            java.lang.String r3 = r10.getId()
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L44
            goto L97
        L44:
            long r3 = r9.getPersistentId()
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L57
            long r6 = r10.getPersistentId()
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L57
            goto L97
        L57:
            boolean r3 = r9 instanceof com.apple.android.music.model.PageModule
            if (r3 == 0) goto L7c
            boolean r3 = r10 instanceof com.apple.android.music.model.PageModule
            if (r3 == 0) goto L7c
            r3 = r9
            com.apple.android.music.model.PageModule r3 = (com.apple.android.music.model.PageModule) r3
            java.lang.String r3 = r3.getRecoId()
            if (r3 == 0) goto L7c
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L7c
            r4 = r10
            com.apple.android.music.model.PageModule r4 = (com.apple.android.music.model.PageModule) r4
            java.lang.String r4 = r4.getRecoId()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L7c
            goto L97
        L7c:
            if (r2 != 0) goto L91
            if (r5 != 0) goto L91
            java.lang.String r9 = r9.getTitle()
            if (r9 == 0) goto L91
            java.lang.String r10 = r10.getTitle()
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L91
            goto L97
        L91:
            r8.f58005e = r1
            return r0
        L94:
            r8.f58005e = r1
            return r0
        L97:
            return r1
    }

    @Override // androidx.recyclerview.widget.m.b
    public final int d() {
            r0 = this;
            Z6.f r0 = r0.f58002b
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.getItemCount()
            return r0
    }

    @Override // androidx.recyclerview.widget.m.b
    public final int e() {
            r0 = this;
            Z6.f r0 = r0.f58001a
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.getItemCount()
            return r0
    }
}
