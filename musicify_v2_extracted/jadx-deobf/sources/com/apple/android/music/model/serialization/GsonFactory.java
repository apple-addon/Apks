package com.apple.android.music.model.serialization;

import android.content.Context;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.Activity;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.Artist;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Composer;
import com.apple.android.music.model.Curator;
import com.apple.android.music.model.CuratorCollectionItem;
import com.apple.android.music.model.Editor;
import com.apple.android.music.model.Genre;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.Show;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.Song;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.model.TvSeason;
import com.apple.android.music.model.UploadedSong;
import com.apple.android.music.model.UploadedVideo;
import com.apple.android.music.model.Work;
import com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class GsonFactory {
    private GsonFactory() {
    }

    public static Gson createGson() {
        RuntimeTypeAdapterFactory runtimeTypeAdapterFactoryM19241of = RuntimeTypeAdapterFactory.m19241of(CollectionItemView.class, "kind");
        runtimeTypeAdapterFactoryM19241of.registerSubtype(RadioStation.class, "radioStation").registerSubtype(Album.class, Relationship.ALBUM_RELATIONSHIP_KEY).registerSubtype(Playlist.class, Relationship.PLAYLIST_RELATIONSHIP_KEY).registerSubtype(MusicVideo.class, "musicVideo").registerSubtype(Song.class, Relationship.SONG_RELATIONSHIP_KEY).registerSubtype(Curator.class, "brand").registerSubtype(Editor.class, "iTunesBrand").registerSubtype(Artist.class, "artist").registerSubtype(Activity.class, "activity").registerSubtype(UploadedSong.class, "uploadedAudio").registerSubtype(UploadedVideo.class, "uploadedVideo").registerSubtype(Movie.class, "movie").registerSubtype(TvSeason.class, "tvSeason").registerSubtype(TvEpisode.class, "tvEpisode").registerSubtype(Show.class, "showBrand").registerSubtype(Work.class, "work").registerSubtype(SocialProfile.class, "socialProfile");
        return new GsonBuilder().excludeFieldsWithModifiers(8).registerTypeAdapterFactory(runtimeTypeAdapterFactoryM19241of).create();
    }

    public static Gson createLockupGson() {
        RuntimeTypeAdapterFactory runtimeTypeAdapterFactoryM19241of = RuntimeTypeAdapterFactory.m19241of(CollectionItemView.class, "kind");
        runtimeTypeAdapterFactoryM19241of.registerSubtype(RadioStation.class, "radioStation").registerSubtype(AlbumCollectionItem.class, Relationship.ALBUM_RELATIONSHIP_KEY).registerSubtype(PlaylistCollectionItem.class, Relationship.PLAYLIST_RELATIONSHIP_KEY).registerSubtype(MusicVideo.class, "musicVideo").registerSubtype(Song.class, Relationship.SONG_RELATIONSHIP_KEY).registerSubtype(CuratorCollectionItem.class, "brand").registerSubtype(Editor.class, "iTunesBrand").registerSubtype(Artist.class, "artist").registerSubtype(Activity.class, "activity").registerSubtype(UploadedSong.class, "uploadedAudio").registerSubtype(UploadedVideo.class, "uploadedVideo").registerSubtype(Movie.class, "movie").registerSubtype(TvSeason.class, "tvSeason").registerSubtype(TvEpisode.class, "tvEpisode").registerSubtype(Show.class, "showBrand").registerSubtype(Work.class, "work").registerSubtype(SocialProfile.class, "socialProfile");
        return new GsonBuilder().excludeFieldsWithModifiers(8).registerTypeAdapterFactory(runtimeTypeAdapterFactoryM19241of).create();
    }

    public static Gson createProductGson() {
        RuntimeTypeAdapterFactory runtimeTypeAdapterFactoryM19241of = RuntimeTypeAdapterFactory.m19241of(CollectionItemView.class, "kind");
        runtimeTypeAdapterFactoryM19241of.registerSubtype(RadioStation.class, "radioStation").registerSubtype(Album.class, Relationship.ALBUM_RELATIONSHIP_KEY).registerSubtype(Playlist.class, Relationship.PLAYLIST_RELATIONSHIP_KEY).registerSubtype(MusicVideo.class, "musicVideo").registerSubtype(Song.class, Relationship.SONG_RELATIONSHIP_KEY).registerSubtype(Curator.class, "brand").registerSubtype(Editor.class, "iTunesBrand").registerSubtype(Artist.class, "artist").registerSubtype(Activity.class, "activity").registerSubtype(UploadedSong.class, "uploadedAudio").registerSubtype(UploadedVideo.class, "uploadedVideo").registerSubtype(Movie.class, "movie").registerSubtype(TvSeason.class, "tvSeason").registerSubtype(TvEpisode.class, "tvEpisode").registerSubtype(Show.class, "showBrand").registerSubtype(Work.class, "work").registerSubtype(SocialProfile.class, "socialProfile");
        return new GsonBuilder().excludeFieldsWithModifiers(8).registerTypeAdapterFactory(runtimeTypeAdapterFactoryM19241of).create();
    }

    public static Gson createTestingGson(Context context) {
        RuntimeTypeAdapterFactory runtimeTypeAdapterFactoryM19241of = RuntimeTypeAdapterFactory.m19241of(CollectionItemView.class, "kind");
        runtimeTypeAdapterFactoryM19241of.registerSubtype(RadioStation.class, "radioStation").registerSubtype(Album.class, Relationship.ALBUM_RELATIONSHIP_KEY).registerSubtype(Playlist.class, Relationship.PLAYLIST_RELATIONSHIP_KEY).registerSubtype(MusicVideo.class, "musicVideo").registerSubtype(Song.class, Relationship.SONG_RELATIONSHIP_KEY).registerSubtype(Curator.class, "brand").registerSubtype(Editor.class, "iTunesBrand").registerSubtype(Artist.class, "artist").registerSubtype(Activity.class, "activity").registerSubtype(UploadedSong.class, "uploadedAudio").registerSubtype(UploadedVideo.class, "uploadedVideo").registerSubtype(Movie.class, "movie").registerSubtype(TvSeason.class, "tvSeason").registerSubtype(TvEpisode.class, "tvEpisode").registerSubtype(Genre.class, "genre").registerSubtype(Show.class, "showBrand").registerSubtype(Work.class, "work").registerSubtype(Composer.class, "composer").registerSubtype(SocialProfile.class, "socialProfile");
        return new GsonBuilder().excludeFieldsWithModifiers(8).registerTypeAdapterFactory(runtimeTypeAdapterFactoryM19241of).create();
    }
}
