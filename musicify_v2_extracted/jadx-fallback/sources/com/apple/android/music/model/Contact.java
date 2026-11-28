package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Contact {
    java.lang.String contactId;
    boolean isOnBoarded;
    boolean isPrivate;
    boolean isVerified;
    java.lang.String name;
    java.lang.String payload;

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter.class)
    java.lang.String profileImage;
    java.lang.String socialProfileId;

    @com.google.gson.annotations.SerializedName("reason")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ReasonTypeAdapter.class)
    java.lang.String stringForDisplay;
    float weight;

    public Contact() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getContactId() {
            r0 = this;
            java.lang.String r0 = r0.contactId
            return r0
    }

    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public java.lang.String getPayload() {
            r0 = this;
            java.lang.String r0 = r0.payload
            return r0
    }

    public java.lang.String getProfileImage() {
            r0 = this;
            java.lang.String r0 = r0.profileImage
            return r0
    }

    public java.lang.String getSocialProfileId() {
            r0 = this;
            java.lang.String r0 = r0.socialProfileId
            return r0
    }

    public java.lang.String getStringForDisplay() {
            r0 = this;
            java.lang.String r0 = r0.stringForDisplay
            return r0
    }

    public float getWeight() {
            r0 = this;
            float r0 = r0.weight
            return r0
    }

    public boolean isHashedContact() {
            r1 = this;
            java.lang.String r0 = r1.socialProfileId
            if (r0 != 0) goto Le
            java.lang.String r0 = r1.contactId
            if (r0 == 0) goto Le
            java.lang.String r1 = r1.payload
            if (r1 == 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public boolean isOnBoarded() {
            r0 = this;
            boolean r0 = r0.isOnBoarded
            return r0
    }

    public boolean isPrivate() {
            r0 = this;
            boolean r0 = r0.isPrivate
            return r0
    }

    public boolean isVerified() {
            r0 = this;
            boolean r0 = r0.isVerified
            return r0
    }
}
