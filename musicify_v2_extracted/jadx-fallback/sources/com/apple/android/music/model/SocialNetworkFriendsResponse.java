package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialNetworkFriendsResponse extends com.apple.android.music.model.BaseStorePlatformResponse {
    private com.apple.android.music.model.SocialNetwork fromNetwork;

    @com.google.gson.annotations.SerializedName("socialNetworkConnections")
    private java.util.List<com.apple.android.music.model.SocialNetworkFriendsResponse.SocialNetworkConnections> socialNetworkConnections;

    /* JADX INFO: compiled from: MusicApp */
    public class SocialNetworkConnections {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private java.lang.String f45538id;

        @com.google.gson.annotations.SerializedName("reason")
        @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ReasonTypeAdapter.class)
        java.lang.String stringForDisplay;
        private java.lang.String subscriberId;
        final /* synthetic */ com.apple.android.music.model.SocialNetworkFriendsResponse this$0;

        private SocialNetworkConnections(com.apple.android.music.model.SocialNetworkFriendsResponse r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public java.lang.String getId() {
                r0 = this;
                java.lang.String r0 = r0.f45538id
                return r0
        }

        public java.lang.String getSubscriberId() {
                r0 = this;
                java.lang.String r0 = r0.subscriberId
                return r0
        }
    }

    public SocialNetworkFriendsResponse() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.socialNetworkConnections = r0
            return
    }

    public com.apple.android.music.model.SocialNetwork getFromNetwork() {
            r0 = this;
            com.apple.android.music.model.SocialNetwork r0 = r0.fromNetwork
            return r0
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public java.util.Collection<java.lang.String> getItemIds() {
            r2 = this;
            java.util.List<com.apple.android.music.model.SocialNetworkFriendsResponse$SocialNetworkConnections> r0 = r2.socialNetworkConnections
            if (r0 == 0) goto L2a
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.apple.android.music.model.SocialNetworkFriendsResponse$SocialNetworkConnections> r1 = r2.socialNetworkConnections
            int r1 = r1.size()
            r0.<init>(r1)
            java.util.List<com.apple.android.music.model.SocialNetworkFriendsResponse$SocialNetworkConnections> r2 = r2.socialNetworkConnections
            java.util.Iterator r2 = r2.iterator()
        L15:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r2.next()
            com.apple.android.music.model.SocialNetworkFriendsResponse$SocialNetworkConnections r1 = (com.apple.android.music.model.SocialNetworkFriendsResponse.SocialNetworkConnections) r1
            java.lang.String r1 = r1.getId()
            r0.add(r1)
            goto L15
        L29:
            return r0
        L2a:
            r2 = 0
            return r2
    }

    public java.util.List<com.apple.android.music.model.SocialProfile> getListOfSocialProfiles() {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List<com.apple.android.music.model.SocialNetworkFriendsResponse$SocialNetworkConnections> r1 = r5.socialNetworkConnections
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L37
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.SocialNetworkFriendsResponse$SocialNetworkConnections r2 = (com.apple.android.music.model.SocialNetworkFriendsResponse.SocialNetworkConnections) r2
            java.util.Map r3 = r5.getContentItems()
            java.lang.String r4 = r2.getId()
            java.lang.Object r3 = r3.get(r4)
            com.apple.android.music.model.SocialProfile r3 = (com.apple.android.music.model.SocialProfile) r3
            com.apple.android.music.model.SocialNetwork r4 = r5.fromNetwork
            java.lang.String r4 = r4.getImageUrl()
            r3.setNetworkBadgeUrl(r4)
            java.lang.String r2 = r2.stringForDisplay
            r3.setSecondarySubTitle(r2)
            r0.add(r3)
            goto Lb
        L37:
            return r0
    }

    public void setFromNetwork(com.apple.android.music.model.SocialNetwork r1) {
            r0 = this;
            r0.fromNetwork = r1
            return
    }
}
