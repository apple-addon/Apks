package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O extends Sh.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.model.ArtworkVariantType f40599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f40600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f40601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.TreeMap f40602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f40603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f40604h;

    public O(com.apple.android.music.model.CollectionItemView r2, com.apple.android.music.model.ArtworkVariantType r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            r0 = 0
            r1.f40603g = r0
            r1.f40604h = r0
            r2.getId()
            r2.getTitle()
            r1.f40600d = r2
            r1.f40599c = r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f40601e = r2
            java.util.TreeMap r2 = new java.util.TreeMap
            r2.<init>()
            r1.f40602f = r2
            return
    }

    @Override // zk.b
    public final void b() {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r0 = r1.f40600d
            r0.getId()
            r0.getTitle()
            r1.dispose()
            return
    }

    @Override // zk.b
    public final /* bridge */ /* synthetic */ void c(java.lang.Object r1) {
            r0 = this;
            com.apple.android.music.common.K r1 = (com.apple.android.music.common.K) r1
            r0.g(r1)
            return
    }

    public final void g(com.apple.android.music.common.K r13) {
            r12 = this;
            com.apple.android.music.model.CollectionItemView r0 = r12.f40600d
            r0.getId()
            r0.getTitle()
            java.util.ArrayList r1 = r12.f40601e
            java.util.Iterator r2 = r1.iterator()
            r3 = 0
            r4 = r3
        L10:
            boolean r5 = r2.hasNext()
            java.util.TreeMap r6 = r12.f40602f
            r7 = 1
            if (r5 == 0) goto L43
            java.lang.Object r5 = r2.next()
            com.apple.android.music.common.K r5 = (com.apple.android.music.common.K) r5
            long r8 = r5.f40487a
            long r10 = r13.f40487a
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 != 0) goto L40
            java.lang.String r5 = r13.f40490d
            if (r5 != 0) goto L2f
            boolean r8 = r13.f40492f
            if (r8 != 0) goto L40
        L2f:
            if (r5 == 0) goto L3b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.String r7 = r13.f40490d
            r6.put(r5, r7)
            goto L40
        L3b:
            int r5 = r12.f40603g
            int r5 = r5 + r7
            r12.f40603g = r5
        L40:
            int r4 = r4 + 1
            goto L10
        L43:
            r6.size()
            r1.size()
            int r2 = r6.size()
            int r4 = r12.f40603g
            int r2 = r2 + r4
            int r1 = r1.size()
            if (r2 != r1) goto L8f
            java.util.Objects.toString(r6)
            int r1 = r6.size()
            if (r1 != r7) goto L6f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Object r1 = r6.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.model.ArtworkVariantType r13 = r13.f40494h
            r0.setImageUrl(r1, r13)
            goto L8c
        L6f:
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L85
            java.util.Collection r13 = r6.values()
            java.lang.String[] r1 = new java.lang.String[r3]
            java.lang.Object[] r13 = r13.toArray(r1)
            java.lang.String[] r13 = (java.lang.String[]) r13
            r0.setImageUrls(r13)
            goto L8c
        L85:
            java.lang.String r1 = "error url"
            com.apple.android.music.model.ArtworkVariantType r13 = r13.f40494h
            r0.setImageUrl(r1, r13)
        L8c:
            r12.dispose()
        L8f:
            return
    }

    public final boolean h() {
            r4 = this;
            com.apple.android.music.model.CollectionItemView r0 = r4.f40600d
            boolean r1 = r0 instanceof com.apple.android.music.model.extensions.Delegator
            if (r1 == 0) goto Lc
            com.apple.android.music.model.extensions.Delegator r0 = (com.apple.android.music.model.extensions.Delegator) r0
            java.lang.Object r0 = r0.getDelegate()
        Lc:
            boolean r1 = r0 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r1 == 0) goto L20
            r1 = r0
            com.apple.android.music.model.PlaylistCollectionItem r1 = (com.apple.android.music.model.PlaylistCollectionItem) r1
            boolean r2 = r1.isOwner()
            if (r2 == 0) goto L20
            boolean r1 = r1.isHasCloudArtwork()
            if (r1 == 0) goto L20
            goto L30
        L20:
            boolean r1 = r0 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r1 == 0) goto L32
            com.apple.android.music.model.AlbumCollectionItem r0 = (com.apple.android.music.model.AlbumCollectionItem) r0
            long r0 = r0.getRepresentativeItemPersistentID()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L32
        L30:
            r4 = 0
            return r4
        L32:
            java.util.ArrayList r4 = r4.f40601e
            boolean r4 = r4.isEmpty()
            return r4
    }

    @Override // p522zh.o
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r0 = r1.f40600d
            r0.getId()
            r0.getTitle()
            java.util.Objects.toString(r2)
            r1.dispose()
            return
    }
}
