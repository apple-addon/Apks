package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 R2\u00020\u0001:\u0002RSB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001d\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\u000bBµ\u0001\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010\f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u0002\u0010#JK\u0010+\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010\u00062\b\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b+\u0010,J7\u00100\u001a\u00020'2\b\u0010-\u001a\u0004\u0018\u00010\f2\b\u0010.\u001a\u0004\u0018\u00010\f2\b\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u0002022\u0006\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u00104J'\u0010;\u001a\u00020:2\u0006\u00105\u001a\u00020\u00002\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0007¢\u0006\u0004\b;\u0010<J\u0011\u0010=\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b=\u0010>J\u0011\u0010?\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b?\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b@\u0010>J\u000f\u0010A\u001a\u00020\fH\u0016¢\u0006\u0004\bA\u0010BJ#\u0010G\u001a\u0004\u0018\u00010F2\b\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010E\u001a\u00020\u001cH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u001cH\u0016¢\u0006\u0004\bI\u0010JR*\u0010K\u001a\u0004\u0018\u0001028\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\bK\u0010L\u0012\u0004\bQ\u0010\u0003\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006T"}, d2 = {"Lcom/apple/android/music/mediaapi/models/SocialProfile;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/SocialProfile;", "social", "", "role", "(Lcom/apple/android/music/model/SocialProfile;Ljava/lang/String;)V", "Lcom/apple/android/music/model/Collaborator;", "collaborator", "(Lcom/apple/android/music/model/Collaborator;)V", "", "seen0", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "handle", "name", "url", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "artwork", "isLightProfile", "followState", "createAttributes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "width", "height", "bgColor", "createArtwork", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "Lcom/apple/android/music/model/SocialProfileStatus;", "getFollowStatus", "(Ljava/lang/String;)Lcom/apple/android/music/model/SocialProfileStatus;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;Lek/b;Ldk/e;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getDescription", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "isAvailable", "()Z", "socialProfileFollowStatus", "Lcom/apple/android/music/model/SocialProfileStatus;", "getSocialProfileFollowStatus", "()Lcom/apple/android/music/model/SocialProfileStatus;", "setSocialProfileFollowStatus", "(Lcom/apple/android/music/model/SocialProfileStatus;)V", "getSocialProfileFollowStatus$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class SocialProfile extends com.apple.android.music.mediaapi.models.MediaEntity {
    public static final com.apple.android.music.mediaapi.models.SocialProfile.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private static final java.lang.String baseUrl = null;
    private com.apple.android.music.model.SocialProfileStatus socialProfileFollowStatus;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/mediaapi/models/SocialProfile$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "serializer", "()Lbk/c;", "", "baseUrl", "Ljava/lang/String;", "getBaseUrl", "()Ljava/lang/String;", "kotlin.jvm.PlatformType", "TAG", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.lang.String getBaseUrl() {
                r0 = this;
                java.lang.String r0 = com.apple.android.music.mediaapi.models.SocialProfile.access$getBaseUrl$cp()
                return r0
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.SocialProfile> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.SocialProfile$$serializer r0 = com.apple.android.music.mediaapi.models.SocialProfile$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.SocialProfile$Companion r0 = new com.apple.android.music.mediaapi.models.SocialProfile$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.SocialProfile.Companion = r0
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L14
            java.lang.String r0 = r0.getMediaApiDefaultDomain()
            if (r0 != 0) goto L16
        L14:
            java.lang.String r0 = "amp-api.music.apple.com"
        L16:
            android.net.Uri$Builder r1 = new android.net.Uri$Builder
            r1.<init>()
            java.lang.String r2 = "https"
            android.net.Uri$Builder r1 = r1.scheme(r2)
            android.net.Uri$Builder r0 = r1.authority(r0)
            android.net.Uri r0 = r0.build()
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.mediaapi.models.SocialProfile.baseUrl = r0
            java.lang.String r0 = "SocialProfile"
            com.apple.android.music.mediaapi.models.SocialProfile.TAG = r0
            return
    }

    public SocialProfile() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
            r1.socialProfileFollowStatus = r0
            return
    }

    public /* synthetic */ SocialProfile(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Attributes r6, java.util.Map r7, java.util.Map r8, com.apple.android.music.mediaapi.models.internals.Meta r9, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String r13, java.lang.Integer r14, fk.k0 r15) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
            r0.socialProfileFollowStatus = r1
            return
    }

    public SocialProfile(com.apple.android.music.model.Collaborator r38) {
            r37 = this;
            r0 = r37
            java.lang.String r1 = "collaborator"
            r7 = r38
            kotlin.jvm.internal.l.g(r7, r1)
            r0.<init>()
            java.lang.String r1 = r7.getSocialProfileId()
            r0.setId(r1)
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.SOCIAL_PROFILES
            java.lang.String r1 = r1.getType()
            r0.setType(r1)
            android.net.Uri$Builder r1 = new android.net.Uri$Builder
            r1.<init>()
            java.lang.String r2 = com.apple.android.music.mediaapi.models.SocialProfile.baseUrl
            android.net.Uri$Builder r1 = r1.path(r2)
            java.lang.String r2 = r7.getHandle()
            android.net.Uri$Builder r1 = r1.appendPath(r2)
            android.net.Uri r1 = r1.build()
            java.lang.String r8 = r1.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r8, r1)
            com.apple.android.music.model.Artwork r1 = r7.getArtwork()
            r2 = 0
            if (r1 == 0) goto L46
            java.lang.String r1 = r1.url
            goto L47
        L46:
            r1 = r2
        L47:
            com.apple.android.music.mediaapi.models.internals.Artwork r4 = r0.createArtwork(r2, r2, r1, r2)
            java.lang.String r1 = r7.getHandle()
            java.lang.String r2 = r7.getName()
            java.lang.String r3 = r7.getUrl()
            boolean r5 = r7.isLightSocialProfile()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r6 = 0
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.createAttributes(r1, r2, r3, r4, r5, r6)
            r1.setSocialProfileUrl(r8)
            r0.setAttributes(r1)
            com.apple.android.music.mediaapi.models.internals.Meta r9 = new com.apple.android.music.mediaapi.models.internals.Meta
            boolean r1 = r7.isHost()
            if (r1 == 0) goto L77
            java.lang.String r1 = "Host"
        L74:
            r23 = r1
            goto L83
        L77:
            boolean r1 = r7.isCollaborator()
            if (r1 == 0) goto L80
            java.lang.String r1 = "Collaborator"
            goto L74
        L80:
            java.lang.String r1 = "Pending"
            goto L74
        L83:
            r35 = 33546239(0x1ffdfff, float:9.3993625E-38)
            r36 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            r0.setMeta(r9)
            return
    }

    public SocialProfile(com.apple.android.music.model.SocialProfile r37, java.lang.String r38) {
            r36 = this;
            r0 = r36
            r1 = r37
            java.lang.String r2 = "social"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.<init>()
            java.lang.String r2 = r1.getId()
            r0.setId(r2)
            android.net.Uri$Builder r2 = new android.net.Uri$Builder
            r2.<init>()
            java.lang.String r3 = com.apple.android.music.mediaapi.models.SocialProfile.baseUrl
            android.net.Uri$Builder r2 = r2.path(r3)
            java.lang.String r3 = r1.getHandle()
            android.net.Uri$Builder r2 = r2.appendPath(r3)
            android.net.Uri r2 = r2.build()
            java.lang.String r7 = r2.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r7, r2)
            java.lang.String r2 = r0.getId()
            if (r2 == 0) goto L3d
            int r2 = r2.length()
        L3d:
            r1.getId()
            r1.getHandle()
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SOCIAL_PROFILES
            java.lang.String r2 = r2.getType()
            r0.setType(r2)
            com.apple.android.music.model.Artwork r2 = r1.artwork
            int r2 = r2.width
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.apple.android.music.model.Artwork r3 = r1.artwork
            int r3 = r3.height
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.android.music.model.Artwork r4 = r1.artwork
            java.lang.String r5 = r4.url
            java.lang.String r4 = r4.bgColor
            com.apple.android.music.mediaapi.models.internals.Artwork r4 = r0.createArtwork(r2, r3, r5, r4)
            java.lang.String r1 = r37.getHandle()
            java.lang.String r2 = r37.getName()
            java.lang.String r3 = r37.getUrl()
            com.apple.android.music.model.SocialProfileStatus r5 = r37.getSocialProfileFollowStatus()
            java.lang.String r6 = r5.toString()
            r5 = 0
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r0.createAttributes(r1, r2, r3, r4, r5, r6)
            r1.setSocialProfileUrl(r7)
            r0.setAttributes(r1)
            if (r38 == 0) goto Lbf
            com.apple.android.music.mediaapi.models.internals.Meta r8 = new com.apple.android.music.mediaapi.models.internals.Meta
            r34 = 33546239(0x1ffdfff, float:9.3993625E-38)
            r35 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r22 = r38
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            r0.setMeta(r8)
        Lbf:
            return
    }

    public /* synthetic */ SocialProfile(com.apple.android.music.model.SocialProfile r1, java.lang.String r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.String access$getBaseUrl$cp() {
            java.lang.String r0 = com.apple.android.music.mediaapi.models.SocialProfile.baseUrl
            return r0
    }

    private final com.apple.android.music.mediaapi.models.internals.Artwork createArtwork(java.lang.Integer r19, java.lang.Integer r20, java.lang.String r21, java.lang.String r22) {
            r18 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = new com.apple.android.music.mediaapi.models.internals.Artwork
            r16 = 32512(0x7f00, float:4.5559E-41)
            r17 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r0
    }

    private final com.apple.android.music.mediaapi.models.internals.Attributes createAttributes(java.lang.String r193, java.lang.String r194, java.lang.String r195, com.apple.android.music.mediaapi.models.internals.Artwork r196, java.lang.Boolean r197, java.lang.String r198) {
            r192 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = new com.apple.android.music.mediaapi.models.internals.Attributes
            r190 = 16777215(0xffffff, float:2.3509886E-38)
            r191 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r64 = 0
            r65 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = 0
            r93 = 0
            r94 = 0
            r95 = 0
            r96 = 0
            r97 = 0
            r98 = 0
            r99 = 0
            r100 = 0
            r101 = 0
            r102 = 0
            r103 = 0
            r104 = 0
            r105 = 0
            r106 = 0
            r107 = 0
            r108 = 0
            r109 = 0
            r110 = 0
            r111 = 0
            r112 = 0
            r113 = 0
            r114 = 0
            r115 = 0
            r116 = 0
            r117 = 0
            r118 = 0
            r119 = 0
            r120 = 0
            r121 = 0
            r122 = 0
            r123 = 0
            r124 = 0
            r125 = 0
            r126 = 0
            r127 = 0
            r128 = 0
            r129 = 0
            r130 = 0
            r131 = 0
            r132 = 0
            r133 = 0
            r134 = 0
            r135 = 0
            r136 = 0
            r137 = 0
            r138 = 0
            r139 = 0
            r140 = 0
            r141 = 0
            r142 = 0
            r143 = 0
            r144 = 0
            r145 = 0
            r146 = 0
            r147 = 0
            r148 = 0
            r149 = 0
            r150 = 0
            r151 = 0
            r152 = 0
            r153 = 0
            r154 = 0
            r155 = 0
            r156 = 0
            r157 = 0
            r158 = 0
            r159 = 0
            r160 = 0
            r161 = 0
            r162 = 0
            r163 = 0
            r164 = 0
            r165 = 0
            r166 = 0
            r167 = 0
            r168 = 0
            r169 = 0
            r170 = 0
            r171 = 0
            r172 = 0
            r173 = 0
            r174 = 0
            r175 = 0
            r176 = 0
            r177 = 0
            r178 = 0
            r179 = 0
            r180 = 0
            r181 = 0
            r182 = 0
            r183 = 0
            r184 = 0
            r185 = -1
            r186 = -1
            r187 = -1
            r188 = -1
            r189 = -1
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191)
            r1 = r0
            r0 = r193
            r1.setHandle(r0)
            r0 = r194
            r1.setName(r0)
            r0 = r195
            r1.setUrl(r0)
            r0 = r196
            r1.setArtwork(r0)
            r0 = r197
            r1.setLightProfile(r0)
            r0 = r198
            r1.setFollowState(r0)
            return r1
    }

    private final com.apple.android.music.model.SocialProfileStatus getFollowStatus(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.fromString(r1)     // Catch: java.lang.IllegalArgumentException -> L8
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.IllegalArgumentException -> L8
            return r0
        L8:
            r0 = move-exception
            r0.getMessage()
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
            return r0
    }

    public static /* synthetic */ void getSocialProfileFollowStatus$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.SocialProfile r0, ek.b r1, p088dk.e r2) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r0, r1, r2)
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 37
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.SocialProfileStatus getSocialProfileFollowStatus() {
            r0 = this;
            com.apple.android.music.model.SocialProfileStatus r0 = r0.socialProfileFollowStatus
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r4 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r4.getAttributes()
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.getHandle()
            goto Ld
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto L46
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L16
            goto L46
        L16:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r4.getAttributes()
            java.lang.String r2 = "@"
            if (r0 == 0) goto L37
            java.lang.String r0 = r0.getHandle()
            if (r0 == 0) goto L37
            r3 = 0
            boolean r0 = Gj.w.E(r0, r2, r3)
            r3 = 1
            if (r0 != r3) goto L37
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L46
            java.lang.String r4 = r4.getHandle()
            return r4
        L37:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L41
            java.lang.String r1 = r4.getHandle()
        L41:
            java.lang.String r4 = A.b.e(r2, r1)
            return r4
        L46:
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getTitle() {
            r2 = this;
            java.lang.String r2 = super.getTitle()
            r0 = 0
            java.lang.String r1 = "null"
            boolean r0 = Gj.w.y(r2, r1, r0)
            if (r0 == 0) goto Le
            r2 = 0
        Le:
            return r2
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isAvailable() {
            r1 = this;
            boolean r0 = super.isAvailable()
            if (r0 != 0) goto L14
            java.lang.String r1 = r1.getId()
            if (r1 == 0) goto L12
            int r1 = r1.length()
            if (r1 != 0) goto L14
        L12:
            r1 = 0
            return r1
        L14:
            r1 = 1
            return r1
    }

    public void setSocialProfileFollowStatus(com.apple.android.music.model.SocialProfileStatus r1) {
            r0 = this;
            r0.socialProfileFollowStatus = r1
            return
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r3, boolean r4) {
            r2 = this;
            com.apple.android.music.model.SocialProfile r4 = new com.apple.android.music.model.SocialProfile
            r4.<init>()
            java.lang.String r0 = r2.getId()
            r4.setId(r0)
            java.lang.String r0 = r2.getId()
            r4.socialProfileId = r0
            java.lang.String r0 = r2.getTitle()
            r4.setTitle(r0)
            java.lang.String r0 = r2.getUrl()
            r4.setUrl(r0)
            java.lang.String r0 = r2.getImageUrl()
            r4.setImageUrl(r0)
            r0 = 0
            if (r3 == 0) goto L31
            java.lang.String r1 = "KEY_RECOMMENDATION_ID"
            java.lang.String r3 = r3.getString(r1)
            goto L32
        L31:
            r3 = r0
        L32:
            r4.setRecommendationId(r3)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
            if (r1 == 0) goto L42
            java.lang.Boolean r1 = r1.isPrivate()
            goto L43
        L42:
            r1 = r0
        L43:
            boolean r1 = r3.equals(r1)
            r4.isPrivate = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
            if (r1 == 0) goto L54
            java.lang.String r1 = r1.getHandle()
            goto L55
        L54:
            r1 = r0
        L55:
            r4.setHandle(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
            if (r1 == 0) goto L63
            java.lang.Boolean r1 = r1.isVerified()
            goto L64
        L63:
            r1 = r0
        L64:
            boolean r3 = r3.equals(r1)
            r4.isVerified = r3
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L75
            java.lang.String r3 = r3.getFollowState()
            goto L76
        L75:
            r3 = r0
        L76:
            if (r3 == 0) goto L8c
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            if (r3 == 0) goto L82
            java.lang.String r0 = r3.getFollowState()
        L82:
            kotlin.jvm.internal.l.d(r0)
            com.apple.android.music.model.SocialProfileStatus r3 = r2.getFollowStatus(r0)
            r4.setSocialProfileFollowStatus(r3)
        L8c:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L97
            boolean r2 = r2.isLightSocialProfile()
            goto L98
        L97:
            r2 = 0
        L98:
            r4.isLightProfile = r2
            return r4
    }
}
