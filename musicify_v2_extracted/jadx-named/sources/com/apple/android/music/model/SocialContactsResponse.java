package com.apple.android.music.model;

import com.apple.android.music.typeadapter.ContactRecommendationTypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialContactsResponse extends C8236c {

    @JsonAdapter(ContactRecommendationTypeAdapter.class)
    private List<Contact> contactsToInvite;

    @JsonAdapter(ContactRecommendationTypeAdapter.class)
    private List<Contact> friendsToFollow;

    public List<Contact> getContactsToFollow() {
        return this.friendsToFollow;
    }

    public List<Contact> getContactsToInvite() {
        return this.contactsToInvite;
    }
}
