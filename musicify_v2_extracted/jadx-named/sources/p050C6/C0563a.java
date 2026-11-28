package p050C6;

import android.text.TextUtils;
import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.Artwork;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.Collaborator;
import com.apple.android.music.model.Composer;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.Genre;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.model.Notes;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.Reaction;
import com.apple.android.music.model.Show;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.Song;
import com.apple.android.music.model.TvEpisode;
import com.apple.android.music.model.TvSeason;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.EnumC15503K;
import java.util.Date;
import p006A6.C0076b;
import p028B6.C0249f;
import p118F9.C1357c;

/* JADX INFO: renamed from: C6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0563a {
    /* JADX INFO: renamed from: a */
    public static Date m1103a(long j10) {
        return new Date((j10 + 978307200) * 1000);
    }

    /* JADX INFO: renamed from: b */
    public static Album m1104b(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        String string;
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVAlbum shared_ptr", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        Album album = new Album();
        album.setPersistentId(sVEntitySRef.get().get64BitNumericProperty(2));
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(800);
        if (dataProperty != null && dataProperty.get() != null) {
            album.setArtistName(dataProperty.get().toString());
            dataProperty.deallocate();
        }
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(801);
        String string2 = "";
        if (dataProperty2 == null || dataProperty2.get() == null) {
            string = "";
        } else {
            string = dataProperty2.get().toString();
            album.setNonRepresentativeAlbumTitle(string);
            dataProperty2.deallocate();
        }
        if (TextUtils.isEmpty(string)) {
            Data.DataPtr dataProperty3 = sVEntitySRef.get().getDataProperty(802);
            if (dataProperty3.get() != null) {
                string = dataProperty3.get().toString();
                dataProperty3.deallocate();
            }
        }
        album.setTitle(string);
        album.setItemCount(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActivated));
        album.setDownloadedItemCount(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isAvailable));
        int i10 = 0;
        album.setDownloaded(sVEntitySRef.get().downloadState() == C0249f.a.DOWNLOADED.m514e());
        album.setDownloading(sVEntitySRef.get().downloadState() == C0249f.a.DOWNLOADING.m514e());
        album.setLikeState(sVEntitySRef.get().likeState());
        Data.DataPtr dataProperty4 = sVEntitySRef.get().getDataProperty(804);
        if (dataProperty4 != null && dataProperty4.get() != null && dataProperty4.get().getLength() > 0) {
            string2 = dataProperty4.get().toString();
            dataProperty4.deallocate();
        }
        album.setInLibrary(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActivated) > 0);
        album.setId(String.valueOf(sVEntitySRef.get().get64BitNumericProperty(0)));
        album.setCloudId(string2);
        long j10 = sVEntitySRef.get().get64BitNumericProperty(8);
        if (sVEntitySRef.get().get64BitNumericProperty(8) != 0) {
            album.setReleaseDate(m1103a(j10));
        }
        album.setReleaseYear(sVEntitySRef.get().get32BitNumericProperty(C13449BR.inviter_email_id));
        album.setArtistPersistentId(sVEntitySRef.get().get64BitNumericProperty(3));
        album.setHasPrimaryArtist(!sVEntitySRef.get().getBooleanProperty(402));
        if (sVEntitySRef.get().getBooleanProperty(402)) {
            album.setContentType(5);
        }
        int i11 = sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActionDisabled);
        int i12 = sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActivated);
        if (i11 != 8) {
            if (i11 == 1032) {
                if (i12 == 1) {
                    i10 = 1;
                }
            } else if (i11 == 512) {
                i10 = 5;
            } else {
                i10 = i11 == 2048 ? 4 : 6;
            }
        }
        album.setAlbumMediaType(i10);
        album.setRepresentativeItemPersistentID(sVEntitySRef.get().get64BitNumericProperty(1));
        album.setStrictLibraryInstance(true);
        Data.DataPtr dataProperty5 = sVEntitySRef.get().getDataProperty(803);
        if (dataProperty5 != null && dataProperty5.get() != null) {
            album.setGenreName(dataProperty5.get().toString());
            dataProperty5.deallocate();
        }
        album.setFileSize(sVEntitySRef.get().get64BitNumericProperty(9) * 1000);
        String strM1115m = m1115m(sVEntitySRef.get().getDataProperty(806));
        if (strM1115m != null) {
            album.setArtworkToken(ArtworkVariantType.DEFAULT, strM1115m);
        }
        String strM1115m2 = m1115m(sVEntitySRef.get().getDataProperty(807));
        if (strM1115m2 != null) {
            album.setArtworkToken(ArtworkVariantType.MOTION, strM1115m2);
        }
        String strM1115m3 = m1115m(sVEntitySRef.get().getDataProperty(808));
        if (strM1115m3 != null) {
            album.setArtworkToken(ArtworkVariantType.PORTRAIT, strM1115m3);
        }
        String strM1115m4 = m1115m(sVEntitySRef.get().getDataProperty(809));
        if (strM1115m4 != null) {
            album.setArtworkToken(ArtworkVariantType.PORTRAIT_MOTION, strM1115m4);
        }
        album.setAudioTraits(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isDarkArtwork));
        album.setIsMasteredForItunes(sVEntitySRef.get().getBooleanProperty(C13449BR.spotlightSubtitle));
        album.setReportingAdamId(sVEntitySRef.get().get64BitNumericProperty(13));
        album.setAvailableItemCount(sVEntitySRef.get().get32BitNumericProperty(207));
        album.setLatestItemDateAdded(m1103a(sVEntitySRef.get().get64BitNumericProperty(5)));
        album.setLatestItemDateDownloaded(m1103a(sVEntitySRef.get().get64BitNumericProperty(6)));
        album.setLatestItemDatePlayed(m1103a(sVEntitySRef.get().get64BitNumericProperty(7)));
        album.setItemPlayCount(sVEntitySRef.get().get64BitNumericProperty(10));
        album.setPinAction(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isButtonEnabled));
        album.setArtworkVariantsInfo(sVEntitySRef.get().getStringProperty(EnumC15503K.SMALLEST_WIDTH_TABLET));
        album.setPrerelease(sVEntitySRef.get().getBooleanProperty(C13449BR.skipTopPadding));
        album.setCountdownEnabled(sVEntitySRef.get().getBooleanProperty(404));
        album.setAlbumType(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isCloudIdUniversal));
        album.setExpectedReleaseDate(sVEntitySRef.get().get64BitNumericProperty(11));
        album.setChannelId(sVEntitySRef.get().getStringProperty(601));
        album.setIsFollowed(sVEntitySRef.get().getBooleanProperty(405));
        return album;
    }

    /* JADX INFO: renamed from: c */
    public static ArtistCollectionItem m1105c(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        String string;
        String string2;
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVArtist shared_ptr", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        long j10 = sVEntitySRef.get().get64BitNumericProperty(0);
        long j11 = sVEntitySRef.get().get64BitNumericProperty(1);
        long j12 = sVEntitySRef.get().get64BitNumericProperty(2);
        long j13 = sVEntitySRef.get().get64BitNumericProperty(3);
        long j14 = sVEntitySRef.get().get64BitNumericProperty(4);
        long j15 = sVEntitySRef.get().get64BitNumericProperty(5);
        int i10 = sVEntitySRef.get().get32BitNumericProperty(200);
        int i11 = sVEntitySRef.get().get32BitNumericProperty(C13449BR.isAddMusicMode);
        Data.DataNative dataNative = sVEntitySRef.get().getDataProperty(800).get();
        if (dataNative != null) {
            string = dataNative.toString();
            dataNative.deallocate();
        } else {
            string = "";
        }
        ArtistCollectionItem artistCollectionItem = new ArtistCollectionItem();
        String strM1115m = m1115m(sVEntitySRef.get().getDataProperty(802));
        if (strM1115m != null) {
            artistCollectionItem.setArtworkToken(ArtworkVariantType.DEFAULT, strM1115m);
        }
        String strM1115m2 = m1115m(sVEntitySRef.get().getDataProperty(804));
        if (strM1115m2 != null) {
            artistCollectionItem.setArtworkToken(ArtworkVariantType.MOTION, strM1115m2);
        }
        String strM1115m3 = m1115m(sVEntitySRef.get().getDataProperty(805));
        if (strM1115m3 != null) {
            artistCollectionItem.setArtworkToken(ArtworkVariantType.PORTRAIT, strM1115m3);
        }
        String strM1115m4 = m1115m(sVEntitySRef.get().getDataProperty(806));
        if (strM1115m4 != null) {
            artistCollectionItem.setArtworkToken(ArtworkVariantType.PORTRAIT_MOTION, strM1115m4);
        }
        artistCollectionItem.setPersistentId(sVEntitySRef.get().persistentID());
        artistCollectionItem.setArtistName(string);
        artistCollectionItem.setId(String.valueOf(j10));
        artistCollectionItem.setInLibrary(true);
        artistCollectionItem.setFileSize(j11 * 1000);
        artistCollectionItem.setItemCount(i10);
        artistCollectionItem.setLibraryItemCount(i11);
        artistCollectionItem.setLatestItemDateAdded(m1103a(j12));
        artistCollectionItem.setLatestItemDateDownloaded(m1103a(j13));
        artistCollectionItem.setLatestItemDatePlayed(m1103a(j14));
        artistCollectionItem.setItemPlayCount(j15);
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(803);
        if (dataProperty == null || dataProperty.get() == null) {
            string2 = null;
        } else {
            string2 = dataProperty.get().toString();
            dataProperty.deallocate();
        }
        artistCollectionItem.setCloudId(string2);
        long j16 = sVEntitySRef.get().get64BitNumericProperty(6);
        artistCollectionItem.setFavoriteState(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActionModeActive));
        if (j16 != 0) {
            artistCollectionItem.setDateFavorited(m1103a(j16));
        }
        artistCollectionItem.setPinAction(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActivated));
        return artistCollectionItem;
    }

    /* JADX INFO: renamed from: d */
    public static Collaborator m1106d(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVCollaborator", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        Collaborator collaborator = new Collaborator();
        collaborator.setPersistentID(sVEntitySRef.get().persistentID());
        collaborator.setPlaylistPersistentID(sVEntitySRef.get().get64BitNumericProperty(0));
        collaborator.setPlaylistStoreCloudID(sVEntitySRef.get().get64BitNumericProperty(1));
        collaborator.setPersonPersistentID(sVEntitySRef.get().get64BitNumericProperty(2));
        collaborator.setRole(sVEntitySRef.get().get32BitNumericProperty(100));
        collaborator.setDaapLightProfile(sVEntitySRef.get().getBooleanProperty(200));
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(800);
        if (dataProperty != null && dataProperty.get() != null) {
            collaborator.setSocialProfileId(dataProperty.get().toString());
            dataProperty.deallocate();
        }
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(801);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            collaborator.setHandle(dataProperty2.get().toString());
            dataProperty2.deallocate();
        }
        Data.DataPtr dataProperty3 = sVEntitySRef.get().getDataProperty(802);
        if (dataProperty3 != null && dataProperty3.get() != null) {
            collaborator.setName(dataProperty3.get().toString());
            dataProperty3.deallocate();
        }
        Artwork artwork = new Artwork();
        Data.DataPtr dataProperty4 = sVEntitySRef.get().getDataProperty(803);
        if (dataProperty4 != null && dataProperty4.get() != null) {
            artwork.url = dataProperty4.get().toString();
            dataProperty4.deallocate();
        }
        collaborator.setArtwork(artwork);
        return collaborator;
    }

    /* JADX INFO: renamed from: e */
    public static Composer m1107e(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        String string;
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVComposer", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        Composer composer = new Composer();
        composer.setPersistentId(sVEntitySRef.get().persistentID());
        composer.setInLibrary(true);
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(800);
        if (dataProperty == null || dataProperty.get() == null) {
            string = null;
        } else {
            string = dataProperty.get().toString();
            dataProperty.deallocate();
        }
        composer.setTitle(string);
        return composer;
    }

    /* JADX INFO: renamed from: f */
    public static Genre m1108f(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVGenre", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        Genre genre = new Genre();
        genre.setPersistentId(sVEntitySRef.get().persistentID());
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(800);
        if (dataProperty != null && dataProperty.get() != null) {
            genre.setLabel(dataProperty.get().toString());
            dataProperty.deallocate();
        }
        return genre;
    }

    /* JADX INFO: renamed from: g */
    public static BasePlaybackItem m1109g(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        BasePlaybackItem movie;
        if (sVEntitySRef == null || sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVItem shared_ptr", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        int i10 = sVEntitySRef.get().get32BitNumericProperty(C13449BR.isAvailable);
        if (i10 == 8) {
            movie = new Song();
            m1116n(movie, sVEntitySRef);
        } else if (i10 == 1032) {
            movie = new MusicVideo();
            m1116n(movie, sVEntitySRef);
        } else if (i10 == 512) {
            movie = new TvEpisode();
            m1116n(movie, sVEntitySRef);
        } else if (i10 == 2048) {
            movie = new Movie();
            m1116n(movie, sVEntitySRef);
        } else {
            movie = null;
        }
        if (movie != null) {
            return movie;
        }
        throw new C0076b(C1357c.m2282a(i10, "ERROR Invalid SVItem mediaType: "), new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
    }

    /* JADX INFO: renamed from: h */
    public static SocialProfile m1110h(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVPerson", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        SocialProfile socialProfile = new SocialProfile();
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(801);
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(800);
        Data.DataPtr dataProperty3 = sVEntitySRef.get().getDataProperty(803);
        Data.DataPtr dataProperty4 = sVEntitySRef.get().getDataProperty(802);
        if (dataProperty != null && dataProperty.get() != null) {
            socialProfile.setHandle(dataProperty.get().toString());
            dataProperty.deallocate();
        }
        if (dataProperty2 != null && dataProperty2.get() != null) {
            socialProfile.setId(dataProperty2.get().toString());
            dataProperty2.deallocate();
        }
        if (dataProperty3 != null && dataProperty3.get() != null) {
            socialProfile.setImageUrl(dataProperty3.get().toString());
            dataProperty3.deallocate();
        }
        if (dataProperty4 != null && dataProperty4.get() != null) {
            socialProfile.setTitle(dataProperty4.get().toString());
            dataProperty4.deallocate();
        }
        socialProfile.setPersistentId(sVEntitySRef.get().persistentID());
        return socialProfile;
    }

    /* JADX INFO: renamed from: i */
    public static Playlist m1111i(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        String string;
        String string2;
        String string3;
        String string4;
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVPlaylist", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        Playlist playlist = new Playlist();
        playlist.setPersistentId(sVEntitySRef.get().persistentID());
        Data.DataNative dataNative = sVEntitySRef.get().getDataProperty(802).get();
        if (dataNative != null) {
            string = dataNative.toString();
            dataNative.deallocate();
        } else {
            string = null;
        }
        long j10 = sVEntitySRef.get().get64BitNumericProperty(3);
        if (j10 != 0) {
            playlist.setLastDatePlayed(m1103a(j10));
        }
        long j11 = sVEntitySRef.get().get64BitNumericProperty(6);
        if (j11 != 0) {
            playlist.setPlayCount(j11);
        }
        long j12 = sVEntitySRef.get().get64BitNumericProperty(1);
        if (j12 != 0) {
            playlist.setDateCreated(m1103a(j12));
        }
        long j13 = sVEntitySRef.get().get64BitNumericProperty(2);
        if (j13 != 0) {
            playlist.setLastModifiedDate(m1103a(j13));
        }
        Data.DataNative dataNative2 = sVEntitySRef.get().getDataProperty(803).get();
        if (dataNative2 != null) {
            string2 = dataNative2.toString();
            dataNative2.deallocate();
        } else {
            string2 = null;
        }
        boolean booleanProperty = sVEntitySRef.get().getBooleanProperty(C13449BR.sidePadding);
        boolean booleanProperty2 = sVEntitySRef.get().getBooleanProperty(401);
        long j14 = sVEntitySRef.get().get64BitNumericProperty(0);
        long j15 = sVEntitySRef.get().get64BitNumericProperty(4);
        Data.DataNative dataNative3 = sVEntitySRef.get().getDataProperty(800).get();
        if (dataNative3 != null) {
            string3 = dataNative3.toString();
            dataNative3.deallocate();
        } else {
            string3 = null;
        }
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(801);
        if (dataProperty != null && dataProperty.get() != null && dataProperty.get().getLength() > 0) {
            string3 = dataProperty.get().toString();
            dataProperty.deallocate();
        }
        String stringProperty = sVEntitySRef.get().getStringProperty(EnumC15503K.SMALLEST_WIDTH_TABLET);
        boolean booleanProperty3 = sVEntitySRef.get().getBooleanProperty(402);
        boolean booleanProperty4 = sVEntitySRef.get().getBooleanProperty(C13449BR.skipTopPadding);
        boolean booleanProperty5 = sVEntitySRef.get().getBooleanProperty(C13449BR.startMargin);
        String str = string2;
        int i10 = sVEntitySRef.get().get32BitNumericProperty(C13449BR.isAddMusicMode);
        String str2 = string;
        long j16 = sVEntitySRef.get().get64BitNumericProperty(7);
        boolean booleanProperty6 = sVEntitySRef.get().getBooleanProperty(404);
        boolean booleanProperty7 = sVEntitySRef.get().getBooleanProperty(C13449BR.sortOrdering);
        boolean booleanProperty8 = sVEntitySRef.get().getBooleanProperty(C13449BR.spotlightSubtitle);
        sVEntitySRef.get().getBooleanProperty(405);
        sVEntitySRef.get().get32BitNumericProperty(200);
        boolean booleanProperty9 = sVEntitySRef.get().getBooleanProperty(C13449BR.softKeyboardHeight);
        sVEntitySRef.get().isShareable();
        String stringProperty2 = sVEntitySRef.get().getStringProperty(601);
        C0249f.a.m513a(sVEntitySRef.get().downloadState());
        sVEntitySRef.get().likeState();
        boolean booleanProperty10 = sVEntitySRef.get().getBooleanProperty(407);
        boolean booleanProperty11 = sVEntitySRef.get().getBooleanProperty(C13449BR.sourceData);
        String stringProperty3 = sVEntitySRef.get().getStringProperty(602);
        sVEntitySRef.get().get64BitNumericProperty(5);
        boolean booleanProperty12 = sVEntitySRef.get().getBooleanProperty(410);
        sVEntitySRef.get().get32BitNumericProperty(C13449BR.inviter_email_id);
        int i11 = sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActionDisabled);
        int[] iArr = {0, 1, 2, 3, 4, 5};
        int i12 = sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActionModeActive);
        String stringProperty4 = sVEntitySRef.get().getStringProperty(603);
        boolean booleanProperty13 = sVEntitySRef.get().getBooleanProperty(C13449BR.spotlightTitle);
        String stringProperty5 = sVEntitySRef.get().getStringProperty(604);
        boolean booleanProperty14 = sVEntitySRef.get().getBooleanProperty(C13449BR.startTime);
        String strM1115m = m1115m(sVEntitySRef.get().getDataProperty(805));
        if (strM1115m != null) {
            playlist.setArtworkToken(ArtworkVariantType.DEFAULT, strM1115m);
        }
        String strM1115m2 = m1115m(sVEntitySRef.get().getDataProperty(807));
        if (strM1115m2 != null) {
            playlist.setArtworkToken(ArtworkVariantType.MOTION, strM1115m2);
        }
        String strM1115m3 = m1115m(sVEntitySRef.get().getDataProperty(808));
        if (strM1115m3 != null) {
            playlist.setArtworkToken(ArtworkVariantType.PORTRAIT, strM1115m3);
        }
        String strM1115m4 = m1115m(sVEntitySRef.get().getDataProperty(809));
        if (strM1115m4 != null) {
            playlist.setArtworkToken(ArtworkVariantType.PORTRAIT_MOTION, strM1115m4);
        }
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(806);
        if (dataProperty2 == null || dataProperty2.get() == null) {
            string4 = null;
        } else {
            string4 = dataProperty2.get().toString();
            dataProperty2.deallocate();
        }
        if (string4 != null) {
            playlist.setCoverArtworkRecipe(CoverArtworkRecipe.INSTANCE.createCoverArtworkRecipe(string4));
        }
        playlist.setArtworkVariantsInfo(sVEntitySRef.get().getStringProperty(606));
        playlist.setCloudLibraryUniversalId(stringProperty3);
        playlist.setId(stringProperty);
        playlist.setGlobalId(stringProperty);
        if (TextUtils.isEmpty(playlist.getId())) {
            if (booleanProperty4 || booleanProperty8) {
                playlist.setId(String.valueOf(j14));
            } else {
                playlist.setId(String.valueOf(stringProperty3));
            }
        }
        playlist.setCloudId(String.valueOf(j14));
        playlist.setTitle(str2 != null ? str2.trim() : str2);
        if (str != null) {
            Notes notes = new Notes();
            notes.setStandardNotes(str.trim());
            playlist.setNotes(notes);
        }
        playlist.setCollaborationInviteUrl(sVEntitySRef.get().getStringProperty(605));
        playlist.setCollaborationInviteExpiry(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isAvailable));
        playlist.setCollaborationInviteType(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActivated));
        playlist.setPinAction(sVEntitySRef.get().get32BitNumericProperty(207));
        playlist.setItemCount((int) sVEntitySRef.get().get64BitNumericProperty(8));
        playlist.setDownloaded(sVEntitySRef.get().downloadState() == C0249f.a.DOWNLOADED.m514e());
        playlist.setDownloading(sVEntitySRef.get().downloadState() == C0249f.a.DOWNLOADING.m514e());
        playlist.setCuratorName(string3);
        playlist.setInLibrary((j14 == 0 && booleanProperty10) ? false : true);
        playlist.setLikeState(sVEntitySRef.get().likeState());
        if (booleanProperty5) {
            playlist.setEditable(booleanProperty6);
        } else {
            playlist.setEditable(booleanProperty6 && booleanProperty3);
        }
        playlist.setSmart(booleanProperty2);
        playlist.setIsFolder(booleanProperty9);
        playlist.setIsSmartGenius(booleanProperty);
        playlist.setParentPersistentId(j15);
        playlist.setOwner(booleanProperty3);
        playlist.setUrl(stringProperty2);
        playlist.setHasCloudArtwork(booleanProperty11);
        playlist.setStrictLibraryInstance(true);
        playlist.setShareable(sVEntitySRef.get().isShareable());
        playlist.setSubscribed(booleanProperty4);
        playlist.setSharedPlaylist(booleanProperty7);
        playlist.setChart(booleanProperty12);
        playlist.setVersionHash(stringProperty4);
        playlist.setIsPublic(booleanProperty8);
        playlist.setPersonalMix(booleanProperty13);
        playlist.setPersonalMixSortKey(stringProperty5);
        playlist.setSortDescriptor(i11);
        playlist.setSortOrder(i12);
        playlist.setAvailableSortDescriptors(iArr);
        playlist.setIsCollaborative(booleanProperty5);
        playlist.setIsCollaborativeInCatalog(booleanProperty5);
        playlist.setContainerCollaboratorStatus(i10);
        playlist.setFavoritesPlaylist(booleanProperty14);
        playlist.setNonCollaborativeTracksCount(j16);
        playlist.getLikeState();
        playlist.getTitle();
        playlist.isFavoritesPlaylist();
        m1103a(j13).toString();
        m1103a(j12).toString();
        return playlist;
    }

    /* JADX INFO: renamed from: j */
    public static Reaction m1112j(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVReaction", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        Reaction reaction = new Reaction();
        reaction.setPersistentID(sVEntitySRef.get().persistentID());
        reaction.setPlaylistItemPersistentID(sVEntitySRef.get().get64BitNumericProperty(0));
        reaction.setPersonPersistentID(sVEntitySRef.get().get64BitNumericProperty(1));
        reaction.setReactionDate(sVEntitySRef.get().get64BitNumericProperty(2));
        reaction.setPlaylistPersistentID(sVEntitySRef.get().get64BitNumericProperty(3));
        Data.DataPtr dataProperty = sVEntitySRef.get().getDataProperty(100);
        if (dataProperty != null && dataProperty.get() != null) {
            reaction.setReaction(dataProperty.get().toString());
            dataProperty.deallocate();
        }
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(101);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            reaction.setPersonName(dataProperty2.get().toString());
            dataProperty2.deallocate();
        }
        Data.DataPtr dataProperty3 = sVEntitySRef.get().getDataProperty(102);
        if (dataProperty3 != null && dataProperty3.get() != null) {
            reaction.setPersonCloudIdentifier(dataProperty3.get().toString());
            dataProperty3.deallocate();
        }
        Data.DataPtr dataProperty4 = sVEntitySRef.get().getDataProperty(103);
        if (dataProperty4 != null && dataProperty4.get() != null) {
            reaction.setPersonArtworkURL(dataProperty4.get().toString());
            dataProperty4.deallocate();
        }
        return reaction;
    }

    /* JADX INFO: renamed from: k */
    public static TvSeason m1113k(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        String string;
        Data.DataPtr dataProperty;
        if (sVEntitySRef == null || sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVAlbum shared_ptr", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        TvSeason tvSeason = new TvSeason();
        tvSeason.setPersistentId(sVEntitySRef.get().persistentID());
        Data.DataPtr dataProperty2 = sVEntitySRef.get().getDataProperty(800);
        if (dataProperty2 != null && dataProperty2.get() != null) {
            tvSeason.setArtistName(dataProperty2.get().toString());
            dataProperty2.deallocate();
        }
        Data.DataPtr dataProperty3 = sVEntitySRef.get().getDataProperty(801);
        if (dataProperty3 != null && dataProperty3.get() != null) {
            String string2 = dataProperty3.get().toString();
            if (TextUtils.isEmpty(string2) && (dataProperty = sVEntitySRef.get().getDataProperty(802)) != null && dataProperty.get() != null) {
                string2 = dataProperty.get().toString();
                dataProperty.deallocate();
            }
            tvSeason.setTitle(string2);
            dataProperty3.deallocate();
        }
        tvSeason.setItemCount(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActivated));
        tvSeason.setDownloaded(sVEntitySRef.get().downloadState() == C0249f.a.DOWNLOADED.m514e());
        tvSeason.setDownloading(sVEntitySRef.get().downloadState() == C0249f.a.DOWNLOADING.m514e());
        tvSeason.setLikeState(sVEntitySRef.get().likeState());
        Data.DataPtr dataProperty4 = sVEntitySRef.get().getDataProperty(804);
        if (dataProperty4 == null || dataProperty4.get() == null || dataProperty4.get().getLength() <= 0) {
            string = "";
        } else {
            string = dataProperty4.get().toString();
            dataProperty4.deallocate();
        }
        tvSeason.setInLibrary(sVEntitySRef.get().get32BitNumericProperty(C13449BR.isActivated) > 0);
        tvSeason.setId(String.valueOf(sVEntitySRef.get().get64BitNumericProperty(0)));
        tvSeason.setInLibrary(!TextUtils.isEmpty(string));
        tvSeason.setId(String.valueOf(sVEntitySRef.get().get64BitNumericProperty(0)));
        tvSeason.setReleaseDate(new Date(sVEntitySRef.get().get64BitNumericProperty(8)));
        tvSeason.setStrictLibraryInstance(true);
        tvSeason.setFileSize(sVEntitySRef.get().get64BitNumericProperty(9) * 1000);
        return tvSeason;
    }

    /* JADX INFO: renamed from: l */
    public static Show m1114l(SVEntityNative.SVEntitySRef sVEntitySRef) throws C0076b {
        String string;
        if (sVEntitySRef.get() == null) {
            throw new C0076b("ERROR Invalid SVItemArtist shared_ptr", new SVMediaError(SVMediaError.EnumC10513a.InvalidEntity));
        }
        Show show = new Show();
        show.setPersistentId(sVEntitySRef.get().persistentID());
        long j10 = sVEntitySRef.get().get64BitNumericProperty(0);
        long j11 = sVEntitySRef.get().get64BitNumericProperty(2);
        int i10 = (int) sVEntitySRef.get().get64BitNumericProperty(1);
        Data.DataNative dataNative = sVEntitySRef.get().getDataProperty(800).get();
        if (dataNative != null) {
            string = dataNative.toString();
            dataNative.deallocate();
        } else {
            string = "";
        }
        show.setArtistName(string);
        show.setId(String.valueOf(j10));
        show.setItemCount(i10);
        show.setInLibrary(true);
        show.setFileSize(j11 * 1000);
        return show;
    }

    /* JADX INFO: renamed from: m */
    public static String m1115m(Data.DataPtr dataPtr) {
        if (dataPtr == null) {
            return null;
        }
        try {
            Data.DataNative dataNative = dataPtr.get();
            if (dataNative == null) {
                return null;
            }
            return dataNative.toString();
        } finally {
            dataPtr.deallocate();
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r1v168 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v168 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v169 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v169 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v44 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v44 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v44 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v44 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v45 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v45 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v48 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v48 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v49 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v49 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r21v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 ??, new type: com.apple.android.music.model.BasePlaybackItem
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r21v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r21v0 ??, new type: com.apple.android.music.model.BasePlaybackItem
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v44 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    /* JADX INFO: renamed from: n */
    public static void m1116n(com.apple.android.music.model.BasePlaybackItem r21, com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r22) {
        /*
            Method dump skipped, instruction units count: 1594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p050C6.C0563a.m1116n(com.apple.android.music.model.BasePlaybackItem, com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef):void");
    }
}
