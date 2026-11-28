package com.apple.android.music.model.serialization;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class GsonFactory {
    private GsonFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.gson.Gson createGson() {
            java.lang.Class<com.apple.android.music.model.CollectionItemView> r0 = com.apple.android.music.model.CollectionItemView.class
            java.lang.String r1 = "kind"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory.of(r0, r1)
            java.lang.Class<com.apple.android.music.model.RadioStation> r1 = com.apple.android.music.model.RadioStation.class
            java.lang.String r2 = "radioStation"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Album> r2 = com.apple.android.music.model.Album.class
            java.lang.String r3 = "album"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Playlist> r2 = com.apple.android.music.model.Playlist.class
            java.lang.String r3 = "playlist"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.MusicVideo> r2 = com.apple.android.music.model.MusicVideo.class
            java.lang.String r3 = "musicVideo"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Song> r2 = com.apple.android.music.model.Song.class
            java.lang.String r3 = "song"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Curator> r2 = com.apple.android.music.model.Curator.class
            java.lang.String r3 = "brand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Editor> r2 = com.apple.android.music.model.Editor.class
            java.lang.String r3 = "iTunesBrand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Artist> r2 = com.apple.android.music.model.Artist.class
            java.lang.String r3 = "artist"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Activity> r2 = com.apple.android.music.model.Activity.class
            java.lang.String r3 = "activity"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.UploadedSong> r2 = com.apple.android.music.model.UploadedSong.class
            java.lang.String r3 = "uploadedAudio"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.UploadedVideo> r2 = com.apple.android.music.model.UploadedVideo.class
            java.lang.String r3 = "uploadedVideo"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Movie> r2 = com.apple.android.music.model.Movie.class
            java.lang.String r3 = "movie"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.TvSeason> r2 = com.apple.android.music.model.TvSeason.class
            java.lang.String r3 = "tvSeason"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.TvEpisode> r2 = com.apple.android.music.model.TvEpisode.class
            java.lang.String r3 = "tvEpisode"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Show> r2 = com.apple.android.music.model.Show.class
            java.lang.String r3 = "showBrand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Work> r2 = com.apple.android.music.model.Work.class
            java.lang.String r3 = "work"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.SocialProfile> r2 = com.apple.android.music.model.SocialProfile.class
            java.lang.String r3 = "socialProfile"
            r1.registerSubtype(r2, r3)
            com.google.gson.GsonBuilder r1 = new com.google.gson.GsonBuilder
            r1.<init>()
            r2 = 8
            int[] r2 = new int[]{r2}
            com.google.gson.GsonBuilder r1 = r1.excludeFieldsWithModifiers(r2)
            com.google.gson.GsonBuilder r0 = r1.registerTypeAdapterFactory(r0)
            com.google.gson.Gson r0 = r0.create()
            return r0
    }

    public static com.google.gson.Gson createLockupGson() {
            java.lang.Class<com.apple.android.music.model.CollectionItemView> r0 = com.apple.android.music.model.CollectionItemView.class
            java.lang.String r1 = "kind"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory.of(r0, r1)
            java.lang.Class<com.apple.android.music.model.RadioStation> r1 = com.apple.android.music.model.RadioStation.class
            java.lang.String r2 = "radioStation"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.AlbumCollectionItem> r2 = com.apple.android.music.model.AlbumCollectionItem.class
            java.lang.String r3 = "album"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.PlaylistCollectionItem> r2 = com.apple.android.music.model.PlaylistCollectionItem.class
            java.lang.String r3 = "playlist"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.MusicVideo> r2 = com.apple.android.music.model.MusicVideo.class
            java.lang.String r3 = "musicVideo"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Song> r2 = com.apple.android.music.model.Song.class
            java.lang.String r3 = "song"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.CuratorCollectionItem> r2 = com.apple.android.music.model.CuratorCollectionItem.class
            java.lang.String r3 = "brand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Editor> r2 = com.apple.android.music.model.Editor.class
            java.lang.String r3 = "iTunesBrand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Artist> r2 = com.apple.android.music.model.Artist.class
            java.lang.String r3 = "artist"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Activity> r2 = com.apple.android.music.model.Activity.class
            java.lang.String r3 = "activity"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.UploadedSong> r2 = com.apple.android.music.model.UploadedSong.class
            java.lang.String r3 = "uploadedAudio"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.UploadedVideo> r2 = com.apple.android.music.model.UploadedVideo.class
            java.lang.String r3 = "uploadedVideo"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Movie> r2 = com.apple.android.music.model.Movie.class
            java.lang.String r3 = "movie"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.TvSeason> r2 = com.apple.android.music.model.TvSeason.class
            java.lang.String r3 = "tvSeason"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.TvEpisode> r2 = com.apple.android.music.model.TvEpisode.class
            java.lang.String r3 = "tvEpisode"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Show> r2 = com.apple.android.music.model.Show.class
            java.lang.String r3 = "showBrand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Work> r2 = com.apple.android.music.model.Work.class
            java.lang.String r3 = "work"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.SocialProfile> r2 = com.apple.android.music.model.SocialProfile.class
            java.lang.String r3 = "socialProfile"
            r1.registerSubtype(r2, r3)
            com.google.gson.GsonBuilder r1 = new com.google.gson.GsonBuilder
            r1.<init>()
            r2 = 8
            int[] r2 = new int[]{r2}
            com.google.gson.GsonBuilder r1 = r1.excludeFieldsWithModifiers(r2)
            com.google.gson.GsonBuilder r0 = r1.registerTypeAdapterFactory(r0)
            com.google.gson.Gson r0 = r0.create()
            return r0
    }

    public static com.google.gson.Gson createProductGson() {
            java.lang.Class<com.apple.android.music.model.CollectionItemView> r0 = com.apple.android.music.model.CollectionItemView.class
            java.lang.String r1 = "kind"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory.of(r0, r1)
            java.lang.Class<com.apple.android.music.model.RadioStation> r1 = com.apple.android.music.model.RadioStation.class
            java.lang.String r2 = "radioStation"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Album> r2 = com.apple.android.music.model.Album.class
            java.lang.String r3 = "album"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Playlist> r2 = com.apple.android.music.model.Playlist.class
            java.lang.String r3 = "playlist"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.MusicVideo> r2 = com.apple.android.music.model.MusicVideo.class
            java.lang.String r3 = "musicVideo"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Song> r2 = com.apple.android.music.model.Song.class
            java.lang.String r3 = "song"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Curator> r2 = com.apple.android.music.model.Curator.class
            java.lang.String r3 = "brand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Editor> r2 = com.apple.android.music.model.Editor.class
            java.lang.String r3 = "iTunesBrand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Artist> r2 = com.apple.android.music.model.Artist.class
            java.lang.String r3 = "artist"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Activity> r2 = com.apple.android.music.model.Activity.class
            java.lang.String r3 = "activity"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.UploadedSong> r2 = com.apple.android.music.model.UploadedSong.class
            java.lang.String r3 = "uploadedAudio"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.UploadedVideo> r2 = com.apple.android.music.model.UploadedVideo.class
            java.lang.String r3 = "uploadedVideo"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Movie> r2 = com.apple.android.music.model.Movie.class
            java.lang.String r3 = "movie"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.TvSeason> r2 = com.apple.android.music.model.TvSeason.class
            java.lang.String r3 = "tvSeason"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.TvEpisode> r2 = com.apple.android.music.model.TvEpisode.class
            java.lang.String r3 = "tvEpisode"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Show> r2 = com.apple.android.music.model.Show.class
            java.lang.String r3 = "showBrand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.Work> r2 = com.apple.android.music.model.Work.class
            java.lang.String r3 = "work"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r1 = r1.registerSubtype(r2, r3)
            java.lang.Class<com.apple.android.music.model.SocialProfile> r2 = com.apple.android.music.model.SocialProfile.class
            java.lang.String r3 = "socialProfile"
            r1.registerSubtype(r2, r3)
            com.google.gson.GsonBuilder r1 = new com.google.gson.GsonBuilder
            r1.<init>()
            r2 = 8
            int[] r2 = new int[]{r2}
            com.google.gson.GsonBuilder r1 = r1.excludeFieldsWithModifiers(r2)
            com.google.gson.GsonBuilder r0 = r1.registerTypeAdapterFactory(r0)
            com.google.gson.Gson r0 = r0.create()
            return r0
    }

    public static com.google.gson.Gson createTestingGson(android.content.Context r3) {
            java.lang.Class<com.apple.android.music.model.CollectionItemView> r3 = com.apple.android.music.model.CollectionItemView.class
            java.lang.String r0 = "kind"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r3 = com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory.of(r3, r0)
            java.lang.Class<com.apple.android.music.model.RadioStation> r0 = com.apple.android.music.model.RadioStation.class
            java.lang.String r1 = "radioStation"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r3.registerSubtype(r0, r1)
            java.lang.Class<com.apple.android.music.model.Album> r1 = com.apple.android.music.model.Album.class
            java.lang.String r2 = "album"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Playlist> r1 = com.apple.android.music.model.Playlist.class
            java.lang.String r2 = "playlist"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.MusicVideo> r1 = com.apple.android.music.model.MusicVideo.class
            java.lang.String r2 = "musicVideo"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Song> r1 = com.apple.android.music.model.Song.class
            java.lang.String r2 = "song"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Curator> r1 = com.apple.android.music.model.Curator.class
            java.lang.String r2 = "brand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Editor> r1 = com.apple.android.music.model.Editor.class
            java.lang.String r2 = "iTunesBrand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Artist> r1 = com.apple.android.music.model.Artist.class
            java.lang.String r2 = "artist"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Activity> r1 = com.apple.android.music.model.Activity.class
            java.lang.String r2 = "activity"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.UploadedSong> r1 = com.apple.android.music.model.UploadedSong.class
            java.lang.String r2 = "uploadedAudio"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.UploadedVideo> r1 = com.apple.android.music.model.UploadedVideo.class
            java.lang.String r2 = "uploadedVideo"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Movie> r1 = com.apple.android.music.model.Movie.class
            java.lang.String r2 = "movie"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.TvSeason> r1 = com.apple.android.music.model.TvSeason.class
            java.lang.String r2 = "tvSeason"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.TvEpisode> r1 = com.apple.android.music.model.TvEpisode.class
            java.lang.String r2 = "tvEpisode"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Genre> r1 = com.apple.android.music.model.Genre.class
            java.lang.String r2 = "genre"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Show> r1 = com.apple.android.music.model.Show.class
            java.lang.String r2 = "showBrand"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Work> r1 = com.apple.android.music.model.Work.class
            java.lang.String r2 = "work"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.Composer> r1 = com.apple.android.music.model.Composer.class
            java.lang.String r2 = "composer"
            com.apple.android.music.typeadapter.RuntimeTypeAdapterFactory r0 = r0.registerSubtype(r1, r2)
            java.lang.Class<com.apple.android.music.model.SocialProfile> r1 = com.apple.android.music.model.SocialProfile.class
            java.lang.String r2 = "socialProfile"
            r0.registerSubtype(r1, r2)
            com.google.gson.GsonBuilder r0 = new com.google.gson.GsonBuilder
            r0.<init>()
            r1 = 8
            int[] r1 = new int[]{r1}
            com.google.gson.GsonBuilder r0 = r0.excludeFieldsWithModifiers(r1)
            com.google.gson.GsonBuilder r3 = r0.registerTypeAdapterFactory(r3)
            com.google.gson.Gson r3 = r3.create()
            return r3
    }
}
