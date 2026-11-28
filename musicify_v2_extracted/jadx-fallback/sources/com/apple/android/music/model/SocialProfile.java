package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfile extends com.apple.android.music.model.BaseContentItem implements java.io.Serializable, android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.model.SocialProfile> CREATOR = null;
    private com.apple.android.music.model.ContactRequestBodyModel contactDetails;
    private int followRequestCount;

    @com.google.gson.annotations.SerializedName("followState")
    private com.apple.android.music.model.SocialProfileStatus followState;

    @com.google.gson.annotations.SerializedName("topGenres")
    public java.util.List<java.lang.String> genreExplanation;

    @com.google.gson.annotations.SerializedName("handle")
    protected java.lang.String handle;
    private boolean hasLinkedEntities;
    private boolean hasOwnerRequestedToFollow;
    public boolean isLightProfile;

    @com.google.gson.annotations.SerializedName("isPrivate")
    public boolean isPrivate;

    @com.google.gson.annotations.SerializedName("isVerified")
    public boolean isVerified;
    public java.lang.String networkBadgeUrl;
    private com.apple.android.music.model.SocialProfileStatus reverseFollowState;

    @com.google.gson.annotations.SerializedName("shortUrl")
    private java.lang.String shortUrl;

    @com.google.gson.annotations.SerializedName("socialProfileId")
    public java.lang.String socialProfileId;


    static {
            com.apple.android.music.model.SocialProfile$1 r0 = new com.apple.android.music.model.SocialProfile$1
            r0.<init>()
            com.apple.android.music.model.SocialProfile.CREATOR = r0
            return
    }

    public SocialProfile() {
            r1 = this;
            r0 = 37
            r1.<init>(r0)
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
            r1.followState = r0
            r1.reverseFollowState = r0
            r0 = 0
            r1.hasOwnerRequestedToFollow = r0
            r1.hasLinkedEntities = r0
            return
    }

    public SocialProfile(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            java.io.Serializable r2 = r2.readSerializable()
            com.apple.android.music.model.SocialProfile r2 = (com.apple.android.music.model.SocialProfile) r2
            java.lang.String r0 = r2.handle
            r1.handle = r0
            java.lang.String r0 = r2.socialProfileId
            r1.socialProfileId = r0
            com.apple.android.music.model.Artwork r2 = r2.artwork
            r1.artwork = r2
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.model.SocialProfile
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.model.SocialProfile r5 = (com.apple.android.music.model.SocialProfile) r5
            java.lang.String r1 = r4.socialProfileId
            java.lang.String r3 = r5.socialProfileId
            boolean r1 = r4.isEquals(r1, r3)
            if (r1 == 0) goto L49
            java.lang.String r1 = r4.name
            java.lang.String r3 = r5.name
            boolean r1 = r4.isEquals(r1, r3)
            if (r1 == 0) goto L49
            java.lang.String r1 = r4.handle
            java.lang.String r3 = r5.handle
            boolean r1 = r4.isEquals(r1, r3)
            if (r1 == 0) goto L49
            com.apple.android.music.model.SocialProfileStatus r1 = r4.followState
            com.apple.android.music.model.SocialProfileStatus r3 = r5.followState
            boolean r1 = r4.isEquals(r1, r3)
            if (r1 == 0) goto L49
            boolean r1 = r4.isPrivate
            boolean r3 = r5.isPrivate()
            if (r1 != r3) goto L49
            int r1 = r4.followRequestCount
            int r3 = r5.followRequestCount
            if (r1 != r3) goto L49
            boolean r4 = r4.hasOwnerRequestedToFollow
            boolean r5 = r5.hasOwnerRequestedToFollow
            if (r4 != r5) goto L49
            return r0
        L49:
            return r2
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.genreExplanation
            if (r0 == 0) goto L13
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L13
            java.lang.String r0 = ", "
            java.util.List<java.lang.String> r1 = r1.genreExplanation
            java.lang.String r1 = android.text.TextUtils.join(r0, r1)
            return r1
        L13:
            r1 = 0
            return r1
    }

    public com.apple.android.music.model.ContactRequestBodyModel getContactDetails() {
            r0 = this;
            com.apple.android.music.model.ContactRequestBodyModel r0 = r0.contactDetails
            return r0
    }

    public int getFollowRequestCount() {
            r0 = this;
            int r0 = r0.followRequestCount
            return r0
    }

    public java.lang.String getHandle() {
            r0 = this;
            java.lang.String r0 = r0.handle
            return r0
    }

    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public java.lang.String getNetworkBadgeUrl() {
            r0 = this;
            java.lang.String r0 = r0.networkBadgeUrl
            return r0
    }

    public com.apple.android.music.model.SocialProfileStatus getReverseFollowState() {
            r0 = this;
            com.apple.android.music.model.SocialProfileStatus r0 = r0.reverseFollowState
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondaryImageUrl() {
            r0 = this;
            java.lang.String r0 = r0.networkBadgeUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r1 = this;
            java.lang.String r0 = r1.shortUrl
            if (r0 == 0) goto Ld
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r1 = r1.shortUrl
            return r1
        Ld:
            java.lang.String r1 = r1.url
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public com.apple.android.music.model.SocialProfileStatus getSocialProfileFollowStatus() {
            r0 = this;
            com.apple.android.music.model.SocialProfileStatus r0 = r0.followState
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public java.lang.String getSocialProfileId() {
            r0 = this;
            java.lang.String r0 = r0.getId()
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            java.lang.String r0 = r0.handle
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.socialProfileId
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.hashCode()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 527(0x20f, float:7.38E-43)
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.String r0 = r3.name
            if (r0 == 0) goto L19
            int r0 = r0.hashCode()
            goto L1a
        L19:
            r0 = r1
        L1a:
            int r2 = r2 + r0
            int r2 = r2 * 31
            java.lang.String r0 = r3.handle
            if (r0 == 0) goto L26
            int r0 = r0.hashCode()
            goto L27
        L26:
            r0 = r1
        L27:
            int r2 = r2 + r0
            int r2 = r2 * 31
            com.apple.android.music.model.SocialProfileStatus r0 = r3.followState
            if (r0 == 0) goto L32
            int r1 = r0.hashCode()
        L32:
            int r2 = r2 + r1
            int r2 = r2 * 31
            boolean r0 = r3.isPrivate
            r0 = r0 ^ 1
            int r2 = r2 + r0
            int r2 = r2 * 31
            int r0 = r3.followRequestCount
            int r2 = r2 + r0
            int r2 = r2 * 31
            boolean r3 = r3.hasOwnerRequestedToFollow
            r3 = r3 ^ 1
            int r2 = r2 + r3
            return r2
    }

    public boolean isEquals(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            if (r1 == r2) goto Ld
            if (r1 == 0) goto Lb
            boolean r0 = r1.equals(r2)
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            return r0
        Ld:
            r0 = 1
            return r0
    }

    public boolean isHasLinkedEntities() {
            r0 = this;
            boolean r0 = r0.hasLinkedEntities
            return r0
    }

    public boolean isHasOwnerRequestedToFollow() {
            r0 = this;
            boolean r0 = r0.hasOwnerRequestedToFollow
            return r0
    }

    public boolean isPrivate() {
            r0 = this;
            boolean r0 = r0.isPrivate
            return r0
    }

    public void setContactDetails(com.apple.android.music.model.ContactRequestBodyModel r1) {
            r0 = this;
            r0.contactDetails = r1
            return
    }

    public void setFollowRequestCount(int r1) {
            r0 = this;
            r0.followRequestCount = r1
            r1 = 142(0x8e, float:1.99E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setHandle(java.lang.String r1) {
            r0 = this;
            r0.handle = r1
            return
    }

    public void setHasLinkedEntities(boolean r1) {
            r0 = this;
            r0.hasLinkedEntities = r1
            return
    }

    public void setHasOwnerRequestedToFollow(boolean r1) {
            r0 = this;
            r0.hasOwnerRequestedToFollow = r1
            r1 = 157(0x9d, float:2.2E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    public void setNetworkBadgeUrl(java.lang.String r1) {
            r0 = this;
            r0.networkBadgeUrl = r1
            r1 = 301(0x12d, float:4.22E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setPrivate(boolean r1) {
            r0 = this;
            r0.isPrivate = r1
            return
    }

    public void setReverseFollowState(com.apple.android.music.model.SocialProfileStatus r1) {
            r0 = this;
            r0.reverseFollowState = r1
            return
    }

    public void setShortUrl(java.lang.String r1) {
            r0 = this;
            r0.shortUrl = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSocialProfileFollowStatus(com.apple.android.music.model.SocialProfileStatus r1) {
            r0 = this;
            if (r1 != 0) goto L7
            com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            r0.followState = r1
            goto L9
        L7:
            r0.followState = r1
        L9:
            r0.notifyChange()
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.handle = r1
            return
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            r1.writeSerializable(r0)
            return
    }
}
