package com.apple.android.music.playback.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.apple.android.music.playback.player.metadata.MetadataItem;
import com.apple.android.music.playback.util.MetadataUtil;
import java.io.Externalizable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class HlsRadioMediaItem extends RadioMediaItem implements Externalizable, PlayerHlsMediaItem {
    private static final String METADATA_ARTWORK_DESCRIPTION_PREFIX = "artworkURL_";
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: id */
    private String f46958id;
    private String itemAlbumTitle;
    private String itemArtistName;
    private SparseArray<String> itemImageUrls;
    private String itemTitle;
    private String url;
    public static final Parcelable.Creator<HlsRadioMediaItem> CREATOR = new Parcelable.Creator<HlsRadioMediaItem>() { // from class: com.apple.android.music.playback.model.HlsRadioMediaItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HlsRadioMediaItem createFromParcel(Parcel parcel) {
            return new HlsRadioMediaItem(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HlsRadioMediaItem[] newArray(int i10) {
            return new HlsRadioMediaItem[i10];
        }
    };
    public static final String KEY_SERVER_URL = HlsRadioMediaItem.class.getCanonicalName() + ".key_server_url";
    public static final String KEY_CERT_URL = HlsRadioMediaItem.class.getCanonicalName() + ".key_cert_url";
    private static final String TAG = "HlsRadioMediaItem";
    private static final Pattern IMAGE_URL_DIMENSION_PATTERN = Pattern.compile("([0-9]+)x([0-9]+)");

    public /* synthetic */ HlsRadioMediaItem(Parcel parcel, int i10) {
        this(parcel);
    }

    private MediaItemAsset assetForFlavors(String[] strArr) {
        MediaItemAsset value = null;
        for (String str : strArr) {
            for (Map.Entry<String, MediaItemAsset> entry : this.mFlavorToAssetMap.entrySet()) {
                String key = entry.getKey();
                value = entry.getValue();
                if (key.equalsIgnoreCase(str)) {
                    return value;
                }
            }
        }
        strArr.toString();
        this.mFlavorToAssetMap.toString();
        return value;
    }

    private static boolean sparseArrayEquals(SparseArray<String> sparseArray, SparseArray<String> sparseArray2) {
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            String str = sparseArray.get(iKeyAt);
            String str2 = sparseArray2.get(iKeyAt);
            if ((str != null && !str.equals(str2)) || (str == null && str2 != null)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public String getAlbumTitle() {
        String str;
        String albumTitle = super.getAlbumTitle();
        return (albumTitle != null || (str = this.itemAlbumTitle) == null) ? albumTitle : str;
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public String getArtistName() {
        String str;
        String artistName = super.getArtistName();
        return (artistName != null || (str = this.itemArtistName) == null) ? artistName : str;
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public String getArtworkUrl(int i10, int i11) {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem != null) {
            return storeMediaItem.getArtworkUrl(i10, i11);
        }
        int size = this.itemImageUrls.size();
        if (size <= 0) {
            String str = this.mStationImageUrl;
            if (str == null) {
                return null;
            }
            return MetadataUtil.replaceArtworkUrlDimensions(str, i10, i11, "cc");
        }
        int iKeyAt = this.itemImageUrls.keyAt(0);
        for (int i12 = 1; i12 < size; i12++) {
            int iKeyAt2 = this.itemImageUrls.keyAt(i12);
            if (iKeyAt2 >= i10 && (iKeyAt2 < iKeyAt || iKeyAt < i10)) {
                iKeyAt = iKeyAt2;
            }
        }
        return this.itemImageUrls.get(iKeyAt);
    }

    @Override // com.apple.android.music.playback.model.PlayerHlsMediaItem
    public String getKeyCertUrl(String[] strArr) {
        MediaItemAsset mediaItemAssetAssetForFlavors = assetForFlavors(strArr);
        if (mediaItemAssetAssetForFlavors != null) {
            return mediaItemAssetAssetForFlavors.getExtra(KEY_CERT_URL);
        }
        return null;
    }

    @Override // com.apple.android.music.playback.model.PlayerHlsMediaItem
    public String getKeyServerUrl(String[] strArr) {
        MediaItemAsset mediaItemAssetAssetForFlavors = assetForFlavors(strArr);
        if (mediaItemAssetAssetForFlavors != null) {
            return mediaItemAssetAssetForFlavors.getExtra(KEY_SERVER_URL);
        }
        return null;
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public String getPlaybackSource() {
        return PlaybackSource.HLS_STREAMING;
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public String getTitle() {
        StoreMediaItem storeMediaItem = this.mStoreItem;
        if (storeMediaItem != null) {
            return storeMediaItem.getTitle();
        }
        String str = this.itemTitle;
        return (str == null || str.isEmpty()) ? this.mStationTitle : this.itemTitle;
    }

    @Override // com.apple.android.music.playback.model.PlayerHlsMediaItem
    /* JADX INFO: renamed from: id */
    public String mo17001id() {
        return this.f46958id;
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isDownloadedAsset() {
        return false;
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem
    public boolean updatePlaybackMetadata(List<MetadataItem> list) {
        boolean z10;
        Iterator<MetadataItem> it = list.iterator();
        do {
            z10 = false;
            if (it.hasNext()) {
            }
            return z10;
        } while ("PRIV".equals(it.next().getId()));
        SparseArray<String> sparseArray = new SparseArray<>(4);
        String strValueAsString = null;
        String strValueAsString2 = null;
        String strValueAsString3 = null;
        for (MetadataItem metadataItem : list) {
            String id2 = metadataItem.getId();
            if (MetadataItem.ID_TYPE_ID3_TITLE.equals(id2)) {
                strValueAsString = metadataItem.valueAsString();
            } else if (MetadataItem.ID_TYPE_ID3_ALBUM_TITLE.equals(id2)) {
                strValueAsString2 = metadataItem.valueAsString();
            } else if (MetadataItem.ID_TYPE_ID3_ARTIST_NAME.equals(id2)) {
                strValueAsString3 = metadataItem.valueAsString();
            } else if (MetadataItem.ID_TYPE_ID3_USER_URL.equals(id2)) {
                String info = metadataItem.getInfo();
                String strValueAsString4 = metadataItem.valueAsString();
                if (info != null && info.startsWith(METADATA_ARTWORK_DESCRIPTION_PREFIX) && strValueAsString4 != null) {
                    Matcher matcher = IMAGE_URL_DIMENSION_PATTERN.matcher(strValueAsString4);
                    if (matcher.find()) {
                        sparseArray.put(Integer.valueOf(matcher.group(1)).intValue(), strValueAsString4);
                    }
                }
            }
        }
        String str = this.itemTitle;
        if ((str != null && !str.equals(strValueAsString)) || (this.itemTitle == null && strValueAsString != null)) {
            this.itemTitle = strValueAsString;
            z10 = true;
        }
        String str2 = this.itemAlbumTitle;
        if ((str2 != null && !str2.equals(strValueAsString2)) || (this.itemAlbumTitle == null && strValueAsString2 != null)) {
            this.itemAlbumTitle = strValueAsString2;
            z10 = true;
        }
        String str3 = this.itemArtistName;
        if ((str3 != null && !str3.equals(strValueAsString3)) || (this.itemArtistName == null && strValueAsString3 != null)) {
            this.itemArtistName = strValueAsString3;
            z10 = true;
        }
        if (!sparseArrayEquals(this.itemImageUrls, sparseArray)) {
            this.itemImageUrls = sparseArray;
            return true;
        }
        return z10;
    }

    @Override // com.apple.android.music.playback.model.PlayerHlsMediaItem
    public String url() {
        return this.url;
    }

    public HlsRadioMediaItem(PlayerRadioStation playerRadioStation) {
        super(playerRadioStation);
        setStreamType(PlayerRadioMediaItem.StreamType.HLS);
        this.itemImageUrls = new SparseArray<>(4);
        this.f46958id = playerRadioStation.getId();
        this.url = playerRadioStation.getUrl();
    }

    private HlsRadioMediaItem(Parcel parcel) {
        this.mStationTitle = parcel.readString();
        this.mStationUrl = parcel.readString();
        this.mStationImageUrl = parcel.readString();
        this.itemTitle = null;
        this.itemAlbumTitle = null;
        this.itemArtistName = null;
        this.itemImageUrls = new SparseArray<>(4);
    }

    public HlsRadioMediaItem() {
        this.itemImageUrls = new SparseArray<>(4);
    }
}
