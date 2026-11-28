package com.apple.android.music.storeapi.model.content;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/storeapi/model/content/UnknownContentItem;", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "id", "", "kind", "name", "url", "artwork", "Lcom/apple/android/music/storeapi/model/content/Artwork;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;)V", "getId", "()Ljava/lang/String;", "getKind", "getName", "getUrl", "getArtwork", "()Lcom/apple/android/music/storeapi/model/content/Artwork;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnknownContentItem extends com.apple.android.music.storeapi.model.content.ContentItem {
    private final com.apple.android.music.storeapi.model.content.Artwork artwork;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f50583id;
    private final java.lang.String kind;
    private final java.lang.String name;
    private final java.lang.String url;

    public UnknownContentItem() {
            r8 = this;
            r6 = 31
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public UnknownContentItem(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.storeapi.model.content.Artwork r6) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.f50583id = r2
            r1.kind = r3
            r1.name = r4
            r1.url = r5
            r1.artwork = r6
            return
    }

    public /* synthetic */ UnknownContentItem(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.storeapi.model.content.Artwork r6, int r7, kotlin.jvm.internal.C5263g r8) {
            r1 = this;
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L6
            r2 = r0
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lb
            r3 = r0
        Lb:
            r8 = r7 & 4
            if (r8 == 0) goto L10
            r4 = r0
        L10:
            r8 = r7 & 8
            if (r8 == 0) goto L15
            r5 = r0
        L15:
            r7 = r7 & 16
            if (r7 == 0) goto L1a
            r6 = r0
        L1a:
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.content.UnknownContentItem copy$default(com.apple.android.music.storeapi.model.content.UnknownContentItem r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.storeapi.model.content.Artwork r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.lang.String r1 = r0.f50583id
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            java.lang.String r2 = r0.kind
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            java.lang.String r3 = r0.name
        L12:
            r7 = r6 & 8
            if (r7 == 0) goto L18
            java.lang.String r4 = r0.url
        L18:
            r6 = r6 & 16
            if (r6 == 0) goto L1e
            com.apple.android.music.storeapi.model.content.Artwork r5 = r0.artwork
        L1e:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.model.content.UnknownContentItem r0 = r2.copy(r3, r4, r5, r6, r7)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.f50583id
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.kind
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final com.apple.android.music.storeapi.model.content.Artwork component5() {
            r0 = this;
            com.apple.android.music.storeapi.model.content.Artwork r0 = r0.artwork
            return r0
    }

    public final com.apple.android.music.storeapi.model.content.UnknownContentItem copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.storeapi.model.content.Artwork r5) {
            r0 = this;
            com.apple.android.music.storeapi.model.content.UnknownContentItem r0 = new com.apple.android.music.storeapi.model.content.UnknownContentItem
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.content.UnknownContentItem
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.content.UnknownContentItem r5 = (com.apple.android.music.storeapi.model.content.UnknownContentItem) r5
            java.lang.String r1 = r4.f50583id
            java.lang.String r3 = r5.f50583id
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.kind
            java.lang.String r3 = r5.kind
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.name
            java.lang.String r3 = r5.name
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.url
            java.lang.String r3 = r5.url
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            com.apple.android.music.storeapi.model.content.Artwork r4 = r4.artwork
            com.apple.android.music.storeapi.model.content.Artwork r5 = r5.artwork
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public com.apple.android.music.storeapi.model.content.Artwork getArtwork() {
            r0 = this;
            com.apple.android.music.storeapi.model.content.Artwork r0 = r0.artwork
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f50583id
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public java.lang.String getKind() {
            r0 = this;
            java.lang.String r0 = r0.kind
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f50583id
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.kind
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.name
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.url
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.content.Artwork r3 = r3.artwork
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r1 = r3.hashCode()
        L3d:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r7 = this;
            java.lang.String r0 = r7.f50583id
            java.lang.String r1 = r7.kind
            java.lang.String r2 = r7.name
            java.lang.String r3 = r7.url
            com.apple.android.music.storeapi.model.content.Artwork r7 = r7.artwork
            java.lang.String r4 = "UnknownContentItem(id="
            java.lang.String r5 = ", kind="
            java.lang.String r6 = ", name="
            java.lang.StringBuilder r0 = A6.m.b(r4, r0, r5, r1, r6)
            java.lang.String r1 = ", url="
            java.lang.String r4 = ", artwork="
            G4.A.c(r0, r2, r1, r3, r4)
            r0.append(r7)
            java.lang.String r7 = ")"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
    }
}
