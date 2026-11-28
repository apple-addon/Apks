package com.apple.android.music.playback.model;

import android.util.JsonReader;
import android.util.JsonToken;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.typeadapter.ArtworkUrlBgColorTypeAdapter;
import com.google.android.exoplayer2.util.ColorParser;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p108F.C1199a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreMediaItemParser {
    private static final DateFormat RELEASE_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd", Locale.US);

    public static StoreMediaItemContainer deserializeFromJson(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() != JsonToken.BEGIN_OBJECT) {
            return new StoreMediaItemContainer(0, null, Collections.EMPTY_LIST);
        }
        StoreMediaItem storeMediaItem = new StoreMediaItem();
        List<String> childrenIds = Collections.EMPTY_LIST;
        Map<String, StoreMediaItem> children = Collections.EMPTY_MAP;
        jsonReader.beginObject();
        int containerKind = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("id".equals(strNextName)) {
                storeMediaItem.f46961id = nextString(jsonReader);
            } else if ("kind".equals(strNextName)) {
                String strNextString = nextString(jsonReader);
                storeMediaItem.type = parseKind(strNextString);
                containerKind = parseContainerKind(strNextString);
            } else if ("name".equals(strNextName)) {
                storeMediaItem.title = nextString(jsonReader);
            } else if ("collectionId".equals(strNextName)) {
                storeMediaItem.albumId = nextString(jsonReader);
            } else if ("collectionName".equals(strNextName)) {
                storeMediaItem.albumTitle = nextString(jsonReader);
            } else if (ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID.equals(strNextName)) {
                storeMediaItem.artistId = nextString(jsonReader);
            } else if ("artistName".equals(strNextName)) {
                storeMediaItem.artistName = nextString(jsonReader);
            } else if ("url".equals(strNextName)) {
                storeMediaItem.url = nextString(jsonReader);
            } else if ("artwork".equals(strNextName)) {
                ArtworkParse artwork = parseArtwork(jsonReader);
                if (artwork != null) {
                    storeMediaItem.artworkUrl = artwork.artworkURL;
                    storeMediaItem.artworkBgColor = artwork.artworkBGColor;
                }
            } else if ("genreNames".equals(strNextName)) {
                storeMediaItem.genreName = parseGenreNames(jsonReader);
            } else if ("genres".equals(strNextName)) {
                storeMediaItem.genreName = parseGenres(jsonReader);
            } else if ("composer".equals(strNextName)) {
                storeMediaItem.composerName = parseComposer(jsonReader);
            } else if ("offers".equals(strNextName)) {
                parseOffers(jsonReader, storeMediaItem);
            } else if ("releaseDate".equals(strNextName)) {
                storeMediaItem.releaseDate = parseReleaseDate(jsonReader);
            } else if ("trackNumber".equals(strNextName)) {
                storeMediaItem.albumTrackNumber = nextInt(jsonReader, 0);
            } else if ("trackCount".equals(strNextName)) {
                storeMediaItem.albumTrackCount = nextInt(jsonReader, 0);
            } else if ("discNumber".equals(strNextName)) {
                storeMediaItem.albumDiscNumber = nextInt(jsonReader, 0);
            } else if ("hasLyrics".equals(strNextName)) {
                storeMediaItem.lyricsAvailable = nextBoolean(jsonReader, false);
            } else if ("contentRatingsBySystem".equals(strNextName)) {
                storeMediaItem.explicitContentRating = parseContentRatings(jsonReader);
            } else if ("duration".equals(strNextName)) {
                long jNextLong = nextLong(jsonReader, -1L);
                if (jNextLong > 0) {
                    storeMediaItem.duration = jNextLong * 1000;
                } else {
                    storeMediaItem.duration = -1L;
                }
            } else if ("childrenIds".equals(strNextName)) {
                childrenIds = parseChildrenIds(jsonReader);
            } else if ("children".equals(strNextName)) {
                children = parseChildren(jsonReader);
            } else if ("shouldBookmarkPlayPosition".equals(strNextName)) {
                storeMediaItem.shouldBookmarkPlayPosition = nextBoolean(jsonReader, false);
            } else if ("showComposer".equals(strNextName)) {
                storeMediaItem.shouldShowComposerAsArtist = nextBoolean(jsonReader, false);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (containerKind == 0) {
            return new StoreMediaItemContainer(0, null, Collections.singletonList(storeMediaItem));
        }
        ArrayList arrayList = new ArrayList(childrenIds.size());
        Iterator<String> it = childrenIds.iterator();
        while (it.hasNext()) {
            StoreMediaItem storeMediaItem2 = children.get(it.next());
            if (storeMediaItem2 != null) {
                if (storeMediaItem2.artworkUrl == null) {
                    storeMediaItem2.artworkUrl = storeMediaItem.artworkUrl;
                }
                String str = storeMediaItem.artistName;
                if (str != null) {
                    storeMediaItem2.albumArtistName = str;
                }
                int i10 = storeMediaItem.albumTrackCount;
                if (i10 != 0) {
                    storeMediaItem2.albumTrackCount = i10;
                }
                if (storeMediaItem2.artworkBgColor == -1) {
                    storeMediaItem2.artworkBgColor = storeMediaItem.artworkBgColor;
                }
                arrayList.add(storeMediaItem2);
            }
        }
        return new StoreMediaItemContainer(containerKind, storeMediaItem.f46961id, arrayList);
    }

    private static boolean nextBoolean(JsonReader jsonReader, boolean z10) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return jsonReader.nextBoolean();
        }
        jsonReader.nextNull();
        return z10;
    }

    private static int nextInt(JsonReader jsonReader, int i10) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return jsonReader.nextInt();
        }
        jsonReader.nextNull();
        return i10;
    }

    private static long nextLong(JsonReader jsonReader, long j10) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return jsonReader.nextLong();
        }
        jsonReader.nextNull();
        return j10;
    }

    private static String nextString(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() != JsonToken.NULL) {
            return jsonReader.nextString();
        }
        jsonReader.nextNull();
        return null;
    }

    private static int parseArtBGColor(String str) {
        if (str == null) {
            return -1;
        }
        return str.charAt(0) == '#' ? ColorParser.parseCssColor(str) : ColorParser.parseCssColor("#".concat(str));
    }

    private static ArtworkParse parseArtwork(JsonReader jsonReader) throws IOException {
        ArtworkParse artworkParse = new ArtworkParse();
        artworkParse.artworkBGColor = -1;
        if (jsonReader.peek() == JsonToken.NULL) {
            return artworkParse;
        }
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("url".equals(strNextName)) {
                strNextString2 = nextString(jsonReader);
            } else if (ArtworkUrlBgColorTypeAdapter.FIELD_NAME_BACKGROUND_COLOR.equals(strNextName)) {
                strNextString = nextString(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (strNextString != null && !strNextString.isEmpty()) {
            try {
                artworkParse.artworkBGColor = parseArtBGColor(strNextString);
            } catch (IllegalArgumentException e10) {
                e10.printStackTrace();
            }
        }
        artworkParse.artworkURL = strNextString2;
        return artworkParse;
    }

    private static Map<String, StoreMediaItem> parseChildren(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            return Collections.EMPTY_MAP;
        }
        C1199a c1199a = new C1199a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            StoreMediaItemContainer storeMediaItemContainerDeserializeFromJson = deserializeFromJson(jsonReader);
            if (!storeMediaItemContainerDeserializeFromJson.items.isEmpty()) {
                c1199a.put(strNextName, storeMediaItemContainerDeserializeFromJson.items.get(0));
            }
        }
        jsonReader.endObject();
        return c1199a;
    }

    private static List<String> parseChildrenIds(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            String strNextString = nextString(jsonReader);
            if (strNextString != null && !strNextString.isEmpty()) {
                arrayList.add(strNextString);
            }
        }
        jsonReader.endArray();
        return arrayList;
    }

    private static String parseComposer(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        if (jsonReader.peek() == JsonToken.NULL) {
            return null;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if ("name".equals(jsonReader.nextName())) {
                strNextString = nextString(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return strNextString;
    }

    private static int parseContainerKind(String str) {
        if (Relationship.ALBUM_RELATIONSHIP_KEY.equals(str)) {
            return 1;
        }
        return Relationship.PLAYLIST_RELATIONSHIP_KEY.equals(str) ? 2 : 0;
    }

    private static int parseContentRatings(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        int iNextInt = 0;
        while (jsonReader.hasNext()) {
            jsonReader.nextName();
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if ("value".equals(jsonReader.nextName()) && iNextInt == 0) {
                    iNextInt = nextInt(jsonReader, 0);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        }
        jsonReader.endObject();
        return iNextInt;
    }

    private static String parseGenreNames(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        if (jsonReader.peek() == JsonToken.NULL) {
            return null;
        }
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (strNextString == null || strNextString.isEmpty()) {
                strNextString = nextString(jsonReader);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        return strNextString;
    }

    private static String parseGenres(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        if (jsonReader.peek() == JsonToken.NULL) {
            return null;
        }
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if ((strNextString == null || strNextString.isEmpty()) && "name".equals(strNextName)) {
                    strNextString = nextString(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        }
        jsonReader.endArray();
        return strNextString;
    }

    private static int parseKind(String str) {
        if (Relationship.SONG_RELATIONSHIP_KEY.equals(str)) {
            return 1;
        }
        if ("musicVideo".equals(str)) {
            return 2;
        }
        if ("movie".equals(str)) {
            return 3;
        }
        if ("tvEpisode".equals(str)) {
            return 4;
        }
        if ("uploadedAudio".equals(str)) {
            return 5;
        }
        return "uploadedVideo".equals(str) ? 6 : 0;
    }

    private static long parseOfferAssets(JsonReader jsonReader) throws IOException {
        jsonReader.beginArray();
        long jNextLong = -1;
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if ("duration".equals(jsonReader.nextName()) && jNextLong == -1) {
                    jNextLong = nextLong(jsonReader, -1L);
                    if (jNextLong > 0) {
                        jNextLong *= 1000;
                    }
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        }
        jsonReader.endArray();
        return jNextLong;
    }

    private static void parseOffers(JsonReader jsonReader, StoreMediaItem storeMediaItem) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            return;
        }
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            String strNextString = null;
            long offerAssets = -1;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if ("type".equals(strNextName)) {
                    strNextString = nextString(jsonReader);
                } else if (GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS.equals(strNextName)) {
                    offerAssets = parseOfferAssets(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            if (OfferKt.SUBSCRIPTION_OFFER.equals(strNextString)) {
                storeMediaItem.available = true;
                storeMediaItem.duration = offerAssets;
            }
        }
        jsonReader.endArray();
    }

    private static Date parseReleaseDate(JsonReader jsonReader) throws IOException {
        String strNextString = nextString(jsonReader);
        if (strNextString != null && !strNextString.isEmpty()) {
            try {
                return RELEASE_DATE_FORMAT.parse(strNextString);
            } catch (ParseException unused) {
            }
        }
        return null;
    }
}
