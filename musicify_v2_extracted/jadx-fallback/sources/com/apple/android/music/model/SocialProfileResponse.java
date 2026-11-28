package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileResponse extends com.apple.android.music.model.BaseStorePlatformResponse {

    @com.google.gson.annotations.SerializedName("linkedEntities")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContentIdAdapter.class)
    public java.util.List<java.lang.String> linkedEntityIds;

    @com.google.gson.annotations.SerializedName("next")
    public java.lang.String nextPageUrl;

    @com.google.gson.annotations.SerializedName("socialData")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ProfilePageDataTypeAdapter.class)
    public com.apple.android.music.model.ProfilePageData profilePageData;

    @com.google.gson.annotations.SerializedName("relationship")
    public com.apple.android.music.model.SocialProfileResponse.ProfileRelationshipData relationshipData;

    @com.google.gson.annotations.SerializedName("socialNetworkData")
    public java.util.List<com.apple.android.music.model.SocialNetwork> socialNetworks;

    /* JADX INFO: compiled from: MusicApp */
    public class ProfileRelationshipData {

        @com.google.gson.annotations.SerializedName("followRequestCount")
        public int followRequestCount;

        @com.google.gson.annotations.SerializedName("hasOwnerRequestedToFollowUser")
        public boolean hasRequestedToFollow;

        @com.google.gson.annotations.SerializedName("followState")
        @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.SocialProfileFollowStatusTypeAdapter.class)
        public com.apple.android.music.model.SocialProfileStatus profileFollowState;

        @com.google.gson.annotations.SerializedName("socialProfileId")
        public java.lang.String profileId;

        @com.google.gson.annotations.SerializedName("reverseFollowState")
        @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.SocialProfileFollowStatusTypeAdapter.class)
        public com.apple.android.music.model.SocialProfileStatus profileReverseFollowState;
        final /* synthetic */ com.apple.android.music.model.SocialProfileResponse this$0;

        public ProfileRelationshipData(com.apple.android.music.model.SocialProfileResponse r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }
    }

    public SocialProfileResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.model.SocialProfileResponse$ProfileRelationshipData r1 = r3.relationshipData
            java.lang.String r1 = r1.profileId
            r0.add(r1)
            com.apple.android.music.model.ProfilePageData r1 = r3.profilePageData
            com.apple.android.music.model.PageModule r1 = r1.pageModule
            java.util.List r1 = r1.getChildren()
            java.util.Iterator r1 = r1.iterator()
        L18:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            java.util.List r2 = r2.getContentIds()
            r0.addAll(r2)
            goto L18
        L2c:
            java.util.List<java.lang.String> r3 = r3.linkedEntityIds
            if (r3 == 0) goto L33
            r0.addAll(r3)
        L33:
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public com.apple.android.music.model.PageModule getRootPageModule() {
            r0 = this;
            com.apple.android.music.model.ProfilePageData r0 = r0.profilePageData
            com.apple.android.music.model.PageModule r0 = r0.pageModule
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryAlbumInfo() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public boolean queryForLibraryPlaylistInfo() {
            r0 = this;
            r0 = 1
            return r0
    }
}
