package Ia;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import kotlin.Pair;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f7573a = H.s(new Pair("platform", "android"), new Pair("types", "playlists,social-profiles"), new Pair("with", "serverBubbles"), new Pair("omit[resource]", "autos"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f7574b = H.s(new Pair("platform", "android"), new Pair("limit", "50"), new Pair("types", "artists,albums,songs,playlists,activities,apple-curators,curators,music-movies,music-videos,stations,tv-episodes,tv-shows,uploaded-videos,editorial-items,record-labels"), new Pair("with", "serverBubbles,lyricHighlights,subtitles"), new Pair("omit[resource]", "autos"), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("extend[songs]", "offers"), new Pair("extend[albums]", "editorialVideo"), new Pair("relate[playlists]", "curator"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f7575c = H.s(new Pair("platform", "android"), new Pair("limit[results:terms]", "5"), new Pair("limit[results:topResults]", "10"), new Pair("types", "activities,albums,apple-curators,artists,curators,music-videos,playlists,songs,stations,music-movies,tv-episodes,tv-shows,uploaded-videos,editorial-items,record-labels"), new Pair("kinds", "terms,topResults"), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"), new Pair("extend[songs]", "offers"), new Pair("extend[albums]", "editorialVideo"), new Pair("relate[playlists]", "curator"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY), new Pair("with", "topResults"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f7576d = H.s(new Pair("platform", "android"), new Pair("with", "serverBubbles,lyricHighlights,subtitles"), new Pair("omit[resource]", "autos"), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("extend[songs]", "offers"), new Pair("extend[albums]", "editorialVideo"), new Pair("relate[playlists]", "curator"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
}
