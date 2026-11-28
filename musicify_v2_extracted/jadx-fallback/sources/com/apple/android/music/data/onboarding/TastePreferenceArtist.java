package com.apple.android.music.data.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TastePreferenceArtist extends com.apple.android.music.data.onboarding.TastePreference {
    static final android.os.Parcelable.Creator<com.apple.android.music.data.onboarding.TastePreferenceArtist> CREATOR = null;
    private java.lang.String imageURL;


    static {
            com.apple.android.music.data.onboarding.TastePreferenceArtist$1 r0 = new com.apple.android.music.data.onboarding.TastePreferenceArtist$1
            r0.<init>()
            com.apple.android.music.data.onboarding.TastePreferenceArtist.CREATOR = r0
            return
    }

    public TastePreferenceArtist(android.os.Parcel r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.String r1 = r1.readString()
            r0.imageURL = r1
            return
    }

    @Override // com.apple.android.music.data.onboarding.TastePreference, android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getImageURL() {
            r0 = this;
            java.lang.String r0 = r0.imageURL
            return r0
    }

    public void setImageURL(java.lang.String r1) {
            r0 = this;
            r0.imageURL = r1
            return
    }

    @Override // com.apple.android.music.data.onboarding.TastePreference, android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            super.writeToParcel(r1, r2)
            java.lang.String r0 = r0.imageURL
            r1.writeString(r0)
            return
    }
}
