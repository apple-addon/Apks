package com.apple.android.music.playback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPlayerTrackInfo implements Parcelable {
    public static final Parcelable.Creator<MediaPlayerTrackInfo> CREATOR = new Parcelable.Creator<MediaPlayerTrackInfo>() { // from class: com.apple.android.music.playback.model.MediaPlayerTrackInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MediaPlayerTrackInfo createFromParcel(Parcel parcel) {
            return new MediaPlayerTrackInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MediaPlayerTrackInfo[] newArray(int i10) {
            return new MediaPlayerTrackInfo[i10];
        }
    };
    private final String displayName;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f45705id;
    private final String languageTag;
    private final int roleFlags;
    private final int type;

    public MediaPlayerTrackInfo(int i10, int i11, String str) {
        this(i10, i11, str, 0);
    }

    private static String capitaliseLanguageString(String str) {
        char c10;
        char[] charArray = str.toLowerCase().toCharArray();
        boolean z10 = false;
        for (int i10 = 0; i10 < charArray.length; i10++) {
            if (!z10 && Character.isLetter(charArray[i10])) {
                charArray[i10] = Character.toUpperCase(charArray[i10]);
                z10 = true;
            } else if (Character.isWhitespace(charArray[i10]) || (c10 = charArray[i10]) == '.' || c10 == '\'') {
                z10 = false;
            }
        }
        return String.valueOf(charArray);
    }

    private String createDisplayName() {
        int i10 = this.type;
        String displayName = null;
        if (i10 == 3 || i10 == 4) {
            String languageTag = getLanguageTag();
            if (languageTag != null) {
                if (languageTag.contains("cmn")) {
                    languageTag = languageTag.replace("cmn", "zh");
                }
                Locale localeForLanguageTag = Locale.forLanguageTag(languageTag);
                if (localeForLanguageTag != null) {
                    displayName = localeForLanguageTag.getDisplayName();
                }
            }
            if (displayName == null) {
                displayName = languageTag;
            }
        }
        return displayName != null ? capitaliseLanguageString(displayName) : "";
    }

    private static String formatType(int i10) {
        if (i10 == 1) {
            return MimeTypes.BASE_TYPE_AUDIO;
        }
        if (i10 == 2) {
            return MimeTypes.BASE_TYPE_VIDEO;
        }
        if (i10 == 3) {
            return "closed caption";
        }
        if (i10 != 4) {
            return null;
        }
        return "subtitle";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaPlayerTrackInfo)) {
            return false;
        }
        MediaPlayerTrackInfo mediaPlayerTrackInfo = (MediaPlayerTrackInfo) obj;
        return this.type == mediaPlayerTrackInfo.type && (str = this.languageTag) != null && str.equals(mediaPlayerTrackInfo.languageTag) && this.roleFlags == mediaPlayerTrackInfo.roleFlags;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public int getId() {
        return this.f45705id;
    }

    public String getLanguageTag() {
        return this.languageTag;
    }

    public int getRoleFlags() {
        return this.roleFlags;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = 527 + this.type;
        String str = this.languageTag;
        if (str != null) {
            iHashCode = (iHashCode * 31) + str.hashCode();
        }
        int i10 = this.roleFlags;
        return i10 != 0 ? (iHashCode * 31) + i10 : iHashCode;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "MediaPlayerTrackInfo{type = %s, id = %d, language = %s roleFlags: %d}", formatType(this.type), Integer.valueOf(this.f45705id), this.languageTag, Integer.valueOf(this.roleFlags));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.type);
        parcel.writeInt(this.f45705id);
        parcel.writeString(this.languageTag);
        parcel.writeString(this.displayName);
        parcel.writeInt(this.roleFlags);
    }

    public MediaPlayerTrackInfo(int i10, int i11, String str, int i12) {
        this.type = i10;
        this.f45705id = i11;
        this.languageTag = str;
        this.displayName = createDisplayName();
        this.roleFlags = i12;
    }

    public MediaPlayerTrackInfo(Parcel parcel) {
        this.type = parcel.readInt();
        this.f45705id = parcel.readInt();
        this.languageTag = parcel.readString();
        this.displayName = parcel.readString();
        this.roleFlags = parcel.readInt();
    }
}
