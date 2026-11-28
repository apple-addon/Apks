package com.apple.android.music.playback.model;

import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreMediaItemRadioParser {
    private static final DateFormat RELEASE_DATE_FORMAT = new SimpleDateFormat("MMM dd, yyyy", Locale.US);

    public static StoreMediaItem deserializeFromDictionary(CFTypes.CFDictionary cFDictionary) {
        StoreMediaItem storeMediaItem = new StoreMediaItem();
        parseAdamId(cFDictionary, storeMediaItem);
        parseAlbumId(cFDictionary, storeMediaItem);
        parseExplicit(cFDictionary, storeMediaItem);
        if (cFDictionary.containsKey(TtmlNode.TAG_METADATA)) {
            CFTypes.CFDictionary cFDictionary2 = new CFTypes.CFDictionary(cFDictionary.get(TtmlNode.TAG_METADATA));
            parseMetadata(cFDictionary2, storeMediaItem);
            cFDictionary2.deallocate();
        } else {
            parseMetadata(cFDictionary, storeMediaItem);
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        storeMediaItem.assetsRootDir = C12348a.m16286b(AppleMusicApplication.C10541a.m15193a()).getAbsolutePath();
        return storeMediaItem;
    }

    private static void parseAdamId(CFTypes.CFDictionary cFDictionary, StoreMediaItem storeMediaItem) {
        if (storeMediaItem.f46961id != null) {
            return;
        }
        Long l = parseLong(cFDictionary, GetTracksResponseConstants.RESPONSE_KEY_TRACK_ID);
        if (l == null) {
            l = parseLong(cFDictionary, "id");
        }
        if (l != null) {
            storeMediaItem.f46961id = l.toString();
        }
    }

    private static void parseAlbumId(CFTypes.CFDictionary cFDictionary, StoreMediaItem storeMediaItem) {
        Long l;
        if (storeMediaItem.albumId == null && (l = parseLong(cFDictionary, "album-id")) != null) {
            storeMediaItem.albumId = l.toString();
        }
    }

    private static void parseArtistId(CFTypes.CFDictionary cFDictionary, StoreMediaItem storeMediaItem) {
        Long l = parseLong(cFDictionary, ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID);
        if (l != null) {
            storeMediaItem.artistId = l.toString();
        }
    }

    private static String parseArtwork(CFTypes.CFDictionary cFDictionary) {
        String string = null;
        if (cFDictionary.containsKey("artwork")) {
            CFTypes.CFType cFType = new CFTypes.CFType(cFDictionary.get("artwork"));
            if (CFTypes.CFGetTypeID(cFType) == CFTypes.CFArrayGetTypeID()) {
                CFTypes.CFArray cFArray = new CFTypes.CFArray(cFDictionary.get("artwork"));
                int size = (int) cFArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    CFTypes.CFDictionary cFDictionary2 = new CFTypes.CFDictionary(cFArray.get(i10));
                    Long l = parseLong(cFDictionary2, "width");
                    if (l != null && l.longValue() > 0) {
                        string = parseString(cFDictionary2, "url");
                    }
                    cFDictionary2.deallocate();
                }
                cFArray.deallocate();
            } else if (CFTypes.CFGetTypeID(cFType) == CFTypes.CFDictionaryGetTypeID()) {
                CFTypes.CFDictionary cFDictionary3 = new CFTypes.CFDictionary(cFDictionary.get("artwork"));
                String string2 = parseString(cFDictionary3, "url");
                cFDictionary3.deallocate();
                string = string2;
            }
            cFType.deallocate();
        }
        return string;
    }

    private static MediaAssetInfo parseAsset(CFTypes.CFDictionary cFDictionary, long j10, int i10) {
        MediaAssetInfo mediaAssetInfo = new MediaAssetInfo(j10, j10, parseString(cFDictionary, GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR), 3, i10, MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD);
        mediaAssetInfo.setDownloadUrl(parseString(cFDictionary, "URL"));
        mediaAssetInfo.setDownloadKey(parseString(cFDictionary, "downloadKey"));
        if (cFDictionary.containsKey("sinfs")) {
            CFTypes.CFArray cFArray = new CFTypes.CFArray(cFDictionary.get("sinfs"));
            int size = (int) cFArray.size();
            for (int i11 = 0; i11 < size; i11++) {
                CFTypes.CFDictionary cFDictionary2 = new CFTypes.CFDictionary(cFArray.get(i11));
                Long l = parseLong(cFDictionary2, "id");
                byte[] data = parseData(cFDictionary2, "dpInfo");
                byte[] data2 = parseData(cFDictionary2, "sinf1");
                byte[] data3 = parseData(cFDictionary2, "sinf2");
                if (l != null) {
                    mediaAssetInfo.addDpInfo(l.intValue(), data);
                    mediaAssetInfo.addSinf(l.intValue(), data2, data3);
                }
                cFDictionary2.deallocate();
            }
            cFArray.deallocate();
        }
        return mediaAssetInfo;
    }

    public static Map<String, MediaAssetInfo> parseAssetInfo(CFTypes.CFDictionary cFDictionary, String str) {
        if (!cFDictionary.containsKey(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSET_INFO)) {
            return Collections.EMPTY_MAP;
        }
        CFTypes.CFDictionary cFDictionary2 = new CFTypes.CFDictionary(cFDictionary.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSET_INFO));
        int drmType = parseDrmType(cFDictionary2);
        if (drmType == 0) {
            cFDictionary2.deallocate();
            return Collections.EMPTY_MAP;
        }
        C1199a c1199a = new C1199a();
        if (cFDictionary2.containsKey(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS)) {
            CFTypes.CFArray cFArray = new CFTypes.CFArray(cFDictionary2.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS));
            int size = (int) cFArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                CFTypes.CFDictionary cFDictionary3 = new CFTypes.CFDictionary(cFArray.get(i10));
                MediaAssetInfo asset = parseAsset(cFDictionary3, Long.parseLong(str), drmType);
                cFDictionary3.deallocate();
                c1199a.put(asset.getFlavor(), asset);
            }
            cFArray.deallocate();
        }
        cFDictionary2.deallocate();
        return c1199a;
    }

    private static Boolean parseBoolean(CFTypes.CFDictionary cFDictionary, String str) {
        if (!cFDictionary.containsKey(str)) {
            return null;
        }
        CFTypes.CFBoolean cFBoolean = new CFTypes.CFBoolean(cFDictionary.get(str));
        boolean zBooleanValue = cFBoolean.booleanValue();
        cFBoolean.deallocate();
        return Boolean.valueOf(zBooleanValue);
    }

    private static byte[] parseData(CFTypes.CFDictionary cFDictionary, String str) {
        if (!cFDictionary.containsKey(str)) {
            return new byte[0];
        }
        CFTypes.CFData cFData = new CFTypes.CFData(cFDictionary.get(str));
        byte[] bArr = (byte[]) cFData.asJavaType();
        cFData.deallocate();
        return bArr;
    }

    private static int parseDrmType(CFTypes.CFDictionary cFDictionary) {
        String string = parseString(cFDictionary, "drm-type");
        if ("dpinfo".equals(string)) {
            return 4;
        }
        return OfferKt.SUBSCRIPTION_OFFER.equals(string) ? 3 : 0;
    }

    private static void parseDuration(CFTypes.CFDictionary cFDictionary, StoreMediaItem storeMediaItem) {
        if (cFDictionary.containsKey(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS)) {
            CFTypes.CFArray cFArray = new CFTypes.CFArray(cFDictionary.get(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS));
            if (((int) cFArray.size()) > 0) {
                CFTypes.CFDictionary cFDictionary2 = new CFTypes.CFDictionary(cFArray.get(0));
                Long l = parseLong(cFDictionary2, "duration");
                if (l != null) {
                    storeMediaItem.duration = l.longValue() * 1000;
                }
                cFDictionary2.deallocate();
            }
            cFArray.deallocate();
        }
    }

    private static void parseExplicit(CFTypes.CFDictionary cFDictionary, StoreMediaItem storeMediaItem) {
        Boolean bool = parseBoolean(cFDictionary, GetTracksResponseConstants.RESPONSE_KEY_STATION_IS_EXPLICIT);
        if (bool != null) {
            storeMediaItem.explicitContentRating = bool.booleanValue() ? 500 : 100;
        }
    }

    private static int parseKind(CFTypes.CFDictionary cFDictionary) {
        return "Song".equals(parseString(cFDictionary, "kind")) ? 1 : 0;
    }

    private static Long parseLong(CFTypes.CFDictionary cFDictionary, String str) {
        if (!cFDictionary.containsKey(str)) {
            return null;
        }
        CFTypes.CFNumber cFNumber = new CFTypes.CFNumber(cFDictionary.get(str));
        long jLongValue = cFNumber.longValue();
        cFNumber.deallocate();
        return Long.valueOf(jLongValue);
    }

    private static void parseLyricsFlag(CFTypes.CFDictionary cFDictionary, StoreMediaItem storeMediaItem) {
        Boolean bool = parseBoolean(cFDictionary, "hasLyrics");
        if (bool != null) {
            storeMediaItem.lyricsAvailable = bool.booleanValue();
        }
    }

    private static void parseMetadata(CFTypes.CFDictionary cFDictionary, StoreMediaItem storeMediaItem) {
        parseAdamId(cFDictionary, storeMediaItem);
        parseAlbumId(cFDictionary, storeMediaItem);
        storeMediaItem.type = parseKind(cFDictionary);
        storeMediaItem.title = parseString(cFDictionary, "name");
        storeMediaItem.albumTitle = parseString(cFDictionary, "collectionName");
        parseArtistId(cFDictionary, storeMediaItem);
        storeMediaItem.artistName = parseString(cFDictionary, "artistName");
        storeMediaItem.url = parseString(cFDictionary, "url");
        storeMediaItem.artworkUrl = parseArtwork(cFDictionary);
        storeMediaItem.releaseDate = parseReleaseDate(cFDictionary);
        if (cFDictionary.containsKey("isVocalAttenuationAllowed")) {
            storeMediaItem.isVocalAttenuationAllowed = Boolean.TRUE.equals(parseBoolean(cFDictionary, "isVocalAttenuationAllowed"));
        } else {
            storeMediaItem.isVocalAttenuationAllowed = false;
        }
        parseOffers(cFDictionary, storeMediaItem);
        parseLyricsFlag(cFDictionary, storeMediaItem);
        storeMediaItem.artworkBgColor = 0;
    }

    private static void parseOffers(CFTypes.CFDictionary cFDictionary, StoreMediaItem storeMediaItem) {
        if (cFDictionary.containsKey("offers")) {
            CFTypes.CFArray cFArray = new CFTypes.CFArray(cFDictionary.get("offers"));
            int size = (int) cFArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                CFTypes.CFDictionary cFDictionary2 = new CFTypes.CFDictionary(cFArray.get(i10));
                if (OfferKt.SUBSCRIPTION_OFFER.equals(parseString(cFDictionary2, "type"))) {
                    storeMediaItem.available = true;
                    parseDuration(cFDictionary2, storeMediaItem);
                    cFDictionary2.deallocate();
                    break;
                }
                cFDictionary2.deallocate();
            }
            cFArray.deallocate();
        }
    }

    private static Date parseReleaseDate(CFTypes.CFDictionary cFDictionary) {
        String string = parseString(cFDictionary, "releaseDate");
        if (string != null && !string.isEmpty()) {
            try {
                return RELEASE_DATE_FORMAT.parse(string);
            } catch (ParseException unused) {
            }
        }
        return null;
    }

    private static String parseString(CFTypes.CFDictionary cFDictionary, String str) {
        if (!cFDictionary.containsKey(str)) {
            return null;
        }
        CFTypes.CFString cFString = new CFTypes.CFString(cFDictionary.get(str));
        String string = cFString.toString();
        cFString.deallocate();
        return string;
    }
}
