package com.apple.android.music.search.fragments.viewpager;

import I3.C1283d;
import J3.C1334e;
import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.MovieLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.MusicVideoLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.SongLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.TVEpisodeLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.TvSeasonLibraryAttributes;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.utils.C4153i;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f48879a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static Spanned a(Context context, String str) {
            if (str == null || Gj.A.Q(str)) {
                return null;
            }
            String string = context.getString(R.string.search_lyrics_result);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            String strSubstring = String.format("%X", Arrays.copyOf(new Object[]{Integer.valueOf(context.getResources().getColor(R.color.label_color))}, 1)).substring(2);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
            String strB = Gj.w.B(Gj.w.B(string + " \"" + str, "<mark>", F9.j.c("<font color=\"#", strSubstring, "\">")), "</mark>", "</font>");
            C4153i c4153i = C4153i.f51285a;
            return Html.fromHtml(strB, 0);
        }

        public static String b(MediaEntity mediaEntity) {
            Attributes attributes;
            EditorialNotes editorialNotes;
            Attributes attributes2;
            EditorialNotes editorialNotes2;
            String shortName = mediaEntity != null ? mediaEntity.getShortName() : null;
            if (shortName == null || shortName.length() == 0) {
                String name = (mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null || (editorialNotes2 = attributes2.getEditorialNotes()) == null) ? null : editorialNotes2.getName();
                if (name == null || Gj.A.Q(name)) {
                    if (mediaEntity != null) {
                        return mediaEntity.getTitle();
                    }
                } else if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null && (editorialNotes = attributes.getEditorialNotes()) != null) {
                    return editorialNotes.getName();
                }
            } else if (mediaEntity != null) {
                return mediaEntity.getShortName();
            }
            return null;
        }

        public static String c(Context context, MediaEntity mediaEntity) {
            Attributes attributes;
            String artistName = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getArtistName();
            if (artistName == null || artistName.length() == 0) {
                String string = context.getString(R.string.album);
                kotlin.jvm.internal.l.d(string);
                return string;
            }
            String string2 = context.getString(R.string.profile_featured_movie_subtitle, context.getString(R.string.album), artistName);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }

        public static String d(Context context, MediaEntity mediaEntity) {
            Attributes attributes;
            Attributes attributes2;
            Attributes attributes3;
            String kind = null;
            if (kotlin.jvm.internal.l.c((mediaEntity == null || (attributes3 = mediaEntity.getAttributes()) == null) ? null : attributes3.getKind(), "Show")) {
                String string = context.getString(R.string.topresult_radio_show);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                return string;
            }
            if (kotlin.jvm.internal.l.c((mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null) ? null : attributes2.getKind(), "Genre")) {
                String string2 = context.getString(R.string.topresult_category);
                kotlin.jvm.internal.l.f(string2, "getString(...)");
                return string2;
            }
            if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
                kind = attributes.getKind();
            }
            if (kotlin.jvm.internal.l.c(kind, "Curator")) {
                String string3 = context.getString(R.string.topresult_curator);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                return string3;
            }
            String string4 = context.getString(R.string.topresult_curator);
            kotlin.jvm.internal.l.f(string4, "getString(...)");
            return string4;
        }

        public static String e(Context context, MediaEntity mediaEntity) {
            Attributes attributes;
            Attributes attributes2;
            String artistName = null;
            String artistName2 = (mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null) ? null : attributes2.getArtistName();
            if (artistName2 == null || Gj.A.Q(artistName2)) {
                String string = context.getString(R.string.topresult_tvepisode);
                kotlin.jvm.internal.l.d(string);
                return string;
            }
            String string2 = context.getString(R.string.topresult_tvepisode);
            if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
                artistName = attributes.getArtistName();
            }
            String string3 = context.getString(R.string.profile_featured_movie_subtitle, string2, artistName);
            kotlin.jvm.internal.l.d(string3);
            return string3;
        }

        public static String f(Context context, MediaEntity mediaEntity) {
            Attributes attributes;
            Date releaseDate = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getReleaseDate();
            if (releaseDate == null) {
                String string = context.getString(R.string.movie);
                kotlin.jvm.internal.l.d(string);
                return string;
            }
            Calendar calendar = Calendar.getInstance();
            kotlin.jvm.internal.l.f(calendar, "getInstance(...)");
            calendar.setTime(releaseDate);
            String string2 = context.getString(R.string.profile_featured_movie_subtitle, context.getString(R.string.movie), String.valueOf(calendar.get(1)));
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }

        public static String g(Context context, MediaEntity mediaEntity) {
            Attributes attributes;
            Attributes attributes2;
            Attributes attributes3;
            Attributes attributes4;
            Attributes attributes5;
            Attributes attributes6;
            Attributes attributes7;
            Attributes attributes8;
            Attributes attributes9;
            Attributes attributes10;
            String curatorName = null;
            if (!kotlin.jvm.internal.l.c((mediaEntity == null || (attributes10 = mediaEntity.getAttributes()) == null) ? null : attributes10.getPlaylistType(), "user-shared")) {
                String curatorName2 = (mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null) ? null : attributes2.getCuratorName();
                if (curatorName2 == null || Gj.A.Q(curatorName2)) {
                    String string = context.getString(R.string.playlist);
                    kotlin.jvm.internal.l.d(string);
                    return string;
                }
                String string2 = context.getString(R.string.playlist);
                if (mediaEntity != null && (attributes = mediaEntity.getAttributes()) != null) {
                    curatorName = attributes.getCuratorName();
                }
                String string3 = context.getString(R.string.profile_featured_movie_subtitle, string2, curatorName);
                kotlin.jvm.internal.l.d(string3);
                return string3;
            }
            String curatorSocialHandle = (mediaEntity == null || (attributes9 = mediaEntity.getAttributes()) == null) ? null : attributes9.getCuratorSocialHandle();
            if (curatorSocialHandle != null && curatorSocialHandle.length() != 0) {
                String curatorName3 = (mediaEntity == null || (attributes8 = mediaEntity.getAttributes()) == null) ? null : attributes8.getCuratorName();
                if (curatorName3 != null && curatorName3.length() != 0) {
                    String string4 = context.getString(R.string.playlist);
                    kotlin.jvm.internal.l.f(string4, "getString(...)");
                    String string5 = context.getString(R.string.social_profile_handle_format, (mediaEntity == null || (attributes7 = mediaEntity.getAttributes()) == null) ? null : attributes7.getCuratorSocialHandle());
                    kotlin.jvm.internal.l.f(string5, "getString(...)");
                    if (mediaEntity != null && (attributes6 = mediaEntity.getAttributes()) != null) {
                        curatorName = attributes6.getCuratorName();
                    }
                    return context.getString(R.string.profile_featured_movie_subtitle, string4, C1283d.d(string5, "(", curatorName, ")"));
                }
            }
            String curatorSocialHandle2 = (mediaEntity == null || (attributes5 = mediaEntity.getAttributes()) == null) ? null : attributes5.getCuratorSocialHandle();
            if (curatorSocialHandle2 == null || curatorSocialHandle2.length() == 0) {
                if (mediaEntity != null && (attributes3 = mediaEntity.getAttributes()) != null) {
                    return attributes3.getCuratorName();
                }
            } else if (mediaEntity != null && (attributes4 = mediaEntity.getAttributes()) != null) {
                return attributes4.getCuratorSocialHandle();
            }
            return null;
        }

        public static String h(Context context, MediaEntity mediaEntity) {
            Attributes attributes;
            String episodeCount = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getEpisodeCount();
            if (episodeCount == null || episodeCount.length() == 0) {
                String string = context.getString(R.string.topresult_tvshow);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                return string;
            }
            int i10 = Integer.parseInt(episodeCount);
            String string2 = context.getString(R.string.profile_featured_movie_subtitle, context.getString(R.string.topresult_tvshow), context.getResources().getQuantityString(R.plurals.show_episodes, i10, Integer.valueOf(i10)));
            kotlin.jvm.internal.l.f(string2, "getString(...)");
            return string2;
        }

        public static String i(Context context, MediaEntity mediaEntity) {
            Attributes attributes;
            String handle = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getHandle();
            if (handle == null || handle.length() == 0) {
                String string = context.getString(R.string.topresult_profile);
                kotlin.jvm.internal.l.d(string);
                return string;
            }
            String string2 = context.getString(R.string.topresult_profile);
            kotlin.jvm.internal.l.f(string2, "getString(...)");
            String string3 = context.getString(R.string.profile_featured_movie_subtitle, string2, mediaEntity != null ? mediaEntity.getSubtitle() : null);
            kotlin.jvm.internal.l.d(string3);
            return string3;
        }

        public static String j(Context context, MediaEntity mediaEntity) {
            Attributes attributes;
            String artistName = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getArtistName();
            if (artistName == null || artistName.length() == 0) {
                String string = context.getString(R.string.song);
                kotlin.jvm.internal.l.d(string);
                return string;
            }
            String string2 = context.getString(R.string.profile_featured_movie_subtitle, context.getString(R.string.song), artistName);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0029  */
        /* JADX WARN: Code duplicated, block: B:45:0x007d  */
        /* JADX WARN: Code duplicated, block: B:49:0x008a  */
        /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
        public static String k(Context context, MediaEntity mediaEntity) {
            String stationProviderName;
            Attributes attributes;
            String artistName;
            Attributes attributes2;
            Attributes attributes3;
            Attributes attributes4;
            Attributes attributes5;
            Attributes attributes6;
            Attributes attributes7;
            Attributes attributes8;
            Attributes attributes9;
            EditorialNotes editorialNotes;
            Attributes attributes10;
            String streamingRadioSubType = null;
            if (kotlin.jvm.internal.l.c((mediaEntity == null || (attributes10 = mediaEntity.getAttributes()) == null) ? null : attributes10.getStreamingRadioSubType(), RadioStation.EPISODE)) {
                Attributes attributes11 = mediaEntity.getAttributes();
                if (attributes11 == null || (editorialNotes = attributes11.getEditorialNotes()) == null) {
                    artistName = null;
                } else {
                    artistName = editorialNotes.getStandard();
                }
            } else {
                String artistName2 = (mediaEntity == null || (attributes7 = mediaEntity.getAttributes()) == null) ? null : attributes7.getArtistName();
                if (artistName2 == null || Gj.A.Q(artistName2)) {
                    if (mediaEntity != null || (attributes3 = mediaEntity.getAttributes()) == null) {
                        stationProviderName = null;
                    } else {
                        stationProviderName = attributes3.getStationProviderName();
                    }
                    if (stationProviderName != null || Gj.A.Q(stationProviderName)) {
                        if (mediaEntity != null || (attributes = mediaEntity.getAttributes()) == null) {
                            artistName = null;
                        } else {
                            artistName = attributes.getArtistName();
                        }
                    } else if (mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null) {
                        artistName = null;
                    } else {
                        artistName = attributes2.getStationProviderName();
                    }
                } else {
                    String stationProviderName2 = (mediaEntity == null || (attributes6 = mediaEntity.getAttributes()) == null) ? null : attributes6.getStationProviderName();
                    if (stationProviderName2 == null || Gj.A.Q(stationProviderName2)) {
                        if (mediaEntity != null) {
                            stationProviderName = null;
                        } else {
                            stationProviderName = null;
                        }
                        if (stationProviderName != null) {
                            if (mediaEntity != null) {
                                artistName = null;
                            } else {
                                artistName = null;
                            }
                        } else if (mediaEntity != null) {
                            artistName = null;
                        } else {
                            artistName = null;
                        }
                    } else {
                        artistName = C1334e.a((mediaEntity == null || (attributes5 = mediaEntity.getAttributes()) == null) ? null : attributes5.getArtistName(), "/", (mediaEntity == null || (attributes4 = mediaEntity.getAttributes()) == null) ? null : attributes4.getStationProviderName());
                    }
                }
            }
            if (artistName == null || Gj.A.Q(artistName)) {
                if (mediaEntity != null && (attributes8 = mediaEntity.getAttributes()) != null) {
                    streamingRadioSubType = attributes8.getStreamingRadioSubType();
                }
                if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                    String string = context.getString(R.string.topresult_radio_episode);
                    kotlin.jvm.internal.l.d(string);
                    return string;
                }
                String string2 = context.getString(R.string.station);
                kotlin.jvm.internal.l.d(string2);
                return string2;
            }
            if (mediaEntity != null && (attributes9 = mediaEntity.getAttributes()) != null) {
                streamingRadioSubType = attributes9.getStreamingRadioSubType();
            }
            if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                String string3 = context.getString(R.string.profile_featured_movie_subtitle, context.getString(R.string.topresult_radio_episode), artistName);
                kotlin.jvm.internal.l.d(string3);
                return string3;
            }
            String string4 = context.getString(R.string.profile_featured_movie_subtitle, context.getString(R.string.station), artistName);
            kotlin.jvm.internal.l.d(string4);
            return string4;
        }

        public static String l(Context context, MediaEntity mediaEntity) {
            Attributes attributes;
            String artistName = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getArtistName();
            if (artistName == null || artistName.length() == 0) {
                String string = context.getString(R.string.video_extras_album);
                kotlin.jvm.internal.l.d(string);
                return string;
            }
            String string2 = context.getString(R.string.profile_featured_movie_subtitle, context.getString(R.string.video_extras_album), artistName);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }

        public static String m(Context context, MediaEntity mediaEntity) {
            Attributes attributes;
            String artistName = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getArtistName();
            if (artistName == null || artistName.length() == 0) {
                String string = context.getString(R.string.topresult_musicvideo);
                kotlin.jvm.internal.l.d(string);
                return string;
            }
            String string2 = context.getString(R.string.profile_featured_movie_subtitle, context.getString(R.string.topresult_musicvideo), artistName);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }

        public static void n(MediaEntity mediaEntity, int i10) {
            LibraryAttributes songLibraryAttributes;
            Long persistentId;
            Long persistentId2;
            Long persistentId3;
            Long persistentId4;
            Long persistentId5;
            Long persistentId6;
            Long persistentId7;
            LibraryAttributes libraryAttributes;
            LibraryAttributes libraryAttributes2;
            boolean isDownloaded = false;
            boolean inMyLibrary = (mediaEntity == null || (libraryAttributes2 = mediaEntity.getLibraryAttributes()) == null) ? false : libraryAttributes2.getInMyLibrary();
            if (mediaEntity != null && (libraryAttributes = mediaEntity.getLibraryAttributes()) != null) {
                isDownloaded = libraryAttributes.getIsDownloaded();
            }
            long jLongValue = 0;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 26) {
                                if (i10 != 27) {
                                    if (i10 != 30) {
                                        songLibraryAttributes = null;
                                    } else if (mediaEntity == null || (songLibraryAttributes = mediaEntity.getLibraryAttributes()) == null) {
                                        if (mediaEntity != null && (persistentId7 = mediaEntity.getPersistentId()) != null) {
                                            jLongValue = persistentId7.longValue();
                                        }
                                        songLibraryAttributes = new MovieLibraryAttributes(jLongValue);
                                    }
                                } else if (mediaEntity == null || (songLibraryAttributes = mediaEntity.getLibraryAttributes()) == null) {
                                    if (mediaEntity != null && (persistentId6 = mediaEntity.getPersistentId()) != null) {
                                        jLongValue = persistentId6.longValue();
                                    }
                                    songLibraryAttributes = new TVEpisodeLibraryAttributes(jLongValue);
                                }
                            } else if (mediaEntity == null || (songLibraryAttributes = mediaEntity.getLibraryAttributes()) == null) {
                                if (mediaEntity != null && (persistentId5 = mediaEntity.getPersistentId()) != null) {
                                    jLongValue = persistentId5.longValue();
                                }
                                songLibraryAttributes = new TvSeasonLibraryAttributes(jLongValue);
                            }
                        } else if (mediaEntity == null || (songLibraryAttributes = mediaEntity.getLibraryAttributes()) == null) {
                            if (mediaEntity != null && (persistentId4 = mediaEntity.getPersistentId()) != null) {
                                jLongValue = persistentId4.longValue();
                            }
                            songLibraryAttributes = new ItemLibraryAttributes(jLongValue);
                        }
                    } else if (mediaEntity == null || (songLibraryAttributes = mediaEntity.getLibraryAttributes()) == null) {
                        if (mediaEntity != null && (persistentId3 = mediaEntity.getPersistentId()) != null) {
                            jLongValue = persistentId3.longValue();
                        }
                        songLibraryAttributes = new ItemLibraryAttributes(jLongValue);
                    }
                } else if (mediaEntity == null || (songLibraryAttributes = mediaEntity.getLibraryAttributes()) == null) {
                    if (mediaEntity != null && (persistentId2 = mediaEntity.getPersistentId()) != null) {
                        jLongValue = persistentId2.longValue();
                    }
                    songLibraryAttributes = new MusicVideoLibraryAttributes(jLongValue);
                }
            } else if (mediaEntity == null || (songLibraryAttributes = mediaEntity.getLibraryAttributes()) == null) {
                if (mediaEntity != null && (persistentId = mediaEntity.getPersistentId()) != null) {
                    jLongValue = persistentId.longValue();
                }
                songLibraryAttributes = new SongLibraryAttributes(jLongValue);
            }
            if (inMyLibrary) {
                if (songLibraryAttributes != null) {
                    songLibraryAttributes.setDownloaded(isDownloaded);
                }
                if (songLibraryAttributes != null) {
                    songLibraryAttributes.setActionButtonState(isDownloaded ? 3 : 4);
                }
            } else {
                if (songLibraryAttributes != null) {
                    songLibraryAttributes.setActionButtonState(1);
                }
                if (songLibraryAttributes != null) {
                    songLibraryAttributes.setInMyLibrary(true);
                }
            }
            if (mediaEntity != null) {
                mediaEntity.setLibraryAttributes(songLibraryAttributes);
            }
        }
    }
}
