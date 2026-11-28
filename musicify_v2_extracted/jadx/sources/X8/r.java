package X8;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r {
    public static HashMap a(Map map) {
        HashMap mapR = p042bi.H.r(new Pair("art[url]", "c,f"), new Pair("platform", "android"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialArtwork"), new Pair("extend[albums]", "editorialVideo"), new Pair("relate[playlists]", "curator"), new Pair("relate[albums]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
        mapR.putAll(map);
        return mapR;
    }
}
