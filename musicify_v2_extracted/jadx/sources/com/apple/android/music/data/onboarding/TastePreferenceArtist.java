package com.apple.android.music.data.onboarding;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TastePreferenceArtist extends TastePreference {
    static final Parcelable.Creator<TastePreferenceArtist> CREATOR = new Parcelable.Creator<TastePreferenceArtist>() { // from class: com.apple.android.music.data.onboarding.TastePreferenceArtist.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TastePreferenceArtist createFromParcel(Parcel parcel) {
            return new TastePreferenceArtist(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TastePreferenceArtist[] newArray(int i10) {
            return new TastePreferenceArtist[i10];
        }
    };
    private String imageURL;

    public TastePreferenceArtist(Parcel parcel) {
        super(parcel);
        this.imageURL = parcel.readString();
    }

    @Override // com.apple.android.music.data.onboarding.TastePreference, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getImageURL() {
        return this.imageURL;
    }

    public void setImageURL(String str) {
        this.imageURL = str;
    }

    @Override // com.apple.android.music.data.onboarding.TastePreference, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.imageURL);
    }
}
