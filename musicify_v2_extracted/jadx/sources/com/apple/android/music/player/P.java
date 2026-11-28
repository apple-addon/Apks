package com.apple.android.music.player;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.Artist;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.Song;
import com.apple.android.music.model.UploadedSong;
import com.apple.android.music.model.UploadedVideo;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.LibraryMediaItem;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.util.SerializationUtils;
import com.google.android.gms.internal.measurement.C4609h0;
import com.google.gson.Gson;
import java.util.Collections;
import java.util.List;
import p202ja.C5143u0;
import p509z3.C7056t;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f46089a = new P();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Gson f46090b = new Gson();

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p169hi.b f46091a = C4609h0.e(PlayerRadioMediaItem.StreamType.values());
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46092a;

        static {
            int[] iArr = new int[PlayerRadioMediaItem.StreamType.values().length];
            try {
                iArr[PlayerRadioMediaItem.StreamType.HLS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerRadioMediaItem.StreamType.PLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerRadioMediaItem.StreamType.M3U.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlayerRadioMediaItem.StreamType.Shoutcast.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f46092a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends BasePlaybackItem {
        @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
        public final boolean hasVideo() {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends BasePlaybackItem {
        @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
        public final boolean hasVideo() {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    public static final BaseContentItem a(p509z3.y yVar) {
        BaseContentItem baseContentItem;
        RadioStation.StreamType streamType;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        String string;
        Bundle bundle4;
        Bundle bundle5;
        int i10 = (yVar == null || (bundle5 = yVar.f87167J) == null) ? 0 : bundle5.getInt(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_TYPE, 0);
        String string2 = null;
        if (i10 == 0) {
            baseContentItem = new BaseContentItem(0);
        } else if (i10 == 6) {
            RadioStation radioStation = new RadioStation();
            if (yVar != null || (bundle4 = yVar.f87167J) == null) {
                string = null;
            } else {
                string = bundle4.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_HASH_ID);
            }
            radioStation.setHashId(string);
            baseContentItem = radioStation;
        } else if (i10 == 2) {
            baseContentItem = new Playlist();
        } else if (i10 != 3) {
            baseContentItem = i10 != 4 ? new Album() : new Artist();
        } else {
            RadioStation radioStation2 = new RadioStation();
            if (yVar != null) {
                string = null;
            } else {
                string = null;
            }
            radioStation2.setHashId(string);
            baseContentItem = radioStation2;
        }
        if (yVar != null && (bundle3 = yVar.f87167J) != null) {
            String string3 = bundle3.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID);
            if (string3 != null) {
                baseContentItem.setId(string3);
            }
            baseContentItem.setPersistentId(bundle3.getLong(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_PERSISTENT_ID));
            String string4 = bundle3.getString(MediaSessionConstants.METADATA_KEY_CONTAINER_ARTWORK_TOKEN);
            if (string4 != null) {
                baseContentItem.setArtworkToken(string4);
            }
            String string5 = bundle3.getString(MediaSessionConstants.PLAYBACK_STATE_EXTRA_SOURCE_CONTAINER_TITLE);
            if (string5 != null) {
                baseContentItem.setTitle(string5);
            }
        }
        if (baseContentItem instanceof RadioStation) {
            PlayerRadioMediaItem.StreamType streamType2 = (PlayerRadioMediaItem.StreamType) p042bi.v.e0((yVar == null || (bundle2 = yVar.f87167J) == null) ? PlayerRadioMediaItem.StreamType.Other.ordinal() : bundle2.getInt(MediaSessionConstants.METADATA_KEY_STREAM_TYPE, PlayerRadioMediaItem.StreamType.Other.ordinal()), a.f46091a);
            if (streamType2 == null) {
                streamType2 = PlayerRadioMediaItem.StreamType.Other;
            }
            RadioStation radioStation3 = (RadioStation) baseContentItem;
            f46089a.getClass();
            int i11 = streamType2 == null ? -1 : b.f46092a[streamType2.ordinal()];
            if (i11 == 1) {
                streamType = RadioStation.StreamType.HLS;
            } else if (i11 == 2) {
                streamType = RadioStation.StreamType.PLS;
            } else if (i11 != 3) {
                streamType = i11 != 4 ? RadioStation.StreamType.Other : RadioStation.StreamType.Shoutcast;
            } else {
                streamType = RadioStation.StreamType.M3U;
            }
            radioStation3.setStreamType(streamType);
            if (yVar != null && (bundle = yVar.f87167J) != null) {
                string2 = bundle.getString(MediaSessionConstants.METADATA_KEY_STATION_PROVIDER_NAME);
            }
            radioStation3.setStationProviderName(string2);
        }
        return baseContentItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static final PlaybackItem b(p509z3.y metadata) {
        ?? song;
        String[] strArr;
        kotlin.jvm.internal.l.g(metadata, "metadata");
        Bundle bundle = metadata.f87167J;
        if (bundle == null) {
            return new d(0);
        }
        int i10 = bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE);
        int i11 = bundle.getInt(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_TYPE, 0);
        if (i10 == 1) {
            song = new Song();
        } else if (i10 == 2) {
            song = new MusicVideo();
        } else if (i10 == 3) {
            song = new Movie();
        } else if (i10 == 5) {
            song = new UploadedSong();
        } else if (i10 == 6) {
            song = new UploadedVideo();
        } else if (i11 == 3 || i11 == 6) {
            RadioStation radioStation = new RadioStation();
            radioStation.setHashId(bundle.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_HASH_ID));
            song = radioStation;
        } else {
            song = new c(0);
        }
        song.setQueueId(bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID));
        if (song instanceof RadioStation) {
            ((RadioStation) song).setId(bundle.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID));
        } else {
            song.setId(bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_ID));
        }
        song.setIsVocalAttenuationAllowed(bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_VOCAL_ATTENUATION_ALLOWED));
        song.setContainerId(bundle.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID));
        song.setPersistentId(bundle.getLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID));
        song.setPlaylistItemPersistentId(bundle.getLong(MediaSessionConstants.METADATA_KEY_PLAYLIST_ITEM_PERSISTENT_ID));
        song.setUrl(bundle.getString(MediaSessionConstants.METADATA_KEY_MEDIA_URI));
        CharSequence charSequence = metadata.f87169a;
        song.setTitle(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = metadata.f87170b;
        song.setArtistName(charSequence2 != null ? charSequence2.toString() : null);
        Uri uri = metadata.f87181n;
        song.setImageUrl(uri != null ? uri.toString() : null);
        Integer num = metadata.f87182o;
        song.setTrackNumber(num != null ? num.intValue() : 0);
        song.setCollectionId(bundle.getString(MediaSessionConstants.METADATA_KEY_ALBUM_ID));
        CharSequence charSequence3 = metadata.f87171c;
        song.setCollectionName(charSequence3 != null ? charSequence3.toString() : null);
        song.setExplicitContent(bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_EXPLICIT));
        song.setRadioLikeState(bundle.getInt(MediaSessionConstants.METADATA_KEY_RADIO_LIKE_STATE));
        song.setIsLiveRadio(bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_LIVE_RADIO_STATION));
        Long l = metadata.f87176h;
        song.setPlaybackDuration(l != null ? l.longValue() / 1000 : -1L);
        song.setHasLyrics(bundle.getBoolean(MediaSessionConstants.METADATA_KEY_HAS_LYRICS));
        song.setHasCustomLyrics(bundle.getBoolean(MediaSessionConstants.METADATA_KEY_HAS_CUSTOM_LYRICS));
        song.setCustomLyrics(bundle.getString(MediaSessionConstants.METADATA_KEY_CUSTOM_LYRICS));
        song.setStationProviderName(bundle.getString(MediaSessionConstants.METADATA_KEY_STATION_PROVIDER_NAME));
        song.setOfflineLyricsFilePath(bundle.getString(MediaSessionConstants.METADATA_KEY_OFFLINE_LYRICS_FILE_PATH));
        song.setArtistId(bundle.getString(MediaSessionConstants.METADATA_KEY_ARTIST_ID));
        song.setCollectionPersistentId(bundle.getLong(MediaSessionConstants.METADATA_KEY_COLLECTION_PERSISTENT_ID));
        song.setIsFromCollaborativeContainer(bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_PLAYLIST_COLLABORATIVE));
        song.setContainerCollaboratorStatus(bundle.getInt(MediaSessionConstants.METADATA_KEY_CONTAINER_COLLABORATOR_STATUS));
        song.setReactionCount(bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_REACTION_COUNT));
        int i12 = bundle.getInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, -1);
        if ((song.getContentType() == 1 || song.getContentType() == 2) && i12 != -1 && (song instanceof BasePlaybackItem)) {
            ((BasePlaybackItem) song).setLikeState(i12);
        }
        song.setArtworkBGColor(com.apple.android.music.utils.F.j(bundle.getInt(MediaSessionConstants.METADATA_KEY_ARTWORK_BACKGROUND_COLOR)));
        String string = bundle.getString(MediaSessionConstants.METADATA_KEY_ARTWORK_JOE_COLORS);
        if (string != null) {
            try {
                gk.r rVar = com.apple.android.music.utils.B0.f51059a;
                rVar.getClass();
                strArr = (String[]) rVar.b(new fk.i0(kotlin.jvm.internal.G.f62970a.b(String.class), p066ck.a.b(fk.o0.f58340a)), string);
            } catch (Exception unused) {
                strArr = null;
            }
            song.setArtworkJoeColors(strArr);
        }
        if (song instanceof Song) {
            Song song2 = (Song) song;
            song2.setShowComposer(bundle.getBoolean(MediaSessionConstants.METADATA_KEY_SHOW_COMPOSER_AS_ARTIST));
            CharSequence charSequence4 = metadata.f87159B;
            song2.setDescription(charSequence4 != null ? charSequence4.toString() : null);
            String string2 = bundle.getString(MediaSessionConstants.METADATA_KEY_EDITORIAL_VIDEOS);
            if (TextUtils.isEmpty(string2) || !C5143u0.c()) {
                song2.setEditorialVideos(Collections.EMPTY_MAP);
            } else {
                song2.setEditorialVideos(SerializationUtils.deserializeStringObjectMap(string2));
            }
        }
        if (song instanceof BasePlaybackItem) {
            BasePlaybackItem basePlaybackItem = (BasePlaybackItem) song;
            basePlaybackItem.setPlaybackEndpointType(bundle.getInt(MediaSessionConstants.METADATA_KEY_PLAYBACK_ENDPOINT_TYPE));
            if (basePlaybackItem.getPlaybackEndpointType() != 2) {
                basePlaybackItem.setSubscriptionStoreId(basePlaybackItem.getId());
            }
        }
        return song;
    }

    public static Bundle c(PlayerMediaItem playerMediaItem, MediaPlayerController mediaPlayerController) {
        Bundle bundle = new Bundle();
        bundle.putLong(MediaSessionConstants.METADATA_KEY_PERSISTENT_ID, playerMediaItem.getPersistentId());
        String subscriptionStoreId = playerMediaItem.getSubscriptionStoreId();
        if (subscriptionStoreId == null) {
            subscriptionStoreId = String.valueOf(playerMediaItem.getPersistentId());
        }
        bundle.putString(MediaSessionConstants.METADATA_KEY_MEDIA_ID, subscriptionStoreId);
        bundle.putString(MediaSessionConstants.METADATA_KEY_MEDIA_URI, playerMediaItem.getUrl());
        bundle.putLong(MediaSessionConstants.METADATA_KEY_PLAYLIST_ITEM_PERSISTENT_ID, playerMediaItem.getPlaylistItemPersistentId());
        bundle.putLong(MediaSessionConstants.METADATA_KEY_COLLECTION_PERSISTENT_ID, playerMediaItem.getCollectionPersistentId());
        bundle.putInt(MediaSessionConstants.METADATA_KEY_PLAYBACK_ENDPOINT_TYPE, playerMediaItem.getPlaybackEndpointType());
        if (mediaPlayerController != null) {
            bundle.putString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID, mediaPlayerController.getCurrentContainerStoreId());
            bundle.putLong(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_PERSISTENT_ID, mediaPlayerController.getCurrentContainerPersistentId());
            bundle.putString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_HASH_ID, mediaPlayerController.getCurrentContainerHashId());
            bundle.putInt(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_TYPE, mediaPlayerController.getCurrentContainerType());
            bundle.putInt(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_INDEX, mediaPlayerController.getCurrentContainerIndex());
            bundle.putString(MediaSessionConstants.METADATA_KEY_CONTAINER_ARTWORK_TOKEN, mediaPlayerController.getContainerArtworkToken());
        }
        bundle.putInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE, playerMediaItem.getType());
        bundle.putString(MediaSessionConstants.METADATA_KEY_ARTIST_ID, playerMediaItem.getArtistSubscriptionStoreId());
        bundle.putString(MediaSessionConstants.METADATA_KEY_ALBUM_ID, playerMediaItem.getAlbumSubscriptionStoreId());
        bundle.putBoolean(MediaSessionConstants.METADATA_KEY_HAS_LYRICS, playerMediaItem.hasLyricsAvailable());
        bundle.putBoolean(MediaSessionConstants.METADATA_KEY_HAS_CUSTOM_LYRICS, playerMediaItem.hasCustomLyrics());
        bundle.putString(MediaSessionConstants.METADATA_KEY_CUSTOM_LYRICS, playerMediaItem.getCustomLyrics());
        bundle.putInt(MediaSessionConstants.METADATA_KEY_ARTWORK_BACKGROUND_COLOR, playerMediaItem.getArtworkBackgroundColor());
        bundle.putBoolean(MediaSessionConstants.METADATA_KEY_IS_EXPLICIT, playerMediaItem.isExplicitContent());
        bundle.putInt(MediaSessionConstants.METADATA_KEY_RADIO_LIKE_STATE, playerMediaItem.getRadioLikeState());
        bundle.putBoolean(MediaSessionConstants.METADATA_KEY_IS_LIVE_RADIO_STATION, playerMediaItem.isLiveRadio());
        bundle.putBoolean(MediaSessionConstants.METADATA_KEY_IS_LIBRARY_ITEM, playerMediaItem instanceof LibraryMediaItem);
        bundle.putInt(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE, playerMediaItem.inLibrary() ? 1 : 2);
        bundle.putInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, playerMediaItem.getLikeState());
        bundle.putString(MediaSessionConstants.METADATA_KEY_STATION_PROVIDER_NAME, playerMediaItem.getStationProviderName());
        bundle.putBoolean(MediaSessionConstants.METADATA_KEY_SHOW_COMPOSER_AS_ARTIST, playerMediaItem.shouldShowComposerAsArtist());
        bundle.putBoolean(MediaSessionConstants.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK, playerMediaItem.isFromContinuousPlayback());
        bundle.putInt(MediaSessionConstants.METADATA_KEY_STREAM_TYPE, playerMediaItem.getStreamType().ordinal());
        bundle.putInt(MediaSessionConstants.METADATA_KEY_AUDIO_FLAVOR, playerMediaItem.getAudioTraits());
        bundle.putBoolean(MediaSessionConstants.METADATA_KEY_IS_VOCAL_ATTENUATION_ALLOWED, false);
        bundle.putString(MediaSessionConstants.METADATA_KEY_EDITORIAL_VIDEOS, SerializationUtils.serializeStringObjectMap(playerMediaItem.getEditorialVideos()));
        bundle.putBoolean(MediaSessionConstants.METADATA_KEY_IS_PLAYLIST_COLLABORATIVE, playerMediaItem.isFromCollaborativeContainer());
        bundle.putInt(MediaSessionConstants.METADATA_KEY_CONTAINER_COLLABORATOR_STATUS, playerMediaItem.containerCollaboratorStatus());
        bundle.putLong(MediaSessionConstants.METADATA_KEY_ITEM_REACTION_COUNT, playerMediaItem.reactionCount());
        String[] artworkJoeColors = playerMediaItem.getArtworkJoeColors();
        Gson gson = f46090b;
        bundle.putString(MediaSessionConstants.METADATA_KEY_ARTWORK_JOE_COLORS, artworkJoeColors != null ? gson.toJson(artworkJoeColors) : null);
        bundle.putString(MediaSessionConstants.METADATA_KEY_OFFLINE_LYRICS_FILE_PATH, playerMediaItem.offlineLyricsFilePath());
        SocialProfile socialProfile = playerMediaItem.getSocialProfile();
        if (socialProfile != null) {
            bundle.putString(MediaSessionConstants.METADATA_KEY_SOCIAL_PROFILE, gson.toJson(socialProfile));
            return bundle;
        }
        bundle.putString(MediaSessionConstants.METADATA_KEY_SOCIAL_PROFILE, null);
        return bundle;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    public static C7059w d(MediaEntity mediaEntity) {
        int i10;
        Uri uri;
        C7059w.g gVar;
        Artwork artwork;
        String url;
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        C7059w.c.a aVar = new C7059w.c.a();
        C7059w.e.a aVar2 = new C7059w.e.a();
        List list = Collections.EMPTY_LIST;
        Uf.l0 l0Var = Uf.l0.f22820e;
        C7059w.f.a aVar3 = new C7059w.f.a();
        C7059w.h hVar = C7059w.h.f87090d;
        String id2 = mediaEntity.getId();
        if (id2 == null) {
            id2 = "";
        }
        String str = id2;
        String url2 = mediaEntity.getUrl();
        Uri uri2 = url2 == null ? null : Uri.parse(url2);
        z3.y.a aVar4 = new z3.y.a();
        Attributes attributes = mediaEntity.getAttributes();
        aVar4.f87203a = attributes != null ? attributes.getName() : null;
        Attributes attributes2 = mediaEntity.getAttributes();
        aVar4.f87204b = attributes2 != null ? attributes2.getArtistName() : null;
        Attributes attributes3 = mediaEntity.getAttributes();
        aVar4.f87205c = attributes3 != null ? attributes3.getAlbumName() : null;
        aVar4.f87219r = Boolean.valueOf((kotlin.jvm.internal.l.c(mediaEntity.getType(), "SONGS") || kotlin.jvm.internal.l.c(mediaEntity.getType(), "MUSIC_VIDEOS") || kotlin.jvm.internal.l.c(mediaEntity.getType(), "TVEPISODE")) ? false : true);
        aVar4.f87220s = Boolean.TRUE;
        String type = mediaEntity.getType();
        if (type != null) {
            switch (type.hashCode()) {
                case -2014930109:
                    if (!type.equals("MOVIES")) {
                        i10 = 1;
                    } else {
                        i10 = 8;
                    }
                    break;
                case -1544186158:
                    if (!type.equals("MUSIC_VIDEOS")) {
                        i10 = 1;
                    } else {
                        i10 = 6;
                    }
                    break;
                case -14379540:
                    if (!type.equals("ARTISTS")) {
                        i10 = 1;
                    } else {
                        i10 = 11;
                    }
                    break;
                case 79082974:
                    type.equals("SONGS");
                    i10 = 1;
                    break;
                case 920766657:
                    if (!type.equals("PLAYLISTS")) {
                        i10 = 1;
                    } else {
                        i10 = 13;
                    }
                    break;
                case 1933132772:
                    if (!type.equals("ALBUMS")) {
                        i10 = 1;
                    } else {
                        i10 = 10;
                    }
                    break;
                case 2098797392:
                    if (!type.equals("GENRES")) {
                        i10 = 1;
                    } else {
                        i10 = 12;
                    }
                    break;
                default:
                    i10 = 1;
                    break;
            }
        } else {
            i10 = 1;
        }
        aVar4.f87200H = Integer.valueOf(i10);
        Attributes attributes4 = mediaEntity.getAttributes();
        if (attributes4 == null || (artwork = attributes4.getArtwork()) == null || (url = artwork.getUrl()) == null || (uri = Uri.parse(url)) == null) {
            uri = Uri.EMPTY;
        }
        aVar4.f87215n = uri;
        aVar4.f87211i = new C7056t(mediaEntity.isFavorite());
        p509z3.y yVar = new p509z3.y(aVar4);
        F3.m.y(aVar2.f87052b == null || aVar2.f87051a != null);
        if (uri2 != null) {
            gVar = new C7059w.g(uri2, null, aVar2.f87051a != null ? new C7059w.e(aVar2) : null, null, list, null, l0Var, com.google.android.exoplayer2.C.TIME_UNSET);
        } else {
            gVar = null;
        }
        return new C7059w(str, new C7059w.d(aVar), gVar, new C7059w.f(aVar3), yVar, hVar);
    }

    public static C7059w e(MediaPlayerController mediaPlayerController, PlayerQueueItem playerQueueItem) {
        Uri uri;
        C7059w.g gVar;
        if (playerQueueItem == null) {
            return null;
        }
        C7059w.c.a aVar = new C7059w.c.a();
        C7059w.e.a aVar2 = new C7059w.e.a();
        List list = Collections.EMPTY_LIST;
        Uf.l0 l0Var = Uf.l0.f22820e;
        C7059w.f.a aVar3 = new C7059w.f.a();
        C7059w.h hVar = C7059w.h.f87090d;
        String url = playerQueueItem.getItem().getUrl();
        if (url == null || (uri = Uri.parse(url)) == null) {
            uri = Uri.EMPTY;
        }
        Uri uri2 = uri;
        String subscriptionStoreId = playerQueueItem.getItem().getSubscriptionStoreId();
        if (subscriptionStoreId == null) {
            subscriptionStoreId = "";
        }
        String str = subscriptionStoreId;
        p509z3.y yVarF = f(mediaPlayerController, playerQueueItem);
        F3.m.y(aVar2.f87052b == null || aVar2.f87051a != null);
        if (uri2 != null) {
            gVar = new C7059w.g(uri2, null, aVar2.f87051a != null ? new C7059w.e(aVar2) : null, null, list, null, l0Var, com.google.android.exoplayer2.C.TIME_UNSET);
        } else {
            gVar = null;
        }
        return new C7059w(str, new C7059w.d(aVar), gVar, new C7059w.f(aVar3), yVarF, hVar);
    }

    public static p509z3.y f(MediaPlayerController mediaPlayerController, PlayerQueueItem playerQueueItem) {
        Uri uri;
        Long lValueOf;
        if (playerQueueItem == null) {
            p509z3.y EMPTY = p509z3.y.f87122L;
            kotlin.jvm.internal.l.f(EMPTY, "EMPTY");
            return EMPTY;
        }
        PlayerMediaItem item = playerQueueItem.getItem();
        item.getTitle();
        item.getAlbumTitle();
        item.getAlbumArtistName();
        f46089a.getClass();
        Bundle bundle = new Bundle();
        PlayerMediaItem item2 = playerQueueItem.getItem();
        kotlin.jvm.internal.l.f(item2, "getItem(...)");
        bundle.putAll(c(item2, mediaPlayerController));
        bundle.putLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID, playerQueueItem.getPlaybackQueueId());
        bundle.putBoolean(MediaSessionConstants.METADATA_KEY_IS_IN_QUEUE_SECTION, playerQueueItem.isInQueueSection());
        boolean z10 = bundle.getInt(MediaSessionConstants.METADATA_KEY_LIKE_STATE, -1) == MediaLibrary.f.Liked.e();
        z3.y.a aVar = new z3.y.a();
        aVar.f87203a = item.getTitle();
        aVar.f87201I = bundle;
        aVar.f87200H = 1;
        aVar.f87205c = item.getAlbumTitle();
        String artworkUrl = item.getArtworkUrl();
        if (artworkUrl == null || (uri = Uri.parse(artworkUrl)) == null) {
            uri = Uri.EMPTY;
        }
        aVar.f87215n = uri;
        aVar.f87206d = item.getAlbumArtistName();
        aVar.f87204b = item.getArtistName();
        aVar.f87220s = Boolean.TRUE;
        aVar.f87211i = new C7056t(z10);
        if (item.getDuration() != -1) {
            lValueOf = Long.valueOf(item.getDuration());
        } else {
            lValueOf = (mediaPlayerController == null || mediaPlayerController.getDuration() == -1) ? null : Long.valueOf(mediaPlayerController.getDuration());
        }
        aVar.c(lValueOf);
        aVar.f87197E = item.getGenreName();
        aVar.f87193A = item.getComposerName();
        aVar.f87216o = mediaPlayerController != null ? Integer.valueOf(mediaPlayerController.getPlaybackQueueIndex() + 1) : null;
        aVar.f87217p = mediaPlayerController != null ? Integer.valueOf(mediaPlayerController.getPlaybackQueueItemCount()) : null;
        return new p509z3.y(aVar);
    }
}
