package com.apple.android.music.storeapi.model.content;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001dJz\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u000eHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u000b\u0010\u001aR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lcom/apple/android/music/storeapi/model/content/SocialProfileItem;", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "id", "", "kind", "name", "url", "artwork", "Lcom/apple/android/music/storeapi/model/content/Artwork;", "avatarArtwork", "handle", "isFollowing", "", "followersCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getKind", "getName", "getUrl", "getArtwork", "()Lcom/apple/android/music/storeapi/model/content/Artwork;", "getAvatarArtwork", "getHandle", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFollowersCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/content/SocialProfileItem;", "equals", "other", "", "hashCode", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileItem extends com.apple.android.music.storeapi.model.content.ContentItem {
    private final com.apple.android.music.storeapi.model.content.Artwork artwork;
    private final com.apple.android.music.storeapi.model.content.Artwork avatarArtwork;
    private final java.lang.Integer followersCount;
    private final java.lang.String handle;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f50582id;
    private final java.lang.Boolean isFollowing;
    private final java.lang.String kind;
    private final java.lang.String name;
    private final java.lang.String url;

    public SocialProfileItem() {
            r12 = this;
            r10 = 511(0x1ff, float:7.16E-43)
            r11 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r0 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public SocialProfileItem(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.storeapi.model.content.Artwork r6, com.apple.android.music.storeapi.model.content.Artwork r7, java.lang.String r8, java.lang.Boolean r9, java.lang.Integer r10) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.f50582id = r2
            r1.kind = r3
            r1.name = r4
            r1.url = r5
            r1.artwork = r6
            r1.avatarArtwork = r7
            r1.handle = r8
            r1.isFollowing = r9
            r1.followersCount = r10
            return
    }

    public /* synthetic */ SocialProfileItem(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.storeapi.model.content.Artwork r6, com.apple.android.music.storeapi.model.content.Artwork r7, java.lang.String r8, java.lang.Boolean r9, java.lang.Integer r10, int r11, kotlin.jvm.internal.C5263g r12) {
            r1 = this;
            r12 = r11 & 1
            r0 = 0
            if (r12 == 0) goto L6
            r2 = r0
        L6:
            r12 = r11 & 2
            if (r12 == 0) goto Lc
            java.lang.String r3 = "socialProfile"
        Lc:
            r12 = r11 & 4
            if (r12 == 0) goto L11
            r4 = r0
        L11:
            r12 = r11 & 8
            if (r12 == 0) goto L16
            r5 = r0
        L16:
            r12 = r11 & 16
            if (r12 == 0) goto L1b
            r6 = r0
        L1b:
            r12 = r11 & 32
            if (r12 == 0) goto L20
            r7 = r0
        L20:
            r12 = r11 & 64
            if (r12 == 0) goto L25
            r8 = r0
        L25:
            r12 = r11 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L2a
            r9 = r0
        L2a:
            r11 = r11 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L2f
            r10 = r0
        L2f:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.content.SocialProfileItem copy$default(com.apple.android.music.storeapi.model.content.SocialProfileItem r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.storeapi.model.content.Artwork r5, com.apple.android.music.storeapi.model.content.Artwork r6, java.lang.String r7, java.lang.Boolean r8, java.lang.Integer r9, int r10, java.lang.Object r11) {
            r11 = r10 & 1
            if (r11 == 0) goto L6
            java.lang.String r1 = r0.f50582id
        L6:
            r11 = r10 & 2
            if (r11 == 0) goto Lc
            java.lang.String r2 = r0.kind
        Lc:
            r11 = r10 & 4
            if (r11 == 0) goto L12
            java.lang.String r3 = r0.name
        L12:
            r11 = r10 & 8
            if (r11 == 0) goto L18
            java.lang.String r4 = r0.url
        L18:
            r11 = r10 & 16
            if (r11 == 0) goto L1e
            com.apple.android.music.storeapi.model.content.Artwork r5 = r0.artwork
        L1e:
            r11 = r10 & 32
            if (r11 == 0) goto L24
            com.apple.android.music.storeapi.model.content.Artwork r6 = r0.avatarArtwork
        L24:
            r11 = r10 & 64
            if (r11 == 0) goto L2a
            java.lang.String r7 = r0.handle
        L2a:
            r11 = r10 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L30
            java.lang.Boolean r8 = r0.isFollowing
        L30:
            r10 = r10 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L36
            java.lang.Integer r9 = r0.followersCount
        L36:
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.storeapi.model.content.SocialProfileItem r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.f50582id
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

    public final com.apple.android.music.storeapi.model.content.Artwork component6() {
            r0 = this;
            com.apple.android.music.storeapi.model.content.Artwork r0 = r0.avatarArtwork
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.handle
            return r0
    }

    public final java.lang.Boolean component8() {
            r0 = this;
            java.lang.Boolean r0 = r0.isFollowing
            return r0
    }

    public final java.lang.Integer component9() {
            r0 = this;
            java.lang.Integer r0 = r0.followersCount
            return r0
    }

    public final com.apple.android.music.storeapi.model.content.SocialProfileItem copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.storeapi.model.content.Artwork r5, com.apple.android.music.storeapi.model.content.Artwork r6, java.lang.String r7, java.lang.Boolean r8, java.lang.Integer r9) {
            r0 = this;
            com.apple.android.music.storeapi.model.content.SocialProfileItem r0 = new com.apple.android.music.storeapi.model.content.SocialProfileItem
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.content.SocialProfileItem
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.content.SocialProfileItem r5 = (com.apple.android.music.storeapi.model.content.SocialProfileItem) r5
            java.lang.String r1 = r4.f50582id
            java.lang.String r3 = r5.f50582id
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
            com.apple.android.music.storeapi.model.content.Artwork r1 = r4.artwork
            com.apple.android.music.storeapi.model.content.Artwork r3 = r5.artwork
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            com.apple.android.music.storeapi.model.content.Artwork r1 = r4.avatarArtwork
            com.apple.android.music.storeapi.model.content.Artwork r3 = r5.avatarArtwork
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r4.handle
            java.lang.String r3 = r5.handle
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.Boolean r1 = r4.isFollowing
            java.lang.Boolean r3 = r5.isFollowing
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.Integer r4 = r4.followersCount
            java.lang.Integer r5 = r5.followersCount
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L6f
            return r2
        L6f:
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public com.apple.android.music.storeapi.model.content.Artwork getArtwork() {
            r0 = this;
            com.apple.android.music.storeapi.model.content.Artwork r0 = r0.artwork
            return r0
    }

    public final com.apple.android.music.storeapi.model.content.Artwork getAvatarArtwork() {
            r0 = this;
            com.apple.android.music.storeapi.model.content.Artwork r0 = r0.avatarArtwork
            return r0
    }

    public final java.lang.Integer getFollowersCount() {
            r0 = this;
            java.lang.Integer r0 = r0.followersCount
            return r0
    }

    public final java.lang.String getHandle() {
            r0 = this;
            java.lang.String r0 = r0.handle
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f50582id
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
            java.lang.String r0 = r3.f50582id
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
            com.apple.android.music.storeapi.model.content.Artwork r2 = r3.artwork
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.content.Artwork r2 = r3.avatarArtwork
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.handle
            if (r2 != 0) goto L54
            r2 = r1
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isFollowing
            if (r2 != 0) goto L61
            r2 = r1
            goto L65
        L61:
            int r2 = r2.hashCode()
        L65:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r3 = r3.followersCount
            if (r3 != 0) goto L6d
            goto L71
        L6d:
            int r1 = r3.hashCode()
        L71:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.Boolean isFollowing() {
            r0 = this;
            java.lang.Boolean r0 = r0.isFollowing
            return r0
    }

    public java.lang.String toString() {
            r11 = this;
            java.lang.String r0 = r11.f50582id
            java.lang.String r1 = r11.kind
            java.lang.String r2 = r11.name
            java.lang.String r3 = r11.url
            com.apple.android.music.storeapi.model.content.Artwork r4 = r11.artwork
            com.apple.android.music.storeapi.model.content.Artwork r5 = r11.avatarArtwork
            java.lang.String r6 = r11.handle
            java.lang.Boolean r7 = r11.isFollowing
            java.lang.Integer r11 = r11.followersCount
            java.lang.String r8 = "SocialProfileItem(id="
            java.lang.String r9 = ", kind="
            java.lang.String r10 = ", name="
            java.lang.StringBuilder r0 = A6.m.b(r8, r0, r9, r1, r10)
            java.lang.String r1 = ", url="
            java.lang.String r8 = ", artwork="
            G4.A.c(r0, r2, r1, r3, r8)
            r0.append(r4)
            java.lang.String r1 = ", avatarArtwork="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", handle="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", isFollowing="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", followersCount="
            r0.append(r1)
            r0.append(r11)
            java.lang.String r11 = ")"
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            return r11
    }
}
