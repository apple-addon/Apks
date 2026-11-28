package com.apple.android.music.model.social;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ContactsPageData {
    private java.util.List<com.apple.android.music.model.SocialProfile> contactsToFollow;
    private java.util.List<com.apple.android.music.model.SocialProfile> contactsToInvite;
    private java.util.List<com.apple.android.music.model.SocialNetwork> socialNetworks;

    public ContactsPageData(java.util.List<com.apple.android.music.model.SocialProfile> r1, java.util.List<com.apple.android.music.model.SocialProfile> r2) {
            r0 = this;
            r0.<init>()
            r0.contactsToFollow = r1
            r0.contactsToInvite = r2
            return
    }

    public java.util.List<com.apple.android.music.model.SocialProfile> getContactsToFollow() {
            r0 = this;
            java.util.List<com.apple.android.music.model.SocialProfile> r0 = r0.contactsToFollow
            return r0
    }

    public java.util.List<com.apple.android.music.model.SocialProfile> getContactsToInvite() {
            r0 = this;
            java.util.List<com.apple.android.music.model.SocialProfile> r0 = r0.contactsToInvite
            return r0
    }

    public java.util.List<com.apple.android.music.model.SocialNetwork> getSocialNetworks() {
            r0 = this;
            java.util.List<com.apple.android.music.model.SocialNetwork> r0 = r0.socialNetworks
            return r0
    }

    public void setContactsToFollow(java.util.List<com.apple.android.music.model.SocialProfile> r1) {
            r0 = this;
            r0.contactsToFollow = r1
            return
    }

    public void setContactsToInvite(java.util.List<com.apple.android.music.model.SocialProfile> r1) {
            r0 = this;
            r0.contactsToInvite = r1
            return
    }

    public void setSocialNetworks(java.util.List<com.apple.android.music.model.SocialNetwork> r1) {
            r0 = this;
            r0.socialNetworks = r1
            return
    }
}
