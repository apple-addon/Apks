package p181Ia;

import bi.C10056H;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import kotlin.Pair;

/* JADX INFO: renamed from: Ia.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2350g {

    /* JADX INFO: renamed from: a */
    public static final Object f7653a = C10056H.m14324s(new Pair("platform", "android"), new Pair("types", "playlists,social-profiles"), new Pair("with", "serverBubbles"), new Pair("omit[resource]", "autos"));

    /* JADX INFO: renamed from: b */
    public static final Object f7654b = C10056H.m14324s(new Pair("platform", "android"), new Pair("limit", "50"), new Pair("types", "artists,albums,songs,playlists,activities,apple-curators,curators,music-movies,music-videos,stations,tv-episodes,tv-shows,uploaded-videos,editorial-items,record-labels"), new Pair("with", "serverBubbles,lyricHighlights,subtitles"), new Pair("omit[resource]", "autos"), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("extend[songs]", "offers"), new Pair("extend[albums]", "editorialVideo"), new Pair("relate[playlists]", "curator"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));

    /* JADX INFO: renamed from: c */
    public static final Object f7655c = C10056H.m14324s(new Pair("platform", "android"), new Pair("limit[results:terms]", "5"), new Pair("limit[results:topResults]", "10"), new Pair("types", "activities,albums,apple-curators,artists,curators,music-videos,playlists,songs,stations,music-movies,tv-episodes,tv-shows,uploaded-videos,editorial-items,record-labels"), new Pair("kinds", "terms,topResults"), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"), new Pair("extend[songs]", "offers"), new Pair("extend[albums]", "editorialVideo"), new Pair("relate[playlists]", "curator"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY), new Pair("with", "topResults"));

    /* JADX INFO: renamed from: d */
    public static final Object f7656d = C10056H.m14324s(new Pair("platform", "android"), new Pair("with", "serverBubbles,lyricHighlights,subtitles"), new Pair("omit[resource]", "autos"), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("extend[songs]", "offers"), new Pair("extend[albums]", "editorialVideo"), new Pair("relate[playlists]", "curator"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
}
