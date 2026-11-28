package com.apple.android.music.model;

import com.apple.android.music.typeadapter.ReasonTypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialNetworkFriendsResponse extends BaseStorePlatformResponse {
    private SocialNetwork fromNetwork;

    @SerializedName("socialNetworkConnections")
    private List<SocialNetworkConnections> socialNetworkConnections = Collections.EMPTY_LIST;

    /* JADX INFO: compiled from: MusicApp */
    public class SocialNetworkConnections {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f45538id;

        @SerializedName("reason")
        @JsonAdapter(ReasonTypeAdapter.class)
        String stringForDisplay;
        private String subscriberId;

        private SocialNetworkConnections() {
        }

        public String getId() {
            return this.f45538id;
        }

        public String getSubscriberId() {
            return this.subscriberId;
        }
    }

    public SocialNetwork getFromNetwork() {
        return this.fromNetwork;
    }

    @Override // com.apple.android.music.model.BaseStorePlatformResponse, com.apple.android.music.model.PageModuleResponse
    public Collection<String> getItemIds() {
        if (this.socialNetworkConnections == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.socialNetworkConnections.size());
        Iterator<SocialNetworkConnections> it = this.socialNetworkConnections.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        return arrayList;
    }

    public List<SocialProfile> getListOfSocialProfiles() {
        ArrayList arrayList = new ArrayList();
        for (SocialNetworkConnections socialNetworkConnections : this.socialNetworkConnections) {
            SocialProfile socialProfile = (SocialProfile) getContentItems().get(socialNetworkConnections.getId());
            socialProfile.setNetworkBadgeUrl(this.fromNetwork.getImageUrl());
            socialProfile.setSecondarySubTitle(socialNetworkConnections.stringForDisplay);
            arrayList.add(socialProfile);
        }
        return arrayList;
    }

    public void setFromNetwork(SocialNetwork socialNetwork) {
        this.fromNetwork = socialNetwork;
    }
}
