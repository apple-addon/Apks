package com.apple.android.music.playback.model;

import android.net.Uri;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.download.C12348a;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentRating;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.Song;
import com.apple.android.music.utils.C15493F;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreMediaItemConverter {
    public static void applyArtworkJoeColors(StoreMediaItem storeMediaItem, String[] strArr) {
        storeMediaItem.artworkJoeColors = strArr;
    }

    public static StoreMediaItem applyEditorialVideo(StoreMediaItem storeMediaItem, Map<String, Object> map) {
        storeMediaItem.editorialVideos = map;
        return storeMediaItem;
    }

    private static int convertContentRating(PlaybackItem playbackItem) {
        if (!(playbackItem instanceof BasePlaybackItem)) {
            return playbackItem.isExplicit() ? 500 : 100;
        }
        ContentRating contentRating = ((BasePlaybackItem) playbackItem).getContentRating();
        if (contentRating == null) {
            return 0;
        }
        if (contentRating.getValue() != null) {
            return contentRating.getValue().intValue();
        }
        return contentRating.isExplicit() ? 500 : 100;
    }

    private static int convertType(int i10) {
        if (i10 != 1) {
            if (i10 == 2) {
                return 2;
            }
            if (i10 == 14) {
                return 6;
            }
            if (i10 == 27) {
                return 4;
            }
            if (i10 != 36) {
                if (i10 == 42) {
                    return 5;
                }
                if (i10 != 30) {
                    return i10 != 31 ? 0 : 7;
                }
                return 3;
            }
        }
        return 1;
    }

    public static StoreMediaItem fromPlaybackItem(PlaybackItem playbackItem) {
        boolean zIsStrictLibraryInstance;
        String subscriptionStoreId = playbackItem.getSubscriptionStoreId();
        if (subscriptionStoreId == null || "0".equals(subscriptionStoreId)) {
            subscriptionStoreId = playbackItem.getId();
        }
        StoreMediaItem storeMediaItem = new StoreMediaItem();
        storeMediaItem.f46961id = subscriptionStoreId;
        storeMediaItem.persistentId = playbackItem.getPersistentId();
        storeMediaItem.type = convertType(playbackItem.getContentType());
        storeMediaItem.playbackEndpointType = playbackItem.getPlaybackEndpointType();
        storeMediaItem.downloadParams = playbackItem.getDownloadParams();
        storeMediaItem.title = playbackItem.getTitle();
        storeMediaItem.albumId = playbackItem.getCollectionId();
        storeMediaItem.albumTitle = playbackItem.getCollectionName();
        storeMediaItem.artistName = playbackItem.getArtistName();
        storeMediaItem.albumArtistName = playbackItem.getArtistName();
        storeMediaItem.url = playbackItem.getUrl();
        storeMediaItem.artworkUrl = playbackItem.getImageUrl();
        storeMediaItem.artworkBgColor = C15493F.m19335o(playbackItem.getArtworkBGColor());
        storeMediaItem.artworkJoeColors = playbackItem.getArtworkJoeColors();
        storeMediaItem.genreName = null;
        storeMediaItem.composerName = getComposerName(playbackItem);
        storeMediaItem.available = playbackItem.isAvailable();
        storeMediaItem.duration = playbackItem.getPlaybackDuration();
        storeMediaItem.attribution = getAttribution(playbackItem);
        storeMediaItem.isVocalAttenuationAllowed = playbackItem.isVocalAttenuationAllowed();
        if (playbackItem instanceof BasePlaybackItem) {
            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) playbackItem;
            storeMediaItem.artistId = basePlaybackItem.getArtistId();
            zIsStrictLibraryInstance = basePlaybackItem.isStrictLibraryInstance();
        } else {
            zIsStrictLibraryInstance = false;
        }
        if (!zIsStrictLibraryInstance) {
            storeMediaItem.duration *= 1000;
        } else if (playbackItem.getContentType() != 27 && playbackItem.getContentType() != 30) {
            storeMediaItem.duration *= 1000;
        }
        if (storeMediaItem.duration <= 0) {
            storeMediaItem.duration = -1L;
        }
        storeMediaItem.releaseDate = null;
        storeMediaItem.albumTrackNumber = playbackItem.getTrackNumber();
        storeMediaItem.albumDiscNumber = playbackItem.getAlbumDiscNumber();
        storeMediaItem.albumDiscCount = 0;
        storeMediaItem.explicitContentRating = convertContentRating(playbackItem);
        storeMediaItem.lyricsAvailable = playbackItem.hasLyrics();
        String downloadLocation = playbackItem.getDownloadLocation();
        if (downloadLocation != null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            storeMediaItem.assetUrl = Uri.fromFile(new File(C12348a.m16286b(AppleMusicApplication.C10541a.m15193a()), downloadLocation)).toString();
        } else {
            storeMediaItem.assetUrl = playbackItem.getAssetUrl();
        }
        storeMediaItem.shouldBookmarkPlayPosition = playbackItem.shouldBookmarkPlayPosition();
        storeMediaItem.shouldShowComposerAsArtist = (playbackItem.getContentType() == 1 || playbackItem.getContentType() == 36) ? ((Song) playbackItem).isShowComposer() : false;
        storeMediaItem.audioTraits = playbackItem.getAudioTraits();
        storeMediaItem.assetsRootDir = playbackItem.getAssetRootDir();
        storeMediaItem.isFromContinuousPlayback = playbackItem.isContinuousPlayback();
        if (playbackItem instanceof Song) {
            storeMediaItem.editorialVideos = ((Song) playbackItem).getEditorialVideos();
        }
        Collection<CollectionItemView> socialProfiles = playbackItem.getSocialProfiles();
        if (socialProfiles != null) {
            Iterator<CollectionItemView> it = socialProfiles.iterator();
            if (it.hasNext()) {
                storeMediaItem.socialProfile = (SocialProfile) it.next();
            }
        }
        storeMediaItem.radioStationId = playbackItem.getRadioStationId();
        return storeMediaItem;
    }

    private static String getAttribution(PlaybackItem playbackItem) {
        if (playbackItem instanceof Song) {
            return ((Song) playbackItem).getAttribution();
        }
        return null;
    }

    private static String getComposerName(PlaybackItem playbackItem) {
        if (playbackItem instanceof Song) {
            return ((Song) playbackItem).getComposerName();
        }
        return null;
    }

    public static LibraryMediaItem applyEditorialVideo(LibraryMediaItem libraryMediaItem, Map<String, Object> map) {
        libraryMediaItem.editorialVideos = map;
        return libraryMediaItem;
    }

    public static void applyEditorialVideo(Song song, Map<String, Object> map) {
        song.setEditorialVideos(map);
    }
}
