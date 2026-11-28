package la;

import bi.C10075n;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5046A;

/* JADX INFO: renamed from: la.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20290u1 {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f65825a = C10075n.m14383q0(new String[]{"MORE_TO_HEAR", "RADIO_SHOWS"});

    /* JADX INFO: renamed from: a */
    public static final boolean m26774a(C5046A c5046a) {
        Map<String, List<String>> map = c5046a.f17180b;
        C19981l.m26525g(map, "<this>");
        List<String> list = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY);
        return list != null && list.contains("release-year");
    }
}
