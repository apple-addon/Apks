package com.apple.android.music.mediaapi.models.internals;

import ai.C8537n;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.PlaybackSource;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001¨\u0006\b"}, m26487d2 = {"flavorToString", "", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;", "flavorToNameString", "stringToFlavor", "nameStringToFlavor", "name", "SV_MediaApi_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AssetTokenFlavorKt {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AssetTokenFlavor.values().length];
            try {
                iArr[AssetTokenFlavor.PROVISIONAL_UPLOAD_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTokenFlavor.SD480P_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetTokenFlavor.HD720P_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTokenFlavor.SD_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetTokenFlavor.SD_VIDEO_WITH_PLUS_AUDIO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssetTokenFlavor.HD1080P_VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AssetTokenFlavor.HQ.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AssetTokenFlavor.LW.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AssetTokenFlavor.SLW.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AssetTokenFlavor.LWHQ.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AssetTokenFlavor.HLS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AssetTokenFlavor.UNKNOWN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String flavorToNameString(AssetTokenFlavor flavor) {
        C19981l.m26525g(flavor, "flavor");
        switch (WhenMappings.$EnumSwitchMapping$0[flavor.ordinal()]) {
            case 1:
                return "PROVISIONAL_UPLOAD_VIDEO";
            case 2:
                return "SD480P_VIDEO";
            case 3:
                return "HD720P_VIDEO";
            case 4:
                return "SD_VIDEO";
            case 5:
                return "SD_VIDEO_WITH_PLUS_AUDIO";
            case 6:
                return "HD1080P_VIDEO";
            case 7:
                return MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE;
            case 8:
                return MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_LOW_BITRATE;
            case 9:
                return MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_ULTRA_LOW_BITRATE;
            case 10:
                return MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE_LIGHTWEIGHT;
            case 11:
                return MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS;
            case 12:
                return "UNKNOWN";
            default:
                throw new C8537n();
        }
    }

    public static final String flavorToString(AssetTokenFlavor flavor) {
        C19981l.m26525g(flavor, "flavor");
        switch (WhenMappings.$EnumSwitchMapping$0[flavor.ordinal()]) {
            case 1:
                return "provisionalUploadVideo";
            case 2:
                return "sd480pVideo";
            case 3:
                return "720pHdVideo";
            case 4:
                return "sdVideo";
            case 5:
                return "sdVideoWithPlusAudio";
            case 6:
                return "1080pHdVideo";
            case 7:
                return "plus";
            case 8:
                return "lightweight";
            case 9:
                return "superLightweight";
            case 10:
                return "lightweightPlus";
            case 11:
                return "enhancedHls";
            case 12:
                return PlaybackSource.UNKNOWN;
            default:
                throw new C8537n();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final AssetTokenFlavor nameStringToFlavor(String name) {
        C19981l.m26525g(name, "name");
        switch (name.hashCode()) {
            case -2051873799:
                if (name.equals("HD1080P_VIDEO")) {
                    return AssetTokenFlavor.HD1080P_VIDEO;
                }
                break;
            case -1033844463:
                if (name.equals("SD480P_VIDEO")) {
                    return AssetTokenFlavor.SD480P_VIDEO;
                }
                break;
            case -788502701:
                if (name.equals("HD720P_VIDEO")) {
                    return AssetTokenFlavor.HD720P_VIDEO;
                }
                break;
            case 2313:
                if (name.equals(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE)) {
                    return AssetTokenFlavor.HQ;
                }
                break;
            case 2443:
                if (name.equals(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_LOW_BITRATE)) {
                    return AssetTokenFlavor.LW;
                }
                break;
            case 71631:
                if (name.equals(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS)) {
                    return AssetTokenFlavor.HLS;
                }
                break;
            case 82206:
                if (name.equals(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_ULTRA_LOW_BITRATE)) {
                    return AssetTokenFlavor.SLW;
                }
                break;
            case 2350036:
                if (name.equals(MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE_LIGHTWEIGHT)) {
                    return AssetTokenFlavor.LWHQ;
                }
                break;
            case 421505688:
                if (name.equals("SD_VIDEO_WITH_PLUS_AUDIO")) {
                    return AssetTokenFlavor.SD_VIDEO_WITH_PLUS_AUDIO;
                }
                break;
            case 1646512365:
                if (name.equals("SD_VIDEO")) {
                    return AssetTokenFlavor.SD_VIDEO;
                }
                break;
            case 2092741340:
                if (name.equals("PROVISIONAL_UPLOAD_VIDEO")) {
                    return AssetTokenFlavor.PROVISIONAL_UPLOAD_VIDEO;
                }
                break;
        }
        return AssetTokenFlavor.UNKNOWN;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final AssetTokenFlavor stringToFlavor(String flavor) {
        C19981l.m26525g(flavor, "flavor");
        switch (flavor.hashCode()) {
            case -2094703100:
                if (flavor.equals("720pHdVideo")) {
                    return AssetTokenFlavor.HD720P_VIDEO;
                }
                break;
            case -1549940570:
                if (flavor.equals("1080pHdVideo")) {
                    return AssetTokenFlavor.HD1080P_VIDEO;
                }
                break;
            case -1497247986:
                if (flavor.equals("lightweight")) {
                    return AssetTokenFlavor.LW;
                }
                break;
            case -1216131943:
                if (flavor.equals("enhancedHls")) {
                    return AssetTokenFlavor.HLS;
                }
                break;
            case -1003644472:
                if (flavor.equals("lightweightPlus")) {
                    return AssetTokenFlavor.LWHQ;
                }
                break;
            case -942728045:
                if (flavor.equals("superLightweight")) {
                    return AssetTokenFlavor.SLW;
                }
                break;
            case -708059162:
                if (flavor.equals("sd480pVideo")) {
                    return AssetTokenFlavor.SD480P_VIDEO;
                }
                break;
            case 3444122:
                if (flavor.equals("plus")) {
                    return AssetTokenFlavor.HQ;
                }
                break;
            case 203632556:
                if (flavor.equals("sdVideoWithPlusAudio")) {
                    return AssetTokenFlavor.SD_VIDEO_WITH_PLUS_AUDIO;
                }
                break;
            case 1471396634:
                if (flavor.equals("provisionalUploadVideo")) {
                    return AssetTokenFlavor.PROVISIONAL_UPLOAD_VIDEO;
                }
                break;
            case 1929273514:
                if (flavor.equals("sdVideo")) {
                    return AssetTokenFlavor.SD_VIDEO;
                }
                break;
        }
        return AssetTokenFlavor.UNKNOWN;
    }
}
