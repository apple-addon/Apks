package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialContactsResponse extends Z6.c {

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContactRecommendationTypeAdapter.class)
    private java.util.List<com.apple.android.music.model.Contact> contactsToInvite;

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContactRecommendationTypeAdapter.class)
    private java.util.List<com.apple.android.music.model.Contact> friendsToFollow;

    public SocialContactsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<com.apple.android.music.model.Contact> getContactsToFollow() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Contact> r0 = r0.friendsToFollow
            return r0
    }

    public java.util.List<com.apple.android.music.model.Contact> getContactsToInvite() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Contact> r0 = r0.contactsToInvite
            return r0
    }
}
