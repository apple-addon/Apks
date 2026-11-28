package p485X8;

import bi.C10056H;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: renamed from: X8.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7742r {
    /* JADX INFO: renamed from: a */
    public static HashMap m10230a(Map map) {
        HashMap mapM14323r = C10056H.m14323r(new Pair("art[url]", "c,f"), new Pair("platform", "android"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialArtwork"), new Pair("extend[albums]", "editorialVideo"), new Pair("relate[playlists]", "curator"), new Pair("relate[albums]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
        mapM14323r.putAll(map);
        return mapM14323r;
    }
}
